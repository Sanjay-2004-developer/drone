package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;

/* loaded from: classes2.dex */
public class TTRoundRectImageView extends PAGImageView {

    /* renamed from: a */
    private final Paint f12305a;

    /* renamed from: b */
    private int f12306b;

    /* renamed from: c */
    private int f12307c;

    /* renamed from: d */
    private final Matrix f12308d;

    /* renamed from: e */
    private final RectF f12309e;

    /* renamed from: f */
    private BitmapShader f12310f;

    public TTRoundRectImageView(Context context) {
        this(context, null);
    }

    public TTRoundRectImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TTRoundRectImageView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f12306b = 25;
        this.f12307c = 25;
        this.f12309e = new RectF();
        Paint paint = new Paint();
        this.f12305a = paint;
        paint.setAntiAlias(true);
        paint.setFilterBitmap(true);
        this.f12308d = new Matrix();
    }

    public void setXRound(int i2) {
        this.f12306b = i2;
        postInvalidate();
    }

    public void setYRound(int i2) {
        this.f12307c = i2;
        postInvalidate();
    }

    @Override // android.view.View
    protected void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        this.f12309e.set(0.0f, 0.0f, i2, i3);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        Bitmap m17434a;
        Drawable drawable = getDrawable();
        if (drawable == null) {
            super.onDraw(canvas);
            return;
        }
        if (this.f12310f == null && (m17434a = m17434a(drawable)) != null) {
            this.f12310f = new BitmapShader(m17434a, Shader.TileMode.REPEAT, Shader.TileMode.REPEAT);
            float max = (m17434a.getWidth() == getWidth() && m17434a.getHeight() == getHeight()) ? 1.0f : Math.max((getWidth() * 1.0f) / m17434a.getWidth(), (getHeight() * 1.0f) / m17434a.getHeight());
            this.f12308d.setScale(max, max);
            this.f12310f.setLocalMatrix(this.f12308d);
        }
        BitmapShader bitmapShader = this.f12310f;
        if (bitmapShader != null) {
            this.f12305a.setShader(bitmapShader);
            canvas.drawRoundRect(this.f12309e, this.f12306b, this.f12307c, this.f12305a);
        } else {
            super.onDraw(canvas);
        }
    }

    @Override // android.view.View
    public void unscheduleDrawable(Drawable drawable) {
        super.unscheduleDrawable(drawable);
        this.f12310f = null;
    }

    /* renamed from: a */
    private Bitmap m17434a(Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        int width = drawable.getIntrinsicWidth() <= 0 ? getWidth() : drawable.getIntrinsicWidth();
        int height = drawable.getIntrinsicHeight() <= 0 ? getHeight() : drawable.getIntrinsicHeight();
        Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        drawable.setBounds(0, 0, width, height);
        drawable.draw(canvas);
        return createBitmap;
    }
}
