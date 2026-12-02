/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package login_launcher;

import Login.HelloFX;
import javafx.application.Application;
import javafx.stage.Stage;

/**
 * Minimal launcher to test the {@code Login} component JAR in isolation.
 * @author samuel
 * @version 1.0
 * @since 01/12/2026
 */
public class Login_Launcher extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        HelloFX logger = new HelloFX();
        
        HelloFX.isValidated.addListener((obs, oldValue, newValue) -> {

            if (Boolean.TRUE.equals(newValue)) {

                HelloFX.login_stage.close();

                System.out.println("User authenticated: " + HelloFX.isAuthenticated());

            }

        });
        
        try {
            logger.login();
        } catch (Exception e) {
            e.printStackTrace(System.out);
        }

    }
    
     /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }
    
}
