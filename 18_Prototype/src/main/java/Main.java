import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        RecommendationManager manager =
                new RecommendationManager();

        Recommendation fantasy =
                new Recommendation(
                        "Fantasy Readers"
                );

        fantasy.addBook(
                new Book(
                        "J.R.R. Tolkien",
                        "The Hobbit",
                        "Fantasy",
                        1937
                )
        );

        fantasy.addBook(
                new Book(
                        "George R.R. Martin",
                        "A Game of Thrones",
                        "Fantasy",
                        1996
                )
        );

        manager.addRecommendation(
                fantasy
        );

        Scanner scanner =
                new Scanner(System.in);

        while(true) {

            System.out.println(
                    "\n==== BOOK RECOMMENDATIONS ===="
            );

            System.out.println(
                    "1. View recommendations"
            );

            System.out.println(
                    "2. Clone recommendation"
            );

            System.out.println(
                    "3. Exit"
            );

            System.out.print(
                    "Choice: "
            );

            int choice =
                    scanner.nextInt();

            scanner.nextLine();

            if(choice == 1) {

                for(int i = 0;
                    i < manager
                            .getRecommendations()
                            .size();
                    i++) {

                    System.out.println(
                            "\nRecommendation "
                                    + i
                    );

                    System.out.println(
                            manager
                                    .getRecommendations()
                                    .get(i)
                    );
                }
            }

            else if(choice == 2) {

                System.out.print(
                        "Clone recommendation index: "
                );

                int index =
                        scanner.nextInt();

                scanner.nextLine();

                Recommendation original =
                        manager.getRecommendation(
                                index
                        );

                if(original != null) {

                    Recommendation copy =
                            original.clone();

                    System.out.print(
                            "New audience: "
                    );

                    copy.setTargetAudience(
                            scanner.nextLine()
                    );

                    System.out.print(
                            "Add new book title: "
                    );

                    String title =
                            scanner.nextLine();

                    copy.addBook(
                            new Book(
                                    "Unknown Author",
                                    title,
                                    "Custom",
                                    2026
                            )
                    );

                    manager.addRecommendation(
                            copy
                    );

                    System.out.println(
                            "Recommendation cloned."
                    );
                }
            }

            else if(choice == 3) {

                System.out.println(
                        "Exiting..."
                );

                break;
            }
        }

        scanner.close();
    }
}
