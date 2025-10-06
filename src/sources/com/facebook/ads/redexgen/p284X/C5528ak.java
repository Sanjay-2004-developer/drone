package com.facebook.ads.redexgen.p284X;

import android.content.res.Resources;
import android.widget.LinearLayout;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.facebook.ads.internal.protocol.AdPlacementType;
import com.facebook.ads.internal.settings.AdInternalSettings;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.ak */
/* loaded from: assets/audience_network.dex */
public final class C5528ak<NativeViewabilityLogger> implements InterfaceC33580o {
    public static byte[] A0G;
    public static String[] A0H = {"1VlIdrj3fRAASVh0IRQbA", "AKXoeI10d8PJONEXEmQHjWIEkAB2E", "HfXt1ktTFXNYFvURT1ePpe", "VNbNAjzqH3UXN3t9RrTP5z6I5Qa6gPQJ", "DeawL9PzUIlDumNdtXISYTaSpfy6P3Cj", "KNbO6MhxkLbBAZAqlm1H7U8Ouut8mEhI", "i536pd2CEb7n0lc", "TelURl5RBqiFivFSJRRvco6RCKborqoX"};
    public static final String A0I;
    public InterfaceC33660w A00;
    public C5516aY A01;
    public C4202F6 A02;
    public C4135Dz A03;
    public InterfaceC4419If A04;
    public InterfaceC4697NE A06;
    public C5065TA A07;
    public C385395 A08;
    public AbstractC4905Qa A09;
    public C4906Qb A0A;
    public String A0C;
    public boolean A0D = false;
    public boolean A0E = false;
    public boolean A0F = false;
    public C4582LN A05 = new C4582LN();
    public Boolean A0B = false;

