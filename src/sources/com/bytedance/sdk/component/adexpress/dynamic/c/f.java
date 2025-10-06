package com.bytedance.sdk.component.adexpress.dynamic.c;

import com.bytedance.sdk.component.adexpress.b.m;
import com.bytedance.sdk.component.utils.l;
import org.json.JSONObject;

/* compiled from: DynamicNativeParser.java */
/* loaded from: classes2.dex */
public class f implements g {

    /* renamed from: a, reason: collision with root package name */
    private com.bytedance.sdk.component.adexpress.dynamic.d.b f2746a;

    @Override // com.bytedance.sdk.component.adexpress.dynamic.c.g
    public void a(com.bytedance.sdk.component.adexpress.dynamic.d.b bVar) {
        this.f2746a = bVar;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.c.g
    public void a(final m mVar) {
        if (mVar.l() == 1) {
            l.b("DynamicNativeParser", "parse on ui thread");
            b(mVar);
        } else {
            com.bytedance.sdk.component.g.f.c().execute(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.c.f.1
                @Override // java.lang.Runnable
                public void run() {
                    l.b("DynamicNativeParser", "parse on non ui thread");
                    f.this.b(mVar);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(m mVar) {
        try {
            JSONObject c2 = mVar.c();
            JSONObject jSONObject = new JSONObject(c2.optString("template_Plugin"));
            JSONObject optJSONObject = c2.optJSONObject("creative");
            com.bytedance.sdk.component.adexpress.dynamic.b.h a2 = new e(jSONObject, optJSONObject, c2.optJSONObject("AdSize"), new JSONObject(c2.optString("diff_template_Plugin"))).a(mVar.b(), mVar.j(), optJSONObject.optDouble("score_exact_i18n"), optJSONObject.optString("comment_num_i18n"), mVar);
            try {
                JSONObject jSONObject2 = new JSONObject(optJSONObject.optString("dynamic_creative"));
                a2.a(jSONObject2.optString("color"));
                a2.a(jSONObject2.optJSONArray("material_center"));
            } catch (Throwable unused) {
            }
            this.f2746a.a(a2);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
