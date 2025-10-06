package com.bytedance.sdk.openadsdk.p221b.p225d.p227b;

import com.bytedance.sdk.component.utils.C2528l;
import org.json.JSONObject;

/* compiled from: LoadVideoStartModel.java */
/* renamed from: com.bytedance.sdk.openadsdk.b.d.b.k */
/* loaded from: classes2.dex */
public class C2722k implements InterfaceC2714c {

    /* renamed from: a */
    private final String f9626a;

    /* renamed from: b */
    private final long f9627b;

    public C2722k(String str, long j2) {
        this.f9626a = str;
        this.f9627b = j2;
    }

    @Override // com.bytedance.sdk.openadsdk.p221b.p225d.p227b.InterfaceC2714c
    /* renamed from: a */
    public void mo14313a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("preload_url", this.f9626a);
            jSONObject.put("preload_size", this.f9627b);
        } catch (Throwable th) {
            C2528l.m13490e("LoadVideoStartModel", th.getMessage());
        }
    }
}
