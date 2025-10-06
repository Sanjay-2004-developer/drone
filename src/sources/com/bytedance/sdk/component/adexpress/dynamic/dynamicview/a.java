package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;

/* compiled from: BitmapCoverDrawable.java */
/* loaded from: classes2.dex */
public class a extends b {

    /* renamed from: c, reason: collision with root package name */
    private final Bitmap f2847c;

    /* renamed from: b, reason: collision with root package name */
    private final Rect f2846b = new Rect();

    /* renamed from: d, reason: collision with root package name */
    private final Paint f2848d = new Paint(1);

    public a(Bitmap bitmap, b bVar) {
        this.f2847c = bitmap;
        if (bVar != null) {
            this.f2849a = bVar.f2849a;
        }
    }

    @Override // android.graphics.drawable.GradientDrawable, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        int height = rect.height();
        int width = rect.width();
        int width2 = this.f2847c.getWidth();
        int height2 = this.f2847c.getHeight();
        this.f2846b.set(0, 0, width2, height2);
        if (height2 >= height && width2 >= width) {
            if (width2 > width) {
                this.f2846b.left = (width2 - width) / 2;
                Rect rect2 = this.f2846b;
                rect2.right = rect2.left + width;
            }
            if (height2 > height) {
                this.f2846b.top = (height2 - height) / 2;
                Rect rect3 = this.f2846b;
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
            this.f2846b.top = (height2 - i2) / 2;
            Rect rect4 = this.f2846b;
            rect4.bottom = rect4.top + i2;
            return;
        }
        int i3 = (int) ((f7 / f2) * f4);
        this.f2846b.left = (width2 - i3) / 2;
        Rect rect5 = this.f2846b;
        rect5.right = rect5.left + i3;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.b
    protected void a(Canvas canvas) {
        canvas.drawBitmap(this.f2847c, this.f2846b, getBounds(), this.f2848d);
    }
}
