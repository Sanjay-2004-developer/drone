package com.facebook.ads.redexgen.p284X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* renamed from: com.facebook.ads.redexgen.X.Fx */
/* loaded from: assets/audience_network.dex */
public class C4255Fx implements InterfaceC5574bb {
    public final /* synthetic */ C5573ba A00;

    public C4255Fx(C5573ba c5573ba) {
        this.A00 = c5573ba;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC5574bb
    public final void ACr() {
        LinkedHashMap linkedHashMap;
        LinkedHashMap linkedHashMap2;
        ArrayList arrayList;
        LinkedHashMap linkedHashMap3;
        LinkedHashMap linkedHashMap4;
        InterfaceC5574bb interfaceC5574bb;
        InterfaceC5574bb interfaceC5574bb2;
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
        interfaceC5574bb = this.A00.A01;
        if (interfaceC5574bb == null) {
            return;
        }
        interfaceC5574bb2 = this.A00.A01;
        interfaceC5574bb2.ACr();
    }
}
