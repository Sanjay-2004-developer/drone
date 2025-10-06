package com.facebook.ads.redexgen.p284X;

import android.widget.LinearLayout;

/* renamed from: com.facebook.ads.redexgen.X.Nk */
/* loaded from: assets/audience_network.dex */
public final class C4729Nk extends LinearLayout {
    public static final int A06 = (int) (C4553Ku.A02 * 4.0f);
    public int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final C5371YA A04;
    public final C4730Nl[] A05;

    public C4729Nk(C5371YA c5371ya, int i2, int i3, int i4, int i5) {
        super(c5371ya);
        this.A00 = A06;
        this.A04 = c5371ya;
        setOrientation(0);
        this.A03 = i2;
        this.A01 = i4;
        this.A02 = i5;
        this.A05 = new C4730Nl[i3];
        for (int i6 = 0; i6 < i3; i6++) {
            this.A05[i6] = A00();
            addView(this.A05[i6]);
        }
        A01();
    }

    private C4730Nl A00() {
        C4730Nl c4730Nl = new C4730Nl(this.A04, this.A01, this.A02);
        int i2 = this.A03;
        LinearLayout.LayoutParams starRatingViewParams = new LinearLayout.LayoutParams(i2, i2);
        starRatingViewParams.gravity = 16;
        c4730Nl.setLayoutParams(starRatingViewParams);
        return c4730Nl;
    }

    private void A01() {
        int i2 = 0;
        while (true) {
            C4730Nl[] c4730NlArr = this.A05;
            int i3 = c4730NlArr.length;
            if (i2 < i3) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) c4730NlArr[i2].getLayoutParams();
                int i4 = i2 == 0 ? 0 : this.A00;
                layoutParams.leftMargin = i4;
                i2++;
            } else {
                requestLayout();
                return;
            }
        }
    }

    /* JADX WARN: Incorrect condition in loop: B:3:0x0004 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void A02(float r4) {
        /*
            r3 = this;
            r2 = 0
        L1:
            com.facebook.ads.redexgen.X.Nl[] r0 = r3.A05
            int r0 = r0.length
            if (r2 >= r0) goto L1f
            float r0 = (float) r2
            float r1 = r4 - r0
            r0 = 1065353216(0x3f800000, float:1.0)
            float r1 = java.lang.Math.min(r0, r1)
            r0 = 0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 >= 0) goto L15
            r1 = 0
        L15:
            com.facebook.ads.redexgen.X.Nl[] r0 = r3.A05
            r0 = r0[r2]
            r0.setFillRatio(r1)
            int r2 = r2 + 1
            goto L1
        L1f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.p284X.C4729Nk.A02(float):void");
    }

    public void setItemSpacing(int i2) {
        this.A00 = i2;
        A01();
    }

    public void setRating(float f2) {
        A02(f2);
    }
}
