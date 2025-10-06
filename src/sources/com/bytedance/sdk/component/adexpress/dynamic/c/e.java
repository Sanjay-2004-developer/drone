package com.bytedance.sdk.component.adexpress.dynamic.c;

import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.b.m;
import com.bytedance.sdk.component.adexpress.dynamic.c.d;
import com.cooingdv.rcufo.tools.IConstants;
import com.ironsource.environment.n;
import com.ironsource.sdk.constants.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlinx.coroutines.DebugKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: DynamicLayoutInflater.java */
/* loaded from: classes2.dex */
public class e {

    /* renamed from: g, reason: collision with root package name */
    private static HashMap<String, String> f2736g;

    /* renamed from: a, reason: collision with root package name */
    private JSONObject f2737a;

    /* renamed from: b, reason: collision with root package name */
    private JSONObject f2738b;

    /* renamed from: c, reason: collision with root package name */
    private com.bytedance.sdk.component.adexpress.dynamic.b.c f2739c;

    /* renamed from: d, reason: collision with root package name */
    private a f2740d;

    /* renamed from: e, reason: collision with root package name */
    private b f2741e;

    /* renamed from: f, reason: collision with root package name */
    private com.bytedance.sdk.component.adexpress.dynamic.b.d f2742f;

    static {
        HashMap<String, String> hashMap = new HashMap<>();
        f2736g = hashMap;
        hashMap.put("subtitle", "description");
        f2736g.put("source", "source|app.app_name");
        f2736g.put("screenshot", "dynamic_creative.screenshot");
    }

    public e(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4) {
        this.f2737a = jSONObject;
        this.f2738b = jSONObject2;
        this.f2739c = new com.bytedance.sdk.component.adexpress.dynamic.b.c(jSONObject2);
        this.f2740d = a.a(jSONObject3);
        this.f2742f = com.bytedance.sdk.component.adexpress.dynamic.b.d.a(jSONObject4);
    }

    public com.bytedance.sdk.component.adexpress.dynamic.b.h a(double d2, int i2, double d3, String str, m mVar) {
        JSONObject jSONObject;
        this.f2739c.a();
        try {
            jSONObject = new JSONObject(this.f2742f.f2659b);
        } catch (JSONException e2) {
            e2.printStackTrace();
            jSONObject = null;
        }
        com.bytedance.sdk.component.adexpress.dynamic.b.h a2 = a(c.a(this.f2737a, jSONObject), (com.bytedance.sdk.component.adexpress.dynamic.b.h) null);
        a(a2);
        d dVar = new d(d2, i2, d3, str, mVar);
        d.a aVar = new d.a();
        aVar.f2733a = this.f2740d.f2743a;
        aVar.f2734b = this.f2740d.f2744b;
        aVar.f2735c = 0.0f;
        dVar.a(aVar);
        dVar.a(a2, 0.0f, 0.0f);
        dVar.a();
        if (dVar.f2729a.f2649d == 65536.0f) {
            return null;
        }
        return dVar.f2729a.f2651f;
    }

    private void a(com.bytedance.sdk.component.adexpress.dynamic.b.h hVar) {
        if (hVar == null) {
            return;
        }
        float min = this.f2740d.f2745c ? this.f2740d.f2743a : Math.min(this.f2740d.f2743a, com.bytedance.sdk.component.adexpress.c.e.b(com.bytedance.sdk.component.adexpress.d.a(), com.bytedance.sdk.component.adexpress.c.e.a(com.bytedance.sdk.component.adexpress.d.a())));
        if (this.f2740d.f2744b == 0.0f) {
            hVar.e(min);
            hVar.j().e().j(DebugKt.DEBUG_PROPERTY_VALUE_AUTO);
            hVar.f(0.0f);
        } else {
            hVar.e(min);
            hVar.f(this.f2740d.f2745c ? this.f2740d.f2744b : Math.min(this.f2740d.f2744b, com.bytedance.sdk.component.adexpress.c.e.b(com.bytedance.sdk.component.adexpress.d.a(), com.bytedance.sdk.component.adexpress.c.e.b(com.bytedance.sdk.component.adexpress.d.a()))));
            hVar.j().e().j("fixed");
        }
    }

