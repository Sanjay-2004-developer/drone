package com.facebook.ads.redexgen.p284X;

import android.view.View;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* renamed from: com.facebook.ads.redexgen.X.bZ */
/* loaded from: assets/audience_network.dex */
public final class C5572bZ {
    public final Map<View, C5579bg> A00 = new WeakHashMap();

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final synchronized C5579bg A00(View view) {
        C5579bg c5579bg = this.A00.get(view);
        if (c5579bg != null) {
            return c5579bg;
        }
        return C5579bg.A08;
    }

    public final synchronized void A01(View view) {
        this.A00.remove(view);
    }

    public final synchronized void A02(View view, C5579bg c5579bg) {
        this.A00.put(view, c5579bg);
    }

    public final synchronized void A03(Collection<View> result) {
        Iterator<View> it = this.A00.keySet().iterator();
        while (it.hasNext()) {
            result.add(it.next());
        }
    }
}
