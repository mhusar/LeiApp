package leiapp.auth;

import org.apache.wicket.authroles.authentication.AuthenticatedWebSession;
import org.apache.wicket.authroles.authorization.strategies.role.Roles;
import org.apache.wicket.request.Request;

/**
 * Represents an authenticated web session.
 */
public class WebSession extends AuthenticatedWebSession {
    /**
     * Creates a WebSession.
     *
     * @param request the current request object
     */
    public WebSession(Request request) {
        super(request);
    }

    /**
     * Returns the web session of the active thread.
     *
     * @return The web session of the active thread.
     */
    public static WebSession get() {
        return (WebSession) AuthenticatedWebSession.get();
    }

    /**
     * Authenticates a user by username and password.
     *
     * @param username the username of a user
     * @param password the password of a user
     * @return True if the user could be authenticated, false if username and password don’t match or no matching user
     * could be found.
     * @see org.apache.wicket.authroles.authentication.AuthenticatedWebSession#authenticate(java.lang.String,
     * java.lang.String)
     */
    public boolean authenticate(String username, String password) {
        // TODO
        return false;
    }

    /**
     * Returns the roles of the web session user.
     *
     * @return The roles of the web session user or null if no user id is set yet.
     */
    @Override
    public Roles getRoles() {
        Roles roles = new Roles();

        if (AuthenticatedWebSession.get().isSignedIn()) {
            roles.add(UserRoles.SIGNED_IN);
        }

        // TODO

        return roles;
    }
}
