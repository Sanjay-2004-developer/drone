package com.bytedance.sdk.openadsdk.p221b.p225d.p227b;

import com.bytedance.sdk.component.utils.C2528l;
import org.json.JSONObject;

/* compiled from: LoadVideoSuccessModel.java */
/* renamed from: com.bytedance.sdk.openadsdk.b.d.b.l */
/* loaded from: classes2.dex */
public class C2723l implements InterfaceC2714c {

    /* renamed from: a */
    private String f9628a;

    /* renamed from: b */
    private long f9629b;

    /* renamed from: c */
    private long f9630c;

    /* renamed from: d */
    private long f9631d;

    /* renamed from: a */
    public void m14337a(String str) {
        this.f9628a = str;
    }

    /* renamed from: a */
    public void m14336a(long j2) {
        this.f9629b = j2;
    }

    /* renamed from: b */
    public void m14338b(long j2) {
        this.f9630c = j2;
    }

    /* renamed from: c */
    public void m14339c(long j2) {
        this.f9631d = j2;
    }

    @Override // com.bytedance.sdk.openadsdk.p221b.p225d.p227b.InterfaceC2714c
    /* renamed from: a */
    public void mo14313a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("preload_url", this.f9628a);
            jSONObject.put("preload_size", this.f9629b);
            jSONObject.put("load_time", this.f9630c);
            jSONObject.put("local_cache", this.f9631d);
        } catch (Throwable th) {
            C2528l.m13490e("LoadVideoSuccessModel", th.getMessage());
        }
    }
}
