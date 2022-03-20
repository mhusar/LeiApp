package leiapp.data;

import leiapp.auth.AuthUtil;
import leiapp.auth.UserRoles;
import leiapp.test.TestCase;
import leiapp.user.User;
import leiapp.user.UserService;
import org.apache.wicket.extensions.markup.html.repeater.util.SortParam;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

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
        User user = AuthUtil.createUser("John Doe", "john", "password", UserRoles.Role.STUDENT);

        userService.persist(user);
        dataProvider.updateFilter(user.getUsername(), "username");
        assertEquals(1L, dataProvider.size());
        dataProvider.updateFilter("nobody", "username");
        assertEquals(0L, dataProvider.size());
    }

    /**
     * Tests method getFilterState().
     *
     * @see GenericDataProvider#getFilterState()
     */
    @Test
    public void testGetFilterState() {
        SortParam<String> defaultSortParam = new SortParam<>("firstName", true);
        GenericDataProvider<User> dataProvider = new GenericDataProvider<>(User.class, defaultSortParam);

        assertNull(dataProvider.getFilterState());
    }
}