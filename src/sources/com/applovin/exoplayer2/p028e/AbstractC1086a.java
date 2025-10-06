package com.applovin.exoplayer2.p028e;

import android.support.v4.media.session.PlaybackStateCompat;
import com.applovin.exoplayer2.p028e.InterfaceC1192v;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.io.IOException;

/* renamed from: com.applovin.exoplayer2.e.a */
/* loaded from: classes.dex */
public abstract class AbstractC1086a {

    /* renamed from: tB */
    protected final a f2735tB;

    /* renamed from: tC */
    protected final f f2736tC;

    /* renamed from: tD */
    protected c f2737tD;

    /* renamed from: tE */
    private final int f2738tE;

    /* renamed from: com.applovin.exoplayer2.e.a$b */
    public static final class b implements d {
        @Override // com.applovin.exoplayer2.p028e.AbstractC1086a.d
        public long timeUsToTargetTime(long j2) {
            return j2;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: com.applovin.exoplayer2.e.a$d */
    public interface d {
        long timeUsToTargetTime(long j2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: com.applovin.exoplayer2.e.a$f */
    public interface f {

        /* renamed from: com.applovin.exoplayer2.e.a$f$-CC, reason: invalid class name */
        public final /* synthetic */ class CC {
            public static void $default$ib(f _this) {
            }
        }

        /* renamed from: b */
        e mo3871b(InterfaceC1143i interfaceC1143i, long j2) throws IOException;

        /* renamed from: ib */
        void mo3872ib();
    }

    /* renamed from: b */
    protected void m3819b(boolean z, long j2) {
    }

    protected AbstractC1086a(d dVar, f fVar, long j2, long j3, long j4, long j5, long j6, long j7, int i2) {
        this.f2736tC = fVar;
        this.f2738tE = i2;
        this.f2735tB = new a(dVar, j2, j3, j4, j5, j6, j7);
    }

    /* renamed from: hS */
    public final InterfaceC1192v m3820hS() {
        return this.f2735tB;
    }

    /* renamed from: ag */
    public final void m3817ag(long j2) {
        c cVar = this.f2737tD;
        if (cVar == null || cVar.m3860hY() != j2) {
            this.f2737tD = m3818ah(j2);
        }
    }

    /* renamed from: hT */
    public final boolean m3821hT() {
        return this.f2737tD != null;
    }

    /* renamed from: a */
    public int m3814a(InterfaceC1143i interfaceC1143i, C1191u c1191u) throws IOException {
        while (true) {
            c cVar = (c) C1383a.m5792N(this.f2737tD);
            long m3857hV = cVar.m3857hV();
            long m3858hW = cVar.m3858hW();
            long m3861hZ = cVar.m3861hZ();
            if (m3858hW - m3857hV <= this.f2738tE) {
                m3815a(false, m3857hV);
                return m3813a(interfaceC1143i, m3857hV, c1191u);
            }
            if (!m3816a(interfaceC1143i, m3861hZ)) {
                return m3813a(interfaceC1143i, m3861hZ, c1191u);
            }
            interfaceC1143i.mo3953ic();
            e mo3871b = this.f2736tC.mo3871b(interfaceC1143i, cVar.m3859hX());
            int i2 = mo3871b.f2776bs;
            if (i2 == -3) {
                m3815a(false, m3861hZ);
                return m3813a(interfaceC1143i, m3861hZ, c1191u);
            }
            if (i2 == -2) {
                cVar.m3863k(mo3871b.f2777tP, mo3871b.f2778tQ);
            } else {
                if (i2 != -1) {
                    if (i2 != 0) {
                        throw new IllegalStateException("Invalid case");
                    }
                    m3816a(interfaceC1143i, mo3871b.f2778tQ);
                    m3815a(true, mo3871b.f2778tQ);
                    return m3813a(interfaceC1143i, mo3871b.f2778tQ, c1191u);
                }
                cVar.m3864l(mo3871b.f2777tP, mo3871b.f2778tQ);
            }
        }
    }

    /* renamed from: ah */
    protected c m3818ah(long j2) {
        return new c(j2, this.f2735tB.timeUsToTargetTime(j2), this.f2735tB.f2741tG, this.f2735tB.f2742tH, this.f2735tB.f2743tI, this.f2735tB.f2744tJ, this.f2735tB.f2745tK);
    }

    /* renamed from: a */
    protected final void m3815a(boolean z, long j2) {
        this.f2737tD = null;
        this.f2736tC.mo3872ib();
        m3819b(z, j2);
    }

    /* renamed from: a */
    protected final boolean m3816a(InterfaceC1143i interfaceC1143i, long j2) throws IOException {
        long mo3926ie = j2 - interfaceC1143i.mo3926ie();
        if (mo3926ie < 0 || mo3926ie > PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
            return false;
        }
        interfaceC1143i.mo3949bH((int) mo3926ie);
        return true;
    }

    /* renamed from: a */
    protected final int m3813a(InterfaceC1143i interfaceC1143i, long j2, C1191u c1191u) {
        if (j2 == interfaceC1143i.mo3926ie()) {
            return 0;
        }
        c1191u.f3732uc = j2;
        return 1;
    }

    /* renamed from: com.applovin.exoplayer2.e.a$c */
    protected static class c {

        /* renamed from: tG */
        private long f2767tG;

        /* renamed from: tH */
        private long f2768tH;

        /* renamed from: tI */
        private long f2769tI;

        /* renamed from: tJ */
        private long f2770tJ;

        /* renamed from: tK */
        private final long f2771tK;

        /* renamed from: tL */
        private final long f2772tL;

        /* renamed from: tM */
        private final long f2773tM;

        /* renamed from: tN */
        private long f2774tN;

        /* renamed from: a */
        protected static long m3849a(long j2, long j3, long j4, long j5, long j6, long j7) {
            if (j5 + 1 >= j6 || j3 + 1 >= j4) {
                return j5;
            }
            long j8 = (long) ((j2 - j3) * ((j6 - j5) / (j4 - j3)));
            return C1392ai.m5879b(((j8 + j5) - j7) - (j8 / 20), j5, j6 - 1);
        }

        protected c(long j2, long j3, long j4, long j5, long j6, long j7, long j8) {
            this.f2772tL = j2;
            this.f2773tM = j3;
            this.f2767tG = j4;
            this.f2768tH = j5;
            this.f2769tI = j6;
            this.f2770tJ = j7;
            this.f2771tK = j8;
            this.f2774tN = m3849a(j3, j4, j5, j6, j7, j8);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: hV */
        public long m3857hV() {
            return this.f2769tI;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: hW */
        public long m3858hW() {
            return this.f2770tJ;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: hX */
        public long m3859hX() {
            return this.f2773tM;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: hY */
        public long m3860hY() {
            return this.f2772tL;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: k */
        public void m3863k(long j2, long j3) {
            this.f2767tG = j2;
            this.f2769tI = j3;
            m3862ia();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: l */
        public void m3864l(long j2, long j3) {
            this.f2768tH = j2;
            this.f2770tJ = j3;
            m3862ia();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: hZ */
        public long m3861hZ() {
            return this.f2774tN;
        }

        /* renamed from: ia */
        private void m3862ia() {
            this.f2774tN = m3849a(this.f2773tM, this.f2767tG, this.f2768tH, this.f2769tI, this.f2770tJ, this.f2771tK);
        }
    }

    /* renamed from: com.applovin.exoplayer2.e.a$e */
    public static final class e {

        /* renamed from: tO */
        public static final e f2775tO = new e(-3, C7963C.TIME_UNSET, -1);

        /* renamed from: bs */
        private final int f2776bs;

        /* renamed from: tP */
        private final long f2777tP;

        /* renamed from: tQ */
        private final long f2778tQ;

        private e(int i2, long j2, long j3) {
            this.f2776bs = i2;
            this.f2777tP = j2;
            this.f2778tQ = j3;
        }

        /* renamed from: m */
        public static e m3869m(long j2, long j3) {
            return new e(-1, j2, j3);
        }

        /* renamed from: n */
        public static e m3870n(long j2, long j3) {
            return new e(-2, j2, j3);
        }

        /* renamed from: aj */
        public static e m3866aj(long j2) {
            return new e(0, C7963C.TIME_UNSET, j2);
        }
    }

    /* renamed from: com.applovin.exoplayer2.e.a$a */
    public static class a implements InterfaceC1192v {

        /* renamed from: fH */
        private final long f2739fH;

        /* renamed from: tF */
        private final d f2740tF;

        /* renamed from: tG */
        private final long f2741tG;

        /* renamed from: tH */
        private final long f2742tH;

        /* renamed from: tI */
        private final long f2743tI;

        /* renamed from: tJ */
        private final long f2744tJ;

        /* renamed from: tK */
        private final long f2745tK;

        @Override // com.applovin.exoplayer2.p028e.InterfaceC1192v
        /* renamed from: hU */
        public boolean mo3829hU() {
            return true;
        }

        public a(d dVar, long j2, long j3, long j4, long j5, long j6, long j7) {
            this.f2740tF = dVar;
            this.f2739fH = j2;
            this.f2741tG = j3;
            this.f2742tH = j4;
            this.f2743tI = j5;
            this.f2744tJ = j6;
            this.f2745tK = j7;
        }

        @Override // com.applovin.exoplayer2.p028e.InterfaceC1192v
        /* renamed from: ai */
        public InterfaceC1192v.a mo3827ai(long j2) {
            return new InterfaceC1192v.a(new C1193w(j2, c.m3849a(this.f2740tF.timeUsToTargetTime(j2), this.f2741tG, this.f2742tH, this.f2743tI, this.f2744tJ, this.f2745tK)));
        }

        @Override // com.applovin.exoplayer2.p028e.InterfaceC1192v
        /* renamed from: dd */
        public long mo3828dd() {
            return this.f2739fH;
        }

        public long timeUsToTargetTime(long j2) {
            return this.f2740tF.timeUsToTargetTime(j2);
        }
    }
}
