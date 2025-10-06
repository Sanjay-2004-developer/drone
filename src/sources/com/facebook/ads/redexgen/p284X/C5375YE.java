package com.facebook.ads.redexgen.p284X;

import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.YE */
/* loaded from: assets/audience_network.dex */
public class C5375YE implements InterfaceC33300L {
    public static byte[] A01;
    public static String[] A02 = {"aROWSCJTZ7USEA9NykDAgKPqU9Hz2yMC", "Zqbs868sBagHNlYScp55lXssWh10RIQa", "mbYc5GC1jhCg", "AuzesFDqytnerPl8cSxQvwaSTNgSXgGN", "J34OJh55Zf7CVcps1JZJSO0d6JwePACZ", "sgVYwbqUus7", "7dh0o4NaZc6u8WRc1KGfxvMUmypAWeMQ", "ZE0swazaf"};
    public final /* synthetic */ C5370Y9 A00;

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            byte b2 = copyOfRange[i5];
            if (A02[3].charAt(2) == 'x') {
                throw new RuntimeException();
            }
            A02[0] = "5v5qZEzKm5dZGLy7lyhruzHwv9U4ulwR";
            copyOfRange[i5] = (byte) ((b2 ^ i4) ^ 108);
        }
        return new String(copyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{5, 1, 13, 11, 9};
    }

    static {
        A01();
    }

    public C5375YE(C5370Y9 c5370y9) {
        this.A00 = c5370y9;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33300L
    public final void A9G(Throwable th) {
        this.A00.A07().A9M(A00(0, 5, 0), C37847x.A1d, new C37857y(th));
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33300L
    public final void A9R(Throwable th) {
        this.A00.A07().A9M(A00(0, 5, 0), C37847x.A1f, new C37857y(th));
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33300L
    public final void AEH(String str, int i2, String str2, Long l2, Long l3, C331506 c331506) {
        C37056T.A05(this.A00, c331506.A06, c331506.A08, c331506.A09, c331506.A07, c331506.A03, i2, str2, l2, l3, null);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33300L
    public final void AEI(String str, boolean z, C331506 c331506) {
        C37056T.A04(this.A00, new C37046S(c331506.A06, c331506.A08, c331506.A07, c331506.A03, str), z);
    }
}
