package com.facebook.ads.redexgen.X;

import android.util.SparseArray;

/* renamed from: com.facebook.ads.redexgen.X.Fm, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0743Fm {
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final int A07;
    public final int A08;
    public final SparseArray<C0744Fn> A09;
    public final boolean A0A;

    public C0743Fm(int i2, boolean z, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, SparseArray<C0744Fn> sparseArray) {
        this.A03 = i2;
        this.A0A = z;
        this.A08 = i3;
        this.A02 = i4;
        this.A04 = i5;
        this.A01 = i6;
        this.A00 = i7;
        this.A07 = i8;
        this.A06 = i9;
        this.A05 = i10;
        this.A09 = sparseArray;
    }

    public final void A00(C0743Fm c0743Fm) {
        if (c0743Fm == null) {
            return;
        }
        SparseArray<C0744Fn> sparseArray = c0743Fm.A09;
        for (int i2 = 0; i2 < sparseArray.size(); i2++) {
            SparseArray<C0744Fn> sparseArray2 = this.A09;
            int i3 = sparseArray.keyAt(i2);
            sparseArray2.put(i3, sparseArray.valueAt(i2));
        }
    }
}
