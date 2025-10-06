package com.bytedance.sdk.component.adexpress.dynamic.p170c;

import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.C2172d;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2201c;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2202d;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2203e;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2204f;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2206h;
import com.bytedance.sdk.component.adexpress.dynamic.p170c.C2212d;
import com.bytedance.sdk.component.adexpress.p164b.C2161m;
import com.bytedance.sdk.component.adexpress.p165c.C2170e;
import com.cooingdv.rcufo.tools.IConstants;
import com.ironsource.environment.C6905n;
import com.ironsource.sdk.constants.C7198a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlinx.coroutines.DebugKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: DynamicLayoutInflater.java */
/* renamed from: com.bytedance.sdk.component.adexpress.dynamic.c.e */
/* loaded from: classes2.dex */
public class C2213e {

    /* renamed from: g */
    private static HashMap<String, String> f7358g;

    /* renamed from: a */
    private JSONObject f7359a;

    /* renamed from: b */
    private JSONObject f7360b;

    /* renamed from: c */
    private C2201c f7361c;

    /* renamed from: d */
    private a f7362d;

    /* renamed from: e */
    private C2210b f7363e;

    /* renamed from: f */
    private C2202d f7364f;

    static {
        HashMap<String, String> hashMap = new HashMap<>();
        f7358g = hashMap;
        hashMap.put("subtitle", "description");
        f7358g.put("source", "source|app.app_name");
        f7358g.put("screenshot", "dynamic_creative.screenshot");
    }

    public C2213e(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4) {
        this.f7359a = jSONObject;
        this.f7360b = jSONObject2;
        this.f7361c = new C2201c(jSONObject2);
        this.f7362d = a.m12021a(jSONObject3);
        this.f7364f = C2202d.m11690a(jSONObject4);
    }

    /* renamed from: a */
    public C2206h m12018a(double d2, int i2, double d3, String str, C2161m c2161m) {
        JSONObject jSONObject;
        this.f7361c.m11688a();
        try {
            jSONObject = new JSONObject(this.f7364f.f7210b);
        } catch (JSONException e2) {
            e2.printStackTrace();
            jSONObject = null;
        }
        C2206h m12020a = m12020a(C2211c.m12005a(this.f7359a, jSONObject), (C2206h) null);
        m12017a(m12020a);
        C2212d c2212d = new C2212d(d2, i2, d3, str, c2161m);
        C2212d.a aVar = new C2212d.a();
        aVar.f7355a = this.f7362d.f7365a;
        aVar.f7356b = this.f7362d.f7366b;
        aVar.f7357c = 0.0f;
        c2212d.m12012a(aVar);
        c2212d.m12011a(m12020a, 0.0f, 0.0f);
        c2212d.m12009a();
        if (c2212d.f7351a.f7200d == 65536.0f) {
            return null;
        }
        return c2212d.f7351a.f7202f;
    }

    /* renamed from: a */
    private void m12017a(C2206h c2206h) {
        if (c2206h == null) {
            return;
        }
        float min = this.f7362d.f7367c ? this.f7362d.f7365a : Math.min(this.f7362d.f7365a, C2170e.m11562b(C2172d.m11568a(), C2170e.m11560a(C2172d.m11568a())));
        if (this.f7362d.f7366b == 0.0f) {
            c2206h.m11956e(min);
            c2206h.m11963j().m11700e().m11827j(DebugKt.DEBUG_PROPERTY_VALUE_AUTO);
            c2206h.m11958f(0.0f);
        } else {
            c2206h.m11956e(min);
            c2206h.m11958f(this.f7362d.f7367c ? this.f7362d.f7366b : Math.min(this.f7362d.f7366b, C2170e.m11562b(C2172d.m11568a(), C2170e.m11561b(C2172d.m11568a()))));
            c2206h.m11963j().m11700e().m11827j("fixed");
        }
    }

