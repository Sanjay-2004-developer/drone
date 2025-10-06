package com.mbridge.msdk.dycreator.baseview.cusview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Xfermode;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.mbridge.msdk.foundation.tools.C7712aa;

/* loaded from: classes3.dex */
public class MBridgeImageView extends ImageView {

    /* renamed from: a */
    private Xfermode f19577a;

    /* renamed from: b */
    private int f19578b;

    /* renamed from: c */
    private int f19579c;

    /* renamed from: d */
    private int f19580d;

    /* renamed from: e */
    private int f19581e;

    /* renamed from: f */
    private int f19582f;

    /* renamed from: g */
    private int f19583g;

    /* renamed from: h */
    private int f19584h;

    /* renamed from: i */
    private int f19585i;

    /* renamed from: j */
    private int f19586j;

    /* renamed from: k */
    private float[] f19587k;

    /* renamed from: l */
    private float[] f19588l;

    /* renamed from: m */
    private RectF f19589m;

    /* renamed from: n */
    private RectF f19590n;

    /* renamed from: o */
    private boolean f19591o;

    /* renamed from: p */
    private boolean f19592p;

    /* renamed from: q */
    private Path f19593q;

    /* renamed from: r */
    private Paint f19594r;

    public MBridgeImageView(Context context) {
        this(context, null);
    }

    public MBridgeImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MBridgeImageView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f19593q = new Path();
        this.f19594r = new Paint();
        this.f19587k = new float[8];
        this.f19588l = new float[8];
        this.f19590n = new RectF();
        this.f19589m = new RectF();
        this.f19577a = new PorterDuffXfermode(PorterDuff.Mode.DST_IN);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i2, int i3, int i4, int i5) {
        int i6;
        int i7;
        int i8;
        super.onSizeChanged(i2, i3, i4, i5);
        this.f19578b = i2;
        this.f19579c = i3;
        int i9 = 0;
        if (this.f19592p) {
            try {
                if (this.f19587k != null && this.f19588l != null) {
                    while (true) {
                        i6 = 2;
                        if (i9 >= 2) {
                            break;
                        }
                        float[] fArr = this.f19587k;
                        int i10 = this.f19581e;
                        fArr[i9] = i10;
                        this.f19588l[i9] = i10 - (this.f19585i / 2.0f);
                        i9++;
                    }
                    while (true) {
                        i7 = 4;
                        if (i6 >= 4) {
                            break;
                        }
                        float[] fArr2 = this.f19587k;
                        int i11 = this.f19582f;
                        fArr2[i6] = i11;
                        this.f19588l[i6] = i11 - (this.f19585i / 2.0f);
                        i6++;
                    }
                    while (true) {
                        if (i7 >= 6) {
                            break;
                        }
                        float[] fArr3 = this.f19587k;
                        int i12 = this.f19583g;
                        fArr3[i7] = i12;
                        this.f19588l[i7] = i12 - (this.f19585i / 2.0f);
                        i7++;
                    }
                    for (i8 = 6; i8 < 8; i8++) {
                        float[] fArr4 = this.f19587k;
                        int i13 = this.f19584h;
                        fArr4[i8] = i13;
                        this.f19588l[i8] = i13 - (this.f19585i / 2.0f);
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        } else if (this.f19587k != null && this.f19588l != null) {
            while (true) {
                try {
                    float[] fArr5 = this.f19587k;
                    if (i9 >= fArr5.length) {
                        break;
                    }
                    int i14 = this.f19580d;
                    fArr5[i9] = i14;
                    this.f19588l[i9] = i14 - (this.f19585i / 2.0f);
                    i9++;
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            }
        }
        RectF rectF = this.f19590n;
        if (rectF != null) {
            int i15 = this.f19585i;
            rectF.set(i15 / 2.0f, i15 / 2.0f, this.f19578b - (i15 / 2.0f), this.f19579c - (i15 / 2.0f));
        }
        RectF rectF2 = this.f19589m;
        if (rectF2 != null) {
            rectF2.set(0.0f, 0.0f, this.f19578b, this.f19579c);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        if (canvas == null) {
            return;
        }
        try {
            canvas.saveLayer(this.f19589m, null, 31);
            int i2 = this.f19578b;
            int i3 = this.f19585i;
            int i4 = this.f19579c;
            canvas.scale(((i2 - (i3 * 2)) * 1.0f) / i2, ((i4 - (i3 * 2)) * 1.0f) / i4, i2 / 2.0f, i4 / 2.0f);
            super.onDraw(canvas);
            Paint paint = this.f19594r;
            if (paint != null) {
                paint.reset();
                this.f19594r.setAntiAlias(true);
                this.f19594r.setStyle(Paint.Style.FILL);
                this.f19594r.setXfermode(this.f19577a);
            }
            Path path = this.f19593q;
            if (path != null) {
                path.reset();
                this.f19593q.addRoundRect(this.f19589m, this.f19588l, Path.Direction.CCW);
            }
            canvas.drawPath(this.f19593q, this.f19594r);
            Paint paint2 = this.f19594r;
            if (paint2 != null) {
                paint2.setXfermode(null);
            }
            canvas.restore();
            if (this.f19591o) {
                int i5 = this.f19585i;
                int i6 = this.f19586j;
                RectF rectF = this.f19590n;
                float[] fArr = this.f19587k;
                try {
                    Path path2 = this.f19593q;
                    if (path2 != null) {
                        path2.reset();
                    }
                    Paint paint3 = this.f19594r;
                    if (paint3 != null) {
                        paint3.setStrokeWidth(i5);
                        this.f19594r.setColor(i6);
                        this.f19594r.setStyle(Paint.Style.STROKE);
                    }
                    Path path3 = this.f19593q;
                    if (path3 != null) {
                        path3.addRoundRect(rectF, fArr, Path.Direction.CCW);
                    }
                    if (canvas != null) {
                        canvas.drawPath(this.f19593q, this.f19594r);
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        } catch (Exception e3) {
            C7712aa.m26192a("MBridgeImageView", e3.getMessage());
        }
    }

    public void setCornerRadius(int i2) {
        this.f19580d = i2;
    }

    public void setBorder(int i2, int i3, int i4) {
        this.f19591o = true;
        this.f19585i = i3;
        this.f19586j = i4;
        this.f19580d = i2;
    }

    public void setCustomBorder(int i2, int i3, int i4, int i5, int i6, int i7) {
        this.f19591o = true;
        this.f19592p = true;
        this.f19585i = i6;
        this.f19586j = i7;
        this.f19581e = i2;
        this.f19583g = i4;
        this.f19582f = i3;
        this.f19584h = i5;
    }
}
