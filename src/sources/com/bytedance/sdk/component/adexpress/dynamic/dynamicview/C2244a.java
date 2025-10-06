package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;

/* compiled from: BitmapCoverDrawable.java */
/* renamed from: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.a */
/* loaded from: classes2.dex */
public class C2244a extends C2245b {

    /* renamed from: c */
    private final Bitmap f7489c;

    /* renamed from: b */
    private final Rect f7488b = new Rect();

    /* renamed from: d */
    private final Paint f7490d = new Paint(1);

    public C2244a(Bitmap bitmap, C2245b c2245b) {
        this.f7489c = bitmap;
        if (c2245b != null) {
            this.f7491a = c2245b.f7491a;
        }
    }

    @Override // android.graphics.drawable.GradientDrawable, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        int height = rect.height();
        int width = rect.width();
        int width2 = this.f7489c.getWidth();
        int height2 = this.f7489c.getHeight();
        this.f7488b.set(0, 0, width2, height2);
        if (height2 >= height && width2 >= width) {
            if (width2 > width) {
                this.f7488b.left = (width2 - width) / 2;
                Rect rect2 = this.f7488b;
                rect2.right = rect2.left + width;
            }
            if (height2 > height) {
                this.f7488b.top = (height2 - height) / 2;
                Rect rect3 = this.f7488b;
                rect3.bottom = rect3.top + height;
                return;
            }
            return;
        }
        float f2 = height;
        float f3 = f2 * 1.0f;
        float f4 = height2;
        float f5 = f3 / f4;
        float f6 = width;
        float f7 = 1.0f * f6;
        float f8 = width2;
        if (Math.max(f5, f7 / f8) > f5) {
            int i2 = (int) ((f3 / f6) * f8);
            this.f7488b.top = (height2 - i2) / 2;
            Rect rect4 = this.f7488b;
            rect4.bottom = rect4.top + i2;
            return;
        }
        int i3 = (int) ((f7 / f2) * f4);
        this.f7488b.left = (width2 - i3) / 2;
        Rect rect5 = this.f7488b;
        rect5.right = rect5.left + i3;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.C2245b
    /* renamed from: a */
    protected void mo12099a(Canvas canvas) {
        canvas.drawBitmap(this.f7489c, this.f7488b, getBounds(), this.f7490d);
    }
}
