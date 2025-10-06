package com.bytedance.sdk.openadsdk.p221b.p225d.p227b;

import com.bytedance.sdk.component.utils.C2528l;
import org.json.JSONObject;

/* compiled from: FeedPlayModel.java */
/* renamed from: com.bytedance.sdk.openadsdk.b.d.b.h */
/* loaded from: classes2.dex */
public class C2719h implements InterfaceC2714c {

    /* renamed from: a */
    private long f9615a;

    /* renamed from: b */
    private long f9616b;

    /* renamed from: c */
    private int f9617c;

    /* renamed from: a */
    public void m14328a(long j2) {
        this.f9615a = j2;
    }

    /* renamed from: b */
    public void m14329b(long j2) {
        this.f9616b = j2;
    }

    /* renamed from: a */
    public void m14327a(int i2) {
        this.f9617c = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.p221b.p225d.p227b.InterfaceC2714c
    /* renamed from: a */
    public void mo14313a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("video_start_duration", this.f9615a);
            jSONObject.put("video_cache_size", this.f9616b);
            jSONObject.put("is_auto_play", this.f9617c);
        } catch (Throwable th) {
            C2528l.m13490e("FeedPlayModel", th.getMessage());
        }
    }
}
