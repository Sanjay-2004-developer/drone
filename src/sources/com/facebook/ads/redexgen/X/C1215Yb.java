package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.Yb, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C1215Yb extends C3V {
    public static String[] A01 = {"OZnJYNnF6iNpWafuL0M1gR4fftLtNKLH", "jp3I09eVvza8VUO8I2V9bgD0uqoo2eoT", "o0dN6TNbDPM1OFHwgByg4fes3ij5f0X", "koNydS70AznyGH22QswPXmmCOWqgW7Lp", "FfQJA5dgq067zFURnAgi95yx0TDwU15M", "ldbJEvhnHaVxGyPD7qN3mcBmJCgMtAqs", "ixVhzklDdFphFwHpdcaKVfByjOKIZSaQ", "Bo7wQ6HJBqNsqngGB"};
    public int A00;

    public C1215Yb(Context context) {
        super(context);
        this.A00 = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A00(int i2) {
        this.A00 = i2;
    }

    @Override // com.facebook.ads.redexgen.X.C3V, android.view.View
    public final void onMeasure(int i2, int i3) {
        int height;
        int h2 = this.A00;
        int i4 = 0;
        while (true) {
            int childCount = getChildCount();
            String[] strArr = A01;
            String str = strArr[4];
            String str2 = strArr[0];
            int i5 = str.charAt(3);
            int height2 = str2.charAt(3);
            if (i5 != height2) {
                throw new RuntimeException();
            }
            A01[2] = "oQM5as2Hx349sp";
            if (i4 < childCount) {
                View childAt = getChildAt(i4);
                int height3 = View.MeasureSpec.makeMeasureSpec(0, 0);
                childAt.measure(i2, height3);
                int i6 = A01[3].charAt(2);
                if (i6 != 78) {
                    height = childAt.getMeasuredHeight();
                    if (height <= h2) {
                        i4++;
                    }
                    h2 = height;
                    i4++;
                } else {
                    A01[7] = "8uJesuWryF1bocGxs";
                    height = childAt.getMeasuredHeight();
                    if (height <= h2) {
                        i4++;
                    }
                    h2 = height;
                    i4++;
                }
            } else {
                int height4 = View.MeasureSpec.makeMeasureSpec(h2, 1073741824);
                super.onMeasure(i2, height4);
                return;
            }
        }
    }
}
