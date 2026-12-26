package com.agrinexus.desktop;

import com.agrinexus.desktop.DesktopModels.AnalysisReportDto;
import com.agrinexus.desktop.DesktopModels.AnalysisRequestDto;
import com.agrinexus.desktop.DesktopModels.ConditionEvalDto;
import com.agrinexus.desktop.DesktopModels.CropDto;
import com.agrinexus.desktop.DesktopModels.DiagnosisDto;
import com.agrinexus.desktop.DesktopModels.HistoryDto;
import com.agrinexus.desktop.DesktopModels.RuleConditionDto;
import com.agrinexus.desktop.DesktopModels.RuleCreateDto;
import com.agrinexus.desktop.DesktopModels.RuleDto;
import com.agrinexus.desktop.DesktopModels.SymptomDto;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Dialog;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Separator;
import javafx.scene.control.SplitPane;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.TitledPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.net.URL;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

public class AgriNexusDesktopApp extends Application {

    private static final DateTimeFormatter TIME_FMT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm").withZone(ZoneId.systemDefault());

    private static final List<String> CATEGORIES = List.of(
            "ALL", "DISEASE", "PEST", "NUTRIENT_DEFICIENCY", "SOIL_CONDITION", "WATER_MANAGEMENT", "ENVIRONMENTAL");

    private final AgriNexusApiClient apiClient = new AgriNexusApiClient(
            System.getProperty("agrinexus.api.url", "http://localhost:8080"));

    private final ObservableList<CropDto> crops = FXCollections.observableArrayList();
    private final ObservableList<SymptomDto> symptoms = FXCollections.observableArrayList();
    private final ObservableList<RuleDto> rules = FXCollections.observableArrayList();
    private final ObservableList<HistoryDto> history = FXCollections.observableArrayList();

    private final Map<String, CheckBox> symptomCheckBoxes = new LinkedHashMap<>();

    private Label connectionBadge;
    private ComboBox<CropDto> cropCombo;
    private ComboBox<String> growthStageCombo;
    private ComboBox<String> soilTextureCombo;
    private TextField symptomFilterField;
    private VBox symptomListBox;
    private TextField soilPhField;
    private TextField soilMoistureField;
    private TextField tempField;
    private TextField humidityField;
    private TextArea notesArea;
    private VBox resultsContainer;
    private ComboBox<String> ruleCategoryFilter;
    private TextArea ruleDetailArea;
    private TableView<RuleDto> rulesTable;

    @Override
    public void start(Stage stage) {
        BorderPane root = new BorderPane();
        root.getStyleClass().add("app-root");
        root.setTop(buildHeader());

        TabPane tabs = new TabPane();
        tabs.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);
        tabs.getTabs().addAll(
                new Tab("Problem Analysis", buildAnalysisTab()),
                new Tab("Knowledge Rules", buildRulesTab()),
                new Tab("Crops & Symptoms", buildCatalogTab()),
                new Tab("Analysis History", buildHistoryTab())
        );
        root.setCenter(tabs);

        Scene scene = new Scene(root, 1180, 760);
        URL css = getClass().getResource("/styles.css");
        if (css != null) {
            scene.getStylesheets().add(css.toExternalForm());
        }

        stage.setTitle("AgriNexus — Rule-Based Agricultural Advisory System");
        stage.setScene(scene);
        stage.show();

