package com.applovin.exoplayer2.h;

import android.util.SparseArray;

/* loaded from: classes.dex */
final class ab<V> {
    private int NC;
    private final SparseArray<V> ND;
    private final com.applovin.exoplayer2.l.h<V> NE;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void I(Object obj) {
    }

    public ab() {
        this(new com.applovin.exoplayer2.l.h() { // from class: com.applovin.exoplayer2.h.ab$$ExternalSyntheticLambda0
            @Override // com.applovin.exoplayer2.l.h
            public final void accept(Object obj) {
                ab.I(obj);
            }
        });
    }

    public ab(com.applovin.exoplayer2.l.h<V> hVar) {
        this.ND = new SparseArray<>();
        this.NE = hVar;
        this.NC = -1;
    }

    public V get(int i2) {
        if (this.NC == -1) {
            this.NC = 0;
        }
        while (true) {
            int i3 = this.NC;
            if (i3 <= 0 || i2 >= this.ND.keyAt(i3)) {
                break;
            }
            this.NC--;
        }
        while (this.NC < this.ND.size() - 1 && i2 >= this.ND.keyAt(this.NC + 1)) {
            this.NC++;
        }
        return this.ND.valueAt(this.NC);
    }

    public void b(int i2, V v) {
        if (this.NC == -1) {
            com.applovin.exoplayer2.l.a.checkState(this.ND.size() == 0);
            this.NC = 0;
        }
        if (this.ND.size() > 0) {
            SparseArray<V> sparseArray = this.ND;
            int keyAt = sparseArray.keyAt(sparseArray.size() - 1);
            com.applovin.exoplayer2.l.a.checkArgument(i2 >= keyAt);
            if (keyAt == i2) {
                com.applovin.exoplayer2.l.h<V> hVar = this.NE;
                SparseArray<V> sparseArray2 = this.ND;
                hVar.accept(sparseArray2.valueAt(sparseArray2.size() - 1));
            }
        }
        this.ND.append(i2, v);
    }

    public V lK() {
        return this.ND.valueAt(r0.size() - 1);
    }

    public void dX(int i2) {
        int i3 = 0;
        while (i3 < this.ND.size() - 1) {
            int i4 = i3 + 1;
            if (i2 < this.ND.keyAt(i4)) {
                return;
            }
            this.NE.accept(this.ND.valueAt(i3));
            this.ND.removeAt(i3);
            int i5 = this.NC;
            if (i5 > 0) {
                this.NC = i5 - 1;
            }
            i3 = i4;
        }
    }

    public void dY(int i2) {
        for (int size = this.ND.size() - 1; size >= 0 && i2 < this.ND.keyAt(size); size--) {
            this.NE.accept(this.ND.valueAt(size));
            this.ND.removeAt(size);
        }
        this.NC = this.ND.size() > 0 ? Math.min(this.NC, this.ND.size() - 1) : -1;
    }

    public void clear() {
        for (int i2 = 0; i2 < this.ND.size(); i2++) {
            this.NE.accept(this.ND.valueAt(i2));
        }
        this.NC = -1;
        this.ND.clear();
    }

    public boolean isEmpty() {
        return this.ND.size() == 0;
    }
}
