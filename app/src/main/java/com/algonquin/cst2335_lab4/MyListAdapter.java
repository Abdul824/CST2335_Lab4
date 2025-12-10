package com.algonquin.cst2335_lab4;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.List;

public class MyListAdapter extends BaseAdapter {

    Context context;
    List<TodoItem> items;

    public MyListAdapter(Context context, List<TodoItem> items) {
        this.context = context;
        this.items = items;
    }

    @Override
    public int getCount() {
        return items.size();
    }

    @Override
    public Object getItem(int i) {
        return items.get(i);
    }

    @Override
    public long getItemId(int i) {
        return i;
    }

    @Override
    public View getView(int i, View convertView, ViewGroup parent) {
        View v = convertView;

        if (v == null) {
            LayoutInflater inflater = LayoutInflater.from(context);
            v = inflater.inflate(R.layout.row_item, parent, false);
        }

        TextView t = v.findViewById(R.id.textItem);
        TodoItem item = items.get(i);

        t.setText(item.text);

        if (item.urgent) {
            v.setBackgroundColor(Color.RED);
            t.setTextColor(Color.WHITE);
        } else {
            v.setBackgroundColor(Color.TRANSPARENT);
            t.setTextColor(Color.BLACK);
        }

        return v;
    }
}
