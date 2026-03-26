public class PrintedBook extends Title {

    int pages;
    int copies;

    PrintedBook(String title, String literatureType, int copies, int pages){

        super(title, literatureType);
        this.pages = pages;
        this.copies = copies;

    }
    @Override
    double calculatePoints(){
        return pages * convertLiteratureType() * copies;

    }
}
