package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.C2528l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: AutoTestModel.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.model.f */
/* loaded from: classes2.dex */
public class C2933f {

    /* renamed from: a */
    private String f11233a;

    /* renamed from: b */
    private List<String> f11234b;

    public C2933f(String str) {
        this.f11233a = "";
        this.f11234b = new ArrayList();
        HashMap<String, Object> hashMap = TextUtils.isEmpty(str) ? new HashMap<>() : m16032a(str);
        try {
            this.f11233a = (String) hashMap.get("auto_test_param");
            JSONArray jSONArray = new JSONArray((String) hashMap.get("auto_test_hosts"));
            this.f11234b = new ArrayList();
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                this.f11234b.add(jSONArray.optString(i2));
            }
        } catch (Exception e2) {
            C2528l.m13490e("AutoTestModel", e2.getMessage());
        }
    }

    /* renamed from: a */
    public String m16033a() {
        return this.f11233a;
    }

    /* renamed from: b */
    public List<String> m16034b() {
        return this.f11234b;
    }

    /* renamed from: a */
    private static final HashMap<String, Object> m16032a(String str) {
        if (TextUtils.isEmpty(str)) {
            return new HashMap<>();
        }
        HashMap<String, Object> hashMap = new HashMap<>();
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i2);
                hashMap.put(optJSONObject.optString("name"), optJSONObject.optString("value"));
            }
            return hashMap;
        } catch (Exception unused) {
            return new HashMap<>();
        }
    }
}
