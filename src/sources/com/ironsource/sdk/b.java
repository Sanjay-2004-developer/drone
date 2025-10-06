package com.ironsource.sdk;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private final boolean f11037a;

    /* renamed from: b, reason: collision with root package name */
    private String f11038b;

    /* renamed from: c, reason: collision with root package name */
    private String f11039c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f11040d;

    /* renamed from: e, reason: collision with root package name */
    private a f11041e;

    /* renamed from: f, reason: collision with root package name */
    private Map<String, String> f11042f;

    /* renamed from: g, reason: collision with root package name */
    private q.a f11043g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f11044h;

    b(String str, String str2, boolean z, boolean z2, boolean z3, Map<String, String> map, q.a aVar, a aVar2) {
        this.f11038b = str;
        this.f11039c = str2;
        this.f11037a = z;
        this.f11040d = z2;
        this.f11042f = map;
        this.f11043g = aVar;
        this.f11041e = aVar2;
        this.f11044h = z3;
    }

    public Map<String, String> a() {
        HashMap hashMap = new HashMap();
        hashMap.put("instanceId", this.f11038b);
        hashMap.put("instanceName", this.f11039c);
        hashMap.put("rewarded", Boolean.toString(this.f11037a));
        hashMap.put("inAppBidding", Boolean.toString(this.f11040d));
        hashMap.put("isOneFlow", Boolean.toString(this.f11044h));
        hashMap.put(com.ironsource.sdk.constants.a.f11068q, String.valueOf(2));
        a aVar = this.f11041e;
        hashMap.put("width", aVar != null ? Integer.toString(aVar.c()) : "0");
        a aVar2 = this.f11041e;
        hashMap.put("height", aVar2 != null ? Integer.toString(aVar2.a()) : "0");
        a aVar3 = this.f11041e;
        hashMap.put("label", aVar3 != null ? aVar3.b() : "");
        hashMap.put(com.ironsource.sdk.constants.a.u, Boolean.toString(g()));
        Map<String, String> map = this.f11042f;
        if (map != null) {
            hashMap.putAll(map);
        }
        return hashMap;
    }

    public final q.a b() {
        return this.f11043g;
    }

    public Map<String, String> c() {
        return this.f11042f;
    }

    public String d() {
        return this.f11038b;
    }

    public String e() {
        return this.f11039c;
    }

    public a f() {
        return this.f11041e;
    }

    public boolean g() {
        return f() != null && f().d();
    }

    public boolean h() {
        return this.f11040d;
    }

    public boolean i() {
        return h() || j();
    }

    public boolean j() {
        return this.f11044h;
    }

    public boolean k() {
        return this.f11037a;
    }
}
