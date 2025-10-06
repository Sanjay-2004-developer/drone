package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import androidx.core.view.ViewCompat;

/* compiled from: DynamicShadowDrawable.java */
/* renamed from: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.c */
/* loaded from: classes2.dex */
public class C2246c extends Drawable {

    /* renamed from: a */
    private Paint f7493a;

    /* renamed from: b */
    private int f7494b;

    /* renamed from: c */
    private int f7495c;

    /* renamed from: d */
    private RectF f7496d;

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public C2246c(int i2, int i3) {
        this.f7495c = i2;
        this.f7494b = i3;
        Paint paint = new Paint();
        this.f7493a = paint;
        paint.setColor(0);
        this.f7493a.setAntiAlias(true);
        this.f7493a.setShadowLayer(i3, 0.0f, 0.0f, ViewCompat.MEASURED_STATE_MASK);
        this.f7493a.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_ATOP));
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(int i2, int i3, int i4, int i5) {
        super.setBounds(i2, i3, i4, i5);
        int i6 = this.f7494b;
        this.f7496d = new RectF(i2 + i6, i3 + i6, i4 - i6, i5 - i6);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        RectF rectF = this.f7496d;
        int i2 = this.f7495c;
        canvas.drawRoundRect(rectF, i2, i2, this.f7493a);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i2) {
        this.f7493a.setAlpha(i2);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f7493a.setColorFilter(colorFilter);
    }
}
