package leiapp.entity.author;

import leiapp.auth.SignInPage;
import leiapp.auth.WebSession;
import leiapp.data.EntityManagerListener;
import leiapp.test.WicketTestCase;
import leiapp.user.User;
import leiapp.user.UserService;
import org.apache.wicket.model.Model;
import org.apache.wicket.util.tester.FormTester;
import org.apache.wicket.util.tester.WicketTester;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Integration tests for page AuthorEditPage.
 */
public class AuthorEditPageIT extends WicketTestCase {
    /**
     * Creates an author for testing.
     *
     * @return A persistent author object.
     */
    private Author createAuthor() {
        Author author = new Author();

        author.setFirstName("Test");
        author.setLastName("Author");
        author.setIsAuthor(Boolean.FALSE);
        author.setIsDictionaryAuthor(Boolean.FALSE);
        author.setIsLeiAuthor(Boolean.FALSE);
        author.setIsEditor(Boolean.FALSE);
        author.setIsEditorOfRecords(Boolean.FALSE);

        new AuthorService().persist(author);
        return author;
    }

    /**
     * Executed after each test.
     */
    @BeforeEach
    public void cleanup() {
        EntityManager entityManager = EntityManagerListener.createEntityManager();
        EntityTransaction transaction = entityManager.getTransaction();

        transaction.begin();
        entityManager.createQuery("DELETE FROM Author").executeUpdate();
        transaction.commit();
        entityManager.close();
    }

    /**
     * Tests rendering page AuthorEditPage.
     */
    @MethodSource("userRoleMethodSource")
    @ParameterizedTest
    public void testRenderAuthorEditPage1(User user) {
        WicketTester tester = new WicketTester(getWebApplication());

        new UserService().persist(user);
        tester.startPage(AuthorEditPage.class);
        tester.assertRenderedPage(SignInPage.class);

        // in batch-processing mode
        signIn(user);
        tester.startPage(new AuthorEditPage());
        tester.assertRenderedPage(AuthorEditPage.class);
    }

    /**
     * Tests rendering page AuthorEditPage.
     */
    @MethodSource("userRoleMethodSource")
    @ParameterizedTest
    public void testRenderAuthorEditPage2(User user) {
        WicketTester tester = new WicketTester(getWebApplication());

        // in create mode
        new UserService().persist(user);
        signIn(user);
        tester.startPage(new AuthorEditPage(AuthorIndexPage.class));
        tester.assertRenderedPage(AuthorEditPage.class);

        // cancel creating a new author
        assertTrue(WebSession.get().isSignedIn());
        tester.executeAjaxEvent("authorEditForm:cancelButton", "click");
        tester.assertRenderedPage(AuthorIndexPage.class);
        WebSession.get().signOut();
    }

    /*
     * Tests rendering page AuthorEditPage.
     */
    // TODO: Reactivate tester after AuthorEditForm is adjusted.
//    @MethodSource("userRoleMethodSource")
//    @ParameterizedTest
//    public void testRenderAuthorEditPage3(User user) {
//        WicketTester tester = new WicketTester(getWebApplication());
//
//        // in create mode
//        new UserService().persist(user);
//        signIn(user)
//        // nextPageClass is AuthorIndexPage.class
//        tester.startPage(new AuthorEditPage(AuthorIndexPage.class));
//        tester.assertRenderedPage(AuthorEditPage.class);
//
//        // create a new author
//        FormTester formTester = tester.newFormTester("authorEditForm");
//        formTester.setValue("firstName", "John");
//        formTester.setValue("lastName", "Doe");
//        formTester.submit();
//        tester.assertRenderedPage(AuthorIndexPage.class);
//    }

    /*
     * Tests rendering page AuthorEditPage.
     */
    // TODO: Reactivate tester after AuthorEditForm is adjusted.
//    @MethodSource("userRoleMethodSource")
//    @ParameterizedTest
//    public void testRenderAuthorEditPage4(User user) {
//        WicketTester tester = new WicketTester(getWebApplication());
//
//        // in create mode
//        new UserService().persist(user);
//        signIn(user);
//        // nextPageClass is null
//        tester.startPage(new AuthorEditPage());
//        tester.assertRenderedPage(AuthorEditPage.class);
//
//        // create a new author
//        FormTester formTester = tester.newFormTester("authorEditForm");
//        formTester.setValue("firstName", "John");
//        formTester.setValue("lastName", "Doe");
//        formTester.submit();
//        tester.assertRenderedPage(AuthorIndexPage.class);
//    }

