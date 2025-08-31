package org.example;

public class Book  implements Cloneable{
    private String title;
    private String author;
    private float price;

    public Book() {
        this.title = null;
        this.author = null;
    }

    public Book(String title, String author, float price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    // Overriding the clone() method
    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setPrice(float price) {
        this.price = price;
    }

    public String getTitle() {
        return this.title;
    }

    public String getAuthor() {
        return this.author;
    }

    public float getPrice() {
        return this.price;
    }

    public String toString() {
        return "Title - " + this.title + "\nAuthor - "
                + this.author + "\nPrice - "+ String.format("%.2f", this.price);
    }

    public String getInformationBook() {
        return  this.title + ", " + this.author + " " + "Cost: $" + String.format("%.2f", this.price);
    }

    // 1. Implemente el metodo equals en la clase Libro, el cual devolvera true si el titulo, autor y precio son iguales.
    public Boolean equals(Book book) {
        if (this.title.equalsIgnoreCase(book.getTitle()) &&
                this.author.equalsIgnoreCase(book.getAuthor()) &&
                    this.price == book.getPrice()) {
            return true;
        }
        return false;
    }

}
