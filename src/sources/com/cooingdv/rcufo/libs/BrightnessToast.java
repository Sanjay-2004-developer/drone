package com.cooingdv.rcufo.libs;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import com.cooingdv.rcufo.C3197R;
import com.cooingdv.rcufo.libs.verticalseekbar.VerticalSeekBar;
import com.cooingdv.rcufo.utils.AppUtils;

/* loaded from: classes2.dex */
public class BrightnessToast {
    private static final int maxValue = 255;
    private Activity context;
    private VerticalSeekBar sbBrightness;
    private Toast toast;

    public static int getMaxValue() {
        return 255;
    }

    public BrightnessToast(Activity activity) {
        this.context = activity;
    }

    public void show(int i2) {
        int screenBrightness = AppUtils.getScreenBrightness(this.context);
        if (this.toast == null) {
            this.toast = new Toast(this.context);
            View inflate = LayoutInflater.from(this.context).inflate(C3197R.layout.view_brightness, (ViewGroup) null);
            VerticalSeekBar verticalSeekBar = (VerticalSeekBar) inflate.findViewById(C3197R.id.view_brightness_seek_progress);
            this.sbBrightness = verticalSeekBar;
            verticalSeekBar.setMax(255);
            this.sbBrightness.setProgress(screenBrightness);
            this.toast.setView(inflate);
            this.toast.setGravity(17, 0, 0);
            this.toast.setDuration(0);
        }
        int min = Math.min(i2 + screenBrightness, 255);
        if (min >= 0) {
            this.sbBrightness.setProgress(min);
            AppUtils.setBrightness(this.context, min);
        } else {
            this.sbBrightness.setProgress(screenBrightness);
        }
        this.toast.show();
    }
}
