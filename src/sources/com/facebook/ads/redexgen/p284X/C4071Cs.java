package com.facebook.ads.redexgen.p284X;

import java.util.Collections;
import java.util.List;

/* renamed from: com.facebook.ads.redexgen.X.Cs */
/* loaded from: assets/audience_network.dex */
public final class C4071Cs {
    public final int A00;
    public final String A01;
    public final List<C4070Cr> A02;
    public final byte[] A03;

    public C4071Cs(int i2, String str, List<C4070Cr> list, byte[] bArr) {
        List<C4070Cr> unmodifiableList;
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
