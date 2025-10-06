package com.bytedance.sdk.component.adexpress.widget;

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
import android.widget.ImageView;

/* loaded from: classes2.dex */
public class TTRoundRectImageView extends ImageView {

    /* renamed from: a */
    private Paint f7866a;

    /* renamed from: b */
    private int f7867b;

    /* renamed from: c */
    private int f7868c;

    /* renamed from: d */
    private Matrix f7869d;

    public TTRoundRectImageView(Context context) {
        this(context, null);
    }

    public TTRoundRectImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TTRoundRectImageView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f7867b = 25;
        this.f7868c = 25;
        Paint paint = new Paint();
        this.f7866a = paint;
        paint.setAntiAlias(true);
        this.f7866a.setFilterBitmap(true);
        this.f7869d = new Matrix();
    }

    public void setXRound(int i2) {
        this.f7867b = i2;
        postInvalidate();
    }

    public void setYRound(int i2) {
        this.f7868c = i2;
        postInvalidate();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        Drawable drawable = getDrawable();
        if (drawable != null) {
            Bitmap m12267a = m12267a(drawable);
            if (m12267a != null) {
                BitmapShader bitmapShader = new BitmapShader(m12267a, Shader.TileMode.REPEAT, Shader.TileMode.REPEAT);
                float max = (m12267a.getWidth() == getWidth() && m12267a.getHeight() == getHeight()) ? 1.0f : Math.max((getWidth() * 1.0f) / m12267a.getWidth(), (getHeight() * 1.0f) / m12267a.getHeight());
                this.f7869d.setScale(max, max);
                bitmapShader.setLocalMatrix(this.f7869d);
                this.f7866a.setShader(bitmapShader);
                canvas.drawRoundRect(new RectF(0.0f, 0.0f, getWidth(), getHeight()), this.f7867b, this.f7868c, this.f7866a);
                return;
            }
            super.onDraw(canvas);
            return;
        }
        super.onDraw(canvas);
    }

    /* renamed from: a */
    private Bitmap m12267a(Drawable drawable) {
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
