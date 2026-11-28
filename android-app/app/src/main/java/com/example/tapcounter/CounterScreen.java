package com.example.tapcounter;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.view.HapticFeedbackConstants;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

public class CounterScreen implements Screen {

    private static final String PREFS = "tapkit";
    private static final String KEY_COUNT = "counter_value";

    private final View root;
    private final TextView valueView;
    private final SharedPreferences prefs;
    private int count;

    public CounterScreen(Activity activity, ViewGroup parent) {
        root = activity.getLayoutInflater().inflate(R.layout.screen_counter, parent, false);
        valueView = root.findViewById(R.id.counter_value);
        prefs = activity.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        count = prefs.getInt(KEY_COUNT, 0);
        render();

        root.findViewById(R.id.btn_minus).setOnClickListener(v -> change(-1));
        root.findViewById(R.id.btn_plus1).setOnClickListener(v -> change(1));
        root.findViewById(R.id.btn_plus5).setOnClickListener(v -> change(5));

        View reset = root.findViewById(R.id.btn_reset);
        reset.setOnClickListener(v -> {
            count = 0;
            render();
            save();
            v.performHapticFeedback(HapticFeedbackConstants.LONG_PRESS);
        });

        View counterValue = valueView;
        counterValue.setOnLongClickListener(v -> {
            count = 0;
            render();
            save();
            v.performHapticFeedback(HapticFeedbackConstants.LONG_PRESS);
            return true;
        });
    }

    private void change(int delta) {
        count += delta;
        if (count < 0) {
            count = 0;
        }
        render();
        save();
    }

    private void render() {
        valueView.setText(String.valueOf(count));
    }

    private void save() {
        prefs.edit().putInt(KEY_COUNT, count).apply();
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
