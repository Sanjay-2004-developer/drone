package com.ironsource.mediationsdk.adunit.smash;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.model.NetworkSettings;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private IronSource.AD_UNIT f9264a;

    /* renamed from: b, reason: collision with root package name */
    private String f9265b;

    /* renamed from: c, reason: collision with root package name */
    private NetworkSettings f9266c;

    /* renamed from: d, reason: collision with root package name */
    private int f9267d;

    /* renamed from: e, reason: collision with root package name */
    private int f9268e;

    /* renamed from: f, reason: collision with root package name */
    private JSONObject f9269f;

    /* renamed from: g, reason: collision with root package name */
    private String f9270g;

    /* renamed from: h, reason: collision with root package name */
    private int f9271h;

    /* renamed from: i, reason: collision with root package name */
    private String f9272i;

    public a(IronSource.AD_UNIT ad_unit, String str, int i2, JSONObject jSONObject, String str2, int i3, String str3, NetworkSettings networkSettings, int i4) {
        this.f9264a = ad_unit;
        this.f9265b = str;
        this.f9268e = i2;
        this.f9269f = jSONObject;
        this.f9270g = str2;
        this.f9271h = i3;
        this.f9272i = str3;
        this.f9266c = networkSettings;
        this.f9267d = i4;
    }

    public IronSource.AD_UNIT a() {
        return this.f9264a;
    }

    public String b() {
        return this.f9272i;
    }

    public String c() {
        return this.f9270g;
    }

    public int d() {
        return this.f9271h;
    }

    public JSONObject e() {
        return this.f9269f;
    }

    public int f() {
        return this.f9267d;
    }

    public NetworkSettings g() {
        return this.f9266c;
    }

    public int h() {
        return this.f9268e;
    }

    public String i() {
        return this.f9265b;
    }
}
