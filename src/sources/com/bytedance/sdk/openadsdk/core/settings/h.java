package com.bytedance.sdk.openadsdk.core.settings;

import android.text.TextUtils;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: MediationInitConfigs.java */
/* loaded from: classes2.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    public static final h f6772a = new h("");

    /* renamed from: b, reason: collision with root package name */
    private final HashMap<String, a> f6773b = new HashMap<>();

    public h(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i2);
                if (optJSONObject != null) {
                    a aVar = new a(optJSONObject);
                    this.f6773b.put(aVar.f6774a, aVar);
                }
            }
        } catch (JSONException e2) {
            com.bytedance.sdk.component.utils.l.e("MediationInitConfigs", e2.getMessage());
        }
    }

    /* compiled from: MediationInitConfigs.java */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public final String f6774a;

        /* renamed from: b, reason: collision with root package name */
        public String f6775b;

        /* renamed from: c, reason: collision with root package name */
        public int f6776c;

        /* renamed from: d, reason: collision with root package name */
        public int f6777d;

        /* renamed from: e, reason: collision with root package name */
        public String f6778e;

        public a(JSONObject jSONObject) {
            this.f6774a = jSONObject.optString("name");
            this.f6775b = jSONObject.optString("app_id");
            this.f6776c = jSONObject.optInt("init_thread", 2);
            this.f6777d = jSONObject.optInt("request_after_init", 2);
            this.f6778e = jSONObject.optString("class_name");
        }
    }
}
