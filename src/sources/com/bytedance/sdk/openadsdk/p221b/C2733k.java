package com.bytedance.sdk.openadsdk.p221b;

import com.bytedance.sdk.component.utils.C2524h;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.utils.C3178m;

/* compiled from: LastShowAdManager.java */
/* renamed from: com.bytedance.sdk.openadsdk.b.k */
/* loaded from: classes2.dex */
public class C2733k {
    /* renamed from: a */
    public static void m14418a(final AbstractC2944q abstractC2944q, final String str) {
        if (abstractC2944q != null) {
            C2524h.m13459a().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.b.k.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        C3178m.m18436a(AbstractC2944q.this.mo16315ao().toString(), str);
                    } catch (Throwable unused) {
                    }
                }
            });
        }
    }
}
