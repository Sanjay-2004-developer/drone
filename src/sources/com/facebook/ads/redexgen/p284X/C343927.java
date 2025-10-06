package com.facebook.ads.redexgen.p284X;

import com.facebook.ads.AdExperienceType;
import com.facebook.ads.InterfaceC3292Ad;
import com.facebook.ads.RewardData;
import com.facebook.ads.RewardedVideoAdListener;
import java.lang.ref.WeakReference;

/* renamed from: com.facebook.ads.redexgen.X.27 */
/* loaded from: assets/audience_network.dex */
public final class C343927 {
    public static String[] A0D = {"pQFQWrff5apwgeDCfICDjWO2FINXUEGY", "Zrlf7mbphLj9aknW7PcFFQ", "n3KJlhWP5Ju2JP4ez23sn5JFnk3TGtqs", "LKe9A2", "QZ6oU5eByjCJaazPOJhmSAWWHc", "bIzEhjdis4s2Gtu6NLj44xIWpvJeHb48", "cSwbeF06gtlZkK5ZI0p5Ev", "223A19fPLhE6SS6l"};
    public int A00 = -1;
    public long A01 = -1;
    public AdExperienceType A02;
    public RewardData A03;
    public RewardedVideoAdListener A04;
    public String A05;
    public String A06;
    public String A07;
    public boolean A08;
    public InterfaceC3292Ad A09;
    public WeakReference<InterfaceC3292Ad> A0A;
    public final C5371YA A0B;
    public final String A0C;

    public C343927(C5371YA c5371ya, String str, InterfaceC3292Ad interfaceC3292Ad) {
        this.A0B = c5371ya;
        this.A0C = str;
        this.A09 = interfaceC3292Ad;
        this.A0A = new WeakReference<>(interfaceC3292Ad);
    }

    public final InterfaceC3292Ad A00() {
        InterfaceC3292Ad interfaceC3292Ad = this.A09;
        return interfaceC3292Ad != null ? interfaceC3292Ad : this.A0A.get();
    }

    public final void A01(InterfaceC3292Ad interfaceC3292Ad) {
        if (interfaceC3292Ad == null) {
            C5371YA c5371ya = this.A0B;
            String[] strArr = A0D;
            if (strArr[1].length() == strArr[7].length()) {
                throw new RuntimeException();
            }
            A0D[4] = "e0pPDU8i87wGcMU5DIxBijYJQd";
            if (!C4403IP.A0q(c5371ya)) {
                return;
            }
        }
        this.A09 = interfaceC3292Ad;
    }
}
