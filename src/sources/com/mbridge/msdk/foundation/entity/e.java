package com.mbridge.msdk.foundation.entity;

import java.util.Map;

/* compiled from: DescExceptionData.java */
/* loaded from: classes3.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    private String f13539a;

    /* renamed from: b, reason: collision with root package name */
    private int f13540b;

    /* renamed from: c, reason: collision with root package name */
    private String f13541c;

    /* renamed from: d, reason: collision with root package name */
    private int f13542d;

    /* renamed from: e, reason: collision with root package name */
    private int f13543e = -1;

    /* renamed from: f, reason: collision with root package name */
    private String f13544f;

    /* renamed from: g, reason: collision with root package name */
    private Map<String, String> f13545g;

    public final int a() {
        return this.f13543e;
    }

    public final void a(int i2) {
        this.f13543e = i2;
    }

    public final String b() {
        return this.f13544f;
    }

    public final void a(String str) {
        this.f13544f = str;
    }

    public e(int i2, String str, Map<String, String> map) {
        this.f13540b = i2;
        this.f13541c = str;
        this.f13545g = map;
        g();
    }

    public e(int i2, String str, boolean z) {
        this.f13540b = 0;
        if (z) {
            if (i2 == 200) {
                this.f13540b = 4;
            } else if (i2 == 201) {
                this.f13540b = 7;
            } else if (i2 == 203) {
                this.f13540b = 6;
            } else if (i2 == 205) {
                this.f13540b = 5;
            }
        }
        this.f13541c = str;
        g();
    }

    private void g() {
        try {
            switch (this.f13540b) {
                case 0:
                    this.f13539a = "v3 params invalid";
                    break;
                case 1:
                    this.f13539a = "v3 request error";
                    break;
                case 2:
                    this.f13539a = "v3 time out";
                    break;
                case 3:
                    this.f13539a = "v3 response error";
                    break;
                case 4:
                    this.f13539a = "video download error";
                    break;
                case 5:
                    this.f13539a = "big template download error";
                    break;
                case 6:
                    this.f13539a = "template download error";
                    break;
                case 7:
                    this.f13539a = "endcard template download error";
                    break;
                case 8:
                    this.f13539a = "big template render error";
                    break;
                case 9:
                    this.f13539a = "template render error";
                    break;
                case 10:
                    this.f13539a = " load time out error";
                    break;
                case 11:
                    this.f13539a = " no fill";
                    break;
                case 15:
                    this.f13539a = " isready false error";
                    break;
                case 16:
                    this.f13539a = "current unit is loading";
                    break;
                case 17:
                    this.f13539a = "adn no offer fill";
                    break;
                case 18:
                    this.f13539a = "app already install";
                    break;
                case 19:
                    this.f13539a = "ad over cap ";
                    break;
                case 20:
                    this.f13539a = "load exception";
                    break;
                case 21:
                    this.f13539a = "candidate failed";
                    break;
            }
        } catch (Exception unused) {
            this.f13539a = " unknown error";
        }
    }

    public e(int i2, String str) {
        this.f13540b = i2;
        this.f13541c = str;
        g();
    }

    public final int c() {
        return this.f13540b;
    }

    public final void b(int i2) {
        this.f13540b = i2;
    }

    public final String d() {
        return this.f13541c;
    }

    public final void b(String str) {
        this.f13541c = str;
    }

    public final int e() {
        return this.f13542d;
    }

    public final void c(int i2) {
        this.f13542d = i2;
    }

    public final Map<String, String> f() {
        return this.f13545g;
    }
}
