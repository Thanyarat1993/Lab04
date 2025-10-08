package com.example.labguy;

import com.google.gson.Gson;

public class NoteMapper  {
    static Gson gson = new Gson();

    // OOP -> Entity
    public static NoteEntity toEntity(TextNote note) {
        if (note instanceof TextNote) {
            return new NoteEntity(note.title, "text", null, ((TextNote) note).getTextContent(), note.CreatedDare);
        }
        /*else if (note instanceof ChecklistNote) {
            String jsonItems = gson.toJson(((ChecklistNote) note).getItems());
            return new NoteEntity(note.title, "checklist", jsonItems, null, note.createdDate);
        }*/
        return null;
    }

    // Entity -> OOP
    public static Note fromEntity(NoteEntity entity) {
        if (entity.type.equals("text")) {
            TextNote textNote1= new TextNote();
            textNote1.setTitle(entity.title);
            textNote1.CreatedDare = entity.createdDate;
            textNote1.setTextConten
            return new TextNote(entity.title, entity.createdDate, entity.content);
        }
        /*else if (entity.type.equals("checklist")) {
            List<String> items = gson.fromJson(entity.checklistItemsJson, new TypeToken<List<String>>(){}.getType());
            return new ChecklistNote(entity.title, entity.createdDate, items);
        }*/
        return null;
    }

    private static class ChecklistNote {
    }
}

