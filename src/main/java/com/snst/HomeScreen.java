/**
 * Màn hình Home — trang chính sau khi đăng nhập
 *
 * @since   1.0.0
 * @package com.snst
 * @author  triti
 */
package com.snst;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;

public class HomeScreen {

    /**
     * Hiển thị màn hình home
     *
     * @since 1.0.0
     * @param stage Cửa sổ chính của app
     */
    public void show(Stage stage) {
        stage.setTitle("SNST VietNam | Home");
        stage.setWidth(1280);
        stage.setHeight(780);
        stage.setMinWidth(900);
        stage.setMinHeight(600);
        stage.centerOnScreen();

        StackPane root = buildRoot();
        stage.setScene(new Scene(root));
        stage.show();
    }

    /**
     * Xây dựng layout — ảnh nền + overlay + chữ Homepage
     *
     * @since 1.0.0
     */
    private StackPane buildRoot() {
        StackPane root = new StackPane();

        // Lớp 1: Ảnh nền homepage
        ImageView bgView = buildBackground(root);

        // Lớp 2: Overlay mờ nhẹ
        StackPane overlay = new StackPane();
        overlay.setStyle("-fx-background-color: rgba(0,0,0,0.35);");

        // Lớp 3: Nội dung — nút Back + chữ Homepage góc trên trái
        VBox topArea = new VBox(12);
        topArea.setPadding(new Insets(32, 0, 0, 40));
        StackPane.setAlignment(topArea, Pos.TOP_LEFT);

        Button backBtn = new Button("← Back");
        backBtn.setFont(Font.font("Arial", FontWeight.BOLD, 13));
        backBtn.setStyle(
            "-fx-background-color: rgba(255,255,255,0.15);" +
            "-fx-text-fill: white;" +
            "-fx-background-radius: 8;" +
            "-fx-cursor: hand;" +
            "-fx-padding: 8 16 8 16;"
        );
        backBtn.setOnMouseEntered(e -> backBtn.setStyle(
            "-fx-background-color: rgba(255,255,255,0.25);" +
            "-fx-text-fill: white;" +
            "-fx-background-radius: 8;" +
            "-fx-cursor: hand;" +
            "-fx-padding: 8 16 8 16;"
        ));
        backBtn.setOnMouseExited(e -> backBtn.setStyle(
            "-fx-background-color: rgba(255,255,255,0.15);" +
            "-fx-text-fill: white;" +
            "-fx-background-radius: 8;" +
            "-fx-cursor: hand;" +
            "-fx-padding: 8 16 8 16;"
        ));
        backBtn.setOnAction(e -> goBack(backBtn));

        Label title = new Label("Homepage");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 40));
        title.setStyle("-fx-text-fill: white;");

        topArea.getChildren().addAll(backBtn, title);

        root.getChildren().addAll(bgView, overlay, topArea);
        return root;
    }

    private ImageView buildBackground(StackPane root) {
        Image     bgImage = new Image(getClass().getResourceAsStream("/images/homepage.jpg"));
        ImageView bgView  = new ImageView(bgImage);
        bgView.setPreserveRatio(false);
        bgView.setSmooth(true);
        bgView.fitWidthProperty().bind(root.widthProperty());
        bgView.fitHeightProperty().bind(root.heightProperty());
        return bgView;
    }

    private void goBack(Button backBtn) {
    Stage stage = (Stage) backBtn.getScene().getWindow();
    LoginScreen login = new LoginScreen();
    login.show(stage);
}
}