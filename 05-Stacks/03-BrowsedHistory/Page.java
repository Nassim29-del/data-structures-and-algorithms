/**
 * One web page in the browser history.
 *
 * <p>A page has a title and a URL, which cannot change after it is created.
 */
public class Page {

    /** The title of the page. */
    private final String title;

    /** The address of the page. */
    private final String url;

    /**
     * Creates a page with the given title and URL. The values are stored as
     * given; the URL is not checked.
     *
     * @param title the title of the page
     * @param url the address of the page
     */
    public Page(String title, String url) {
        this.title = title;
        this.url = url;
    }

    /**
     * Returns the title of this page.
     *
     * @return the title
     */
    public String getTitle() {
        return title;
    }

    /**
     * Returns the URL of this page.
     *
     * @return the URL
     */
    public String getUrl() {
        return url;
    }

    /**
     * Returns this page as text, in the form {@code title (url)}.
     *
     * @return the title followed by the URL in parentheses
     */
    @Override
    public String toString() {
        return title + " (" + url + ")";
    }
}