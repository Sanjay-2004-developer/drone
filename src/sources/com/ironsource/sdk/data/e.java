package com.ironsource.sdk.data;

/* loaded from: classes3.dex */
public class e {

    /* renamed from: c, reason: collision with root package name */
    public static final int f11775c = 1001;

    /* renamed from: a, reason: collision with root package name */
    private String f11776a;

    /* renamed from: b, reason: collision with root package name */
    private int f11777b;

    public e(int i2, String str) {
        this.f11777b = i2;
        this.f11776a = str == null ? "" : str;
    }

    public int a() {
        return this.f11777b;
    }

    public String b() {
        return this.f11776a;
    }

    public String toString() {
        return "error - code:" + this.f11777b + ", message:" + this.f11776a;
    }
}
