package com.facebook.ads.redexgen.p284X;

/* renamed from: com.facebook.ads.redexgen.X.Z5 */
/* loaded from: assets/audience_network.dex */
public class C5427Z5 implements InterfaceC35854W {
    public static String[] A01 = {"IP6gXu3Aic9rrZpr", "DSm6OHbiM4aoMyjFh2wy7Spd3inn5axc", "lJd94ygIcpnkIi9oYNWqXg3HQV8t0X4Q", "337I3pVrWHOBtYrFGcdtPHZp8Kpz9VIJ", "vd5lczoeg9gY82TvyWngHoQKFpNC9gt0", "CefcuhKyPhUbDvzsvxPUhaoMgi2Xy5FO", "Qia1n7qQgpdEP2KZeQvga8Xzcvoo51Ij", "UfDKqgBAky8ekVpIbdpaQQPTuf6RISL4"};
    public final /* synthetic */ C4149ED A00;

    public C5427Z5(C4149ED c4149ed) {
        this.A00 = c4149ed;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC35854W
    public final void AAU(AbstractC36094u abstractC36094u) {
        boolean A0A;
        abstractC36094u.A0Z(true);
        if (abstractC36094u.A06 != null && abstractC36094u.A07 == null) {
            abstractC36094u.A06 = null;
        }
        abstractC36094u.A07 = null;
        A0A = abstractC36094u.A0A();
        if (!A0A && !this.A00.A20(abstractC36094u.A0H) && abstractC36094u.A0e()) {
            C4149ED c4149ed = this.A00;
            if (A01[6].charAt(16) != 'e') {
                throw new RuntimeException();
            }
            A01[0] = "BbBTSQcWyeSpGVnm";
            c4149ed.removeDetachedView(abstractC36094u.A0H, false);
        }
    }
}
