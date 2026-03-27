public abstract class Title {

    String title;
    String literatureType;
    static final double RATE= 0.067574;

    Title(String title, String literatureType ){

        this.title = title;

        this.literatureType = literatureType;
    }

    double calculateRoyalty(){
return calculatePoints() * RATE;
    }

    double calculatePoints(){
        return poits * RATE;
    }




     double convertLiteratureType() {
         if (literatureType.equals("BI")) {
             return 3;
         } else if (literatureType.equals("TE")) {
             return 6;
         } else if (literatureType.equals("LYRIK")) {
             return 6;
         } else if (literatureType.equals("SKØN")) {
             return 1.7;
         } else if (literatureType.equals("FAG")) {

         }
         return 1;
     }

}
