package com.facebook.ads.redexgen.p284X;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.facebook.ads.redexgen.X.YG */
/* loaded from: assets/audience_network.dex */
public class C5377YG extends AbstractRunnableC4507K8 {
    public static byte[] A02;
    public final /* synthetic */ C5376YF A00;
    public final /* synthetic */ AtomicBoolean A01;

    static {
        A02();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A02, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 31);
        }
        return new String(copyOfRange);
    }

    public static void A02() {
        A02 = new byte[]{117, 87, 85, 94, 83, 22, 80, 87, 95, 90, 24, 77, 111, 109, 102, 107, 46, 125, 123, 109, 109, 107, 125, 125, 32};
    }

    public C5377YG(C5376YF c5376yf, AtomicBoolean atomicBoolean) {
        this.A00 = c5376yf;
        this.A01 = atomicBoolean;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractRunnableC4507K8
    public final void A06() {
        C37537S c37537s;
        long j2;
        C37537S c37537s2;
        long j3;
        if (this.A00.A00 != null) {
            if (this.A01.get()) {
                this.A00.A02.A0I(EnumC4426Im.A0H);
                c37537s2 = this.A00.A02.A04;
                C36956J c36956j = this.A00.A01;
                int i2 = C37056T.A00;
                String A00 = A00(11, 14, 17);
                j3 = this.A00.A02.A00;
                C37056T.A02(c37537s2, c36956j, i2, A00, j3);
                this.A00.A02.A0T();
                this.A00.A00.AAw();
                return;
            }
            this.A00.A02.A0I(EnumC4426Im.A0G);
            c37537s = this.A00.A02.A04;
            C36956J c36956j2 = this.A00.A01;
            int i3 = C37056T.A04;
            String A002 = A00(0, 11, 41);
            j2 = this.A00.A02.A00;
            C37056T.A02(c37537s, c36956j2, i3, A002, j2);
            this.A00.A02.A0U();
            this.A00.A00.AAn();
        }
    }
}
