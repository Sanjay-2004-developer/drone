package com.applovin.exoplayer2;

import com.applovin.exoplayer2.common.p025a.AbstractC0992s;
import com.applovin.exoplayer2.p040g.C1212a;
import com.applovin.exoplayer2.p048h.C1259ad;
import com.applovin.exoplayer2.p048h.InterfaceC1277p;
import com.applovin.exoplayer2.p061j.C1352k;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.util.List;

/* renamed from: com.applovin.exoplayer2.al */
/* loaded from: classes.dex */
final class C0894al {

    /* renamed from: gq */
    private static final InterfaceC1277p.a f1780gq = new InterfaceC1277p.a(new Object());

    /* renamed from: aW */
    public final boolean f1781aW;

    /* renamed from: cD */
    public final boolean f1782cD;

    /* renamed from: cO */
    public volatile long f1783cO;

    /* renamed from: ci */
    public final AbstractC0935ba f1784ci;

    /* renamed from: dc */
    public final InterfaceC1277p.a f1785dc;

    /* renamed from: de */
    public final long f1786de;

    /* renamed from: fB */
    public final C1259ad f1787fB;

    /* renamed from: fC */
    public final C1352k f1788fC;

    /* renamed from: gA */
    public volatile long f1789gA;

    /* renamed from: gB */
    public volatile long f1790gB;

    /* renamed from: gr */
    public final long f1791gr;

    /* renamed from: gs */
    public final int f1792gs;

    /* renamed from: gt */
    public final C1446p f1793gt;

    /* renamed from: gu */
    public final List<C1212a> f1794gu;

    /* renamed from: gv */
    public final InterfaceC1277p.a f1795gv;

    /* renamed from: gw */
    public final boolean f1796gw;

    /* renamed from: gx */
    public final int f1797gx;

    /* renamed from: gy */
    public final C0895am f1798gy;

    /* renamed from: gz */
    public final boolean f1799gz;

    /* renamed from: a */
    public static C0894al m2655a(C1352k c1352k) {
        AbstractC0935ba abstractC0935ba = AbstractC0935ba.f2223iw;
        InterfaceC1277p.a aVar = f1780gq;
        return new C0894al(abstractC0935ba, aVar, C7963C.TIME_UNSET, 0L, 1, null, false, C1259ad.f4125NG, c1352k, AbstractC0992s.m3514ga(), aVar, false, 0, C0895am.f1801gC, 0L, 0L, 0L, false, false);
    }

    public C0894al(AbstractC0935ba abstractC0935ba, InterfaceC1277p.a aVar, long j2, long j3, int i2, C1446p c1446p, boolean z, C1259ad c1259ad, C1352k c1352k, List<C1212a> list, InterfaceC1277p.a aVar2, boolean z2, int i3, C0895am c0895am, long j4, long j5, long j6, boolean z3, boolean z4) {
        this.f1784ci = abstractC0935ba;
        this.f1785dc = aVar;
        this.f1786de = j2;
        this.f1791gr = j3;
        this.f1792gs = i2;
        this.f1793gt = c1446p;
        this.f1781aW = z;
        this.f1787fB = c1259ad;
        this.f1788fC = c1352k;
        this.f1794gu = list;
        this.f1795gv = aVar2;
        this.f1796gw = z2;
        this.f1797gx = i3;
        this.f1798gy = c0895am;
        this.f1789gA = j4;
        this.f1790gB = j5;
        this.f1783cO = j6;
        this.f1782cD = z3;
        this.f1799gz = z4;
    }

    /* renamed from: cB */
    public static InterfaceC1277p.a m2656cB() {
        return f1780gq;
    }

    /* renamed from: a */
    public C0894al m2658a(InterfaceC1277p.a aVar, long j2, long j3, long j4, long j5, C1259ad c1259ad, C1352k c1352k, List<C1212a> list) {
        return new C0894al(this.f1784ci, aVar, j3, j4, this.f1792gs, this.f1793gt, this.f1781aW, c1259ad, c1352k, list, this.f1795gv, this.f1796gw, this.f1797gx, this.f1798gy, this.f1789gA, j5, j2, this.f1782cD, this.f1799gz);
    }

