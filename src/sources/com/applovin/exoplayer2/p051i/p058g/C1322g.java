package com.applovin.exoplayer2.p051i.p058g;

import android.text.Layout;

/* renamed from: com.applovin.exoplayer2.i.g.g */
/* loaded from: classes.dex */
final class C1322g {

    /* renamed from: Qc */
    private int f4653Qc;

    /* renamed from: RE */
    private float f4654RE;

    /* renamed from: SK */
    private String f4655SK;

    /* renamed from: SL */
    private int f4656SL;

    /* renamed from: SM */
    private boolean f4657SM;

    /* renamed from: SN */
    private boolean f4658SN;

    /* renamed from: SW */
    private Layout.Alignment f4665SW;

    /* renamed from: SX */
    private Layout.Alignment f4666SX;

    /* renamed from: SZ */
    private C1317b f4668SZ;

    /* renamed from: do */
    private String f4670do;

    /* renamed from: SQ */
    private int f4659SQ = -1;

    /* renamed from: SR */
    private int f4660SR = -1;

    /* renamed from: SS */
    private int f4661SS = -1;
    private int italic = -1;

    /* renamed from: ST */
    private int f4662ST = -1;

    /* renamed from: SU */
    private int f4663SU = -1;

    /* renamed from: SV */
    private int f4664SV = -1;

    /* renamed from: SY */
    private int f4667SY = -1;

    /* renamed from: Ta */
    private float f4669Ta = Float.MAX_VALUE;

    /* renamed from: mH */
    public int m5395mH() {
        int i2 = this.f4661SS;
        if (i2 == -1 && this.italic == -1) {
            return -1;
        }
        return (i2 == 1 ? 1 : 0) | (this.italic == 1 ? 2 : 0);
    }

    /* renamed from: mI */
    public boolean m5396mI() {
        return this.f4659SQ == 1;
    }

    /* renamed from: S */
    public C1322g m5379S(boolean z) {
        this.f4659SQ = z ? 1 : 0;
        return this;
    }

    /* renamed from: mJ */
    public boolean m5397mJ() {
        return this.f4660SR == 1;
    }

    /* renamed from: T */
    public C1322g m5380T(boolean z) {
        this.f4660SR = z ? 1 : 0;
        return this;
    }

    /* renamed from: U */
    public C1322g m5381U(boolean z) {
        this.f4661SS = z ? 1 : 0;
        return this;
    }

    /* renamed from: V */
    public C1322g m5382V(boolean z) {
        this.italic = z ? 1 : 0;
        return this;
    }

    /* renamed from: mK */
    public String m5398mK() {
        return this.f4655SK;
    }

    /* renamed from: au */
    public C1322g m5385au(String str) {
        this.f4655SK = str;
        return this;
    }

    /* renamed from: mL */
    public int m5399mL() {
        if (!this.f4657SM) {
            throw new IllegalStateException("Font color has not been defined.");
        }
        return this.f4656SL;
    }

    /* renamed from: eD */
    public C1322g m5390eD(int i2) {
        this.f4656SL = i2;
        this.f4657SM = true;
        return this;
    }

    /* renamed from: mM */
    public boolean m5400mM() {
        return this.f4657SM;
    }

    /* renamed from: mN */
    public int m5401mN() {
        if (!this.f4658SN) {
            throw new IllegalStateException("Background color has not been defined.");
        }
        return this.f4653Qc;
    }

    /* renamed from: eE */
    public C1322g m5391eE(int i2) {
        this.f4653Qc = i2;
        this.f4658SN = true;
        return this;
    }

    /* renamed from: mO */
    public boolean m5402mO() {
        return this.f4658SN;
    }

    /* renamed from: s */
    public C1322g m5413s(float f2) {
        this.f4669Ta = f2;
        return this;
    }

    /* renamed from: mP */
    public float m5403mP() {
        return this.f4669Ta;
    }

    /* renamed from: b */
    public C1322g m5387b(C1322g c1322g) {
        return m5378a(c1322g, true);
    }

