package com.ironsource.mediationsdk.model;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes3.dex */
public class m {

    /* renamed from: p, reason: collision with root package name */
    private static final int f10118p = 0;

    /* renamed from: a, reason: collision with root package name */
    private ArrayList<InterstitialPlacement> f10119a;

    /* renamed from: b, reason: collision with root package name */
    private e f10120b;

    /* renamed from: c, reason: collision with root package name */
    private int f10121c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f10122d;

    /* renamed from: e, reason: collision with root package name */
    private int f10123e;

    /* renamed from: f, reason: collision with root package name */
    private int f10124f;

    /* renamed from: g, reason: collision with root package name */
    private com.ironsource.mediationsdk.utils.d f10125g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f10126h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f10127i;

    /* renamed from: j, reason: collision with root package name */
    private long f10128j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f10129k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f10130l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f10131m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f10132n;

    /* renamed from: o, reason: collision with root package name */
    private InterstitialPlacement f10133o;

    public m() {
        this.f10119a = new ArrayList<>();
        this.f10120b = new e();
    }

    public m(int i2, boolean z, int i3, e eVar, com.ironsource.mediationsdk.utils.d dVar, int i4, boolean z2, boolean z3, long j2, boolean z4, boolean z5, boolean z6, boolean z7) {
        this.f10119a = new ArrayList<>();
        this.f10121c = i2;
        this.f10122d = z;
        this.f10123e = i3;
        this.f10120b = eVar;
        this.f10125g = dVar;
        this.f10129k = z4;
        this.f10130l = z5;
        this.f10124f = i4;
        this.f10126h = z2;
        this.f10127i = z3;
        this.f10128j = j2;
        this.f10131m = z6;
        this.f10132n = z7;
    }

    public InterstitialPlacement a() {
        Iterator<InterstitialPlacement> it = this.f10119a.iterator();
        while (it.hasNext()) {
            InterstitialPlacement next = it.next();
            if (next.getIsDefault()) {
                return next;
            }
        }
        return this.f10133o;
    }

    public InterstitialPlacement a(String str) {
        Iterator<InterstitialPlacement> it = this.f10119a.iterator();
        while (it.hasNext()) {
            InterstitialPlacement next = it.next();
            if (next.getPlacementName().equals(str)) {
                return next;
            }
        }
        return null;
    }

    public void a(InterstitialPlacement interstitialPlacement) {
        if (interstitialPlacement != null) {
            this.f10119a.add(interstitialPlacement);
            if (this.f10133o == null || interstitialPlacement.isPlacementId(0)) {
                this.f10133o = interstitialPlacement;
            }
        }
    }

    public int b() {
        return this.f10124f;
    }

    public int c() {
        return this.f10121c;
    }

    public int d() {
        return this.f10123e;
    }

    public long e() {
        return TimeUnit.SECONDS.toMillis(this.f10123e);
    }

    public boolean f() {
        return this.f10122d;
    }

    public com.ironsource.mediationsdk.utils.d g() {
        return this.f10125g;
    }

    public boolean h() {
        return this.f10127i;
    }

    public long i() {
        return this.f10128j;
    }

    public e j() {
        return this.f10120b;
    }

    public boolean k() {
        return this.f10126h;
    }

    public boolean l() {
        return this.f10129k;
    }

    public boolean m() {
        return this.f10132n;
    }

    public boolean n() {
        return this.f10131m;
    }

    public boolean o() {
        return this.f10130l;
    }

    public String toString() {
        return "InterstitialConfigurations{parallelLoad=" + this.f10121c + ", bidderExclusive=" + this.f10122d + AbstractJsonLexerKt.END_OBJ;
    }
}
