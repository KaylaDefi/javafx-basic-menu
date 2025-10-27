import java.io.*;
import java.time.LocalDateTime;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class MenuApplication extends Application {
    private TextArea textArea = new TextArea();
    private Color randomColor = Color.hsb(Math.random() * 360, 0.8, 0.8);

    @Override
    public void start(Stage stage) {
        MenuBar bar = new MenuBar();
        Menu menu = new Menu("Options");

        MenuItem showTime = new MenuItem("Show Date & Time");
        MenuItem saveLog  = new MenuItem("Save to log.txt");
        MenuItem changeBg = new MenuItem("Change Background: " + toHex(randomColor));
        MenuItem exit     = new MenuItem("Exit");

        menu.getItems().addAll(showTime, saveLog, changeBg, exit);
        bar.getMenus().add(menu);

        VBox root = new VBox(bar, textArea);
        Scene scene = new Scene(root, 600, 400);

        showTime.setOnAction(e -> textArea.appendText("Now: " + LocalDateTime.now() + "\n"));
        saveLog.setOnAction(e -> { try { new FileWriter("log.txt").write(textArea.getText()); } catch (Exception ex) {} });
        changeBg.setOnAction(e -> root.setBackground(new Background(new BackgroundFill(randomColor, null, null))));
        exit.setOnAction(e -> stage.close());

        stage.setScene(scene);
        stage.setTitle("JavaFX Simple Menu App");
        stage.show();
    }

    private static String toHex(Color c) {
        return String.format("#%02X%02X%02X", (int)(c.getRed()*255), (int)(c.getGreen()*255), (int)(c.getBlue()*255));
    }

    public static void main(String[] args) { launch(args); }
}
