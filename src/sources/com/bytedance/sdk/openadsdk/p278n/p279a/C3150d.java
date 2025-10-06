package com.bytedance.sdk.openadsdk.p278n.p279a;

import com.bytedance.sdk.component.p211g.AbstractRunnableC2513h;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.p246g.p249b.C2909c;
import com.bytedance.sdk.openadsdk.p221b.C2703c;
import com.bytedance.sdk.openadsdk.utils.C3162aa;
import com.bytedance.sdk.openadsdk.utils.C3164ac;
import org.json.JSONObject;

/* compiled from: PAGMRCEventManager.java */
/* renamed from: com.bytedance.sdk.openadsdk.n.a.d */
/* loaded from: classes2.dex */
public class C3150d {
    /* renamed from: a */
    public static void m18170a(final AbstractC2944q abstractC2944q, final C3147a c3147a, final int i2) {
        abstractC2944q.mo16275aA();
        C3162aa.m18258c(new AbstractRunnableC2513h("mrc_report") { // from class: com.bytedance.sdk.openadsdk.n.a.d.1
            @Override // java.lang.Runnable
            public void run() {
                if (abstractC2944q.mo16326az()) {
                    if (abstractC2944q.mo16337bd()) {
                        C2909c.m15757a(abstractC2944q.mo16244S(), new C2909c.b("show_urls", abstractC2944q));
                    } else {
                        C2703c.m14206a(abstractC2944q);
                    }
                }
                String m18276a = C3164ac.m18276a(abstractC2944q);
                JSONObject jSONObject = new JSONObject();
                C3147a c3147a2 = c3147a;
                if (c3147a2 != null) {
                    try {
                        jSONObject.put("root_view", C3147a.m18151a(c3147a2));
                        int i3 = i2;
                        if (i3 != -1) {
                            jSONObject.put("dynamic_show_type", i3);
                        }
                    } catch (Throwable unused) {
                    }
                }
                C2703c.m14240b(abstractC2944q, m18276a, "mrc_show", jSONObject);
            }
        });
    }
}
