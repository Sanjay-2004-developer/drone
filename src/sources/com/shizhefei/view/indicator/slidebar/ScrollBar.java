package com.shizhefei.view.indicator.slidebar;

import android.view.View;

/* loaded from: classes4.dex */
public interface ScrollBar {

    public enum Gravity {
        TOP,
        TOP_FLOAT,
        BOTTOM,
        BOTTOM_FLOAT,
        CENTENT,
        CENTENT_BACKGROUND
    }

    Gravity getGravity();

    int getHeight(int i2);

    View getSlideView();

    int getWidth(int i2);

    void onPageScrolled(int i2, float f2, int i3);
}
