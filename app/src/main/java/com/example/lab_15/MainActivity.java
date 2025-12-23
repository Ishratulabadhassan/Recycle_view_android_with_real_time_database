package com.example.lab_15;

import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    MyAdapter adapter;
    List<ExamItem> examList;
    DatabaseReference databaseReference;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        examList = new ArrayList<>();
        adapter = new MyAdapter(examList);
        recyclerView.setAdapter(adapter);

        databaseReference = FirebaseDatabase.getInstance()
                .getReference("exam");

        loadDataFromFirebase();
    }

    private void loadDataFromFirebase() {

        databaseReference.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                examList.clear();

                for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
                    Log.d("FirebaseDebug", "Child snapshot: " + dataSnapshot.toString());

                    ExamItem examItem = dataSnapshot.getValue(ExamItem.class);
                    if (examItem != null) {
                        examList.add(examItem);
                        Log.d("FirebaseDebug", "Loaded exam: " + examItem.getName());
                    } else {
                        Log.w("FirebaseDebug", "ExamItem is null for snapshot: " + dataSnapshot.toString());
                    }
                }

                adapter.notifyDataSetChanged();
            }


            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(MainActivity.this,
                        "Failed to load data",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}
