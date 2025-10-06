package com.bytedance.sdk.openadsdk.p221b.p225d.p227b;

import com.bytedance.sdk.component.utils.C2528l;
import org.json.JSONObject;

/* compiled from: FeedBreakModel.java */
/* renamed from: com.bytedance.sdk.openadsdk.b.d.b.d */
/* loaded from: classes2.dex */
public class C2715d implements InterfaceC2714c {

    /* renamed from: a */
    public long f9604a;

    /* renamed from: b */
    public long f9605b;

    /* renamed from: c */
    public int f9606c;

    /* renamed from: d */
    public int f9607d = 0;

    /* renamed from: a */
    public void m14317a(long j2) {
        this.f9604a = j2;
    }

    /* renamed from: b */
    public void m14319b(long j2) {
        this.f9605b = j2;
    }

    /* renamed from: a */
    public void m14316a(int i2) {
        this.f9606c = i2;
    }

    /* renamed from: b */
    public void m14318b(int i2) {
        this.f9607d = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.p221b.p225d.p227b.InterfaceC2714c
    /* renamed from: a */
    public void mo14313a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("total_duration", this.f9604a);
            jSONObject.put("buffers_time", this.f9605b);
            jSONObject.put("break_reason", this.f9606c);
            jSONObject.put("video_backup", this.f9607d);
        } catch (Throwable th) {
            C2528l.m13490e("FeedBreakModel", th.getMessage());
        }
    }
}
