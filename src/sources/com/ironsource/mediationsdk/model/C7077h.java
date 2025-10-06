package com.ironsource.mediationsdk.model;

import com.ironsource.mediationsdk.utils.C7142d;
import java.util.ArrayList;
import java.util.Iterator;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* renamed from: com.ironsource.mediationsdk.model.h */
/* loaded from: classes3.dex */
public class C7077h {

    /* renamed from: q */
    private static final int f16198q = 0;

    /* renamed from: a */
    private C7074e f16199a;

    /* renamed from: b */
    private int f16200b;

    /* renamed from: c */
    private long f16201c;

    /* renamed from: d */
    private boolean f16202d;

    /* renamed from: e */
    private ArrayList<C7078i> f16203e;

    /* renamed from: f */
    private C7078i f16204f;

    /* renamed from: g */
    private int f16205g;

    /* renamed from: h */
    private int f16206h;

    /* renamed from: i */
    private C7142d f16207i;

    /* renamed from: j */
    private boolean f16208j;

    /* renamed from: k */
    private boolean f16209k;

    /* renamed from: l */
    private long f16210l;

    /* renamed from: m */
    private boolean f16211m;

    /* renamed from: n */
    private boolean f16212n;

    /* renamed from: o */
    private boolean f16213o;

    /* renamed from: p */
    private boolean f16214p;

    public C7077h() {
        this.f16199a = new C7074e();
        this.f16203e = new ArrayList<>();
    }

    public C7077h(int i2, long j2, boolean z, C7074e c7074e, int i3, C7142d c7142d, int i4, boolean z2, boolean z3, long j3, boolean z4, boolean z5, boolean z6, boolean z7) {
        this.f16203e = new ArrayList<>();
        this.f16200b = i2;
        this.f16201c = j2;
        this.f16202d = z;
        this.f16199a = c7074e;
        this.f16205g = i3;
        this.f16206h = i4;
        this.f16207i = c7142d;
        this.f16208j = z2;
        this.f16209k = z3;
        this.f16210l = j3;
        this.f16211m = z4;
        this.f16212n = z5;
        this.f16213o = z6;
        this.f16214p = z7;
    }

    /* renamed from: a */
    public int m21941a() {
        return this.f16200b;
    }

    /* renamed from: a */
    public C7078i m21942a(String str) {
        Iterator<C7078i> it = this.f16203e.iterator();
        while (it.hasNext()) {
            C7078i next = it.next();
            if (next.getPlacementName().equals(str)) {
                return next;
            }
        }
        return null;
    }

    /* renamed from: a */
    public void m21943a(C7078i c7078i) {
        if (c7078i != null) {
            this.f16203e.add(c7078i);
            if (this.f16204f == null || c7078i.isPlacementId(0)) {
                this.f16204f = c7078i;
            }
        }
    }

    /* renamed from: b */
    public long m21944b() {
        return this.f16201c;
    }

    /* renamed from: c */
    public boolean m21945c() {
        return this.f16202d;
    }

    /* renamed from: d */
    public C7142d m21946d() {
        return this.f16207i;
    }

    /* renamed from: e */
    public boolean m21947e() {
        return this.f16209k;
    }

    /* renamed from: f */
    public long m21948f() {
        return this.f16210l;
    }

    /* renamed from: g */
    public int m21949g() {
        return this.f16206h;
    }

    /* renamed from: h */
    public C7074e m21950h() {
        return this.f16199a;
    }

    /* renamed from: i */
    public int m21951i() {
        return this.f16205g;
    }

    /* renamed from: j */
    public C7078i m21952j() {
        Iterator<C7078i> it = this.f16203e.iterator();
        while (it.hasNext()) {
            C7078i next = it.next();
            if (next.getIsDefault()) {
                return next;
            }
        }
        return this.f16204f;
    }

    /* renamed from: k */
    public boolean m21953k() {
        return this.f16208j;
    }

    /* renamed from: l */
    public boolean m21954l() {
        return this.f16211m;
    }

    /* renamed from: m */
    public boolean m21955m() {
        return this.f16214p;
    }

    /* renamed from: n */
    public boolean m21956n() {
        return this.f16213o;
    }

    /* renamed from: o */
    public boolean m21957o() {
        return this.f16212n;
    }

    public String toString() {
        return "BannerConfigurations{parallelLoad=" + this.f16200b + ", bidderExclusive=" + this.f16202d + AbstractJsonLexerKt.END_OBJ;
    }
}