    /* renamed from: a */
    private C1322g m5378a(C1322g c1322g, boolean z) {
        int i2;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (c1322g != null) {
            if (!this.f4657SM && c1322g.f4657SM) {
                m5390eD(c1322g.f4656SL);
            }
            if (this.f4661SS == -1) {
                this.f4661SS = c1322g.f4661SS;
            }
            if (this.italic == -1) {
                this.italic = c1322g.italic;
            }
            if (this.f4655SK == null && (str = c1322g.f4655SK) != null) {
                this.f4655SK = str;
            }
            if (this.f4659SQ == -1) {
                this.f4659SQ = c1322g.f4659SQ;
            }
            if (this.f4660SR == -1) {
                this.f4660SR = c1322g.f4660SR;
            }
            if (this.f4664SV == -1) {
                this.f4664SV = c1322g.f4664SV;
            }
            if (this.f4665SW == null && (alignment2 = c1322g.f4665SW) != null) {
                this.f4665SW = alignment2;
            }
            if (this.f4666SX == null && (alignment = c1322g.f4666SX) != null) {
                this.f4666SX = alignment;
            }
            if (this.f4667SY == -1) {
                this.f4667SY = c1322g.f4667SY;
            }
            if (this.f4662ST == -1) {
                this.f4662ST = c1322g.f4662ST;
                this.f4654RE = c1322g.f4654RE;
            }
            if (this.f4668SZ == null) {
                this.f4668SZ = c1322g.f4668SZ;
            }
            if (this.f4669Ta == Float.MAX_VALUE) {
                this.f4669Ta = c1322g.f4669Ta;
            }
            if (z && !this.f4658SN && c1322g.f4658SN) {
                m5391eE(c1322g.f4653Qc);
            }
            if (z && this.f4663SU == -1 && (i2 = c1322g.f4663SU) != -1) {
                this.f4663SU = i2;
            }
        }
        return this;
    }

    /* renamed from: av */
    public C1322g m5386av(String str) {
        this.f4670do = str;
        return this;
    }

    /* renamed from: mQ */
    public String m5404mQ() {
        return this.f4670do;
    }

    /* renamed from: eF */
    public C1322g m5392eF(int i2) {
        this.f4663SU = i2;
        return this;
    }

    /* renamed from: mR */
    public int m5405mR() {
        return this.f4663SU;
    }

    /* renamed from: eG */
    public C1322g m5393eG(int i2) {
        this.f4664SV = i2;
        return this;
    }

    /* renamed from: mS */
    public int m5406mS() {
        return this.f4664SV;
    }

    /* renamed from: mT */
    public Layout.Alignment m5407mT() {
        return this.f4665SW;
    }

    /* renamed from: c */
    public C1322g m5388c(Layout.Alignment alignment) {
        this.f4665SW = alignment;
        return this;
    }

    /* renamed from: mU */
    public Layout.Alignment m5408mU() {
        return this.f4666SX;
    }

    /* renamed from: d */
    public C1322g m5389d(Layout.Alignment alignment) {
        this.f4666SX = alignment;
        return this;
    }

    /* renamed from: mV */
    public boolean m5409mV() {
        return this.f4667SY == 1;
    }

    /* renamed from: W */
    public C1322g m5383W(boolean z) {
        this.f4667SY = z ? 1 : 0;
        return this;
    }

    /* renamed from: mW */
    public C1317b m5410mW() {
        return this.f4668SZ;
    }

    /* renamed from: a */
    public C1322g m5384a(C1317b c1317b) {
        this.f4668SZ = c1317b;
        return this;
    }

    /* renamed from: t */
    public C1322g m5414t(float f2) {
        this.f4654RE = f2;
        return this;
    }

    /* renamed from: eH */
    public C1322g m5394eH(int i2) {
        this.f4662ST = i2;
        return this;
    }

    /* renamed from: mX */
    public int m5411mX() {
        return this.f4662ST;
    }

    /* renamed from: mY */
    public float m5412mY() {
        return this.f4654RE;
    }
}
