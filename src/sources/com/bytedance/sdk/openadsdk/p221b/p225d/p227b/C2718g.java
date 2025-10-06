package com.bytedance.sdk.openadsdk.p221b.p225d.p227b;

import com.bytedance.sdk.component.utils.C2528l;
import org.json.JSONObject;

/* compiled from: FeedPauseModel.java */
/* renamed from: com.bytedance.sdk.openadsdk.b.d.b.g */
/* loaded from: classes2.dex */
public class C2718g implements InterfaceC2714c {

    /* renamed from: a */
    private long f9613a;

    /* renamed from: b */
    private long f9614b;

    /* renamed from: a */
    public void m14325a(long j2) {
        this.f9613a = j2;
    }

    /* renamed from: b */
    public void m14326b(long j2) {
        this.f9614b = j2;
    }

    @Override // com.bytedance.sdk.openadsdk.p221b.p225d.p227b.InterfaceC2714c
    /* renamed from: a */
    public void mo14313a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("buffers_time", this.f9613a);
            jSONObject.put("total_duration", this.f9614b);
        } catch (Throwable th) {
            C2528l.m13490e("FeedPauseModel", th.getMessage());
        }
    }
}
