package com.example.tapcounter;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.HapticFeedbackConstants;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;

public class StopwatchScreen implements Screen {

    private final View root;
    private final TextView timeView;
    private final TextView lapsView;
    private final Button startButton;
    private final Button resetButton;

    private final Handler handler = new Handler(Looper.getMainLooper());
    private final List<Long> laps = new ArrayList<>();

    private long accumulatedMs = 0L;
    private long startedAt = 0L;
    private boolean running = false;
    private boolean visible = false;

    private final Runnable ticker = new Runnable() {
        @Override
        public void run() {
            timeView.setText(format(elapsedMs()));
            if (running && visible) {
                handler.postDelayed(this, 47);
            }
        }
    };

    public StopwatchScreen(Activity activity, ViewGroup parent) {
        root = activity.getLayoutInflater().inflate(R.layout.screen_stopwatch, parent, false);
        timeView = root.findViewById(R.id.sw_time);
        lapsView = root.findViewById(R.id.sw_laps);
        startButton = root.findViewById(R.id.sw_start);
        resetButton = root.findViewById(R.id.sw_reset);

        startButton.setOnClickListener(v -> {
            if (running) {
                pause();
            } else {
                start();
            }
            v.performHapticFeedback(HapticFeedbackConstants.VIRTUAL_KEY);
        });

        resetButton.setOnClickListener(v -> {
            if (running) {
                addLap();
            } else {
                reset();
            }
            v.performHapticFeedback(HapticFeedbackConstants.LONG_PRESS);
        });

        updateButtons();
        renderLaps();
    }

    private long elapsedMs() {
        return running ? accumulatedMs + (SystemClock.elapsedRealtime() - startedAt) : accumulatedMs;
    }

    private void start() {
        startedAt = SystemClock.elapsedRealtime();
        running = true;
        visible = true;
        handler.post(ticker);
        updateButtons();
    }

    private void pause() {
        accumulatedMs += SystemClock.elapsedRealtime() - startedAt;
        running = false;
        handler.removeCallbacks(ticker);
        timeView.setText(format(accumulatedMs));
        updateButtons();
    }

    private void reset() {
        running = false;
        accumulatedMs = 0L;
        handler.removeCallbacks(ticker);
        timeView.setText(format(0L));
        laps.clear();
        renderLaps();
        updateButtons();
    }

    private void addLap() {
        laps.add(elapsedMs());
        renderLaps();
    }

    private void updateButtons() {
        startButton.setText(running ? R.string.pause : R.string.start);
        resetButton.setText(running ? "Lap" : root.getContext().getString(R.string.reset));
    }

    private void renderLaps() {
        if (laps.isEmpty()) {
            lapsView.setText("Laps appear here");
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = laps.size() - 1; i >= 0; i--) {
            sb.append("Lap ").append(i + 1).append("   ").append(format(laps.get(i)));
            if (i > 0) {
                sb.append('\n');
            }
        }
        lapsView.setText(sb.toString());
    }

    private static String format(long ms) {
        long totalCs = ms / 10;
        long cs = totalCs % 100;
        long totalSec = totalCs / 100;
        long sec = totalSec % 60;
        long min = totalSec / 60;
        return String.format(java.util.Locale.US, "%02d:%02d.%02d", min, sec, cs);
    }

    @Override
    public View getView() {
        return root;
    }

    @Override
    public void onShow() {
        visible = true;
        timeView.setText(format(elapsedMs()));
        if (running) {
            handler.post(ticker);
        }
    }

    @Override
    public void onHide() {
        visible = false;
        handler.removeCallbacks(ticker);
    }
}
