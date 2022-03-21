package leiapp.auth;

import leiapp.test.TestUtil;
import leiapp.test.WicketTestCase;
import leiapp.user.User;
import leiapp.user.UserService;
import org.apache.wicket.util.tester.FormTester;
import org.apache.wicket.util.tester.WicketTester;
import org.junit.jupiter.api.Test;

/**
 * Integration tests for page SignInPage.
 */
public class SignInPageIT extends WicketTestCase {
    /**
     * Tests rendering page SignInPage and signing in.
     */
    @Test
    public void testRenderSignInPage1() {
        WicketTester tester = new WicketTester(getWebApplication());
        tester.debugComponentTrees();

        tester.startPage(SignInPage.class);
        tester.assertRenderedPage(SignInPage.class);

        FormTester formTester = tester.newFormTester("signInForm");

        // with empty form
        formTester.submit();
        tester.assertRenderedPage(SignInPage.class);
    }

    /**
     * Tests rendering page SignInPage and signing in.
     */
    @Test
    public void testRenderSignInPage2() {
        WicketTester tester = new WicketTester(getWebApplication());

        tester.startPage(SignInPage.class);
        tester.assertRenderedPage(SignInPage.class);

        FormTester formTester = tester.newFormTester("signInForm");

        // with filled form and non-existent user
        formTester.setValue("username", "john");
        formTester.setValue("password", "password");
        formTester.submit();
        tester.assertRenderedPage(SignInPage.class);
    }

    /**
     * Tests rendering page SignInPage and signing in.
     */
    @Test
    public void testRenderSignInPage3() {
        WicketTester tester = new WicketTester(getWebApplication());

        tester.startPage(SignInPage.class);
        tester.assertRenderedPage(SignInPage.class);

        UserService userService = new UserService();
        User user = TestUtil.createUser("John Doe", "john", "password", UserRoles.Role.STUDENT);
        FormTester formTester = tester.newFormTester("signInForm");

        user.setEnabled(false);
        userService.persist(user);

        // with filled form and existing user
        formTester.setValue("username", "john");
        formTester.setValue("password", "password");
        formTester.submit();
        tester.assertRenderedPage(SignInPage.class);
        userService.remove(user);
    }

    /**
     * Tests rendering page SignInPage and signing in.
     */
    @Test
    public void testRenderSignInPage4() {
        WicketTester tester = new WicketTester(getWebApplication());

        tester.startPage(SignInPage.class);
        tester.assertRenderedPage(SignInPage.class);

        UserService userService = new UserService();
        User user = TestUtil.createUser("John Doe", "john", "password", UserRoles.Role.STUDENT);
        FormTester formTester = tester.newFormTester("signInForm");

        user.setEnabled(false);
        userService.persist(user);

        // with filled form and disabled user
        formTester.setValue("username", "john");
        formTester.setValue("password", "password");
        formTester.submit();
        tester.assertRenderedPage(SignInPage.class);
        userService.remove(user);
    }

    /**
     * Tests rendering page SignInPage and signing in.
     */
    @Test
    public void testRenderSignInPage5() {
        WicketTester tester = new WicketTester(getWebApplication());

        tester.startPage(SignInPage.class);
        tester.assertRenderedPage(SignInPage.class);

        UserService userService = new UserService();
        User user = TestUtil.createUser("John Doe", "john", "password", UserRoles.Role.STUDENT);
        FormTester formTester = tester.newFormTester("signInForm");

        // with filled form and wrong username
        userService.persist(user);
        formTester.setValue("username", "wrong");
        formTester.setValue("password", "password");
        formTester.submit();
        tester.assertRenderedPage(SignInPage.class);
        userService.remove(user);
    }

    /**
     * Tests rendering page SignInPage and signing in.
     */
    @Test
    public void testRenderSignInPage6() {
        WicketTester tester = new WicketTester(getWebApplication());

        tester.startPage(SignInPage.class);
        tester.assertRenderedPage(SignInPage.class);

        UserService userService = new UserService();
        User user = TestUtil.createUser("John Doe", "john", "password", UserRoles.Role.STUDENT);
        FormTester formTester = tester.newFormTester("signInForm");

        // with filled form and wrong password
        userService.persist(user);
        formTester.setValue("username", "john");
        formTester.setValue("password", "wrong");
        formTester.submit();
        tester.assertRenderedPage(SignInPage.class);
        userService.remove(user);
    }
}
