package com.bytedance.sdk.openadsdk.p260g;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.core.C2887d;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.model.C2930c;
import com.bytedance.sdk.openadsdk.core.video.p254c.InterfaceC3015b;
import com.bytedance.sdk.openadsdk.utils.C3164ac;
import com.com.bytedance.overseas.sdk.p280a.C3195d;
import com.com.bytedance.overseas.sdk.p280a.InterfaceC3194c;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: JsAppAdDownloadManager.java */
/* renamed from: com.bytedance.sdk.openadsdk.g.a */
/* loaded from: classes2.dex */
public class C3069a implements InterfaceC3071c {

    /* renamed from: a */
    private final AbstractC2944q f12564a;

    /* renamed from: b */
    private final InterfaceC3070b f12565b;

    /* renamed from: c */
    private final Map<String, InterfaceC3194c> f12566c = new HashMap();

    @Override // com.bytedance.sdk.openadsdk.p260g.InterfaceC3071c
    /* renamed from: a */
    public void mo17729a() {
    }

    @Override // com.bytedance.sdk.openadsdk.p260g.InterfaceC3071c
    /* renamed from: b */
    public void mo17733b() {
    }

    @Override // com.bytedance.sdk.openadsdk.p260g.InterfaceC3071c
    /* renamed from: b */
    public void mo17734b(JSONObject jSONObject) {
    }

    private C3069a(InterfaceC3070b interfaceC3070b, AbstractC2944q abstractC2944q) {
        this.f12565b = interfaceC3070b;
        this.f12564a = abstractC2944q;
    }

    /* renamed from: a */
    public static C3069a m17724a(InterfaceC3070b interfaceC3070b, AbstractC2944q abstractC2944q) {
        return new C3069a(interfaceC3070b, abstractC2944q);
    }

    @Override // com.bytedance.sdk.openadsdk.p260g.InterfaceC3071c
    /* renamed from: c */
    public void mo17735c() {
        this.f12566c.clear();
    }

    /* renamed from: a */
    private AbstractC2944q m17723a(JSONObject jSONObject, String str) {
        String m16012a;
        if (jSONObject == null) {
            return null;
        }
        AbstractC2944q m16209b = AbstractC2944q.m16209b();
        m16209b.mo16359c(jSONObject);
        if (!TextUtils.isEmpty(str)) {
            m16209b.mo16412s(str);
        }
        if (this.f12564a == null) {
            return m16209b;
        }
        String m16012a2 = m16209b.mo16301aa() != null ? m16209b.mo16301aa().m16012a() : null;
        if (TextUtils.isEmpty(m16012a2)) {
            return this.f12564a;
        }
        C2930c mo16301aa = this.f12564a.mo16301aa();
        if (mo16301aa != null && m16012a2.equals(mo16301aa.m16012a())) {
            return this.f12564a;
        }
        JSONObject jSONObject2 = new JSONObject();
        if (mo16301aa != null) {
            try {
                m16012a = mo16301aa.m16012a();
            } catch (JSONException unused) {
            }
        } else {
            m16012a = "null";
        }
        jSONObject2.put("lu", m16012a);
        jSONObject2.put("ju", m16012a2);
        AbstractC2944q abstractC2944q = this.f12564a;
        C2887d.m15611a(abstractC2944q, C3164ac.m18276a(abstractC2944q), -5, jSONObject2);
        if (mo16301aa != null && m16012a2.contains("play.google.com/store") && !m16012a2.contains("referrer")) {
            m16209b.mo16301aa().m16015a(mo16301aa.m16012a());
        }
        return m16209b;
    }

    @Override // com.bytedance.sdk.openadsdk.p260g.InterfaceC3071c
    /* renamed from: a */
    public void mo17731a(Context context, JSONObject jSONObject, String str, int i2, boolean z) {
        JSONObject optJSONObject;
        if (context == null || jSONObject == null || (optJSONObject = jSONObject.optJSONObject("data")) == null) {
            return;
        }
        m17727a(context, m17723a(optJSONObject, str), optJSONObject, i2, z);
    }

    /* renamed from: a */
    private void m17727a(Context context, AbstractC2944q abstractC2944q, JSONObject jSONObject, int i2, boolean z) {
        if (context == null || abstractC2944q == null || abstractC2944q.mo16301aa() == null || jSONObject == null || this.f12565b == null || this.f12566c.get(abstractC2944q.mo16301aa().m16012a()) != null) {
            return;
        }
        String m18290b = C3164ac.m18290b(i2);
        if (TextUtils.isEmpty(m18290b)) {
            return;
        }
        this.f12566c.put(abstractC2944q.mo16301aa().m16012a(), m17725a(context, abstractC2944q, jSONObject, m18290b, z));
    }

    @Override // com.bytedance.sdk.openadsdk.p260g.InterfaceC3071c
    /* renamed from: a */
    public void mo17730a(Context context, JSONObject jSONObject, String str) {
        m17726a(context, this.f12564a, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private void m17726a(Context context, AbstractC2944q abstractC2944q, String str) {
        if (context == 0 || abstractC2944q == null) {
            return;
        }
        C3195d.m18516a(context, abstractC2944q, str).mo18514d();
        if (context instanceof InterfaceC3015b) {
            ((InterfaceC3015b) context).mo13791r();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.p260g.InterfaceC3071c
    /* renamed from: a */
    public void mo17732a(JSONObject jSONObject) {
        JSONObject optJSONObject;
        if (jSONObject == null || (optJSONObject = jSONObject.optJSONObject("data")) == null) {
            return;
        }
        m17728a(m17723a(optJSONObject, (String) null), optJSONObject);
    }

    /* renamed from: a */
    private void m17728a(AbstractC2944q abstractC2944q, JSONObject jSONObject) {
        if (this.f12565b == null || abstractC2944q == null || abstractC2944q.mo16301aa() == null) {
            return;
        }
        String m16012a = abstractC2944q.mo16301aa().m16012a();
        if (this.f12566c.containsKey(m16012a)) {
            this.f12566c.remove(m16012a);
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("message", "success");
                jSONObject2.put("status", "unsubscribed");
                jSONObject2.put("appad", jSONObject);
                this.f12565b.mo17576a("app_ad_event", jSONObject2);
            } catch (JSONException e2) {
                C2528l.m13490e("JsAppAdDownloadManager", e2.getMessage());
            }
        }
    }

    /* renamed from: a */
    private InterfaceC3194c m17725a(Context context, AbstractC2944q abstractC2944q, JSONObject jSONObject, String str, boolean z) {
        InterfaceC3194c m18516a = C3195d.m18516a(context, abstractC2944q, str);
        m18516a.mo18511a(true);
        return m18516a;
    }
}
