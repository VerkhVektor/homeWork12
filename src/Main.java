//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Author author1 = new Author("Стивен", "Кинг");
    Author author2 = new Author("Айзек", "Азимов");

    Book book1 = new Book("Сияние", author1, 1994);
    Book book2 = new Book("Сами боги", author2, 1962);
    //геттер имени автора через класс Author и через Book
    System.out.println(author1.getFullName());
    System.out.println(book1.getAuthor());
    System.out.println(book2.getAuthor());
    System.out.println(author2.getFullName());
    //геттер названия книги
    System.out.println(book1.getName());
    System.out.println(book2.getName());
    // Геттер года публикации
    System.out.println(book1.getYearPublish());
    System.out.println(book2.getYearPublish());
    //Проверка сеттера года публикации
    book2.setYearPublish(1972);
    book1.setYearPublish(1977);
    System.out.println(book2.getYearPublish());
    System.out.println(book1.getYearPublish());
    //


}
