package com.bytedance.sdk.openadsdk.component.reward;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.C2926l;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.model.C2928a;

/* compiled from: ChooseAdHelper.java */
/* renamed from: com.bytedance.sdk.openadsdk.component.reward.a */
/* loaded from: classes2.dex */
public class C2783a {
    /* renamed from: a */
    public static void m14714a(C2928a c2928a, int i2) {
        if (c2928a == null || c2928a.m15986c() == null || c2928a.m15986c().size() <= 0) {
            return;
        }
        if (i2 >= c2928a.m15986c().size()) {
            i2 = 0;
        }
        m14715a(c2928a.m15986c().get(i2), !TextUtils.isEmpty(C2809d.m15156a(C2985o.m16723a()).m15161a(r1)));
    }

    /* renamed from: a */
    public static void m14715a(final AbstractC2944q abstractC2944q, final boolean z) {
        C2926l.m15960b().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.1
            @Override // java.lang.Runnable
            public void run() {
                if (AbstractC2944q.this == null) {
                    return;
                }
                try {
                    Context m16723a = C2985o.m16723a();
                    AdSlot mo16222D = AbstractC2944q.this.mo16222D();
                    if (mo16222D != null) {
                        C2810e.m15171a(m16723a).m15185a(mo16222D.getCodeId());
                        if (z) {
                            C2810e.m15171a(m16723a).m15186b(mo16222D);
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        });
    }
}
