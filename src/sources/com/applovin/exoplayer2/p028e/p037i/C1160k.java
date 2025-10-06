package com.applovin.exoplayer2.p028e.p037i;

import com.applovin.exoplayer2.p028e.InterfaceC1176j;
import com.applovin.exoplayer2.p028e.InterfaceC1194x;
import com.applovin.exoplayer2.p028e.p037i.InterfaceC1148ad;
import com.applovin.exoplayer2.p063l.C1414v;
import com.applovin.exoplayer2.p063l.C1417y;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.util.Arrays;
import org.objectweb.asm.Opcodes;

/* renamed from: com.applovin.exoplayer2.e.i.k */
/* loaded from: classes.dex */
public final class C1160k implements InterfaceC1159j {

    /* renamed from: Db */
    private static final double[] f3440Db = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};

    /* renamed from: Ct */
    private String f3441Ct;

    /* renamed from: Da */
    private long f3442Da;

    /* renamed from: Dc */
    private final C1150af f3443Dc;

    /* renamed from: Dd */
    private final C1417y f3444Dd;

    /* renamed from: De */
    private final C1167r f3445De;

    /* renamed from: Df */
    private final boolean[] f3446Df;

    /* renamed from: Dg */
    private final a f3447Dg;

    /* renamed from: Dh */
    private long f3448Dh;

    /* renamed from: Di */
    private boolean f3449Di;

    /* renamed from: Dj */
    private long f3450Dj;

    /* renamed from: Dk */
    private long f3451Dk;

    /* renamed from: Dl */
    private long f3452Dl;

    /* renamed from: Dm */
    private boolean f3453Dm;

    /* renamed from: Dn */
    private boolean f3454Dn;

    /* renamed from: vJ */
    private boolean f3455vJ;

    /* renamed from: wl */
    private InterfaceC1194x f3456wl;

    @Override // com.applovin.exoplayer2.p028e.p037i.InterfaceC1159j
    /* renamed from: jc */
    public void mo4326jc() {
    }

    public C1160k() {
        this(null);
    }

    C1160k(C1150af c1150af) {
        this.f3443Dc = c1150af;
        this.f3446Df = new boolean[4];
        this.f3447Dg = new a(128);
        if (c1150af != null) {
            this.f3445De = new C1167r(Opcodes.GETSTATIC, 128);
            this.f3444Dd = new C1417y();
        } else {
            this.f3445De = null;
            this.f3444Dd = null;
        }
        this.f3451Dk = C7963C.TIME_UNSET;
        this.f3442Da = C7963C.TIME_UNSET;
    }

    @Override // com.applovin.exoplayer2.p028e.p037i.InterfaceC1159j
    /* renamed from: jb */
    public void mo4325jb() {
        C1414v.m6030b(this.f3446Df);
        this.f3447Dg.m4365Y();
        C1167r c1167r = this.f3445De;
        if (c1167r != null) {
            c1167r.m4417Y();
        }
        this.f3448Dh = 0L;
        this.f3449Di = false;
        this.f3451Dk = C7963C.TIME_UNSET;
        this.f3442Da = C7963C.TIME_UNSET;
    }

    @Override // com.applovin.exoplayer2.p028e.p037i.InterfaceC1159j
    /* renamed from: a */
    public void mo4323a(InterfaceC1176j interfaceC1176j, InterfaceC1148ad.d dVar) {
        dVar.m4311jy();
        this.f3441Ct = dVar.m4310jA();
        this.f3456wl = interfaceC1176j.mo3931y(dVar.m4312jz(), 2);
        C1150af c1150af = this.f3443Dc;
        if (c1150af != null) {
            c1150af.m4318a(interfaceC1176j, dVar);
        }
    }

    @Override // com.applovin.exoplayer2.p028e.p037i.InterfaceC1159j
    /* renamed from: e */
    public void mo4324e(long j2, int i2) {
        this.f3451Dk = j2;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x012e  */
    @Override // com.applovin.exoplayer2.p028e.p037i.InterfaceC1159j
    /* renamed from: K */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void mo4322K(com.applovin.exoplayer2.p063l.C1417y r21) {
        /*
            Method dump skipped, instructions count: 330
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.p028e.p037i.C1160k.mo4322K(com.applovin.exoplayer2.l.y):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0073  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static android.util.Pair<com.applovin.exoplayer2.C1468v, java.lang.Long> m4363a(com.applovin.exoplayer2.p028e.p037i.C1160k.a r8, java.lang.String r9) {
        /*
            byte[] r0 = r8.f3461tf
            int r1 = r8.f3460fR
            byte[] r0 = java.util.Arrays.copyOf(r0, r1)
            r1 = 4
            r2 = r0[r1]
            r2 = r2 & 255(0xff, float:3.57E-43)
            r3 = 5
            r4 = r0[r3]
            r4 = r4 & 255(0xff, float:3.57E-43)
            r5 = 6
            r5 = r0[r5]
            r5 = r5 & 255(0xff, float:3.57E-43)
            int r2 = r2 << r1
            int r6 = r4 >> 4
            r2 = r2 | r6
            r4 = r4 & 15
            int r4 = r4 << 8
            r4 = r4 | r5
            r5 = 7
            r6 = r0[r5]
            r6 = r6 & 240(0xf0, float:3.36E-43)
            int r6 = r6 >> r1
            r7 = 2
            if (r6 == r7) goto L3d
            r7 = 3
            if (r6 == r7) goto L37
            if (r6 == r1) goto L31
            r1 = 1065353216(0x3f800000, float:1.0)
            goto L44
        L31:
            int r1 = r4 * 121
            float r1 = (float) r1
            int r6 = r2 * 100
            goto L42
        L37:
            int r1 = r4 * 16
            float r1 = (float) r1
            int r6 = r2 * 9
            goto L42
        L3d:
            int r1 = r4 * 4
            float r1 = (float) r1
            int r6 = r2 * 3
        L42:
            float r6 = (float) r6
            float r1 = r1 / r6
        L44:
            com.applovin.exoplayer2.v$a r6 = new com.applovin.exoplayer2.v$a
            r6.<init>()
            com.applovin.exoplayer2.v$a r9 = r6.m6706g(r9)
            java.lang.String r6 = "video/mpeg2"
            com.applovin.exoplayer2.v$a r9 = r9.m6711m(r6)
            com.applovin.exoplayer2.v$a r9 = r9.m6687J(r2)
            com.applovin.exoplayer2.v$a r9 = r9.m6688K(r4)
            com.applovin.exoplayer2.v$a r9 = r9.m6705e(r1)
            java.util.List r1 = java.util.Collections.singletonList(r0)
            com.applovin.exoplayer2.v$a r9 = r9.m6703c(r1)
            com.applovin.exoplayer2.v r9 = r9.m6702bT()
            r1 = r0[r5]
            r1 = r1 & 15
            int r1 = r1 + (-1)
            if (r1 < 0) goto L99
            double[] r2 = com.applovin.exoplayer2.p028e.p037i.C1160k.f3440Db
            int r4 = r2.length
            if (r1 >= r4) goto L99
            r1 = r2[r1]
            int r8 = r8.f3459Dq
            int r8 = r8 + 9
            r8 = r0[r8]
            r0 = r8 & 96
            int r0 = r0 >> r3
            r8 = r8 & 31
            if (r0 == r8) goto L91
            double r3 = (double) r0
            r5 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r3 = r3 + r5
            int r8 = r8 + 1
            double r5 = (double) r8
            double r3 = r3 / r5
            double r1 = r1 * r3
        L91:
            r3 = 4696837146684686336(0x412e848000000000, double:1000000.0)
            double r3 = r3 / r1
            long r0 = (long) r3
            goto L9b
        L99:
            r0 = 0
        L9b:
            java.lang.Long r8 = java.lang.Long.valueOf(r0)
            android.util.Pair r8 = android.util.Pair.create(r9, r8)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.p028e.p037i.C1160k.m4363a(com.applovin.exoplayer2.e.i.k$a, java.lang.String):android.util.Pair");
    }

    /* renamed from: com.applovin.exoplayer2.e.i.k$a */
    private static final class a {

        /* renamed from: Do */
        private static final byte[] f3457Do = {0, 0, 1};

        /* renamed from: Dp */
        private boolean f3458Dp;

        /* renamed from: Dq */
        public int f3459Dq;

        /* renamed from: fR */
        public int f3460fR;

        /* renamed from: tf */
        public byte[] f3461tf;

        public a(int i2) {
            this.f3461tf = new byte[i2];
        }

        /* renamed from: Y */
        public void m4365Y() {
            this.f3458Dp = false;
            this.f3460fR = 0;
            this.f3459Dq = 0;
        }

        /* renamed from: B */
        public boolean m4364B(int i2, int i3) {
            if (this.f3458Dp) {
                int i4 = this.f3460fR - i3;
                this.f3460fR = i4;
                if (this.f3459Dq == 0 && i2 == 181) {
                    this.f3459Dq = i4;
                } else {
                    this.f3458Dp = false;
                    return true;
                }
            } else if (i2 == 179) {
                this.f3458Dp = true;
            }
            byte[] bArr = f3457Do;
            m4366e(bArr, 0, bArr.length);
            return false;
        }

        /* renamed from: e */
        public void m4366e(byte[] bArr, int i2, int i3) {
            if (this.f3458Dp) {
                int i4 = i3 - i2;
                byte[] bArr2 = this.f3461tf;
                int length = bArr2.length;
                int i5 = this.f3460fR;
                if (length < i5 + i4) {
                    this.f3461tf = Arrays.copyOf(bArr2, (i5 + i4) * 2);
                }
                System.arraycopy(bArr, i2, this.f3461tf, this.f3460fR, i4);
                this.f3460fR += i4;
            }
        }
    }
}
