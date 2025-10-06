package com.ironsource.mediationsdk.model;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private NetworkSettings f10038a;

    /* renamed from: b, reason: collision with root package name */
    private JSONObject f10039b;

    /* renamed from: c, reason: collision with root package name */
    private IronSource.AD_UNIT f10040c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f10041d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f10042e;

    /* renamed from: f, reason: collision with root package name */
    private int f10043f;

    /* renamed from: g, reason: collision with root package name */
    private int f10044g;

    public a(NetworkSettings networkSettings, JSONObject jSONObject, IronSource.AD_UNIT ad_unit) {
        this.f10038a = networkSettings;
        this.f10039b = jSONObject;
        int optInt = jSONObject.optInt("instanceType");
        this.f10043f = optInt;
        this.f10041d = optInt == 2;
        this.f10042e = jSONObject.optBoolean(IronSourceConstants.EARLY_INIT_FIELD);
        this.f10044g = jSONObject.optInt("maxAdsPerSession", 99);
        this.f10040c = ad_unit;
    }

    public String a() {
        return this.f10038a.getAdSourceNameForEvents();
    }

    public IronSource.AD_UNIT b() {
        return this.f10040c;
    }

    public JSONObject c() {
        return this.f10039b;
    }

    public int d() {
        return this.f10043f;
    }

    public int e() {
        return this.f10044g;
    }

    public String f() {
        return this.f10038a.getProviderName();
    }

    public String g() {
        return this.f10038a.getProviderTypeForReflection();
    }

    public NetworkSettings h() {
        return this.f10038a;
    }

    public String i() {
        return this.f10038a.getSubProviderId();
    }

    public boolean j() {
        return this.f10041d;
    }

    public boolean k() {
        return this.f10042e;
    }
}
