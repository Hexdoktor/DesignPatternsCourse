import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class ChatClientWindow {

    private TextArea messageArea;
    private TextField messageField;
    private ComboBox<String> recipients;

    public ChatClientWindow(
            Stage stage,
            ChatClientController controller,
            String[] usernames) {

        messageArea = new TextArea();
        messageArea.setEditable(false);

        messageField = new TextField();

        recipients = new ComboBox<>();
        recipients.getItems().addAll(usernames);

        Button sendButton =
                new Button("Send");

        sendButton.setOnAction(event -> {

            String recipient =
                    recipients.getValue();

            String message =
                    messageField.getText();

            controller.sendMessage(
                    recipient,
                    message
            );

            messageField.clear();
        });

        VBox layout =
                new VBox(
                        10,
                        messageArea,
                        recipients,
                        messageField,
                        sendButton
                );

        stage.setTitle(
                controller.getUsername()
        );

        stage.setScene(
                new Scene(
                        layout,
                        400,
                        300
                )
        );

        stage.show();
    }

    public void showMessage(
            String text) {

        messageArea.appendText(
                text + "\n"
        );
    }
}