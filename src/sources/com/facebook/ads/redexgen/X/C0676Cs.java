package com.facebook.ads.redexgen.X;

import java.util.Collections;
import java.util.List;

/* renamed from: com.facebook.ads.redexgen.X.Cs, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0676Cs {
    public final int A00;
    public final String A01;
    public final List<C0675Cr> A02;
    public final byte[] A03;

    public C0676Cs(int i2, String str, List<C0675Cr> list, byte[] bArr) {
        List<C0675Cr> unmodifiableList;
        this.A00 = i2;
        this.A01 = str;
        if (list == null) {
            unmodifiableList = Collections.emptyList();
        } else {
            unmodifiableList = Collections.unmodifiableList(list);
        }
        this.A02 = unmodifiableList;
        this.A03 = bArr;
    }
}
