package com.ironsource.mediationsdk.utils;

import android.text.TextUtils;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private boolean f10593a;

    /* renamed from: b, reason: collision with root package name */
    private String f10594b;

    /* renamed from: c, reason: collision with root package name */
    private String f10595c;

    /* renamed from: d, reason: collision with root package name */
    private String f10596d;

    /* renamed from: e, reason: collision with root package name */
    private int f10597e;

    /* renamed from: f, reason: collision with root package name */
    private int f10598f;

    /* renamed from: g, reason: collision with root package name */
    private int f10599g;

    /* renamed from: h, reason: collision with root package name */
    private long f10600h;

    /* renamed from: i, reason: collision with root package name */
    private long f10601i;

    /* renamed from: j, reason: collision with root package name */
    private long f10602j;

    /* renamed from: k, reason: collision with root package name */
    private long f10603k;

    /* renamed from: l, reason: collision with root package name */
    private long f10604l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f10605m;

    /* renamed from: n, reason: collision with root package name */
    private ArrayList<String> f10606n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f10607o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f10608p;

    /* renamed from: q, reason: collision with root package name */
    private int f10609q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f10610r;

    public d() {
        this.f10594b = "";
        this.f10595c = "";
        this.f10596d = "";
        this.f10601i = 0L;
        this.f10602j = 0L;
        this.f10603k = 0L;
        this.f10604l = 0L;
        this.f10605m = true;
        this.f10606n = new ArrayList<>();
        this.f10599g = 0;
        this.f10607o = false;
        this.f10608p = false;
        this.f10609q = 1;
    }

    d(String str, String str2, String str3, int i2, int i3, long j2, long j3, long j4, long j5, long j6, boolean z, int i4, boolean z2, boolean z3, boolean z4, int i5, boolean z5) {
        this.f10594b = str;
        this.f10595c = str2;
        this.f10596d = str3;
        this.f10597e = i2;
        this.f10598f = i3;
        this.f10600h = j2;
        this.f10593a = z4;
        this.f10601i = j3;
        this.f10602j = j4;
        this.f10603k = j5;
        this.f10604l = j6;
        this.f10605m = z;
        this.f10599g = i4;
        this.f10606n = new ArrayList<>();
        this.f10607o = z2;
        this.f10608p = z3;
        this.f10609q = i5;
        this.f10610r = z5;
    }

    public String a() {
        return this.f10594b;
    }

    public String a(boolean z) {
        return z ? this.f10596d : this.f10595c;
    }

    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f10606n.add(str);
    }

    public long b() {
        return this.f10602j;
    }

    public int c() {
        return this.f10598f;
    }

    public int d() {
        return this.f10609q;
    }

    public boolean e() {
        return this.f10605m;
    }

    public ArrayList<String> f() {
        return this.f10606n;
    }

    public int g() {
        return this.f10597e;
    }

    public boolean h() {
        return this.f10593a;
    }

    public int i() {
        return this.f10599g;
    }

    public long j() {
        return this.f10603k;
    }

    public long k() {
        return this.f10601i;
    }

    public long l() {
        return this.f10604l;
    }

    public long m() {
        return this.f10600h;
    }

    public boolean n() {
        return this.f10607o;
    }

    public boolean o() {
        return this.f10608p;
    }

    public boolean p() {
        return this.f10610r;
    }
}
