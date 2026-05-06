package com.example.oop;

import android.util.Log;
import java.util.ArrayList;
import java.util.List;

public class CheckListNote extends Note {
    private List<String> items;

    public CheckListNote(String title) {
        super(title);
        this.items = new ArrayList<>();
    }
    public List<String> getItems() {
        return items;
    }

    public void setItems(List<String> items) {
        this.items = items;
    }

    public void addItem(String item) {
        this.items.add(item);
    }

    @Override
    public String getNoteType() {
        return "Checklist Note";
    }

    @Override
    public void displayContent() {
        Log.d("NoteApp", "Title: " + getTitle());
        Log.d("NoteApp", "Items:");
        for (String item : items) {
            Log.d("NoteApp", "- " + item);
        }
    }
}
