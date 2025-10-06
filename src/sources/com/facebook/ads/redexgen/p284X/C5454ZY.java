package com.facebook.ads.redexgen.p284X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;

/* renamed from: com.facebook.ads.redexgen.X.ZY */
/* loaded from: assets/audience_network.dex */
public class C5454ZY implements InterfaceC34642W {
    public final /* synthetic */ C5453ZX A00;

    public C5454ZY(C5453ZX c5453zx) {
        this.A00 = c5453zx;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC34642W
    public final void A59(Canvas canvas, RectF rectF, float f2, Paint paint) {
        float f3 = f2 * 2.0f;
        float width = (rectF.width() - f3) - 1.0f;
        float height = (rectF.height() - f3) - 1.0f;
        Canvas canvas2 = canvas;
        Paint paint2 = paint;
        if (f2 >= 1.0f) {
            float f4 = f2 + 0.5f;
            this.A00.A00.set(-f4, -f4, f4, f4);
            int save = canvas2.save();
            canvas2.translate(rectF.left + f4, rectF.top + f4);
            canvas2.drawArc(this.A00.A00, 180.0f, 90.0f, true, paint2);
            canvas2.translate(width, 0.0f);
            canvas2.rotate(90.0f);
            canvas2.drawArc(this.A00.A00, 180.0f, 90.0f, true, paint2);
            canvas2.translate(height, 0.0f);
            canvas2.rotate(90.0f);
            canvas2.drawArc(this.A00.A00, 180.0f, 90.0f, true, paint2);
            canvas2.translate(width, 0.0f);
            canvas2.rotate(90.0f);
            canvas2 = canvas2;
            canvas2.drawArc(this.A00.A00, 180.0f, 90.0f, true, paint2);
            canvas2.restoreToCount(save);
            float f5 = (rectF.left + f4) - 1.0f;
            float innerWidth = rectF.top;
            float innerHeight = (rectF.right - f4) + 1.0f;
            float roundedCornerRadius = rectF.top + f4;
            canvas2.drawRect(f5, innerWidth, innerHeight, roundedCornerRadius, paint2);
            float f6 = (rectF.left + f4) - 1.0f;
            float innerWidth2 = rectF.bottom - f4;
            float innerHeight2 = (rectF.right - f4) + 1.0f;
            float roundedCornerRadius2 = rectF.bottom;
            paint2 = paint2;
            canvas2.drawRect(f6, innerWidth2, innerHeight2, roundedCornerRadius2, paint2);
        }
        float f7 = rectF.left;
        float innerWidth3 = rectF.top + f2;
        float innerHeight3 = rectF.right;
        canvas2.drawRect(f7, innerWidth3, innerHeight3, rectF.bottom - f2, paint2);
    }
}
