package com.bytedance.sdk.openadsdk.component.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.widget.TextView;
import androidx.core.view.ViewCompat;

/* loaded from: classes2.dex */
public class ButtonFlash extends TextView {

    /* renamed from: a */
    private int f10695a;

    /* renamed from: b */
    private int f10696b;

    /* renamed from: c */
    private Paint f10697c;

    /* renamed from: d */
    private LinearGradient f10698d;

    /* renamed from: e */
    private RectF f10699e;

    /* renamed from: f */
    private Matrix f10700f;

    /* renamed from: g */
    private ValueAnimator f10701g;

    /* renamed from: h */
    private boolean f10702h;

    public ButtonFlash(Context context) {
        super(context);
        this.f10702h = true;
        m15392b();
    }

    /* renamed from: b */
    private void m15392b() {
        this.f10699e = new RectF();
        this.f10697c = new Paint();
        m15394c();
    }

    @Override // android.view.View
    protected void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        this.f10695a = i2;
        this.f10696b = i3;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, this.f10695a / 2.0f, this.f10696b, new int[]{ViewCompat.MEASURED_SIZE_MASK, 1358954495, ViewCompat.MEASURED_SIZE_MASK}, new float[]{0.1f, 0.3f, 0.5f}, Shader.TileMode.CLAMP);
        this.f10698d = linearGradient;
        this.f10697c.setShader(linearGradient);
        this.f10697c.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.LIGHTEN));
        Matrix matrix = new Matrix();
        this.f10700f = matrix;
        matrix.setTranslate(-this.f10695a, this.f10696b);
        this.f10698d.setLocalMatrix(this.f10700f);
        this.f10699e.set(0.0f, 0.0f, this.f10695a, this.f10696b);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f10700f != null) {
            canvas.drawRoundRect(this.f10699e, 100.0f, 100.0f, this.f10697c);
        }
    }

    /* renamed from: c */
    private void m15394c() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f10701g = ofFloat;
        ofFloat.setDuration(3000L);
        this.f10701g.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.component.view.ButtonFlash.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((ButtonFlash.this.f10695a * 2) * ((Float) valueAnimator.getAnimatedValue()).floatValue()) - ButtonFlash.this.f10695a;
                if (ButtonFlash.this.f10700f != null) {
                    ButtonFlash.this.f10700f.setTranslate(floatValue, ButtonFlash.this.f10696b);
                }
                if (ButtonFlash.this.f10698d != null) {
                    ButtonFlash.this.f10698d.setLocalMatrix(ButtonFlash.this.f10700f);
                }
                ButtonFlash.this.invalidate();
            }
        });
        if (this.f10702h) {
            this.f10701g.setRepeatCount(-1);
            ValueAnimator valueAnimator = this.f10701g;
            if (valueAnimator != null) {
                valueAnimator.start();
            }
        }
    }

    public void setAutoRun(boolean z) {
        this.f10702h = z;
    }

    /* renamed from: a */
    public void m15396a() {
        ValueAnimator valueAnimator = this.f10701g;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
            this.f10701g.cancel();
            invalidate();
        }
    }
}
