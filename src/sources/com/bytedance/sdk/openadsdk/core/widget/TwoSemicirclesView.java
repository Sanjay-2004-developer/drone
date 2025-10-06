package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;

/* loaded from: classes2.dex */
public class TwoSemicirclesView extends View {

    /* renamed from: a */
    private final RectF f12311a;

    /* renamed from: b */
    private int f12312b;

    /* renamed from: c */
    private int f12313c;

    /* renamed from: d */
    private Paint f12314d;

    /* renamed from: e */
    private Paint f12315e;

    /* renamed from: f */
    private float f12316f;

    /* renamed from: g */
    private float f12317g;

    /* renamed from: h */
    private final int f12318h;

    /* renamed from: i */
    private final int f12319i;

    public TwoSemicirclesView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f12316f = -90.0f;
        this.f12317g = 220.0f;
        this.f12318h = Color.parseColor("#FFFFFF");
        this.f12319i = Color.parseColor("#C4C4C4");
        m17435a();
        float f2 = this.f12317g;
        this.f12311a = new RectF(-f2, -f2, f2, f2);
    }

    /* renamed from: a */
    private void m17435a() {
        Paint paint = new Paint();
        this.f12314d = paint;
        paint.setColor(this.f12318h);
        this.f12314d.setStyle(Paint.Style.STROKE);
        this.f12314d.setStrokeWidth(4.0f);
        this.f12314d.setAlpha(20);
        Paint paint2 = new Paint(this.f12314d);
        this.f12315e = paint2;
        paint2.setColor(this.f12319i);
        this.f12315e.setAlpha(255);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        this.f12312b = i2;
        this.f12313c = i3;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        RectF rectF = this.f12311a;
        float f2 = this.f12317g;
        rectF.set(-f2, -f2, f2, f2);
        canvas.translate(this.f12312b / 2, this.f12313c / 2);
        canvas.drawArc(this.f12311a, this.f12316f, 180.0f, false, this.f12314d);
        canvas.drawArc(this.f12311a, this.f12316f + 180.0f, 180.0f, false, this.f12315e);
    }

    public void setCurrentStartAngle(float f2) {
        this.f12316f = f2;
        postInvalidate();
    }

    public void setRadius(float f2) {
        this.f12317g = f2;
        postInvalidate();
    }

    public void setPaintOne(Paint paint) {
        this.f12314d = paint;
        postInvalidate();
    }

    public Paint getPaintOne() {
        return this.f12314d;
    }

    public void setPaintTwo(Paint paint) {
        this.f12315e = paint;
        postInvalidate();
    }

    public Paint getPaintTwo() {
        return this.f12315e;
    }
}
