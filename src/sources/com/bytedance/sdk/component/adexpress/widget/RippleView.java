package com.bytedance.sdk.component.adexpress.widget;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.view.animation.LinearInterpolator;

/* loaded from: classes2.dex */
public class RippleView extends View {

    /* renamed from: a */
    private float f7789a;

    /* renamed from: b */
    private float f7790b;

    /* renamed from: c */
    private ValueAnimator f7791c;

    /* renamed from: d */
    private ValueAnimator f7792d;

    /* renamed from: e */
    private Paint f7793e;

    /* renamed from: f */
    private long f7794f;

    /* renamed from: g */
    private float f7795g;

    /* renamed from: h */
    private float f7796h;

    /* renamed from: i */
    private Animator.AnimatorListener f7797i;

    /* renamed from: j */
    private int f7798j;

    public RippleView(Context context, int i2) {
        super(context);
        this.f7794f = 300L;
        this.f7795g = 0.0f;
        this.f7798j = i2;
        m12241a();
    }

    /* renamed from: a */
    public void m12241a() {
        Paint paint = new Paint(1);
        this.f7793e = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f7793e.setColor(this.f7798j);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        this.f7789a = i2 / 2.0f;
        this.f7790b = i3 / 2.0f;
        this.f7796h = (float) (Math.hypot(i2, i3) / 2.0d);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawCircle(this.f7789a, this.f7790b, this.f7795g, this.f7793e);
    }

    /* renamed from: b */
    public void m12242b() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.f7796h);
        this.f7791c = ofFloat;
        ofFloat.setDuration(this.f7794f);
        this.f7791c.setInterpolator(new LinearInterpolator());
        this.f7791c.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.component.adexpress.widget.RippleView.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                RippleView.this.f7795g = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                RippleView.this.invalidate();
            }
        });
        this.f7791c.start();
    }

    /* renamed from: c */
    public void m12243c() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.f7796h, 0.0f);
        this.f7792d = ofFloat;
        ofFloat.setDuration(this.f7794f);
        this.f7792d.setInterpolator(new LinearInterpolator());
        this.f7792d.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.component.adexpress.widget.RippleView.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                RippleView.this.f7795g = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                RippleView.this.invalidate();
            }
        });
        Animator.AnimatorListener animatorListener = this.f7797i;
        if (animatorListener != null) {
            this.f7792d.addListener(animatorListener);
        }
        this.f7792d.start();
    }

    public void setAnimationListener(Animator.AnimatorListener animatorListener) {
        this.f7797i = animatorListener;
    }
}
