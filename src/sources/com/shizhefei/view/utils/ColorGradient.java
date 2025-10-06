package com.shizhefei.view.utils;

import android.graphics.Color;

/* loaded from: classes4.dex */
public class ColorGradient {
    private int color1;
    private int[] color1Values;
    private int color2;
    private int[] color2Values;
    private int count;

    public ColorGradient(int i2, int i3, int i4) {
        this.color1 = i2;
        this.color2 = i3;
        this.count = i4;
        this.color1Values = toColorValue(i2);
        this.color2Values = toColorValue(i3);
    }

    public int getColor(int i2) {
        int[] iArr = new int[4];
        int i3 = 0;
        while (true) {
            if (i3 < this.color2Values.length) {
                iArr[i3] = (int) (this.color1Values[i3] + ((((r3[i3] - r4) * 1.0d) / this.count) * i2));
                i3++;
            } else {
                return Color.argb(iArr[0], iArr[1], iArr[2], iArr[3]);
            }
        }
    }

    private int[] toColorValue(int i2) {
        return new int[]{Color.alpha(i2), Color.red(i2), Color.green(i2), Color.blue(i2)};
    }

    public int getColor1() {
        return this.color1;
    }

    public int getColor2() {
        return this.color2;
    }

    public int getCount() {
        return this.count;
    }
}
