package leiapp.entity.author;

import leiapp.auth.SignInPage;
import leiapp.data.EntityManagerListener;
import leiapp.test.WicketTestCase;
import leiapp.user.User;
import leiapp.user.UserService;
import org.apache.wicket.util.tester.WicketTester;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Integration tests for page AuthorIndexPage.
 */
public class AuthorIndexPageIT extends WicketTestCase {
    /**
     * Creates an author for testing.
     */
    private void createAuthor() {
        Author author = new Author();

        author.setFirstName("Test");
        author.setLastName("Author");
        author.setIsAuthor(Boolean.FALSE);
        author.setIsDictionaryAuthor(Boolean.FALSE);
        author.setIsLeiAuthor(Boolean.FALSE);
        author.setIsEditor(Boolean.FALSE);
        author.setIsEditorOfRecords(Boolean.FALSE);

        new AuthorService().persist(author);
    }

    @AfterEach
    public void cleanup() {
        EntityManager entityManager = EntityManagerListener.createEntityManager();
        EntityTransaction transaction = entityManager.getTransaction();

        transaction.begin();
        entityManager.createQuery("DELETE FROM Author").executeUpdate();
        transaction.commit();
        entityManager.close();
    }

    /**
     * Tests rendering page AuthorIndexPage (without any authors).
     */
    @MethodSource("userRoleMethodSource")
    @ParameterizedTest
    public void testRenderAuthorIndexPage1(User user) {
        WicketTester tester = new WicketTester(getWebApplication());

        tester.startPage(AuthorIndexPage.class);
        tester.assertRenderedPage(SignInPage.class);

        new UserService().persist(user);
        signIn(user);
        tester.startPage(AuthorIndexPage.class);
        tester.assertRenderedPage(AuthorIndexPage.class);
    }

    /**
     * Tests rendering page AuthorIndexPage (with authors).
     */
    @MethodSource("userRoleMethodSource")
    @ParameterizedTest
    public void testRenderAuthorIndexPage2(User user) {
        WicketTester tester = new WicketTester(getWebApplication());

        createAuthor();
        tester.startPage(AuthorIndexPage.class);
        tester.assertRenderedPage(SignInPage.class);

        new UserService().persist(user);
        signIn(user);
        tester.startPage(AuthorIndexPage.class);
        tester.assertRenderedPage(AuthorIndexPage.class);
    }

    /**
     * Tests rendering page AuthorIndexPage and clicking links.
     */
    @MethodSource("userRoleMethodSource")
    @ParameterizedTest
    public void testRenderAuthorIndexPag3(User user) {
        WicketTester tester = new WicketTester(getWebApplication());

        tester.startPage(AuthorIndexPage.class);
        tester.assertRenderedPage(SignInPage.class);

        new UserService().persist(user);
        signIn(user);
        tester.startPage(AuthorIndexPage.class);
        tester.assertRenderedPage(AuthorIndexPage.class);

        // click on new link
        tester.clickLink("new");
        tester.assertRenderedPage(AuthorEditPage.class);
    }

    /**
     * Tests rendering page AuthorIndexPage and clicking links.
     */
    @MethodSource("userRoleMethodSource")
    @ParameterizedTest
    public void testRenderAuthorIndexPag4(User user) {
        WicketTester tester = new WicketTester(getWebApplication());

        tester.startPage(AuthorIndexPage.class);
        tester.assertRenderedPage(SignInPage.class);

        new UserService().persist(user);
        signIn(user);
        tester.startPage(AuthorIndexPage.class);
        tester.assertRenderedPage(AuthorIndexPage.class);

        // click on batchProcessing link
        tester.clickLink("batchProcessing");
        tester.assertRenderedPage(AuthorEditPage.class);
    }

    /**
     * Tests rendering page AuthorIndexPage and clicking links.
     */
    @MethodSource("userRoleMethodSource")
    @ParameterizedTest
    public void testRenderAuthorIndexPag5(User user) {
        WicketTester tester = new WicketTester(getWebApplication());

        createAuthor();
        tester.startPage(AuthorIndexPage.class);
        tester.assertRenderedPage(SignInPage.class);

        new UserService().persist(user);
        signIn(user);
        tester.startPage(AuthorIndexPage.class);
        tester.assertRenderedPage(AuthorIndexPage.class);

        // click on edit link
        tester.clickLink("container:authorDataTable:body:rows:1:cells:3:cell:editLink");
        tester.assertRenderedPage(AuthorEditPage.class);
    }

    /**
     * Tests rendering page AuthorIndexPage and clicking links.
     */
    @MethodSource("userRoleMethodSource")
    @ParameterizedTest
    public void testRenderAuthorIndexPag6(User user) {
        WicketTester tester = new WicketTester(getWebApplication());

        createAuthor();
        tester.startPage(AuthorIndexPage.class);
        tester.assertRenderedPage(SignInPage.class);

        new UserService().persist(user);
        signIn(user);
        tester.startPage(AuthorIndexPage.class);
        tester.assertRenderedPage(AuthorIndexPage.class);

        // click on delete link
        tester.clickLink("container:authorDataTable:body:rows:1:cells:3:cell:deleteLink");
        // click on cancel button
        tester.executeAjaxEvent("authorDeleteConfirmPanel:modalWindow:fragment:cancelButton", "click");
        assertEquals(1, new AuthorService().getAll().size());
    }

    /**
     * Tests rendering page AuthorIndexPage and clicking links.
     */
    @MethodSource("userRoleMethodSource")
    @ParameterizedTest
    public void testRenderAuthorIndexPage7(User user) {
        WicketTester tester = new WicketTester(getWebApplication());

        createAuthor();
        tester.startPage(AuthorIndexPage.class);
        tester.assertRenderedPage(SignInPage.class);

        new UserService().persist(user);
        signIn(user);
        tester.startPage(AuthorIndexPage.class);
        tester.assertRenderedPage(AuthorIndexPage.class);

        // click on delete link
        tester.clickLink("container:authorDataTable:body:rows:1:cells:3:cell:deleteLink");
        // click on confirm button
        tester.executeAjaxEvent("authorDeleteConfirmPanel:modalWindow:fragment:confirmButton", "click");
        assertEquals(0, new AuthorService().getAll().size());
    }
}
