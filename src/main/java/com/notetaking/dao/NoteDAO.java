package com.notetaking.dao;

import com.notetaking.model.Note;
import com.notetaking.util.MongoDBConnection;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import org.bson.types.ObjectId;

import java.util.ArrayList;
import java.util.List;

import static com.mongodb.client.model.Filters.eq;

public class NoteDAO {
    private final MongoCollection<Document> collection;

    public NoteDAO() {
        MongoDatabase database = MongoDBConnection.getDatabase();
        this.collection = database.getCollection("notes");
    }

    // Convert Note -> Document
    private Document toDocument(Note note) {
        Document doc = new Document();
        if (note.getId() != null) {
            doc.put("_id", note.getId());
        }
        doc.put("title", note.getTitle());
        doc.put("content", note.getContent());
        doc.put("images", note.getImages());
        doc.put("videos", note.getVideos());
        doc.put("createdAt", note.getCreatedAt());
        doc.put("updatedAt", note.getUpdatedAt());
        return doc;
    }

    // Convert Document -> Note
    private Note fromDocument(Document doc) {
        Note note = new Note();
        note.setId(doc.getObjectId("_id"));
        note.setTitle(doc.getString("title"));
        note.setContent(doc.getString("content"));
        note.setImages((List<String>) doc.get("images"));
        note.setVideos((List<String>) doc.get("videos"));
        note.setId(doc.getObjectId("_id"));
        note.setContent(doc.getString("content"));
        return note;
    }

    public void insert(Note note) {
        Document doc = toDocument(note);
        collection.insertOne(doc);
        note.setId(doc.getObjectId("_id"));
    }

    public List<Note> findAll() {
        List<Note> notes = new ArrayList<>();
        for (Document doc : collection.find()) {
            notes.add(fromDocument(doc));
        }
        return notes;
    }

    public Note findById(ObjectId id) {
        Document doc = collection.find(eq("_id", id)).first();
        return doc != null ? fromDocument(doc) : null;
    }

    public void update(Note note) {
        if (note.getId() == null) {
            throw new IllegalArgumentException("Note must have an id to update");
        }

        Document existingDoc = collection.find(eq("_id", note.getId())).first();
        if (existingDoc == null) {
            throw new IllegalArgumentException("Note not found in database");
        }

        note.setCreatedAt(existingDoc.getString("createdAt"));
        note.setUpdatedAt(java.time.LocalDateTime.now().toString());

        Document updatedDoc = toDocument(note);
        collection.replaceOne(eq("_id", note.getId()), updatedDoc);
    }


    public void delete(ObjectId id) {
        collection.deleteOne(eq("_id", id));
    }
}
