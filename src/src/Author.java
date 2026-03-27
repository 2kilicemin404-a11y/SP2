import java.util.ArrayList;

public class Author {

    String name;

    ArrayList<Title> titles;


    Author(String name){
        this.name = name;
        titles = new ArrayList<>();


    }


    void addTitle(Title title){
titles.add(title);

    }


    double calculateRoyalties(){
        double total = 0.0;
        for (Title title : titles) {
            total += title.calculateRoyalty();
        }
        return total;

    }

    String getName(){
        return name;
    }

}
