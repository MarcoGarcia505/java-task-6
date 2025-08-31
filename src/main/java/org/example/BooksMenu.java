package org.example;
import java.util.InputMismatchException;
import java.util.Scanner;

public class BooksMenu {
    private static Book getExpensiveBook(Book book1, Book book2) {
        if (book1.getPrice()<book2.getPrice()) {
            return book2;
        } else {
            return book1;
        }
    }
    public static void main(String s[]) {
        Scanner scanner = new Scanner(System.in);
        Book[] books = new Book[10];
        int bkIdx = 0;
        int idBook;

        while(true) {
            System.out.println("Press 1 to view books, 2 to add books, " + "3 to change the price of a book, " + "4 to compare the books, " + "5 to compare prices of books, any other key to exit");
            String userAction = scanner.nextLine();
            if (userAction.equals("1")) {
                for(int i=0;i<books.length;i++) {
                    if(books[i] != null) {
                        System.out.println(books[i]);
                    }
                }
            } else if (userAction.equals("2")) {
                if(bkIdx == 10) {
                    System.out.println("10 books added already. Cannot add any more books!");
                    continue;
                }
                // 3. Agrega una opcion 2 for creating a clone of an existing object  que este dentro de la opción 2 to
                // add books, para clonar un libro existente en vez de crearlo, modificar el codigo necesario para
                // implementar esta funcionalidad.
                System.out.println("Which constructor do you want to use?" + "\n" + "-Press 1 for default\n-2 for creating a clone of an existing object, \n" +
                        "-any other key for overloaded constructor");
                String constructor = scanner.nextLine();

                try {
                    if (constructor.equals("2")) {
                        System.out.println("Please enter the ID of the book that you want to clone");
                        System.out.println(" -- List of the books --- \n");
                        for (int i = 0; i < books.length; i++) {
                            if (books[i] != null) {
                                System.out.println("ID: " + i + "\n" + books[i]);
                            }
                        }
                        System.out.println("Enter the ID: ");
                        idBook = Integer.parseInt(scanner.nextLine());

                        Book clonnedBook = (Book)(books[idBook].clone());
                        books[bkIdx++] = clonnedBook;

                        System.out.println("Book cloned successfully...");
                        continue;
                    }
                } catch (CloneNotSupportedException e) {
                    System.out.println("Error: " + e.getMessage());
                    continue;
                } catch (ArrayIndexOutOfBoundsException e) {
                    System.out.println("Error: ID not found");
                    continue;
                }

                System.out.println("Enter book title");
                String tmpTitle = scanner.nextLine();
                System.out.println("Enter book author");
                String tmpAuthor = scanner.nextLine();
                System.out.println("Enter book price");
                float tmpPrice = Float.parseFloat(scanner.nextLine());
                if (constructor.equals("1")) {
                    Book bkTmp = new Book();
                    bkTmp.setTitle(tmpTitle);
                    bkTmp.setAuthor(tmpAuthor);
                    bkTmp.setPrice(tmpPrice);
                    books[bkIdx++] = bkTmp;
                } else {
                    books[bkIdx++] = new Book(tmpTitle, tmpAuthor, tmpPrice);
                }
            } else if (userAction.equals("3")) {
                //4. Agrega un elemento 3 to change the price of a book al menu principal, para cambiar el precio
                // de un libro en particular, de acuerdo a el indice en el que se encuentra, , modificar el
                // codigo necesario para implementar esta funcionalidad.

                if(bkIdx < 1) {
                    System.out.println("You need at least need one book on the list!");
                    continue;
                }

                System.out.println("Please enter the ID of the book that you want to change the price");
                System.out.println(" -- List of the books --- \n");
                for (int i = 0; i < books.length; i++) {
                    if (books[i] != null) {
                        System.out.println("ID: " + i + "\n" + books[i]);
                    }
                }
                try {
                    System.out.println("Enter the ID: ");
                    idBook = Integer.parseInt(scanner.nextLine());
                    System.out.println("Enter the new price: ");
                    float priceBook = scanner.nextFloat();

                    books[idBook].setPrice(priceBook);
                    System.out.println("Updated completed....");

                    System.out.println(" -- List of the books --- \n");
                    for (int i = 0; i < books.length; i++) {
                        if (books[i] != null) {
                            System.out.println("ID: " + i + "\n" + books[i]);
                        }
                    }

                } catch (ArrayIndexOutOfBoundsException e) {
                    System.out.println("Error: ID not found");
                } catch (InputMismatchException e) {
                    System.out.println("Error: invalid format price");
                }
            } else if (userAction.equals("4")) {
                //5. Agrega un elemento 4 to compare the books, al menu principal, para comparar 2 libros de acuerdo
                // a los indices donde se encuentran, modificar el codigo necesario para implementar esta funcionalidad,
                // agregar la sentencia correspondiente para que imprima si 2 libros son iguales.
                System.out.println("Please enter the ID'S of the books that you want to compare");
                System.out.println(" -- List of the books --- \n");
                for (int i = 0; i < books.length; i++) {
                    if (books[i] != null) {
                        System.out.println("ID: " + i + "\n" + books[i]);
                    }
                }

                System.out.println("Enter the first ID: ");
                int firstBookId = Integer.parseInt(scanner.nextLine());
                System.out.println("Enter the second ID: ");
                int secondBookId = Integer.parseInt(scanner.nextLine());

                if (books[firstBookId].equals(books[secondBookId])) {
                    System.out.println("The books are equal!");
                } else {
                    System.out.println("The books are not equal!");
                }

            } else if (userAction.equals("5")) {
                System.out.println("Enter index of first book to compare");
                int book1Idx = Integer.parseInt(scanner.nextLine());
                System.out.println("Enter index of second book to compare");
                int book2Idx = Integer.parseInt(scanner.nextLine());

                if (books[book1Idx] != null && books[book2Idx] != null ) {
                    System.out.println("The details of expensive book is \n"+getExpensiveBook(books[book1Idx],books[book2Idx]));
                } else {
                    System.out.println("One of the books is null");
                }
            } else {
                break;
            }
        }
    }
}