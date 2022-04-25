package leiapp.data;

import leiapp.entity.author.Author;
import leiapp.test.TestCase;
import leiapp.user.User;
import org.junit.jupiter.api.Test;

import javax.persistence.EntityManager;
import javax.persistence.criteria.*;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.mock;

/**
 * Integration tests for class CriteriaUtil.
 */
public class CriteriaUtilIT extends TestCase {
    /**
     * Tests method getAuthorFilterStringRestriction(CriteriaBuilder, Root, String, String).
     *
     * @see CriteriaUtil#getDefaultFilterStringRestriction(CriteriaBuilder, Root, String, String)
     */
    @Test
    public void testGetAuthorFilterStringRestriction() {
        EntityManager entityManager = EntityManagerListener.createEntityManager();
        CriteriaBuilder criteriaBuilder = entityManager.getCriteriaBuilder();
        CriteriaQuery<Author> criteriaQuery = criteriaBuilder.createQuery(Author.class);
        Root<Author> root = criteriaQuery.from(Author.class);
        Expression<Boolean> restriction = CriteriaUtil.getDefaultFilterStringRestriction(criteriaBuilder, root, "test",
                "firstName");

        assertNotNull(restriction);
    }

    /**
     * Tests method getUserFilterStringRestriction(CriteriaBuilder, Root, String, String).
     *
     * @see CriteriaUtil#getDefaultFilterStringRestriction(CriteriaBuilder, Root, String, String)
     */
    @Test
    public void testGetUserFilterStringRestriction() {
        EntityManager entityManager = EntityManagerListener.createEntityManager();
        CriteriaBuilder criteriaBuilder = entityManager.getCriteriaBuilder();
        CriteriaQuery<User> criteriaQuery = criteriaBuilder.createQuery(User.class);
        Root<User> root = criteriaQuery.from(User.class);
        Expression<Boolean> restriction = CriteriaUtil.getDefaultFilterStringRestriction(criteriaBuilder, root, "test",
                "username");

        assertNotNull(restriction);
    }

    /**
     * Tests method getFilterStringRestriction(CriteriaBuilder, Root, Map, String, String, Class).
     *
     * @see CriteriaUtil#getFilterMapRestriction(CriteriaBuilder, Root, Map, Map, Class)
     */
    @Test
    public void testGetFilterStringRestriction1() {
        EntityManager entityManager = EntityManagerListener.createEntityManager();
        CriteriaBuilder criteriaBuilder = entityManager.getCriteriaBuilder();
        CriteriaQuery<Author> criteriaQuery = criteriaBuilder.createQuery(Author.class);
        Root<Author> root = criteriaQuery.from(Author.class);
        Map<String, Object> filter = new HashMap<>();

        filter.put("firstName", "test");
        Expression<Boolean> restriction = CriteriaUtil.getFilterMapRestriction(criteriaBuilder, root, null, filter,
                Author.class);

        assertNotNull(restriction);
    }

    /**
     * Tests method getFilterStringRestriction(CriteriaBuilder, Root, Map, String, String, Class).
     *
     * @see CriteriaUtil#getFilterMapRestriction(CriteriaBuilder, Root, Map, Map, Class)
     */
    @Test
    public void testGetFilterStringRestriction2() {
        EntityManager entityManager = EntityManagerListener.createEntityManager();
        CriteriaBuilder criteriaBuilder = entityManager.getCriteriaBuilder();
        CriteriaQuery<User> criteriaQuery = criteriaBuilder.createQuery(User.class);
        Root<User> root = criteriaQuery.from(User.class);
        Map<String, Object> filter = new HashMap<>();

        filter.put("username", "test");
        Expression<Boolean> restriction = CriteriaUtil.getFilterMapRestriction(criteriaBuilder, root, null, filter,
                User.class);

        assertNotNull(restriction);
    }

    /**
     * Tests method getFilterStringRestriction(CriteriaBuilder, Root, Map, String, String, Class).
     *
     * @see CriteriaUtil#getFilterMapRestriction(CriteriaBuilder, Root, Map, Map, Class)
     */
    @Test
    public void testGetFilterStringRestriction3() {
        EntityManager entityManager = EntityManagerListener.createEntityManager();
        CriteriaBuilder criteriaBuilder = entityManager.getCriteriaBuilder();
        @SuppressWarnings("unchecked")
        Root<Object> root = (Root<Object>) mock(Root.class);
        Map<String, Object> filter = new HashMap<>();

        filter.put("test", "test");
        Expression<Boolean> restriction = CriteriaUtil.getFilterMapRestriction(criteriaBuilder, root, null, filter,
                Object.class);

        assertNull(restriction);
    }

    /**
     * Tests method getJoins(Root, Class).
     *
     * @see CriteriaUtil#getJoins(Root, Class)
     */
    @Test
    public void testGetJoins() {
        assertNull(CriteriaUtil.getJoins(null, Author.class));
        assertNull(CriteriaUtil.getJoins(null, User.class));
    }

    /**
     * Tests method getOrder(CriteriaBuilder, Root, Map, String, Boolean).
     * 
     * @see CriteriaUtil#getOrder(CriteriaBuilder, Root, Map, String, Boolean)
     */
    @Test
    // TODO: Write test once there is something to join
    public void testGetOrder() {
    }
}
