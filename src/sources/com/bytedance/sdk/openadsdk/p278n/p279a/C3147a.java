package com.bytedance.sdk.openadsdk.p278n.p279a;

import org.json.JSONObject;

/* compiled from: PAGAdViewInfo.java */
/* renamed from: com.bytedance.sdk.openadsdk.n.a.a */
/* loaded from: classes2.dex */
public class C3147a {

    /* renamed from: a */
    private final int f12978a;

    /* renamed from: b */
    private final int f12979b;

    /* renamed from: c */
    private final float f12980c;

    public C3147a(int i2, int i3, float f2) {
        this.f12978a = i2;
        this.f12979b = i3;
        this.f12980c = f2;
    }

    /* renamed from: a */
    public static JSONObject m18151a(C3147a c3147a) throws Throwable {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("width", c3147a.f12978a);
        jSONObject.put("height", c3147a.f12979b);
        jSONObject.put("alpha", c3147a.f12980c);
        return jSONObject;
    }
}
