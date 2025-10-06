package com.facebook.ads.redexgen.X;

import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* renamed from: com.facebook.ads.redexgen.X.bT, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C1348bT {
    public final Map<String, C1361bg> A00;
    public final Set<C1361bg> A01;

    public C1348bT() {
        this.A00 = new HashMap();
        this.A01 = new HashSet();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Collection<C1361bg> A00() {
        return this.A01;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Collection<C1361bg> A01() {
        return this.A00.values();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A04() {
        this.A00.clear();
        for (C1361bg c1361bg : this.A01) {
            this.A00.put(c1361bg.A04, c1361bg);
        }
        this.A01.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean A06(C1361bg c1361bg) {
        if (this.A01.add(c1361bg)) {
            this.A00.remove(c1361bg.A04);
            return true;
        }
        return false;
    }
}
