import java.util.HashMap;
import java.util.Map;

public class ChatServerMediator
        implements ChatMediator {

    private Map<String,
            ChatClientController>
            clients = new HashMap<>();

    @Override
    public void registerClient(
            ChatClientController client) {

        clients.put(
                client.getUsername(),
                client
        );
    }

    @Override
    public void sendMessage(
            String sender,
            String recipient,
            String message) {

        ChatClientController receiver =
                clients.get(recipient);

        if(receiver != null) {

            receiver.receiveMessage(
                    sender,
                    message
            );
        }
    }
}
