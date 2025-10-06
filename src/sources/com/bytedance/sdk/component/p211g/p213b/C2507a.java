package com.bytedance.sdk.component.p211g.p213b;

import org.json.JSONObject;

/* compiled from: ThreadLogModel.java */
/* renamed from: com.bytedance.sdk.component.g.b.a */
/* loaded from: classes2.dex */
public class C2507a {

    /* renamed from: a */
    public int f8672a;

    /* renamed from: b */
    public int f8673b;

    /* renamed from: c */
    public int f8674c;

    /* renamed from: d */
    public int f8675d;

    public C2507a(int i2, int i3, int i4, int i5) {
        this.f8672a = i2;
        this.f8673b = i3;
        this.f8674c = i4;
        this.f8675d = i5;
    }

    /* renamed from: a */
    public JSONObject m13384a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("sdk_thread_num", this.f8672a);
            jSONObject.put("sdk_max_thread_num", this.f8673b);
            jSONObject.put("app_thread_num", this.f8674c);
            jSONObject.put("app_max_thread_num", this.f8675d);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return jSONObject;
    }
}
