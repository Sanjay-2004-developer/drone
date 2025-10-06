package com.bytedance.sdk.openadsdk.p221b.p222a;

import com.bytedance.sdk.component.p189e.p190a.C2443b;
import com.bytedance.sdk.component.p189e.p190a.p200d.p201a.C2460a;
import com.bytedance.sdk.component.p211g.AbstractRunnableC2513h;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.multipro.C3136b;
import com.bytedance.sdk.openadsdk.p264j.InterfaceC3091a;
import com.bytedance.sdk.openadsdk.p264j.p265a.InterfaceC3092a;
import com.bytedance.sdk.openadsdk.p264j.p267c.InterfaceC3097a;
import com.bytedance.sdk.openadsdk.utils.C3162aa;
import com.bytedance.sdk.openadsdk.utils.C3183r;

/* compiled from: StatsLogAdLogImpl.java */
/* renamed from: com.bytedance.sdk.openadsdk.b.a.l */
/* loaded from: classes2.dex */
class C2698l implements InterfaceC3097a {

    /* renamed from: a */
    public static final C2698l f9496a = new C2698l();

    @Override // com.bytedance.sdk.openadsdk.p264j.p267c.InterfaceC3097a
    /* renamed from: a */
    public void mo14194a() {
    }

    private C2698l() {
    }

    @Override // com.bytedance.sdk.openadsdk.p264j.p267c.InterfaceC3097a
    /* renamed from: a */
    public void mo14195a(InterfaceC3091a interfaceC3091a) {
        mo14196a(interfaceC3091a, false);
    }

    @Override // com.bytedance.sdk.openadsdk.p264j.p267c.InterfaceC3097a
    /* renamed from: a */
    public void mo14196a(final InterfaceC3091a interfaceC3091a, final boolean z) {
        m14193a(new AbstractRunnableC2513h("uploadLogEvent") { // from class: com.bytedance.sdk.openadsdk.b.a.l.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    InterfaceC3092a logStats = interfaceC3091a.getLogStats();
                    if (logStats == null) {
                        return;
                    }
                    C2460a c2460a = new C2460a(C3183r.m18451a(), logStats.mo17750a());
                    c2460a.m13091c((byte) 0);
                    c2460a.mo13078b(z ? (byte) 2 : (byte) 3);
                    c2460a.mo13072a((byte) 1);
                    if (C2443b.m12861b()) {
                        C2690d.m14168a(C2985o.m16723a(), C3136b.m18071c());
                    }
                    C2443b.m12856a(c2460a);
                } catch (Throwable unused) {
                }
            }
        });
    }

    /* renamed from: a */
    private void m14193a(AbstractRunnableC2513h abstractRunnableC2513h) {
        if (abstractRunnableC2513h == null) {
            return;
        }
        if (!C3162aa.m18263f()) {
            C3162aa.m18256b(abstractRunnableC2513h, 5);
        } else {
            abstractRunnableC2513h.run();
        }
    }
}
