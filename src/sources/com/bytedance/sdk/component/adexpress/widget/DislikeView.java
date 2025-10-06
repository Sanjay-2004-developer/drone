package com.bytedance.sdk.component.adexpress.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* loaded from: classes2.dex */
public class DislikeView extends View {

    /* renamed from: a */
    private int f7709a;

    /* renamed from: b */
    private int f7710b;

    /* renamed from: c */
    private RectF f7711c;

    /* renamed from: d */
    private Paint f7712d;

    /* renamed from: e */
    private Paint f7713e;

    /* renamed from: f */
    private int f7714f;

    /* renamed from: g */
    private Paint f7715g;

    /* renamed from: h */
    private int f7716h;

    public DislikeView(Context context) {
        super(context);
        m12188a();
    }

    /* renamed from: a */
    private void m12188a() {
        Paint paint = new Paint();
        this.f7712d = paint;
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.f7715g = paint2;
        paint2.setAntiAlias(true);
        Paint paint3 = new Paint();
        this.f7713e = paint3;
        paint3.setAntiAlias(true);
    }

    public void setRadius(int i2) {
        this.f7714f = i2;
    }

    public void setDislikeColor(int i2) {
        this.f7715g.setColor(i2);
    }

    public void setDislikeWidth(int i2) {
        this.f7715g.setStrokeWidth(i2);
    }

    public void setStrokeColor(int i2) {
        this.f7712d.setStyle(Paint.Style.STROKE);
        this.f7712d.setColor(i2);
    }

    public void setStrokeWidth(int i2) {
        this.f7712d.setStrokeWidth(i2);
        this.f7716h = i2;
    }

    public void setBgColor(int i2) {
        this.f7713e.setStyle(Paint.Style.FILL);
        this.f7713e.setColor(i2);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        RectF rectF = this.f7711c;
        int i2 = this.f7714f;
        canvas.drawRoundRect(rectF, i2, i2, this.f7713e);
        RectF rectF2 = this.f7711c;
        int i3 = this.f7714f;
        canvas.drawRoundRect(rectF2, i3, i3, this.f7712d);
        int i4 = this.f7709a;
        int i5 = this.f7710b;
        canvas.drawLine(i4 * 0.3f, i5 * 0.3f, i4 * 0.7f, i5 * 0.7f, this.f7715g);
        int i6 = this.f7709a;
        int i7 = this.f7710b;
        canvas.drawLine(i6 * 0.7f, i7 * 0.3f, i6 * 0.3f, i7 * 0.7f, this.f7715g);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        this.f7709a = i2;
        this.f7710b = i3;
        int i6 = this.f7716h;
        this.f7711c = new RectF(i6, i6, this.f7709a - i6, this.f7710b - i6);
    }
}
