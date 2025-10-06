package com.facebook.ads.redexgen.p284X;

import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.facebook.ads.redexgen.X.Oi */
/* loaded from: assets/audience_network.dex */
public final class C4789Oi {
    public static final Map<String, WeakReference<C4788Oh>> A00 = new HashMap();

    public static int A00() {
        return A00.size();
    }

    public static C4788Oh A01(C5371YA c5371ya, AbstractC5510aS abstractC5510aS, int i2, InterfaceC4786Of interfaceC4786Of) {
        C4788Oh c4788Oh = new C4788Oh(c5371ya, abstractC5510aS, c5371ya.A01().A09(), i2);
        c4788Oh.A0b(interfaceC4786Of);
        c4788Oh.A0X();
        A00.put(abstractC5510aS.A0R(), new WeakReference<>(c4788Oh));
        return c4788Oh;
    }

    public static C4788Oh A02(String str) {
        WeakReference<C4788Oh> weakReference = A00.get(str);
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public static void A03(AbstractC5510aS abstractC5510aS, C4788Oh c4788Oh) {
        A00.put(abstractC5510aS.A0R(), new WeakReference<>(c4788Oh));
    }

    public static void A04(String str) {
        A00.remove(str);
    }
}
