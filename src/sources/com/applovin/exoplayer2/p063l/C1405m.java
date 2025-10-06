package com.applovin.exoplayer2.p063l;

import android.util.SparseBooleanArray;

/* renamed from: com.applovin.exoplayer2.l.m */
/* loaded from: classes.dex */
public final class C1405m {
    private final SparseBooleanArray acb;

    /* renamed from: com.applovin.exoplayer2.l.m$a */
    public static final class a {
        private final SparseBooleanArray acb = new SparseBooleanArray();

        /* renamed from: ih */
        private boolean f5090ih;

        /* renamed from: fo */
        public a m5974fo(int i2) {
            C1383a.checkState(!this.f5090ih);
            this.acb.append(i2, true);
            return this;
        }

        /* renamed from: o */
        public a m5976o(int i2, boolean z) {
            return z ? m5974fo(i2) : this;
        }

        /* renamed from: h */
        public a m5975h(int... iArr) {
            for (int i2 : iArr) {
                m5974fo(i2);
            }
            return this;
        }

        /* renamed from: a */
        public a m5973a(C1405m c1405m) {
            for (int i2 = 0; i2 < c1405m.size(); i2++) {
                m5974fo(c1405m.m5972fn(i2));
            }
            return this;
        }

        /* renamed from: oV */
        public C1405m m5977oV() {
            C1383a.checkState(!this.f5090ih);
            this.f5090ih = true;
            return new C1405m(this.acb);
        }
    }

    private C1405m(SparseBooleanArray sparseBooleanArray) {
        this.acb = sparseBooleanArray;
    }

    /* renamed from: X */
    public boolean m5970X(int i2) {
        return this.acb.get(i2);
    }

    /* renamed from: b */
    public boolean m5971b(int... iArr) {
        for (int i2 : iArr) {
            if (m5970X(i2)) {
                return true;
            }
        }
        return false;
    }

    public int size() {
        return this.acb.size();
    }

    /* renamed from: fn */
    public int m5972fn(int i2) {
        C1383a.m5794h(i2, 0, size());
        return this.acb.keyAt(i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1405m)) {
            return false;
        }
        C1405m c1405m = (C1405m) obj;
        if (C1392ai.acV < 24) {
            if (size() != c1405m.size()) {
                return false;
            }
            for (int i2 = 0; i2 < size(); i2++) {
                if (m5972fn(i2) != c1405m.m5972fn(i2)) {
                    return false;
                }
            }
            return true;
        }
        return this.acb.equals(c1405m.acb);
    }

    public int hashCode() {
        if (C1392ai.acV < 24) {
            int size = size();
            for (int i2 = 0; i2 < size(); i2++) {
                size = (size * 31) + m5972fn(i2);
            }
            return size;
        }
        return this.acb.hashCode();
    }
}