    public com.bytedance.sdk.component.adexpress.dynamic.b.h a(JSONObject jSONObject, com.bytedance.sdk.component.adexpress.dynamic.b.h hVar) {
        int length;
        if (jSONObject == null) {
            return null;
        }
        String optString = jSONObject.optString("type");
        if (TextUtils.equals(optString, "custom-component-vessel")) {
            int optInt = jSONObject.optInt("componentId");
            if (this.f2742f != null) {
                b bVar = new b();
                this.f2741e = bVar;
                JSONObject a2 = bVar.a(this.f2742f.f2658a, optInt, jSONObject);
                if (a2 != null) {
                    jSONObject = a2;
                }
            }
        }
        com.bytedance.sdk.component.adexpress.dynamic.b.h a3 = a(jSONObject);
        a3.a(hVar);
        JSONArray optJSONArray = jSONObject.optJSONArray("children");
        if (optJSONArray == null) {
            a3.a((List<com.bytedance.sdk.component.adexpress.dynamic.b.h>) null);
            return a3;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
            JSONArray optJSONArray2 = optJSONArray.optJSONArray(i2);
            if (optJSONArray2 != null) {
                ArrayList arrayList3 = new ArrayList();
                if (TextUtils.equals(optString, "tag-group")) {
                    length = a3.j().e().af();
                } else {
                    length = optJSONArray2.length();
                }
                for (int i3 = 0; i3 < length; i3++) {
                    com.bytedance.sdk.component.adexpress.dynamic.b.h a4 = a(optJSONArray2.optJSONObject(i3), a3);
                    if (com.bytedance.sdk.component.adexpress.d.b() && "skip-with-time".equals(a3.j().b()) && !a.h.T.equals(a3.u()) && !TextUtils.isEmpty(a3.u())) {
                        a4.c(a3.u());
                    }
                    arrayList.add(a4);
                    arrayList3.add(a4);
                }
                arrayList2.add(arrayList3);
            }
        }
        if (arrayList.size() > 0) {
            a3.a(arrayList);
        }
        if (arrayList2.size() > 0) {
            a3.b(arrayList2);
        }
        return a3;
    }

    public com.bytedance.sdk.component.adexpress.dynamic.b.h a(JSONObject jSONObject) {
        String a2;
        JSONObject jSONObject2;
        String optString = jSONObject.optString("type");
        String optString2 = jSONObject.optString("id");
        JSONObject optJSONObject = jSONObject.optJSONObject("values");
        h.a(optString, optJSONObject);
        JSONObject a3 = h.a(optString, h.a(jSONObject.optJSONArray("sceneValues")), optJSONObject);
        com.bytedance.sdk.component.adexpress.dynamic.b.h hVar = new com.bytedance.sdk.component.adexpress.dynamic.b.h();
        if (TextUtils.isEmpty(optString2)) {
            hVar.b(String.valueOf(hVar.hashCode()));
        } else {
            hVar.b(optString2);
        }
        if (optJSONObject != null) {
            hVar.c((float) optJSONObject.optDouble("x"));
            hVar.d((float) optJSONObject.optDouble("y"));
            hVar.e((float) optJSONObject.optDouble("width"));
            hVar.f((float) optJSONObject.optDouble("height"));
            hVar.g(optJSONObject.optInt("remainWidth"));
            com.bytedance.sdk.component.adexpress.dynamic.b.e eVar = new com.bytedance.sdk.component.adexpress.dynamic.b.e();
            eVar.a(optString);
            eVar.b(optJSONObject.optString("data"));
            eVar.c(optJSONObject.optString("dataExtraInfo"));
            com.bytedance.sdk.component.adexpress.dynamic.b.f a4 = com.bytedance.sdk.component.adexpress.dynamic.b.f.a(optJSONObject);
            eVar.a(a4);
            com.bytedance.sdk.component.adexpress.dynamic.b.f a5 = com.bytedance.sdk.component.adexpress.dynamic.b.f.a(a3);
            if (a5 == null) {
                eVar.b(a4);
            } else {
                eVar.b(a5);
            }
            a(a4);
            a(a5);
            if (TextUtils.equals(optString, "video-image-budget") && (jSONObject2 = this.f2738b) != null) {
                a(eVar, jSONObject2.optInt("image_mode"));
            }
            String b2 = eVar.b();
            com.bytedance.sdk.component.adexpress.dynamic.b.f e2 = eVar.e();
            if (f2736g.containsKey(b2) && !e2.V()) {
                e2.t(f2736g.get(b2));
            }
            if (e2.V()) {
                a2 = eVar.c();
            } else {
                a2 = a(eVar.c());
            }
            if (com.bytedance.sdk.component.adexpress.d.b()) {
                if (TextUtils.equals(b2, "star") || TextUtils.equals(b2, "text_star")) {
                    a2 = a("dynamic_creative.score_exact_i18n|");
                }
                if (TextUtils.equals(b2, "score-count") || TextUtils.equals(b2, "score-count-type-1") || TextUtils.equals(b2, "score-count-type-2")) {
                    a2 = a("dynamic_creative.comment_num_i18n|");
                }
                if (n.y.equals(b2) && a4.az()) {
                    a2 = a("image.0.url");
                }
            }
            if (!TextUtils.isEmpty(a()) && (TextUtils.equals("logo-union", optString) || TextUtils.equals("logo", optString))) {
                eVar.b(a2 + "adx:" + a());
            } else {
                eVar.b(a2);
            }
            hVar.a(eVar);
        }
        return hVar;
    }

