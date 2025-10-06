package com.bytedance.sdk.openadsdk.b.d.b;

import org.json.JSONObject;

/* compiled from: PlayErrorModel.java */
/* loaded from: classes2.dex */
public class n implements c {

    /* renamed from: a, reason: collision with root package name */
    private long f4810a;

    /* renamed from: b, reason: collision with root package name */
    private long f4811b;

    /* renamed from: c, reason: collision with root package name */
    private final int f4812c;

    /* renamed from: d, reason: collision with root package name */
    private final int f4813d;

    /* renamed from: e, reason: collision with root package name */
    private final String f4814e;

    public n(com.bykv.vk.openvk.component.video.api.c.a aVar) {
        this.f4812c = aVar.a();
        this.f4813d = aVar.b();
        this.f4814e = aVar.c();
    }

    public void a(long j2) {
        this.f4810a = j2;
    }

    public void b(long j2) {
        this.f4811b = j2;
    }

    @Override // com.bytedance.sdk.openadsdk.b.d.b.c
    public void a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("buffers_time", this.f4810a);
            jSONObject.put("total_duration", this.f4811b);
            jSONObject.put("error_code", this.f4812c);
            jSONObject.put("extra_error_code", this.f4813d);
            jSONObject.put("error_message", this.f4814e);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.l.e("PlayErrorModel", th.getMessage());
        }
    }
}
