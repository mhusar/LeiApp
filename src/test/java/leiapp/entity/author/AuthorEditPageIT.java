package leiapp.entity.author;

import leiapp.auth.SignInPage;
import leiapp.auth.WebSession;
import leiapp.test.WicketTestCase;
import leiapp.user.User;
import org.apache.wicket.model.Model;
import org.apache.wicket.util.tester.FormTester;
import org.apache.wicket.util.tester.WicketTester;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Integration tests for page AuthorEditPage.
 */
public class AuthorEditPageIT extends WicketTestCase {
    /**
     * The entity manager factory.
     */
    private static final EntityManagerFactory entityManagerFactory = Persistence.
            createEntityManagerFactory("persistence-test-unit");

    /**
     * Extended UserService class to use a different EntityManagerFactory.
     */
    private static class UserService extends leiapp.user.UserService {
        /**
         * {@inheritDoc}
         */
        @Override
        public EntityManager getEntityManager() {
            return entityManagerFactory.createEntityManager();
        }
    }

    /**
     * Executed after all tests.
     */
    @AfterAll
    public static void teardown() {
        entityManagerFactory.close();
    }

    /**
     * Executed after each test.
     */
    @BeforeEach
    public void cleanup() {
        EntityManager entityManager = entityManagerFactory.createEntityManager();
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

    /**
     * Tests rendering page AuthorEditPage.
     */
    @MethodSource("userRoleMethodSource")
    @ParameterizedTest
    public void testRenderAuthorEditPage3(User user) {
        WicketTester tester = new WicketTester(getWebApplication());

        // in create mode
        new UserService().persist(user);
        signIn(user);
        tester.startPage(new AuthorEditPage(AuthorIndexPage.class));
        tester.assertRenderedPage(AuthorEditPage.class);

        // create a new author
        FormTester formTester = tester.newFormTester("authorEditForm");
        formTester.setValue("firstName", "John");
        formTester.setValue("fullName", "John Doe");
        formTester.setValue("lastName", "Doe");
        formTester.submit();
        tester.assertRenderedPage(AuthorIndexPage.class);
    }

    /**
     * Tests rendering page AuthorEditPage.
     */
    @MethodSource("userRoleMethodSource")
    @ParameterizedTest
    public void testRenderAuthorEditPage5(User user) {
        WicketTester tester = new WicketTester(getWebApplication());
        AuthorService authorService = new AuthorService();
        Author author = new Author();

        author.setFirstName("Test");
        author.setFullName("Test Author");
        author.setLastName("Author");
        authorService.persist(author);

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
        AuthorService authorService = new AuthorService();
        Author author = new Author();

        author.setFirstName("Test");
        author.setFullName("Test Author");
        author.setLastName("Author");
        authorService.persist(author);

        // in edit mode
        new UserService().persist(user);
        signIn(user);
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
        AuthorService authorService = new AuthorService();
        Author author = new Author();

        author.setFirstName("Test");
        author.setFullName("Test Author");
        author.setLastName("Author");
        authorService.persist(author);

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
    public void testRenderAuthorEditPage8(User user) {
        WicketTester tester = new WicketTester(getWebApplication());
        AuthorService authorService = new AuthorService();
        Author author = new Author();

        author.setFirstName("Test");
        author.setFullName("Test Author");
        author.setLastName("Author");
        authorService.persist(author);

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
    public void testRenderAuthorEditPage9(User user) {
        WicketTester tester = new WicketTester(getWebApplication());
        AuthorService authorService = new AuthorService();
        Author author = new Author();

        author.setFirstName("Test");
        author.setFullName("Test Author");
        author.setLastName("Author");
        authorService.persist(author);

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
