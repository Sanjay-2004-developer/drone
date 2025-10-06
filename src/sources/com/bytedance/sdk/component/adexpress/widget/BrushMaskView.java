package com.bytedance.sdk.component.adexpress.widget;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import com.bytedance.sdk.component.utils.C2528l;

/* loaded from: classes2.dex */
public class BrushMaskView extends View {

    /* renamed from: a */
    private static final String f7666a = "BrushMaskView";

    /* renamed from: b */
    private Paint f7667b;

    /* renamed from: c */
    private Bitmap f7668c;

    /* renamed from: d */
    private Canvas f7669d;

    /* renamed from: e */
    private Paint f7670e;

    /* renamed from: f */
    private BitmapDrawable f7671f;

    /* renamed from: g */
    private Paint f7672g;

    /* renamed from: h */
    private Path f7673h;

    /* renamed from: i */
    private Path f7674i;

    /* renamed from: j */
    private Paint f7675j;

    public BrushMaskView(Context context) {
        super(context);
        m12164a(context);
    }

    /* renamed from: a */
    private void m12164a(Context context) {
        Paint paint = new Paint();
        this.f7667b = paint;
        paint.setAntiAlias(true);
        this.f7667b.setDither(true);
        setMaskColor(-1426063361);
        Paint paint2 = new Paint();
        this.f7670e = paint2;
        paint2.setAntiAlias(true);
        this.f7670e.setDither(true);
        Paint paint3 = new Paint();
        this.f7675j = paint3;
        paint3.setColor(-7829368);
        this.f7675j.setAlpha(100);
        this.f7675j.setAntiAlias(true);
        this.f7675j.setDither(true);
        this.f7675j.setStyle(Paint.Style.STROKE);
        this.f7675j.setStrokeCap(Paint.Cap.ROUND);
        setWatermark(-1);
        Paint paint4 = new Paint();
        this.f7672g = paint4;
        paint4.setAntiAlias(true);
        this.f7672g.setDither(true);
        this.f7672g.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.f7672g.setStyle(Paint.Style.STROKE);
        this.f7672g.setStrokeCap(Paint.Cap.ROUND);
        setEraserSize(60.0f);
        this.f7673h = new Path();
        this.f7674i = new Path();
    }

    public void setEraserSize(float f2) {
        this.f7672g.setStrokeWidth(f2);
        this.f7675j.setStrokeWidth(f2);
    }

    public void setMaskColor(int i2) {
        this.f7667b.setColor(i2);
    }

    @Override // android.view.View
    protected void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        setMeasuredDimension(m12161a(i2), m12161a(i3));
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Bitmap bitmap = this.f7668c;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, this.f7670e);
        }
    }

    /* renamed from: a */
    public void m12168a(float f2, float f3) {
        m12166b(f2, f3);
        invalidate();
    }

    @Override // android.view.View
    protected void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        m12163a(i2, i3);
    }

    /* renamed from: a */
    private void m12163a(int i2, int i3) {
        if (i2 <= 0 || i3 <= 0) {
            return;
        }
        try {
            Bitmap createBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
            this.f7668c = createBitmap;
            Canvas canvas = this.f7669d;
            if (canvas == null) {
                this.f7669d = new Canvas(this.f7668c);
            } else {
                canvas.setBitmap(createBitmap);
            }
            this.f7669d.drawRoundRect(new RectF(0.0f, 0.0f, i2, i3), 120.0f, 120.0f, this.f7667b);
            if (this.f7671f != null) {
                this.f7671f.setBounds(new Rect(0, 0, i2, i3));
                this.f7671f.draw(this.f7669d);
            }
        } catch (Exception e2) {
            C2528l.m13490e(f7666a, e2.getMessage());
        }
    }

    /* renamed from: a */
    private int m12161a(int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (mode == 1073741824) {
            return size;
        }
        if (mode == Integer.MIN_VALUE) {
            return Math.min(0, size);
        }
        return 0;
    }

    /* renamed from: b */
    private void m12166b(float f2, float f3) {
        this.f7673h.reset();
        this.f7674i.reset();
        this.f7673h.moveTo(f2, f3);
        this.f7674i.moveTo(f2, f3);
    }

    public void setWatermark(int i2) {
        if (i2 == -1) {
            this.f7671f = null;
        } else {
            this.f7671f = new BitmapDrawable(BitmapFactory.decodeResource(getResources(), i2));
        }
    }

    /* renamed from: a */
    public void m12167a() {
        m12163a(getWidth(), getHeight());
        invalidate();
    }

    /* renamed from: b */
    public void m12169b() {
        m12170c();
    }

    /* renamed from: c */
    public void m12170c() {
        final int width = getWidth();
        final int height = getHeight();
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setDuration(400L);
        valueAnimator.setIntValues(0, width);
        valueAnimator.setInterpolator(new TimeInterpolator() { // from class: com.bytedance.sdk.component.adexpress.widget.BrushMaskView.1
            @Override // android.animation.TimeInterpolator
            public float getInterpolation(float f2) {
                int i2 = (int) (width * f2);
                if (BrushMaskView.this.f7669d != null) {
                    Canvas canvas = BrushMaskView.this.f7669d;
                    int i3 = height;
                    canvas.drawRect(0.0f, i3 / 2, i2 - 50, i3 / 2, BrushMaskView.this.f7672g);
                    BrushMaskView.this.f7669d.drawCircle(i2, height / 2, 10.0f, BrushMaskView.this.f7672g);
                }
                BrushMaskView.this.postInvalidate();
                return f2;
            }
        });
        valueAnimator.start();
    }
}
