package com.ironsource.mediationsdk.model;

import com.ironsource.mediationsdk.utils.C7142d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* renamed from: com.ironsource.mediationsdk.model.v */
/* loaded from: classes3.dex */
public class C7091v {

    /* renamed from: q */
    private static final int f16295q = 0;

    /* renamed from: a */
    private ArrayList<Placement> f16296a;

    /* renamed from: b */
    private C7074e f16297b;

    /* renamed from: c */
    private int f16298c;

    /* renamed from: d */
    private boolean f16299d;

    /* renamed from: e */
    private int f16300e;

    /* renamed from: f */
    private int f16301f;

    /* renamed from: g */
    private int f16302g;

    /* renamed from: h */
    private boolean f16303h;

    /* renamed from: i */
    private long f16304i;

    /* renamed from: j */
    private boolean f16305j;

    /* renamed from: k */
    private boolean f16306k;

    /* renamed from: l */
    private boolean f16307l;

    /* renamed from: m */
    private boolean f16308m;

    /* renamed from: n */
    private Placement f16309n;

    /* renamed from: o */
    private C7142d f16310o;

    /* renamed from: p */
    private boolean f16311p;

    public C7091v() {
        this.f16296a = new ArrayList<>();
        this.f16297b = new C7074e();
    }

    public C7091v(int i2, boolean z, int i3, int i4, C7074e c7074e, C7142d c7142d, int i5, boolean z2, boolean z3, long j2, boolean z4, boolean z5, boolean z6, boolean z7) {
        this.f16296a = new ArrayList<>();
        this.f16298c = i2;
        this.f16299d = z;
        this.f16300e = i3;
        this.f16297b = c7074e;
        this.f16301f = i4;
        this.f16310o = c7142d;
        this.f16302g = i5;
        this.f16311p = z2;
        this.f16303h = z3;
        this.f16304i = j2;
        this.f16305j = z4;
        this.f16306k = z5;
        this.f16307l = z6;
        this.f16308m = z7;
    }

    /* renamed from: a */
    public Placement m22084a() {
        Iterator<Placement> it = this.f16296a.iterator();
        while (it.hasNext()) {
            Placement next = it.next();
            if (next.getIsDefault()) {
                return next;
            }
        }
        return this.f16309n;
    }

    /* renamed from: a */
    public Placement m22085a(String str) {
        Iterator<Placement> it = this.f16296a.iterator();
        while (it.hasNext()) {
            Placement next = it.next();
            if (next.getPlacementName().equals(str)) {
                return next;
            }
        }
        return null;
    }

    /* renamed from: a */
    public void m22086a(Placement placement) {
        if (placement != null) {
            this.f16296a.add(placement);
            if (this.f16309n == null || placement.isPlacementId(0)) {
                this.f16309n = placement;
            }
        }
    }

    /* renamed from: b */
    public int m22087b() {
        return this.f16302g;
    }

    /* renamed from: c */
    public int m22088c() {
        return this.f16301f;
    }

    /* renamed from: d */
    public boolean m22089d() {
        return this.f16311p;
    }

    /* renamed from: e */
    public ArrayList<Placement> m22090e() {
        return this.f16296a;
    }

    /* renamed from: f */
    public boolean m22091f() {
        return this.f16305j;
    }

    /* renamed from: g */
    public int m22092g() {
        return this.f16298c;
    }

    /* renamed from: h */
    public int m22093h() {
        return this.f16300e;
    }

    /* renamed from: i */
    public long m22094i() {
        return TimeUnit.SECONDS.toMillis(this.f16300e);
    }

    /* renamed from: j */
    public boolean m22095j() {
        return this.f16299d;
    }

    /* renamed from: k */
    public C7142d m22096k() {
        return this.f16310o;
    }

    /* renamed from: l */
    public boolean m22097l() {
        return this.f16303h;
    }

    /* renamed from: m */
    public long m22098m() {
        return this.f16304i;
    }

    /* renamed from: n */
    public C7074e m22099n() {
        return this.f16297b;
    }

    /* renamed from: o */
    public boolean m22100o() {
        return this.f16308m;
    }

    /* renamed from: p */
    public boolean m22101p() {
        return this.f16307l;
    }

    /* renamed from: q */
    public boolean m22102q() {
        return this.f16306k;
    }

    public String toString() {
        return "RewardedVideoConfigurations{parallelLoad=" + this.f16298c + ", bidderExclusive=" + this.f16299d + AbstractJsonLexerKt.END_OBJ;
    }
}
