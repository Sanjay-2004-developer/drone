package com.ironsource.mediationsdk.model;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import org.json.JSONObject;

/* renamed from: com.ironsource.mediationsdk.model.a */
/* loaded from: classes3.dex */
public class C7070a {

    /* renamed from: a */
    private NetworkSettings f16155a;

    /* renamed from: b */
    private JSONObject f16156b;

    /* renamed from: c */
    private IronSource.AD_UNIT f16157c;

    /* renamed from: d */
    private boolean f16158d;

    /* renamed from: e */
    private boolean f16159e;

    /* renamed from: f */
    private int f16160f;

    /* renamed from: g */
    private int f16161g;

    public C7070a(NetworkSettings networkSettings, JSONObject jSONObject, IronSource.AD_UNIT ad_unit) {
        this.f16155a = networkSettings;
        this.f16156b = jSONObject;
        int optInt = jSONObject.optInt("instanceType");
        this.f16160f = optInt;
        this.f16158d = optInt == 2;
        this.f16159e = jSONObject.optBoolean(IronSourceConstants.EARLY_INIT_FIELD);
        this.f16161g = jSONObject.optInt("maxAdsPerSession", 99);
        this.f16157c = ad_unit;
    }

    /* renamed from: a */
    public String m21881a() {
        return this.f16155a.getAdSourceNameForEvents();
    }

    /* renamed from: b */
    public IronSource.AD_UNIT m21882b() {
        return this.f16157c;
    }

    /* renamed from: c */
    public JSONObject m21883c() {
        return this.f16156b;
    }

    /* renamed from: d */
    public int m21884d() {
        return this.f16160f;
    }

    /* renamed from: e */
    public int m21885e() {
        return this.f16161g;
    }

    /* renamed from: f */
    public String m21886f() {
        return this.f16155a.getProviderName();
    }

    /* renamed from: g */
    public String m21887g() {
        return this.f16155a.getProviderTypeForReflection();
    }

    /* renamed from: h */
    public NetworkSettings m21888h() {
        return this.f16155a;
    }

    /* renamed from: i */
    public String m21889i() {
        return this.f16155a.getSubProviderId();
    }

    /* renamed from: j */
    public boolean m21890j() {
        return this.f16158d;
    }

    /* renamed from: k */
    public boolean m21891k() {
        return this.f16159e;
    }
}
