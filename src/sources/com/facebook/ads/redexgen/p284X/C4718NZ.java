package com.facebook.ads.redexgen.p284X;

import android.content.res.Configuration;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;

/* renamed from: com.facebook.ads.redexgen.X.NZ */
/* loaded from: assets/audience_network.dex */
public final class C4718NZ extends RelativeLayout {
    public static String[] A06 = {"GfXFZtEZk1NZfob7Kzf1xTq0EESlD7si", "ewzI1iE8tF5Z2B86REyPWWZDw7DKLBH9", "kOyZSgqEibXIKTIW7tLvn8rBuxcmsyDd", "XpDxTY", "v6DhXkGtrQWw75h", "XA27k4WXBENWs2k6KViFhCSGxV0pMN8g", "cLUj8uWE8C4NOcjwK2waVMiWyPuWQVsm", ""};
    public final int A00;
    public final LinearLayout A01;
    public final C5508aQ A02;
    public final C5371YA A03;
    public final InterfaceC4419If A04;
    public final InterfaceC4614Lt A05;

    public C4718NZ(C5371YA c5371ya, C5508aQ c5508aQ, InterfaceC4419If interfaceC4419If, InterfaceC4614Lt interfaceC4614Lt, int i2, int i3) {
        super(c5371ya);
        this.A03 = c5371ya;
        this.A02 = c5508aQ;
        this.A04 = interfaceC4419If;
        this.A05 = interfaceC4614Lt;
        this.A00 = i2;
        LinearLayout linearLayout = new LinearLayout(c5371ya);
        this.A01 = linearLayout;
        A00();
        addView(linearLayout, new FrameLayout.LayoutParams(-1, -1));
        setLayoutOrientation(i3);
    }

    private void A00() {
        int i2 = 0;
        while (true) {
            C5508aQ c5508aQ = this.A02;
            if (A06[4].length() != 15) {
                throw new RuntimeException();
            }
            String[] strArr = A06;
            strArr[6] = "6kBjYVyQvbEVjVKJKeawSG2VEKMXDcJL";
            strArr[5] = "aQimcOJmMOk7TFcbK4Cqi1kaRliNN4Qj";
            int i3 = c5508aQ.A0q();
            if (i2 < i3) {
                C5062T7 c5062t7 = new C5062T7(this.A03, this.A02.A0t(i2), this.A04, this.A05);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
                layoutParams.weight = 1.0f;
                int i4 = C5062T7.A0B;
                int i5 = C5062T7.A0B;
                int i6 = C5062T7.A0B;
                int i7 = C5062T7.A0B;
                layoutParams.setMargins(i4, i5, i6, i7);
                c5062t7.setLayoutParams(layoutParams);
                this.A01.addView(c5062t7);
                i2++;
            } else {
                return;
            }
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        setLayoutOrientation(configuration.orientation);
    }

    private void setLayoutOrientation(int i2) {
        if (i2 != 1) {
            this.A01.setOrientation(0);
            LinearLayout linearLayout = this.A01;
            int i3 = this.A00;
            linearLayout.setPadding(0, i3, 0, (int) (i3 * 0.25d));
            return;
        }
        this.A01.setOrientation(1);
        LinearLayout linearLayout2 = this.A01;
        int i4 = this.A00;
        linearLayout2.setPadding(0, (int) (i4 * 1.5d), 0, i4);
    }
}
