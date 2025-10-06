package com.bytedance.sdk.openadsdk.p264j.p266b;

import com.bytedance.sdk.component.p211g.InterfaceC2508c;
import com.bytedance.sdk.component.p211g.p213b.C2507a;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.p264j.C3095b;
import com.bytedance.sdk.openadsdk.p264j.InterfaceC3091a;
import com.bytedance.sdk.openadsdk.p264j.p265a.C3093b;
import com.bytedance.sdk.openadsdk.p264j.p265a.InterfaceC3092a;

/* compiled from: ReportThreadLogServiceImp.java */
/* renamed from: com.bytedance.sdk.openadsdk.j.b.a */
/* loaded from: classes2.dex */
public class C3096a implements InterfaceC2508c {
    @Override // com.bytedance.sdk.component.p211g.InterfaceC2508c
    /* renamed from: a */
    public void mo13385a(final C2507a c2507a) {
        C3095b.m17787a();
        C3095b.m17790a("stats_sdk_thread_num", false, new InterfaceC3091a() { // from class: com.bytedance.sdk.openadsdk.j.b.a.1
            @Override // com.bytedance.sdk.openadsdk.p264j.InterfaceC3091a
            public InterfaceC3092a getLogStats() throws Exception {
                C2507a c2507a2;
                if (!C2985o.m16727d().mo16855W() || (c2507a2 = c2507a) == null || c2507a2.m13384a() == null) {
                    return null;
                }
                return C3093b.m17751b().m17755a("stats_sdk_thread_num").m17757b(c2507a.m13384a().toString());
            }
        });
    }
}
