package com.bytedance.sdk.openadsdk.p221b.p225d.p227b;

import com.bytedance.sdk.component.utils.C2528l;
import org.json.JSONObject;

/* compiled from: PlayBufferModel.java */
/* renamed from: com.bytedance.sdk.openadsdk.b.d.b.m */
/* loaded from: classes2.dex */
public class C2724m implements InterfaceC2714c {

    /* renamed from: a */
    public long f9632a;

    /* renamed from: b */
    public int f9633b;

    /* renamed from: c */
    public long f9634c;

    /* renamed from: a */
    public void m14341a(long j2) {
        this.f9632a = j2;
    }

    /* renamed from: a */
    public void m14340a(int i2) {
        this.f9633b = i2;
    }

    /* renamed from: b */
    public void m14342b(long j2) {
        this.f9634c = j2;
    }

    @Override // com.bytedance.sdk.openadsdk.p221b.p225d.p227b.InterfaceC2714c
    /* renamed from: a */
    public void mo14313a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("buffers_time", this.f9632a);
            jSONObject.put("buffers_count", this.f9633b);
            jSONObject.put("total_duration", this.f9634c);
        } catch (Throwable th) {
            C2528l.m13490e("PlayBufferModel", th.getMessage());
        }
    }
}
