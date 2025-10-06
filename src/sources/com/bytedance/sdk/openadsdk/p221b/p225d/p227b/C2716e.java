package com.bytedance.sdk.openadsdk.p221b.p225d.p227b;

import com.bytedance.sdk.component.utils.C2528l;
import org.json.JSONObject;

/* compiled from: FeedContinueModel.java */
/* renamed from: com.bytedance.sdk.openadsdk.b.d.b.e */
/* loaded from: classes2.dex */
public class C2716e implements InterfaceC2714c {

    /* renamed from: a */
    private long f9608a;

    /* renamed from: b */
    private long f9609b;

    /* renamed from: a */
    public void m14320a(long j2) {
        this.f9608a = j2;
    }

    /* renamed from: b */
    public void m14321b(long j2) {
        this.f9609b = j2;
    }

    @Override // com.bytedance.sdk.openadsdk.p221b.p225d.p227b.InterfaceC2714c
    /* renamed from: a */
    public void mo14313a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("buffers_time", this.f9608a);
            jSONObject.put("total_duration", this.f9609b);
        } catch (Throwable th) {
            C2528l.m13490e("FeedContinueModel", th.getMessage());
        }
    }
}
