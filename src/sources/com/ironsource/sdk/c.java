package com.ironsource.sdk;

import com.ironsource.sdk.utils.SDKUtils;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private String f11045a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f11046b = false;

    /* renamed from: c, reason: collision with root package name */
    private boolean f11047c = false;

    /* renamed from: d, reason: collision with root package name */
    private a f11048d = null;

    /* renamed from: e, reason: collision with root package name */
    private Map<String, String> f11049e;

    /* renamed from: f, reason: collision with root package name */
    private final q.a f11050f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f11051g;

    public c(String str, q.a aVar) throws NullPointerException {
        this.f11045a = SDKUtils.requireNonEmptyOrNull(str, "Instance name can't be null");
        this.f11050f = (q.a) SDKUtils.requireNonNull(aVar, "AdListener name can't be null");
    }

    public b a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("name", this.f11045a);
            jSONObject.put("rewarded", this.f11046b);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return new b((this.f11047c || this.f11051g) ? e.a() : e.a(jSONObject), this.f11045a, this.f11046b, this.f11047c, this.f11051g, this.f11049e, this.f11050f, this.f11048d);
    }

    public c a(a aVar) {
        this.f11048d = aVar;
        return this;
    }

    public c a(Map<String, String> map) {
        this.f11049e = map;
        return this;
    }

    public c a(boolean z) {
        this.f11047c = z;
        return this;
    }

    public c b() {
        this.f11046b = true;
        return this;
    }

    public c b(boolean z) {
        this.f11051g = z;
        return this;
    }
}
