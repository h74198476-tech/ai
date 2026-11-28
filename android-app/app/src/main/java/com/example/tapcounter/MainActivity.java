package com.example.tapcounter;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.HapticFeedbackConstants;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class MainActivity extends Activity {

    private static final String PREFS = "tapcounter";
    private static final String KEY_COUNT = "count";

    private TextView countView;
    private int count = 0;
    private SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        countView = findViewById(R.id.count);
        Button tapButton = findViewById(R.id.tapButton);
        Button resetButton = findViewById(R.id.resetButton);

        prefs = getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        count = prefs.getInt(KEY_COUNT, 0);
        renderCount();

        tapButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                count++;
                renderCount();
                save();
                v.performHapticFeedback(HapticFeedbackConstants.VIRTUAL_KEY);
            }
        });

        resetButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                count = 0;
                renderCount();
                save();
                v.performHapticFeedback(HapticFeedbackConstants.LONG_PRESS);
            }
        });
    }

    private void renderCount() {
        countView.setText(String.valueOf(count));
    }

    private void save() {
        prefs.edit().putInt(KEY_COUNT, count).apply();
    }
}
