package mila.test_deskovky;

public class Game {

    private int ID;
    private String name;
    private String category;
    private int playtime;
    private int fromage;
    private int price;
    private String publisher;
    private int year;

    public Game(int ID, String name, String category, int playtime, int fromage, int price, String publisher, int year) {
        this.ID = ID;
        this.name = name;
        this.category = category;
        this.playtime = playtime;
        this.fromage = fromage;
        this.price = price;
        this.publisher = publisher;
        this.year = year;
    }

    public int getID() {
        return ID;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public int getPlaytime() {
        return playtime;
    }

    public int getFromage() {
        return fromage;
    }

    public int getPrice() {
        return price;
    }

    public String getPublisher() {
        return publisher;
    }

    public int getYear() {
        return year;
    }
}
