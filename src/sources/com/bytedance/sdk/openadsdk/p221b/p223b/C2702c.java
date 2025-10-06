package com.bytedance.sdk.openadsdk.p221b.p223b;

import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: EventStartListenerWrapper.java */
/* renamed from: com.bytedance.sdk.openadsdk.b.b.c */
/* loaded from: classes2.dex */
public class C2702c implements InterfaceC2701b {

    /* renamed from: a */
    InterfaceC2701b f9504a;

    @Override // com.bytedance.sdk.openadsdk.p221b.p223b.InterfaceC2701b
    /* renamed from: a */
    public void mo14198a(JSONObject jSONObject, long j2) throws JSONException {
        InterfaceC2701b interfaceC2701b = this.f9504a;
        if (interfaceC2701b != null) {
            interfaceC2701b.mo14198a(jSONObject, j2);
        }
        if (j2 <= 0) {
            j2 = System.currentTimeMillis();
        }
        jSONObject.put("event_ts", j2);
    }
}
