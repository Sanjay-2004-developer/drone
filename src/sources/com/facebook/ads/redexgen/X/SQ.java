package com.facebook.ads.redexgen.X;

import android.content.res.Configuration;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.facebook.ads.internal.view.FullScreenAdToolbar;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: assets/audience_network.dex */
public final class SQ extends AbstractC0980Ow {
    public static String[] A07 = {"itiy11Wl5lP7QtpB3", "v6A5WW2CB", "SYp5FzxPKMl", "MKN0lN1Uug", "IQIXhYysWoH9a5YMZx5hFMUL6lEdxT5q", "FECz3BMfLn4pJfwLFVrIm2wrzlNMsWJ3", "RmVgcuWcoU56A5AXkQhrmgSRFj76ryom", "F5uv5dts8QHAu8Ovw"};
    public static final RelativeLayout.LayoutParams A08 = new RelativeLayout.LayoutParams(-1, -1);
    public C0869Kn A00;
    public AbstractC0953Nv A01;
    public final int A02;
    public final ImageView A03;
    public final AbstractC0898Ls A04;
    public final P0 A05;
    public final AtomicBoolean A06;

    public SQ(YA ya, MM mm, int i2, InterfaceC0812If interfaceC0812If, AbstractC1292aS abstractC1292aS, InterfaceC0899Lt interfaceC0899Lt, FullScreenAdToolbar fullScreenAdToolbar, boolean z, boolean z2, P0 p0, int i3) {
        super(ya, mm, interfaceC0812If, abstractC1292aS, i2, z, z2, interfaceC0899Lt);
        this.A06 = new AtomicBoolean(false);
        this.A02 = i3;
        this.A05 = p0;
        ImageView imageView = new ImageView(getContext());
        this.A03 = imageView;
        this.A04 = fullScreenAdToolbar;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setAdjustViewBounds(true);
        new T8(imageView, ya).A05(abstractC1292aS.A0v().A0D().A00(), abstractC1292aS.A0v().A0D().A01()).A06(new SS(this)).A07(abstractC1292aS.A0v().A0D().A07());
        A08(ya.getResources().getConfiguration().orientation);
    }

    private AbstractC0953Nv A04(int i2) {
        if (this.A03.getParent() != null) {
            ImageView imageView = this.A03;
            if (A07[4].charAt(16) != 'Z') {
                throw new RuntimeException();
            }
            String[] strArr = A07;
            strArr[3] = "PnJcnL34IR";
            strArr[1] = "4gIzhBkuZ";
            LV.A0J(imageView);
        }
        if (A07[4].charAt(16) != 'Z') {
            throw new RuntimeException();
        }
        A07[4] = "hUws06ULbo6w3OlBZNW9WYMgHjAED42u";
        return C0954Nw.A00(new C0956Ny(super.A06, this.A07, this.A09, super.A05, this.A03, this.A0B, this.A08).A0E(this.A04.getToolbarHeight()).A0H(this.A04).A0D(i2).A0J(i2 != 2).A0K(), null, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A07() {
        if (this.A06.get()) {
            A03();
        }
    }

    private void A08(int i2) {
        LV.A0J(this.A01);
        AbstractC0953Nv A04 = A04(i2);
        this.A01 = A04;
        addView(A04, 0, A08);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0980Ow
    public final void A0K() {
        if (IP.A1X(super.A06)) {
            super.A06.A0A().AFz(this.A03);
        }
        AbstractC0953Nv abstractC0953Nv = this.A01;
        if (abstractC0953Nv != null) {
            abstractC0953Nv.A0u();
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0980Ow
    public final void A0L() {
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0980Ow
    public final void A0M() {
        int i2 = this.A02;
        if (i2 > 0) {
            C0869Kn c0869Kn = new C0869Kn(i2, 100.0f, 100L, new Handler(Looper.getMainLooper()), new SR(this));
            this.A00 = c0869Kn;
            c0869Kn.A08();
            return;
        }
        this.A05.ACw(false);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0980Ow
    public final void A0N(boolean z) {
        C0869Kn c0869Kn = this.A00;
        if (c0869Kn != null && c0869Kn.A06()) {
            this.A00.A07();
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0980Ow
    public final void A0O(boolean z) {
        C0869Kn c0869Kn = this.A00;
        if (c0869Kn != null && !c0869Kn.A05()) {
            this.A00.A08();
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0980Ow
    public final boolean A0P() {
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0980Ow
    public final boolean A0Q() {
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0980Ow
    public C0983Oz getFullScreenAdStyle() {
        C1M colors = this.A01.getColors();
        return new C0983Oz(this.A01.A10(), C0983Oz.A07, colors, T3.A08(super.A05), colors.A07(this.A01.A10() || (this.A01 instanceof AbstractC1086Sy)), null);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0980Ow, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (!super.A05.A0v().A0N()) {
            A08(configuration.orientation);
        }
    }
}
