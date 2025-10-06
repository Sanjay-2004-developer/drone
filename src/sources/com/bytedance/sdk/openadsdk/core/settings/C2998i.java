package com.bytedance.sdk.openadsdk.core.settings;

import com.bytedance.sdk.openadsdk.core.settings.InterfaceC2993d;
import org.json.JSONObject;

/* compiled from: MediationInitSettings.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.settings.i */
/* loaded from: classes2.dex */
public class C2998i extends AbstractC3003n {
    public C2998i() {
        super("tt_set_mediation.prop");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2993d
    /* renamed from: a */
    public void mo16821a(JSONObject jSONObject) {
        if (jSONObject.has("mediation_init_conf")) {
            InterfaceC2993d.a a2 = m16952a();
            a2.mo16829a("mediation_init_conf", jSONObject.optString("mediation_init_conf"));
            a2.mo16831a();
        }
    }
}
