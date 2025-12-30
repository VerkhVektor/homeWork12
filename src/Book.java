public class Book {
    private String name;
    private Author author;
    private int yearPublish;


    public Book(String name, Author author, int yearPublish) {
        this.name = name;
        this.author = author;
        this.yearPublish = yearPublish;
    }

    public String getName() {
        return name;
    }

    public String getAuthor() {
        return author.getFirstName() + " " + author.getLastname();


    }

    public int getYearPublish() {
        return yearPublish;
    }

    //Сеттер

    public void setYearPublish(int yearPublish) {
        this.yearPublish = yearPublish;
    }

}
