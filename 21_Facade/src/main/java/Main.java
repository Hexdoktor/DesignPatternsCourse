import java.io.IOException;

public class Main {

    public static void main(
            String[] args) {

        ApiFacade facade =
                new ApiFacade();

        try {

            System.out.println(
                    "===== CHUCK NORRIS ====="
            );

            String joke =
                    facade
                            .getAttributeValueFromJson(
                                    "https://api.chucknorris.io/jokes/random",
                                    "value"
                            );

            System.out.println(
                    joke
            );

            System.out.println(
                    "\n===== FX RATES ====="
            );

            String date =
                    facade
                            .getAttributeValueFromJson(
                                    "https://api.fxratesapi.com/latest",
                                    "date"
                            );

            System.out.println(
                    "Date: "
                            + date
            );
        }

        catch(IOException e) {

            System.out.println(
                    "I/O Error: "
                            + e.getMessage()
            );
        }

        catch(IllegalArgumentException e) {

            System.out.println(
                    "Attribute Error: "
                            + e.getMessage()
            );
        }
    }
}