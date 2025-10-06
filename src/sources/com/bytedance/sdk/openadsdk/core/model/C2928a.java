package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.p160a.p162b.C2139a;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.core.C2855b;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: AdInfo.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.model.a */
/* loaded from: classes2.dex */
public class C2928a {

    /* renamed from: a */
    private String f11206a;

    /* renamed from: b */
    private int f11207b;

    /* renamed from: c */
    private String f11208c;

    /* renamed from: d */
    private a f11209d;

    /* renamed from: e */
    private boolean f11210e;

    /* renamed from: h */
    private String f11213h;

    /* renamed from: i */
    private long f11214i;

    /* renamed from: j */
    private boolean f11215j;

    /* renamed from: f */
    private List<AbstractC2944q> f11211f = new ArrayList();

    /* renamed from: g */
    private List<C2934g> f11212g = new ArrayList();

    /* renamed from: k */
    private volatile boolean f11216k = false;

    /* renamed from: a */
    public String m15974a() {
        AbstractC2944q m15989e = m15989e();
        return m15989e != null ? m15989e.mo16336bc() : "";
    }

    /* renamed from: a */
    public void m15980a(String str) {
        this.f11206a = str;
    }

    /* renamed from: b */
    public int m15984b() {
        return this.f11207b;
    }

    /* renamed from: a */
    public void m15975a(int i2) {
        this.f11207b = i2;
    }

    /* renamed from: b */
    public void m15985b(String str) {
        this.f11208c = str;
    }

    /* renamed from: c */
    public List<AbstractC2944q> m15986c() {
        return this.f11211f;
    }

    /* renamed from: a */
    public void m15979a(AbstractC2944q abstractC2944q) {
        this.f11211f.add(abstractC2944q);
    }

    /* renamed from: a */
    public void m15981a(List<AbstractC2944q> list) {
        this.f11211f = list;
    }

    /* renamed from: a */
    public void m15978a(C2934g c2934g) {
        this.f11212g.add(c2934g);
    }

    /* renamed from: c */
    public void m15987c(String str) {
        this.f11213h = str;
    }

    /* renamed from: a */
    public void m15976a(long j2) {
        this.f11214i = j2;
    }

    /* renamed from: a */
    public static Map<String, AbstractC2944q> m15972a(C2928a c2928a) {
        if (c2928a == null) {
            return null;
        }
        HashMap hashMap = new HashMap();
        for (AbstractC2944q abstractC2944q : c2928a.m15986c()) {
            if (!TextUtils.isEmpty(abstractC2944q.mo16306af())) {
                hashMap.put(abstractC2944q.mo16306af(), abstractC2944q);
            }
        }
        if (hashMap.size() != 0) {
            return hashMap;
        }
        return null;
    }

    /* renamed from: d */
    public boolean m15988d() {
        List<AbstractC2944q> list = this.f11211f;
        return list != null && list.size() > 0;
    }

    /* renamed from: e */
    public AbstractC2944q m15989e() {
        if (this.f11211f.size() > 0) {
            return this.f11211f.get(0);
        }
        return null;
    }

    /* renamed from: f */
    public boolean m15990f() {
        if (m15992h() != null && m15986c() != null && m15986c().size() > 1) {
            this.f11210e = true;
        } else {
            this.f11210e = false;
            m15977a((a) null);
        }
        return this.f11210e;
    }

    /* renamed from: g */
    public boolean m15991g() {
        return this.f11215j;
    }

    /* renamed from: a */
    public void m15983a(boolean z) {
        this.f11215j = z;
    }

    /* renamed from: h */
    public a m15992h() {
        return this.f11209d;
    }

    /* renamed from: a */
    public void m15977a(a aVar) {
        this.f11209d = aVar;
        if (aVar == null) {
            return;
        }
        C2139a.m11236a(AbstractC2944q.a.m16434a(aVar, ""));
    }

