package leiapp.data._import;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.ObjectMapper;
import leiapp.data.EntityManagerListener;
import leiapp.data.ExceptionHandler;
import leiapp.entity.article.Article;
import leiapp.entity.article.ArticleService;
import leiapp.entity.author.Author;
import leiapp.entity.author.AuthorService;
import leiapp.entity.author.authorname.AuthorName;
import leiapp.entity.bibliography.Bibliography;
import leiapp.entity.bibliography.BibliographyDatum;
import leiapp.entity.bibliography.BibliographyService;
import leiapp.entity.bibliography.DatingMapping;
import leiapp.entity.bibliography.supplement.Supplement;
import leiapp.entity.bibliography.supplement.SupplementService;
import leiapp.entity.card.IiifCard;
import leiapp.entity.dating.Dating;
import leiapp.entity.dating.DatingService;
import leiapp.entity.dating.util.DatingUtil;
import leiapp.entity.diaphasia.Diaphasia;
import leiapp.entity.diaphasia.DiaphasiaService;
import leiapp.entity.geography.LangGeo;
import leiapp.entity.geography.LangGeoService;
import leiapp.entity.geography.wikidata.WikidataEntity;
import leiapp.entity.grammcat.GrammCat;
import leiapp.entity.grammcat.GrammCatService;
import leiapp.entity.inventory.IiifInventory;
import leiapp.entity.molecule.Molecule;
import leiapp.entity.molecule.MoleculeService;
import leiapp.entity.molecule.classifier.MoleculeClassifier;
import leiapp.entity.molecule.classifier.MoleculeClassifierService;
import leiapp.entity.sector.Sector;
import leiapp.entity.sector.SectorService;
import leiapp.entity.stamp.Stamp;
import leiapp.entity.stamp.StampService;
import org.apache.commons.fileupload.FileItem;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.extensions.ajax.markup.html.IndicatingAjaxButton;
import org.apache.wicket.markup.html.form.DropDownChoice;
import org.apache.wicket.markup.html.form.Form;
import org.apache.wicket.markup.html.form.IChoiceRenderer;
import org.apache.wicket.markup.html.form.TextArea;
import org.apache.wicket.markup.html.form.upload.FileUploadField;
import org.apache.wicket.model.IModel;
import org.apache.wicket.model.Model;
import org.apache.wicket.protocol.http.servlet.MultipartServletWebRequest;
import org.apache.wicket.protocol.http.servlet.ServletWebRequest;
import org.apache.wicket.request.cycle.RequestCycle;
import org.apache.wicket.util.lang.Bytes;

import javax.json.*;
import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/**
 * An import form for JSON files.
 */
public class JsonImportForm extends Form<Void> {
    /**
     * Array of allowed entities.
     */
    private static final Class<?>[] allowedEntities = new Class<?>[]{Author.class, Bibliography.class, Dating.class,
            Diaphasia.class, IiifInventory.class, GrammCat.class, LangGeo.class, MoleculeClassifier.class,
            Molecule.class, Sector.class, Stamp.class, Supplement.class};

    /**
     * A dropdown choice for entity types.
     */
    private DropDownChoice<Class<?>> entityChoice;

    /**
     * A file upload field for JSON files.
     */
    private FileUploadField fileInput;

    /**
     * A text area for stack traces of exceptions.
     */
    private TextArea<String> messageTextArea;

    /**
     * Creates an import form for JSON files.
     */
    public JsonImportForm() {
        super("jsonImportForm");
        setMultiPart(true);
    }

    /**
     * Called when form is initialized.
     */
    @Override
    protected void onInitialize() {
        super.onInitialize();

        Model<Class<?>> entityModel = new Model<>(allowedEntities[0]);
        fileInput = new FileUploadField("fileInput");
        entityChoice = EntityTypeChoiceBuilder.build(entityModel, allowedEntities);
        messageTextArea = new TextArea<>("messageTextArea", Model.of(""));

        add(fileInput.setOutputMarkupId(true));
        add(entityChoice);
        add(new SubmitButton(this));
        add(messageTextArea.setOutputMarkupId(true));
    }

    /**
     * Creates an entity manager.
     *
     * @return An entity manager.
     */
    public EntityManager getEntityManager() {
        return EntityManagerListener.createEntityManager();
    }

    /**
     * Persists a list of authors.
     *
     * @param authors list of authors
     */
    private void persistAuthors(List<Author> authors) throws RuntimeException {
        for (Author author : authors) {
            List<AuthorName> authorNames = author.getAuthorNames();

            if (author.getFirstName() == null && author.getLastName() == null) {
                throw new IllegalArgumentException("An author has at least a first name or a last name.");
            }

            for (AuthorName authorName : authorNames) {
                authorName.setAuthor(author);

                if (authorName.getFirstName() == null && authorName.getLastName() == null) {
                    throw new IllegalArgumentException("An author name has at least a first name or a last name.");
                }
            }
        }

        new AuthorService().batchPersist(authors);
    }

