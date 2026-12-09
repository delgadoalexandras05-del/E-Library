
package com.mycompany.e.library;
import java.util.Scanner; 

public class ELibrary {

    public static void main(String[] args) {

                Scanner elibrary = new Scanner(System.in); 

                final String FictionBooks[] = { "1) The Women",  

                                                 "2) Lord of the Flies",  

                                                 "3) HarryPotter",  

                                                 "4) MiddleMarch",  

                                                 "5) Animal Farm" }; 

                final String EducationalBooks[] = { "1) Java: A Beginner's Guide",  

                                                    "2) Introduction to Java Programming",  

                                                    "3) Fundamentals of Java",  

                                                    "4) Programming and Data Structures",  

                                                    "5) Essential Programming Fundamentals" };  

                final int BooktoBorrow = 1; 

                final int BookDayLimit = 7; 

                final double FinesPerDay = 25.00; 



                System.out.println("-------------------------------------------------------------"); 

                System.out.println("***************Welcome to sQUAD Library System***************"); 

                System.out.println("-------------------------------------------------------------\n"); 



                System.out.println("BORROWING GUIDE PROCESS"); 

                System.out.println("STEP 1. Borrowing Entrance" 

                                   + "\nSTEP 2. User Application" 

                                   + "\nSTEP 3. Choosing Book Genre" 

                                   + "\nSTEP 4. Selecting Book Title" 

                                   + "\nSTEP 5. Entering the Number of Days to Borrow \n        (7 days maximum & PHP 25.00 fine per day overdue)" 

                                   + "\nSTEP 6. Borrowing Process Confirmation" 

                                   + "\nSTEP 7. Overall Summary\n"); 

                System.out.println("-------------------------------------------------------------"); 





                System.out.println("------------------------- ENTRANCE --------------------------"); 

                System.out.print("1. Do you want to borrow some books? (yes or no)"); 

                String ans = elibrary.next(); 



                if (ans.equalsIgnoreCase("yes")) { 

                    System.out.println("\nProceed to the next step. "); 

                } else { 

                    System.out.println("Exiting Program... Thank you for Coming!"); 

                    System.exit(0); 

                } 



                System.out.println("-------------------------------------------------------------"); 

                System.out.println("----------------------USER APPLICATION-----------------------"); 



                System.out.println("2. User Application"); 



                elibrary.nextLine(); 



                System.out.print("\nEnter Name: "); 

                String UserName = elibrary.nextLine(); 



                System.out.print("Set & Year: "); 

                String SetandYear = elibrary.nextLine(); 



                System.out.println("-------------------------------------------------------------"); 

                System.out.println("--------------------BOOK GENRES & TITLES---------------------"); 



                int[] daysBorrowed = new int[BooktoBorrow]; 

                int[] BookGenres = new int[BooktoBorrow]; 

                double[] fines = new double[BooktoBorrow]; 

                boolean[] bookDeleted = new boolean[BooktoBorrow];  // Track deleted books 



                System.out.println("3. Choose Book Genre "); 

                System.out.println("FICTION CODE: 000" + " | " + " EDUCATIONAL BOOKS: 111"); 



                for (int i = 0; i < BooktoBorrow; i++) { 

                    System.out.println("\nBook " + (i + 1) + ":"); 

                    System.out.print("Enter the genre (Fiction [000] or Educational [111]): "); 

                    int genre = elibrary.nextInt(); 



                    while (genre != 111 && genre != 000) { 

                        System.out.print("Invalid code. Please enter '000' for Fiction Books and '111'\nfor Educational Books: "); 

                        genre = elibrary.nextInt(); 

                    } 

                    BookGenres[i] = genre; 



                    switch (genre) { 

                        case 000: 

                            System.out.println("\nFiction Books Available:"); 

                            for (String book : FictionBooks) { 

                                System.out.println(book); 

                            }   

                            System.out.print("Choose a book from the above list (1 to 5): "); 

                            int fictionChoice = elibrary.nextInt(); 

                            if (fictionChoice >= 1 && fictionChoice <= 5) { 

                                System.out.println("You have selected: " + FictionBooks[fictionChoice - 1]); 

                            } else { 

                                System.out.println("Invalid choice. Try Again."); 

                                System.exit(0); 

                            } 

                            break; 

                        case 111: 

                            System.out.println("\n Educational Books Available:"); 

                            for (String book : EducationalBooks) { 

                                System.out.println(book); 

                            }   

                            System.out.print("Choose a book from the above list (1 to 5): "); 

                            int educationalChoice = elibrary.nextInt(); 

                            if (educationalChoice >= 1 && educationalChoice <= 5) { 

                                System.out.println("You have selected: " + EducationalBooks[educationalChoice - 1]); 

                            } else { 

                                System.out.println("Invalid choice. Please restart the process."); 

                                System.exit(0); 

                            } 

                            break; 

                    } 



                    System.out.println("-------------------------------------------------------------"); 

                    System.out.println("----------------DAYS TO BORROW & RETURNING PROCESS-----------"); 



                    System.out.print("4. Enter the number of days you want to borrow the book: "); 

                    int days = elibrary.nextInt(); 

                    daysBorrowed[i] = days; 



                    if (genre == 111 && days > BookDayLimit) { 

                        fines[i] = (days - BookDayLimit) * FinesPerDay; 

                    } else if (genre == 000 && days > BookDayLimit) { 

                        fines[i] = (days - BookDayLimit) * FinesPerDay; 

                    } else { 

                        fines[i] = 0.00; 

                    } 

                } 

                System.out.println("\n------------------------------------------------------------- "); 

                System.out.println("----------------BORROWING PROCESS CONFIRMATION---------------"); 



                System.out.print("5. Would you like to cancel your borrowed book? (yes/no): "); 

        String actionChoice = elibrary.next(); 



        boolean Canceled = false;  

        if (actionChoice.equalsIgnoreCase("yes")) { 

            Canceled = true;  

            System.out.println("You have canceled your borrowed book.\n"); 

        } else { 

            System.out.println("No changes made to your borrowed book.\n"); 

        } 



         System.out.println("------------------------------------------------------------- "); 





        System.out.println("----------------------Borrowing Summary----------------------"); 

        System.out.println("-------------------------------------------------------------"); 

        double totalFines = 0.0; 



        System.out.println("Your borrowed book:"); 

        System.out.println("  Genre: " + (BookGenres[0] == 111 ? "Fiction" : "Educational")); 

        System.out.println("  Days Borrowed: " + daysBorrowed[0]); 

        if (fines[0] > 0) { 

            System.out.printf("  Fine: PHP %.2f%n", fines[0]); 

        } else { 

            System.out.println("  Fine: None"); 

        } 



        if (Canceled) { 

            System.out.println("  Status: Canceled"); 

        } 



        totalFines = totalFines + fines[0]; 



        System.out.printf("\nTotal Fine: PHP  %.2f%n", totalFines); 

        System.out.println("\nMake sure to return your book at time!"); 

        System.out.println("Thank you for using the sQUAD Library!"); 

        } 

} 

