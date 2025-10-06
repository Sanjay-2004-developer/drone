package com.bytedance.sdk.openadsdk.core;

import com.bytedance.sdk.component.adexpress.p160a.p163c.C2145a;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.C2987q;
import com.bytedance.sdk.openadsdk.core.model.C2928a;
import com.bytedance.sdk.openadsdk.core.model.C2929b;
import com.bytedance.sdk.openadsdk.core.model.C2946s;
import com.bytedance.sdk.openadsdk.p221b.C2727e;
import java.util.List;
import org.json.JSONObject;

/* compiled from: NetApi.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.p */
/* loaded from: classes2.dex */
public interface InterfaceC2986p<T> {

    /* compiled from: NetApi.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.p$a */
    public interface a {
        /* renamed from: a */
        void mo14582a(int i2, String str);

        /* renamed from: a */
        void mo14583a(C2928a c2928a, C2929b c2929b);
    }

    /* compiled from: NetApi.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.p$b */
    public interface b {
        /* renamed from: a */
        void mo13902a(int i2, String str);

        /* renamed from: a */
        void mo13903a(C2987q.b bVar);
    }

    /* renamed from: a */
    C2145a mo16731a();

    /* renamed from: a */
    C2727e mo16732a(JSONObject jSONObject);

    /* renamed from: a */
    C2727e mo16733a(JSONObject jSONObject, String str, boolean z);

    /* renamed from: a */
    void mo16734a(AdSlot adSlot, C2946s c2946s, int i2, a aVar);

    /* renamed from: a */
    void mo16735a(String str);

    /* renamed from: a */
    void mo16736a(String str, List<FilterWord> list, String str2, String str3);

    /* renamed from: a */
    void mo16737a(JSONObject jSONObject, b bVar);

    /* renamed from: a */
    void mo16738a(JSONObject jSONObject, String str);
}
