package com.algonquin.cst2335_lab4;

import android.os.Bundle;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Switch;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ArrayList<TodoItem> items = new ArrayList<>();
    MyListAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ListView listView = findViewById(R.id.listView);
        EditText edit = findViewById(R.id.editText);
        Switch urgentSwitch = findViewById(R.id.switchUrgent);
        Button addBtn = findViewById(R.id.buttonAdd);

        adapter = new MyListAdapter(this, items);
        listView.setAdapter(adapter);

        addBtn.setOnClickListener(v -> {
            String text = edit.getText().toString();
            boolean urgent = urgentSwitch.isChecked();

            if (!text.isEmpty()) {
                items.add(new TodoItem(text, urgent));
                adapter.notifyDataSetChanged();
                edit.setText("");
            }
        });

        listView.setOnItemLongClickListener((adapterView, view, index, id) -> {
            AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
            builder.setTitle(getString(R.string.delete_question));
            builder.setMessage(getString(R.string.selected_row) + " " + index);

            builder.setPositiveButton("OK", (dialog, which) -> {
                items.remove(index);
                adapter.notifyDataSetChanged();
            });

            builder.setNegativeButton("Cancel", null);
            builder.show();

            return true;
        });
    }
}
