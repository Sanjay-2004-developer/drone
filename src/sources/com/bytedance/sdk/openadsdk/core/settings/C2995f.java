package com.bytedance.sdk.openadsdk.core.settings;

import android.text.TextUtils;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: JsConfiglInfo.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.settings.f */
/* loaded from: classes2.dex */
public class C2995f {

    /* renamed from: a */
    public static final C2995f f11888a = new C2995f(null);

    /* renamed from: b */
    public static String f11889b = "";

    /* renamed from: c */
    public String f11890c;

    /* renamed from: d */
    public boolean f11891d;

    /* renamed from: e */
    public boolean f11892e;

    /* renamed from: f */
    public boolean f11893f;

    public C2995f(String str) {
        this.f11890c = "https://lf3-cdn-tos.bytegoofy.com/obj/goofy/bytecom/resource/tetrisIAB/3p_monitor.2424fa46.js";
        this.f11891d = true;
        this.f11892e = true;
        this.f11893f = true;
        try {
            JSONObject optJSONObject = new JSONObject(str).optJSONObject("performance_js");
            String optString = optJSONObject.optString("url", "https://lf3-cdn-tos.bytegoofy.com/obj/goofy/bytecom/resource/tetrisIAB/3p_monitor.2424fa46.js");
            if (!TextUtils.isEmpty(optString)) {
                this.f11890c = optString;
            }
            JSONArray optJSONArray = optJSONObject.optJSONArray("execute_time");
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                arrayList.add(optJSONArray.optString(i2));
            }
            this.f11891d = arrayList.contains("load_finish");
            this.f11893f = arrayList.contains("load_fail");
            this.f11892e = arrayList.contains("load");
        } catch (Exception unused) {
        }
    }
}
