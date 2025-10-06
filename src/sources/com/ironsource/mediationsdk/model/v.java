package com.ironsource.mediationsdk.model;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes3.dex */
public class v {

    /* renamed from: q, reason: collision with root package name */
    private static final int f10178q = 0;

    /* renamed from: a, reason: collision with root package name */
    private ArrayList<Placement> f10179a;

    /* renamed from: b, reason: collision with root package name */
    private e f10180b;

    /* renamed from: c, reason: collision with root package name */
    private int f10181c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f10182d;

    /* renamed from: e, reason: collision with root package name */
    private int f10183e;

    /* renamed from: f, reason: collision with root package name */
    private int f10184f;

    /* renamed from: g, reason: collision with root package name */
    private int f10185g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f10186h;

    /* renamed from: i, reason: collision with root package name */
    private long f10187i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f10188j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f10189k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f10190l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f10191m;

    /* renamed from: n, reason: collision with root package name */
    private Placement f10192n;

    /* renamed from: o, reason: collision with root package name */
    private com.ironsource.mediationsdk.utils.d f10193o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f10194p;

    public v() {
        this.f10179a = new ArrayList<>();
        this.f10180b = new e();
    }

    public v(int i2, boolean z, int i3, int i4, e eVar, com.ironsource.mediationsdk.utils.d dVar, int i5, boolean z2, boolean z3, long j2, boolean z4, boolean z5, boolean z6, boolean z7) {
        this.f10179a = new ArrayList<>();
        this.f10181c = i2;
        this.f10182d = z;
        this.f10183e = i3;
        this.f10180b = eVar;
        this.f10184f = i4;
        this.f10193o = dVar;
        this.f10185g = i5;
        this.f10194p = z2;
        this.f10186h = z3;
        this.f10187i = j2;
        this.f10188j = z4;
        this.f10189k = z5;
        this.f10190l = z6;
        this.f10191m = z7;
    }

    public Placement a() {
        Iterator<Placement> it = this.f10179a.iterator();
        while (it.hasNext()) {
            Placement next = it.next();
            if (next.getIsDefault()) {
                return next;
            }
        }
        return this.f10192n;
    }

    public Placement a(String str) {
        Iterator<Placement> it = this.f10179a.iterator();
        while (it.hasNext()) {
            Placement next = it.next();
            if (next.getPlacementName().equals(str)) {
                return next;
            }
        }
        return null;
    }

    public void a(Placement placement) {
        if (placement != null) {
            this.f10179a.add(placement);
            if (this.f10192n == null || placement.isPlacementId(0)) {
                this.f10192n = placement;
            }
        }
    }

    public int b() {
        return this.f10185g;
    }

    public int c() {
        return this.f10184f;
    }

    public boolean d() {
        return this.f10194p;
    }

    public ArrayList<Placement> e() {
        return this.f10179a;
    }

    public boolean f() {
        return this.f10188j;
    }

    public int g() {
        return this.f10181c;
    }

    public int h() {
        return this.f10183e;
    }

    public long i() {
        return TimeUnit.SECONDS.toMillis(this.f10183e);
    }

    public boolean j() {
        return this.f10182d;
    }

    public com.ironsource.mediationsdk.utils.d k() {
        return this.f10193o;
    }

    public boolean l() {
        return this.f10186h;
    }

    public long m() {
        return this.f10187i;
    }

    public e n() {
        return this.f10180b;
    }

    public boolean o() {
        return this.f10191m;
    }

    public boolean p() {
        return this.f10190l;
    }

    public boolean q() {
        return this.f10189k;
    }

    public String toString() {
        return "RewardedVideoConfigurations{parallelLoad=" + this.f10181c + ", bidderExclusive=" + this.f10182d + AbstractJsonLexerKt.END_OBJ;
    }
}
