public abstract class Title {

    String title;
    String literatureType;
    static final double RATE= 0.067574;

    Title(String title, String literatureType ){

        this.title = title;

        this.literatureType = literatureType;
    }

    double calculateRoyalty(){

    }

   abstract double calculatePoints();


    abstract double convertLiteratureType();


}
