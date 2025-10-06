package com.facebook.ads.redexgen.p284X;

import android.widget.RelativeLayout;
import java.util.HashMap;

/* renamed from: com.facebook.ads.redexgen.X.NX */
/* loaded from: assets/audience_network.dex */
public final class C4716NX {
    /* JADX WARN: Type inference failed for: r0v0, types: [com.facebook.ads.redexgen.X.29] */
    public static C344129 A00(final C4744Nz c4744Nz, final C5135UJ c5135uj, final String str, final C38929j c38929j) {
        final boolean z = true;
        return new C38649G(c4744Nz, c5135uj, z, str, c38929j) { // from class: com.facebook.ads.redexgen.X.29
            public ViewOnClickListenerC5058T3 A00;
            public C4819PC A01;
            public final InterfaceC4419If A02 = this.A0I.A05().A01().A09();
            public final C5135UJ A03;
            public final C38929j A04;
            public final String A05;
            public static final int A07 = (int) (C4553Ku.A02 * (-4.0f));
            public static final int A06 = (int) (C4553Ku.A02 * 6.0f);

            {
                this.A03 = c5135uj;
                this.A05 = str;
                this.A04 = c38929j;
                c5135uj.A1K(this);
            }

            @Override // com.facebook.ads.redexgen.p284X.AbstractC5039Sk
            public void setupNativeCtaExtension(C4819PC c4819pc) {
                C33971R A0x;
                this.A01 = c4819pc;
                int A0M = C4403IP.A0M(this.A0I.A05());
                C33921M A01 = this.A03.A0z().A0u().A01();
                C5371YA A05 = this.A0I.A05();
                String A0K = this.A03.A0z().A0K();
                InterfaceC4419If interfaceC4419If = this.A02;
                InterfaceC4614Lt dummyListener = C4692N9.getDummyListener();
                C4906Qb A0c = this.A04.A0c();
                C4582LN A19 = this.A03.A19();
                if (this.A03.A0z() == null) {
                    A0x = null;
                } else {
                    A0x = this.A03.A0z().A0x();
                }
                ViewOnClickListenerC5058T3 viewOnClickListenerC5058T3 = new ViewOnClickListenerC5058T3(A05, A0K, A01, interfaceC4419If, dummyListener, A0c, A19, A0x);
                this.A00 = viewOnClickListenerC5058T3;
                viewOnClickListenerC5058T3.setCta(c4819pc.A03().A0F(), this.A05, new HashMap());
                this.A03.A1K(this.A00);
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
                if (A0M == 1) {
                    layoutParams.addRule(12);
                    C4590LV.A0P(this.A00, A06, 5, A01.A09(false));
                    ((C38649G) this).A06.addView(this.A00, layoutParams);
                } else {
                    if (A0M != 2) {
                        return;
                    }
                    layoutParams.addRule(3, ((C38649G) this).A06.getId());
                    int extensionVariant = A07;
                    layoutParams.setMargins(0, extensionVariant, 0, 0);
                    addView(this.A00, 0, layoutParams);
                    ((C38649G) this).A06.bringToFront();
                }
            }
        };
    }

    public static C38649G A01(C4744Nz c4744Nz, String str, C4993S0 c4993s0) {
        return new C38649G(c4744Nz, true, str, c4993s0);
    }
}
