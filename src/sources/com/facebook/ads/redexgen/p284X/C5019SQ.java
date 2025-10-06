package com.facebook.ads.redexgen.p284X;

import android.content.res.Configuration;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.facebook.ads.internal.view.FullScreenAdToolbar;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.facebook.ads.redexgen.X.SQ */
/* loaded from: assets/audience_network.dex */
public final class C5019SQ extends AbstractC4803Ow {
    public static String[] A07 = {"itiy11Wl5lP7QtpB3", "v6A5WW2CB", "SYp5FzxPKMl", "MKN0lN1Uug", "IQIXhYysWoH9a5YMZx5hFMUL6lEdxT5q", "FECz3BMfLn4pJfwLFVrIm2wrzlNMsWJ3", "RmVgcuWcoU56A5AXkQhrmgSRFj76ryom", "F5uv5dts8QHAu8Ovw"};
    public static final RelativeLayout.LayoutParams A08 = new RelativeLayout.LayoutParams(-1, -1);
    public C4546Kn A00;
    public AbstractC4740Nv A01;
    public final int A02;
    public final ImageView A03;
    public final AbstractC4613Ls A04;
    public final InterfaceC4807P0 A05;
    public final AtomicBoolean A06;

    public C5019SQ(C5371YA c5371ya, InterfaceC4643MM interfaceC4643MM, int i2, InterfaceC4419If interfaceC4419If, AbstractC5510aS abstractC5510aS, InterfaceC4614Lt interfaceC4614Lt, FullScreenAdToolbar fullScreenAdToolbar, boolean z, boolean z2, InterfaceC4807P0 interfaceC4807P0, int i3) {
        super(c5371ya, interfaceC4643MM, interfaceC4419If, abstractC5510aS, i2, z, z2, interfaceC4614Lt);
        this.A06 = new AtomicBoolean(false);
        this.A02 = i3;
        this.A05 = interfaceC4807P0;
        ImageView imageView = new ImageView(getContext());
        this.A03 = imageView;
        this.A04 = fullScreenAdToolbar;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setAdjustViewBounds(true);
        new AsyncTaskC5063T8(imageView, c5371ya).A05(abstractC5510aS.A0v().A0D().A00(), abstractC5510aS.A0v().A0D().A01()).A06(new C5021SS(this)).A07(abstractC5510aS.A0v().A0D().A07());
        A08(c5371ya.getResources().getConfiguration().orientation);
    }

    private AbstractC4740Nv A04(int i2) {
        if (this.A03.getParent() != null) {
            ImageView imageView = this.A03;
            if (A07[4].charAt(16) != 'Z') {
                throw new RuntimeException();
            }
            String[] strArr = A07;
            strArr[3] = "PnJcnL34IR";
            strArr[1] = "4gIzhBkuZ";
            C4590LV.A0J(imageView);
        }
        if (A07[4].charAt(16) != 'Z') {
            throw new RuntimeException();
        }
        A07[4] = "hUws06ULbo6w3OlBZNW9WYMgHjAED42u";
        return C4741Nw.A00(new C4743Ny(super.A06, this.A07, this.A09, super.A05, this.A03, this.A0B, this.A08).A0E(this.A04.getToolbarHeight()).A0H(this.A04).A0D(i2).A0J(i2 != 2).A0K(), null, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A07() {
        if (this.A06.get()) {
            A03();
        }
    }

    private void A08(int i2) {
        C4590LV.A0J(this.A01);
        AbstractC4740Nv A04 = A04(i2);
        this.A01 = A04;
        addView(A04, 0, A08);
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4803Ow
    public final void A0K() {
        if (C4403IP.A1X(super.A06)) {
            super.A06.A0A().AFz(this.A03);
        }
        AbstractC4740Nv abstractC4740Nv = this.A01;
        if (abstractC4740Nv != null) {
            abstractC4740Nv.A0u();
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4803Ow
    public final void A0L() {
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4803Ow
    public final void A0M() {
        int i2 = this.A02;
        if (i2 > 0) {
            C4546Kn c4546Kn = new C4546Kn(i2, 100.0f, 100L, new Handler(Looper.getMainLooper()), new C5020SR(this));
            this.A00 = c4546Kn;
            c4546Kn.A08();
            return;
        }
        this.A05.ACw(false);
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4803Ow
    public final void A0N(boolean z) {
        C4546Kn c4546Kn = this.A00;
        if (c4546Kn != null && c4546Kn.A06()) {
            this.A00.A07();
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4803Ow
    public final void A0O(boolean z) {
        C4546Kn c4546Kn = this.A00;
        if (c4546Kn != null && !c4546Kn.A05()) {
            this.A00.A08();
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4803Ow
    public final boolean A0P() {
        return false;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4803Ow
    public final boolean A0Q() {
        return false;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4803Ow
    public C4806Oz getFullScreenAdStyle() {
        C33921M colors = this.A01.getColors();
        return new C4806Oz(this.A01.A10(), C4806Oz.A07, colors, ViewOnClickListenerC5058T3.A08(super.A05), colors.A07(this.A01.A10() || (this.A01 instanceof AbstractC5053Sy)), null);
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4803Ow, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (!super.A05.A0v().A0N()) {
            A08(configuration.orientation);
        }
    }
}