    /* renamed from: a */
    public C2206h m12020a(JSONObject jSONObject, C2206h c2206h) {
        int length;
        if (jSONObject == null) {
            return null;
        }
        String optString = jSONObject.optString("type");
        if (TextUtils.equals(optString, "custom-component-vessel")) {
            int optInt = jSONObject.optInt("componentId");
            if (this.f7364f != null) {
                C2210b c2210b = new C2210b();
                this.f7363e = c2210b;
                JSONObject m12003a = c2210b.m12003a(this.f7364f.f7209a, optInt, jSONObject);
                if (m12003a != null) {
                    jSONObject = m12003a;
                }
            }
        }
        C2206h m12019a = m12019a(jSONObject);
        m12019a.m11942a(c2206h);
        JSONArray optJSONArray = jSONObject.optJSONArray("children");
        if (optJSONArray == null) {
            m12019a.m11944a((List<C2206h>) null);
            return m12019a;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
            JSONArray optJSONArray2 = optJSONArray.optJSONArray(i2);
            if (optJSONArray2 != null) {
                ArrayList arrayList3 = new ArrayList();
                if (TextUtils.equals(optString, "tag-group")) {
                    length = m12019a.m11963j().m11700e().m11756af();
                } else {
                    length = optJSONArray2.length();
                }
                for (int i3 = 0; i3 < length; i3++) {
                    C2206h m12020a = m12020a(optJSONArray2.optJSONObject(i3), m12019a);
                    if (C2172d.m11569b() && "skip-with-time".equals(m12019a.m11963j().m11694b()) && !C7198a.h.f17577T.equals(m12019a.m11974u()) && !TextUtils.isEmpty(m12019a.m11974u())) {
                        m12020a.m11952c(m12019a.m11974u());
                    }
                    arrayList.add(m12020a);
                    arrayList3.add(m12020a);
                }
                arrayList2.add(arrayList3);
            }
        }
        if (arrayList.size() > 0) {
            m12019a.m11944a(arrayList);
        }
        if (arrayList2.size() > 0) {
            m12019a.m11949b(arrayList2);
        }
        return m12019a;
    }

    /* renamed from: a */
    public C2206h m12019a(JSONObject jSONObject) {
        String m12014a;
        JSONObject jSONObject2;
        String optString = jSONObject.optString("type");
        String optString2 = jSONObject.optString("id");
        JSONObject optJSONObject = jSONObject.optJSONObject("values");
        C2216h.m12031a(optString, optJSONObject);
        JSONObject m12028a = C2216h.m12028a(optString, C2216h.m12029a(jSONObject.optJSONArray("sceneValues")), optJSONObject);
        C2206h c2206h = new C2206h();
        if (TextUtils.isEmpty(optString2)) {
            c2206h.m11948b(String.valueOf(c2206h.hashCode()));
        } else {
            c2206h.m11948b(optString2);
        }
        if (optJSONObject != null) {
            c2206h.m11951c((float) optJSONObject.optDouble("x"));
            c2206h.m11954d((float) optJSONObject.optDouble("y"));
            c2206h.m11956e((float) optJSONObject.optDouble("width"));
            c2206h.m11958f((float) optJSONObject.optDouble("height"));
            c2206h.m11960g(optJSONObject.optInt("remainWidth"));
            C2203e c2203e = new C2203e();
            c2203e.m11693a(optString);
            c2203e.m11696b(optJSONObject.optString("data"));
            c2203e.m11698c(optJSONObject.optString("dataExtraInfo"));
            C2204f m11703a = C2204f.m11703a(optJSONObject);
            c2203e.m11692a(m11703a);
            C2204f m11703a2 = C2204f.m11703a(m12028a);
            if (m11703a2 == null) {
                c2203e.m11695b(m11703a);
            } else {
                c2203e.m11695b(m11703a2);
            }
            m12016a(m11703a);
            m12016a(m11703a2);
            if (TextUtils.equals(optString, "video-image-budget") && (jSONObject2 = this.f7360b) != null) {
                m12015a(c2203e, jSONObject2.optInt("image_mode"));
            }
            String m11694b = c2203e.m11694b();
            C2204f m11700e = c2203e.m11700e();
            if (f7358g.containsKey(m11694b) && !m11700e.m11731V()) {
                m11700e.m11863t(f7358g.get(m11694b));
            }
            if (m11700e.m11731V()) {
                m12014a = c2203e.m11697c();
            } else {
                m12014a = m12014a(c2203e.m11697c());
            }
            if (C2172d.m11569b()) {
                if (TextUtils.equals(m11694b, "star") || TextUtils.equals(m11694b, "text_star")) {
                    m12014a = m12014a("dynamic_creative.score_exact_i18n|");
                }
                if (TextUtils.equals(m11694b, "score-count") || TextUtils.equals(m11694b, "score-count-type-1") || TextUtils.equals(m11694b, "score-count-type-2")) {
                    m12014a = m12014a("dynamic_creative.comment_num_i18n|");
                }
                if (C6905n.f14884y.equals(m11694b) && m11703a.m11776az()) {
                    m12014a = m12014a("image.0.url");
                }
            }
            if (!TextUtils.isEmpty(m12013a()) && (TextUtils.equals("logo-union", optString) || TextUtils.equals("logo", optString))) {
                c2203e.m11696b(m12014a + "adx:" + m12013a());
            } else {
                c2203e.m11696b(m12014a);
            }
            c2206h.m11941a(c2203e);
        }
        return c2206h;
    }

