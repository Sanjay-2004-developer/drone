package com.ironsource.environment;

/* loaded from: classes3.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    private String f8940a;

    /* renamed from: b, reason: collision with root package name */
    private String f8941b;

    /* renamed from: c, reason: collision with root package name */
    private int f8942c;

    /* renamed from: d, reason: collision with root package name */
    private String f8943d;

    public h(int i2, String str, String str2, String str3) {
        this.f8942c = i2;
        this.f8941b = str2;
        this.f8940a = str;
        this.f8943d = str3;
    }

    public h(String str, String str2, String str3) {
        this.f8942c = -1;
        this.f8941b = str2;
        this.f8940a = str;
        this.f8943d = str3;
    }

    public void a() {
        f.a(this);
    }

    public String b() {
        return this.f8941b;
    }

    public int c() {
        return this.f8942c;
    }

    public String d() {
        return this.f8943d;
    }

    public String e() {
        return this.f8940a;
    }
}
