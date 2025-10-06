package com.facebook.ads.redexgen.p284X;

import java.util.ArrayDeque;
import java.util.PriorityQueue;

/* renamed from: com.facebook.ads.redexgen.X.BI */
/* loaded from: assets/audience_network.dex */
public abstract class AbstractC3987BI implements InterfaceC5216Vc {
    public static String[] A06 = {"KcRMvDVLZNgc0ooVkhN4ahdKcengok4t", "7pRgSHJJ", "GNHbGuKbKosn0JAz4xkib8iBcGb5WNz5", "hJNyShuwv1tZ2cTKHVoLW9isLSOVhBhj", "H7WHQ", "6cZmXLfi2DPGYj7ZmxIdQ5A", "b2Hmg2LD", "cSsJl4a3bVOvbO76ENMD9MAL1lcw3B"};
    public long A00;
    public long A01;
    public C350138 A02;
    public final ArrayDeque<C350138> A03 = new ArrayDeque<>();
    public final ArrayDeque<AbstractC3992BN> A04;
    public final PriorityQueue<C350138> A05;

    public abstract C5213VZ A0N();

    public abstract void A0P(C3993BO c3993bo);

    public abstract boolean A0R();

    public AbstractC3987BI() {
        for (int i2 = 0; i2 < 10; i2++) {
            this.A03.add(new C350138());
        }
        this.A04 = new ArrayDeque<>();
        for (int i3 = 0; i3 < 2; i3++) {
            this.A04.add(new C350037(this));
        }
        this.A05 = new PriorityQueue<>();
    }

    private void A0K(C350138 c350138) {
        c350138.A07();
        this.A03.add(c350138);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC3964At
    /* renamed from: A0L, reason: merged with bridge method [inline-methods] */
    public C3993BO A50() throws C4229FX {
        C4336HI.A04(this.A02 == null);
        boolean isEmpty = this.A03.isEmpty();
        if (A06[4].length() != 5) {
            throw new RuntimeException();
        }
        A06[4] = "MSCQz";
        if (isEmpty) {
            return null;
        }
        C350138 pollFirst = this.A03.pollFirst();
        this.A02 = pollFirst;
        return pollFirst;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC3964At
    /* renamed from: A0M, reason: merged with bridge method [inline-methods] */
    public AbstractC3992BN A51() throws C4229FX {
        if (this.A04.isEmpty()) {
            return null;
        }
        while (!this.A05.isEmpty() && ((C5313XE) this.A05.peek()).A00 <= this.A00) {
            C350138 poll = this.A05.poll();
            if (poll.A04()) {
                AbstractC3992BN pollFirst = this.A04.pollFirst();
                pollFirst.A00(4);
                A0K(poll);
                String[] strArr = A06;
                if (strArr[1].length() != strArr[6].length()) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A06;
                strArr2[2] = "Z7l20gfPvvtRCAhrDUNIN8ivECfXDju3";
                strArr2[3] = "MHWMj6Fd4O5yELPFkyyjrniha9DdnabU";
                return pollFirst;
            }
            A0P(poll);
            if (A0R()) {
                C5213VZ A0N = A0N();
                if (!poll.A03()) {
                    AbstractC3992BN pollFirst2 = this.A04.pollFirst();
                    pollFirst2.A09(((C5313XE) poll).A00, A0N, Long.MAX_VALUE);
                    A0K(poll);
                    return pollFirst2;
                }
            }
            A0K(poll);
        }
        return null;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC3964At
    /* renamed from: A0O, reason: merged with bridge method [inline-methods] */
    public void AE8(C3993BO c3993bo) throws C4229FX {
        C4336HI.A03(c3993bo == this.A02);
        if (A06[0].charAt(9) != 'N') {
            throw new RuntimeException();
        }
        String[] strArr = A06;
        strArr[7] = "h6rCbn8hi0Qg5CvGAi8vHFDPjl0uqV";
        strArr[5] = "6Me2Lvii1P8K0tFjrCRJacm";
        if (c3993bo.A03()) {
            A0K(this.A02);
        } else {
            C350138 c350138 = this.A02;
            long j2 = this.A01;
            this.A01 = 1 + j2;
            c350138.A00 = j2;
            this.A05.add(this.A02);
        }
        this.A02 = null;
    }

    public final void A0Q(AbstractC3992BN abstractC3992BN) {
        abstractC3992BN.A07();
        this.A04.add(abstractC3992BN);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC3964At
    public void AEO() {
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC5216Vc
    public void AFQ(long j2) {
        this.A00 = j2;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC3964At
    public void flush() {
        this.A01 = 0L;
        this.A00 = 0L;
        while (!this.A05.isEmpty()) {
            A0K(this.A05.poll());
        }
        C350138 c350138 = this.A02;
        if (c350138 != null) {
            A0K(c350138);
            this.A02 = null;
        }
    }
}
