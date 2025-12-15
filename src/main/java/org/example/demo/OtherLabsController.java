package org.example.demo;

import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;
import javafx.scene.paint.Color;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.net.URL;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ResourceBundle;

public class OtherLabsController implements Initializable {

    @FXML
    private DatePicker myDatePicker;
    @FXML
    private Label dateLabel;

    @FXML
    private ColorPicker myColorPicker;
    @FXML
    private VBox scenePane;

//    @FXML
//    private Slider mySlider;
//    @FXML
//    private Label sliderLabel;
    private int score;

    @FXML
    private ImageView imageView;

    @FXML
    private MediaView mediaView;
    @FXML
    private Button playButton;
    @FXML
    private Button pauseButton;
    @FXML
    private Button resetButton;
    @FXML
    private Slider volume;
    @FXML
    private Label volumeLabel;


    private MediaPlayer mediaPlayer;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

//        mySlider.valueProperty().addListener(
//                (observable, oldValue, newValue) -> {
//                    score = newValue.intValue();
//                    sliderLabel.setText(score + " балів");
//                }
//        );

        volume.valueProperty().addListener(new ChangeListener<Number>() {
            @Override
            public void changed(ObservableValue<? extends Number> observableValue,
                                Number oldValue, Number newValue) {

                if (mediaPlayer != null) {
                    mediaPlayer.setVolume(volume.getValue() * 0.01);
                }

                score = newValue.intValue();
                volumeLabel.setText(score + "% гучності");
            }
        });

//        File file = new File("video.mp4");
//        if (file.exists()) {
//            Media media = new Media(file.toURI().toString());
//            mediaPlayer = new MediaPlayer(media);
//            mediaView.setMediaPlayer(mediaPlayer);
//        } else {
//            System.out.println("video.mp4 не знайдено");
//        }
    }

    @FXML
    void getDate(ActionEvent event) {
        LocalDate myDate = myDatePicker.getValue();
        if (myDate != null) {
            String formatted =
                    myDate.format(DateTimeFormatter.ofPattern("dd.MM.yyyy"));
            dateLabel.setText(formatted);
        }
    }

    @FXML
    void changeColor(ActionEvent event) {
        Color myColor = myColorPicker.getValue();
        scenePane.setBackground(
                new Background(new BackgroundFill(myColor, null, null))
        );
    }

//    @FXML
//    void openFile(ActionEvent event) {
//
//        FileChooser fileChooser = new FileChooser();
//        fileChooser.setTitle("Get image");
//
//        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("image", "*.png"));
//        Stage stage = (Stage) scenePane.getScene().getWindow();
//
//        File file = fileChooser.showOpenDialog(stage);
//
//        if (file != null) {
//            imageView.setImage(
//                    new Image(file.toURI().toString())
//            );
//        }
//    }

    @FXML
    void openVideo(ActionEvent event) {

        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Виберіть відео");

        fileChooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter(
                        "Video files", "*.mp4"
                )
        );

        Stage stage = (Stage) scenePane.getScene().getWindow();
        File file = fileChooser.showOpenDialog(stage);

        if (file != null) {

            if (mediaPlayer != null) {
                mediaPlayer.stop();
            }

            Media media = new Media(file.toURI().toString());
            mediaPlayer = new MediaPlayer(media);
            mediaView.setMediaPlayer(mediaPlayer);
        }
    }


    @FXML
    void playButton_method(ActionEvent event) {
        if (mediaPlayer != null) mediaPlayer.play();
    }

    @FXML
    void pauseButton_method(ActionEvent event) {
        if (mediaPlayer != null) mediaPlayer.pause();
    }

    @FXML
    void resetButton_method(ActionEvent event) {
        if (mediaPlayer != null) {
            mediaPlayer.seek(javafx.util.Duration.ZERO);
            mediaPlayer.play();
        }
    }
}
