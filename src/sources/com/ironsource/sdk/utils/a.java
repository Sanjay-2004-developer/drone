package com.ironsource.sdk.utils;

import android.content.Context;

/* loaded from: classes3.dex */
public class a {

    /* renamed from: g, reason: collision with root package name */
    private static a f11966g;

    /* renamed from: a, reason: collision with root package name */
    private String f11967a = com.ironsource.services.a.k();

    /* renamed from: b, reason: collision with root package name */
    private String f11968b = com.ironsource.services.a.j();

    /* renamed from: c, reason: collision with root package name */
    private String f11969c = com.ironsource.services.a.l();

    /* renamed from: d, reason: collision with root package name */
    private String f11970d = com.ironsource.services.a.c();

    /* renamed from: e, reason: collision with root package name */
    private int f11971e = com.ironsource.services.a.b();

    /* renamed from: f, reason: collision with root package name */
    private String f11972f;

    private a(Context context) {
        this.f11972f = com.ironsource.services.a.x(context);
    }

    public static a b(Context context) {
        if (f11966g == null) {
            f11966g = new a(context);
        }
        return f11966g;
    }

    public static void g() {
        f11966g = null;
    }

    public float a(Context context) {
        return com.ironsource.services.a.B(context);
    }

    public int a() {
        return this.f11971e;
    }

    public String b() {
        return this.f11972f;
    }

    public String c() {
        return this.f11968b;
    }

    public String d() {
        return this.f11967a;
    }

    public String e() {
        return this.f11969c;
    }

    public String f() {
        return this.f11970d;
    }
}
