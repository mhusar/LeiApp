package leiapp.data;

import leiapp.auth.UserRoles;
import leiapp.test.TestCase;
import leiapp.user.User;
import leiapp.user.UserService;
import org.apache.wicket.extensions.markup.html.repeater.util.SortParam;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Integration tests for class GenericDataProvider.
 */
public class GenericDataProviderIT extends TestCase {
    /**
     * Tests method updateFilter(String, String).
     * 
     * @see leiapp.data.GenericDataProvider#updateFilter(String, String)
     */
    @Test
    public void testUpdateFilter() {
        SortParam<String> defaultSortParam = new SortParam<>("firstName", true);
        GenericDataProvider<User> dataProvider = new GenericDataProvider<>(User.class, defaultSortParam);
        UserService userService = new UserService();
        User user = userService.createUser("John Doe", "john", "password", UserRoles.Role.STUDENT);

        userService.persist(user);
        dataProvider.updateFilter(user.getUsername(), "username");
        assertEquals(dataProvider.size(), 1L);
        dataProvider.updateFilter("nobody", "username");
        assertEquals(dataProvider.size(), 0L);
    }
}