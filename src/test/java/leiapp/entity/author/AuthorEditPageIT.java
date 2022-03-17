package leiapp.entity.author;

import leiapp.auth.SignInPage;
import leiapp.test.WicketTestCase;
import leiapp.user.User;
import org.apache.wicket.model.Model;
import org.apache.wicket.util.tester.FormTester;
import org.apache.wicket.util.tester.WicketTester;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * Integration tests for page AuthorEditPage.
 */
public class AuthorEditPageIT extends WicketTestCase {
    /**
     * Tests rendering page AuthorEditPage.
     */
    @MethodSource("userRoleMethodSource")
    @ParameterizedTest
    public void testRenderAuthorEditPage1(User user) {
        WicketTester tester = new WicketTester(getWebApplication());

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
        signIn(user);
        tester.startPage(new AuthorEditPage(AuthorIndexPage.class));
        tester.assertRenderedPage(AuthorEditPage.class);

        // cancel creating a new author
        tester.executeAjaxEvent("authorEditForm:cancelButton", "click");
        tester.assertRenderedPage(AuthorIndexPage.class);
    }

    /**
     * Tests rendering page AuthorEditPage.
     */
    @MethodSource("userRoleMethodSource")
    @ParameterizedTest
    public void testRenderAuthorEditPage3(User user) {
        WicketTester tester = new WicketTester(getWebApplication());

        // in create mode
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
        Author author = new Author();

        author.setFirstName("Test");
        author.setFullName("Test Author");
        author.setLastName("Author");
        new AuthorService().persist(author);

        // in edit mode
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
        Author author = new Author();

        author.setFirstName("Test");
        author.setFullName("Test Author");
        author.setLastName("Author");
        new AuthorService().persist(author);

        // in edit mode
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
        Author author = new Author();

        author.setFirstName("Test");
        author.setFullName("Test Author");
        author.setLastName("Author");
        new AuthorService().persist(author);

        // in edit mode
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
        signIn(user);
        tester.startPage(new AuthorEditPage(Model.of(author), AuthorIndexPage.class));
        tester.assertRenderedPage(AuthorEditPage.class);

        // delete edited author
        tester.executeAjaxEvent("authorEditForm:deleteButton", "click");
        // click on cancel button
        tester.executeAjaxEvent("authorDeleteConfirmPanel:modalWindow:fragment:cancelButton", "click");
        authorService.remove(author);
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
        signIn(user);
        tester.startPage(new AuthorEditPage(Model.of(author), AuthorIndexPage.class));
        tester.assertRenderedPage(AuthorEditPage.class);

        // delete edited author
        tester.executeAjaxEvent("authorEditForm:deleteButton", "click");
        // click on confirm button

        tester.executeAjaxEvent("authorDeleteConfirmPanel:modalWindow:fragment:confirmButton", "click");
        tester.assertRenderedPage(AuthorIndexPage.class);
        authorService.remove(author);
    }
}
