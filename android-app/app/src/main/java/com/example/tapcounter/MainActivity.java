package com.example.tapcounter;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends Activity {

    private final List<Screen> screens = new ArrayList<>();
    private final List<TextView> navItems = new ArrayList<>();
    private FrameLayout container;
    private int current = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        container = findViewById(R.id.container);
        navItems.add(findViewById(R.id.nav_counter));
        navItems.add(findViewById(R.id.nav_stopwatch));
        navItems.add(findViewById(R.id.nav_notes));

        screens.add(new CounterScreen(this, container));
        screens.add(new StopwatchScreen(this, container));
        screens.add(new NotesScreen(this, container));

        for (int i = 0; i < navItems.size(); i++) {
            final int index = i;
            navItems.get(i).setOnClickListener(v -> select(index));
        }

        select(0);
    }

    private void select(int index) {
        if (index == current) {
            return;
        }
        container.removeAllViews();
        if (current >= 0) {
            screens.get(current).onHide();
        }
        Screen screen = screens.get(index);
        View view = screen.getView();
        if (view.getParent() instanceof ViewGroup) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
        container.addView(view, new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        screen.onShow();
        current = index;

        for (int i = 0; i < navItems.size(); i++) {
            TextView item = navItems.get(i);
            boolean active = i == index;
            item.setTextColor(getResources().getColor(active ? R.color.accent : R.color.text_muted));
            item.setTypeface(null, active ? android.graphics.Typeface.BOLD : android.graphics.Typeface.NORMAL);
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (current >= 0) {
            screens.get(current).onHide();
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (current >= 0) {
            screens.get(current).onShow();
        }
    }
}