    /* renamed from: c */
    public C0894al m2661c(AbstractC0935ba abstractC0935ba) {
        return new C0894al(abstractC0935ba, this.f1785dc, this.f1786de, this.f1791gr, this.f1792gs, this.f1793gt, this.f1781aW, this.f1787fB, this.f1788fC, this.f1794gu, this.f1795gv, this.f1796gw, this.f1797gx, this.f1798gy, this.f1789gA, this.f1790gB, this.f1783cO, this.f1782cD, this.f1799gz);
    }

    /* renamed from: W */
    public C0894al m2657W(int i2) {
        return new C0894al(this.f1784ci, this.f1785dc, this.f1786de, this.f1791gr, i2, this.f1793gt, this.f1781aW, this.f1787fB, this.f1788fC, this.f1794gu, this.f1795gv, this.f1796gw, this.f1797gx, this.f1798gy, this.f1789gA, this.f1790gB, this.f1783cO, this.f1782cD, this.f1799gz);
    }

    /* renamed from: a */
    public C0894al m2659a(C1446p c1446p) {
        return new C0894al(this.f1784ci, this.f1785dc, this.f1786de, this.f1791gr, this.f1792gs, c1446p, this.f1781aW, this.f1787fB, this.f1788fC, this.f1794gu, this.f1795gv, this.f1796gw, this.f1797gx, this.f1798gy, this.f1789gA, this.f1790gB, this.f1783cO, this.f1782cD, this.f1799gz);
    }

    /* renamed from: t */
    public C0894al m2664t(boolean z) {
        return new C0894al(this.f1784ci, this.f1785dc, this.f1786de, this.f1791gr, this.f1792gs, this.f1793gt, z, this.f1787fB, this.f1788fC, this.f1794gu, this.f1795gv, this.f1796gw, this.f1797gx, this.f1798gy, this.f1789gA, this.f1790gB, this.f1783cO, this.f1782cD, this.f1799gz);
    }

    /* renamed from: b */
    public C0894al m2660b(InterfaceC1277p.a aVar) {
        return new C0894al(this.f1784ci, this.f1785dc, this.f1786de, this.f1791gr, this.f1792gs, this.f1793gt, this.f1781aW, this.f1787fB, this.f1788fC, this.f1794gu, aVar, this.f1796gw, this.f1797gx, this.f1798gy, this.f1789gA, this.f1790gB, this.f1783cO, this.f1782cD, this.f1799gz);
    }

    /* renamed from: c */
    public C0894al m2662c(boolean z, int i2) {
        return new C0894al(this.f1784ci, this.f1785dc, this.f1786de, this.f1791gr, this.f1792gs, this.f1793gt, this.f1781aW, this.f1787fB, this.f1788fC, this.f1794gu, this.f1795gv, z, i2, this.f1798gy, this.f1789gA, this.f1790gB, this.f1783cO, this.f1782cD, this.f1799gz);
    }

    /* renamed from: d */
    public C0894al m2663d(C0895am c0895am) {
        return new C0894al(this.f1784ci, this.f1785dc, this.f1786de, this.f1791gr, this.f1792gs, this.f1793gt, this.f1781aW, this.f1787fB, this.f1788fC, this.f1794gu, this.f1795gv, this.f1796gw, this.f1797gx, c0895am, this.f1789gA, this.f1790gB, this.f1783cO, this.f1782cD, this.f1799gz);
    }

    /* renamed from: u */
    public C0894al m2665u(boolean z) {
        return new C0894al(this.f1784ci, this.f1785dc, this.f1786de, this.f1791gr, this.f1792gs, this.f1793gt, this.f1781aW, this.f1787fB, this.f1788fC, this.f1794gu, this.f1795gv, this.f1796gw, this.f1797gx, this.f1798gy, this.f1789gA, this.f1790gB, this.f1783cO, z, this.f1799gz);
    }

    /* renamed from: v */
    public C0894al m2666v(boolean z) {
        return new C0894al(this.f1784ci, this.f1785dc, this.f1786de, this.f1791gr, this.f1792gs, this.f1793gt, this.f1781aW, this.f1787fB, this.f1788fC, this.f1794gu, this.f1795gv, this.f1796gw, this.f1797gx, this.f1798gy, this.f1789gA, this.f1790gB, this.f1783cO, this.f1782cD, z);
    }
}
