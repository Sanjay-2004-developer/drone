package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.GradientDrawable;

/* compiled from: CoverDrawable.java */
/* renamed from: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.b */
/* loaded from: classes2.dex */
public class C2245b extends GradientDrawable {

    /* renamed from: a */
    protected Path f7491a;

    /* renamed from: b */
    private final Paint f7492b;

    public C2245b() {
        this.f7491a = new Path();
        Paint paint = new Paint(1);
        this.f7492b = paint;
        paint.setColor(-1);
    }

    public C2245b(GradientDrawable.Orientation orientation, int[] iArr) {
        super(orientation, iArr);
        this.f7491a = new Path();
        Paint paint = new Paint(1);
        this.f7492b = paint;
        paint.setColor(-1);
    }

    @Override // android.graphics.drawable.GradientDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Path path = this.f7491a;
        if (path == null || path.isEmpty()) {
            mo12099a(canvas);
            return;
        }
        int saveLayer = canvas.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), this.f7492b, 31);
        mo12099a(canvas);
        this.f7492b.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        canvas.drawPath(this.f7491a, this.f7492b);
        this.f7492b.setXfermode(null);
        canvas.restoreToCount(saveLayer);
    }

    /* renamed from: a */
    protected void mo12099a(Canvas canvas) {
        super.draw(canvas);
    }

    /* renamed from: a */
    public void m12100a(int i2, int i3, int i4, int i5) {
        this.f7491a.addRect(i2, i3, i4, i5, Path.Direction.CW);
        invalidateSelf();
    }
}
