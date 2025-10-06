package com.bytedance.sdk.openadsdk.adapter;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Xfermode;
import android.os.Build;
import android.util.AttributeSet;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.utils.C3165ad;

/* loaded from: classes2.dex */
public class NiceImageView extends PAGImageView {

    /* renamed from: a */
    private final Context f9212a;

    /* renamed from: b */
    private boolean f9213b;

    /* renamed from: c */
    private boolean f9214c;

    /* renamed from: d */
    private int f9215d;

    /* renamed from: e */
    private int f9216e;

    /* renamed from: f */
    private int f9217f;

    /* renamed from: g */
    private int f9218g;

    /* renamed from: h */
    private int f9219h;

    /* renamed from: i */
    private int f9220i;

    /* renamed from: j */
    private int f9221j;

    /* renamed from: k */
    private int f9222k;

    /* renamed from: l */
    private int f9223l;

    /* renamed from: m */
    private int f9224m;

    /* renamed from: n */
    private final Xfermode f9225n;

    /* renamed from: o */
    private int f9226o;

    /* renamed from: p */
    private int f9227p;

    /* renamed from: q */
    private float f9228q;

    /* renamed from: r */
    private final float[] f9229r;

    /* renamed from: s */
    private final float[] f9230s;

    /* renamed from: t */
    private RectF f9231t;

    /* renamed from: u */
    private final RectF f9232u;

    /* renamed from: v */
    private final Paint f9233v;

    /* renamed from: w */
    private final Path f9234w;

    /* renamed from: x */
    private Path f9235x;

    public NiceImageView(Context context) {
        this(context, null);
    }

