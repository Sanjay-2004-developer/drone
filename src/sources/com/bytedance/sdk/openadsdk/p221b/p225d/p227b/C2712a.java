package com.bytedance.sdk.openadsdk.p221b.p225d.p227b;

import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.p221b.p225d.p227b.InterfaceC2714c;
import org.json.JSONObject;

/* compiled from: BaseEventModel.java */
/* renamed from: com.bytedance.sdk.openadsdk.b.d.b.a */
/* loaded from: classes2.dex */
public class C2712a<T extends InterfaceC2714c> {

    /* renamed from: a */
    private AbstractC2944q f9595a;

    /* renamed from: b */
    private String f9596b;

    /* renamed from: c */
    private JSONObject f9597c;

    /* renamed from: d */
    private T f9598d;

    /* renamed from: e */
    private boolean f9599e = false;

    public C2712a(AbstractC2944q abstractC2944q, String str, JSONObject jSONObject, T t) {
        this.f9595a = abstractC2944q;
        this.f9596b = str;
        this.f9597c = jSONObject;
        this.f9598d = t;
    }

    /* renamed from: a */
    public AbstractC2944q m14305a() {
        return this.f9595a;
    }

    /* renamed from: b */
    public String m14307b() {
        return this.f9596b;
    }

    /* renamed from: c */
    public JSONObject m14308c() {
        if (this.f9597c == null) {
            this.f9597c = new JSONObject();
        }
        return this.f9597c;
    }

    /* renamed from: d */
    public T m14309d() {
        return this.f9598d;
    }

    /* renamed from: e */
    public boolean m14310e() {
        return this.f9599e;
    }

    /* renamed from: a */
    public void m14306a(boolean z) {
        this.f9599e = z;
    }
}
