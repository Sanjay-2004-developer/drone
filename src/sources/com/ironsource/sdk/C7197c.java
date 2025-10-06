package com.ironsource.sdk;

import com.ironsource.sdk.utils.SDKUtils;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import p442q.InterfaceC8905a;

/* renamed from: com.ironsource.sdk.c */
/* loaded from: classes3.dex */
public class C7197c {

    /* renamed from: a */
    private String f17375a;

    /* renamed from: b */
    private boolean f17376b = false;

    /* renamed from: c */
    private boolean f17377c = false;

    /* renamed from: d */
    private C7191a f17378d = null;

    /* renamed from: e */
    private Map<String, String> f17379e;

    /* renamed from: f */
    private final InterfaceC8905a f17380f;

    /* renamed from: g */
    private boolean f17381g;

    public C7197c(String str, InterfaceC8905a interfaceC8905a) throws NullPointerException {
        this.f17375a = SDKUtils.requireNonEmptyOrNull(str, "Instance name can't be null");
        this.f17380f = (InterfaceC8905a) SDKUtils.requireNonNull(interfaceC8905a, "AdListener name can't be null");
    }

    /* renamed from: a */
    public C7196b m23061a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("name", this.f17375a);
            jSONObject.put("rewarded", this.f17376b);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return new C7196b((this.f17377c || this.f17381g) ? C7250e.m23551a() : C7250e.m23553a(jSONObject), this.f17375a, this.f17376b, this.f17377c, this.f17381g, this.f17379e, this.f17380f, this.f17378d);
    }

    /* renamed from: a */
    public C7197c m23062a(C7191a c7191a) {
        this.f17378d = c7191a;
        return this;
    }

    /* renamed from: a */
    public C7197c m23063a(Map<String, String> map) {
        this.f17379e = map;
        return this;
    }

    /* renamed from: a */
    public C7197c m23064a(boolean z) {
        this.f17377c = z;
        return this;
    }

    /* renamed from: b */
    public C7197c m23065b() {
        this.f17376b = true;
        return this;
    }

    /* renamed from: b */
    public C7197c m23066b(boolean z) {
        this.f17381g = z;
        return this;
    }
}
