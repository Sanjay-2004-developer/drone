package com.facebook.ads.redexgen.p284X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.facebook.ads.redexgen.X.G1 */
/* loaded from: assets/audience_network.dex */
public class C4259G1 implements InterfaceC5583bk {
    public final List<InterfaceC5584bl> A00 = new ArrayList();

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC5583bk
    public final InterfaceC5584bl A5m(int i2) {
        return this.A00.get(i2);
    }

    @Override // java.lang.Iterable
    public final Iterator<InterfaceC5584bl> iterator() {
        return this.A00.iterator();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC5583bk
    public final int size() {
        return this.A00.size();
    }
}
