import javafx.application.Application;
import javafx.stage.Stage;

public class Main
        extends Application {

    @Override
    public void start(
            Stage primaryStage) {

        ChatMediator mediator =
                new ChatServerMediator();

        ChatClientController alice =
                new ChatClientController(
                        "Alice",
                        mediator
                );

        ChatClientController bob =
                new ChatClientController(
                        "Bob",
                        mediator
                );

        ChatClientController charlie =
                new ChatClientController(
                        "Charlie",
                        mediator
                );

        mediator.registerClient(alice);
        mediator.registerClient(bob);
        mediator.registerClient(charlie);

        ChatClientWindow aliceWindow =
                new ChatClientWindow(
                        new Stage(),
                        alice,
                        new String[]{
                                "Bob",
                                "Charlie"
                        });

        ChatClientWindow bobWindow =
                new ChatClientWindow(
                        new Stage(),
                        bob,
                        new String[]{
                                "Alice",
                                "Charlie"
                        });

        ChatClientWindow charlieWindow =
                new ChatClientWindow(
                        new Stage(),
                        charlie,
                        new String[]{
                                "Alice",
                                "Bob"
                        });

        alice.setWindow(
                aliceWindow);

        bob.setWindow(
                bobWindow);

        charlie.setWindow(
                charlieWindow);
    }

    public static void main(
            String[] args) {

        launch(args);
    }
}