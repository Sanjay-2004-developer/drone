package com.bytedance.sdk.component.g.b;

import org.json.JSONObject;

/* compiled from: ThreadLogModel.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public int f3974a;

    /* renamed from: b, reason: collision with root package name */
    public int f3975b;

    /* renamed from: c, reason: collision with root package name */
    public int f3976c;

    /* renamed from: d, reason: collision with root package name */
    public int f3977d;

    public a(int i2, int i3, int i4, int i5) {
        this.f3974a = i2;
        this.f3975b = i3;
        this.f3976c = i4;
        this.f3977d = i5;
    }

    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("sdk_thread_num", this.f3974a);
            jSONObject.put("sdk_max_thread_num", this.f3975b);
            jSONObject.put("app_thread_num", this.f3976c);
            jSONObject.put("app_max_thread_num", this.f3977d);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return jSONObject;
    }
}
