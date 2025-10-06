package com.bytedance.sdk.openadsdk.p221b.p225d.p227b;

import com.bytedance.sdk.component.utils.C2528l;
import org.json.JSONObject;

/* compiled from: EndcardSkipModel.java */
/* renamed from: com.bytedance.sdk.openadsdk.b.d.b.b */
/* loaded from: classes2.dex */
public class C2713b implements InterfaceC2714c {

    /* renamed from: a */
    private long f9600a;

    /* renamed from: b */
    private long f9601b;

    /* renamed from: c */
    private int f9602c;

    /* renamed from: d */
    private int f9603d;

    /* renamed from: a */
    public void m14312a(long j2) {
        this.f9600a = j2;
    }

    /* renamed from: b */
    public void m14315b(long j2) {
        this.f9601b = j2;
    }

    /* renamed from: a */
    public void m14311a(int i2) {
        this.f9602c = i2;
    }

    /* renamed from: b */
    public void m14314b(int i2) {
        this.f9603d = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.p221b.p225d.p227b.InterfaceC2714c
    /* renamed from: a */
    public void mo14313a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("buffers_time", this.f9600a);
            jSONObject.put("total_duration", this.f9601b);
            jSONObject.put("vbtt_skip_type", this.f9602c);
            jSONObject.put("skip_reason", this.f9603d);
        } catch (Throwable th) {
            C2528l.m13490e("EndcardSkipModel", th.getMessage());
        }
    }
}
