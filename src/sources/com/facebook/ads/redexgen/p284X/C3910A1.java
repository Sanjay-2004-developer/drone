package com.facebook.ads.redexgen.p284X;

import java.util.ArrayList;

/* renamed from: com.facebook.ads.redexgen.X.A1 */
/* loaded from: assets/audience_network.dex */
public final class C3910A1 {
    public static String[] A06 = {"rmgpPCWB7BYHQ3azE8yCiRChgWLX4K1O", "ESYL8WQp59BjyyK9DI9xkUBJ1yOk4QLd", "YweXfGig2PVNilG2mJZlv3ovQAOkP8UY", "CAftEyLXQvcAYYqOnK17yfwScyM6Y9GQ", "5ZUx", "CHSAxwc6W9B6bhcUywJKjVUar2kzl0Sb", "G9dVYOs473", "8VVZpCzafohaQpJb3SOOvVZNRfYg5osa"};
    public C3911A2 A01;
    public C3911A2 A02;
    public boolean A03;
    public final ArrayList<C3911A2> A05 = new ArrayList<>();
    public final C39069x A04 = new C39069x();
    public AbstractC39089z A00 = AbstractC39089z.A01;

    private C3911A2 A00(C3911A2 c3911a2, AbstractC39089z abstractC39089z) {
        if (abstractC39089z.A0E() || this.A00.A0E()) {
            return c3911a2;
        }
        AbstractC39089z abstractC39089z2 = this.A00;
        int i2 = c3911a2.A01.A02;
        if (A06[5].charAt(2) == 'm') {
            throw new RuntimeException();
        }
        A06[3] = "6Z7kXvoTE0GMRlV8X7ahHWF28Ir1JA8U";
        Object uid = abstractC39089z2.A0A(i2, this.A04, true).A03;
        int newPeriodIndex = abstractC39089z.A04(uid);
        if (newPeriodIndex == -1) {
            return c3911a2;
        }
        int newWindowIndex = abstractC39089z.A09(newPeriodIndex, this.A04).A00;
        return new C3911A2(newWindowIndex, c3911a2.A01.A00(newPeriodIndex));
    }

    private void A02() {
        if (!this.A05.isEmpty()) {
            this.A01 = this.A05.get(0);
        }
    }

    public final C3911A2 A03() {
        return this.A01;
    }

    public final C3911A2 A04() {
        if (this.A05.isEmpty()) {
            return null;
        }
        ArrayList<C3911A2> arrayList = this.A05;
        int size = arrayList.size() - 1;
        if (A06[3].charAt(28) == 'b') {
            throw new RuntimeException();
        }
        String[] strArr = A06;
        strArr[6] = "IuVtQJyFuB";
        strArr[7] = "VEjGs0KHAo6Qkjlg0Fq6YAYYmbb9RMII";
        return arrayList.get(size);
    }

    public final C3911A2 A05() {
        if (this.A05.isEmpty() || this.A00.A0E() || this.A03) {
            return null;
        }
        return this.A05.get(0);
    }

    public final C3911A2 A06() {
        return this.A02;
    }

    public final C4168EW A07(int i2) {
        C4168EW c4168ew = null;
        AbstractC39089z abstractC39089z = this.A00;
        if (abstractC39089z != null) {
            int A00 = abstractC39089z.A00();
            for (int periodIndex = 0; periodIndex < this.A05.size(); periodIndex++) {
                C3911A2 mediaPeriod = this.A05.get(periodIndex);
                C4168EW match = mediaPeriod.A01;
                int i3 = match.A02;
                if (i3 < A00 && this.A00.A09(i3, this.A04).A00 == i2) {
                    if (c4168ew != null) {
                        return null;
                    }
                    c4168ew = mediaPeriod.A01;
                }
            }
        }
        return c4168ew;
    }

    public final void A08() {
        this.A03 = false;
        A02();
    }

    public final void A09() {
        this.A03 = true;
    }

    public final void A0A(int i2) {
        A02();
    }

    public final void A0B(int i2, C4168EW c4168ew) {
        this.A05.add(new C3911A2(i2, c4168ew));
        if (this.A05.size() == 1 && !this.A00.A0E()) {
            A02();
        }
    }

    public final void A0C(int i2, C4168EW c4168ew) {
        C3911A2 mediaPeriod;
        C3911A2 c3911a2 = new C3911A2(i2, c4168ew);
        this.A05.remove(c3911a2);
        C3911A2 mediaPeriod2 = this.A02;
        if (c3911a2.equals(mediaPeriod2)) {
            if (this.A05.isEmpty()) {
                mediaPeriod = null;
            } else {
                C3911A2 mediaPeriod3 = this.A05.get(0);
                mediaPeriod = mediaPeriod3;
            }
            this.A02 = mediaPeriod;
        }
    }

    public final void A0D(int i2, C4168EW c4168ew) {
        this.A02 = new C3911A2(i2, c4168ew);
    }

    /* JADX WARN: Incorrect condition in loop: B:3:0x0007 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void A0E(com.facebook.ads.redexgen.p284X.AbstractC39089z r4) {
        /*
            r3 = this;
            r2 = 0
        L1:
            java.util.ArrayList<com.facebook.ads.redexgen.X.A2> r0 = r3.A05
            int r0 = r0.size()
            if (r2 >= r0) goto L1b
            java.util.ArrayList<com.facebook.ads.redexgen.X.A2> r1 = r3.A05
            java.lang.Object r0 = r1.get(r2)
            com.facebook.ads.redexgen.X.A2 r0 = (com.facebook.ads.redexgen.p284X.C3911A2) r0
            com.facebook.ads.redexgen.X.A2 r0 = r3.A00(r0, r4)
            r1.set(r2, r0)
            int r2 = r2 + 1
            goto L1
        L1b:
            com.facebook.ads.redexgen.X.A2 r0 = r3.A02
            if (r0 == 0) goto L25
            com.facebook.ads.redexgen.X.A2 r0 = r3.A00(r0, r4)
            r3.A02 = r0
        L25:
            r3.A00 = r4
            r3.A02()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.p284X.C3910A1.A0E(com.facebook.ads.redexgen.X.9z):void");
    }

    public final boolean A0F() {
        return this.A03;
    }
}
