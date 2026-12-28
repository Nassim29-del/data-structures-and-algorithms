public class PrinterDemo {

    public static void main(String[] args) {
        Printer printer = new Printer();
        printer.addJob(new PrintJob("essay.docx", 5));
        printer.addJob(new PrintJob("slides.pdf", 12));
        printer.addJob(new PrintJob("ticket.pdf", 1));

        printer.printNext();
        System.out.println("Pages waiting: " + printer.pagesWaiting());

        while (printer.printNext()) {
            // keep printing until the queue is empty
        }
        System.out.println("All jobs are done");
    }
}
