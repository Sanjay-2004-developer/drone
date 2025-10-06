package com.facebook.ads.redexgen.p284X;

import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: com.facebook.ads.redexgen.X.K0 */
/* loaded from: assets/audience_network.dex */
public final class C4499K0 {
    public static final Set<Object> A00 = Collections.newSetFromMap(new WeakHashMap());
    public static final AtomicBoolean A01 = new AtomicBoolean(true);
    public static final AtomicReference<InterfaceC4497Jy> A02 = new AtomicReference<>();

    public static void A00(Throwable th, Object obj) throws Throwable {
        if (A01.get()) {
            A00.add(obj);
            C4514KF.A00().A9E(3306, th);
            InterfaceC4497Jy contextRepairHelper = A02.get();
            if (contextRepairHelper != null) {
                contextRepairHelper.AEc(th, obj);
                return;
            }
            return;
        }
        throw th;
    }

    public static void A01(boolean z, InterfaceC4497Jy interfaceC4497Jy) {
        A01.set(z);
        A02.set(interfaceC4497Jy);
    }

    public static boolean A02(Object obj) {
        return A00.contains(obj);
    }
}