    /* renamed from: i */
    public boolean m15993i() {
        return this.f11216k;
    }

    /* renamed from: j */
    public void m15994j() {
        this.f11216k = false;
    }

    /* renamed from: a */
    public void m15982a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        m15977a(a.m15996a(jSONObject.optJSONObject("tpl_info")));
    }

    /* compiled from: AdInfo.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.model.a$a */
    public static class a extends AbstractC2944q.a {

        /* renamed from: a */
        private int f11217a;

        /* renamed from: a */
        public void m15999a(int i2) {
            this.f11217a = i2;
        }

        /* renamed from: a */
        public int m15998a() {
            return this.f11217a;
        }

        /* renamed from: b */
        public JSONObject m16000b() {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", m16442e());
                jSONObject.put("md5", m16444f());
                jSONObject.put("url", m16446g());
                jSONObject.put("data", m16448h());
                jSONObject.put("diff_data", m16450i());
                jSONObject.put("version", m16440d());
                jSONObject.put("dynamic_creative", m16451j());
                jSONObject.put("count_down_time", m15998a());
                return jSONObject;
            } catch (Throwable unused) {
                return null;
            }
        }

        /* renamed from: a */
        public static a m15996a(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            a aVar = new a();
            aVar.m16437b(jSONObject.optString("id"));
            aVar.m16439c(jSONObject.optString("md5"));
            aVar.m16441d(jSONObject.optString("url"));
            aVar.m16443e(jSONObject.optString("data"));
            aVar.m16445f(jSONObject.optString("diff_data"));
            aVar.m16435a(jSONObject.optString("version"));
            aVar.m16447g(jSONObject.optString("dynamic_creative"));
            aVar.m15999a(jSONObject.optInt("count_down_time"));
            if (m15997a(aVar)) {
                return aVar;
            }
            return null;
        }

        /* renamed from: a */
        private static boolean m15997a(a aVar) {
            if (aVar == null || TextUtils.isEmpty(aVar.m16442e())) {
                return false;
            }
            return !TextUtils.isEmpty(aVar.m16446g());
        }
    }

    /* renamed from: k */
    public JSONObject m15995k() {
        try {
            JSONObject jSONObject = new JSONObject();
            a m15992h = m15992h();
            if (m15992h != null) {
                JSONObject jSONObject2 = new JSONObject();
                JSONObject m16000b = m15992h.m16000b();
                if (m16000b != null) {
                    jSONObject2.put("tpl_info", m16000b);
                    jSONObject.put("choose_ui_data", jSONObject2);
                }
            }
            List<AbstractC2944q> list = this.f11211f;
            if (list != null && list.size() > 0) {
                JSONArray jSONArray = new JSONArray();
                for (int i2 = 0; i2 < this.f11211f.size(); i2++) {
                    jSONArray.put(this.f11211f.get(i2).mo16315ao());
                }
                jSONObject.put("creatives", jSONArray);
            }
            jSONObject.put("is_choose_ad_original", this.f11215j);
            return jSONObject;
        } catch (Throwable th) {
            C2528l.m13483c("AdInfo", "toJsonObj: ", th);
            return null;
        }
    }

    /* renamed from: b */
    public static C2928a m15973b(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            C2928a c2928a = new C2928a();
            JSONObject optJSONObject = jSONObject.optJSONObject("choose_ui_data");
            if (optJSONObject != null) {
                c2928a.m15982a(optJSONObject);
            }
            JSONArray optJSONArray = jSONObject.optJSONArray("creatives");
            if (optJSONArray != null) {
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                    arrayList.add(C2855b.m15447a(optJSONArray.optJSONObject(i2)));
                }
                c2928a.m15981a(arrayList);
            }
            c2928a.m15983a(jSONObject.optBoolean("is_choose_ad_original", false));
            return c2928a;
        } catch (Throwable th) {
            C2528l.m13483c("AdInfo", "fromJson: ", th);
            return null;
        }
    }
}
