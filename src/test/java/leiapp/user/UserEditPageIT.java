package leiapp.user;

import leiapp.auth.SignInPage;
import leiapp.auth.UserRoles;
import leiapp.test.WicketTestCase;
import org.apache.wicket.util.tester.FormTester;
import org.apache.wicket.util.tester.WicketTester;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Integration tests for page UserEditPage.
 */
public class UserEditPageIT extends WicketTestCase {
    /**
     * Tests rendering page UserEditPage.
     */
    @MethodSource("userRoleMethodSource")
    @ParameterizedTest
    public void testRenderUserEditPage(User user) {
        WicketTester tester = new WicketTester(getWebApplication());

        tester.startPage(UserEditPage.class);
        tester.assertRenderedPage(SignInPage.class);

        new UserService().persist(user);
        signIn(user);
        tester.startPage(UserEditPage.class);
        tester.assertRenderedPage(UserEditPage.class);
    }

    /**
     * Tests clicking on the add user button.
     */
    @MethodSource("userRoleMethodSource")
    @ParameterizedTest
    public void testAddUserButtonExists(User user) {
        WicketTester tester = new WicketTester(getWebApplication());

        tester.startPage(UserEditPage.class);
        tester.assertRenderedPage(SignInPage.class);

        new UserService().persist(user);
        signIn(user);
        tester.startPage(UserEditPage.class);
        tester.assertRenderedPage(UserEditPage.class);

        if (Objects.equals(user.getRole(), UserRoles.Role.ADMIN)) {
            assertNotNull(tester.getComponentFromLastRenderedPage("addUserButton"));
        } else {
            assertNull(tester.getComponentFromLastRenderedPage("addUserButton"));
        }
    }

    /**
     * Tests clicking on the UserListViewPanel.
     */
    @Test
    public void testClickingOnUserListViewPanel() {
        WicketTester tester = new WicketTester(getWebApplication());
        UserService userService = new UserService();
        List<User> users = new ArrayList<>();

        tester.startPage(UserEditPage.class);
        tester.assertRenderedPage(SignInPage.class);

        userRoleMethodSource().forEach(user -> {
            userService.persist(user);
            users.add(user);
        });

        User admin = users.get(0);
        User student = users.get(1);

        student.setEnabled(false);
        userService.merge(student);
        signIn(admin);
        tester.startPage(UserEditPage.class);
        assertNotNull(tester.getComponentFromLastRenderedPage("addUserButton"));

        // links are renumbered with each click (_1_, 2, 3), (4, _5_, 6), (7, 8, _9_)
        assertDoesNotThrow(() -> tester.executeAjaxEvent("userListViewPanel:userListView:1:link", "click"));
        assertDoesNotThrow(() -> tester.executeAjaxEvent("userListViewPanel:userListView:5:link", "click"));
        assertDoesNotThrow(() -> tester.executeAjaxEvent("userListViewPanel:userListView:9:link", "click"));
    }

    /**
     * Tests adding a user.
     */
    @Test
    public void testAddingUser() {
        WicketTester tester = new WicketTester(getWebApplication());
        UserService userService = new UserService();
        List<User> users = new ArrayList<>();

        tester.startPage(UserEditPage.class);
        tester.assertRenderedPage(SignInPage.class);

        userRoleMethodSource().forEach(user -> {
            userService.persist(user);
            users.add(user);
        });

        User admin = users.get(0);

        signIn(admin);
        tester.startPage(UserEditPage.class);
        assertNotNull(tester.getComponentFromLastRenderedPage("addUserButton"));
        tester.executeAjaxEvent("addUserButton", "click");

        FormTester formTester = tester.newFormTester("userEditPanel:userEditForm");
        formTester.setValue("realName", "New User");
        formTester.setValue("username", "new");
        formTester.setValue("password", "password");
        formTester.setValue("role", UserRoles.Role.STUDENT.name());
        formTester.submit();
        assertEquals(4, userService.getAll().size());
    }

