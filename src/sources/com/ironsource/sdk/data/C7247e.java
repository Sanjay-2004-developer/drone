package com.ironsource.sdk.data;

/* renamed from: com.ironsource.sdk.data.e */
/* loaded from: classes3.dex */
public class C7247e {

    /* renamed from: c */
    public static final int f18351c = 1001;

    /* renamed from: a */
    private String f18352a;

    /* renamed from: b */
    private int f18353b;

    public C7247e(int i2, String str) {
        this.f18353b = i2;
        this.f18352a = str == null ? "" : str;
    }

    /* renamed from: a */
    public int m23524a() {
        return this.f18353b;
    }

    /* renamed from: b */
    public String m23525b() {
        return this.f18352a;
    }

    public String toString() {
        return "error - code:" + this.f18353b + ", message:" + this.f18352a;
    }
}
