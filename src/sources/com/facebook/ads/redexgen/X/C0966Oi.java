package com.facebook.ads.redexgen.X;

import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.facebook.ads.redexgen.X.Oi, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0966Oi {
    public static final Map<String, WeakReference<C0965Oh>> A00 = new HashMap();

    public static int A00() {
        return A00.size();
    }

    public static C0965Oh A01(YA ya, AbstractC1292aS abstractC1292aS, int i2, InterfaceC0963Of interfaceC0963Of) {
        C0965Oh c0965Oh = new C0965Oh(ya, abstractC1292aS, ya.A01().A09(), i2);
        c0965Oh.A0b(interfaceC0963Of);
        c0965Oh.A0X();
        A00.put(abstractC1292aS.A0R(), new WeakReference<>(c0965Oh));
        return c0965Oh;
    }

    public static C0965Oh A02(String str) {
        WeakReference<C0965Oh> weakReference = A00.get(str);
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public static void A03(AbstractC1292aS abstractC1292aS, C0965Oh c0965Oh) {
        A00.put(abstractC1292aS.A0R(), new WeakReference<>(c0965Oh));
    }

    public static void A04(String str) {
        A00.remove(str);
    }
}
