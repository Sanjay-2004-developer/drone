package com.mbridge.msdk.videocommon.view;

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
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.widget.MBImageView;

/* loaded from: classes4.dex */
public class RoundImageView extends MBImageView {

    /* renamed from: a */
    private int f24561a;

    /* renamed from: b */
    private int f24562b;

    /* renamed from: c */
    private Paint f24563c;

    /* renamed from: d */
    private int f24564d;

    /* renamed from: e */
    private Matrix f24565e;

    /* renamed from: f */
    private BitmapShader f24566f;

    /* renamed from: g */
    private int f24567g;

    /* renamed from: h */
    private RectF f24568h;

    public RoundImageView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f24565e = new Matrix();
        Paint paint = new Paint();
        this.f24563c = paint;
        paint.setAntiAlias(true);
        this.f24562b = (int) TypedValue.applyDimension(1, 5.0f, getResources().getDisplayMetrics());
        this.f24561a = 1;
    }

    public RoundImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f24565e = new Matrix();
        Paint paint = new Paint();
        this.f24563c = paint;
        paint.setAntiAlias(true);
        this.f24562b = (int) TypedValue.applyDimension(1, 5.0f, getResources().getDisplayMetrics());
        this.f24561a = 1;
    }

    public RoundImageView(Context context) {
        super(context);
        this.f24565e = new Matrix();
        Paint paint = new Paint();
        this.f24563c = paint;
        paint.setAntiAlias(true);
        this.f24562b = (int) TypedValue.applyDimension(1, 5.0f, getResources().getDisplayMetrics());
        this.f24561a = 1;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        if (this.f24561a == 0) {
            int min = Math.min(getMeasuredWidth(), getMeasuredHeight());
            this.f24567g = min;
            this.f24564d = min / 2;
            setMeasuredDimension(min, min);
        }
    }

    @Override // com.mbridge.msdk.widget.MBImageView, android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        Bitmap m29017a;
        try {
            if (getDrawable() == null) {
                return;
            }
            try {
                Drawable drawable = getDrawable();
                if (drawable != null && (m29017a = m29017a(drawable)) != null && !m29017a.isRecycled()) {
                    this.f24566f = new BitmapShader(m29017a, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP);
                    int i2 = this.f24561a;
                    float f2 = 1.0f;
                    if (i2 == 0) {
                        f2 = (this.f24567g * 1.0f) / Math.min(m29017a.getWidth(), m29017a.getHeight());
                    } else if (i2 == 1) {
                        f2 = Math.max((getWidth() * 1.0f) / m29017a.getWidth(), (getHeight() * 1.0f) / m29017a.getHeight());
                    }
                    this.f24565e.setScale(f2, f2);
                    this.f24566f.setLocalMatrix(this.f24565e);
                    this.f24563c.setShader(this.f24566f);
                }
            } catch (Throwable th) {
                C7712aa.m26198d("RoundImageView", th.getMessage());
            }
            if (this.f24561a == 1) {
                RectF rectF = this.f24568h;
                int i3 = this.f24562b;
                canvas.drawRoundRect(rectF, i3, i3, this.f24563c);
            } else {
                int i4 = this.f24564d;
                canvas.drawCircle(i4, i4, i4, this.f24563c);
            }
        } catch (Throwable th2) {
            C7712aa.m26198d("RoundImageView", th2.getMessage());
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        if (this.f24561a == 1) {
            this.f24568h = new RectF(0.0f, 0.0f, getWidth(), getHeight());
        }
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("state_instance", super.onSaveInstanceState());
        bundle.putInt("state_type", this.f24561a);
        bundle.putInt("state_border_radius", this.f24562b);
        return bundle;
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            super.onRestoreInstanceState(bundle.getParcelable("state_instance"));
            this.f24561a = bundle.getInt("state_type");
            this.f24562b = bundle.getInt("state_border_radius");
            return;
        }
        super.onRestoreInstanceState(parcelable);
    }

    public void setBorderRadius(int i2) {
        int m26267b = C7717af.m26267b(getContext(), i2);
        if (this.f24562b != m26267b) {
            this.f24562b = m26267b;
            invalidate();
        }
    }

    public void setType(int i2) {
        if (this.f24561a != i2) {
            this.f24561a = i2;
            if (i2 != 1 && i2 != 0) {
                this.f24561a = 0;
            }
            requestLayout();
        }
    }

    /* renamed from: a */
    private Bitmap m29017a(Drawable drawable) {
        try {
            if (drawable instanceof BitmapDrawable) {
                return ((BitmapDrawable) drawable).getBitmap();
            }
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_4444);
            Canvas canvas = new Canvas(createBitmap);
            drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
            drawable.draw(canvas);
            return createBitmap;
        } catch (Throwable th) {
            C7712aa.m26198d("View", th.getMessage());
            return null;
        }
    }
}
