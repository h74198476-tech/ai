package com.example.tapcounter;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import org.json.JSONArray;
import org.json.JSONException;

import java.util.ArrayList;
import java.util.List;

public class NotesScreen implements Screen {

    private static final String PREFS = "tapkit";
    private static final String KEY_NOTES = "notes_json";

    private final Activity activity;
    private final View root;
    private final EditText input;
    private final LinearLayout list;
    private final TextView emptyView;
    private final SharedPreferences prefs;
    private final List<String> notes = new ArrayList<>();

    public NotesScreen(Activity activity, ViewGroup parent) {
        this.activity = activity;
        root = activity.getLayoutInflater().inflate(R.layout.screen_notes, parent, false);
        input = root.findViewById(R.id.note_input);
        list = root.findViewById(R.id.notes_list);
        emptyView = root.findViewById(R.id.notes_empty);
        prefs = activity.getSharedPreferences(PREFS, Context.MODE_PRIVATE);

        load();
        render();

        root.findViewById(R.id.note_add).setOnClickListener(v -> addNote());
    }

    private void addNote() {
        String text = input.getText().toString().trim();
        if (text.isEmpty()) {
            return;
        }
        notes.add(0, text);
        input.setText("");
        save();
        render();
    }

    private void removeNote(int index) {
        if (index >= 0 && index < notes.size()) {
            notes.remove(index);
            save();
            render();
        }
    }

    private void render() {
        list.removeAllViews();
        emptyView.setVisibility(notes.isEmpty() ? View.VISIBLE : View.GONE);

        for (int i = 0; i < notes.size(); i++) {
            final int index = i;
            LinearLayout row = new LinearLayout(activity);
            row.setOrientation(LinearLayout.HORIZONTAL);
            row.setGravity(Gravity.CENTER_VERTICAL);
            row.setBackgroundResource(R.drawable.card);
            row.setPadding(dp(16), dp(14), dp(8), dp(14));

            LinearLayout.LayoutParams rowParams = new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            rowParams.bottomMargin = dp(8);
            row.setLayoutParams(rowParams);

            TextView text = new TextView(activity);
            text.setText(notes.get(i));
            text.setTextColor(activity.getResources().getColor(R.color.text_primary));
            text.setTextSize(15f);
            text.setTypeface(Typeface.DEFAULT);
            LinearLayout.LayoutParams textParams = new LinearLayout.LayoutParams(
                    0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
            text.setLayoutParams(textParams);
            row.addView(text);

            TextView del = new TextView(activity);
            del.setText("\u2715");
            del.setTextColor(activity.getResources().getColor(R.color.danger));
            del.setTextSize(18f);
            del.setPadding(dp(12), dp(4), dp(12), dp(4));
            del.setOnClickListener(v -> removeNote(index));
            row.addView(del);

            list.addView(row);
        }
    }

    private int dp(int value) {
        return Math.round(value * activity.getResources().getDisplayMetrics().density);
    }

    private void load() {
        notes.clear();
        String json = prefs.getString(KEY_NOTES, null);
        if (json == null) {
            return;
        }
        try {
            JSONArray arr = new JSONArray(json);
            for (int i = 0; i < arr.length(); i++) {
                notes.add(arr.getString(i));
            }
        } catch (JSONException ignored) {
        }
    }

    private void save() {
        JSONArray arr = new JSONArray();
        for (String note : notes) {
            arr.put(note);
        }
        prefs.edit().putString(KEY_NOTES, arr.toString()).apply();
    }

    @Override
    public View getView() {
        return root;
    }

    @Override
    public void onShow() {
    }

    @Override
    public void onHide() {
    }
}
