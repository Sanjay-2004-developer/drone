package com.facebook.ads.redexgen.p284X;

import android.animation.ObjectAnimator;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.animation.LinearInterpolator;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.NY */
/* loaded from: assets/audience_network.dex */
public final class C4717NY extends View {
    public static byte[] A09;
    public static String[] A0A = {"Nbc6Jmo5XxwoSf0WsC4pNUwvbxxmeuzU", "Es2t6BS2", "WUgCzt6qD3CB9cjx4HsVq0Jqaz41VBuo", "hkZRo5NTzxOFCAK6tj2hPIlun6a", "TTjuir0T4YhatH37Odlm7BF", "mNho4RFDELoa", "9llBB27OMv3OwRnb05oM", "XnRgJ28VorNH"};
    public static final int A0B;
    public float A00;
    public ObjectAnimator A01;
    public Bitmap A02;
    public final float A03;
    public final Paint A04;
    public final Paint A05;
    public final Paint A06;
    public final RectF A07;
    public final RectF A08;

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A09, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 80);
        }
        return new String(copyOfRange);
    }

    public static void A01() {
        A09 = new byte[]{0, 2, 31, 23, 2, 21, 3, 3};
    }

    static {
        A01();
        A0B = (int) (C4553Ku.A02 * 5.0f);
    }

    public C4717NY(C5371YA c5371ya) {
        super(c5371ya);
        float f2 = Resources.getSystem().getDisplayMetrics().density * 3.0f;
        this.A03 = f2;
        this.A00 = 0.0f;
        this.A01 = null;
        this.A07 = new RectF();
        this.A08 = new RectF();
        Paint paint = new Paint(1);
        this.A04 = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(f2);
        Paint paint2 = new Paint(1);
        this.A05 = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(f2);
        this.A06 = new Paint(1);
    }

    public final void A02(int i2, int i3, int i4) {
        this.A04.setColor(i2);
        this.A05.setColor(i3);
        this.A06.setColorFilter(new PorterDuffColorFilter(C34712d.A01(i3, i4), PorterDuff.Mode.SRC_ATOP));
    }

    @Override // android.view.View
    public final void clearAnimation() {
        ObjectAnimator objectAnimator = this.A01;
        if (objectAnimator != null) {
            objectAnimator.cancel();
            if (A0A[4].length() == 15) {
                throw new RuntimeException();
            }
            A0A[0] = "vMfsJaJNlQJ6eTU2cMKDLU2YSzRmfzEH";
            this.A01 = null;
        }
    }

    public float getProgress() {
        return this.A00;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawArc(this.A07, 0.0f, 360.0f, false, this.A04);
        canvas.drawArc(this.A07, -90.0f, ((100.0f - this.A00) * 360.0f) / 100.0f, false, this.A05);
        Bitmap bitmap = this.A02;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, new Rect(0, 0, this.A02.getWidth(), this.A02.getHeight()), this.A08, this.A06);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        int min = Math.min(getDefaultSize(getSuggestedMinimumHeight(), i3), getDefaultSize(getSuggestedMinimumWidth(), i2));
        setMeasuredDimension(min, min);
        RectF rectF = this.A07;
        float f2 = (this.A03 / 2.0f) + 0.0f;
        int min2 = getPaddingLeft();
        float f3 = f2 + min2;
        float f4 = (this.A03 / 2.0f) + 0.0f;
        int min3 = getPaddingTop();
        float f5 = f4 + min3;
        float f6 = min - (this.A03 / 2.0f);
        int min4 = getPaddingRight();
        float f7 = f6 - min4;
        float f8 = min - (this.A03 / 2.0f);
        int min5 = getPaddingBottom();
        rectF.set(f3, f5, f7, f8 - min5);
        RectF rectF2 = this.A08;
        float f9 = this.A07.left;
        int i4 = A0B;
        rectF2.set(f9 + i4, this.A07.top + i4, this.A07.right - i4, this.A07.bottom - i4);
    }

    public void setImage(EnumC4598Ld enumC4598Ld) {
        this.A02 = enumC4598Ld == null ? null : C4599Le.A01(enumC4598Ld);
        invalidate();
    }

    public void setProgress(float f2) {
        this.A00 = Math.min(f2, 100.0f);
        postInvalidate();
    }

    public void setProgressWithAnimation(float f2) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, A00(0, 8, 32), f2);
        this.A01 = ofFloat;
        ofFloat.setDuration(400L);
        this.A01.setInterpolator(new LinearInterpolator());
        this.A01.start();
    }
}
