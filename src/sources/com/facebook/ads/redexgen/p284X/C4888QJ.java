package com.facebook.ads.redexgen.p284X;

import android.net.Uri;
import android.view.Surface;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.QJ */
/* loaded from: assets/audience_network.dex */
public final class C4888QJ {
    public static byte[] A02;
    public static String[] A03 = {"WzijvlAd9RP1HJzMxCKzeYHnMs2QP54v", "kfrqpsiELz0FvZTPYg", "hAwPDz", "OryCsPOoCbEZ1Kjw18", "JoqBI6chV", "rfkFyJ13DXugB3RLj6H", "rQvj", "kthZXjW83"};
    public final C4118Di A00;
    public final C5196VI A01;

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A02, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 10);
        }
        return new String(copyOfRange);
    }

    public static void A02() {
        A02 = new byte[]{-114, -104, -116, -114, -49, -51, -31, -33, -47, -114, -116, -90, -116, -114, -96, -86, -98, -96, -16, -29, -20, -30, -29, -16, -29, -16, -57, -20, -30, -29, -10, -96, -98, -72, -98, -96, -114, -23, 111, 114, -127, -68, 99, -75, -70, -79, -90, 99, 97, 123, 97, 99};
    }

    static {
        A02();
    }

    public C4888QJ(C5371YA c5371ya) {
        C5196VI c5196vi = new C5196VI();
        this.A01 = c5196vi;
        InterfaceC4279GN trackSelectionFactory = new C5203VP(c5196vi);
        this.A00 = C38709M.A00(new C5329XU(c5371ya), new C3969Ay(trackSelectionFactory), new C5331XW());
    }

    public static String A01(C38689K c38689k) {
        return A00(41, 11, 55) + c38689k.A01 + A00(14, 22, 116) + c38689k.A00 + A00(0, 14, 98) + c38689k.getCause() + A00(36, 2, 98);
    }

    public static boolean A03() {
        if (A03[0].charAt(3) == 'z') {
            throw new RuntimeException();
        }
        A03[6] = "p35x";
        return true;
    }

    public final int A04() {
        return this.A00.A0J();
    }

    public final int A05() {
        return this.A00.A66();
    }

    public final long A06() {
        return this.A00.A6X();
    }

    public final long A07() {
        return this.A00.A6j();
    }

    public final C4886QH A08() {
        Format vf = this.A00.A0L();
        if (vf == null) {
            return null;
        }
        return new C4886QH(vf.A0F, vf.A08);
    }

    public final void A09() {
        this.A00.AEO();
    }

    public final void A0A() {
        this.A00.AEz();
    }

    public final void A0B() {
        this.A00.A0M();
    }

    public final void A0C(float f2) {
        this.A00.A0N(f2);
    }

    public final void A0D(long j2) {
        this.A00.AEy(j2);
    }

    public final void A0E(Surface surface) {
        this.A00.A0O(surface);
    }

    public final void A0F(C5370Y9 c5370y9, Uri uri) {
        if (C4403IP.A2M(c5370y9, A03())) {
            C4892QN cacheManager = C4892QN.A05(c5370y9);
            C5222Vi c5222Vi = new C5222Vi(cacheManager.A0F(c5370y9));
            String A08 = C4892QN.A08(c5370y9, uri);
            if (A08 != null) {
                c5222Vi.A00(A08);
            }
            this.A00.A0P(c5222Vi.A01(uri));
            return;
        }
        InterfaceC4170EY mediaSource = new C5222Vi(new C5194VG(c5370y9, C4377Hx.A0K(c5370y9, A00(38, 3, 4)), this.A01)).A01(uri);
        this.A00.A0P(mediaSource);
    }

    public final void A0G(InterfaceC4885QG interfaceC4885QG) {
        this.A00.A3M(new C4465JR(this, interfaceC4885QG));
    }

    public final void A0H(InterfaceC4887QI interfaceC4887QI) {
        this.A00.A0Q(new C4466JS(this, interfaceC4887QI));
    }

    public final void A0I(boolean z) {
        this.A00.AFO(z);
    }

    public final boolean A0J() {
        return this.A00.A7Y();
    }

    public final boolean A0K() {
        return this.A00.A0K() != null;
    }
}
