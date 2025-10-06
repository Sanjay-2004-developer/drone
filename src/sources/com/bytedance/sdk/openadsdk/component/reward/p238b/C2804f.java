package com.bytedance.sdk.openadsdk.component.reward.p238b;

import com.bytedance.sdk.openadsdk.component.reward.p237a.C2784a;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.model.C2945r;
import com.bytedance.sdk.openadsdk.core.model.C2947t;

/* compiled from: RewardFullTypeFactory.java */
/* renamed from: com.bytedance.sdk.openadsdk.component.reward.b.f */
/* loaded from: classes2.dex */
public class C2804f {
    /* renamed from: a */
    public static AbstractC2800b m15105a(C2784a c2784a) {
        AbstractC2944q abstractC2944q = c2784a.f10094a;
        if ((abstractC2944q instanceof C2945r) && ((C2945r) abstractC2944q).m16455bw()) {
            return new C2803e(c2784a);
        }
        if (C2947t.m16469k(abstractC2944q)) {
            return new C2807i(c2784a);
        }
        if (C2805g.m15125c(abstractC2944q)) {
            return new C2805g(c2784a);
        }
        if (C2806h.m15135a(abstractC2944q)) {
            return new C2806h(c2784a);
        }
        if (C2807i.m15137a(abstractC2944q)) {
            return new C2807i(c2784a);
        }
        if (C2801c.m15095a(abstractC2944q)) {
            return new C2801c(c2784a);
        }
        return new C2802d(c2784a);
    }
}
