package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;

/* compiled from: Image.java */
/* loaded from: classes2.dex */
public class n {

    /* renamed from: a, reason: collision with root package name */
    private String f6368a;

    /* renamed from: b, reason: collision with root package name */
    private int f6369b;

    /* renamed from: c, reason: collision with root package name */
    private int f6370c;

    /* renamed from: d, reason: collision with root package name */
    private double f6371d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f6372e;

    /* renamed from: f, reason: collision with root package name */
    private String f6373f;

    public String a() {
        return this.f6368a;
    }

    public void a(String str) {
        this.f6368a = str;
    }

    public int b() {
        return this.f6369b;
    }

    public void a(int i2) {
        this.f6369b = i2;
    }

    public int c() {
        return this.f6370c;
    }

    public void b(int i2) {
        this.f6370c = i2;
    }

    public double d() {
        return this.f6371d;
    }

    public boolean e() {
        return !TextUtils.isEmpty(this.f6368a) && this.f6369b > 0 && this.f6370c > 0;
    }

    public boolean f() {
        return this.f6372e;
    }

    public void a(boolean z) {
        this.f6372e = z;
    }

    public String g() {
        return this.f6373f;
    }

    public void b(String str) {
        this.f6373f = str;
    }
}
