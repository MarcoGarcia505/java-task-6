package org.example;

import java.io.IOError;
import java.util.Scanner;

public class BooksMenu {
    public static void main(String s[]) {
        Scanner scanner = new Scanner(System.in);  // Create a Scanner object
        Book[] books = new Book[10];
        int bkIdx = 0;

        while (true) {
            System.out.println("Press 1 to view books, 2 to add books, 3 to get the highest cost, any other key to exit");
            String userAction = scanner.nextLine();
            if (userAction.equals("1")) {
                for (int i = 0; i < books.length; i++) {
                    if (books[i] != null) {
                        System.out.println(books[i]);
                    }
                }
            } else if (userAction.equals("2")) {
                if (bkIdx == 10) {
                    System.out.println("10 books added already. Cannot add any more books!");
                    continue;
                }
                System.out.println("Enter book title");
                String tmpTitle = scanner.nextLine();
                System.out.println("Enter book author");
                String tmpAuthor = scanner.nextLine();
                System.out.println("Enter book price");
                float tmpPrice = Float.parseFloat(scanner.nextLine());
                Book bkTmp = new Book();
                bkTmp.setTitle(tmpTitle);
                bkTmp.setAuthor(tmpAuthor);
                bkTmp.setPrice(tmpPrice);
                books[bkIdx++] = bkTmp;
            } else if (userAction.equals("3")){
                if (bkIdx <= 1) {
                    System.out.println("You must add at least one book");
                    continue;
                }

                System.out.println("");
                System.out.println("Select id to compare the cost of two books");
                System.out.println("   - All books on the list - ");
                for (int i = 0; i < books.length; i++) {
                    if (books[i] != null) {
                        System.out.println("ID: " + i + " - "+ books[i].getInformationBook());
                    }
                }

                try {
                    System.out.println("\n Insert the first book ID");
                    int idBook1 = Integer.parseInt(scanner.nextLine());
                    System.out.println("Insert the second book ID");
                    int idBook2 = Integer.parseInt(scanner.nextLine());

                    if (idBook1 > (bkIdx-1) ||  idBook2 > (bkIdx-1)) {
                        throw new Error("Please enter a valid book ID");
                    }

                    if (books[idBook1].getPrice() > books[idBook2].getPrice()) {
                        System.out.println(books[idBook1].getTitle() + " costs more than " +  books[idBook2].getTitle());
                    } else if (books[idBook1].getPrice() == books[idBook2].getPrice()) {
                        System.out.println(books[idBook1].getTitle() + " costs as much as " + books[idBook2].getTitle());
                    } else {
                        System.out.println(books[idBook2].getTitle() + " costs more than " + books[idBook1].getTitle());
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Error: Insert only numbers");
                }catch(ArrayIndexOutOfBoundsException e){
                    System.out.println("Error: Insert a valid ID");
                }


            } else {
                break;
            }
        }
    }
}
