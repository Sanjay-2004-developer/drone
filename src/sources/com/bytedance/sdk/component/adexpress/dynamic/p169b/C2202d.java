package com.bytedance.sdk.component.adexpress.dynamic.p169b;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: DynamicDiffPlugin.java */
/* renamed from: com.bytedance.sdk.component.adexpress.dynamic.b.d */
/* loaded from: classes2.dex */
public class C2202d {

    /* renamed from: a */
    public List<a> f7209a;

    /* renamed from: b */
    public String f7210b;

    /* renamed from: c */
    public String f7211c;

    /* renamed from: d */
    public String f7212d;

    /* compiled from: DynamicDiffPlugin.java */
    /* renamed from: com.bytedance.sdk.component.adexpress.dynamic.b.d$a */
    public static class a {

        /* renamed from: a */
        public int f7213a;

        /* renamed from: b */
        public JSONObject f7214b;
    }

    /* renamed from: a */
    public static C2202d m11690a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        C2202d c2202d = new C2202d();
        String optString = jSONObject.optString("custom_components");
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(optString);
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i2);
                if (optJSONObject != null) {
                    a aVar = new a();
                    aVar.f7213a = optJSONObject.optInt("id");
                    aVar.f7214b = new JSONObject(optJSONObject.optString("componentLayout"));
                    arrayList.add(aVar);
                }
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        c2202d.f7209a = arrayList;
        c2202d.f7210b = jSONObject.optString("diff_data");
        c2202d.f7211c = jSONObject.optString("style_diff");
        c2202d.f7212d = jSONObject.optString("tag_diff");
        return c2202d;
    }
}
