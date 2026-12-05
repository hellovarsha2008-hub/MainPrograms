package record;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.media.Media;
import javafx.scene.media.MediaException;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.File;
import java.util.Arrays;
import java.util.List;

public class main14 extends Application {

    private static final List<String> SUPPORTED_EXTENSIONS = Arrays.asList(
            ".mp4", ".m4v", ".mp3", ".wav", ".aiff", ".fxm", ".flv"
    );

    private MediaPlayer mediaPlayer;
    private MediaView mediaView;
    private Slider progressSlider;
    private Label timeLabel;
    private Label statusLabel;
    private boolean isSeeking = false;

    @Override
    public void start(Stage primaryStage) {
        mediaView = new MediaView();
        mediaView.setPreserveRatio(true);

        StackPane videoContainer = new StackPane(mediaView);
        videoContainer.setStyle("-fx-background-color: #121212;");
        mediaView.fitWidthProperty().bind(videoContainer.widthProperty());
        mediaView.fitHeightProperty().bind(videoContainer.heightProperty());

        progressSlider = new Slider(0, 100, 0);
        progressSlider.setDisable(true);
        timeLabel = new Label("00:00 / 00:00");
        timeLabel.setStyle("-fx-font-weight: bold;");

        progressSlider.setOnMousePressed(e -> isSeeking = true);
        progressSlider.setOnMouseDragged(e -> {
            if (mediaPlayer != null && mediaPlayer.getTotalDuration() != null) {
                timeLabel.setText(formatTime(Duration.seconds(progressSlider.getValue()))
                        + " / " + formatTime(mediaPlayer.getTotalDuration()));
            }
        });
        progressSlider.setOnMouseReleased(e -> {
            if (mediaPlayer != null) {
                mediaPlayer.seek(Duration.seconds(progressSlider.getValue()));
            }
            isSeeking = false;
        });

        HBox sliderBox = new HBox(10, progressSlider, timeLabel);
        sliderBox.setAlignment(Pos.CENTER);
        sliderBox.setPadding(new Insets(6, 15, 2, 15));
        HBox.setHgrow(progressSlider, Priority.ALWAYS);

        Button loadBtn = new Button("Load Media...");
        Button testInvalidBtn = new Button("Test Invalid Path");
        Button playBtn = new Button("Play");
        Button pauseBtn = new Button("Pause");
        Button stopBtn = new Button("Stop");

        loadBtn.setStyle("-fx-background-color: #1565c0; -fx-text-fill: white; -fx-font-weight: bold;");
        testInvalidBtn.setStyle("-fx-background-color: #6a1b9a; -fx-text-fill: white; -fx-font-weight: bold;");
        playBtn.setStyle("-fx-background-color: #2e7d32; -fx-text-fill: white; -fx-font-weight: bold;");
        pauseBtn.setStyle("-fx-background-color: #f9a825; -fx-text-fill: black; -fx-font-weight: bold;");
        stopBtn.setStyle("-fx-background-color: #c62828; -fx-text-fill: white; -fx-font-weight: bold;");

        loadBtn.setOnAction(e -> {
            FileChooser chooser = new FileChooser();
            chooser.setTitle("Select Media File");
            chooser.getExtensionFilters().addAll(
                    new FileChooser.ExtensionFilter("All Files (*.*)", "*.*"),
                    new FileChooser.ExtensionFilter("Media Files", "*.mp4", "*.mp3", "*.wav", "*.m4v")
            );
            File file = chooser.showOpenDialog(primaryStage);
            if (file != null) {
                loadMediaFile(file);
            }
        });

        testInvalidBtn.setOnAction(e -> {
            File missingFile = new File("non_existent_directory/missing_sample_video.mp4");
            loadMediaFile(missingFile);
        });

        playBtn.setOnAction(e -> {
            if (mediaPlayer == null) {
                updateStatus("IDLE (No media loaded)", false);
                return;
            }
            mediaPlayer.play();
            updateStatus("PLAYING", false);
        });

        pauseBtn.setOnAction(e -> {
            if (mediaPlayer == null) {
                updateStatus("IDLE (Stopped — no media loaded)", false);
                return;
            }
            MediaPlayer.Status status = mediaPlayer.getStatus();
            if (status == MediaPlayer.Status.PLAYING) {
                mediaPlayer.pause();
                updateStatus("PAUSED", false);
            } else {
                updateStatus(status.toString(), false);
            }
        });

        stopBtn.setOnAction(e -> {
            if (mediaPlayer == null) {
                updateStatus("STOPPED (No media loaded)", false);
                return;
            }
            mediaPlayer.stop();
            mediaPlayer.seek(Duration.ZERO);
            progressSlider.setValue(0);
            Duration total = mediaPlayer.getTotalDuration();
            timeLabel.setText("00:00 / " + (total != null ? formatTime(total) : "00:00"));
            updateStatus("STOPPED", false);
        });

        statusLabel = new Label("Status: IDLE | Ready — Load a media file to begin");
        statusLabel.setStyle("-fx-font-size: 13px; -fx-font-weight: bold; -fx-padding: 6 10 8 10;");

        HBox controls = new HBox(12, loadBtn, testInvalidBtn, playBtn, pauseBtn, stopBtn);
        controls.setAlignment(Pos.CENTER);
        controls.setPadding(new Insets(8));

        VBox bottomBox = new VBox(4, sliderBox, controls, statusLabel);
        bottomBox.setAlignment(Pos.CENTER);
        bottomBox.setStyle("-fx-background-color: #f4f6f8; -fx-border-color: #d0d7de; -fx-border-width: 1 0 0 0;");

        BorderPane root = new BorderPane();
        root.setCenter(videoContainer);
        root.setBottom(bottomBox);

        Scene scene = new Scene(root, 960, 620);
        primaryStage.setTitle("VARSHA S S 2117250020494");
        primaryStage.setScene(scene);
        primaryStage.setOnCloseRequest(e -> disposeCurrentPlayer());
        primaryStage.show();
    }