    /**
     * Tests adding a user.
     */
    @Test
    public void testAddingUser2() {
        WicketTester tester = new WicketTester(getWebApplication());
        UserService userService = new UserService();
        List<User> users = new ArrayList<>();

        tester.startPage(UserEditPage.class);
        tester.assertRenderedPage(SignInPage.class);

        userRoleMethodSource().forEach(user -> {
            userService.persist(user);
            users.add(user);
        });

        User admin = users.get(0);

        signIn(admin);
        tester.startPage(UserEditPage.class);
        assertNotNull(tester.getComponentFromLastRenderedPage("addUserButton"));
        tester.executeAjaxEvent("addUserButton", "click");

        FormTester formTester = tester.newFormTester("userEditPanel:userEditForm");
        formTester.setValue("username", "new");
        formTester.setValue("password", "password");
        formTester.setValue("role", UserRoles.Role.STUDENT.name());
        formTester.submit();
        assertEquals(3, userService.getAll().size());
    }

    /**
     * Tests adding a user.
     */
    @Test
    public void testAddingUser3() {
        WicketTester tester = new WicketTester(getWebApplication());
        UserService userService = new UserService();
        List<User> users = new ArrayList<>();

        tester.startPage(UserEditPage.class);
        tester.assertRenderedPage(SignInPage.class);

        userRoleMethodSource().forEach(user -> {
            userService.persist(user);
            users.add(user);
        });

        User admin = users.get(0);

        signIn(admin);
        tester.startPage(UserEditPage.class);
        assertNotNull(tester.getComponentFromLastRenderedPage("addUserButton"));
        tester.executeAjaxEvent("addUserButton", "click");

        FormTester formTester = tester.newFormTester("userEditPanel:userEditForm");
        formTester.setValue("realName", "New User");
        formTester.setValue("password", "password");
        formTester.setValue("role", UserRoles.Role.STUDENT.name());
        formTester.submit();
        assertEquals(3, userService.getAll().size());
    }

    /**
     * Tests adding a user.
     */
    @Test
    public void testAddingUser4() {
        WicketTester tester = new WicketTester(getWebApplication());
        UserService userService = new UserService();
        List<User> users = new ArrayList<>();

        tester.startPage(UserEditPage.class);
        tester.assertRenderedPage(SignInPage.class);

        userRoleMethodSource().forEach(user -> {
            userService.persist(user);
            users.add(user);
        });

        User admin = users.get(0);

        signIn(admin);
        tester.startPage(UserEditPage.class);
        assertNotNull(tester.getComponentFromLastRenderedPage("addUserButton"));
        tester.executeAjaxEvent("addUserButton", "click");

        FormTester formTester = tester.newFormTester("userEditPanel:userEditForm");
        formTester.setValue("realName", "New User");
        formTester.setValue("username", "new");
        formTester.setValue("role", UserRoles.Role.STUDENT.name());
        formTester.submit();
        assertEquals(3, userService.getAll().size());
    }

    /**
     * Tests adding a user.
     */
    @Test
    public void testAddingUser5() {
        WicketTester tester = new WicketTester(getWebApplication());
        UserService userService = new UserService();
        List<User> users = new ArrayList<>();

        tester.startPage(UserEditPage.class);
        tester.assertRenderedPage(SignInPage.class);

        userRoleMethodSource().forEach(user -> {
            userService.persist(user);
            users.add(user);
        });

        User admin = users.get(0);

        signIn(admin);
        tester.startPage(UserEditPage.class);
        assertNotNull(tester.getComponentFromLastRenderedPage("addUserButton"));
        tester.executeAjaxEvent("addUserButton", "click");

        FormTester formTester = tester.newFormTester("userEditPanel:userEditForm");
        formTester.setValue("realName", "New User");
        formTester.setValue("username", "new");
        formTester.setValue("password", "password");
        formTester.submit();
        assertEquals(3, userService.getAll().size());
    }
}
