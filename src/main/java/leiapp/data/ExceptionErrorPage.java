package leiapp.data;

import leiapp.HomePage;
import leiapp.ui.label.TitleLabel;
import leiapp.ui.page.EmptyBasePage;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeInstantiation;
import org.apache.wicket.markup.html.basic.Label;
import org.apache.wicket.markup.html.link.BookmarkablePageLink;
import org.apache.wicket.model.IModel;

import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

/**
 * An error page displaying useful information for an exception.
 */
@AuthorizeInstantiation({"SIGNED_IN"})
public class ExceptionErrorPage extends EmptyBasePage {
    /**
     * An exception.
     */
    private final Exception exception;

    /**
     * An entity related to an exception.
     */
    private final Object entity;

    /**
     * Prevent usage of constructor.
     */
    @SuppressWarnings("unused")
    private ExceptionErrorPage() {
        exception = null;
        entity = null;
    }

    /**
     * Prevent usage of constructor.
     */
    @SuppressWarnings("unused")
    private ExceptionErrorPage(IModel<?> model, Exception exception, Object entity) {
        super(model);
        this.exception = exception;
        this.entity = entity;
    }

    /**
     * Creates an error page.
     *
     * @param exception exception
     */
    public ExceptionErrorPage(Exception exception) {
        this.exception = exception;
        this.entity = null;
    }

    /**
     * Creates an error page.
     *
     * @param exception exception
     * @param entity    entity
     */
    public ExceptionErrorPage(Exception exception, Object entity) {
        this.exception = exception;
        this.entity = entity;
    }

    /**
     * Called when an error page is initialized.
     */
    @Override
    protected void onInitialize() {
        super.onInitialize();

        if (exception == null) {
            throw new IllegalStateException();
        }

        String message = getString("ExceptionErrorPage.message");
        String entityName = null;
        String identifier = null;

        add(new TitleLabel(getString("ExceptionErrorPage.header")));
        add(new Label("header", getString("ExceptionErrorPage.header")));
        add(new Label("message", message));

        add(new Label("exceptionType", exception.getClass().getCanonicalName()));
        add(new Label("exceptionMessage", exception.getMessage()));

        if (entity != null) {
            entityName = ExceptionHandler.getEntityName(entity);
            identifier = ExceptionHandler.getEntityIdentifier(entity);
        }

        if (entityName != null) {
            add(new Label("entityType", entityName));
        } else {
            add(new Label("entityType", "").setVisible(false));
        }

        if (identifier != null) {
            add(new Label("identifier", identifier));
        } else {
            add(new Label("identifier", "").setVisible(false));
        }

        add(new Label("timestamp", DateTimeFormatter.ISO_OFFSET_DATE_TIME
                .format(ZonedDateTime.now().truncatedTo(ChronoUnit.SECONDS))));
        add(new BookmarkablePageLink<Void>("homepageLink", HomePage.class));
    }
}
