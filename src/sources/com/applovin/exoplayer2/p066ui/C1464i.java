package com.applovin.exoplayer2.p066ui;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import androidx.core.view.ViewCompat;
import com.applovin.exoplayer2.p051i.C1289a;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;

/* renamed from: com.applovin.exoplayer2.ui.i */
/* loaded from: classes.dex */
final class C1464i {

    /* renamed from: Oi */
    private int f5463Oi;

    /* renamed from: Qa */
    private int f5464Qa;

    /* renamed from: Qc */
    private int f5465Qc;

    /* renamed from: VV */
    private float f5466VV;

    /* renamed from: VX */
    private int f5467VX;

    /* renamed from: VY */
    private int f5468VY;

    /* renamed from: YA */
    private CharSequence f5469YA;

    /* renamed from: YB */
    private Layout.Alignment f5470YB;

    /* renamed from: YC */
    private Bitmap f5471YC;

    /* renamed from: YD */
    private float f5472YD;

    /* renamed from: YE */
    private int f5473YE;

    /* renamed from: YF */
    private int f5474YF;

    /* renamed from: YG */
    private float f5475YG;

    /* renamed from: YH */
    private int f5476YH;

    /* renamed from: YI */
    private float f5477YI;

    /* renamed from: YJ */
    private float f5478YJ;

    /* renamed from: YK */
    private float f5479YK;

    /* renamed from: YL */
    private float f5480YL;

    /* renamed from: YM */
    private int f5481YM;

    /* renamed from: YN */
    private int f5482YN;

    /* renamed from: YO */
    private int f5483YO;

    /* renamed from: YP */
    private int f5484YP;

    /* renamed from: YQ */
    private StaticLayout f5485YQ;

    /* renamed from: YR */
    private StaticLayout f5486YR;

    /* renamed from: YS */
    private int f5487YS;

    /* renamed from: YT */
    private int f5488YT;

    /* renamed from: YU */
    private int f5489YU;

    /* renamed from: YV */
    private Rect f5490YV;

    /* renamed from: Ys */
    private final float f5491Ys;

    /* renamed from: Yt */
    private final float f5492Yt;

    /* renamed from: Yu */
    private final float f5493Yu;

    /* renamed from: Yv */
    private final float f5494Yv;

    /* renamed from: Yw */
    private final float f5495Yw;

    /* renamed from: Yx */
    private final TextPaint f5496Yx;

    /* renamed from: Yy */
    private final Paint f5497Yy;

    /* renamed from: Yz */
    private final Paint f5498Yz;

