package com.ironsource.mediationsdk.adunit.smash;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.model.NetworkSettings;
import org.json.JSONObject;

/* renamed from: com.ironsource.mediationsdk.adunit.smash.a */
/* loaded from: classes3.dex */
public class C6966a {

    /* renamed from: a */
    private IronSource.AD_UNIT f15225a;

    /* renamed from: b */
    private String f15226b;

    /* renamed from: c */
    private NetworkSettings f15227c;

    /* renamed from: d */
    private int f15228d;

    /* renamed from: e */
    private int f15229e;

    /* renamed from: f */
    private JSONObject f15230f;

    /* renamed from: g */
    private String f15231g;

    /* renamed from: h */
    private int f15232h;

    /* renamed from: i */
    private String f15233i;

    public C6966a(IronSource.AD_UNIT ad_unit, String str, int i2, JSONObject jSONObject, String str2, int i3, String str3, NetworkSettings networkSettings, int i4) {
        this.f15225a = ad_unit;
        this.f15226b = str;
        this.f15229e = i2;
        this.f15230f = jSONObject;
        this.f15231g = str2;
        this.f15232h = i3;
        this.f15233i = str3;
        this.f15227c = networkSettings;
        this.f15228d = i4;
    }

    /* renamed from: a */
    public IronSource.AD_UNIT m21017a() {
        return this.f15225a;
    }

    /* renamed from: b */
    public String m21018b() {
        return this.f15233i;
    }

    /* renamed from: c */
    public String m21019c() {
        return this.f15231g;
    }

    /* renamed from: d */
    public int m21020d() {
        return this.f15232h;
    }

    /* renamed from: e */
    public JSONObject m21021e() {
        return this.f15230f;
    }

    /* renamed from: f */
    public int m21022f() {
        return this.f15228d;
    }

    /* renamed from: g */
    public NetworkSettings m21023g() {
        return this.f15227c;
    }

    /* renamed from: h */
    public int m21024h() {
        return this.f15229e;
    }

    /* renamed from: i */
    public String m21025i() {
        return this.f15226b;
    }
}