    private void a(com.bytedance.sdk.component.adexpress.dynamic.b.e eVar, int i2) {
        int lastIndexOf;
        if (i2 == 5 || i2 == 15 || i2 == 50 || i2 == 154) {
            eVar.a("video");
            String a2 = h.a("video");
            eVar.e().t(a2);
            String a3 = h.a("video", "clickArea");
            if (!TextUtils.isEmpty(a3)) {
                eVar.e().o(a3);
                eVar.g().o(a3);
            }
            eVar.g().t(a2);
            eVar.b(a2);
            eVar.e().aG();
            return;
        }
        eVar.a(IConstants.IMAGE);
        String a4 = h.a(IConstants.IMAGE);
        eVar.e().t(a4);
        eVar.g().t(a4);
        String a5 = h.a(IConstants.IMAGE, "clickArea");
        if (!TextUtils.isEmpty(a5)) {
            eVar.e().o(a5);
            eVar.g().o(a5);
        }
        eVar.b(a4);
        if (a4 != null && (lastIndexOf = a4.lastIndexOf(".")) > 0) {
            String substring = a4.substring(0, lastIndexOf);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("width", a(substring + ".width"));
                jSONObject.put("height", a(substring + ".height"));
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
            eVar.c(jSONObject.toString());
        }
        eVar.e().aH();
    }

    private String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        for (String str2 : str.split("\\|")) {
            if (this.f2739c.b(str2)) {
                String valueOf = String.valueOf(this.f2739c.a(str2));
                if (!TextUtils.isEmpty(valueOf)) {
                    return valueOf;
                }
            }
        }
        return "";
    }

    private String a() {
        com.bytedance.sdk.component.adexpress.dynamic.b.c cVar = this.f2739c;
        return cVar == null ? "" : String.valueOf(cVar.a("adx_name"));
    }

    private void a(com.bytedance.sdk.component.adexpress.dynamic.b.f fVar) {
        if (fVar == null) {
            return;
        }
        String B = fVar.B();
        if (com.bytedance.sdk.component.adexpress.d.b()) {
            String c2 = com.bytedance.sdk.component.adexpress.c.e.c(com.bytedance.sdk.component.adexpress.d.a());
            if ("zh".equals(c2)) {
                c2 = "cn";
            }
            if (!TextUtils.isEmpty(c2) && fVar.f() != null) {
                String optString = fVar.f().optString(c2);
                if (!TextUtils.isEmpty(optString)) {
                    B = optString;
                }
            }
        }
        if (TextUtils.isEmpty(B)) {
            return;
        }
        int indexOf = B.indexOf("{{");
        int indexOf2 = B.indexOf("}}");
        if (indexOf < 0 || indexOf2 < 0 || indexOf2 < indexOf) {
            fVar.l(B);
            return;
        }
        String a2 = a(B.substring(indexOf + 2, indexOf2));
        StringBuilder sb = new StringBuilder(B.substring(0, indexOf));
        if (!TextUtils.isEmpty(a2)) {
            sb.append(a2);
        }
        sb.append(B.substring(indexOf2 + 2));
        fVar.l(sb.toString());
    }

    /* compiled from: DynamicLayoutInflater.java */
    static class a {

        /* renamed from: a, reason: collision with root package name */
        float f2743a;

        /* renamed from: b, reason: collision with root package name */
        float f2744b;

        /* renamed from: c, reason: collision with root package name */
        boolean f2745c;

        public static a a(JSONObject jSONObject) {
            a aVar = new a();
            if (jSONObject != null) {
                aVar.f2743a = (float) jSONObject.optDouble("width");
                aVar.f2744b = (float) jSONObject.optDouble("height");
                aVar.f2745c = jSONObject.optBoolean("isLandscape");
            }
            return aVar;
        }
    }
}
