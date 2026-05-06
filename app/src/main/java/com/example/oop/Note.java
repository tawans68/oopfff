
package com.example.oop;

import java.util.Date;
public abstract class Note {
    private String title;
    private Date createdAt;

    public Note(String title) {
        this.title = title;
        this.createdAt = new Date();
    }
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    public abstract String getNoteType();
    public abstract void displayContent();
}
