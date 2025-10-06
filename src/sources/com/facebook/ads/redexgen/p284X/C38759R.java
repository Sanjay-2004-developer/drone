package com.facebook.ads.redexgen.p284X;

/* renamed from: com.facebook.ads.redexgen.X.9R */
/* loaded from: assets/audience_network.dex */
public final class C38759R implements Comparable<C38759R> {
    public int A00;
    public long A01;
    public Object A02;
    public final C38999q A03;

    public C38759R(C38999q c38999q) {
        this.A03 = c38999q;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.lang.Comparable
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final int compareTo(C38759R c38759r) {
        Object obj = this.A02;
        if ((obj == null) != (c38759r.A02 == null)) {
            return obj != null ? -1 : 1;
        }
        if (obj == null) {
            return 0;
        }
        int i2 = this.A00 - c38759r.A00;
        if (i2 != 0) {
            return i2;
        }
        int comparePeriodIndex = C4377Hx.A07(this.A01, c38759r.A01);
        return comparePeriodIndex;
    }

    public final void A01(int i2, long j2, Object obj) {
        this.A00 = i2;
        this.A01 = j2;
        this.A02 = obj;
    }
}