    /**
     * Persists a list of datings.
     *
     * @param datings list of datings
     */
    private void persistDatings(List<Dating> datings) throws RuntimeException {
        for (Dating dating : datings) {
            DatingUtil.applyDatingString(dating);
            DatingUtil.applyOrderString(dating);
        }

        new DatingService().batchPersist(datings);
    }

    /**
     * Persists a list of language geography entities.
     *
     * @param langGeoEntities list of language geography entities
     */
    private void persistLangGeoEntities(List<LangGeo> langGeoEntities) {
        for (LangGeo langGeo : langGeoEntities) {
            List<WikidataEntity> wikidataEntities = langGeo.getWikidataEntities();

            for (WikidataEntity wikidataEntity : wikidataEntities) {
                wikidataEntity.setLangGeo(langGeo);
            }
        }

        new LangGeoService().batchPersist(langGeoEntities);
    }

    /**
     * Persists a list of molecules.
     *
     * @param molecules list of molecules
     */
    private void persistMolecules(List<Molecule> molecules) {
        new MoleculeService().batchPersist(molecules);
    }

    /**
     * Sets the parent sector for child sectors and child language geography entities recursively.
     *
     * @param sector a sector
     */
    private void setParentForChildren(Sector sector) {
        for (LangGeo langGeo : sector.getLangGeos()) {
            langGeo.setSector(sector);

            for (WikidataEntity wikidataEntity : langGeo.getWikidataEntities()) {
                wikidataEntity.setLangGeo(langGeo);
            }
        }

        for (Sector child : sector.getChildren()) {
            child.setParent(sector);
            setParentForChildren(child);
        }
    }

