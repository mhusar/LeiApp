package leiapp.data._import;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.ObjectMapper;
import leiapp.entity.article.ArticlePlaceholder;
import leiapp.entity.article.ArticlePlaceholderService;
import leiapp.entity.author.Author;
import leiapp.entity.author.AuthorName;
import leiapp.entity.author.AuthorService;
import leiapp.entity.big.BigData;
import leiapp.entity.big.BigDataService;
import leiapp.entity.diaphasia.Diaphasia;
import leiapp.entity.diaphasia.DiaphasiaService;
import leiapp.entity.geography.LangGeo;
import leiapp.entity.geography.LangGeoService;
import leiapp.entity.geography.wikidata.WikidataEntity;
import leiapp.entity.grammcat.GrammCat;
import leiapp.entity.grammcat.GrammCatService;
import leiapp.entity.moleculeplaceholder.MoleculePlaceholder;
import leiapp.entity.moleculeplaceholder.MoleculePlaceholderService;
import leiapp.entity.moleculeplaceholder.classifier.MoleculeClassifier;
import leiapp.entity.moleculeplaceholder.classifier.MoleculeClassifierService;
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
    private static final Class<?>[] allowedEntities = new Class<?>[]{Author.class, BigData.class, Diaphasia.class,
            GrammCat.class, LangGeo.class, MoleculeClassifier.class, MoleculePlaceholder.class};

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
     * Persists a list of molecule placeholders.
     *
     * @param moleculePlaceholders list of molecule placeholders
     */
    private void persistsMoleculePlaceholders(List<MoleculePlaceholder> moleculePlaceholders) {
        MoleculePlaceholderService moleculePlaceholderService = new MoleculePlaceholderService();

        for (MoleculePlaceholder moleculePlaceholder : moleculePlaceholders) {
            moleculePlaceholderService.persist(moleculePlaceholder);
        }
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
        } else if (entityType.equals(BigData.class)) {
            new BigDataService().batchPersist((List<BigData>) values);
        } else if (entityType.equals(Diaphasia.class)) {
            new DiaphasiaService().batchPersist((List<Diaphasia>) values);
        } else if (entityType.equals(GrammCat.class)) {
            new GrammCatService().batchPersist((List<GrammCat>) values);
        } else if (entityType.equals(LangGeo.class)) {
            persistLangGeoEntities((List<LangGeo>) values);
        } else if (entityType.equals(MoleculeClassifier.class)) {
            new MoleculeClassifierService().batchPersist((List<MoleculeClassifier>) values);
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
     * Imports a file of molecule placeholders.
     *
     * @param fileItem file item
     */
    protected void importMoleculePlaceholders(FileItem fileItem) throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        ArticlePlaceholderService articlePlaceholderService = new ArticlePlaceholderService();
        JsonReader jsonReader = Json.createReader(fileItem.getInputStream());
        JsonArray jsonArray = jsonReader.readArray();
        List<MoleculePlaceholder> moleculePlaceholders = new ArrayList<>();

        for (JsonValue value : jsonArray) {
            if (value.getValueType().equals(JsonValue.ValueType.OBJECT)) {
                JsonObject jsonObject = value.asJsonObject();
                String articleIdentifier = jsonObject.getString("article");
                List<ArticlePlaceholder> articlePlaceholders = articlePlaceholderService
                        .findByIdentifier(articleIdentifier);
                ArticlePlaceholder articlePlaceholder;

                if (articlePlaceholders.isEmpty()) {
                    articlePlaceholder = new ArticlePlaceholder();

                    articlePlaceholder.setIdentifier(articleIdentifier);
                    articlePlaceholderService.persist(articlePlaceholder);
                } else {
                    articlePlaceholder = articlePlaceholders.get(0);
                }

                jsonObject = Json.createObjectBuilder(jsonObject).remove("article").build();
                MoleculePlaceholder moleculePlaceholder = mapper.readValue(jsonObject.toString(),
                        MoleculePlaceholder.class);

                moleculePlaceholder.setArticle(articlePlaceholder);
                moleculePlaceholder.setType(MoleculePlaceholder.Type.NORMAL);
                moleculePlaceholders.add(moleculePlaceholder);
            }
        }

        persistsMoleculePlaceholders(moleculePlaceholders);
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

                    if (fileItems != null && fileItems.size() > 0) {
                        if (entityType.equals(MoleculePlaceholder.class)) {
                            importMoleculePlaceholders(fileItems.get(0));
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
