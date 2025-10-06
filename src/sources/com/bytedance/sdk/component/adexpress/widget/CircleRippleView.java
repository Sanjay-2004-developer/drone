package com.bytedance.sdk.component.adexpress.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.view.ViewCompat;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class CircleRippleView extends View {

    /* renamed from: a */
    private int f7685a;

    /* renamed from: b */
    private int f7686b;

    /* renamed from: c */
    private float f7687c;

    /* renamed from: d */
    private int f7688d;

    /* renamed from: e */
    private float f7689e;

    /* renamed from: f */
    private int f7690f;

    /* renamed from: g */
    private boolean f7691g;

    /* renamed from: h */
    private List<Integer> f7692h;

    /* renamed from: i */
    private List<Integer> f7693i;

    /* renamed from: j */
    private Paint f7694j;

    /* renamed from: k */
    private Paint f7695k;

    /* renamed from: l */
    private float f7696l;

    /* renamed from: m */
    private float f7697m;

    /* renamed from: n */
    private int f7698n;

    public CircleRippleView(Context context) {
        this(context, null);
    }

    public CircleRippleView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public CircleRippleView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f7685a = -1;
        this.f7686b = -65536;
        this.f7687c = 18.0f;
        this.f7688d = 3;
        this.f7689e = 50.0f;
        this.f7690f = 2;
        this.f7691g = false;
        this.f7692h = new ArrayList();
        this.f7693i = new ArrayList();
        this.f7698n = 24;
        m12177c();
    }

    /* renamed from: c */
    private void m12177c() {
        Paint paint = new Paint();
        this.f7694j = paint;
        paint.setAntiAlias(true);
        this.f7694j.setStrokeWidth(this.f7698n);
        this.f7692h.add(255);
        this.f7693i.add(0);
        Paint paint2 = new Paint();
        this.f7695k = paint2;
        paint2.setAntiAlias(true);
        this.f7695k.setColor(Color.parseColor("#0FFFFFFF"));
        this.f7695k.setStyle(Paint.Style.FILL);
    }

    @Override // android.view.View
    public void invalidate() {
        if (hasWindowFocus()) {
            super.invalidate();
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            invalidate();
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        float f2 = i2 / 2.0f;
        this.f7696l = f2;
        this.f7697m = i3 / 2.0f;
        float f3 = f2 - (this.f7698n / 2.0f);
        this.f7689e = f3;
        this.f7687c = f3 / 4.0f;
    }

    @Override // android.view.View
    protected void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i3);
        setMeasuredDimension(Math.min(size, size2), Math.min(size, size2));
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        this.f7694j.setShader(new LinearGradient(this.f7696l, 0.0f, this.f7697m, getMeasuredHeight(), -1, ViewCompat.MEASURED_SIZE_MASK, Shader.TileMode.CLAMP));
        int i2 = 0;
        while (true) {
            if (i2 >= this.f7692h.size()) {
                break;
            }
            Integer num = this.f7692h.get(i2);
            this.f7694j.setAlpha(num.intValue());
            Integer num2 = this.f7693i.get(i2);
            if (this.f7687c + num2.intValue() < this.f7689e) {
                canvas.drawCircle(this.f7696l, this.f7697m, this.f7687c + num2.intValue(), this.f7694j);
            }
            if (num.intValue() > 0 && num2.intValue() < this.f7689e) {
                this.f7692h.set(i2, Integer.valueOf(num.intValue() - this.f7690f > 0 ? num.intValue() - (this.f7690f * 3) : 1));
                this.f7693i.set(i2, Integer.valueOf(num2.intValue() + this.f7690f));
            }
            i2++;
        }
        List<Integer> list = this.f7693i;
        if (list.get(list.size() - 1).intValue() >= this.f7689e / this.f7688d) {
            this.f7692h.add(255);
            this.f7693i.add(0);
        }
        if (this.f7693i.size() >= 3) {
            this.f7693i.remove(0);
            this.f7692h.remove(0);
        }
        this.f7694j.setAlpha(255);
        this.f7694j.setColor(this.f7686b);
        canvas.drawCircle(this.f7696l, this.f7697m, this.f7687c, this.f7695k);
        if (this.f7691g) {
            invalidate();
        }
    }

    /* renamed from: a */
    public void m12178a() {
        this.f7691g = true;
        invalidate();
    }

    /* renamed from: b */
    public void m12179b() {
        this.f7691g = false;
        this.f7693i.clear();
        this.f7692h.clear();
        this.f7692h.add(255);
        this.f7693i.add(0);
        invalidate();
    }

    public void setColor(int i2) {
        this.f7685a = i2;
    }

    public void setCoreColor(int i2) {
        this.f7686b = i2;
    }

    public void setCoreRadius(int i2) {
        this.f7687c = i2;
    }

    public void setDiffuseWidth(int i2) {
        this.f7688d = i2;
    }

    public void setMaxWidth(int i2) {
        this.f7689e = i2;
    }

    public void setDiffuseSpeed(int i2) {
        this.f7690f = i2;
    }
}