    /**
     * Persists a list of sectors.
     *
     * @param sectors list of sectors
     */
    private void persistSectors(List<Sector> sectors) {
        SectorService sectorService = new SectorService();

        // create default and root sector if needed
        sectorService.init();

        List<Sector> roots = sectorService.getRoots();
        List<Sector> defaults = sectorService.getDefaults();
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();

            if (!roots.isEmpty()) {
                Sector root = roots.get(0);
                Sector _default = defaults.get(0);

                for (Sector sector : sectors) {
                    // apply default children and language geography entities to the default sector
                    if (sector.getType().equals(Sector.Type.DEFAULT)) {
                        for (LangGeo langGeo : sector.getLangGeos()) {
                            langGeo.setSector(_default);

                            for (WikidataEntity wikidataEntity : langGeo.getWikidataEntities()) {
                                wikidataEntity.setLangGeo(langGeo);
                            }

                            entityManager.persist(langGeo);
                        }

                        for (Sector child : sector.getChildren()) {
                            child.setParent(_default);

                            setParentForChildren(child);
                            entityManager.persist(child);
                        }
                    } else if (sector.getType().equals(Sector.Type.NORMAL)) { // for normal sectors
                        for (LangGeo langGeo : sector.getLangGeos()) {
                            langGeo.setSector(sector);

                            for (WikidataEntity wikidataEntity : langGeo.getWikidataEntities()) {
                                wikidataEntity.setLangGeo(langGeo);
                            }
                        }

                        for (Sector child : sector.getChildren()) {
                            child.setParent(sector);
                            setParentForChildren(child);
                        }

                        sector.setParent(root);
                        entityManager.persist(sector);
                    } else {
                        throw new IllegalArgumentException();
                    }
                }
            }

            transaction.commit();
        } catch (RuntimeException e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            throw e;
        } finally {
            entityManager.close();
        }
    }

    /**
     * Persists a list of stamps.
     *
     * @param stamps list of stamps
     */
    private void persistStamps(List<Stamp> stamps) {
        new StampService().batchPersist(stamps);
    }

    /**
     * Persists a list of supplements.
     *
     * @param supplements list of supplements
     */
    private void persistSupplements(List<Supplement> supplements) {
        LangGeoService langGeoService = new LangGeoService();
        StampService stampService = new StampService();

        for (Supplement supplement : supplements) {
            List<Stamp> stamps = supplement.getStamps();

            for (Bibliography bibliography : supplement.getBibliographies()) {
                bibliography.setSupplement(supplement);

                for (BibliographyDatum bibliographyDatum : bibliography.getBibliographyData()) {
                    List<DatingMapping> datingMappings = bibliographyDatum.getDatingMappings();

                    bibliographyDatum.setBibliography(bibliography);

                    for (DatingMapping datingMapping : datingMappings) {
                        Dating dating = datingMapping.getDating();
                        List<LangGeo> langGeos = datingMapping.getLangGeos();

                        if (dating != null) {
                            DatingUtil.applyDatingString(dating);
                            DatingUtil.applyOrderString(dating);
                        }

                        for (int i = 0; i < langGeos.size(); i++) {
                            LangGeo langGeo = langGeos.get(i);
                            List<LangGeo> persistentLangGeos = langGeoService.findByAreasAndPoint(langGeo.getArea(),
                                    langGeo.getSubarea(), langGeo.getSubsubarea(), langGeo.getPoint());

                            if (persistentLangGeos.size() != 1) {
                                String message = String.format("%d LangGeo objects found by %s, %s, %s, %s.",
                                        persistentLangGeos.size(), langGeo.getArea(), langGeo.getSubarea(),
                                        langGeo.getSubsubarea(), langGeo.getPoint());

                                throw new IllegalArgumentException(message);
                            } else {
                                langGeos.set(i, persistentLangGeos.get(0));
                            }
                        }
                    }
                }
            }

            for (int i = 0; i < stamps.size(); i++) {
                Stamp stamp = stamps.get(i);
                List<Stamp> persistentStamps = stampService.findByIdentifierAndText(stamp.getIdentifier(),
                        stamp.getText());

                if (persistentStamps.size() != 1) {
                    throw new IllegalArgumentException();
                } else {
                    stamps.set(i, persistentStamps.get(0));
                }
            }
        }

        new SupplementService().batchPersist(supplements);
    }

    /**
     * Persists a list of values.
     *
     * @param values     list of values
     * @param entityType entity type
     */
    @SuppressWarnings("unchecked")
    private void persistValues(List<?> values, Class<?> entityType) throws RuntimeException {
        if (entityType.equals(Author.class)) {
            persistAuthors((List<Author>) values);
        } else if (entityType.equals(Bibliography.class)) {
            new BibliographyService().batchPersist((List<Bibliography>) values);
        } else if (entityType.equals(Dating.class)) {
            persistDatings((List<Dating>) values);
        } else if (entityType.equals(Diaphasia.class)) {
            new DiaphasiaService().batchPersist((List<Diaphasia>) values);
        } else if (entityType.equals(GrammCat.class)) {
            new GrammCatService().batchPersist((List<GrammCat>) values);
        } else if (entityType.equals(LangGeo.class)) {
            persistLangGeoEntities((List<LangGeo>) values);
        } else if (entityType.equals(MoleculeClassifier.class)) {
            new MoleculeClassifierService().batchPersist((List<MoleculeClassifier>) values);
        } else if (entityType.equals(Sector.class)) {
            persistSectors((List<Sector>) values);
        } else if (entityType.equals(Stamp.class)) {
            persistStamps((List<Stamp>) values);
        } else if (entityType.equals(Supplement.class)) {
            persistSupplements((List<Supplement>) values);
        }
    }

    /**
     * Adds cards to a IIIF inventory.
     *
     * @param inventory an inventory
     */
    protected void addIiifCards(IiifInventory inventory) {
        Integer numberOfImages = inventory.getNumberOfImages();
        String path = inventory.getPath();

        for (int i = 1; i < numberOfImages + 1; i++) {
            IiifCard card = new IiifCard();

            card.setInventory(inventory);
            card.setPath(path);
            card.setNumber(i);
            inventory.getCards().add(card);
        }
    }

    /**
     * Imports a file of inventories.
     *
     * @param fileItem file item
     */
    protected void importIiifInventories(FileItem fileItem) throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        JsonReader jsonReader = Json.createReader(fileItem.getInputStream());
        JsonArray jsonArray = jsonReader.readArray();
        EntityManager entityManager = EntityManagerListener.createEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();

            for (JsonValue value : jsonArray) {
                if (value.getValueType().equals(JsonValue.ValueType.OBJECT)) {
                    JsonObject jsonObject = value.asJsonObject();
                    String langGeoString = jsonObject.getString("langGeo");
                    String sectorString = jsonObject.getString("sector");
                    jsonObject = Json.createObjectBuilder(jsonObject).remove("langGeo").remove("sector").build();
                    IiifInventory inventory = mapper.readValue(jsonObject.toString(), IiifInventory.class);
                    Sector sector = new SectorService().findByAbbreviation(sectorString);

                    inventory.setSynced(false);
                    inventory.setSector(sector);

                    if (!langGeoString.isEmpty()) {
                        LangGeo langGeo = new LangGeoService().findByLangGeoString(langGeoString);
                        inventory.setLangGeo(langGeo);
                    }

                    addIiifCards(inventory);
                    entityManager.persist(inventory);
                    entityManager.flush();
                    entityManager.clear();
                }
            }

            transaction.commit();
        } catch (RuntimeException e) {
            ExceptionHandler.logException(e);

            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            ExceptionHandler.handleException(e);
            throw e;
        } finally {
            entityManager.close();
        }
    }

    /**
     * Imports a file.
     *
     * @param fileItem   file item
     * @param entityType entity type
     */
    protected void importFile(FileItem fileItem, Class<?> entityType) throws IOException, RuntimeException {
        ObjectMapper mapper = new ObjectMapper();
        JavaType type = mapper.getTypeFactory().constructCollectionType(List.class, entityType);

        persistValues(mapper.readValue(fileItem.getInputStream(), type), entityType);
    }

    /**
     * Imports a file of molecules.
     *
     * @param fileItem file item
     */
    protected void importMolecules(FileItem fileItem) throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        JsonReader jsonReader = Json.createReader(fileItem.getInputStream());
        JsonArray jsonArray = jsonReader.readArray();
        List<Molecule> molecules = new ArrayList<>();
        ArticleService articleService = new ArticleService();

        for (JsonValue value : jsonArray) {
            if (value.getValueType().equals(JsonValue.ValueType.OBJECT)) {
                JsonObject jsonObject = value.asJsonObject();
                String articleString = jsonObject.getString("article");
                List<Article> articles = articleService.findByArticleString(articleString);
                Article article;

                if (articles.isEmpty()) {
                    article = new Article();

                    article.setArticleString(articleString);
                    articleService.persist(article);
                } else {
                    article = articles.get(0);
                }

                jsonObject = Json.createObjectBuilder(jsonObject).remove("article").build();
                Molecule molecule = mapper.readValue(jsonObject.toString(), Molecule.class);

                molecule.setArticle(article);
                molecule.setType(Molecule.Type.NORMAL);
                molecules.add(molecule);
            }
        }

        persistMolecules(molecules);
    }

    /**
     * A builder class for dropdown choices of entity types.
     */
    private static class EntityTypeChoiceBuilder {
        /**
         * Returns a list of choices.
         *
         * @param allowedEntities allowed entities
         * @return List of choices.
         */
        private static List<Class<?>> getChoices(Class<?>[] allowedEntities) {
            return Arrays.asList(allowedEntities);
        }

        /**
         * Returns a renderer for choices.
         *
         * @return A renderer.
         */
        private static IChoiceRenderer<Class<?>> getRenderer() {
            return Class::getSimpleName;
        }

        /**
         * Builds a dropdown choice for entity types.
         *
         * @param model           default model
         * @param allowedEntities allowed entities
         * @return A DropDownChoice component.
         */
        public static DropDownChoice<Class<?>> build(Model<Class<?>> model, Class<?>[] allowedEntities) {
            return new DropDownChoice<>("allowedEntitiesChoice", model, getChoices(allowedEntities), getRenderer());
        }
    }

    /**
     * Creates a submit Button.
     */
    private class SubmitButton extends IndicatingAjaxButton {
        /**
         * Creates a submit button.
         *
         * @param form parent form
         */
        public SubmitButton(Form<?> form) {
            super("submitButton", form);
        }

        /**
         * Called when parent form is submitted.
         *
         * @param target request target
         */
        @Override
        protected void onSubmit(AjaxRequestTarget target) {
            ServletWebRequest request = (ServletWebRequest) RequestCycle.get().getRequest();
            @SuppressWarnings("unchecked")
            IModel<String> messageModel = (IModel<String>) messageTextArea.getDefaultModel();

            try {
                Iterator<String> parameterIterator = request.getRequestParameters().getParameterNames().iterator();
                MultipartServletWebRequest multipartRequest;
                List<FileItem> fileItems;
                Class<?> entityType;

                if (parameterIterator.hasNext()) {
                    multipartRequest = request.newMultipartWebRequest(Bytes.megabytes(10), "ignored");
                    multipartRequest.parseFileParts();
                    fileItems = multipartRequest.getFiles().get(fileInput.getId());
                    entityType = (Class<?>) entityChoice.getDefaultModelObject();

                    if (fileItems != null && !fileItems.isEmpty()) {
                        if (entityType.equals(IiifInventory.class)) {
                            importIiifInventories(fileItems.get(0));
                        } else if (entityType.equals(Molecule.class)) {
                            importMolecules(fileItems.get(0));
                        } else {
                            importFile(fileItems.get(0), entityType);
                        }
                    }
                }

                fileInput.clearInput();
                messageModel.setObject("");
            } catch (Exception e) {
                StringWriter stringWriter = new StringWriter();

                e.printStackTrace(new PrintWriter(stringWriter));
                fileInput.clearInput();
                messageModel.setObject(stringWriter.toString());
            }

            target.add(fileInput);
            target.add(messageTextArea);
        }
    }
}
