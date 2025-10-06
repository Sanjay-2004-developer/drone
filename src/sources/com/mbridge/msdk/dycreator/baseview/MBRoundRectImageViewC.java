package com.mbridge.msdk.dycreator.baseview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.mbridge.msdk.foundation.tools.C7712aa;

/* loaded from: classes3.dex */
public class MBRoundRectImageViewC extends MBImageView {

    /* renamed from: a */
    private Paint f19464a;

    public MBRoundRectImageViewC(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f19464a = new Paint();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        try {
            Drawable drawable = getDrawable();
            if (drawable == null) {
                super.onDraw(canvas);
                return;
            }
            Bitmap m24668a = m24668a(((BitmapDrawable) drawable).getBitmap());
            if (m24668a != null && !m24668a.isRecycled()) {
                Bitmap m24669a = m24669a(m24668a, 30);
                if (m24669a != null && !m24669a.isRecycled()) {
                    Rect rect = new Rect(0, 0, m24669a.getWidth(), m24669a.getHeight());
                    this.f19464a.reset();
                    canvas.drawBitmap(m24669a, rect, rect, this.f19464a);
                    return;
                }
                super.onDraw(canvas);
                return;
            }
            super.onDraw(canvas);
        } catch (Exception e2) {
            C7712aa.m26198d("MBRoundRectImageViewC", e2.getMessage());
        }
    }

    /* renamed from: a */
    private Bitmap m24668a(Bitmap bitmap) {
        if (bitmap != null && !bitmap.isRecycled()) {
            try {
                int width = getWidth();
                float height = getHeight() / bitmap.getHeight();
                Matrix matrix = new Matrix();
                matrix.postScale(width / bitmap.getWidth(), height);
                return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
            } catch (Exception e2) {
                C7712aa.m26198d("MBRoundRectImageViewC", e2.getMessage());
            }
        }
        return bitmap;
    }

    /* renamed from: a */
    private Bitmap m24669a(Bitmap bitmap, int i2) {
        if (bitmap != null && !bitmap.isRecycled()) {
            try {
                BitmapShader bitmapShader = new BitmapShader(bitmap, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP);
                Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_4444);
                Canvas canvas = new Canvas(createBitmap);
                Paint paint = new Paint();
                paint.setAntiAlias(true);
                paint.setShader(bitmapShader);
                float f2 = i2;
                canvas.drawRoundRect(new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight()), f2, f2, paint);
                return createBitmap;
            } catch (Exception e2) {
                C7712aa.m26198d("MBRoundRectImageViewC", e2.getMessage());
            }
        }
        return bitmap;
    }
}
