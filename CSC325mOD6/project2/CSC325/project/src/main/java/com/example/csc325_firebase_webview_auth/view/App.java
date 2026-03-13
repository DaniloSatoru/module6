package com.example.csc325_firebase_webview_auth.view;

import java.io.IOException;

import com.example.csc325_firebase_webview_auth.model.FirestoreContext;
import com.google.cloud.firestore.Firestore;
import com.google.firebase.auth.FirebaseAuth;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {


    public static Firestore fstore;
    public static FirebaseAuth fauth;
    public static Scene scene;

    @Override
    public void start(Stage primaryStage) throws Exception {

//this is test code under because  i was having issue with the connectvitiy for some reaSON

        System.out.println("=============================");
        System.out.println("Testing Firebase connection...");
        try {
            FirestoreContext ctx = new FirestoreContext();
            Firestore db = ctx.firebase();
            if (db != null) {
                System.out.println(" Firestore instance created!");
            } else {
                System.out.println(" Firestore returned null!");
            }
        } catch (Exception e) {
            System.out.println(" Firebase test FAILED: " + e.getMessage());
        }
        System.out.println("=============================");







        scene = new Scene(loadFXML("/files/SplashScreen.fxml"), 640, 400);
        primaryStage.setTitle("FSC CSC325 — Full Stack Project");
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.show();
    }

    public static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
        if (fxml.contains("AccessFBView")) {
            scene.getWindow().setWidth(960);
            scene.getWindow().setHeight(660);
            scene.getWindow().centerOnScreen();
        } else if (fxml.contains("Login") || fxml.contains("Register")) {
            scene.getWindow().setWidth(420);
            scene.getWindow().setHeight(560);
            scene.getWindow().centerOnScreen();
        }
    }

    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml));
        return fxmlLoader.load();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
