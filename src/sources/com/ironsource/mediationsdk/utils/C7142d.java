package com.ironsource.mediationsdk.utils;

import android.text.TextUtils;
import java.util.ArrayList;

/* renamed from: com.ironsource.mediationsdk.utils.d */
/* loaded from: classes3.dex */
public class C7142d {

    /* renamed from: a */
    private boolean f16751a;

    /* renamed from: b */
    private String f16752b;

    /* renamed from: c */
    private String f16753c;

    /* renamed from: d */
    private String f16754d;

    /* renamed from: e */
    private int f16755e;

    /* renamed from: f */
    private int f16756f;

    /* renamed from: g */
    private int f16757g;

    /* renamed from: h */
    private long f16758h;

    /* renamed from: i */
    private long f16759i;

    /* renamed from: j */
    private long f16760j;

    /* renamed from: k */
    private long f16761k;

    /* renamed from: l */
    private long f16762l;

    /* renamed from: m */
    private boolean f16763m;

    /* renamed from: n */
    private ArrayList<String> f16764n;

    /* renamed from: o */
    private boolean f16765o;

    /* renamed from: p */
    private boolean f16766p;

    /* renamed from: q */
    private int f16767q;

    /* renamed from: r */
    private boolean f16768r;

    public C7142d() {
        this.f16752b = "";
        this.f16753c = "";
        this.f16754d = "";
        this.f16759i = 0L;
        this.f16760j = 0L;
        this.f16761k = 0L;
        this.f16762l = 0L;
        this.f16763m = true;
        this.f16764n = new ArrayList<>();
        this.f16757g = 0;
        this.f16765o = false;
        this.f16766p = false;
        this.f16767q = 1;
    }

    C7142d(String str, String str2, String str3, int i2, int i3, long j2, long j3, long j4, long j5, long j6, boolean z, int i4, boolean z2, boolean z3, boolean z4, int i5, boolean z5) {
        this.f16752b = str;
        this.f16753c = str2;
        this.f16754d = str3;
        this.f16755e = i2;
        this.f16756f = i3;
        this.f16758h = j2;
        this.f16751a = z4;
        this.f16759i = j3;
        this.f16760j = j4;
        this.f16761k = j5;
        this.f16762l = j6;
        this.f16763m = z;
        this.f16757g = i4;
        this.f16764n = new ArrayList<>();
        this.f16765o = z2;
        this.f16766p = z3;
        this.f16767q = i5;
        this.f16768r = z5;
    }

    /* renamed from: a */
    public String m22589a() {
        return this.f16752b;
    }

    /* renamed from: a */
    public String m22590a(boolean z) {
        return z ? this.f16754d : this.f16753c;
    }

    /* renamed from: a */
    public void m22591a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f16764n.add(str);
    }

    /* renamed from: b */
    public long m22592b() {
        return this.f16760j;
    }

    /* renamed from: c */
    public int m22593c() {
        return this.f16756f;
    }

    /* renamed from: d */
    public int m22594d() {
        return this.f16767q;
    }

    /* renamed from: e */
    public boolean m22595e() {
        return this.f16763m;
    }

    /* renamed from: f */
    public ArrayList<String> m22596f() {
        return this.f16764n;
    }

    /* renamed from: g */
    public int m22597g() {
        return this.f16755e;
    }

    /* renamed from: h */
    public boolean m22598h() {
        return this.f16751a;
    }

    /* renamed from: i */
    public int m22599i() {
        return this.f16757g;
    }

    /* renamed from: j */
    public long m22600j() {
        return this.f16761k;
    }

    /* renamed from: k */
    public long m22601k() {
        return this.f16759i;
    }

    /* renamed from: l */
    public long m22602l() {
        return this.f16762l;
    }

    /* renamed from: m */
    public long m22603m() {
        return this.f16758h;
    }

    /* renamed from: n */
    public boolean m22604n() {
        return this.f16765o;
    }

    /* renamed from: o */
    public boolean m22605o() {
        return this.f16766p;
    }

    /* renamed from: p */
    public boolean m22606p() {
        return this.f16768r;
    }
}
