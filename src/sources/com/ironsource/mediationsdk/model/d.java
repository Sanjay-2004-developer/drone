package com.ironsource.mediationsdk.model;

import android.text.TextUtils;
import java.util.HashSet;

/* loaded from: classes3.dex */
public class d {

    /* renamed from: c, reason: collision with root package name */
    private String f10058c;

    /* renamed from: d, reason: collision with root package name */
    private String f10059d;

    /* renamed from: f, reason: collision with root package name */
    private int f10061f;

    /* renamed from: b, reason: collision with root package name */
    private HashSet<String> f10057b = new HashSet<>();

    /* renamed from: a, reason: collision with root package name */
    private boolean f10056a = false;

    /* renamed from: e, reason: collision with root package name */
    private boolean f10060e = false;

    /* renamed from: g, reason: collision with root package name */
    private boolean f10062g = true;

    public int a() {
        return this.f10061f;
    }

    public void a(int i2) {
        this.f10061f = i2;
    }

    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f10057b.add(str);
    }

    public void a(boolean z) {
        this.f10056a = z;
    }

    public HashSet<String> b() {
        return this.f10057b;
    }

    public void b(String str) {
        this.f10059d = str;
    }

    public void b(boolean z) {
        this.f10062g = z;
    }

    public String c() {
        return this.f10059d;
    }

    public void c(String str) {
        this.f10058c = str;
    }

    public void c(boolean z) {
        this.f10060e = z;
    }

    public String d() {
        return this.f10058c;
    }

    public boolean e() {
        return this.f10060e;
    }

    public boolean f() {
        return this.f10056a;
    }

    public boolean g() {
        return this.f10062g;
    }
}
