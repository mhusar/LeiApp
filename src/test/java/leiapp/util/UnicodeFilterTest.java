package leiapp.util;

import leiapp.test.TestCase;
import org.junit.jupiter.api.Test;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

/**
 * Unit tests for class UnicodeFilter.
 */
public class UnicodeFilterTest extends TestCase {
    /**
     * Tests method doFilter(ServletRequest, ServletResponse, FilterChain).
     *
     * @see UnicodeFilter#doFilter(ServletRequest, ServletResponse, FilterChain)
     */
    @Test
    public void testDoFilter() throws IOException, ServletException {
        HttpServletRequest request = mock(HttpServletRequest.class);
        HttpServletResponse response = mock(HttpServletResponse.class);
        FilterChain filterChain = mock(FilterChain.class);
        UnicodeFilter unicodeFilter = new UnicodeFilter();

        unicodeFilter.doFilter(request, response, filterChain);
        verify(request).setCharacterEncoding(StandardCharsets.UTF_8.name());
        verify(response).setCharacterEncoding(StandardCharsets.UTF_8.name());
    }
}
