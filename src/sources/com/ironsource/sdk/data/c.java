package com.ironsource.sdk.data;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public class c {

    /* renamed from: i, reason: collision with root package name */
    public static final int f11734i = 0;

    /* renamed from: j, reason: collision with root package name */
    public static final int f11735j = 1;

    /* renamed from: k, reason: collision with root package name */
    public static final int f11736k = 2;

    /* renamed from: l, reason: collision with root package name */
    public static final int f11737l = 3;

    /* renamed from: m, reason: collision with root package name */
    public static final int f11738m = -1;

    /* renamed from: a, reason: collision with root package name */
    private String f11739a;

    /* renamed from: b, reason: collision with root package name */
    private String f11740b;

    /* renamed from: c, reason: collision with root package name */
    private int f11741c;

    /* renamed from: d, reason: collision with root package name */
    private Map<String, String> f11742d;

    /* renamed from: e, reason: collision with root package name */
    private int f11743e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f11744f;

    /* renamed from: g, reason: collision with root package name */
    private q.a f11745g;

    /* renamed from: h, reason: collision with root package name */
    private com.ironsource.sdk.b f11746h;

    public c(com.ironsource.sdk.b bVar) {
        this(bVar.d(), bVar.e(), bVar.a(), bVar.b());
        this.f11746h = bVar;
    }

    public c(String str, String str2, Map<String, String> map, q.a aVar) {
        this.f11741c = -1;
        this.f11740b = str;
        this.f11739a = str2;
        this.f11742d = map;
        this.f11745g = aVar;
        this.f11743e = 0;
        this.f11744f = false;
        this.f11746h = null;
    }

    public void a() {
        this.f11745g = null;
        Map<String, String> map = this.f11742d;
        if (map != null) {
            map.clear();
        }
        this.f11742d = null;
    }

    public void a(boolean z) {
        this.f11744f = z;
    }

    public boolean a(int i2) {
        return this.f11741c == i2;
    }

    public Map<String, String> b() {
        HashMap hashMap = new HashMap();
        hashMap.put("demandSourceId", this.f11740b);
        hashMap.put("demandSourceName", this.f11739a);
        Map<String, String> map = this.f11742d;
        if (map != null) {
            hashMap.putAll(map);
        }
        return hashMap;
    }

    public synchronized void b(int i2) {
        this.f11743e = i2;
    }

    public com.ironsource.sdk.b c() {
        return this.f11746h;
    }

    public void c(int i2) {
        this.f11741c = i2;
    }

    public boolean d() {
        return this.f11744f;
    }

    public int e() {
        return this.f11743e;
    }

    public String f() {
        return this.f11739a;
    }

    public Map<String, String> g() {
        return this.f11742d;
    }

    public String h() {
        return this.f11740b;
    }

    public q.a i() {
        return this.f11745g;
    }

    public int j() {
        return this.f11741c;
    }

    public boolean k() {
        Map<String, String> map = this.f11742d;
        if (map == null || !map.containsKey("rewarded")) {
            return false;
        }
        return Boolean.parseBoolean(this.f11742d.get("rewarded"));
    }
}
