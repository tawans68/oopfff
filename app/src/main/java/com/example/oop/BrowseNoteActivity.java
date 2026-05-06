package com.example.oop;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;
public class BrowseNoteActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_browse_note);

        ListView listView = findViewById(R.id.noteListView);
        
        // ตัวอย่างการแสดงผล
        List<String> noteTitles = new ArrayList<>();
        noteTitles.add("Note 1");
        noteTitles.add("Note 2");

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, noteTitles);
        listView.setAdapter(adapter);
    }
}
