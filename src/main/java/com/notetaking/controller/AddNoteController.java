package com.notetaking.controller;

import com.notetaking.dao.NoteDAO;
import com.notetaking.model.Note;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.scene.Scene;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class AddNoteController {
    @FXML
    public TextArea textArea;
    @FXML
    private TextField titleField;
    @FXML
    private Button backButton, boldButton, italicButton, underlineButton, insertImageButton, insertVideoButton, saveButton, saved;

    private final List<String> imagePaths = new ArrayList<>();
    private final List<String> videoPaths = new ArrayList<>();

    private final NoteDAO noteDAO = new NoteDAO();
    private Note currentNote;

    @FXML
    private void initialize() {
        backButton.setOnAction(e -> {
            comeBackToHome();
        });

        boldButton.setOnAction(e -> applyFormatting("bold"));
        italicButton.setOnAction(e -> applyFormatting("italic"));
        underlineButton.setOnAction(e -> applyFormatting("underline"));

        // Khi cửa sổ hiện ra → đăng ký phím tắt
        textArea.sceneProperty().addListener((obs, oldScene, newScene) -> {
            if (newScene != null) {
                newScene.getAccelerators().put(
                        new javafx.scene.input.KeyCodeCombination(javafx.scene.input.KeyCode.B,
                                javafx.scene.input.KeyCombination.CONTROL_DOWN),
                        () -> applyFormatting("bold")
                );
                newScene.getAccelerators().put(
                        new javafx.scene.input.KeyCodeCombination(javafx.scene.input.KeyCode.I,
                                javafx.scene.input.KeyCombination.CONTROL_DOWN),
                        () -> applyFormatting("italic")
                );
                newScene.getAccelerators().put(
                        new javafx.scene.input.KeyCodeCombination(javafx.scene.input.KeyCode.U,
                                javafx.scene.input.KeyCombination.CONTROL_DOWN),
                        () -> applyFormatting("underline")
                );
            }
        });

        insertImageButton.setOnAction(e -> {
            FileChooser fileChooser = new FileChooser();
            fileChooser.setTitle("Chọn ảnh");
            fileChooser.getExtensionFilters().addAll(
                    new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.gif")
            );
            File file = fileChooser.showOpenDialog(textArea.getScene().getWindow());
            if (file != null) {
                imagePaths.add(file.getAbsolutePath());
                textArea.appendText("\n[Ảnh: " + file.getName() + "]\n");
            }
        });

        insertVideoButton.setOnAction(e -> {
            FileChooser fileChooser = new FileChooser();
            fileChooser.setTitle("Chọn video");
            fileChooser.getExtensionFilters().addAll(
                    new FileChooser.ExtensionFilter("Video Files", "*.mp4", "*.avi", "*.mkv")
            );
            File file = fileChooser.showOpenDialog(textArea.getScene().getWindow());
            if (file != null) {
                videoPaths.add(file.getAbsolutePath());
                textArea.appendText("\n[Video: " + file.getName() + "]\n");
            }
        });

        saveButton.setOnAction(e -> {
            String title = titleField.getText();
            String content = textArea.getText();

            if (currentNote == null) {
                Note newNote = new Note(title, content, imagePaths, videoPaths);
                noteDAO.insert(newNote);
                System.out.println("Đã thêm ghi chú: " + newNote);
            } else {
                currentNote.setTitle(title);
                currentNote.setContent(content);
                currentNote.setImages(imagePaths);
                currentNote.setVideos(videoPaths);

                noteDAO.update(currentNote);
                System.out.println("Đã cập nhật ghi chú: " + currentNote);
            }

            comeBackToHome();
        });
    }

    private void applyFormatting(String type) {
        String selectedText = textArea.getSelectedText();
        if (selectedText == null || selectedText.isBlank()) return;

        int start = textArea.getSelection().getStart();
        int end = textArea.getSelection().getEnd();
        String before = textArea.getText(0, start);
        String after = textArea.getText(end, textArea.getLength());

        String formatted = switch (type) {
            case "bold" -> "<b>" + selectedText + "</b>";
            case "italic" -> "<i>" + selectedText + "</i>";
            case "underline" -> "<u>" + selectedText + "</u>";
            default -> selectedText;
        };

        textArea.setText(before + formatted + after);
        textArea.positionCaret(before.length() + formatted.length());
    }

    private void comeBackToHome() {
        try {
            Stage stage = (Stage) saveButton.getScene().getWindow();
            javafx.fxml.FXMLLoader loader = new javafx.fxml.FXMLLoader(getClass().getResource("/com/notetaking/main-view.fxml"));
            stage.setScene(new Scene(loader.load()));
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public void setNote(Note note) {
        this.currentNote = note;
        titleField.setText(note.getTitle());
        textArea.setText(note.getContent());
    }
}
