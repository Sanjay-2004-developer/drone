package com.ironsource.sdk;

/* loaded from: classes3.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private int f10945a;

    /* renamed from: b, reason: collision with root package name */
    private int f10946b;

    /* renamed from: c, reason: collision with root package name */
    private String f10947c;

    public a() {
        this.f10945a = 0;
        this.f10946b = 0;
        this.f10947c = "";
    }

    public a(int i2, int i3, String str) {
        this.f10945a = i2;
        this.f10946b = i3;
        this.f10947c = str;
    }

    public int a() {
        return this.f10946b;
    }

    public String b() {
        return this.f10947c;
    }

    public int c() {
        return this.f10945a;
    }

    public boolean d() {
        return this.f10946b > 0 && this.f10945a > 0;
    }

    public boolean e() {
        return this.f10946b == 0 && this.f10945a == 0;
    }

    public String toString() {
        return this.f10947c;
    }
}
