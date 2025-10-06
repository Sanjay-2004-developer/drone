package com.facebook.ads.redexgen.p284X;

import com.facebook.ads.AdExperienceType;
import com.facebook.ads.InterfaceC3292Ad;
import com.facebook.ads.RewardData;
import com.facebook.ads.RewardedVideoAd;

/* renamed from: com.facebook.ads.redexgen.X.EO */
/* loaded from: assets/audience_network.dex */
public final class C4160EO extends AbstractC5478Zw {
    public static String[] A02 = {"6CKGqR2K2MH05agWbJN3ka4F1ij3xhtD", "25gFyXHUhXKi43K8KJ4chgoS7w07JQQZ", "vjdmG7Wc53PSGoj25veSMfUO8xL7SxfR", "TQa00i6LjIP9KGMZzj8Rx2HUQjG1dRa1", "ap4e45gngLG", "PTi4Abr85pNMPfkRgyZo1NxbOs1aDg0f", "O7pu2EfbMgektne8Y3vUNLOEHbflJ4Uv", "IlEhKaiOmMN"};
    public C5469Zn A00;
    public final C343927 A01;

    public C4160EO(C343927 c343927) {
        super(c343927.A0B, A00(c343927));
        this.A01 = c343927;
    }

    public static C5464Zi A00(C343927 c343927) {
        return new C5464Zi(c343927);
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC5478Zw
    public final void A05() {
        C5469Zn c5469Zn = this.A00;
        if (c5469Zn != null) {
            c5469Zn.A0H();
        }
        super.A00.AFC(EnumC34291x.A04);
    }

    public final C5469Zn A07() {
        return this.A00;
    }

    public final void A08() {
        C5469Zn c5469Zn = new C5469Zn(this.A01, this, this.A02);
        this.A00 = c5469Zn;
        c5469Zn.A0L(this.A01.A05, this.A01.A02, this.A01.A08);
    }

    public final void A09(InterfaceC3292Ad interfaceC3292Ad, String str, AdExperienceType adExperienceType, boolean z) {
        if (super.A00.A5Y()) {
            return;
        }
        this.A01.A01(interfaceC3292Ad);
        C5469Zn c5469Zn = this.A00;
        if (c5469Zn != null) {
            c5469Zn.A0L(str, adExperienceType, z);
            String[] strArr = A02;
            if (strArr[7].length() != strArr[4].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A02;
            strArr2[5] = "snzzAybKLkKRz85P4BzzU6VwJ24uwEo8";
            strArr2[1] = "iwkpZYLOXs3iYxZlCgOD0Nxy0vDnSGoK";
            return;
        }
        this.A01.A05 = str;
        this.A01.A02 = adExperienceType;
        this.A01.A08 = z;
        A08();
    }

    public final void A0A(RewardData rewardData) {
        this.A01.A03 = rewardData;
        C5469Zn c5469Zn = this.A00;
        if (c5469Zn != null) {
            c5469Zn.A0J(rewardData);
        }
    }

    public final boolean A0B() {
        C5469Zn c5469Zn = this.A00;
        if (c5469Zn != null) {
            return c5469Zn.A0M();
        }
        return this.A01.A01 > 0 && C4581LM.A00() > this.A01.A01;
    }

    public final boolean A0C() {
        C5469Zn c5469Zn = this.A00;
        if (c5469Zn != null) {
            return c5469Zn.A0N();
        }
        return super.A00.A5r() == EnumC34291x.A06;
    }

    public final boolean A0D(InterfaceC3292Ad interfaceC3292Ad, RewardedVideoAd.RewardedVideoShowAdConfig rewardedVideoShowAdConfig) {
        int A00 = ((C36645n) rewardedVideoShowAdConfig).A00();
        long A01 = ((C36645n) rewardedVideoShowAdConfig).A01();
        if (super.A00.A5Z()) {
            return false;
        }
        this.A01.A01(interfaceC3292Ad);
        C5469Zn c5469Zn = this.A00;
        if (c5469Zn != null) {
            return c5469Zn.A0O(A00, A01);
        }
        C5469Zn c5469Zn2 = new C5469Zn(this.A01, this, this.A02);
        this.A00 = c5469Zn2;
        c5469Zn2.A0O(A00, A01);
        return false;
    }
}
