package com.facebook.ads.redexgen.p284X;

import android.os.Build;
import android.view.View;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.Yn */
/* loaded from: assets/audience_network.dex */
public final class C5410Yn extends AbstractC33590p {
    public static byte[] A03;
    public View A00;
    public final C36285D A01;
    public final C4135Dz A02;

    static {
        A03();
    }

    public static String A02(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A03, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 53);
        }
        return new String(copyOfRange);
    }

    public static void A03() {
        A03 = new byte[]{-23, 7, 20, 20, 21, 26, -58, 22, 24, 11, 25, 11, 20, 26, -58, 20, 27, 18, 18, -58, 7, 10, -4, 15, 11, 29};
    }

    public C5410Yn(C36285D c36285d) {
        this.A02 = c36285d.A09();
        this.A01 = c36285d;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC33590p
    public final void A0C() {
        this.A02.A0E().A3k();
        C4498Jz.A00(new C5412Yp(this));
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC33590p
    public final void A0D() {
        this.A02.A0E().A3n();
        C4498Jz.A00(new C5411Yo(this));
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC33590p
    public final void A0E(View view) {
        if (view != null) {
            this.A02.A0E().A3m();
            this.A00 = view;
            this.A01.A07().removeAllViews();
            this.A01.A07().addView(this.A00);
            if (this.A00 instanceof C5065TA) {
                C4461JN.A01(this.A01.A05(), this.A00, this.A01.A0A());
            }
            C4195Ex controller = this.A01.A08();
            if (controller != null) {
                controller.A0H();
            }
            C4498Jz.A00(new C5413Yq(this));
            C36285D c36285d = this.A01;
            c36285d.A0B(c36285d.A07(), this.A00);
            if (Build.VERSION.SDK_INT >= 18 && C4403IP.A12(this.A01.A07().getContext())) {
                final C4702NJ c4702nj = new C4702NJ();
                this.A01.A0D(c4702nj);
                c4702nj.A0C(this.A01.getPlacementId());
                c4702nj.A0B(this.A01.A07().getContext().getPackageName());
                if (this.A01.A08() != null && this.A01.A08().A0G() != null) {
                    c4702nj.A09(this.A01.A08().A0G().A0C());
                }
                View view2 = this.A00;
                if (view2 instanceof C5065TA) {
                    c4702nj.A0A(((C5065TA) view2).getViewabilityChecker());
                }
                this.A00.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.facebook.ads.redexgen.X.5N
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view3) {
                        View view4;
                        View view5;
                        View view6;
                        view4 = C5410Yn.this.A00;
                        if (view4 != null) {
                            C4702NJ c4702nj2 = c4702nj;
                            view5 = C5410Yn.this.A00;
                            int width = view5.getWidth();
                            view6 = C5410Yn.this.A00;
                            c4702nj2.setBounds(0, 0, width, view6.getHeight());
                            c4702nj.A0D(!r1.A0E());
                        }
                        return true;
                    }
                });
                this.A00.getOverlay().add(c4702nj);
                return;
            }
            return;
        }
        throw new IllegalStateException(A02(0, 26, 113));
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC33590p
    public final void A0F(InterfaceC33580o interfaceC33580o) {
        this.A02.A0E().A3l(this.A01.A08() != null);
        if (this.A01.A08() != null) {
            this.A01.A08().A0I();
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC33590p
    public final void A0G(C4455JG c4455jg) {
        this.A02.A0E().A2i(C4581LM.A01(this.A01.A04()), c4455jg.A03().getErrorCode(), c4455jg.A04());
        C4498Jz.A00(new C5414Yr(this, c4455jg));
    }
}
