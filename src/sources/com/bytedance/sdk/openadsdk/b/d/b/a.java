package com.bytedance.sdk.openadsdk.b.d.b;

import com.bytedance.sdk.openadsdk.b.d.b.c;
import com.bytedance.sdk.openadsdk.core.model.q;
import org.json.JSONObject;

/* compiled from: BaseEventModel.java */
/* loaded from: classes2.dex */
public class a<T extends c> {

    /* renamed from: a, reason: collision with root package name */
    private q f4770a;

    /* renamed from: b, reason: collision with root package name */
    private String f4771b;

    /* renamed from: c, reason: collision with root package name */
    private JSONObject f4772c;

    /* renamed from: d, reason: collision with root package name */
    private T f4773d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f4774e = false;

    public a(q qVar, String str, JSONObject jSONObject, T t) {
        this.f4770a = qVar;
        this.f4771b = str;
        this.f4772c = jSONObject;
        this.f4773d = t;
    }

    public q a() {
        return this.f4770a;
    }

    public String b() {
        return this.f4771b;
    }

    public JSONObject c() {
        if (this.f4772c == null) {
            this.f4772c = new JSONObject();
        }
        return this.f4772c;
    }

    public T d() {
        return this.f4773d;
    }

    public boolean e() {
        return this.f4774e;
    }

    public void a(boolean z) {
        this.f4774e = z;
    }
}
