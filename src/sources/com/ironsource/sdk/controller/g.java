package com.ironsource.sdk.controller;

import org.json.JSONObject;

/* loaded from: classes3.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    private String f11444a;

    /* renamed from: b, reason: collision with root package name */
    private JSONObject f11445b;

    /* renamed from: c, reason: collision with root package name */
    private String f11446c;

    /* renamed from: d, reason: collision with root package name */
    private String f11447d;

    public g(String str) {
        this.f11444a = str;
    }

    public g(String str, String str2, String str3) {
        this.f11444a = str;
        this.f11446c = str2;
        this.f11447d = str3;
    }

    public g(String str, JSONObject jSONObject) {
        this.f11444a = str;
        this.f11445b = jSONObject;
    }

    public g(String str, JSONObject jSONObject, String str2, String str3) {
        this.f11444a = str;
        this.f11445b = jSONObject;
        this.f11446c = str2;
        this.f11447d = str3;
    }

    public String a() {
        return this.f11447d;
    }

    public String b() {
        return this.f11444a;
    }

    public JSONObject c() {
        return this.f11445b;
    }

    public String d() {
        return this.f11446c;
    }
}
