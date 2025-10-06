package com.bytedance.sdk.component.p159a;

import android.text.TextUtils;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Java2JsMsg.java */
/* renamed from: com.bytedance.sdk.component.a.p */
/* loaded from: classes2.dex */
public final class C2123p {

    /* renamed from: a */
    private final Map<String, Object> f6852a = new ConcurrentHashMap();

    /* renamed from: a */
    public static C2123p m11150a() {
        return new C2123p();
    }

    private C2123p() {
    }

    /* renamed from: a */
    public C2123p m11151a(String str, Object obj) {
        if (!TextUtils.isEmpty(str) && obj != null) {
            this.f6852a.put(str, obj);
        }
        return this;
    }

    /* renamed from: b */
    public String m11152b() {
        JSONObject jSONObject = new JSONObject();
        try {
            for (Map.Entry<String, Object> entry : this.f6852a.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
            return jSONObject.toString();
        } catch (JSONException unused) {
            return "";
        }
    }
}
