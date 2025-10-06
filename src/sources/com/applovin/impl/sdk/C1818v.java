package com.applovin.impl.sdk;

import com.applovin.impl.sdk.C1787r;
import com.applovin.impl.sdk.p103c.C1708a;
import com.applovin.impl.sdk.p105e.C1724ab;
import com.applovin.impl.sdk.p105e.C1742q;
import java.util.concurrent.TimeUnit;

/* renamed from: com.applovin.impl.sdk.v */
/* loaded from: classes.dex */
public class C1818v {
    private static boolean aFh;

    /* renamed from: w */
    public static void m10010w(final C1760n c1760n) {
        Long l2 = (Long) c1760n.m9165a(C1708a.aKe);
        if (l2.longValue() <= 0) {
            return;
        }
        c1760n.m9106BO().m8930a(new C1724ab(c1760n, true, "submitIntegrationErrorReport", new Runnable() { // from class: com.applovin.impl.sdk.v$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                C1818v.m10011x(C1760n.this);
            }
        }), C1742q.b.MAIN, TimeUnit.SECONDS.toMillis(l2.longValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: x */
    public static /* synthetic */ void m10011x(C1760n c1760n) {
        if (aFh) {
            return;
        }
        c1760n.m9156Cs().m9558a(C1787r.a.INTEGRATION_ERROR, "no_ads_loaded", (String) null);
    }

    /* renamed from: Fg */
    public static void m10009Fg() {
        aFh = true;
    }
}
