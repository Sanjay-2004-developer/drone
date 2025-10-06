package com.bytedance.sdk.openadsdk.n.a;

import org.json.JSONObject;

/* compiled from: PAGAdViewInfo.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private final int f7610a;

    /* renamed from: b, reason: collision with root package name */
    private final int f7611b;

    /* renamed from: c, reason: collision with root package name */
    private final float f7612c;

    public a(int i2, int i3, float f2) {
        this.f7610a = i2;
        this.f7611b = i3;
        this.f7612c = f2;
    }

    public static JSONObject a(a aVar) throws Throwable {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("width", aVar.f7610a);
        jSONObject.put("height", aVar.f7611b);
        jSONObject.put("alpha", aVar.f7612c);
        return jSONObject;
    }
}
