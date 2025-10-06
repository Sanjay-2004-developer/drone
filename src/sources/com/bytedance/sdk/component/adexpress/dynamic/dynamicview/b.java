package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.GradientDrawable;

/* compiled from: CoverDrawable.java */
/* loaded from: classes2.dex */
public class b extends GradientDrawable {

    /* renamed from: a, reason: collision with root package name */
    protected Path f2849a;

    /* renamed from: b, reason: collision with root package name */
    private final Paint f2850b;

    public b() {
        this.f2849a = new Path();
        Paint paint = new Paint(1);
        this.f2850b = paint;
        paint.setColor(-1);
    }

    public b(GradientDrawable.Orientation orientation, int[] iArr) {
        super(orientation, iArr);
        this.f2849a = new Path();
        Paint paint = new Paint(1);
        this.f2850b = paint;
        paint.setColor(-1);
    }

    @Override // android.graphics.drawable.GradientDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Path path = this.f2849a;
        if (path == null || path.isEmpty()) {
            a(canvas);
            return;
        }
        int saveLayer = canvas.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), this.f2850b, 31);
        a(canvas);
        this.f2850b.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        canvas.drawPath(this.f2849a, this.f2850b);
        this.f2850b.setXfermode(null);
        canvas.restoreToCount(saveLayer);
    }

    protected void a(Canvas canvas) {
        super.draw(canvas);
    }

    public void a(int i2, int i3, int i4, int i5) {
        this.f2849a.addRect(i2, i3, i4, i5, Path.Direction.CW);
        invalidateSelf();
    }
}
