import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class HttpService {

    public String sendGetRequest(
            String urlString)
            throws IOException {

        URL url = new URL(urlString);

        HttpURLConnection connection =
                (HttpURLConnection)
                        url.openConnection();

        connection.setRequestMethod(
                "GET"
        );

        try(BufferedReader reader =
                    new BufferedReader(
                            new InputStreamReader(
                                    connection
                                            .getInputStream()
                            )
                    )) {

            StringBuilder result =
                    new StringBuilder();

            String line;

            while((line = reader.readLine())
                    != null) {

                result.append(line);
            }

            return result.toString();
        }

        finally {
            connection.disconnect();
        }
    }
}