package com.facebook.ads.redexgen.p284X;

import java.nio.ByteBuffer;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.BP */
/* loaded from: assets/audience_network.dex */
public abstract class AbstractC3994BP extends AbstractC5311XC<C3993BO, AbstractC3992BN, C4229FX> implements InterfaceC5216Vc {
    public static byte[] A01;
    public final String A00;

    static {
        A0J();
    }

    public static String A0I(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 67);
        }
        return new String(copyOfRange);
    }

    public static void A0J() {
        A01 = new byte[]{-68, -43, -52, -33, -41, -52, -54, -37, -52, -53, -121, -53, -52, -54, -42, -53, -52, -121, -52, -39, -39, -42, -39};
    }

    public abstract InterfaceC4228FW A0b(byte[] bArr, int i2, boolean z) throws C4229FX;

    public AbstractC3994BP(String str) {
        super(new C3993BO[2], new AbstractC3992BN[2]);
        this.A00 = str;
        A0Y(1024);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.facebook.ads.redexgen.X.3C] */
    @Override // com.facebook.ads.redexgen.p284X.AbstractC5311XC
    /* renamed from: A0E, reason: merged with bridge method [inline-methods] */
    public final C35053C A0V() {
        return new AbstractC3992BN(this) { // from class: com.facebook.ads.redexgen.X.3C
            public final AbstractC3994BP A00;

            {
                this.A00 = this;
            }

            @Override // com.facebook.ads.redexgen.p284X.AbstractC3992BN
            public final void A08() {
                this.A00.A0a(this);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.p284X.AbstractC5311XC
    /* renamed from: A0F, reason: merged with bridge method [inline-methods] */
    public final C4229FX A0W(C3993BO c3993bo, AbstractC3992BN abstractC3992BN, boolean z) {
        try {
            ByteBuffer inputData = c3993bo.A01;
            abstractC3992BN.A09(((C5313XE) c3993bo).A00, A0b(inputData.array(), inputData.limit(), z), c3993bo.A00);
            abstractC3992BN.A01(Integer.MIN_VALUE);
            return null;
        } catch (C4229FX e2) {
            return e2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.p284X.AbstractC5311XC
    /* renamed from: A0G, reason: merged with bridge method [inline-methods] */
    public final C4229FX A0X(Throwable th) {
        return new C4229FX(A0I(0, 23, 36), th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.p284X.AbstractC5311XC
    /* renamed from: A0H, reason: merged with bridge method [inline-methods] */
    public final C3993BO A0T() {
        return new C3993BO();
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC5311XC
    /* renamed from: A0c, reason: merged with bridge method [inline-methods] */
    public final void A0a(AbstractC3992BN abstractC3992BN) {
        super.A0a(abstractC3992BN);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC5216Vc
    public final void AFQ(long j2) {
    }
}
