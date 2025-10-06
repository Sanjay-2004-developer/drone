package com.bytedance.sdk.openadsdk.p221b.p225d.p227b;

import com.bytedance.sdk.component.utils.C2528l;
import org.json.JSONObject;

/* compiled from: LoadVideoCancelModel.java */
/* renamed from: com.bytedance.sdk.openadsdk.b.d.b.i */
/* loaded from: classes2.dex */
public class C2720i implements InterfaceC2714c {

    /* renamed from: a */
    private final String f9618a;

    /* renamed from: b */
    private final long f9619b;

    public C2720i(String str, long j2) {
        this.f9618a = str;
        this.f9619b = j2;
    }

    @Override // com.bytedance.sdk.openadsdk.p221b.p225d.p227b.InterfaceC2714c
    /* renamed from: a */
    public void mo14313a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("preload_url", this.f9618a);
            jSONObject.put("preload_size", this.f9619b);
        } catch (Throwable th) {
            C2528l.m13490e("LoadVideoCancelModel", th.getMessage());
        }
    }
}
