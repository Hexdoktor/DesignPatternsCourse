import java.io.IOException;

public class ApiFacade {

    private HttpService httpService;
    private JsonService jsonService;

    public ApiFacade() {

        httpService =
                new HttpService();

        jsonService =
                new JsonService();
    }

    public String
    getAttributeValueFromJson(
            String urlString,
            String attributeName)
            throws IllegalArgumentException,
            IOException {

        try {

            String json =
                    httpService
                            .sendGetRequest(
                                    urlString
                            );

            return jsonService
                    .getAttributeValue(
                            json,
                            attributeName
                    );
        }

        catch(IllegalArgumentException e) {

            throw e;
        }

        catch(IOException e) {

            throw e;
        }

        catch(Exception e) {

            throw new IOException(
                    "Failed to process JSON",
                    e
            );
        }
    }
}