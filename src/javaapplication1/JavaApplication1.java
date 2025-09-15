package javaapplication1;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

/**
 *
 * @author 2494377
 */
public class JavaApplication1 extends Application {
    
    public static void main(String[] args) {
        launch(args);
    }
    
    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("User Registration Form");
        BorderPane root = new BorderPane();
        
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(10, 0, 0, 20));
        root.setCenter(grid);
        
        Label firstName = new Label("First Name:");
        grid.add(firstName, 0, 1);
        TextField firstNameTextField = new TextField();
        grid.add(firstNameTextField, 1, 1);
        
        Label lastName = new Label("Last Name:");
        grid.add(lastName, 0, 2);
        TextField lastNameTextField = new TextField();
        grid.add(lastNameTextField, 1, 2);
        
        Label email = new Label("Email:");
        grid.add(email, 0, 3);
        TextField emailTextField = new TextField();
        grid.add(emailTextField, 1, 3);
        
        Label password = new Label("Password:");
        grid.add(password, 0, 4);
        PasswordField passwordBox = new PasswordField();
        grid.add(passwordBox, 1, 4);
        
        Button register = new Button("Register");
        if (!firstNameTextField.getText().trim().isEmpty()) {
            register.setDisable(false);
        } else {
            register.setDisable(true);
        }
        
        
        Button clear = new Button("Clear");
        clear.setOnAction(e -> {
            firstNameTextField.clear();
            lastNameTextField.clear();
            emailTextField.clear();
            passwordBox.clear();
        });
        
        HBox hbox1 = new HBox(10);
        hbox1.getChildren().add(register);
        hbox1.getChildren().add(clear);
        grid.add(hbox1, 0, 5);
        
        Scene scene = new Scene(root, 350, 325);
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}
