package com.bytedance.sdk.component.adexpress.dynamic.p170c;

import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2206h;
import com.bytedance.sdk.component.adexpress.dynamic.p171d.InterfaceC2221b;
import com.bytedance.sdk.component.adexpress.p164b.C2161m;
import com.bytedance.sdk.component.p211g.C2511f;
import com.bytedance.sdk.component.utils.C2528l;
import org.json.JSONObject;

/* compiled from: DynamicNativeParser.java */
/* renamed from: com.bytedance.sdk.component.adexpress.dynamic.c.f */
/* loaded from: classes2.dex */
public class C2214f implements InterfaceC2215g {

    /* renamed from: a */
    private InterfaceC2221b f7368a;

    @Override // com.bytedance.sdk.component.adexpress.dynamic.p170c.InterfaceC2215g
    /* renamed from: a */
    public void mo12025a(InterfaceC2221b interfaceC2221b) {
        this.f7368a = interfaceC2221b;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.p170c.InterfaceC2215g
    /* renamed from: a */
    public void mo12024a(final C2161m c2161m) {
        if (c2161m.m11464l() == 1) {
            C2528l.m13477b("DynamicNativeParser", "parse on ui thread");
            m12023b(c2161m);
        } else {
            C2511f.m13403c().execute(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.c.f.1
                @Override // java.lang.Runnable
                public void run() {
                    C2528l.m13477b("DynamicNativeParser", "parse on non ui thread");
                    C2214f.this.m12023b(c2161m);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m12023b(C2161m c2161m) {
        try {
            JSONObject m11455c = c2161m.m11455c();
            JSONObject jSONObject = new JSONObject(m11455c.optString("template_Plugin"));
            JSONObject optJSONObject = m11455c.optJSONObject("creative");
            C2206h m12018a = new C2213e(jSONObject, optJSONObject, m11455c.optJSONObject("AdSize"), new JSONObject(m11455c.optString("diff_template_Plugin"))).m12018a(c2161m.m11454b(), c2161m.m11462j(), optJSONObject.optDouble("score_exact_i18n"), optJSONObject.optString("comment_num_i18n"), c2161m);
            try {
                JSONObject jSONObject2 = new JSONObject(optJSONObject.optString("dynamic_creative"));
                m12018a.m11943a(jSONObject2.optString("color"));
                m12018a.m11945a(jSONObject2.optJSONArray("material_center"));
            } catch (Throwable unused) {
            }
            this.f7368a.mo11630a(m12018a);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
