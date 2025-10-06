package com.facebook.ads.redexgen.X;

import android.content.res.Configuration;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;

/* loaded from: assets/audience_network.dex */
public final class NZ extends RelativeLayout {
    public static String[] A06 = {"GfXFZtEZk1NZfob7Kzf1xTq0EESlD7si", "ewzI1iE8tF5Z2B86REyPWWZDw7DKLBH9", "kOyZSgqEibXIKTIW7tLvn8rBuxcmsyDd", "XpDxTY", "v6DhXkGtrQWw75h", "XA27k4WXBENWs2k6KViFhCSGxV0pMN8g", "cLUj8uWE8C4NOcjwK2waVMiWyPuWQVsm", ""};
    public final int A00;
    public final LinearLayout A01;
    public final C1290aQ A02;
    public final YA A03;
    public final InterfaceC0812If A04;
    public final InterfaceC0899Lt A05;

    public NZ(YA ya, C1290aQ c1290aQ, InterfaceC0812If interfaceC0812If, InterfaceC0899Lt interfaceC0899Lt, int i2, int i3) {
        super(ya);
        this.A03 = ya;
        this.A02 = c1290aQ;
        this.A04 = interfaceC0812If;
        this.A05 = interfaceC0899Lt;
        this.A00 = i2;
        LinearLayout linearLayout = new LinearLayout(ya);
        this.A01 = linearLayout;
        A00();
        addView(linearLayout, new FrameLayout.LayoutParams(-1, -1));
        setLayoutOrientation(i3);
    }

    private void A00() {
        int i2 = 0;
        while (true) {
            C1290aQ c1290aQ = this.A02;
            if (A06[4].length() != 15) {
                throw new RuntimeException();
            }
            String[] strArr = A06;
            strArr[6] = "6kBjYVyQvbEVjVKJKeawSG2VEKMXDcJL";
            strArr[5] = "aQimcOJmMOk7TFcbK4Cqi1kaRliNN4Qj";
            int i3 = c1290aQ.A0q();
            if (i2 < i3) {
                T7 t7 = new T7(this.A03, this.A02.A0t(i2), this.A04, this.A05);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
                layoutParams.weight = 1.0f;
                int i4 = T7.A0B;
                int i5 = T7.A0B;
                int i6 = T7.A0B;
                int i7 = T7.A0B;
                layoutParams.setMargins(i4, i5, i6, i7);
                t7.setLayoutParams(layoutParams);
                this.A01.addView(t7);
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