    public static String A08(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A0G, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 19);
            if (A0H[2].length() == 29) {
                throw new RuntimeException();
            }
            String[] strArr = A0H;
            strArr[3] = "viF0h1063r6cbXDqGfnWrC6qPBVBGzAv";
            strArr[7] = "3ywSXssJKLxMazlfVUMLvW6ymO505mlb";
        }
        return new String(copyOfRange);
    }

    public static void A0A() {
        A0G = new byte[]{-28, -16, -18, -81, -25, -30, -28, -26, -29, -16, -16, -20, -81, -30, -27, -12, -81, -29, -30, -17, -17, -26, -13, -81, -28, -19, -22, -28, -20, -26, -27, -24, -39, -20, -24, -93, -36, -24, -31, -32, -68, -69, -83, 116, Byte.MAX_VALUE};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private void A0E(C38038G c38038g, C34241s c34241s) {
        C5518aa A00 = C5518aa.A00(this.A03, c34241s.A03());
        this.A0C = A00.A6N();
        if (C33550k.A06(this.A03, A00, this.A04)) {
            this.A03.A0E().A4H();
            this.A00.ABm(this, C4455JG.A00(AdErrorType.NO_FILL));
            return;
        }
        this.A06 = new C4210FE(this, A00);
        C5065TA c5065ta = new C5065TA(this.A03, (WeakReference<InterfaceC4697NE>) new WeakReference(this.A06), c38038g.A04(), A6N());
        this.A07 = c5065ta;
        c5065ta.A0G(c38038g.A07(), c38038g.A08());
        C5529al c5529al = new C5529al(this);
        C4135Dz c4135Dz = this.A03;
        InterfaceC4419If interfaceC4419If = this.A04;
        C5065TA c5065ta2 = this.A07;
        C5516aY c5516aY = new C5516aY(c4135Dz, interfaceC4419If, c5065ta2, c5065ta2.getViewabilityChecker(), c5529al);
        this.A01 = c5516aY;
        c5516aY.A08(A00);
        this.A07.loadDataWithBaseURL(C4700NH.A01(AdInternalSettings.getUrlPrefix()), A00.A04(), A08(31, 9, 97), A08(40, 5, 52), null);
        this.A0D = true;
        A09();
    }

    static {
        A0A();
        A0I = C5528ak.class.getSimpleName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.ak != com.facebook.ads.internal.adapters.FacebookBannerAdapter<NativeViewabilityLogger> */
    public void A09() {
        C4202F6 c4202f6;
        if (this.A00 != null && this.A08 != null && (c4202f6 = this.A02) != null && c4202f6.A0k()) {
            this.A00.AAj(this, this.A08);
        }
        InterfaceC33660w interfaceC33660w = this.A00;
        if (interfaceC33660w != null && this.A0D) {
            boolean z = this.A0E;
            if (A0H[2].length() == 29) {
                throw new RuntimeException();
            }
            A0H[2] = "DQYu3GBVfiN4Ml";
            if (z || !this.A0F) {
                interfaceC33660w.AAj(this, this.A07);
            }
        }
        this.A03.A0E().A3e(this.A00 != null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.ak != com.facebook.ads.internal.adapters.FacebookBannerAdapter<NativeViewabilityLogger> */
    public void A0B(int i2, C38038G c38038g) {
        this.A08 = new C385395(this.A03, this.A04, new C5531an(this), this.A02, A08(0, 31, 110), 2, this.A05);
        this.A09 = new C5530am(this);
        C4906Qb c4906Qb = new C4906Qb(this.A08, c38038g.A04(), c38038g.A09(), true, new WeakReference(this.A09), this.A03);
        this.A0A = c4906Qb;
        c4906Qb.A0W(this.A02.A0C());
        this.A0A.A0X(this.A02.A0D());
        this.A08.setVisibility(0);
        this.A03.getResources();
        this.A08.setLayoutParams(new LinearLayout.LayoutParams(-1, i2));
        this.A08.AFn();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.ak != com.facebook.ads.internal.adapters.FacebookBannerAdapter<NativeViewabilityLogger> */
    private void A0F(EnumC4457JJ enumC4457JJ, C38038G c38038g) {
        if (this.A02 == null || this.A04 == null) {
            return;
        }
        int A02 = (int) (enumC4457JJ.A02() * Resources.getSystem().getDisplayMetrics().density);
        int bannerHeight = (C4403IP.A1j(this.A03) && C36675q.A0A(this.A02.A0U())) ? 1 : 0;
        if (bannerHeight == 0) {
            A0B(A02, c38038g);
        } else {
            new C36675q(new C37026Q(this.A03), this.A02.A0U(), this.A02.A0O(), this.A02.A0R(), true, new C5533ap(this, A02, c38038g, this)).A0B();
        }
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.ak != com.facebook.ads.internal.adapters.FacebookBannerAdapter<NativeViewabilityLogger> */
    public final void A0I(C4135Dz c4135Dz, InterfaceC4419If interfaceC4419If, EnumC4457JJ enumC4457JJ, InterfaceC33660w interfaceC33660w, C34241s c34241s) {
        c4135Dz.A0E().A3d();
        this.A03 = c4135Dz;
        this.A04 = interfaceC4419If;
        this.A00 = interfaceC33660w;
        this.A0F = C4403IP.A1N(c4135Dz.getApplicationContext());
        C38038G A01 = c34241s.A01();
        C4202F6 A02 = C4202F6.A02(c34241s.A03(), this.A03);
        this.A02 = A02;
        if (A02.A0k()) {
            A0F(enumC4457JJ, A01);
        } else {
            A0E(A01, c34241s);
        }
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.ak != com.facebook.ads.internal.adapters.FacebookBannerAdapter<NativeViewabilityLogger> */
    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33580o
    public final String A6N() {
        return this.A0C;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.ak != com.facebook.ads.internal.adapters.FacebookBannerAdapter<NativeViewabilityLogger> */
    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33580o
    public final AdPlacementType A7W() {
        return AdPlacementType.BANNER;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.ak != com.facebook.ads.internal.adapters.FacebookBannerAdapter<NativeViewabilityLogger> */
    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33580o
    public final boolean AFs() {
        return false;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.ak != com.facebook.ads.internal.adapters.FacebookBannerAdapter<NativeViewabilityLogger> */
    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33580o
    public final void onDestroy() {
        this.A03.A0E().A3b(this.A07 != null);
        C5065TA c5065ta = this.A07;
        if (c5065ta != null) {
            c5065ta.destroy();
            this.A07 = null;
            this.A06 = null;
        }
    }
}