    public C1464i(Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, new int[]{R.attr.lineSpacingExtra, R.attr.lineSpacingMultiplier}, 0, 0);
        this.f5495Yw = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f5494Yv = obtainStyledAttributes.getFloat(1, 1.0f);
        obtainStyledAttributes.recycle();
        float round = Math.round((context.getResources().getDisplayMetrics().densityDpi * 2.0f) / 160.0f);
        this.f5491Ys = round;
        this.f5492Yt = round;
        this.f5493Yu = round;
        TextPaint textPaint = new TextPaint();
        this.f5496Yx = textPaint;
        textPaint.setAntiAlias(true);
        textPaint.setSubpixelText(true);
        Paint paint = new Paint();
        this.f5497Yy = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint();
        this.f5498Yz = paint2;
        paint2.setAntiAlias(true);
        paint2.setFilterBitmap(true);
    }

    /* renamed from: a */
    public void m6629a(C1289a c1289a, C1458c c1458c, float f2, float f3, float f4, Canvas canvas, int i2, int i3, int i4, int i5) {
        int i6;
        boolean z = c1289a.f4356NZ == null;
        if (!z) {
            i6 = ViewCompat.MEASURED_STATE_MASK;
        } else if (TextUtils.isEmpty(c1289a.f4353NW)) {
            return;
        } else {
            i6 = c1289a.f4364Oh ? c1289a.f4365Oi : c1458c.f5321Oi;
        }
        if (m6624a(this.f5469YA, c1289a.f4353NW) && C1392ai.m5926r(this.f5470YB, c1289a.f4354NX) && this.f5471YC == c1289a.f4356NZ && this.f5472YD == c1289a.f4357Oa && this.f5473YE == c1289a.f4358Ob && C1392ai.m5926r(Integer.valueOf(this.f5474YF), Integer.valueOf(c1289a.f4359Oc)) && this.f5475YG == c1289a.f4360Od && C1392ai.m5926r(Integer.valueOf(this.f5476YH), Integer.valueOf(c1289a.f4361Oe)) && this.f5477YI == c1289a.f4362Of && this.f5478YJ == c1289a.f4363Og && this.f5464Qa == c1458c.f5322Qa && this.f5465Qc == c1458c.f5323Qc && this.f5463Oi == i6 && this.f5467VX == c1458c.f5324VX && this.f5468VY == c1458c.f5325VY && C1392ai.m5926r(this.f5496Yx.getTypeface(), c1458c.f5326VZ) && this.f5479YK == f2 && this.f5480YL == f3 && this.f5466VV == f4 && this.f5481YM == i2 && this.f5482YN == i3 && this.f5483YO == i4 && this.f5484YP == i5) {
            m6623a(canvas, z);
            return;
        }
        this.f5469YA = c1289a.f4353NW;
        this.f5470YB = c1289a.f4354NX;
        this.f5471YC = c1289a.f4356NZ;
        this.f5472YD = c1289a.f4357Oa;
        this.f5473YE = c1289a.f4358Ob;
        this.f5474YF = c1289a.f4359Oc;
        this.f5475YG = c1289a.f4360Od;
        this.f5476YH = c1289a.f4361Oe;
        this.f5477YI = c1289a.f4362Of;
        this.f5478YJ = c1289a.f4363Og;
        this.f5464Qa = c1458c.f5322Qa;
        this.f5465Qc = c1458c.f5323Qc;
        this.f5463Oi = i6;
        this.f5467VX = c1458c.f5324VX;
        this.f5468VY = c1458c.f5325VY;
        this.f5496Yx.setTypeface(c1458c.f5326VZ);
        this.f5479YK = f2;
        this.f5480YL = f3;
        this.f5466VV = f4;
        this.f5481YM = i2;
        this.f5482YN = i3;
        this.f5483YO = i4;
        this.f5484YP = i5;
        if (z) {
            C1383a.checkNotNull(this.f5469YA);
            m6627nU();
        } else {
            C1383a.checkNotNull(this.f5471YC);
            m6628nV();
        }
        m6623a(canvas, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01a8  */
    /* renamed from: nU */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void m6627nU() {
        /*
            Method dump skipped, instructions count: 495
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.p066ui.C1464i.m6627nU():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x005e  */
    /* renamed from: nV */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void m6628nV() {
        /*
            r7 = this;
            android.graphics.Bitmap r0 = r7.f5471YC
            int r1 = r7.f5483YO
            int r2 = r7.f5481YM
            int r1 = r1 - r2
            int r3 = r7.f5484YP
            int r4 = r7.f5482YN
            int r3 = r3 - r4
            float r2 = (float) r2
            float r1 = (float) r1
            float r5 = r7.f5475YG
            float r5 = r5 * r1
            float r2 = r2 + r5
            float r4 = (float) r4
            float r3 = (float) r3
            float r5 = r7.f5472YD
            float r5 = r5 * r3
            float r4 = r4 + r5
            float r5 = r7.f5477YI
            float r1 = r1 * r5
            int r1 = java.lang.Math.round(r1)
            float r5 = r7.f5478YJ
            r6 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
            int r6 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r6 == 0) goto L32
            float r3 = r3 * r5
            int r0 = java.lang.Math.round(r3)
            goto L44
        L32:
            float r3 = (float) r1
            int r5 = r0.getHeight()
            float r5 = (float) r5
            int r0 = r0.getWidth()
            float r0 = (float) r0
            float r5 = r5 / r0
            float r3 = r3 * r5
            int r0 = java.lang.Math.round(r3)
        L44:
            int r3 = r7.f5476YH
            r5 = 1
            r6 = 2
            if (r3 != r6) goto L4d
            float r3 = (float) r1
        L4b:
            float r2 = r2 - r3
            goto L53
        L4d:
            if (r3 != r5) goto L53
            int r3 = r1 / 2
            float r3 = (float) r3
            goto L4b
        L53:
            int r2 = java.lang.Math.round(r2)
            int r3 = r7.f5474YF
            if (r3 != r6) goto L5e
            float r3 = (float) r0
        L5c:
            float r4 = r4 - r3
            goto L64
        L5e:
            if (r3 != r5) goto L64
            int r3 = r0 / 2
            float r3 = (float) r3
            goto L5c
        L64:
            int r3 = java.lang.Math.round(r4)
            android.graphics.Rect r4 = new android.graphics.Rect
            int r1 = r1 + r2
            int r0 = r0 + r3
            r4.<init>(r2, r3, r1, r0)
            r7.f5490YV = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.p066ui.C1464i.m6628nV():void");
    }

    /* renamed from: a */
    private void m6623a(Canvas canvas, boolean z) {
        if (z) {
            m6625c(canvas);
            return;
        }
        C1383a.checkNotNull(this.f5490YV);
        C1383a.checkNotNull(this.f5471YC);
        m6626d(canvas);
    }

    /* renamed from: c */
    private void m6625c(Canvas canvas) {
        StaticLayout staticLayout = this.f5485YQ;
        StaticLayout staticLayout2 = this.f5486YR;
        if (staticLayout == null || staticLayout2 == null) {
            return;
        }
        int save = canvas.save();
        canvas.translate(this.f5487YS, this.f5488YT);
        if (Color.alpha(this.f5463Oi) > 0) {
            this.f5497Yy.setColor(this.f5463Oi);
            canvas.drawRect(-this.f5489YU, 0.0f, staticLayout.getWidth() + this.f5489YU, staticLayout.getHeight(), this.f5497Yy);
        }
        int i2 = this.f5467VX;
        if (i2 == 1) {
            this.f5496Yx.setStrokeJoin(Paint.Join.ROUND);
            this.f5496Yx.setStrokeWidth(this.f5491Ys);
            this.f5496Yx.setColor(this.f5468VY);
            this.f5496Yx.setStyle(Paint.Style.FILL_AND_STROKE);
            staticLayout2.draw(canvas);
        } else if (i2 == 2) {
            TextPaint textPaint = this.f5496Yx;
            float f2 = this.f5492Yt;
            float f3 = this.f5493Yu;
            textPaint.setShadowLayer(f2, f3, f3, this.f5468VY);
        } else if (i2 == 3 || i2 == 4) {
            boolean z = i2 == 3;
            int i3 = z ? -1 : this.f5468VY;
            int i4 = z ? this.f5468VY : -1;
            float f4 = this.f5492Yt / 2.0f;
            this.f5496Yx.setColor(this.f5464Qa);
            this.f5496Yx.setStyle(Paint.Style.FILL);
            float f5 = -f4;
            this.f5496Yx.setShadowLayer(this.f5492Yt, f5, f5, i3);
            staticLayout2.draw(canvas);
            this.f5496Yx.setShadowLayer(this.f5492Yt, f4, f4, i4);
        }
        this.f5496Yx.setColor(this.f5464Qa);
        this.f5496Yx.setStyle(Paint.Style.FILL);
        staticLayout.draw(canvas);
        this.f5496Yx.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        canvas.restoreToCount(save);
    }

    /* renamed from: d */
    private void m6626d(Canvas canvas) {
        canvas.drawBitmap(this.f5471YC, (Rect) null, this.f5490YV, this.f5498Yz);
    }

    /* renamed from: a */
    private static boolean m6624a(CharSequence charSequence, CharSequence charSequence2) {
        return charSequence == charSequence2 || (charSequence != null && charSequence.equals(charSequence2));
    }
}
