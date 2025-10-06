package com.facebook.ads.redexgen.p284X;

import java.util.Comparator;
import java.util.TreeSet;

/* renamed from: com.facebook.ads.redexgen.X.Am */
/* loaded from: assets/audience_network.dex */
public final class C3957Am implements InterfaceC5176Uy, Comparator<C4324H6> {
    public long A00;
    public final long A01;
    public final TreeSet<C4324H6> A02 = new TreeSet<>(this);

    public C3957Am(long j2) {
        this.A01 = j2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.util.Comparator
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final int compare(C4324H6 c4324h6, C4324H6 c4324h62) {
        if (c4324h6.A00 - c4324h62.A00 == 0) {
            return c4324h6.compareTo(c4324h62);
        }
        return c4324h6.A00 < c4324h62.A00 ? -1 : 1;
    }

    private void A01(InterfaceC4320H2 interfaceC4320H2, long j2) {
        while (this.A00 + j2 > this.A01 && !this.A02.isEmpty()) {
            try {
                interfaceC4320H2.AEZ(this.A02.first());
            } catch (C4318H0 unused) {
            }
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4319H1
    public final void AD0(InterfaceC4320H2 interfaceC4320H2, C4324H6 c4324h6) {
        this.A02.add(c4324h6);
        this.A00 += c4324h6.A01;
        A01(interfaceC4320H2, 0L);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4319H1
    public final void AD1(InterfaceC4320H2 interfaceC4320H2, C4324H6 c4324h6) {
        this.A02.remove(c4324h6);
        this.A00 -= c4324h6.A01;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4319H1
    public final void AD2(InterfaceC4320H2 interfaceC4320H2, C4324H6 c4324h6, C4324H6 c4324h62) {
        AD1(interfaceC4320H2, c4324h6);
        AD0(interfaceC4320H2, c4324h62);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC5176Uy
    public final void AD3(InterfaceC4320H2 interfaceC4320H2, String str, long j2, long j3) {
        A01(interfaceC4320H2, j3);
    }
}
