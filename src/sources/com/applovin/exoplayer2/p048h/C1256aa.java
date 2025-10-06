package com.applovin.exoplayer2.p048h;

import android.net.Uri;
import com.applovin.exoplayer2.AbstractC0935ba;
import com.applovin.exoplayer2.C0884ab;
import com.applovin.exoplayer2.p063l.C1383a;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;

/* renamed from: com.applovin.exoplayer2.h.aa */
/* loaded from: classes.dex */
public final class C1256aa extends AbstractC0935ba {

    /* renamed from: Nv */
    private static final Object f4103Nv = new Object();

    /* renamed from: Nw */
    private static final C0884ab f4104Nw = new C0884ab.b().m2458n("SinglePeriodTimeline").m2455b(Uri.EMPTY).m2456bV();

    /* renamed from: NA */
    private final long f4105NA;

    /* renamed from: NB */
    private final boolean f4106NB;

    /* renamed from: Nx */
    private final long f4107Nx;

    /* renamed from: Ny */
    private final long f4108Ny;

    /* renamed from: Nz */
    private final long f4109Nz;

    /* renamed from: eb */
    private final C0884ab.e f4110eb;

    /* renamed from: gL */
    private final C0884ab f4111gL;

    /* renamed from: iI */
    private final Object f4112iI;

    /* renamed from: iJ */
    private final long f4113iJ;

    /* renamed from: iK */
    private final long f4114iK;

    /* renamed from: iL */
    private final long f4115iL;

    /* renamed from: iM */
    private final boolean f4116iM;

    /* renamed from: iN */
    private final boolean f4117iN;

    @Override // com.applovin.exoplayer2.AbstractC0935ba
    /* renamed from: cP */
    public int mo2748cP() {
        return 1;
    }

    @Override // com.applovin.exoplayer2.AbstractC0935ba
    /* renamed from: cQ */
    public int mo2749cQ() {
        return 1;
    }

    public C1256aa(long j2, boolean z, boolean z2, boolean z3, Object obj, C0884ab c0884ab) {
        this(j2, j2, 0L, 0L, z, z2, z3, obj, c0884ab);
    }

    public C1256aa(long j2, long j3, long j4, long j5, boolean z, boolean z2, boolean z3, Object obj, C0884ab c0884ab) {
        this(C7963C.TIME_UNSET, C7963C.TIME_UNSET, C7963C.TIME_UNSET, j2, j3, j4, j5, z, z2, false, obj, c0884ab, z3 ? c0884ab.f1587eb : null);
    }

    public C1256aa(long j2, long j3, long j4, long j5, long j6, long j7, long j8, boolean z, boolean z2, boolean z3, Object obj, C0884ab c0884ab, C0884ab.e eVar) {
        this.f4113iJ = j2;
        this.f4114iK = j3;
        this.f4115iL = j4;
        this.f4107Nx = j5;
        this.f4108Ny = j6;
        this.f4109Nz = j7;
        this.f4105NA = j8;
        this.f4116iM = z;
        this.f4117iN = z2;
        this.f4106NB = z3;
        this.f4112iI = obj;
        this.f4111gL = (C0884ab) C1383a.checkNotNull(c0884ab);
        this.f4110eb = eVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x002b, code lost:
    
        if (r1 > r3) goto L10;
     */
    @Override // com.applovin.exoplayer2.AbstractC0935ba
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.applovin.exoplayer2.AbstractC0935ba.c mo2218a(int r30, com.applovin.exoplayer2.AbstractC0935ba.c r31, long r32) {
        /*
            r29 = this;
            r0 = r29
            r1 = 0
            r2 = 1
            r3 = r30
            com.applovin.exoplayer2.p063l.C1383a.m5794h(r3, r1, r2)
            long r1 = r0.f4105NA
            boolean r3 = r0.f4117iN
            if (r3 == 0) goto L2e
            boolean r3 = r0.f4106NB
            if (r3 != 0) goto L2e
            r3 = 0
            int r5 = (r32 > r3 ? 1 : (r32 == r3 ? 0 : -1))
            if (r5 == 0) goto L2e
            long r3 = r0.f4108Ny
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 != 0) goto L27
        L24:
            r21 = r5
            goto L30
        L27:
            long r1 = r1 + r32
            int r7 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r7 <= 0) goto L2e
            goto L24
        L2e:
            r21 = r1
        L30:
            java.lang.Object r9 = com.applovin.exoplayer2.AbstractC0935ba.c.f2237iF
            com.applovin.exoplayer2.ab r10 = r0.f4111gL
            java.lang.Object r11 = r0.f4112iI
            long r12 = r0.f4113iJ
            long r14 = r0.f4114iK
            long r1 = r0.f4115iL
            r16 = r1
            boolean r1 = r0.f4116iM
            r18 = r1
            boolean r1 = r0.f4117iN
            r19 = r1
            com.applovin.exoplayer2.ab$e r1 = r0.f4110eb
            r20 = r1
            long r1 = r0.f4108Ny
            r23 = r1
            r25 = 0
            r26 = 0
            long r1 = r0.f4109Nz
            r27 = r1
            r8 = r31
            com.applovin.exoplayer2.ba$c r1 = r8.m3229a(r9, r10, r11, r12, r14, r16, r18, r19, r20, r21, r23, r25, r26, r27)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.p048h.C1256aa.mo2218a(int, com.applovin.exoplayer2.ba$c, long):com.applovin.exoplayer2.ba$c");
    }

    @Override // com.applovin.exoplayer2.AbstractC0935ba
    /* renamed from: a */
    public AbstractC0935ba.a mo2216a(int i2, AbstractC0935ba.a aVar, boolean z) {
        C1383a.m5794h(i2, 0, 1);
        return aVar.m3211a(null, z ? f4103Nv : null, 0, this.f4107Nx, -this.f4109Nz);
    }

    @Override // com.applovin.exoplayer2.AbstractC0935ba
    /* renamed from: c */
    public int mo2222c(Object obj) {
        return f4103Nv.equals(obj) ? 0 : -1;
    }

    @Override // com.applovin.exoplayer2.AbstractC0935ba
    /* renamed from: b */
    public Object mo2220b(int i2) {
        C1383a.m5794h(i2, 0, 1);
        return f4103Nv;
    }
}
