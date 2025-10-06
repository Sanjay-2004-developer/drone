package com.bytedance.sdk.openadsdk.core.customview;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RotateDrawable;
import android.graphics.drawable.ScaleDrawable;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;

/* loaded from: classes2.dex */
public class PAGProgressBar extends FrameLayout {

    /* renamed from: a */
    private int f10943a;

    /* renamed from: b */
    private int f10944b;

    /* renamed from: c */
    private Drawable f10945c;

    /* renamed from: d */
    private Drawable f10946d;

    /* renamed from: e */
    private Drawable f10947e;

    /* renamed from: f */
    private boolean f10948f;

    /* renamed from: g */
    private ValueAnimator f10949g;

    public void setProgress(int i2) {
        this.f10944b = i2;
        Drawable drawable = this.f10945c;
        if (drawable != null) {
            drawable.setLevel((int) ((i2 * 10000.0f) / this.f10943a));
        }
    }

    public void setMax(int i2) {
        this.f10943a = i2;
    }

    public void setProgressDrawable(Drawable drawable) {
        this.f10946d = drawable;
        setBackground(drawable);
        Drawable drawable2 = this.f10946d;
        if (drawable2 instanceof LayerDrawable) {
            int numberOfLayers = ((LayerDrawable) drawable2).getNumberOfLayers();
            for (int i2 = 0; i2 < numberOfLayers; i2++) {
                Drawable drawable3 = ((LayerDrawable) this.f10946d).getDrawable(i2);
                if ((drawable3 instanceof ScaleDrawable) || (drawable3 instanceof ClipDrawable)) {
                    this.f10945c = drawable3;
                }
            }
        }
        Drawable drawable4 = this.f10946d;
        if (drawable4 instanceof RotateDrawable) {
            this.f10945c = drawable4;
        }
    }

    public void setIndeterminateDrawable(Drawable drawable) {
        this.f10947e = drawable;
        setProgressDrawable(drawable);
        if (this.f10948f && this.f10949g == null) {
            m15606a();
        }
    }

    public PAGProgressBar(Context context) {
        super(context);
        this.f10943a = 100;
    }

    public PAGProgressBar(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f10943a = 100;
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        C2886a.m15610a(layoutParams);
        super.setLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void setPadding(int i2, int i3, int i4, int i5) {
        super.setPaddingRelative(i2, i3, i4, i5);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f10948f = true;
        if (this.f10947e != null) {
            m15606a();
        }
    }

    /* renamed from: a */
    private void m15606a() {
        ValueAnimator ofInt = ValueAnimator.ofInt(0, 10000);
        this.f10949g = ofInt;
        ofInt.setDuration(2000L);
        this.f10949g.setRepeatCount(-1);
        this.f10949g.setInterpolator(new LinearInterpolator());
        this.f10949g.setRepeatMode(1);
        this.f10949g.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.core.customview.PAGProgressBar.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                PAGProgressBar.this.setProgress(((Integer) valueAnimator.getAnimatedValue()).intValue());
            }
        });
        this.f10949g.start();
        setMax(10000);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f10948f = false;
        ValueAnimator valueAnimator = this.f10949g;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f10949g.removeAllUpdateListeners();
            this.f10949g = null;
        }
    }
}
