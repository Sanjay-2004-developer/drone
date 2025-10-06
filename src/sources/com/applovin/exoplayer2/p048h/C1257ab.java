package com.applovin.exoplayer2.p048h;

import android.util.SparseArray;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.InterfaceC1400h;

/* renamed from: com.applovin.exoplayer2.h.ab */
/* loaded from: classes.dex */
final class C1257ab<V> {

    /* renamed from: NC */
    private int f4118NC;

    /* renamed from: ND */
    private final SparseArray<V> f4119ND;

    /* renamed from: NE */
    private final InterfaceC1400h<V> f4120NE;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I */
    public static /* synthetic */ void m4917I(Object obj) {
    }

    public C1257ab() {
        this(new InterfaceC1400h() { // from class: com.applovin.exoplayer2.h.ab$$ExternalSyntheticLambda0
            @Override // com.applovin.exoplayer2.p063l.InterfaceC1400h
            public final void accept(Object obj) {
                C1257ab.m4917I(obj);
            }
        });
    }

    public C1257ab(InterfaceC1400h<V> interfaceC1400h) {
        this.f4119ND = new SparseArray<>();
        this.f4120NE = interfaceC1400h;
        this.f4118NC = -1;
    }

    public V get(int i2) {
        if (this.f4118NC == -1) {
            this.f4118NC = 0;
        }
        while (true) {
            int i3 = this.f4118NC;
            if (i3 <= 0 || i2 >= this.f4119ND.keyAt(i3)) {
                break;
            }
            this.f4118NC--;
        }
        while (this.f4118NC < this.f4119ND.size() - 1 && i2 >= this.f4119ND.keyAt(this.f4118NC + 1)) {
            this.f4118NC++;
        }
        return this.f4119ND.valueAt(this.f4118NC);
    }

    /* renamed from: b */
    public void m4918b(int i2, V v) {
        if (this.f4118NC == -1) {
            C1383a.checkState(this.f4119ND.size() == 0);
            this.f4118NC = 0;
        }
        if (this.f4119ND.size() > 0) {
            SparseArray<V> sparseArray = this.f4119ND;
            int keyAt = sparseArray.keyAt(sparseArray.size() - 1);
            C1383a.checkArgument(i2 >= keyAt);
            if (keyAt == i2) {
                InterfaceC1400h<V> interfaceC1400h = this.f4120NE;
                SparseArray<V> sparseArray2 = this.f4119ND;
                interfaceC1400h.accept(sparseArray2.valueAt(sparseArray2.size() - 1));
            }
        }
        this.f4119ND.append(i2, v);
    }

    /* renamed from: lK */
    public V m4921lK() {
        return this.f4119ND.valueAt(r0.size() - 1);
    }

    /* renamed from: dX */
    public void m4919dX(int i2) {
        int i3 = 0;
        while (i3 < this.f4119ND.size() - 1) {
            int i4 = i3 + 1;
            if (i2 < this.f4119ND.keyAt(i4)) {
                return;
            }
            this.f4120NE.accept(this.f4119ND.valueAt(i3));
            this.f4119ND.removeAt(i3);
            int i5 = this.f4118NC;
            if (i5 > 0) {
                this.f4118NC = i5 - 1;
            }
            i3 = i4;
        }
    }

    /* renamed from: dY */
    public void m4920dY(int i2) {
        for (int size = this.f4119ND.size() - 1; size >= 0 && i2 < this.f4119ND.keyAt(size); size--) {
            this.f4120NE.accept(this.f4119ND.valueAt(size));
            this.f4119ND.removeAt(size);
        }
        this.f4118NC = this.f4119ND.size() > 0 ? Math.min(this.f4118NC, this.f4119ND.size() - 1) : -1;
    }

    public void clear() {
        for (int i2 = 0; i2 < this.f4119ND.size(); i2++) {
            this.f4120NE.accept(this.f4119ND.valueAt(i2));
        }
        this.f4118NC = -1;
        this.f4119ND.clear();
    }

    public boolean isEmpty() {
        return this.f4119ND.size() == 0;
    }
}
