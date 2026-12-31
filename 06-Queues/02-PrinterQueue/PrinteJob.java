/** One document waiting to be printed. */
public class PrintJob {

    private final String fileName;
    private final int pages;

    public PrintJob(String fileName, int pages) {
        this.fileName = fileName;
        this.pages = pages;
    }

    public int getPages() {
        return pages;
    }

    @Override
    public String toString() {
        return fileName + " (" + pages + " pages)";
    }
}