    /**
     * Tests rendering page AuthorEditPage.
     */
    @MethodSource("userRoleMethodSource")
    @ParameterizedTest
    public void testRenderAuthorEditPage5(User user) {
        WicketTester tester = new WicketTester(getWebApplication());
        Author author = createAuthor();

        // in edit mode
        new UserService().persist(user);
        signIn(user);
        tester.startPage(new AuthorEditPage(Model.of(author), AuthorIndexPage.class));
        tester.assertRenderedPage(AuthorEditPage.class);
    }

    /**
     * Tests rendering page AuthorEditPage.
     */
    @MethodSource("userRoleMethodSource")
    @ParameterizedTest
    public void testRenderAuthorEditPage6(User user) {
        WicketTester tester = new WicketTester(getWebApplication());
        Author author = createAuthor();

        // in edit mode
        new UserService().persist(user);
        signIn(user);
        // nextPageClass is AuthorIndexPage.class
        tester.startPage(new AuthorEditPage(Model.of(author), AuthorIndexPage.class));
        tester.assertRenderedPage(AuthorEditPage.class);

        // cancel editing an author
        tester.executeAjaxEvent("authorEditForm:cancelButton", "click");
        tester.assertRenderedPage(AuthorIndexPage.class);
    }

    /**
     * Tests rendering page AuthorEditPage.
     */
    @MethodSource("userRoleMethodSource")
    @ParameterizedTest
    public void testRenderAuthorEditPage7(User user) {
        WicketTester tester = new WicketTester(getWebApplication());
        Author author = createAuthor();

        // in edit mode
        new UserService().persist(user);
        signIn(user);
        // nextPageClass is null
        tester.startPage(new AuthorEditPage(Model.of(author), null));
        tester.assertRenderedPage(AuthorEditPage.class);

        // cancel editing an author
        tester.executeAjaxEvent("authorEditForm:cancelButton", "click");
        tester.assertRenderedPage(AuthorIndexPage.class);
    }

    /**
     * Tests rendering page AuthorEditPage.
     */
    @MethodSource("userRoleMethodSource")
    @ParameterizedTest
    public void testRenderAuthorEditPage8(User user) {
        WicketTester tester = new WicketTester(getWebApplication());
        Author author = createAuthor();

        // in edit mode
        new UserService().persist(user);
        signIn(user);
        tester.startPage(new AuthorEditPage(Model.of(author), AuthorIndexPage.class));
        tester.assertRenderedPage(AuthorEditPage.class);

        // update edited author
        FormTester formTester = tester.newFormTester("authorEditForm");
        formTester.submit();
        tester.assertRenderedPage(AuthorIndexPage.class);
    }

    /**
     * Tests rendering page AuthorEditPage.
     */
    @MethodSource("userRoleMethodSource")
    @ParameterizedTest
    public void testRenderAuthorEditPage9(User user) {
        WicketTester tester = new WicketTester(getWebApplication());
        Author author = createAuthor();

        // in edit mode
        new UserService().persist(user);
        signIn(user);
        tester.startPage(new AuthorEditPage(Model.of(author), AuthorIndexPage.class));
        tester.assertRenderedPage(AuthorEditPage.class);

        // delete edited author
        tester.executeAjaxEvent("authorEditForm:deleteButton", "click");
        // click on cancel button
        tester.executeAjaxEvent("authorDeleteConfirmPanel:modalWindow:fragment:cancelButton", "click");
    }

    /**
     * Tests rendering page AuthorEditPage.
     */
    @MethodSource("userRoleMethodSource")
    @ParameterizedTest
    public void testRenderAuthorEditPage10(User user) {
        WicketTester tester = new WicketTester(getWebApplication());
        Author author = createAuthor();

        // in edit mode
        new UserService().persist(user);
        signIn(user);
        tester.startPage(new AuthorEditPage(Model.of(author), AuthorIndexPage.class));
        tester.assertRenderedPage(AuthorEditPage.class);

        // delete edited author
        tester.executeAjaxEvent("authorEditForm:deleteButton", "click");
        // click on confirm button
        tester.executeAjaxEvent("authorDeleteConfirmPanel:modalWindow:fragment:confirmButton", "click");
        tester.assertRenderedPage(AuthorIndexPage.class);
    }
}
