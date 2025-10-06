package com.facebook.ads.redexgen.X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: assets/audience_network.dex */
public class G1 implements InterfaceC1365bk {
    public final List<InterfaceC1366bl> A00 = new ArrayList();

    @Override // com.facebook.ads.redexgen.X.InterfaceC1365bk
    public final InterfaceC1366bl A5m(int i2) {
        return this.A00.get(i2);
    }

    @Override // java.lang.Iterable
    public final Iterator<InterfaceC1366bl> iterator() {
        return this.A00.iterator();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1365bk
    public final int size() {
        return this.A00.size();
    }
}
