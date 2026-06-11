package jsonorchestrator.service;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ArticleServiceTest {

    @Test
    public void testGetAuthorTitles_WithValidAuthor_ShouldReturnTitles() {
        ArticleService articleService = new ArticleService();
        String targetAuthor = "epaga";

        String[] titles = articleService.getAuthorTitles(targetAuthor);

        assertNotNull(titles, "Returned array should never be null");
        assertTrue(titles.length > 0, "Author should have at least one article");

        for (String title : titles) {
            assertNotNull(title, "Titles should not be null");
        }
    }

    @Test
    public void testGetAuthorTitles_WithInvalidAuthor_ShouldReturnEmptyArray() {
        ArticleService articleService = new ArticleService();
        String fakeAuthor = "user_does_not_exist";

        String[] titles = articleService.getAuthorTitles(fakeAuthor);

        assertNotNull(titles, "Should return a safe array object, not null");
        assertEquals(0, titles.length, "An unknown author should return an array of length 0");
    }

    @Test
    public void testGetAuthorTitles_WithNullAuthor_ShouldHandleGracefully() {
        ArticleService articleService = new ArticleService();
        String nullAuthor = null;

        assertDoesNotThrow(() -> {
            String[] titles = articleService.getAuthorTitles(nullAuthor);
            assertNotNull(titles, "Should return empty array on failure");
        }, "Exceptions should be caught and not crash execution");
    }
}