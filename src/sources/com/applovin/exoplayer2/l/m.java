package com.applovin.exoplayer2.l;

import android.util.SparseBooleanArray;

/* loaded from: classes.dex */
public final class m {
    private final SparseBooleanArray acb;

    public static final class a {
        private final SparseBooleanArray acb = new SparseBooleanArray();
        private boolean ih;

        public a fo(int i2) {
            com.applovin.exoplayer2.l.a.checkState(!this.ih);
            this.acb.append(i2, true);
            return this;
        }

        public a o(int i2, boolean z) {
            return z ? fo(i2) : this;
        }

        public a h(int... iArr) {
            for (int i2 : iArr) {
                fo(i2);
            }
            return this;
        }

        public a a(m mVar) {
            for (int i2 = 0; i2 < mVar.size(); i2++) {
                fo(mVar.fn(i2));
            }
            return this;
        }

        public m oV() {
            com.applovin.exoplayer2.l.a.checkState(!this.ih);
            this.ih = true;
            return new m(this.acb);
        }
    }

    private m(SparseBooleanArray sparseBooleanArray) {
        this.acb = sparseBooleanArray;
    }

    public boolean X(int i2) {
        return this.acb.get(i2);
    }

    public boolean b(int... iArr) {
        for (int i2 : iArr) {
            if (X(i2)) {
                return true;
            }
        }
        return false;
    }

    public int size() {
        return this.acb.size();
    }

    public int fn(int i2) {
        com.applovin.exoplayer2.l.a.h(i2, 0, size());
        return this.acb.keyAt(i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        if (ai.acV < 24) {
            if (size() != mVar.size()) {
                return false;
            }
            for (int i2 = 0; i2 < size(); i2++) {
                if (fn(i2) != mVar.fn(i2)) {
                    return false;
                }
            }
            return true;
        }
        return this.acb.equals(mVar.acb);
    }

    public int hashCode() {
        if (ai.acV < 24) {
            int size = size();
            for (int i2 = 0; i2 < size(); i2++) {
                size = (size * 31) + fn(i2);
            }
            return size;
        }
        return this.acb.hashCode();
    }
}
