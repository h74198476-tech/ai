package com.example.tapcounter;

import android.view.View;

public interface Screen {
    View getView();

    void onShow();

    void onHide();
}