    private void loadMediaFile(File file) {
        disposeCurrentPlayer();

        if (file == null || !file.exists() || !file.isFile()) {
            updateStatus("Error: Unable to load media file.", true);
            return;
        }

        String lowerName = file.getName().toLowerCase();
        boolean isSupported = SUPPORTED_EXTENSIONS.stream().anyMatch(lowerName::endsWith);
        if (!isSupported) {
            updateStatus("Error: Unsupported media format (" + file.getName() + ").", true);
            return;
        }

        try {
            Media media = new Media(file.toURI().toString());
            media.setOnError(() -> updateStatus("Error: Unable to load media file.", true));

            mediaPlayer = new MediaPlayer(media);
            mediaView.setMediaPlayer(mediaPlayer);

            mediaPlayer.setOnError(() -> {
                MediaException ex = mediaPlayer.getError();
                String msg = (ex != null && ex.getType() == MediaException.Type.MEDIA_UNSUPPORTED)
                        ? "Error: Unsupported media format."
                        : "Error: Unable to load media file.";
                updateStatus(msg, true);
            });

            mediaPlayer.setOnReady(() -> {
                Duration total = mediaPlayer.getTotalDuration();
                progressSlider.setDisable(false);
                progressSlider.setMin(0);
                progressSlider.setMax(total.toSeconds());
                progressSlider.setValue(0);
                timeLabel.setText("00:00 / " + formatTime(total));
                updateStatus("READY (" + file.getName() + ")", false);
            });

            mediaPlayer.currentTimeProperty().addListener((obs, oldTime, newTime) -> {
                if (!isSeeking && newTime != null) {
                    progressSlider.setValue(newTime.toSeconds());
                    Duration total = mediaPlayer.getTotalDuration();
                    if (total != null) {
                        timeLabel.setText(formatTime(newTime) + " / " + formatTime(total));
                    }
                }
            });

            mediaPlayer.statusProperty().addListener((obs, oldStatus, newStatus) -> {
                if (newStatus != MediaPlayer.Status.HALTED && newStatus != MediaPlayer.Status.UNKNOWN) {
                    updateStatus(newStatus.toString(), false);
                }
            });

            mediaPlayer.setOnEndOfMedia(() -> {
                mediaPlayer.stop();
                mediaPlayer.seek(Duration.ZERO);
                progressSlider.setValue(0);
                updateStatus("STOPPED (End of Media)", false);
            });

        } catch (Exception ex) {
            updateStatus("Error: Unable to load media file.", true);
        }
    }

    private void disposeCurrentPlayer() {
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            mediaPlayer.dispose();
            mediaPlayer = null;
        }
        mediaView.setMediaPlayer(null);
        progressSlider.setValue(0);
        progressSlider.setDisable(true);
        timeLabel.setText("00:00 / 00:00");
    }

    private void updateStatus(String text, boolean isError) {
        if (isError) {
            statusLabel.setStyle("-fx-font-size: 13px; -fx-font-weight: bold; -fx-text-fill: #c62828; -fx-padding: 6 10 8 10;");
            statusLabel.setText(text);
        } else {
            statusLabel.setStyle("-fx-font-size: 13px; -fx-font-weight: bold; -fx-text-fill: #111111; -fx-padding: 6 10 8 10;");
            statusLabel.setText("Status: " + text);
        }
    }

    private String formatTime(Duration duration) {
        if (duration == null || duration.isUnknown() || duration.isIndefinite()) {
            return "00:00";
        }
        int totalSeconds = (int) Math.floor(duration.toSeconds());
        int hours = totalSeconds / 3600;
        int minutes = (totalSeconds % 3600) / 60;
        int seconds = totalSeconds % 60;
        if (hours > 0) {
            return String.format("%d:%02d:%02d", hours, minutes, seconds);
        }
        return String.format("%02d:%02d", minutes, seconds);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
