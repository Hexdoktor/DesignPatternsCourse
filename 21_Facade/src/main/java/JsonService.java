import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

public class JsonService {

    public String getAttributeValue(
            String json,
            String attributeName)
            throws Exception {

        JSONParser parser =
                new JSONParser();

        JSONObject object =
                (JSONObject) parser.parse(
                        json
                );

        Object value =
                object.get(attributeName);

        if(value == null) {

            throw new IllegalArgumentException(
                    "Attribute not found: "
                            + attributeName
            );
        }

        return value.toString();
    }
}