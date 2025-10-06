package com.facebook.ads.redexgen.X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* renamed from: com.facebook.ads.redexgen.X.Fx, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C0754Fx implements InterfaceC1356bb {
    public final /* synthetic */ C1355ba A00;

    public C0754Fx(C1355ba c1355ba) {
        this.A00 = c1355ba;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1356bb
    public final void ACr() {
        LinkedHashMap linkedHashMap;
        LinkedHashMap linkedHashMap2;
        ArrayList arrayList;
        LinkedHashMap linkedHashMap3;
        LinkedHashMap linkedHashMap4;
        InterfaceC1356bb interfaceC1356bb;
        InterfaceC1356bb interfaceC1356bb2;
        linkedHashMap = this.A00.A06;
        synchronized (linkedHashMap) {
            linkedHashMap2 = this.A00.A06;
            arrayList = new ArrayList(linkedHashMap2.size());
            linkedHashMap3 = this.A00.A06;
            for (Runnable runnable : linkedHashMap3.values()) {
                if (runnable != null) {
                    arrayList.add(runnable);
                }
            }
            linkedHashMap4 = this.A00.A06;
            linkedHashMap4.clear();
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        interfaceC1356bb = this.A00.A01;
        if (interfaceC1356bb == null) {
            return;
        }
        interfaceC1356bb2 = this.A00.A01;
        interfaceC1356bb2.ACr();
    }
}