    public NiceImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NiceImageView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f9216e = -1;
        this.f9218g = -1;
        this.f9212a = context;
        this.f9219h = C3165ad.m18372b(context, 10.0f);
        this.f9229r = new float[8];
        this.f9230s = new float[8];
        this.f9232u = new RectF();
        this.f9231t = new RectF();
        this.f9233v = new Paint();
        this.f9234w = new Path();
        if (Build.VERSION.SDK_INT <= 27) {
            this.f9225n = new PorterDuffXfermode(PorterDuff.Mode.DST_IN);
        } else {
            this.f9225n = new PorterDuffXfermode(PorterDuff.Mode.DST_OUT);
            this.f9235x = new Path();
        }
        m13968c();
        m13969d();
    }

    @Override // android.view.View
    protected void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        this.f9226o = i2;
        this.f9227p = i3;
        m13961a();
        m13967b();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        canvas.saveLayer(this.f9231t, null, 31);
        if (!this.f9214c) {
            int i2 = this.f9226o;
            int i3 = this.f9215d;
            int i4 = this.f9217f;
            int i5 = this.f9227p;
            canvas.scale((((i2 - (i3 * 2)) - (i4 * 2)) * 1.0f) / i2, (((i5 - (i3 * 2)) - (i4 * 2)) * 1.0f) / i5, i2 / 2.0f, i5 / 2.0f);
        }
        super.onDraw(canvas);
        this.f9233v.reset();
        this.f9234w.reset();
        if (this.f9213b) {
            this.f9234w.addCircle(this.f9226o / 2.0f, this.f9227p / 2.0f, this.f9228q, Path.Direction.CCW);
        } else {
            this.f9234w.addRoundRect(this.f9231t, this.f9230s, Path.Direction.CCW);
        }
        this.f9233v.setAntiAlias(true);
        this.f9233v.setStyle(Paint.Style.FILL);
        this.f9233v.setXfermode(this.f9225n);
        if (Build.VERSION.SDK_INT <= 27) {
            canvas.drawPath(this.f9234w, this.f9233v);
        } else {
            this.f9235x.addRect(this.f9231t, Path.Direction.CCW);
            this.f9235x.op(this.f9234w, Path.Op.DIFFERENCE);
            canvas.drawPath(this.f9235x, this.f9233v);
        }
        this.f9233v.setXfermode(null);
        int i6 = this.f9224m;
        if (i6 != 0) {
            this.f9233v.setColor(i6);
            canvas.drawPath(this.f9234w, this.f9233v);
        }
        canvas.restore();
        m13963a(canvas);
    }

    /* renamed from: a */
    private void m13963a(Canvas canvas) {
        if (this.f9213b) {
            int i2 = this.f9215d;
            if (i2 > 0) {
                m13964a(canvas, i2, this.f9216e, this.f9228q - (i2 / 2.0f));
            }
            int i3 = this.f9217f;
            if (i3 > 0) {
                m13964a(canvas, i3, this.f9218g, (this.f9228q - this.f9215d) - (i3 / 2.0f));
                return;
            }
            return;
        }
        int i4 = this.f9215d;
        if (i4 > 0) {
            m13965a(canvas, i4, this.f9216e, this.f9232u, this.f9229r);
        }
    }

    /* renamed from: a */
    private void m13964a(Canvas canvas, int i2, int i3, float f2) {
        m13962a(i2, i3);
        this.f9234w.addCircle(this.f9226o / 2.0f, this.f9227p / 2.0f, f2, Path.Direction.CCW);
        canvas.drawPath(this.f9234w, this.f9233v);
    }

    /* renamed from: a */
    private void m13965a(Canvas canvas, int i2, int i3, RectF rectF, float[] fArr) {
        m13962a(i2, i3);
        this.f9234w.addRoundRect(rectF, fArr, Path.Direction.CCW);
        canvas.drawPath(this.f9234w, this.f9233v);
    }

    /* renamed from: a */
    private void m13962a(int i2, int i3) {
        this.f9234w.reset();
        this.f9233v.setStrokeWidth(i2);
        this.f9233v.setColor(i3);
        this.f9233v.setStyle(Paint.Style.STROKE);
    }

    /* renamed from: a */
    private void m13961a() {
        if (this.f9213b) {
            return;
        }
        RectF rectF = this.f9232u;
        int i2 = this.f9215d;
        rectF.set(i2 / 2.0f, i2 / 2.0f, this.f9226o - (i2 / 2.0f), this.f9227p - (i2 / 2.0f));
    }

    /* renamed from: b */
    private void m13967b() {
        if (this.f9213b) {
            float min = Math.min(this.f9226o, this.f9227p) / 2.0f;
            this.f9228q = min;
            RectF rectF = this.f9231t;
            int i2 = this.f9226o;
            int i3 = this.f9227p;
            rectF.set((i2 / 2.0f) - min, (i3 / 2.0f) - min, (i2 / 2.0f) + min, (i3 / 2.0f) + min);
            return;
        }
        this.f9231t.set(0.0f, 0.0f, this.f9226o, this.f9227p);
        if (this.f9214c) {
            this.f9231t = this.f9232u;
        }
    }

    /* renamed from: c */
    private void m13968c() {
        if (this.f9213b) {
            return;
        }
        int i2 = 0;
        if (this.f9219h <= 0) {
            float[] fArr = this.f9229r;
            int i3 = this.f9220i;
            float f2 = i3;
            fArr[1] = f2;
            fArr[0] = f2;
            int i4 = this.f9221j;
            float f3 = i4;
            fArr[3] = f3;
            fArr[2] = f3;
            int i5 = this.f9223l;
            float f4 = i5;
            fArr[5] = f4;
            fArr[4] = f4;
            int i6 = this.f9222k;
            float f5 = i6;
            fArr[7] = f5;
            fArr[6] = f5;
            float[] fArr2 = this.f9230s;
            int i7 = this.f9215d;
            float f6 = i3 - (i7 / 2.0f);
            fArr2[1] = f6;
            fArr2[0] = f6;
            float f7 = i4 - (i7 / 2.0f);
            fArr2[3] = f7;
            fArr2[2] = f7;
            float f8 = i5 - (i7 / 2.0f);
            fArr2[5] = f8;
            fArr2[4] = f8;
            float f9 = i6 - (i7 / 2.0f);
            fArr2[7] = f9;
            fArr2[6] = f9;
            return;
        }
        while (true) {
            float[] fArr3 = this.f9229r;
            if (i2 >= fArr3.length) {
                return;
            }
            int i8 = this.f9219h;
            fArr3[i2] = i8;
            this.f9230s[i2] = i8 - (this.f9215d / 2.0f);
            i2++;
        }
    }

    /* renamed from: a */
    private void m13966a(boolean z) {
        if (z) {
            this.f9219h = 0;
        }
        m13968c();
        m13961a();
        invalidate();
    }

    /* renamed from: d */
    private void m13969d() {
        if (this.f9213b) {
            return;
        }
        this.f9217f = 0;
    }

    public void isCoverSrc(boolean z) {
        this.f9214c = z;
        m13967b();
        invalidate();
    }

    public void isCircle(boolean z) {
        this.f9213b = z;
        m13969d();
        m13967b();
        invalidate();
    }

    public void setBorderWidth(int i2) {
        this.f9215d = C3165ad.m18372b(this.f9212a, i2);
        m13966a(false);
    }

    public void setBorderColor(int i2) {
        this.f9216e = i2;
        invalidate();
    }

    public void setInnerBorderWidth(int i2) {
        this.f9217f = C3165ad.m18372b(this.f9212a, i2);
        m13969d();
        invalidate();
    }

    public void setInnerBorderColor(int i2) {
        this.f9218g = i2;
        invalidate();
    }

    public void setCornerRadius(int i2) {
        this.f9219h = C3165ad.m18372b(this.f9212a, i2);
        m13966a(false);
    }

    public void setCornerTopLeftRadius(int i2) {
        this.f9220i = C3165ad.m18372b(this.f9212a, i2);
        m13966a(true);
    }

    public void setCornerTopRightRadius(int i2) {
        this.f9221j = C3165ad.m18372b(this.f9212a, i2);
        m13966a(true);
    }

    public void setCornerBottomLeftRadius(int i2) {
        this.f9222k = C3165ad.m18372b(this.f9212a, i2);
        m13966a(true);
    }

    public void setCornerBottomRightRadius(int i2) {
        this.f9223l = C3165ad.m18372b(this.f9212a, i2);
        m13966a(true);
    }

    public void setMaskColor(int i2) {
        this.f9224m = i2;
        invalidate();
    }
}
