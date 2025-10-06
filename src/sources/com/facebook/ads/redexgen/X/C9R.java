package com.facebook.ads.redexgen.X;

/* renamed from: com.facebook.ads.redexgen.X.9R, reason: invalid class name */
/* loaded from: assets/audience_network.dex */
public final class C9R implements Comparable<C9R> {
    public int A00;
    public long A01;
    public Object A02;
    public final C06119q A03;

    public C9R(C06119q c06119q) {
        this.A03 = c06119q;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.lang.Comparable
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final int compareTo(C9R c9r) {
        Object obj = this.A02;
        if ((obj == null) != (c9r.A02 == null)) {
            return obj != null ? -1 : 1;
        }
        if (obj == null) {
            return 0;
        }
        int i2 = this.A00 - c9r.A00;
        if (i2 != 0) {
            return i2;
        }
        int comparePeriodIndex = C0804Hx.A07(this.A01, c9r.A01);
        return comparePeriodIndex;
    }

    public final void A01(int i2, long j2, Object obj) {
        this.A00 = i2;
        this.A01 = j2;
        this.A02 = obj;
    }
}
