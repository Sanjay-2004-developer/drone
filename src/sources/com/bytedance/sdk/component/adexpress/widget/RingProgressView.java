package com.bytedance.sdk.component.adexpress.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* loaded from: classes2.dex */
public class RingProgressView extends View {

    /* renamed from: a */
    private Context f7781a;

    /* renamed from: b */
    private Paint f7782b;

    /* renamed from: c */
    private RectF f7783c;

    /* renamed from: d */
    private float f7784d;

    /* renamed from: e */
    private ValueAnimator f7785e;

    /* renamed from: f */
    private int f7786f;

    /* renamed from: g */
    private boolean f7787g;

    public RingProgressView(Context context) {
        super(context);
        this.f7786f = 1500;
        this.f7781a = context;
        Paint paint = new Paint();
        this.f7782b = paint;
        paint.setAntiAlias(true);
        this.f7782b.setStyle(Paint.Style.STROKE);
        this.f7782b.setStrokeWidth(10.0f);
        this.f7782b.setColor(Color.parseColor("#80FFFFFF"));
        this.f7783c = new RectF();
    }

    /* renamed from: a */
    public void m12237a() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 360.0f);
        this.f7785e = ofFloat;
        ofFloat.setDuration(this.f7786f);
        this.f7785e.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.component.adexpress.widget.RingProgressView.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                RingProgressView.this.f7784d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                RingProgressView.this.requestLayout();
            }
        });
        this.f7785e.start();
    }

    /* renamed from: b */
    public void m12238b() {
        ValueAnimator valueAnimator = this.f7785e;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    /* renamed from: c */
    public void m12239c() {
        this.f7787g = true;
        invalidate();
    }

    public void setDuration(int i2) {
        this.f7786f = i2;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f7787g) {
            return;
        }
        canvas.drawArc(this.f7783c, 270.0f, this.f7784d, false, this.f7782b);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        this.f7783c.set(5.0f, 5.0f, i2 - 5, i3 - 5);
    }

    @Override // android.view.View
    protected void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i3);
        setMeasuredDimension(Math.min(size, size2), Math.min(size, size2));
    }
}
