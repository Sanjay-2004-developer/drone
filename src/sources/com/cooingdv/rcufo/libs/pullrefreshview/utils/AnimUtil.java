package com.cooingdv.rcufo.libs.pullrefreshview.utils;

import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.nineoldandroids.animation.ObjectAnimator;
import com.nineoldandroids.view.ViewHelper;

/* loaded from: classes2.dex */
public class AnimUtil {
    public static void startRotation(View view, float f2) {
        ObjectAnimator.ofFloat(view, "rotation", ViewHelper.getRotation(view), f2).start();
    }

    public static void startRotation(View view, float f2, long j2, long j3) {
        ObjectAnimator duration = ObjectAnimator.ofFloat(view, "rotation", ViewHelper.getRotation(view), f2).setDuration(j2);
        duration.setStartDelay(j3);
        duration.start();
    }

    public static void startRotation(View view, float f2, long j2, long j3, int i2) {
        ObjectAnimator duration = ObjectAnimator.ofFloat(view, "rotation", ViewHelper.getRotation(view), f2).setDuration(j2);
        duration.setStartDelay(j3);
        duration.setRepeatCount(i2);
        duration.setInterpolator(new LinearInterpolator());
        duration.start();
    }

    public static void startShow(View view, float f2, long j2, long j3) {
        ViewHelper.setAlpha(view, f2);
        view.setVisibility(0);
        ObjectAnimator duration = ObjectAnimator.ofFloat(view, "alpha", f2, 1.0f).setDuration(j2);
        duration.setStartDelay(j3);
        duration.start();
    }

    public static void startHide(View view, long j2, long j3) {
        view.setVisibility(0);
        ObjectAnimator duration = ObjectAnimator.ofFloat(view, "alpha", ViewHelper.getAlpha(view), 0.0f).setDuration(j2);
        duration.setStartDelay(j3);
        duration.start();
    }

    public static void startShow(View view, float f2) {
        ViewHelper.setAlpha(view, f2);
        view.setVisibility(0);
        ObjectAnimator.ofFloat(view, "alpha", f2, 1.0f).start();
    }

    public static void startHide(View view) {
        view.setVisibility(0);
        ObjectAnimator.ofFloat(view, "alpha", ViewHelper.getAlpha(view), 0.0f).start();
    }

    public static void startScale(View view, float f2) {
        ObjectAnimator.ofFloat(view, "scaleX", ViewHelper.getScaleX(view), f2).start();
        ObjectAnimator.ofFloat(view, "scaleY", ViewHelper.getScaleY(view), f2).start();
    }

    public static void startScale(View view, float f2, long j2, long j3, Interpolator interpolator) {
        ObjectAnimator duration = ObjectAnimator.ofFloat(view, "scaleX", ViewHelper.getScaleX(view), f2).setDuration(j2);
        duration.setStartDelay(j3);
        duration.setInterpolator(interpolator);
        duration.start();
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(view, "scaleY", ViewHelper.getScaleY(view), f2).setDuration(j2);
        duration2.setStartDelay(j3);
        duration2.setInterpolator(interpolator);
        duration2.start();
    }

    public static void startScale(View view, float f2, float f3) {
        ObjectAnimator.ofFloat(view, "scaleX", f2, f3).start();
        ObjectAnimator.ofFloat(view, "scaleY", f2, f3).start();
    }

    public static void startScale(View view, float f2, float f3, long j2, long j3, Interpolator interpolator) {
        ObjectAnimator duration = ObjectAnimator.ofFloat(view, "scaleX", f2, f3).setDuration(j2);
        duration.setStartDelay(j3);
        duration.setInterpolator(interpolator);
        duration.start();
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(view, "scaleY", f2, f3).setDuration(j2);
        duration2.setStartDelay(j3);
        duration2.setInterpolator(interpolator);
        duration2.start();
    }

    public static void startFromY(View view, float f2) {
        ObjectAnimator.ofFloat(view, "translationY", f2, 0.0f).start();
    }

    public static void startToY(View view, float f2) {
        ObjectAnimator.ofFloat(view, "translationY", 0.0f, f2).start();
    }
}
