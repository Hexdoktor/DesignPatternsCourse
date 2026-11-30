public class ChatClientController {

    private String username;

    private ChatMediator mediator;

    private ChatClientWindow window;

    public ChatClientController(
            String username,
            ChatMediator mediator) {

        this.username = username;
        this.mediator = mediator;
    }

    public void setWindow(
            ChatClientWindow window) {

        this.window = window;
    }

    public String getUsername() {
        return username;
    }

    public void sendMessage(
            String recipient,
            String message) {

        mediator.sendMessage(
                username,
                recipient,
                message
        );

        window.showMessage(
                "To "
                        + recipient
                        + ": "
                        + message
        );
    }

    public void receiveMessage(
            String sender,
            String message) {

        window.showMessage(
                "From "
                        + sender
                        + ": "
                        + message
        );
    }
}