        loadAllData();
    }

    private Node buildHeader() {
        Label title = new Label("AgriNexus");
        title.getStyleClass().add("app-title");
        Label subtitle = new Label("Rule-Based Agricultural Problem Analysis & Advisory");
        subtitle.getStyleClass().add("app-subtitle");
        VBox titleBox = new VBox(2, title, subtitle);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        TextField urlField = new TextField(apiClient.getBaseUrl());
        urlField.setPrefWidth(220);

        Button reconnectBtn = new Button("Reconnect");
        reconnectBtn.setOnAction(e -> {
            apiClient.setBaseUrl(urlField.getText());
            loadAllData();
        });

        connectionBadge = new Label("Connecting...");
        connectionBadge.getStyleClass().add("status-offline");

        HBox header = new HBox(12, titleBox, spacer, new Label("API:"), urlField, reconnectBtn, connectionBadge);
        header.setAlignment(Pos.CENTER_LEFT);
        header.setPadding(new Insets(12, 16, 12, 16));
        header.getStyleClass().add("app-header");
        return header;
    }

    private Node buildAnalysisTab() {
        // Left input pane
        cropCombo = new ComboBox<>();
        cropCombo.setMaxWidth(Double.MAX_VALUE);
        cropCombo.setPromptText("Any / Unspecified crop");

        growthStageCombo = new ComboBox<>(FXCollections.observableArrayList(
                "ANY", "SEEDLING", "VEGETATIVE", "FLOWERING", "FRUITING", "MATURATION"));
        growthStageCombo.setValue("ANY");
        growthStageCombo.setMaxWidth(Double.MAX_VALUE);

        soilTextureCombo = new ComboBox<>(FXCollections.observableArrayList(
                "ANY", "SANDY", "LOAMY", "CLAY", "SILT", "PEATY", "CHALKY"));
        soilTextureCombo.setValue("ANY");
        soilTextureCombo.setMaxWidth(Double.MAX_VALUE);

        soilPhField = new TextField();
        soilPhField.setPromptText("e.g. 6.2 (0 - 14)");
        soilMoistureField = new TextField();
        soilMoistureField.setPromptText("e.g. 55 (0 - 100)");
        tempField = new TextField();
        tempField.setPromptText("e.g. 22 (-30 - 60)");
        humidityField = new TextField();
        humidityField.setPromptText("e.g. 75 (0 - 100)");

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(8);
        grid.add(new Label("Crop"), 0, 0);
        grid.add(cropCombo, 1, 0);
        grid.add(new Label("Growth Stage"), 0, 1);
        grid.add(growthStageCombo, 1, 1);
        grid.add(new Label("Soil Texture"), 0, 2);
        grid.add(soilTextureCombo, 1, 2);
        grid.add(new Label("Soil pH"), 0, 3);
        grid.add(soilPhField, 1, 3);
        grid.add(new Label("Soil Moisture (%)"), 0, 4);
        grid.add(soilMoistureField, 1, 4);
        grid.add(new Label("Temperature (°C)"), 0, 5);
        grid.add(tempField, 1, 5);
        grid.add(new Label("Humidity (%)"), 0, 6);
        grid.add(humidityField, 1, 6);
        GridPane.setHgrow(cropCombo, Priority.ALWAYS);
        GridPane.setHgrow(soilPhField, Priority.ALWAYS);

        symptomFilterField = new TextField();
        symptomFilterField.setPromptText("Filter symptoms...");
        symptomFilterField.textProperty().addListener((obs, o, n) -> filterSymptoms(n));

        symptomListBox = new VBox(5);
        symptomListBox.setPadding(new Insets(6));
        ScrollPane symptomScroll = new ScrollPane(symptomListBox);
        symptomScroll.setFitToWidth(true);
        symptomScroll.setPrefHeight(220);

        notesArea = new TextArea();
        notesArea.setPromptText("Optional field notes...");
        notesArea.setPrefRowCount(2);

        Button analyzeBtn = new Button("Analyze Problem");
        analyzeBtn.getStyleClass().add("primary-button");
        analyzeBtn.setMaxWidth(Double.MAX_VALUE);
        analyzeBtn.setOnAction(e -> runAnalysis());

        Button clearBtn = new Button("Clear");
        clearBtn.setOnAction(e -> clearAnalysisForm());

        HBox actions = new HBox(8, analyzeBtn, clearBtn);
        HBox.setHgrow(analyzeBtn, Priority.ALWAYS);

        VBox leftPane = new VBox(10,
                sectionLabel("Field & Environmental Inputs"),
                grid,
                sectionLabel("Observed Symptoms"),
                symptomFilterField,
                symptomScroll,
                new Label("Notes"),
                notesArea,
                actions
        );
        leftPane.setPadding(new Insets(14));
        leftPane.setMinWidth(360);

        // Right results pane
        resultsContainer = new VBox(12);
        resultsContainer.setPadding(new Insets(14));
        resultsContainer.getChildren().add(
                new Label("Select symptoms and/or soil/environment readings, then click Analyze Problem."));

        ScrollPane resultsScroll = new ScrollPane(resultsContainer);
        resultsScroll.setFitToWidth(true);

        SplitPane split = new SplitPane(new ScrollPane(leftPane), resultsScroll);
        ((ScrollPane) split.getItems().get(0)).setFitToWidth(true);
        split.setDividerPositions(0.38);
        return split;
    }

    private Node buildRulesTab() {
        ruleCategoryFilter = new ComboBox<>(FXCollections.observableArrayList(CATEGORIES));
        ruleCategoryFilter.setValue("ALL");
        ruleCategoryFilter.setOnAction(e -> refreshRules());

        Button refreshBtn = new Button("Refresh");
        refreshBtn.setOnAction(e -> refreshRules());

        Button addBtn = new Button("Add Rule");
        addBtn.getStyleClass().add("primary-button");
        addBtn.setOnAction(e -> showAddRuleDialog());

        Button toggleBtn = new Button("Toggle Active");
        toggleBtn.setOnAction(e -> toggleSelectedRule());

        Button deleteBtn = new Button("Delete");
        deleteBtn.setOnAction(e -> deleteSelectedRule());

        HBox toolbar = new HBox(10,
                new Label("Category:"), ruleCategoryFilter, refreshBtn, addBtn, toggleBtn, deleteBtn);
        toolbar.setAlignment(Pos.CENTER_LEFT);
        toolbar.setPadding(new Insets(10, 14, 10, 14));

        rulesTable = new TableView<>(rules);
        rulesTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);
        rulesTable.getColumns().addAll(
                column("Code", r -> r.code(), 160),
                column("Title", r -> r.title(), 220),
                column("Category", r -> r.category(), 145),
                column("Severity", r -> r.severity(), 90),
                column("Crop", r -> r.cropCode(), 80),
                column("Active", r -> r.active() ? "YES" : "NO", 60),
                column("Conditions", r -> String.valueOf(r.conditions() == null ? 0 : r.conditions().size()), 80)
        );

        ruleDetailArea = new TextArea();
        ruleDetailArea.setEditable(false);
        ruleDetailArea.setWrapText(true);
        ruleDetailArea.setPrefRowCount(8);
        ruleDetailArea.setPromptText("Select a rule to inspect conditions and recommendations...");

        rulesTable.getSelectionModel().selectedItemProperty().addListener((obs, oldV, selected) -> {
            if (selected == null) {
                ruleDetailArea.clear();
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(selected.title()).append(" [").append(selected.code()).append("]\n");
            sb.append("Category: ").append(selected.category())
                    .append(" | Severity: ").append(selected.severity())
                    .append(" | Crop: ").append(selected.cropCode()).append("\n\n");
            sb.append("Summary: ").append(selected.summary()).append("\n");
            sb.append("Recommendation: ").append(selected.recommendation()).append("\n");
            sb.append("Preventive Measures: ").append(selected.preventiveMeasures()).append("\n");
            sb.append("Reference: ").append(selected.referenceSource()).append("\n\n");
            sb.append("Conditions:\n");
            if (selected.conditions() != null) {
                for (RuleConditionDto c : selected.conditions()) {
                    sb.append(" - ").append(c.field()).append(" ").append(c.operator()).append(" ")
                            .append(c.expectedValue());
                    if (c.expectedMaxValue() != null && !c.expectedMaxValue().isBlank()) {
                        sb.append(" .. ").append(c.expectedMaxValue());
                    }
                    sb.append(" (weight=").append(c.weight())
                            .append(c.required() ? ", REQUIRED" : "").append(")\n");
                }
            }
            ruleDetailArea.setText(sb.toString());
        });

        VBox content = new VBox(8, toolbar, rulesTable, ruleDetailArea);
        VBox.setVgrow(rulesTable, Priority.ALWAYS);
        content.setPadding(new Insets(0, 10, 10, 10));
        return content;
    }

    private Node buildCatalogTab() {
        TableView<CropDto> cropTable = new TableView<>(crops);
        cropTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);
        cropTable.getColumns().addAll(
                column("Code", CropDto::code, 90),
                column("Name", CropDto::name, 120),
                column("Scientific Name", CropDto::scientificName, 160),
                column("Optimal pH", c -> c.optimalPhMin() + " - " + c.optimalPhMax(), 90),
                column("Optimal Temp", c -> c.optimalTempMinC() + " - " + c.optimalTempMaxC() + "°C", 100),
                column("Water Needs", CropDto::waterNeeds, 100)
        );

        TableView<SymptomDto> symptomTable = new TableView<>(symptoms);
        symptomTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);
        symptomTable.getColumns().addAll(
                column("Code", SymptomDto::code, 180),
                column("Name", SymptomDto::name, 180),
                column("Part Affected", SymptomDto::partAffected, 110),
                column("Description", SymptomDto::description, 260)
        );

        VBox left = new VBox(6, sectionLabel("Supported Crops"), cropTable);
        VBox.setVgrow(cropTable, Priority.ALWAYS);
        left.setPadding(new Insets(10));

        VBox right = new VBox(6, sectionLabel("Observable Symptoms"), symptomTable);
        VBox.setVgrow(symptomTable, Priority.ALWAYS);
        right.setPadding(new Insets(10));

        SplitPane split = new SplitPane(left, right);
        split.setDividerPositions(0.48);
        return split;
    }

    private Node buildHistoryTab() {
        Button refreshBtn = new Button("Refresh History");
        refreshBtn.setOnAction(e -> refreshHistory());

        TableView<HistoryDto> table = new TableView<>(history);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);
        table.getColumns().addAll(
                column("ID", h -> String.valueOf(h.id()), 55),
                column("Date", h -> h.analyzedAt() == null ? "" : TIME_FMT.format(h.analyzedAt()), 130),
                column("Crop", h -> h.cropName() == null ? "Any" : h.cropName(), 110),
                column("Symptoms", h -> h.symptomCodes() == null ? "" : h.symptomCodes(), 220),
                column("Top Match", h -> h.topProblemTitle() == null ? "No match" : h.topProblemTitle(), 200),
                column("Score", h -> h.topConfidenceScore() == null ? "-" : h.topConfidenceScore() + "%", 75),
                column("Matches", h -> String.valueOf(h.matchCount()), 70)
        );

        HBox bar = new HBox(10, refreshBtn);
        bar.setPadding(new Insets(10, 14, 6, 14));

        VBox box = new VBox(6, bar, table);
        VBox.setVgrow(table, Priority.ALWAYS);
        box.setPadding(new Insets(0, 10, 10, 10));
        return box;
    }

    private void loadAllData() {
        CompletableFuture.runAsync(() -> {
            boolean up = apiClient.checkHealth();
            if (!up) {
                Platform.runLater(() -> setConnected(false));
                return;
            }
            try {
                List<CropDto> loadedCrops = apiClient.fetchCrops();
                List<SymptomDto> loadedSymptoms = apiClient.fetchSymptoms();
                List<RuleDto> loadedRules = apiClient.fetchRules("ALL");
                List<HistoryDto> loadedHistory = apiClient.fetchHistory(50);

                Platform.runLater(() -> {
                    setConnected(true);
                    crops.setAll(loadedCrops);
                    ObservableList<CropDto> cropOptions = FXCollections.observableArrayList();
                    cropOptions.add(new CropDto(null, "", "(Any / Unspecified)", "", "", 0, 0, 0, 0, "", ""));
                    cropOptions.addAll(loadedCrops);
                    cropCombo.setItems(cropOptions);
                    cropCombo.getSelectionModel().selectFirst();

                    symptoms.setAll(loadedSymptoms);
                    rebuildSymptomCheckboxes();

                    rules.setAll(loadedRules);
                    history.setAll(loadedHistory);
                });
            } catch (Exception ex) {
                Platform.runLater(() -> {
                    setConnected(false);
                    showError("Failed to load data from backend", ex.getMessage());
                });
            }
        });
    }

    private void refreshRules() {
        String cat = ruleCategoryFilter.getValue();
        CompletableFuture.runAsync(() -> {
            try {
                List<RuleDto> loaded = apiClient.fetchRules(cat);
                Platform.runLater(() -> rules.setAll(loaded));
            } catch (Exception ex) {
                Platform.runLater(() -> showError("Failed to load rules", ex.getMessage()));
            }
        });
    }

    private void refreshHistory() {
        CompletableFuture.runAsync(() -> {
            try {
                List<HistoryDto> loaded = apiClient.fetchHistory(50);
                Platform.runLater(() -> history.setAll(loaded));
            } catch (Exception ex) {
                Platform.runLater(() -> showError("Failed to load history", ex.getMessage()));
            }
        });
    }

    private void runAnalysis() {
        try {
            CropDto selectedCrop = cropCombo.getValue();
            String cropCode = (selectedCrop == null || selectedCrop.code().isBlank()) ? null : selectedCrop.code();

            Set<String> selectedSymptoms = new LinkedHashSet<>();
            for (Map.Entry<String, CheckBox> entry : symptomCheckBoxes.entrySet()) {
                if (entry.getValue().isSelected()) {
                    selectedSymptoms.add(entry.getKey());
                }
            }

            AnalysisRequestDto request = new AnalysisRequestDto(
                    cropCode,
                    growthStageCombo.getValue(),
                    selectedSymptoms,
                    parseOptionalDouble(soilPhField.getText(), "Soil pH"),
                    parseOptionalDouble(soilMoistureField.getText(), "Soil moisture"),
                    parseOptionalDouble(tempField.getText(), "Temperature"),
                    parseOptionalDouble(humidityField.getText(), "Humidity"),
                    soilTextureCombo.getValue(),
                    notesArea.getText().isBlank() ? null : notesArea.getText().trim()
            );

            resultsContainer.getChildren().setAll(new Label("Analyzing against agricultural rules..."));

            CompletableFuture.runAsync(() -> {
                try {
                    AnalysisReportDto report = apiClient.analyze(request);
                    List<HistoryDto> updatedHistory = apiClient.fetchHistory(50);
                    Platform.runLater(() -> {
                        renderReport(report);
                        history.setAll(updatedHistory);
                    });
                } catch (Exception ex) {
                    Platform.runLater(() -> {
                        resultsContainer.getChildren().setAll(new Label("Analysis failed."));
                        showError("Analysis Error", ex.getMessage());
                    });
                }
            });
        } catch (IllegalArgumentException ex) {
            showError("Invalid Input", ex.getMessage());
        }
    }

    private void renderReport(AnalysisReportDto report) {
        resultsContainer.getChildren().clear();

        Label header = new Label("Analysis Report #" + (report.analysisId() == null ? "-" : report.analysisId())
                + " — " + report.cropName());
        header.getStyleClass().add("section-title");
        resultsContainer.getChildren().add(header);

        if (report.soilAlerts() != null && !report.soilAlerts().isEmpty()) {
            VBox alertsBox = new VBox(4);
            alertsBox.getStyleClass().add("alert-box");
            Label title = new Label("Crop Range Alerts");
            title.getStyleClass().add("card-subtitle");
            alertsBox.getChildren().add(title);
            for (String alert : report.soilAlerts()) {
                Label l = new Label("• " + alert);
                l.setWrapText(true);
                alertsBox.getChildren().add(l);
            }
            resultsContainer.getChildren().add(alertsBox);
        }

        if (report.generalWarnings() != null && !report.generalWarnings().isEmpty()) {
            for (String warning : report.generalWarnings()) {
                Label w = new Label("Note: " + warning);
                w.setWrapText(true);
                w.getStyleClass().add("warning-text");
                resultsContainer.getChildren().add(w);
            }
        }

        if (report.matches() == null || report.matches().isEmpty()) {
            resultsContainer.getChildren().add(new Label("No matching rules found."));
        } else {
            for (DiagnosisDto match : report.matches()) {
                resultsContainer.getChildren().add(buildDiagnosisCard(match));
            }
        }

        Label disclaimer = new Label(report.disclaimer());
        disclaimer.setWrapText(true);
        disclaimer.getStyleClass().add("disclaimer");
        resultsContainer.getChildren().addAll(new Separator(), disclaimer);
    }

    private Node buildDiagnosisCard(DiagnosisDto match) {
        Label title = new Label(match.title());
        title.getStyleClass().add("card-title");

        Label badge = new Label(match.severity() + " | " + match.category());
        badge.getStyleClass().addAll("badge", "severity-" + match.severity().toLowerCase(Locale.ROOT));

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        HBox topRow = new HBox(8, title, spacer, badge);
        topRow.setAlignment(Pos.CENTER_LEFT);

        ProgressBar bar = new ProgressBar(Math.min(1.0, Math.max(0.0, match.confidenceScore() / 100.0)));
        bar.setPrefWidth(220);
        Label scoreLabel = new Label(String.format(Locale.ROOT,
                "Rule Match: %.1f%% (%d/%d conditions, weight %d/%d)",
                match.confidenceScore(),
                match.matchedConditions(),
                match.totalConditions(),
                match.matchedWeight(),
                match.totalWeight()));

        HBox scoreRow = new HBox(10, bar, scoreLabel);
        scoreRow.setAlignment(Pos.CENTER_LEFT);

        Label summary = wrappedLabel("Summary: " + match.summary());
        Label rec = wrappedLabel("Recommendation: " + match.recommendation());
        Label prev = wrappedLabel("Preventive Measures: " + match.preventiveMeasures());
        Label ref = wrappedLabel("Reference: " + match.referenceSource());
        ref.getStyleClass().add("ref-text");

        VBox evalBox = new VBox(3);
        if (match.evaluations() != null) {
            for (ConditionEvalDto ev : match.evaluations()) {
                String mark = ev.matched() ? "[MATCH] " : "[MISS]  ";
                Label l = wrappedLabel(mark + ev.description()
                        + " (actual: " + ev.actualValue()
                        + ", weight: " + ev.weight()
                        + (ev.required() ? ", required" : "") + ")");
                evalBox.getChildren().add(l);
            }
        }
        TitledPane evalPane = new TitledPane("Condition Breakdown", evalBox);
        evalPane.setExpanded(false);

        VBox card = new VBox(8, topRow, scoreRow, summary, rec, prev, ref, evalPane);
        card.getStyleClass().add("result-card");
        return card;
    }

    private void showAddRuleDialog() {
        Dialog<RuleCreateDto> dialog = new Dialog<>();
        dialog.setTitle("Add Agricultural Rule");
        dialog.setHeaderText("Define a new rule-based advisory entry");

        ButtonType saveBtnType = new ButtonType("Save Rule", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(saveBtnType, ButtonType.CANCEL);

        TextField codeF = new TextField();
        codeF.setPromptText("e.g. DIS_CUSTOM_BLIGHT");
        TextField titleF = new TextField();
        ComboBox<String> catBox = new ComboBox<>(FXCollections.observableArrayList(
                "DISEASE", "PEST", "NUTRIENT_DEFICIENCY", "SOIL_CONDITION", "WATER_MANAGEMENT", "ENVIRONMENTAL"));
        catBox.setValue("DISEASE");
        ComboBox<String> sevBox = new ComboBox<>(FXCollections.observableArrayList(
                "LOW", "MODERATE", "HIGH", "CRITICAL"));
        sevBox.setValue("MODERATE");
        TextField cropF = new TextField("ALL");
        TextArea summaryF = new TextArea();
        summaryF.setPrefRowCount(2);
        TextArea recF = new TextArea();
        recF.setPrefRowCount(2);
        TextArea prevF = new TextArea();
        prevF.setPrefRowCount(2);

        ComboBox<String> fieldBox = new ComboBox<>(FXCollections.observableArrayList(
                "SYMPTOM", "SOIL_PH", "SOIL_MOISTURE_PCT", "TEMPERATURE_C", "HUMIDITY_PCT", "SOIL_TEXTURE", "GROWTH_STAGE"));
        fieldBox.setValue("SYMPTOM");
        ComboBox<String> opBox = new ComboBox<>(FXCollections.observableArrayList(
                "PRESENT", "EQ", "LT", "LTE", "GT", "GTE", "BETWEEN"));
        opBox.setValue("PRESENT");
        TextField expValF = new TextField();
        expValF.setPromptText("e.g. YELLOWING_LEAVES or 5.5");
        TextField maxValF = new TextField();
        maxValF.setPromptText("Only for BETWEEN");
        CheckBox reqCheck = new CheckBox("Required");
        TextField weightF = new TextField("100");

        GridPane g = new GridPane();
        g.setHgap(8);
        g.setVgap(6);
        g.setPadding(new Insets(10));
        g.addRow(0, new Label("Rule Code*"), codeF);
        g.addRow(1, new Label("Title*"), titleF);
        g.addRow(2, new Label("Category*"), catBox);
        g.addRow(3, new Label("Severity*"), sevBox);
        g.addRow(4, new Label("Crop Code"), cropF);
        g.addRow(5, new Label("Summary*"), summaryF);
        g.addRow(6, new Label("Recommendation*"), recF);
        g.addRow(7, new Label("Preventive"), prevF);
        g.addRow(8, new Label("Condition Field*"), fieldBox);
        g.addRow(9, new Label("Operator*"), opBox);
        g.addRow(10, new Label("Expected Value*"), expValF);
        g.addRow(11, new Label("Max Value"), maxValF);
        g.addRow(12, new Label("Weight*"), weightF);
        g.add(reqCheck, 1, 13);

        dialog.getDialogPane().setContent(new ScrollPane(g));
        dialog.setResultConverter(btn -> {
            if (btn != saveBtnType) {
                return null;
            }
            int weight = Integer.parseInt(weightF.getText().trim());
            RuleConditionDto condition = new RuleConditionDto(
                    fieldBox.getValue(),
                    opBox.getValue(),
                    expValF.getText().trim(),
                    maxValF.getText().isBlank() ? null : maxValF.getText().trim(),
                    reqCheck.isSelected(),
                    weight
            );
            return new RuleCreateDto(
                    codeF.getText().trim(),
                    titleF.getText().trim(),
                    catBox.getValue(),
                    sevBox.getValue(),
                    cropF.getText().isBlank() ? "ALL" : cropF.getText().trim(),
                    summaryF.getText().trim(),
                    recF.getText().trim(),
                    prevF.getText().trim(),
                    "Custom Entry",
                    true,
                    List.of(condition)
            );
        });

        try {
            Optional<RuleCreateDto> result = dialog.showAndWait();
            result.ifPresent(dto -> CompletableFuture.runAsync(() -> {
                try {
                    apiClient.createRule(dto);
                    List<RuleDto> updated = apiClient.fetchRules(ruleCategoryFilter.getValue());
                    Platform.runLater(() -> rules.setAll(updated));
                } catch (Exception ex) {
                    Platform.runLater(() -> showError("Failed to create rule", ex.getMessage()));
                }
            }));
        } catch (Exception ex) {
            showError("Invalid Rule Input", ex.getMessage());
        }
    }

    private void toggleSelectedRule() {
        RuleDto selected = rulesTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            return;
        }
        CompletableFuture.runAsync(() -> {
            try {
                apiClient.toggleRuleActive(selected.code(), !selected.active());
                List<RuleDto> updated = apiClient.fetchRules(ruleCategoryFilter.getValue());
                Platform.runLater(() -> rules.setAll(updated));
            } catch (Exception ex) {
                Platform.runLater(() -> showError("Failed to update rule", ex.getMessage()));
            }
        });
    }

    private void deleteSelectedRule() {
        RuleDto selected = rulesTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            return;
        }
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION,
                "Delete rule " + selected.code() + "?", ButtonType.OK, ButtonType.CANCEL);
        if (confirm.showAndWait().orElse(ButtonType.CANCEL) != ButtonType.OK) {
            return;
        }
        CompletableFuture.runAsync(() -> {
            try {
                apiClient.deleteRule(selected.code());
                List<RuleDto> updated = apiClient.fetchRules(ruleCategoryFilter.getValue());
                Platform.runLater(() -> rules.setAll(updated));
            } catch (Exception ex) {
                Platform.runLater(() -> showError("Failed to delete rule", ex.getMessage()));
            }
        });
    }

    private void rebuildSymptomCheckboxes() {
        symptomCheckBoxes.clear();
        for (SymptomDto s : symptoms) {
            CheckBox cb = new CheckBox(s.name() + " (" + s.partAffected() + ")");
            cb.setUserData((s.name() + " " + s.code() + " " + s.partAffected()).toLowerCase(Locale.ROOT));
            symptomCheckBoxes.put(s.code(), cb);
        }
        filterSymptoms(symptomFilterField.getText());
    }

    private void filterSymptoms(String query) {
        String needle = query == null ? "" : query.trim().toLowerCase(Locale.ROOT);
        List<Node> visible = new ArrayList<>();
        for (CheckBox cb : symptomCheckBoxes.values()) {
            String hay = String.valueOf(cb.getUserData());
            if (needle.isEmpty() || hay.contains(needle)) {
                visible.add(cb);
            }
        }
        symptomListBox.getChildren().setAll(visible);
    }

    private void clearAnalysisForm() {
        cropCombo.getSelectionModel().selectFirst();
        growthStageCombo.setValue("ANY");
        soilTextureCombo.setValue("ANY");
        soilPhField.clear();
        soilMoistureField.clear();
        tempField.clear();
        humidityField.clear();
        notesArea.clear();
        symptomFilterField.clear();
        symptomCheckBoxes.values().forEach(cb -> cb.setSelected(false));
    }

    private void setConnected(boolean online) {
        connectionBadge.setText(online ? "Connected" : "Offline");
        connectionBadge.getStyleClass().removeAll("status-online", "status-offline");
        connectionBadge.getStyleClass().add(online ? "status-online" : "status-offline");
    }

    private Double parseOptionalDouble(String raw, String label) {
        if (raw == null || raw.isBlank()) {
            return null;
        }
        try {
            return Double.parseDouble(raw.trim());
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException(label + " must be a valid number.");
        }
    }

    private Label sectionLabel(String text) {
        Label l = new Label(text);
        l.getStyleClass().add("section-title");
        return l;
    }

    private Label wrappedLabel(String text) {
        Label l = new Label(text);
        l.setWrapText(true);
        return l;
    }

    private <T> TableColumn<T, String> column(
            String title,
            java.util.function.Function<T, String> extractor,
            double prefWidth
    ) {
        TableColumn<T, String> col = new TableColumn<>(title);
        col.setPrefWidth(prefWidth);
        col.setCellValueFactory(data -> new SimpleStringProperty(extractor.apply(data.getValue())));
        return col;
    }

    private void showError(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("AgriNexus");
        alert.setHeaderText(title);
        alert.setContentText(message == null ? "Unknown error" : message);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
