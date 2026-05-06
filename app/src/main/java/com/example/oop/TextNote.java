package com.example.oop;

import android.util.Log;


public class TextNote extends Note {
    private String content;

    public TextNote(String title, String content) {
        super(title);
        this.content = content;
    }
    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    @Override
    public String getNoteType() {
        return "Text Note";
    }

    @Override
    public void displayContent() {
        Log.d("NoteApp", "Title: " + getTitle());
        Log.d("NoteApp", "Content: " + content);
    }
}
