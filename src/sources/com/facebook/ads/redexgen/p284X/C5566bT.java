package com.facebook.ads.redexgen.p284X;

import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* renamed from: com.facebook.ads.redexgen.X.bT */
/* loaded from: assets/audience_network.dex */
public class C5566bT {
    public final Map<String, C5579bg> A00;
    public final Set<C5579bg> A01;

    public C5566bT() {
        this.A00 = new HashMap();
        this.A01 = new HashSet();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Collection<C5579bg> A00() {
        return this.A01;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Collection<C5579bg> A01() {
        return this.A00.values();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A04() {
        this.A00.clear();
        for (C5579bg c5579bg : this.A01) {
            this.A00.put(c5579bg.A04, c5579bg);
        }
        this.A01.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean A06(C5579bg c5579bg) {
        if (this.A01.add(c5579bg)) {
            this.A00.remove(c5579bg.A04);
            return true;
        }
        return false;
    }
}
