package com.facebook.ads.redexgen.p284X;

import com.facebook.ads.internal.protocol.AdErrorType;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.aC */
/* loaded from: assets/audience_network.dex */
public class C5494aC extends AbstractRunnableC4507K8 {
    public static byte[] A03;
    public final /* synthetic */ C5528ak A00;
    public final /* synthetic */ C34241s A01;
    public final /* synthetic */ C4195Ex A02;

    static {
        A02();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A03, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 74);
        }
        return new String(copyOfRange);
    }

    public static void A02() {
        A03 = new byte[]{32, 5, 0, 17, 21, 4, 19, 65, 21, 8, 12, 4, 14, 20, 21, 79};
    }

    public C5494aC(C4195Ex c4195Ex, C34241s c34241s, C5528ak c5528ak) {
        this.A02 = c4195Ex;
        this.A01 = c34241s;
        this.A00 = c5528ak;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractRunnableC4507K8
    public final void A06() {
        this.A02.A0P(this.A01);
        this.A02.A0M(this.A00);
        this.A02.ABH(new C4455JG(AdErrorType.NETWORK_ERROR, A00(0, 16, 43)));
    }
}
