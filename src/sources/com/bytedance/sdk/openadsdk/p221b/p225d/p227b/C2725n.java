package com.bytedance.sdk.openadsdk.p221b.p225d.p227b;

import com.bykv.p106vk.openvk.component.video.api.p123c.C1925a;
import com.bytedance.sdk.component.utils.C2528l;
import org.json.JSONObject;

/* compiled from: PlayErrorModel.java */
/* renamed from: com.bytedance.sdk.openadsdk.b.d.b.n */
/* loaded from: classes2.dex */
public class C2725n implements InterfaceC2714c {

    /* renamed from: a */
    private long f9635a;

    /* renamed from: b */
    private long f9636b;

    /* renamed from: c */
    private final int f9637c;

    /* renamed from: d */
    private final int f9638d;

    /* renamed from: e */
    private final String f9639e;

    public C2725n(C1925a c1925a) {
        this.f9637c = c1925a.m10533a();
        this.f9638d = c1925a.m10535b();
        this.f9639e = c1925a.m10536c();
    }

    /* renamed from: a */
    public void m14343a(long j2) {
        this.f9635a = j2;
    }

    /* renamed from: b */
    public void m14344b(long j2) {
        this.f9636b = j2;
    }

    @Override // com.bytedance.sdk.openadsdk.p221b.p225d.p227b.InterfaceC2714c
    /* renamed from: a */
    public void mo14313a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("buffers_time", this.f9635a);
            jSONObject.put("total_duration", this.f9636b);
            jSONObject.put("error_code", this.f9637c);
            jSONObject.put("extra_error_code", this.f9638d);
            jSONObject.put("error_message", this.f9639e);
        } catch (Throwable th) {
            C2528l.m13490e("PlayErrorModel", th.getMessage());
        }
    }
}
