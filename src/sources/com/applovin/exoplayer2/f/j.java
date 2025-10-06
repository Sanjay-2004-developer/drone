package com.applovin.exoplayer2.f;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.SystemClock;
import com.applovin.exoplayer2.c.g;
import com.applovin.exoplayer2.d.f;
import com.applovin.exoplayer2.d.n;
import com.applovin.exoplayer2.f.a;
import com.applovin.exoplayer2.f.g;
import com.applovin.exoplayer2.f.l;
import com.applovin.exoplayer2.l.af;
import com.applovin.exoplayer2.l.ah;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.l.q;
import com.applovin.exoplayer2.p;
import com.applovin.exoplayer2.v;
import com.applovin.exoplayer2.w;
import com.facebook.ads.AdError;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public abstract class j extends com.applovin.exoplayer2.e {
    private static final byte[] Hz = {0, 0, 1, 103, 66, -64, 11, -38, 37, -112, 0, 0, 1, 104, -50, 15, 19, 32, 0, 0, 1, 101, -120, -124, 13, -50, 113, 24, -96, 0, 47, -65, 28, 49, -61, 39, 93, 120};
    private final g.b HA;
    private final float HB;
    private final com.applovin.exoplayer2.c.g HC;
    private final com.applovin.exoplayer2.c.g HD;
    private final com.applovin.exoplayer2.c.g HE;
    private final d HF;
    private final af<v> HG;
    private final ArrayList<Long> HH;
    private final MediaCodec.BufferInfo HI;
    private final long[] HJ;
    private final long[] HK;
    private final long[] HL;
    private v HM;
    private com.applovin.exoplayer2.d.f HN;
    private com.applovin.exoplayer2.d.f HO;
    private MediaCrypto HP;
    private boolean HQ;
    private long HR;
    private float HS;
    private float HU;
    private g HV;
    private v HW;
    private MediaFormat HX;
    private boolean HY;
    private float HZ;
    private i Hk;
    private boolean IA;
    private boolean IB;
    private boolean IC;
    private long ID;
    private long IE;
    private boolean IF;
    private boolean IG;
    private boolean IH;
    private boolean II;
    private boolean IJ;
    private p IK;
    protected com.applovin.exoplayer2.c.e IL;
    private long IM;
    private long IN;
    private int IO;
    private ArrayDeque<i> Ia;
    private a Ib;
    private int Ic;
    private boolean Id;
    private boolean Ie;
    private boolean If;
    private boolean Ig;
    private boolean Ih;
    private boolean Ii;
    private boolean Ij;
    private boolean Ik;
    private boolean Il;
    private boolean Im;
    private e In;
    private long Io;
    private int Ip;
    private int Iq;
    private boolean Ir;
    private boolean Is;
    private boolean It;
    private boolean Iu;
    private boolean Iv;
    private boolean Iw;
    private int Ix;
    private int Iy;
    private int Iz;
    private final boolean bf;
    private final k bg;
    private boolean bi;
    private boolean bj;
    private ByteBuffer kT;
    private v lS;

    @Override // com.applovin.exoplayer2.e, com.applovin.exoplayer2.as
    public final int Z() {
        return 8;
    }

    protected float a(float f2, v vVar, v[] vVarArr) {
        return -1.0f;
    }

    protected abstract int a(k kVar, v vVar) throws l.b;

    protected abstract g.a a(i iVar, v vVar, MediaCrypto mediaCrypto, float f2);

    protected abstract List<i> a(k kVar, v vVar, boolean z) throws l.b;

    protected void a(com.applovin.exoplayer2.c.g gVar) throws p {
    }

    protected void a(v vVar, MediaFormat mediaFormat) throws p {
    }

    protected abstract boolean a(long j2, long j3, g gVar, ByteBuffer byteBuffer, int i2, int i3, int i4, long j4, boolean z, boolean z2, v vVar) throws p;

    protected boolean a(i iVar) {
        return true;
    }

    @Override // com.applovin.exoplayer2.e
    protected void aa() {
    }

    @Override // com.applovin.exoplayer2.e
    protected void ab() {
    }

    protected void e(String str, long j2, long j3) {
    }

    protected void eB() {
    }

    protected void eC() throws p {
    }

    protected void f(com.applovin.exoplayer2.c.g gVar) throws p {
    }

    protected boolean f(v vVar) {
        return false;
    }

    protected void i(Exception exc) {
    }

    protected boolean jY() {
        return false;
    }

    protected void v(String str) {
    }

    public static class a extends Exception {
        public final i Hk;
        public final String Hq;
        public final boolean IP;
        public final a IQ;
        public final String eg;

        public a(v vVar, Throwable th, boolean z, int i2) {
            this("Decoder init failed: [" + i2 + "], " + vVar, th, vVar.dz, z, null, cV(i2), null);
        }

        public a(v vVar, Throwable th, boolean z, i iVar) {
            this("Decoder init failed: " + iVar.name + ", " + vVar, th, vVar.dz, z, iVar, ai.acV >= 21 ? g(th) : null, null);
        }

        private a(String str, Throwable th, String str2, boolean z, i iVar, String str3, a aVar) {
            super(str, th);
            this.eg = str2;
            this.IP = z;
            this.Hk = iVar;
            this.Hq = str3;
            this.IQ = aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public a a(a aVar) {
            return new a(getMessage(), getCause(), this.eg, this.IP, this.Hk, this.Hq, aVar);
        }

        private static String g(Throwable th) {
            if (th instanceof MediaCodec.CodecException) {
                return ((MediaCodec.CodecException) th).getDiagnosticInfo();
            }
            return null;
        }

        private static String cV(int i2) {
            return "com.applovin.exoplayer2.mediacodec.MediaCodecRenderer_" + (i2 < 0 ? "neg_" : "") + Math.abs(i2);
        }
    }

    public j(int i2, g.b bVar, k kVar, boolean z, float f2) {
        super(i2);
        this.HA = bVar;
        this.bg = (k) com.applovin.exoplayer2.l.a.checkNotNull(kVar);
        this.bf = z;
        this.HB = f2;
        this.HC = com.applovin.exoplayer2.c.g.hf();
        this.HD = new com.applovin.exoplayer2.c.g(0);
        this.HE = new com.applovin.exoplayer2.c.g(2);
        d dVar = new d();
        this.HF = dVar;
        this.HG = new af<>();
        this.HH = new ArrayList<>();
        this.HI = new MediaCodec.BufferInfo();
        this.HS = 1.0f;
        this.HU = 1.0f;
        this.HR = C.TIME_UNSET;
        this.HJ = new long[10];
        this.HK = new long[10];
        this.HL = new long[10];
        this.IM = C.TIME_UNSET;
        this.IN = C.TIME_UNSET;
        dVar.by(0);
        dVar.rH.order(ByteOrder.nativeOrder());
        this.HZ = -1.0f;
        this.Ic = 0;
        this.Ix = 0;
        this.Ip = -1;
        this.Iq = -1;
        this.Io = C.TIME_UNSET;
        this.ID = C.TIME_UNSET;
        this.IE = C.TIME_UNSET;
        this.Iy = 0;
        this.Iz = 0;
    }

    public void M(boolean z) {
        this.IJ = z;
    }

    public void N(boolean z) {
        this.bi = z;
    }

    public void O(boolean z) {
        this.bj = z;
    }

    @Override // com.applovin.exoplayer2.as
    public final int b(v vVar) throws p {
        try {
            return a(this.bg, vVar);
        } catch (l.b e2) {
            throw a(e2, vVar, IronSourceConstants.NT_INSTANCE_LOAD);
        }
    }

    protected final void jX() throws p {
        v vVar;
        if (this.HV != null || this.It || (vVar = this.lS) == null) {
            return;
        }
        if (this.HO == null && f(vVar)) {
            o(this.lS);
            return;
        }
        d(this.HO);
        String str = this.lS.dz;
        com.applovin.exoplayer2.d.f fVar = this.HN;
        if (fVar != null) {
            if (this.HP == null) {
                n e2 = e(fVar);
                if (e2 == null) {
                    if (this.HN.ht() == null) {
                        return;
                    }
                } else {
                    try {
                        this.HP = new MediaCrypto(e2.ey, e2.su);
                        this.HQ = !e2.tp && this.HP.requiresSecureDecoderComponent(str);
                    } catch (MediaCryptoException e3) {
                        throw a(e3, this.lS, 6006);
                    }
                }
            }
            if (n.to) {
                int P = this.HN.P();
                if (P == 1) {
                    f.a aVar = (f.a) com.applovin.exoplayer2.l.a.checkNotNull(this.HN.ht());
                    throw a(aVar, this.lS, aVar.errorCode);
                }
                if (P != 4) {
                    return;
                }
            }
        }
        try {
            a(this.HP, this.HQ);
        } catch (a e4) {
            throw a(e4, this.lS, IronSourceConstants.NT_LOAD);
        }
    }

    protected final void b(p pVar) {
        this.IK = pVar;
    }

    protected final void aL(long j2) throws p {
        boolean z;
        v bp = this.HG.bp(j2);
        if (bp == null && this.HY) {
            bp = this.HG.pollFirst();
        }
        if (bp != null) {
            this.HM = bp;
            z = true;
        } else {
            z = false;
        }
        if (z || (this.HY && this.HM != null)) {
            a(this.HM, this.HX);
            this.HY = false;
        }
    }

    protected final g jZ() {
        return this.HV;
    }

    protected final MediaFormat ka() {
        return this.HX;
    }

    protected final i kb() {
        return this.Hk;
    }

    @Override // com.applovin.exoplayer2.e
    protected void a(boolean z, boolean z2) throws p {
        this.IL = new com.applovin.exoplayer2.c.e();
    }

    @Override // com.applovin.exoplayer2.e
    protected void a(v[] vVarArr, long j2, long j3) throws p {
        if (this.IN == C.TIME_UNSET) {
            com.applovin.exoplayer2.l.a.checkState(this.IM == C.TIME_UNSET);
            this.IM = j2;
            this.IN = j3;
            return;
        }
        int i2 = this.IO;
        if (i2 == this.HK.length) {
            q.h("MediaCodecRenderer", "Too many stream changes, so dropping offset: " + this.HK[this.IO - 1]);
        } else {
            this.IO = i2 + 1;
        }
        long[] jArr = this.HJ;
        int i3 = this.IO;
        jArr[i3 - 1] = j2;
        this.HK[i3 - 1] = j3;
        this.HL[i3 - 1] = this.ID;
    }

    @Override // com.applovin.exoplayer2.e
    protected void a(long j2, boolean z) throws p {
        this.IF = false;
        this.IG = false;
        this.II = false;
        if (this.It) {
            this.HF.clear();
            this.HE.clear();
            this.Iu = false;
        } else {
            ke();
        }
        if (this.HG.size() > 0) {
            this.IH = true;
        }
        this.HG.clear();
        int i2 = this.IO;
        if (i2 != 0) {
            this.IN = this.HK[i2 - 1];
            this.IM = this.HJ[i2 - 1];
            this.IO = 0;
        }
    }

    @Override // com.applovin.exoplayer2.e, com.applovin.exoplayer2.ar
    public void a(float f2, float f3) throws p {
        this.HS = f2;
        this.HU = f3;
        p(this.HW);
    }

    @Override // com.applovin.exoplayer2.e
    protected void ac() {
        this.lS = null;
        this.IM = C.TIME_UNSET;
        this.IN = C.TIME_UNSET;
        this.IO = 0;
        kf();
    }

    @Override // com.applovin.exoplayer2.e
    protected void ad() {
        try {
            kc();
            kd();
        } finally {
            c((com.applovin.exoplayer2.d.f) null);
        }
    }

    private void kc() {
        this.Iv = false;
        this.HF.clear();
        this.HE.clear();
        this.Iu = false;
        this.It = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void kd() {
        try {
            g gVar = this.HV;
            if (gVar != null) {
                gVar.release();
                this.IL.rw++;
                v(this.Hk.name);
            }
            this.HV = null;
            try {
                MediaCrypto mediaCrypto = this.HP;
                if (mediaCrypto != null) {
                    mediaCrypto.release();
                }
            } finally {
            }
        } catch (Throwable th) {
            this.HV = null;
            try {
                MediaCrypto mediaCrypto2 = this.HP;
                if (mediaCrypto2 != null) {
                    mediaCrypto2.release();
                }
                throw th;
            } finally {
            }
        }
    }

    @Override // com.applovin.exoplayer2.ar
    public void g(long j2, long j3) throws p {
        boolean z = false;
        if (this.II) {
            this.II = false;
            ks();
        }
        p pVar = this.IK;
        if (pVar != null) {
            this.IK = null;
            throw pVar;
        }
        try {
            if (this.IG) {
                eC();
                return;
            }
            if (this.lS != null || cU(2)) {
                jX();
                if (this.It) {
                    ah.bg("bypassRender");
                    while (u(j2, j3)) {
                    }
                    ah.pV();
                } else if (this.HV != null) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    ah.bg("drainAndFeed");
                    while (t(j2, j3) && aM(elapsedRealtime)) {
                    }
                    while (km() && aM(elapsedRealtime)) {
                    }
                    ah.pV();
                } else {
                    this.IL.ry += e(j2);
                    cU(1);
                }
                this.IL.he();
            }
        } catch (IllegalStateException e2) {
            if (b(e2)) {
                i(e2);
                if (ai.acV >= 21 && d(e2)) {
                    z = true;
                }
                if (z) {
                    kd();
                }
                throw a(a(e2, kb()), this.lS, z, 4003);
            }
            throw e2;
        }
    }

    protected final boolean ke() throws p {
        boolean kf = kf();
        if (kf) {
            jX();
        }
        return kf;
    }

    protected boolean kf() {
        if (this.HV == null) {
            return false;
        }
        if (this.Iz == 3 || this.Ie || ((this.If && !this.IC) || (this.Ig && this.IB))) {
            kd();
            return true;
        }
        kg();
        return false;
    }

    private void kg() {
        try {
            this.HV.dI();
        } finally {
            kh();
        }
    }

    protected void kh() {
        kk();
        kl();
        this.Io = C.TIME_UNSET;
        this.IB = false;
        this.IA = false;
        this.Ik = false;
        this.Il = false;
        this.Ir = false;
        this.Is = false;
        this.HH.clear();
        this.ID = C.TIME_UNSET;
        this.IE = C.TIME_UNSET;
        e eVar = this.In;
        if (eVar != null) {
            eVar.Y();
        }
        this.Iy = 0;
        this.Iz = 0;
        this.Ix = this.Iw ? 1 : 0;
    }

    protected void ki() {
        kh();
        this.IK = null;
        this.In = null;
        this.Ia = null;
        this.Hk = null;
        this.HW = null;
        this.HX = null;
        this.HY = false;
        this.IC = false;
        this.HZ = -1.0f;
        this.Ic = 0;
        this.Id = false;
        this.Ie = false;
        this.If = false;
        this.Ig = false;
        this.Ih = false;
        this.Ii = false;
        this.Ij = false;
        this.Im = false;
        this.Iw = false;
        this.Ix = 0;
        this.HQ = false;
    }

    protected h a(Throwable th, i iVar) {
        return new h(th, iVar);
    }

    private boolean cU(int i2) throws p {
        w ae = ae();
        this.HC.clear();
        int a2 = a(ae, this.HC, i2 | 4);
        if (a2 == -5) {
            a(ae);
            return true;
        }
        if (a2 != -4 || !this.HC.gY()) {
            return false;
        }
        this.IF = true;
        ks();
        return false;
    }

    private void a(MediaCrypto mediaCrypto, boolean z) throws a {
        if (this.Ia == null) {
            try {
                List<i> P = P(z);
                ArrayDeque<i> arrayDeque = new ArrayDeque<>();
                this.Ia = arrayDeque;
                if (this.bf) {
                    arrayDeque.addAll(P);
                } else if (!P.isEmpty()) {
                    this.Ia.add(P.get(0));
                }
                this.Ib = null;
            } catch (l.b e2) {
                throw new a(this.lS, e2, z, -49998);
            }
        }
        if (this.Ia.isEmpty()) {
            throw new a(this.lS, (Throwable) null, z, -49999);
        }
        while (this.HV == null) {
            i peekFirst = this.Ia.peekFirst();
            if (!a(peekFirst)) {
                return;
            }
            try {
                a(peekFirst, mediaCrypto);
            } catch (Exception e3) {
                q.b("MediaCodecRenderer", "Failed to initialize decoder: " + peekFirst, e3);
                this.Ia.removeFirst();
                a aVar = new a(this.lS, e3, z, peekFirst);
                i(aVar);
                if (this.Ib != null) {
                    this.Ib = this.Ib.a(aVar);
                } else {
                    this.Ib = aVar;
                }
                if (this.Ia.isEmpty()) {
                    throw this.Ib;
                }
            }
        }
        this.Ia = null;
    }

    private List<i> P(boolean z) throws l.b {
        List<i> a2 = a(this.bg, this.lS, z);
        if (a2.isEmpty() && z) {
            a2 = a(this.bg, this.lS, false);
            if (!a2.isEmpty()) {
                q.h("MediaCodecRenderer", "Drm session requires secure decoder for " + this.lS.dz + ", but no secure decoder available. Trying to proceed with " + a2 + ".");
            }
        }
        return a2;
    }

    private void o(v vVar) {
        kc();
        String str = vVar.dz;
        if (!MimeTypes.AUDIO_AAC.equals(str) && !MimeTypes.AUDIO_MPEG.equals(str) && !MimeTypes.AUDIO_OPUS.equals(str)) {
            this.HF.cQ(1);
        } else {
            this.HF.cQ(32);
        }
        this.It = true;
    }

    private void a(i iVar, MediaCrypto mediaCrypto) throws Exception {
        g b2;
        String str = iVar.name;
        float a2 = ai.acV < 23 ? -1.0f : a(this.HU, this.lS, af());
        float f2 = a2 > this.HB ? a2 : -1.0f;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        ah.bg("createCodec:" + str);
        g.a a3 = a(iVar, this.lS, mediaCrypto, f2);
        if (this.IJ && ai.acV >= 23) {
            b2 = new a.C0039a(M(), this.bi, this.bj).b(a3);
        } else {
            b2 = this.HA.b(a3);
        }
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        this.HV = b2;
        this.Hk = iVar;
        this.HZ = f2;
        this.HW = this.lS;
        this.Ic = R(str);
        this.Id = a(str, this.HW);
        this.Ie = Q(str);
        this.If = S(str);
        this.Ig = T(str);
        this.Ih = V(str);
        this.Ii = U(str);
        this.Ij = b(str, this.HW);
        this.Im = b(iVar) || jY();
        if (b2.jC()) {
            this.Iw = true;
            this.Ix = 1;
            this.Ik = this.Ic != 0;
        }
        if ("c2.android.mp3.decoder".equals(iVar.name)) {
            this.In = new e();
        }
        if (P() == 2) {
            this.Io = SystemClock.elapsedRealtime() + 1000;
        }
        this.IL.rv++;
        e(str, elapsedRealtime2, elapsedRealtime2 - elapsedRealtime);
    }

    private boolean aM(long j2) {
        return this.HR == C.TIME_UNSET || SystemClock.elapsedRealtime() - j2 < this.HR;
    }

    private boolean kj() {
        return this.Iq >= 0;
    }

    private void kk() {
        this.Ip = -1;
        this.HD.rH = null;
    }

    private void kl() {
        this.Iq = -1;
        this.kT = null;
    }

    private void c(com.applovin.exoplayer2.d.f fVar) {
        f.CC.a(this.HO, fVar);
        this.HO = fVar;
    }

    private void d(com.applovin.exoplayer2.d.f fVar) {
        f.CC.a(this.HN, fVar);
        this.HN = fVar;
    }

    private boolean km() throws p {
        g gVar = this.HV;
        if (gVar == null || this.Iy == 2 || this.IF) {
            return false;
        }
        if (this.Ip < 0) {
            int jD = gVar.jD();
            this.Ip = jD;
            if (jD < 0) {
                return false;
            }
            this.HD.rH = this.HV.cH(jD);
            this.HD.clear();
        }
        if (this.Iy == 1) {
            if (!this.Im) {
                this.IB = true;
                this.HV.a(this.Ip, 0, 0, 0L, 4);
                kk();
            }
            this.Iy = 2;
            return false;
        }
        if (this.Ik) {
            this.Ik = false;
            ByteBuffer byteBuffer = this.HD.rH;
            byte[] bArr = Hz;
            byteBuffer.put(bArr);
            this.HV.a(this.Ip, 0, bArr.length, 0L, 0);
            kk();
            this.IA = true;
            return true;
        }
        if (this.Ix == 1) {
            for (int i2 = 0; i2 < this.HW.dB.size(); i2++) {
                this.HD.rH.put(this.HW.dB.get(i2));
            }
            this.Ix = 2;
        }
        int position = this.HD.rH.position();
        w ae = ae();
        try {
            int a2 = a(ae, this.HD, 0);
            if (R()) {
                this.IE = this.ID;
            }
            if (a2 == -3) {
                return false;
            }
            if (a2 == -5) {
                if (this.Ix == 2) {
                    this.HD.clear();
                    this.Ix = 1;
                }
                a(ae);
                return true;
            }
            if (this.HD.gY()) {
                if (this.Ix == 2) {
                    this.HD.clear();
                    this.Ix = 1;
                }
                this.IF = true;
                if (!this.IA) {
                    ks();
                    return false;
                }
                try {
                    if (!this.Im) {
                        this.IB = true;
                        this.HV.a(this.Ip, 0, 0, 0L, 4);
                        kk();
                    }
                    return false;
                } catch (MediaCodec.CryptoException e2) {
                    throw a(e2, this.lS, com.applovin.exoplayer2.h.r(e2.getErrorCode()));
                }
            }
            if (!this.IA && !this.HD.gZ()) {
                this.HD.clear();
                if (this.Ix == 2) {
                    this.Ix = 1;
                }
                return true;
            }
            boolean hg = this.HD.hg();
            if (hg) {
                this.HD.rG.bw(position);
            }
            if (this.Id && !hg) {
                com.applovin.exoplayer2.l.v.m(this.HD.rH);
                if (this.HD.rH.position() == 0) {
                    return true;
                }
                this.Id = false;
            }
            long j2 = this.HD.rJ;
            e eVar = this.In;
            if (eVar != null) {
                j2 = eVar.a(this.lS, this.HD);
                this.ID = Math.max(this.ID, this.In.k(this.lS));
            }
            long j3 = j2;
            if (this.HD.gX()) {
                this.HH.add(Long.valueOf(j3));
            }
            if (this.IH) {
                this.HG.a(j3, this.lS);
                this.IH = false;
            }
            this.ID = Math.max(this.ID, j3);
            this.HD.hh();
            if (this.HD.ha()) {
                f(this.HD);
            }
            a(this.HD);
            try {
                if (hg) {
                    this.HV.a(this.Ip, 0, this.HD.rG, j3, 0);
                } else {
                    this.HV.a(this.Ip, 0, this.HD.rH.limit(), j3, 0);
                }
                kk();
                this.IA = true;
                this.Ix = 0;
                this.IL.rx++;
                return true;
            } catch (MediaCodec.CryptoException e3) {
                throw a(e3, this.lS, com.applovin.exoplayer2.h.r(e3.getErrorCode()));
            }
        } catch (g.a e4) {
            i(e4);
            cU(0);
            kg();
            return true;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0080, code lost:
    
        if (kp() == false) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00cf, code lost:
    
        r7 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00b2, code lost:
    
        if (kp() == false) goto L69;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected com.applovin.exoplayer2.c.h a(com.applovin.exoplayer2.w r12) throws com.applovin.exoplayer2.p {
        /*
            Method dump skipped, instructions count: 248
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.f.j.a(com.applovin.exoplayer2.w):com.applovin.exoplayer2.c.h");
    }

    protected void aN(long j2) {
        while (true) {
            int i2 = this.IO;
            if (i2 == 0 || j2 < this.HL[0]) {
                return;
            }
            long[] jArr = this.HJ;
            this.IM = jArr[0];
            this.IN = this.HK[0];
            int i3 = i2 - 1;
            this.IO = i3;
            System.arraycopy(jArr, 1, jArr, 0, i3);
            long[] jArr2 = this.HK;
            System.arraycopy(jArr2, 1, jArr2, 0, this.IO);
            long[] jArr3 = this.HL;
            System.arraycopy(jArr3, 1, jArr3, 0, this.IO);
            eB();
        }
    }

    protected com.applovin.exoplayer2.c.h a(i iVar, v vVar, v vVar2) {
        return new com.applovin.exoplayer2.c.h(iVar.name, vVar, vVar2, 0, 1);
    }

    @Override // com.applovin.exoplayer2.ar
    public boolean cR() {
        return this.IG;
    }

    @Override // com.applovin.exoplayer2.ar
    public boolean isReady() {
        return this.lS != null && (ai() || kj() || (this.Io != C.TIME_UNSET && SystemClock.elapsedRealtime() < this.Io));
    }

    protected float kn() {
        return this.HS;
    }

    private boolean p(v vVar) throws p {
        if (ai.acV >= 23 && this.HV != null && this.Iz != 3 && P() != 0) {
            float a2 = a(this.HU, vVar, af());
            float f2 = this.HZ;
            if (f2 == a2) {
                return true;
            }
            if (a2 == -1.0f) {
                kq();
                return false;
            }
            if (f2 == -1.0f && a2 <= this.HB) {
                return true;
            }
            Bundle bundle = new Bundle();
            bundle.putFloat("operating-rate", a2);
            this.HV.u(bundle);
            this.HZ = a2;
        }
        return true;
    }

    private boolean ko() {
        if (this.IA) {
            this.Iy = 1;
            if (this.Ie || this.Ig) {
                this.Iz = 3;
                return false;
            }
            this.Iz = 1;
        }
        return true;
    }

    private boolean kp() throws p {
        if (this.IA) {
            this.Iy = 1;
            if (this.Ie || this.Ig) {
                this.Iz = 3;
                return false;
            }
            this.Iz = 2;
        } else {
            kw();
        }
        return true;
    }

    private void kq() throws p {
        if (this.IA) {
            this.Iy = 1;
            this.Iz = 3;
        } else {
            kv();
        }
    }

    private boolean t(long j2, long j3) throws p {
        boolean z;
        boolean a2;
        int a3;
        if (!kj()) {
            if (this.Ih && this.IB) {
                try {
                    a3 = this.HV.a(this.HI);
                } catch (IllegalStateException unused) {
                    ks();
                    if (this.IG) {
                        kd();
                    }
                    return false;
                }
            } else {
                a3 = this.HV.a(this.HI);
            }
            if (a3 < 0) {
                if (a3 == -2) {
                    kr();
                    return true;
                }
                if (this.Im && (this.IF || this.Iy == 2)) {
                    ks();
                }
                return false;
            }
            if (this.Il) {
                this.Il = false;
                this.HV.l(a3, false);
                return true;
            }
            if (this.HI.size == 0 && (this.HI.flags & 4) != 0) {
                ks();
                return false;
            }
            this.Iq = a3;
            ByteBuffer cI = this.HV.cI(a3);
            this.kT = cI;
            if (cI != null) {
                cI.position(this.HI.offset);
                this.kT.limit(this.HI.offset + this.HI.size);
            }
            if (this.Ii && this.HI.presentationTimeUs == 0 && (this.HI.flags & 4) != 0) {
                long j4 = this.ID;
                if (j4 != C.TIME_UNSET) {
                    this.HI.presentationTimeUs = j4;
                }
            }
            this.Ir = aO(this.HI.presentationTimeUs);
            this.Is = this.IE == this.HI.presentationTimeUs;
            aL(this.HI.presentationTimeUs);
        }
        if (this.Ih && this.IB) {
            try {
                z = false;
                try {
                    a2 = a(j2, j3, this.HV, this.kT, this.Iq, this.HI.flags, 1, this.HI.presentationTimeUs, this.Ir, this.Is, this.HM);
                } catch (IllegalStateException unused2) {
                    ks();
                    if (this.IG) {
                        kd();
                    }
                    return z;
                }
            } catch (IllegalStateException unused3) {
                z = false;
            }
        } else {
            z = false;
            a2 = a(j2, j3, this.HV, this.kT, this.Iq, this.HI.flags, 1, this.HI.presentationTimeUs, this.Ir, this.Is, this.HM);
        }
        if (a2) {
            aN(this.HI.presentationTimeUs);
            boolean z2 = (this.HI.flags & 4) != 0;
            kl();
            if (!z2) {
                return true;
            }
            ks();
        }
        return z;
    }

    private void kr() {
        this.IC = true;
        MediaFormat jE = this.HV.jE();
        if (this.Ic != 0 && jE.getInteger("width") == 32 && jE.getInteger("height") == 32) {
            this.Il = true;
            return;
        }
        if (this.Ij) {
            jE.setInteger("channel-count", 1);
        }
        this.HX = jE;
        this.HY = true;
    }

    private void ks() throws p {
        int i2 = this.Iz;
        if (i2 == 1) {
            kg();
            return;
        }
        if (i2 == 2) {
            kg();
            kw();
        } else if (i2 == 3) {
            kv();
        } else {
            this.IG = true;
            eC();
        }
    }

    protected final void kt() {
        this.II = true;
    }

    protected final long ku() {
        return this.IN;
    }

    protected static boolean q(v vVar) {
        return vVar.dR == 0 || vVar.dR == 2;
    }

    private boolean a(i iVar, v vVar, com.applovin.exoplayer2.d.f fVar, com.applovin.exoplayer2.d.f fVar2) throws p {
        n e2;
        if (fVar == fVar2) {
            return false;
        }
        if (fVar2 == null || fVar == null || ai.acV < 23 || com.applovin.exoplayer2.h.an.equals(fVar.hu()) || com.applovin.exoplayer2.h.an.equals(fVar2.hu()) || (e2 = e(fVar2)) == null) {
            return true;
        }
        return !iVar.Hu && (e2.tp ? false : fVar2.A(vVar.dz));
    }

    private void kv() throws p {
        kd();
        jX();
    }

    private boolean aO(long j2) {
        int size = this.HH.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (this.HH.get(i2).longValue() == j2) {
                this.HH.remove(i2);
                return true;
            }
        }
        return false;
    }

    private void kw() throws p {
        try {
            this.HP.setMediaDrmSession(e(this.HO).su);
            d(this.HO);
            this.Iy = 0;
            this.Iz = 0;
        } catch (MediaCryptoException e2) {
            throw a(e2, this.lS, 6006);
        }
    }

    private n e(com.applovin.exoplayer2.d.f fVar) throws p {
        com.applovin.exoplayer2.c.b hv = fVar.hv();
        if (hv != null && !(hv instanceof n)) {
            throw a(new IllegalArgumentException("Expecting FrameworkCryptoConfig but found: " + hv), this.lS, AdError.MEDIAVIEW_MISSING_ERROR_CODE);
        }
        return (n) hv;
    }

    private boolean u(long j2, long j3) throws p {
        com.applovin.exoplayer2.l.a.checkState(!this.IG);
        if (this.HF.jS()) {
            if (!a(j2, j3, null, this.HF.rH, this.Iq, 0, this.HF.iI(), this.HF.jQ(), this.HF.gX(), this.HF.gY(), this.HM)) {
                return false;
            }
            aN(this.HF.jR());
            this.HF.clear();
        }
        if (this.IF) {
            this.IG = true;
            return false;
        }
        if (this.Iu) {
            com.applovin.exoplayer2.l.a.checkState(this.HF.d(this.HE));
            this.Iu = false;
        }
        if (this.Iv) {
            if (this.HF.jS()) {
                return true;
            }
            kc();
            this.Iv = false;
            jX();
            if (!this.It) {
                return false;
            }
        }
        kx();
        if (this.HF.jS()) {
            this.HF.hh();
        }
        return this.HF.jS() || this.IF || this.Iv;
    }

    private void kx() throws p {
        com.applovin.exoplayer2.l.a.checkState(!this.IF);
        w ae = ae();
        this.HE.clear();
        do {
            this.HE.clear();
            int a2 = a(ae, this.HE, 0);
            if (a2 == -5) {
                a(ae);
                return;
            }
            if (a2 != -4) {
                if (a2 != -3) {
                    throw new IllegalStateException();
                }
                return;
            } else {
                if (this.HE.gY()) {
                    this.IF = true;
                    return;
                }
                if (this.IH) {
                    v vVar = (v) com.applovin.exoplayer2.l.a.checkNotNull(this.lS);
                    this.HM = vVar;
                    a(vVar, (MediaFormat) null);
                    this.IH = false;
                }
                this.HE.hh();
            }
        } while (this.HF.d(this.HE));
        this.Iu = true;
    }

    private static boolean b(IllegalStateException illegalStateException) {
        if (ai.acV >= 21 && c(illegalStateException)) {
            return true;
        }
        StackTraceElement[] stackTrace = illegalStateException.getStackTrace();
        return stackTrace.length > 0 && stackTrace[0].getClassName().equals("android.media.MediaCodec");
    }

    private static boolean c(IllegalStateException illegalStateException) {
        return illegalStateException instanceof MediaCodec.CodecException;
    }

    private static boolean d(IllegalStateException illegalStateException) {
        if (illegalStateException instanceof MediaCodec.CodecException) {
            return ((MediaCodec.CodecException) illegalStateException).isRecoverable();
        }
        return false;
    }

    private static boolean Q(String str) {
        return ai.acV < 18 || (ai.acV == 18 && ("OMX.SEC.avc.dec".equals(str) || "OMX.SEC.avc.dec.secure".equals(str))) || (ai.acV == 19 && ai.acY.startsWith("SM-G800") && ("OMX.Exynos.avc.dec".equals(str) || "OMX.Exynos.avc.dec.secure".equals(str)));
    }

    private int R(String str) {
        if (ai.acV <= 25 && "OMX.Exynos.avc.dec.secure".equals(str) && (ai.acY.startsWith("SM-T585") || ai.acY.startsWith("SM-A510") || ai.acY.startsWith("SM-A520") || ai.acY.startsWith("SM-J700"))) {
            return 2;
        }
        if (ai.acV >= 24) {
            return 0;
        }
        if ("OMX.Nvidia.h264.decode".equals(str) || "OMX.Nvidia.h264.decode.secure".equals(str)) {
            return ("flounder".equals(ai.acW) || "flounder_lte".equals(ai.acW) || "grouper".equals(ai.acW) || "tilapia".equals(ai.acW)) ? 1 : 0;
        }
        return 0;
    }

    private static boolean a(String str, v vVar) {
        return ai.acV < 21 && vVar.dB.isEmpty() && "OMX.MTK.VIDEO.DECODER.AVC".equals(str);
    }

    private static boolean S(String str) {
        return ai.acV == 29 && "c2.android.aac.decoder".equals(str);
    }

    private static boolean b(i iVar) {
        String str = iVar.name;
        return (ai.acV <= 25 && "OMX.rk.video_decoder.avc".equals(str)) || (ai.acV <= 17 && "OMX.allwinner.video.decoder.avc".equals(str)) || ((ai.acV <= 29 && ("OMX.broadcom.video_decoder.tunnel".equals(str) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str))) || ("Amazon".equals(ai.acX) && "AFTS".equals(ai.acY) && iVar.Hu));
    }

    private static boolean T(String str) {
        return (ai.acV <= 23 && "OMX.google.vorbis.decoder".equals(str)) || (ai.acV <= 19 && (("hb2000".equals(ai.acW) || "stvm8".equals(ai.acW)) && ("OMX.amlogic.avc.decoder.awesome".equals(str) || "OMX.amlogic.avc.decoder.awesome.secure".equals(str))));
    }

    private static boolean U(String str) {
        return ai.acV < 21 && "OMX.SEC.mp3.dec".equals(str) && "samsung".equals(ai.acX) && (ai.acW.startsWith("baffin") || ai.acW.startsWith("grand") || ai.acW.startsWith("fortuna") || ai.acW.startsWith("gprimelte") || ai.acW.startsWith("j2y18lte") || ai.acW.startsWith("ms01"));
    }

    private static boolean V(String str) {
        return ai.acV == 21 && "OMX.google.aac.decoder".equals(str);
    }

    private static boolean b(String str, v vVar) {
        return ai.acV <= 18 && vVar.dL == 1 && "OMX.MTK.AUDIO.DECODER.MP3".equals(str);
    }
}
