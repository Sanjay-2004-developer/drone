package com.ironsource.mediationsdk.model;

import java.util.ArrayList;
import java.util.Iterator;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes3.dex */
public class h {

    /* renamed from: q, reason: collision with root package name */
    private static final int f10081q = 0;

    /* renamed from: a, reason: collision with root package name */
    private e f10082a;

    /* renamed from: b, reason: collision with root package name */
    private int f10083b;

    /* renamed from: c, reason: collision with root package name */
    private long f10084c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f10085d;

    /* renamed from: e, reason: collision with root package name */
    private ArrayList<i> f10086e;

    /* renamed from: f, reason: collision with root package name */
    private i f10087f;

    /* renamed from: g, reason: collision with root package name */
    private int f10088g;

    /* renamed from: h, reason: collision with root package name */
    private int f10089h;

    /* renamed from: i, reason: collision with root package name */
    private com.ironsource.mediationsdk.utils.d f10090i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f10091j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f10092k;

    /* renamed from: l, reason: collision with root package name */
    private long f10093l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f10094m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f10095n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f10096o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f10097p;

    public h() {
        this.f10082a = new e();
        this.f10086e = new ArrayList<>();
    }

    public h(int i2, long j2, boolean z, e eVar, int i3, com.ironsource.mediationsdk.utils.d dVar, int i4, boolean z2, boolean z3, long j3, boolean z4, boolean z5, boolean z6, boolean z7) {
        this.f10086e = new ArrayList<>();
        this.f10083b = i2;
        this.f10084c = j2;
        this.f10085d = z;
        this.f10082a = eVar;
        this.f10088g = i3;
        this.f10089h = i4;
        this.f10090i = dVar;
        this.f10091j = z2;
        this.f10092k = z3;
        this.f10093l = j3;
        this.f10094m = z4;
        this.f10095n = z5;
        this.f10096o = z6;
        this.f10097p = z7;
    }

    public int a() {
        return this.f10083b;
    }

    public i a(String str) {
        Iterator<i> it = this.f10086e.iterator();
        while (it.hasNext()) {
            i next = it.next();
            if (next.getPlacementName().equals(str)) {
                return next;
            }
        }
        return null;
    }

    public void a(i iVar) {
        if (iVar != null) {
            this.f10086e.add(iVar);
            if (this.f10087f == null || iVar.isPlacementId(0)) {
                this.f10087f = iVar;
            }
        }
    }

    public long b() {
        return this.f10084c;
    }

    public boolean c() {
        return this.f10085d;
    }

    public com.ironsource.mediationsdk.utils.d d() {
        return this.f10090i;
    }

    public boolean e() {
        return this.f10092k;
    }

    public long f() {
        return this.f10093l;
    }

    public int g() {
        return this.f10089h;
    }

    public e h() {
        return this.f10082a;
    }

    public int i() {
        return this.f10088g;
    }

    public i j() {
        Iterator<i> it = this.f10086e.iterator();
        while (it.hasNext()) {
            i next = it.next();
            if (next.getIsDefault()) {
                return next;
            }
        }
        return this.f10087f;
    }

    public boolean k() {
        return this.f10091j;
    }

    public boolean l() {
        return this.f10094m;
    }

    public boolean m() {
        return this.f10097p;
    }

    public boolean n() {
        return this.f10096o;
    }

    public boolean o() {
        return this.f10095n;
    }

    public String toString() {
        return "BannerConfigurations{parallelLoad=" + this.f10083b + ", bidderExclusive=" + this.f10085d + AbstractJsonLexerKt.END_OBJ;
    }
}
