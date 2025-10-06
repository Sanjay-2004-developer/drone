package sg.bigo.ads.common.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import sg.bigo.ads.C8922R;

/* loaded from: classes4.dex */
public class RoundedFrameLayout extends FrameLayout {

    /* renamed from: a */
    private float f26529a;

    /* renamed from: b */
    private float f26530b;

    /* renamed from: c */
    private float f26531c;

    /* renamed from: d */
    private float f26532d;

    /* renamed from: e */
    private float f26533e;

    /* renamed from: f */
    private int f26534f;

    /* renamed from: g */
    private Paint f26535g;

    /* renamed from: h */
    private RectF f26536h;

    /* renamed from: i */
    private int f26537i;

    /* renamed from: j */
    private float f26538j;

    /* renamed from: k */
    private Paint f26539k;

    /* renamed from: l */
    private RectF f26540l;

    public RoundedFrameLayout(Context context) {
        this(context, null);
    }

    public RoundedFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public RoundedFrameLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f26534f = -1;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C8922R.styleable.RoundedFrameLayout);
        try {
            float dimension = obtainStyledAttributes.getDimension(C8922R.styleable.RoundedFrameLayout_radius, 0.0f);
            this.f26529a = dimension;
            this.f26530b = dimension;
            this.f26531c = dimension;
            this.f26532d = dimension;
            this.f26537i = obtainStyledAttributes.getColor(C8922R.styleable.RoundedFrameLayout_shadowColor, Color.parseColor("#00FFFFFF"));
            this.f26538j = obtainStyledAttributes.getDimension(C8922R.styleable.RoundedFrameLayout_shadowRadius, -1.0f);
            m30818a();
        } catch (Exception unused) {
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: a */
    private void m30818a() {
        if (this.f26538j > 0.0f) {
            setLayerType(1, null);
            setWillNotDraw(false);
            Paint paint = new Paint();
            this.f26539k = paint;
            paint.setShadowLayer(this.f26538j, 0.0f, 0.0f, this.f26537i);
        }
    }

    private Path getPath() {
        Path path = new Path();
        float f2 = this.f26529a;
        float f3 = this.f26530b;
        float f4 = this.f26532d;
        float f5 = this.f26531c;
        float[] fArr = {f2, f2, f3, f3, f4, f4, f5, f5};
        RectF rectF = this.f26540l;
        if (rectF == null) {
            rectF = new RectF(0.0f, 0.0f, getWidth(), getHeight());
        }
        path.addRoundRect(rectF, fArr, Path.Direction.CW);
        return path;
    }

    /* renamed from: a */
    public final void m30819a(float f2, float f3, float f4, float f5) {
        this.f26529a = f2;
        this.f26530b = f3;
        this.f26531c = f4;
        this.f26532d = f5;
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        int save = canvas.save();
        if (this.f26539k != null) {
            float f2 = this.f26538j;
            RectF rectF = new RectF(f2, f2, getWidth() - this.f26538j, getHeight() - this.f26538j);
            this.f26540l = rectF;
            float f3 = this.f26529a;
            canvas.drawRoundRect(rectF, f3, f3, this.f26539k);
        }
        canvas.clipPath(getPath());
        super.dispatchDraw(canvas);
        Paint paint = this.f26535g;
        float f4 = this.f26533e;
        RectF rectF2 = this.f26536h;
        if (paint != null && rectF2 != null && f4 > 0.0f) {
            float width = getWidth();
            float height = getHeight();
            if (width > 0.0f && height > 0.0f) {
                paint.setColor(this.f26534f);
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(f4);
                paint.setAntiAlias(true);
                rectF2.set(0.0f, 0.0f, width, height);
                float f5 = this.f26529a;
                canvas.drawRoundRect(rectF2, f5, f5, paint);
            }
        }
        canvas.restoreToCount(save);
    }

    public void setCornerRadius(float f2) {
        m30819a(f2, f2, f2, f2);
    }

    public void setShadowColor(int i2) {
        this.f26537i = i2;
        invalidate();
    }

    public void setShadowRadius(float f2) {
        boolean z = this.f26539k == null;
        this.f26538j = f2;
        if (z) {
            m30818a();
        }
        invalidate();
    }

    public void setStrokeColor(int i2) {
        this.f26534f = i2;
        if (this.f26535g == null) {
            this.f26535g = new Paint();
        }
        if (this.f26536h == null) {
            this.f26536h = new RectF();
        }
        invalidate();
    }

    public void setStrokeWidth(float f2) {
        this.f26533e = f2;
        if (this.f26535g == null) {
            this.f26535g = new Paint();
        }
        if (this.f26536h == null) {
            this.f26536h = new RectF();
        }
        invalidate();
    }
}
