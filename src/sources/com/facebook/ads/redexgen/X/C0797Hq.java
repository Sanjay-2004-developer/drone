package com.facebook.ads.redexgen.X;

import java.util.Comparator;

/* renamed from: com.facebook.ads.redexgen.X.Hq, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C0797Hq implements Comparator<C0798Hr> {
    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.util.Comparator
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final int compare(C0798Hr c0798Hr, C0798Hr c0798Hr2) {
        if (c0798Hr.A00 < c0798Hr2.A00) {
            return -1;
        }
        return c0798Hr2.A00 < c0798Hr.A00 ? 1 : 0;
    }
}
