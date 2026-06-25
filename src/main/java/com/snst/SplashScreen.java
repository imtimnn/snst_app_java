/**
 * Màn hình Splash — hiện logo 2 giây trước khi vào Login
 *
 * @since   1.2.0
 * @package com.snst
 * @author  triti
 */
package com.snst;

import javafx.animation.FadeTransition;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.util.Duration;

public class SplashScreen {

    private static final double SPLASH_TIME = 2.0;
    private Stage splashStage;

    /**
     * Hiển thị splash screen rồi gọi callback khi xong
     *
     * @since 1.2.0
     * @param appIcon    Icon của ứng dụng
     * @param onFinished Hàm được gọi sau khi splash kết thúc
     */
    public void show(Image appIcon, Runnable onFinished) {
        splashStage = new Stage();
        splashStage.initStyle(StageStyle.UNDECORATED);
        splashStage.setWidth(500);
        splashStage.setHeight(400);
        splashStage.getIcons().add(appIcon);

        VBox root = buildLayout();

        Scene scene = new Scene(root);
        scene.setFill(Color.web("#0D1B2A"));

        splashStage.setScene(scene);
        splashStage.centerOnScreen();
        splashStage.show();

        // Fade in rồi chạy tiến trình
        animateProgress(root, onFinished);
    }

    private VBox buildLayout() {
        VBox layout = new VBox(16);
        layout.setStyle("-fx-background-color: #0D1B2A;");

        // Vùng logo căn giữa chiếm hết không gian
        StackPane logoArea = new StackPane();
        VBox.setVgrow(logoArea, Priority.ALWAYS);

        Image     logoImage = new Image(getClass().getResourceAsStream("/images/logo_rm_bkgr_white.png"));
        ImageView logoView  = new ImageView(logoImage);
        logoView.setFitWidth(300);
        logoView.setFitHeight(300);
        logoView.setPreserveRatio(true);
        logoArea.getChildren().add(logoView);

        // Chữ Starting up...
        Label loading = new Label("Starting up...");
        loading.setFont(javafx.scene.text.Font.font("Arial", 16));
        loading.setStyle("-fx-text-fill: #FFFFFF;");
        loading.setAlignment(Pos.CENTER);
        loading.setMaxWidth(Double.MAX_VALUE);

        // Thanh tiến trình
        ProgressBar progressBar = new ProgressBar(0);
        progressBar.setPrefWidth(340);
        progressBar.setPrefHeight(6);
        progressBar.setId("progressBar");
        progressBar.setStyle(
            "-fx-accent: #C62828;" +
            "-fx-background-color: #1E3A5F;" +
            "-fx-background-radius: 4;" +
            "-fx-background-insets: 0;"
        );

        // Label phần trăm
        Label percentLabel = new Label("0%");
        percentLabel.setFont(javafx.scene.text.Font.font("Arial", 12));
        percentLabel.setStyle("-fx-text-fill: #8899AA;");
        percentLabel.setAlignment(Pos.CENTER);
        percentLabel.setMaxWidth(Double.MAX_VALUE);
        percentLabel.setId("percentLabel");

        VBox bottomArea = new VBox(8);
        bottomArea.setAlignment(Pos.BOTTOM_CENTER);
        bottomArea.setPadding(new Insets(0, 0, 24, 0));
        bottomArea.getChildren().addAll(loading, progressBar, percentLabel);

        layout.setAlignment(Pos.BOTTOM_CENTER);
        layout.getChildren().addAll(logoArea, bottomArea);
        return layout;
    }

    /**
     * Chạy animation thanh tiến trình từ 0% đến 100%
     *
     * @since 1.2.0
     * @param root       Layout chứa progressBar và percentLabel
     * @param onFinished Hàm gọi khi tiến trình xong
     */
    private void animateProgress(VBox root, Runnable onFinished) {
        ProgressBar progressBar  = (ProgressBar) root.lookup("#progressBar");
        Label       percentLabel = (Label) root.lookup("#percentLabel");

        int    steps    = 100;
        double stepTime = (SPLASH_TIME * 1000) / steps;

        Timeline timeline = new Timeline();

        for (int i = 1; i <= steps; i++) {
            double percent = i / 100.0;
            int    pctInt  = i;

            KeyFrame frame = new KeyFrame(
                Duration.millis(stepTime * i),
                e -> {
                    progressBar.setProgress(percent);
                    percentLabel.setText(pctInt + "%");

                    if (pctInt == 100) {
                        closeSplash(root, onFinished);
                    }
                }
            );
            timeline.getKeyFrames().add(frame);
        }

        // Fade in rồi bắt đầu chạy tiến trình
        FadeTransition fadeIn = new FadeTransition(Duration.millis(600), root);
        fadeIn.setFromValue(0.0);
        fadeIn.setToValue(1.0);
        fadeIn.setOnFinished(e -> timeline.play());
        fadeIn.play();
    }

    private void closeSplash(VBox root, Runnable onFinished) {
        FadeTransition fadeOut = new FadeTransition(Duration.millis(400), root);
        fadeOut.setFromValue(1.0);
        fadeOut.setToValue(0.0);
        fadeOut.setOnFinished(e -> {
            splashStage.close();
            onFinished.run();
        });
        fadeOut.play();
    }
}