    /* renamed from: a */
    private void m12015a(C2203e c2203e, int i2) {
        int lastIndexOf;
        if (i2 == 5 || i2 == 15 || i2 == 50 || i2 == 154) {
            c2203e.m11693a("video");
            String m12026a = C2216h.m12026a("video");
            c2203e.m11700e().m11863t(m12026a);
            String m12027a = C2216h.m12027a("video", "clickArea");
            if (!TextUtils.isEmpty(m12027a)) {
                c2203e.m11700e().m11847o(m12027a);
                c2203e.m11702g().m11847o(m12027a);
            }
            c2203e.m11702g().m11863t(m12026a);
            c2203e.m11696b(m12026a);
            c2203e.m11700e().m11749aG();
            return;
        }
        c2203e.m11693a(IConstants.IMAGE);
        String m12026a2 = C2216h.m12026a(IConstants.IMAGE);
        c2203e.m11700e().m11863t(m12026a2);
        c2203e.m11702g().m11863t(m12026a2);
        String m12027a2 = C2216h.m12027a(IConstants.IMAGE, "clickArea");
        if (!TextUtils.isEmpty(m12027a2)) {
            c2203e.m11700e().m11847o(m12027a2);
            c2203e.m11702g().m11847o(m12027a2);
        }
        c2203e.m11696b(m12026a2);
        if (m12026a2 != null && (lastIndexOf = m12026a2.lastIndexOf(".")) > 0) {
            String substring = m12026a2.substring(0, lastIndexOf);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("width", m12014a(substring + ".width"));
                jSONObject.put("height", m12014a(substring + ".height"));
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
            c2203e.m11698c(jSONObject.toString());
        }
        c2203e.m11700e().m11750aH();
    }

    /* renamed from: a */
    private String m12014a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        for (String str2 : str.split("\\|")) {
            if (this.f7361c.m11689b(str2)) {
                String valueOf = String.valueOf(this.f7361c.m11687a(str2));
                if (!TextUtils.isEmpty(valueOf)) {
                    return valueOf;
                }
            }
        }
        return "";
    }

    /* renamed from: a */
    private String m12013a() {
        C2201c c2201c = this.f7361c;
        return c2201c == null ? "" : String.valueOf(c2201c.m11687a("adx_name"));
    }

    /* renamed from: a */
    private void m12016a(C2204f c2204f) {
        if (c2204f == null) {
            return;
        }
        String m11707B = c2204f.m11707B();
        if (C2172d.m11569b()) {
            String m11564c = C2170e.m11564c(C2172d.m11568a());
            if ("zh".equals(m11564c)) {
                m11564c = "cn";
            }
            if (!TextUtils.isEmpty(m11564c) && c2204f.m11804f() != null) {
                String optString = c2204f.m11804f().optString(m11564c);
                if (!TextUtils.isEmpty(optString)) {
                    m11707B = optString;
                }
            }
        }
        if (TextUtils.isEmpty(m11707B)) {
            return;
        }
        int indexOf = m11707B.indexOf("{{");
        int indexOf2 = m11707B.indexOf("}}");
        if (indexOf < 0 || indexOf2 < 0 || indexOf2 < indexOf) {
            c2204f.m11835l(m11707B);
            return;
        }
        String m12014a = m12014a(m11707B.substring(indexOf + 2, indexOf2));
        StringBuilder sb = new StringBuilder(m11707B.substring(0, indexOf));
        if (!TextUtils.isEmpty(m12014a)) {
            sb.append(m12014a);
        }
        sb.append(m11707B.substring(indexOf2 + 2));
        c2204f.m11835l(sb.toString());
    }

    /* compiled from: DynamicLayoutInflater.java */
    /* renamed from: com.bytedance.sdk.component.adexpress.dynamic.c.e$a */
    static class a {

        /* renamed from: a */
        float f7365a;

        /* renamed from: b */
        float f7366b;

        /* renamed from: c */
        boolean f7367c;

        /* renamed from: a */
        public static a m12021a(JSONObject jSONObject) {
            a aVar = new a();
            if (jSONObject != null) {
                aVar.f7365a = (float) jSONObject.optDouble("width");
                aVar.f7366b = (float) jSONObject.optDouble("height");
                aVar.f7367c = jSONObject.optBoolean("isLandscape");
            }
            return aVar;
        }
    }
}
