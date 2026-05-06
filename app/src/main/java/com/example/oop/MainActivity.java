package com.example.oop;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    Button addBtn, browseBtn;
    ProgressBar loadData;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        addBtn = findViewById(R.id.addBtn);
        browseBtn = findViewById(R.id.browseBtn);
        loadData = findViewById(R.id.progressBar);

        loadData.setVisibility(View.GONE);

        browseBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                loadData.setVisibility(View.VISIBLE);
                new Thread(() -> {
                    try {
                        Thread.sleep(2000); // จำลองการโหลดข้อมูล 2 วินาที
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    runOnUiThread(() -> {
                        loadData.setVisibility(View.GONE);
                        Intent intent = new Intent(MainActivity.this, BrowseNoteActivity.class);
                        startActivity(intent);
                    });
                }).start();
            }
        });

        // ส่วนของข้อมูลผู้ใช้ (OOP)
        User myUser = new StudentUser(
                "tawan seankham",
                "tawan.s68@psru.ac.th",
                "6815247006"
        );
        User staffUser = new StaffUser("wanarat", "wanarat@email.com", "Computer avp");

        Log.d("NoteApp", "ข้อมูลผู้ใช้งาน");
        myUser.showInfo();
        staffUser.showInfo();

        TextNote textNote = new TextNote("บันทึกการเรียน", "วันนี้เรียนเรื่องหลักการ OOP ใน Android Studio");
        CheckListNote todoList = new CheckListNote("สิ่งที่ต้องทำ");
        todoList.addItem("ออกแบบ Class ตามหลัก OOP");
        todoList.addItem("เขียนโค้ด Java และ Getter/Setter");
        todoList.addItem("ทดสอบการรันแอป");

        myUser.addNote(textNote);
        myUser.addNote(todoList);
        myUser.displayAllNotes();
    }
}
