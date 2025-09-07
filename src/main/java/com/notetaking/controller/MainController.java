package com.notetaking.controller;

import com.notetaking.dao.NoteDAO;
import com.notetaking.model.Note;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.net.URL;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import java.util.ResourceBundle;

public class MainController implements Initializable {
    @FXML
    public Button menuButton;
    @FXML
    private Button addNoteButton;
    @FXML
    private Label clockLabel;
    @FXML
    private VBox noteListVBox;

    private final NoteDAO noteDAO = new NoteDAO();

    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss EEEE, dd/MM/yyyy", new Locale("vi", "VN"));

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        addNoteButton.setOnAction(e -> {
            try {
                Stage stage = (Stage) addNoteButton.getScene().getWindow();
                javafx.fxml.FXMLLoader loader = new javafx.fxml.FXMLLoader(getClass().getResource("/com/notetaking/add-note-view.fxml"));
                stage.setScene(new Scene(loader.load()));
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        loadNotes();

        updateClock();

        Timeline timeline = new Timeline(
                new KeyFrame(Duration.seconds(1), e -> updateClock())
        );
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();
    }

    private void updateClock() {
        clockLabel.setText(LocalDateTime.now().format(formatter));
    }

    private void loadNotes() {
        noteListVBox.getChildren().clear();
        List<Note> notes = noteDAO.findAll();

        for (Note note : notes) {
            noteListVBox.getChildren().add(createNoteCard(note));
        }
    }

    private Pane createNoteCard(Note note) {
        String title = (note.getTitle() != null && !note.getTitle().isBlank())
                ? note.getTitle()
                : (note.getContent() != null && !note.getContent().isBlank()
                ? note.getContent().substring(0, Math.min(30, note.getContent().length())) + "..."
                : "(Ghi chú trống)");

        Label titleLabel = new Label(title);
        titleLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        Label contentLabel = new Label(note.getContent() != null ? note.getContent() : "");
        contentLabel.setStyle("-fx-text-fill: #666666; -fx-font-size: 13px;");
        contentLabel.setWrapText(true);

        Label dateLabel = new Label(note.getCreatedAt() != null ? note.getCreatedAt() : "");
        dateLabel.setStyle("-fx-text-fill: gray; -fx-font-size: 11px;");


        VBox vbox = new VBox(5, titleLabel, contentLabel, dateLabel);
        vbox.setStyle("-fx-background-color: white; -fx-padding: 10px; -fx-background-radius: 10px;");
        vbox.setMaxWidth(Double.MAX_VALUE);

        HBox container = new HBox(vbox);
        container.setStyle("-fx-padding: 5px;");
        container.setOnMouseClicked(e -> {
            if (e.getButton() == javafx.scene.input.MouseButton.PRIMARY) {
                openNoteDetail(note);
            } else if (e.getButton() == javafx.scene.input.MouseButton.SECONDARY) {
                javafx.scene.control.ContextMenu contextMenu = new javafx.scene.control.ContextMenu();

                javafx.scene.control.MenuItem editItem = new javafx.scene.control.MenuItem("Sửa");
                javafx.scene.control.MenuItem deleteItem = new javafx.scene.control.MenuItem("Xóa");
                javafx.scene.control.MenuItem archiveItem = new javafx.scene.control.MenuItem("Lưu trữ");
                javafx.scene.control.MenuItem infoItem = new javafx.scene.control.MenuItem("Thông tin thêm");

                editItem.setOnAction(ev -> {
                    openNoteDetail(note);
                });

                deleteItem.setOnAction(ev -> {
                    noteDAO.delete(note.getId());

                    noteListVBox.getChildren().remove(container);
                });

                archiveItem.setOnAction(ev -> {
                    System.out.println("Lưu trữ ghi chú: " + note.getTitle());
                    // TODO: cập nhật trạng thái archived
                });

                infoItem.setOnAction(ev -> {
                    System.out.println("Thông tin thêm: " + note.getTitle());
                    // TODO: mở dialog hiển thị chi tiết note
                });

                contextMenu.getItems().addAll(editItem, deleteItem, archiveItem, infoItem);

                contextMenu.show(container, e.getScreenX(), e.getScreenY());
            }
        });

        return container;
    }

    private void openNoteDetail(Note note) {
        try {
            Stage stage = (Stage) noteListVBox.getScene().getWindow();
            javafx.fxml.FXMLLoader loader = new javafx.fxml.FXMLLoader(
                    getClass().getResource("/com/notetaking/add-note-view.fxml")
            );
            Scene scene = new Scene(loader.load());

            AddNoteController controller = loader.getController();
            controller.setNote(note);

            stage.setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
