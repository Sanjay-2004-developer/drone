package com.bytedance.sdk.openadsdk.core.settings;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.C2528l;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: MediationInitConfigs.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.settings.h */
/* loaded from: classes2.dex */
public class C2997h {

    /* renamed from: a */
    public static final C2997h f11902a = new C2997h("");

    /* renamed from: b */
    private final HashMap<String, a> f11903b = new HashMap<>();

    public C2997h(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i2);
                if (optJSONObject != null) {
                    a aVar = new a(optJSONObject);
                    this.f11903b.put(aVar.f11904a, aVar);
                }
            }
        } catch (JSONException e2) {
            C2528l.m13490e("MediationInitConfigs", e2.getMessage());
        }
    }

    /* compiled from: MediationInitConfigs.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.settings.h$a */
    public static class a {

        /* renamed from: a */
        public final String f11904a;

        /* renamed from: b */
        public String f11905b;

        /* renamed from: c */
        public int f11906c;

        /* renamed from: d */
        public int f11907d;

        /* renamed from: e */
        public String f11908e;

        public a(JSONObject jSONObject) {
            this.f11904a = jSONObject.optString("name");
            this.f11905b = jSONObject.optString("app_id");
            this.f11906c = jSONObject.optInt("init_thread", 2);
            this.f11907d = jSONObject.optInt("request_after_init", 2);
            this.f11908e = jSONObject.optString("class_name");
        }
    }
}
