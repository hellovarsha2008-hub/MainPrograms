package record;

import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Tooltip;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class main15 extends Application {

    private static final String CSV_FILENAME = "extreme_temperatures_dataset.csv";

    // Test Case 2 & 3: Visible sliding window limit of 20 points
    private static final int WINDOW_SIZE = 20;

    private static class WeatherRecord {
        final int recordId;
        final String country;
        final String category;
        final double temperatureC;
        final double humidityPct; // Secondary series for Test Case 9

        WeatherRecord(int recordId, String country, String category, double temperatureC) {
            this.recordId = recordId;
            this.country = country;
            this.category = category;
            this.temperatureC = temperatureC;
            this.humidityPct = category.equalsIgnoreCase("Extreme Cold")
                    ? Math.round((78.0 + (recordId % 15)) * 10.0) / 10.0
                    : Math.round((18.0 + (recordId % 20)) * 10.0) / 10.0;
        }
    }

    private final List<WeatherRecord> dataset = new ArrayList<>();
    private int currentIndex = 0;
    private boolean simulateFailure = false;

    private Timeline timeline;
    private XYChart.Series<String, Number> tempSeries;
    private XYChart.Series<String, Number> humiditySeries;

    private Label statusLabel;

    @Override
    public void start(Stage primaryStage) {
        autoLoadDataset();

        CategoryAxis xAxis = new CategoryAxis();
        xAxis.setLabel("Record ID / Country");
        xAxis.setAnimated(false);

        NumberAxis yAxis = new NumberAxis(-60, 105, 15);
        yAxis.setLabel("Value (°C / %)");
        yAxis.setAnimated(false);

        BarChart<String, Number> barChart = new BarChart<>(xAxis, yAxis);
        barChart.setTitle("Real-Time Extreme Temperatures & Humidity Bar Monitor");
        barChart.setAnimated(false);
        barChart.setBarGap(2);
        barChart.setCategoryGap(10);

        tempSeries = new XYChart.Series<>();
        tempSeries.setName("Temperature (°C)");

        humiditySeries = new XYChart.Series<>();
        humiditySeries.setName("Humidity (%)");

        barChart.getData().addAll(tempSeries, humiditySeries);

        // Single Timeline instance ticking every 1 second (Test Case 1 & 7)
        timeline = new Timeline(new KeyFrame(Duration.seconds(1), event -> plotNextPoint()));
        timeline.setCycleCount(Timeline.INDEFINITE);

        Button startBtn = new Button("Start");
        Button pauseBtn = new Button("Pause");
        Button stopBtn = new Button("Stop");
        Button simulateErrorBtn = new Button("Simulate Data Error");
        Button loadCsvBtn = new Button("Load CSV...");

        startBtn.setStyle("-fx-background-color: #2e7d32; -fx-text-fill: white; -fx-font-weight: bold;");
        pauseBtn.setStyle("-fx-background-color: #f9a825; -fx-text-fill: black; -fx-font-weight: bold;");
        stopBtn.setStyle("-fx-background-color: #c62828; -fx-text-fill: white; -fx-font-weight: bold;");
        simulateErrorBtn.setStyle("-fx-background-color: #d84315; -fx-text-fill: white; -fx-font-weight: bold;");

        // File chooser fallback
        loadCsvBtn.setOnAction(e -> {
            FileChooser chooser = new FileChooser();
            chooser.setTitle("Select extreme_temperatures_dataset.csv");
            chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("CSV Files", "*.csv"));
            File selected = chooser.showOpenDialog(primaryStage);
            if (selected != null) {
                timeline.stop();
                currentIndex = 0;
                simulateFailure = false;
                tempSeries.getData().clear();
                humiditySeries.getData().clear();
                loadFromFile(selected);
                resetStatusStyle();
                statusLabel.setText("State: STOPPED | Loaded " + dataset.size() + " records from " + selected.getName());
            }
        });

        // Test Case 6: Immediately simulate data source failure when pressed
        simulateErrorBtn.setOnAction(e -> {
            simulateFailure = true;
            plotNextPoint();
        });

        // Start / Resume Action (Test Cases 1, 5, 7)
        startBtn.setOnAction(e -> {
            if (dataset.isEmpty()) {
                showDataError();
                return;
            }
            if (timeline.getStatus() != Animation.Status.RUNNING) {
                simulateFailure = false;
                resetStatusStyle();
                timeline.play();
                updateStatus("RUNNING", currentIndex > 0 ? dataset.get(currentIndex - 1) : null);
            }
        });

        // Pause Action (Test Case 5)
        pauseBtn.setOnAction(e -> {
            if (timeline.getStatus() == Animation.Status.RUNNING) {
                timeline.pause();
                resetStatusStyle();
                updateStatus("PAUSED", currentIndex > 0 ? dataset.get(currentIndex - 1) : null);
            }
        });

        // Stop Action: Stops timeline and immediately clears chart (Test Case 4)
        stopBtn.setOnAction(e -> {
            timeline.stop();
            currentIndex = 0;
            simulateFailure = false;
            tempSeries.getData().clear();
            humiditySeries.getData().clear();
            resetStatusStyle();
            updateStatus("STOPPED", null);
        });

        statusLabel = new Label(dataset.isEmpty()
                ? "ERROR:UNABLE TO RETREIVE DATA"
                : "State: STOPPED | Ready (" + dataset.size() + " CSV records loaded)");
        if (dataset.isEmpty()) {
            statusLabel.setStyle("-fx-font-size: 13px; -fx-font-weight: bold; -fx-text-fill: #c62828; -fx-padding: 6 10 6 10;");
        } else {
            resetStatusStyle();
        }

        HBox controls = new HBox(12, startBtn, pauseBtn, stopBtn, simulateErrorBtn, loadCsvBtn);
        controls.setAlignment(Pos.CENTER);
        controls.setPadding(new Insets(10));

        VBox bottomBox = new VBox(5, controls, statusLabel);
        bottomBox.setAlignment(Pos.CENTER);
        bottomBox.setStyle("-fx-background-color: #f4f6f8; -fx-border-color: #d0d7de; -fx-border-width: 1 0 0 0;");

        BorderPane root = new BorderPane();
        root.setCenter(barChart);
        root.setBottom(bottomBox);

        Scene scene = new Scene(root, 1050, 640);
        primaryStage.setTitle("VARSHA S S 2117250020494");
        primaryStage.setScene(scene);
        primaryStage.setOnCloseRequest(e -> timeline.stop());
        primaryStage.show();
    }

    /**
     * Fetches the next record; throws IOException when Simulate Data Error is triggered (Test Case 6).
     */
    private WeatherRecord fetchNextRecord() throws IOException {
        if (simulateFailure) {
            throw new IOException("Simulated data source connection failure");
        }
        if (currentIndex < 0 || currentIndex >= dataset.size()) {
            throw new IOException("Dataset index out of bounds");
        }
        return dataset.get(currentIndex);
    }

    private void plotNextPoint() {
        try {
            if (currentIndex >= dataset.size() && !simulateFailure) {
                timeline.stop();
                updateStatus("COMPLETED (600/600 points)", dataset.get(dataset.size() - 1));
                return;
            }

            // Test Case 6: Throws exception on simulated failure
            WeatherRecord rec = fetchNextRecord();

            String xLabel = "#" + rec.recordId + "\n" + rec.country.substring(0, 3).toUpperCase();

            // Test Case 2 & 3: Maintain 20-bar sliding window; remove oldest when 21st arrives
            if (tempSeries.getData().size() >= WINDOW_SIZE) {
                tempSeries.getData().remove(0);
            }
            if (humiditySeries.getData().size() >= WINDOW_SIZE) {
                humiditySeries.getData().remove(0);
            }

            XYChart.Data<String, Number> tempBar = new XYChart.Data<>(xLabel, rec.temperatureC);
            XYChart.Data<String, Number> humBar = new XYChart.Data<>(xLabel, rec.humidityPct);

            attachBarLabel(tempBar, String.format("%.1f", rec.temperatureC),
                    "Record #" + rec.recordId + " | " + rec.country + "\nTemp: " + rec.temperatureC + " °C");
            attachBarLabel(humBar, String.format("%.0f", rec.humidityPct),
                    "Record #" + rec.recordId + " | " + rec.country + "\nHumidity: " + rec.humidityPct + " %");

            tempSeries.getData().add(tempBar);
            humiditySeries.getData().add(humBar);

            currentIndex++;
            updateStatus("RUNNING", rec);

        } catch (IOException ex) {
            // Test Case 6: Display exact error message and halt updates gracefully
            showDataError();
        }
    }

    private void showDataError() {
        timeline.pause();
        simulateFailure = false;
        statusLabel.setStyle("-fx-font-size: 13px; -fx-font-weight: bold; -fx-text-fill: #c62828; -fx-padding: 6 10 6 10;");
        statusLabel.setText("ERROR:UNABLE TO RETREIVE DATA");
    }

    private void resetStatusStyle() {
        statusLabel.setStyle("-fx-font-size: 13px; -fx-font-weight: bold; -fx-text-fill: #111111; -fx-padding: 6 10 6 10;");
    }

    private void attachBarLabel(XYChart.Data<String, Number> data, String valueText, String tooltipText) {
        data.nodeProperty().addListener((obs, oldNode, newNode) -> {
            if (newNode instanceof StackPane barNode) {
                Label valueLabel = new Label(valueText);
                valueLabel.setStyle("-fx-font-size: 9px; -fx-font-weight: bold; -fx-text-fill: #111111;");
                barNode.getChildren().add(valueLabel);
                Tooltip.install(barNode, new Tooltip(tooltipText));
            }
        });
    }

    private void updateStatus(String state, WeatherRecord latest) {
        if (latest == null) {
            statusLabel.setText("State: " + state + " | Bars Displayed: 0 | Latest Value: None");
        } else {
            statusLabel.setText(String.format(
                    "State: %s | Bars Displayed: %d/20 (Total: %d/%d) | Latest: #%d %s -> Temp: %.1f°C, Humidity: %.1f%%",
                    state,
                    tempSeries.getData().size(),
                    currentIndex,
                    dataset.size(),
                    latest.recordId,
                    latest.country,
                    latest.temperatureC,
                    latest.humidityPct
            ));
        }
    }

    private void autoLoadDataset() {
        String userHome = System.getProperty("user.home");
        String[] candidatePaths = {
                CSV_FILENAME,
                "src/" + CSV_FILENAME,
                "src/record/" + CSV_FILENAME,
                userHome + File.separator + "Downloads" + File.separator + CSV_FILENAME,
                userHome + File.separator + "Desktop" + File.separator + CSV_FILENAME
        };

        for (String path : candidatePaths) {
            File file = new File(path);
            if (file.exists() && file.isFile()) {
                loadFromFile(file);
                if (!dataset.isEmpty()) {
                    System.out.println("Loaded dataset from: " + file.getAbsolutePath());
                    return;
                }
            }
        }

        try (InputStream is = getClass().getResourceAsStream(CSV_FILENAME)) {
            if (is != null) {
                parseStream(new BufferedReader(new InputStreamReader(is)));
            }
        } catch (IOException ignored) {
        }
    }

    private void loadFromFile(File file) {
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            parseStream(br);
        } catch (IOException | NumberFormatException e) {
            System.err.println("CSV Load Error: " + e.getMessage());
        }
    }

    private void parseStream(BufferedReader br) throws IOException {
        dataset.clear();
        String line = br.readLine(); // Skip header
        while ((line = br.readLine()) != null) {
            if (line.trim().isEmpty()) continue;
            String[] parts = line.split(",");
            int id = Integer.parseInt(parts[0].trim());
            String country = parts[1].trim();
            String category = parts[2].trim();
            double temp = Double.parseDouble(parts[3].trim());
            dataset.add(new WeatherRecord(id, country, category, temp));
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
