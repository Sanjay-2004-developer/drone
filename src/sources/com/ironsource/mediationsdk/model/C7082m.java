package com.ironsource.mediationsdk.model;

import com.ironsource.mediationsdk.utils.C7142d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* renamed from: com.ironsource.mediationsdk.model.m */
/* loaded from: classes3.dex */
public class C7082m {

    /* renamed from: p */
    private static final int f16235p = 0;

    /* renamed from: a */
    private ArrayList<InterstitialPlacement> f16236a;

    /* renamed from: b */
    private C7074e f16237b;

    /* renamed from: c */
    private int f16238c;

    /* renamed from: d */
    private boolean f16239d;

    /* renamed from: e */
    private int f16240e;

    /* renamed from: f */
    private int f16241f;

    /* renamed from: g */
    private C7142d f16242g;

    /* renamed from: h */
    private boolean f16243h;

    /* renamed from: i */
    private boolean f16244i;

    /* renamed from: j */
    private long f16245j;

    /* renamed from: k */
    private boolean f16246k;

    /* renamed from: l */
    private boolean f16247l;

    /* renamed from: m */
    private boolean f16248m;

    /* renamed from: n */
    private boolean f16249n;

    /* renamed from: o */
    private InterstitialPlacement f16250o;

    public C7082m() {
        this.f16236a = new ArrayList<>();
        this.f16237b = new C7074e();
    }

    public C7082m(int i2, boolean z, int i3, C7074e c7074e, C7142d c7142d, int i4, boolean z2, boolean z3, long j2, boolean z4, boolean z5, boolean z6, boolean z7) {
        this.f16236a = new ArrayList<>();
        this.f16238c = i2;
        this.f16239d = z;
        this.f16240e = i3;
        this.f16237b = c7074e;
        this.f16242g = c7142d;
        this.f16246k = z4;
        this.f16247l = z5;
        this.f16241f = i4;
        this.f16243h = z2;
        this.f16244i = z3;
        this.f16245j = j2;
        this.f16248m = z6;
        this.f16249n = z7;
    }

    /* renamed from: a */
    public InterstitialPlacement m22011a() {
        Iterator<InterstitialPlacement> it = this.f16236a.iterator();
        while (it.hasNext()) {
            InterstitialPlacement next = it.next();
            if (next.getIsDefault()) {
                return next;
            }
        }
        return this.f16250o;
    }

    /* renamed from: a */
    public InterstitialPlacement m22012a(String str) {
        Iterator<InterstitialPlacement> it = this.f16236a.iterator();
        while (it.hasNext()) {
            InterstitialPlacement next = it.next();
            if (next.getPlacementName().equals(str)) {
                return next;
            }
        }
        return null;
    }

    /* renamed from: a */
    public void m22013a(InterstitialPlacement interstitialPlacement) {
        if (interstitialPlacement != null) {
            this.f16236a.add(interstitialPlacement);
            if (this.f16250o == null || interstitialPlacement.isPlacementId(0)) {
                this.f16250o = interstitialPlacement;
            }
        }
    }

    /* renamed from: b */
    public int m22014b() {
        return this.f16241f;
    }

    /* renamed from: c */
    public int m22015c() {
        return this.f16238c;
    }

    /* renamed from: d */
    public int m22016d() {
        return this.f16240e;
    }

    /* renamed from: e */
    public long m22017e() {
        return TimeUnit.SECONDS.toMillis(this.f16240e);
    }

    /* renamed from: f */
    public boolean m22018f() {
        return this.f16239d;
    }

    /* renamed from: g */
    public C7142d m22019g() {
        return this.f16242g;
    }

    /* renamed from: h */
    public boolean m22020h() {
        return this.f16244i;
    }

    /* renamed from: i */
    public long m22021i() {
        return this.f16245j;
    }

    /* renamed from: j */
    public C7074e m22022j() {
        return this.f16237b;
    }

    /* renamed from: k */
    public boolean m22023k() {
        return this.f16243h;
    }

    /* renamed from: l */
    public boolean m22024l() {
        return this.f16246k;
    }

    /* renamed from: m */
    public boolean m22025m() {
        return this.f16249n;
    }

    /* renamed from: n */
    public boolean m22026n() {
        return this.f16248m;
    }

    /* renamed from: o */
    public boolean m22027o() {
        return this.f16247l;
    }

    public String toString() {
        return "InterstitialConfigurations{parallelLoad=" + this.f16238c + ", bidderExclusive=" + this.f16239d + AbstractJsonLexerKt.END_OBJ;
    }
}
