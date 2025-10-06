package com.applovin.exoplayer2.m;

import android.content.Context;
import android.graphics.Point;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import android.view.Surface;
import androidx.work.WorkRequest;
import com.amazon.device.ads.DtbConstants;
import com.applovin.exoplayer2.as;
import com.applovin.exoplayer2.f.g;
import com.applovin.exoplayer2.f.l;
import com.applovin.exoplayer2.l.ah;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.l.q;
import com.applovin.exoplayer2.l.t;
import com.applovin.exoplayer2.l.u;
import com.applovin.exoplayer2.m.n;
import com.applovin.exoplayer2.p;
import com.applovin.exoplayer2.v;
import com.applovin.exoplayer2.w;
import com.google.android.gms.common.Scopes;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;
import tv.danmaku.ijk.media.player.misc.IMediaFormat;

/* loaded from: classes.dex */
public class h extends com.applovin.exoplayer2.f.j {
    private static final int[] adL = {1920, 1600, 1440, 1280, 960, 854, 640, 540, DtbConstants.DEFAULT_PLAYER_HEIGHT};
    private static boolean adM;
    private static boolean adN;
    private final Context E;
    private Surface Hm;
    private final m adO;
    private final n.a adP;
    private final long adQ;
    private final int adR;
    private final boolean adS;
    private a adT;
    private boolean adU;
    private boolean adV;
    private d adW;
    private boolean adX;
    private int adY;
    private boolean adZ;
    private boolean aea;
    private boolean aeb;
    private long aec;
    private long aed;
    private long aee;
    private int aef;
    private int aeg;
    private int aeh;
    private long aei;
    private long aej;
    private int aek;
    private int ael;
    private int aem;
    private float aen;
    private o aeo;
    private int aep;
    b aeq;
    private l aer;
    private boolean hi;
    private long rE;
    private int rF;

    private static boolean bA(long j2) {
        return j2 < -30000;
    }

    private static boolean bB(long j2) {
        return j2 < -500000;
    }

    @Override // com.applovin.exoplayer2.ar, com.applovin.exoplayer2.as
    public String getName() {
        return "MediaCodecVideoRenderer";
    }

    public h(Context context, com.applovin.exoplayer2.f.k kVar, long j2, boolean z, Handler handler, n nVar, int i2) {
        this(context, g.b.Hp, kVar, j2, z, handler, nVar, i2);
    }

    public h(Context context, g.b bVar, com.applovin.exoplayer2.f.k kVar, long j2, boolean z, Handler handler, n nVar, int i2) {
        super(2, bVar, kVar, z, 30.0f);
        this.adQ = j2;
        this.adR = i2;
        Context applicationContext = context.getApplicationContext();
        this.E = applicationContext;
        this.adO = new m(applicationContext);
        this.adP = new n.a(handler, nVar);
        this.adS = qt();
        this.aed = C.TIME_UNSET;
        this.aek = -1;
        this.ael = -1;
        this.aen = -1.0f;
        this.adY = 1;
        this.aep = 0;
        qo();
    }

    @Override // com.applovin.exoplayer2.f.j
    protected int a(com.applovin.exoplayer2.f.k kVar, v vVar) throws l.b {
        int i2 = 0;
        if (!u.aX(vVar.dz)) {
            return as.CC.ae(0);
        }
        boolean z = vVar.dC != null;
        List<com.applovin.exoplayer2.f.i> a2 = a(kVar, vVar, z, false);
        if (z && a2.isEmpty()) {
            a2 = a(kVar, vVar, false, false);
        }
        if (a2.isEmpty()) {
            return as.CC.ae(1);
        }
        if (!q(vVar)) {
            return as.CC.ae(2);
        }
        com.applovin.exoplayer2.f.i iVar = a2.get(0);
        boolean l2 = iVar.l(vVar);
        int i3 = iVar.n(vVar) ? 16 : 8;
        if (l2) {
            List<com.applovin.exoplayer2.f.i> a3 = a(kVar, vVar, z, true);
            if (!a3.isEmpty()) {
                com.applovin.exoplayer2.f.i iVar2 = a3.get(0);
                if (iVar2.l(vVar) && iVar2.n(vVar)) {
                    i2 = 32;
                }
            }
        }
        return as.CC.a(l2 ? 4 : 3, i3, i2);
    }

    @Override // com.applovin.exoplayer2.f.j
    protected List<com.applovin.exoplayer2.f.i> a(com.applovin.exoplayer2.f.k kVar, v vVar, boolean z) throws l.b {
        return a(kVar, vVar, z, this.hi);
    }

    private static List<com.applovin.exoplayer2.f.i> a(com.applovin.exoplayer2.f.k kVar, v vVar, boolean z, boolean z2) throws l.b {
        Pair<Integer, Integer> r2;
        String str = vVar.dz;
        if (str == null) {
            return Collections.emptyList();
        }
        List<com.applovin.exoplayer2.f.i> a2 = com.applovin.exoplayer2.f.l.a(kVar.getDecoderInfos(str, z, z2), vVar);
        if ("video/dolby-vision".equals(str) && (r2 = com.applovin.exoplayer2.f.l.r(vVar)) != null) {
            int intValue = ((Integer) r2.first).intValue();
            if (intValue == 16 || intValue == 256) {
                a2.addAll(kVar.getDecoderInfos(MimeTypes.VIDEO_H265, z, z2));
            } else if (intValue == 512) {
                a2.addAll(kVar.getDecoderInfos(MimeTypes.VIDEO_H264, z, z2));
            }
        }
        return Collections.unmodifiableList(a2);
    }

    @Override // com.applovin.exoplayer2.f.j, com.applovin.exoplayer2.e
    protected void a(boolean z, boolean z2) throws p {
        super.a(z, z2);
        boolean z3 = ag().hi;
        com.applovin.exoplayer2.l.a.checkState((z3 && this.aep == 0) ? false : true);
        if (this.hi != z3) {
            this.hi = z3;
            kd();
        }
        this.adP.e(this.IL);
        this.adO.qw();
        this.aea = z2;
        this.aeb = false;
    }

    @Override // com.applovin.exoplayer2.f.j, com.applovin.exoplayer2.e
    protected void a(long j2, boolean z) throws p {
        super.a(j2, z);
        ql();
        this.adO.qx();
        this.aei = C.TIME_UNSET;
        this.aec = C.TIME_UNSET;
        this.aeg = 0;
        if (z) {
            qk();
        } else {
            this.aed = C.TIME_UNSET;
        }
    }

    @Override // com.applovin.exoplayer2.f.j, com.applovin.exoplayer2.ar
    public boolean isReady() {
        d dVar;
        if (super.isReady() && (this.adZ || (((dVar = this.adW) != null && this.Hm == dVar) || jZ() == null || this.hi))) {
            this.aed = C.TIME_UNSET;
            return true;
        }
        if (this.aed == C.TIME_UNSET) {
            return false;
        }
        if (SystemClock.elapsedRealtime() < this.aed) {
            return true;
        }
        this.aed = C.TIME_UNSET;
        return false;
    }

    @Override // com.applovin.exoplayer2.f.j, com.applovin.exoplayer2.e
    protected void aa() {
        super.aa();
        this.aef = 0;
        this.aee = SystemClock.elapsedRealtime();
        this.aej = SystemClock.elapsedRealtime() * 1000;
        this.rE = 0L;
        this.rF = 0;
        this.adO.aa();
    }

    @Override // com.applovin.exoplayer2.f.j, com.applovin.exoplayer2.e
    protected void ab() {
        this.aed = C.TIME_UNSET;
        qr();
        qs();
        this.adO.ab();
        super.ab();
    }

    @Override // com.applovin.exoplayer2.f.j, com.applovin.exoplayer2.e
    protected void ac() {
        qo();
        ql();
        this.adX = false;
        this.adO.ac();
        this.aeq = null;
        try {
            super.ac();
        } finally {
            this.adP.f(this.IL);
        }
    }

    @Override // com.applovin.exoplayer2.f.j, com.applovin.exoplayer2.e
    protected void ad() {
        try {
            super.ad();
            d dVar = this.adW;
            if (dVar != null) {
                if (this.Hm == dVar) {
                    this.Hm = null;
                }
                dVar.release();
                this.adW = null;
            }
        } catch (Throwable th) {
            if (this.adW != null) {
                Surface surface = this.Hm;
                d dVar2 = this.adW;
                if (surface == dVar2) {
                    this.Hm = null;
                }
                dVar2.release();
                this.adW = null;
            }
            throw th;
        }
    }

    @Override // com.applovin.exoplayer2.e, com.applovin.exoplayer2.ao.b
    public void a(int i2, Object obj) throws p {
        if (i2 == 1) {
            S(obj);
            return;
        }
        if (i2 == 7) {
            this.aer = (l) obj;
            return;
        }
        if (i2 == 10) {
            int intValue = ((Integer) obj).intValue();
            if (this.aep != intValue) {
                this.aep = intValue;
                if (this.hi) {
                    kd();
                    return;
                }
                return;
            }
            return;
        }
        if (i2 != 4) {
            if (i2 == 5) {
                this.adO.fS(((Integer) obj).intValue());
                return;
            } else {
                super.a(i2, obj);
                return;
            }
        }
        this.adY = ((Integer) obj).intValue();
        com.applovin.exoplayer2.f.g jZ = jZ();
        if (jZ != null) {
            jZ.cJ(this.adY);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [com.applovin.exoplayer2.m.h] */
    /* JADX WARN: Type inference failed for: r5v8, types: [android.view.Surface] */
    private void S(Object obj) throws p {
        d dVar = obj instanceof Surface ? (Surface) obj : null;
        if (dVar == null) {
            d dVar2 = this.adW;
            if (dVar2 != null) {
                dVar = dVar2;
            } else {
                com.applovin.exoplayer2.f.i kb = kb();
                if (kb != null && e(kb)) {
                    dVar = d.c(this.E, kb.Hu);
                    this.adW = dVar;
                }
            }
        }
        if (this.Hm != dVar) {
            this.Hm = dVar;
            this.adO.c(dVar);
            this.adX = false;
            int P = P();
            com.applovin.exoplayer2.f.g jZ = jZ();
            if (jZ != null) {
                if (ai.acV >= 23 && dVar != null && !this.adU) {
                    a(jZ, dVar);
                } else {
                    kd();
                    jX();
                }
            }
            if (dVar != null && dVar != this.adW) {
                qq();
                ql();
                if (P == 2) {
                    qk();
                    return;
                }
                return;
            }
            qo();
            ql();
            return;
        }
        if (dVar == null || dVar == this.adW) {
            return;
        }
        qq();
        qn();
    }

    @Override // com.applovin.exoplayer2.f.j
    protected boolean a(com.applovin.exoplayer2.f.i iVar) {
        return this.Hm != null || e(iVar);
    }

    @Override // com.applovin.exoplayer2.f.j
    protected boolean jY() {
        return this.hi && ai.acV < 23;
    }

    @Override // com.applovin.exoplayer2.f.j
    protected g.a a(com.applovin.exoplayer2.f.i iVar, v vVar, MediaCrypto mediaCrypto, float f2) {
        d dVar = this.adW;
        if (dVar != null && dVar.Hu != iVar.Hu) {
            this.adW.release();
            this.adW = null;
        }
        String str = iVar.Hr;
        a b2 = b(iVar, vVar, af());
        this.adT = b2;
        MediaFormat a2 = a(vVar, str, b2, f2, this.adS, this.hi ? this.aep : 0);
        if (this.Hm == null) {
            if (!e(iVar)) {
                throw new IllegalStateException();
            }
            if (this.adW == null) {
                this.adW = d.c(this.E, iVar.Hu);
            }
            this.Hm = this.adW;
        }
        return g.a.a(iVar, a2, vVar, this.Hm, mediaCrypto);
    }

    @Override // com.applovin.exoplayer2.f.j
    protected com.applovin.exoplayer2.c.h a(com.applovin.exoplayer2.f.i iVar, v vVar, v vVar2) {
        com.applovin.exoplayer2.c.h a2 = iVar.a(vVar, vVar2);
        int i2 = a2.rR;
        if (vVar2.dE > this.adT.dE || vVar2.height > this.adT.height) {
            i2 |= 256;
        }
        if (c(iVar, vVar2) > this.adT.aes) {
            i2 |= 64;
        }
        int i3 = i2;
        return new com.applovin.exoplayer2.c.h(iVar.name, vVar, vVar2, i3 != 0 ? 0 : a2.pZ, i3);
    }

    @Override // com.applovin.exoplayer2.f.j
    protected void kh() {
        super.kh();
        this.aeh = 0;
    }

    @Override // com.applovin.exoplayer2.f.j, com.applovin.exoplayer2.e, com.applovin.exoplayer2.ar
    public void a(float f2, float f3) throws p {
        super.a(f2, f3);
        this.adO.v(f2);
    }

    @Override // com.applovin.exoplayer2.f.j
    protected float a(float f2, v vVar, v[] vVarArr) {
        float f3 = -1.0f;
        for (v vVar2 : vVarArr) {
            float f4 = vVar2.dF;
            if (f4 != -1.0f) {
                f3 = Math.max(f3, f4);
            }
        }
        if (f3 == -1.0f) {
            return -1.0f;
        }
        return f3 * f2;
    }

    @Override // com.applovin.exoplayer2.f.j
    protected void e(String str, long j2, long j3) {
        this.adP.c(str, j2, j3);
        this.adU = bo(str);
        this.adV = ((com.applovin.exoplayer2.f.i) com.applovin.exoplayer2.l.a.checkNotNull(kb())).jW();
        if (ai.acV < 23 || !this.hi) {
            return;
        }
        this.aeq = new b((com.applovin.exoplayer2.f.g) com.applovin.exoplayer2.l.a.checkNotNull(jZ()));
    }

    @Override // com.applovin.exoplayer2.f.j
    protected void v(String str) {
        this.adP.t(str);
    }

    @Override // com.applovin.exoplayer2.f.j
    protected void i(Exception exc) {
        q.c("MediaCodecVideoRenderer", "Video codec error", exc);
        this.adP.k(exc);
    }

    @Override // com.applovin.exoplayer2.f.j
    protected com.applovin.exoplayer2.c.h a(w wVar) throws p {
        com.applovin.exoplayer2.c.h a2 = super.a(wVar);
        this.adP.c(wVar.dU, a2);
        return a2;
    }

    @Override // com.applovin.exoplayer2.f.j
    protected void a(com.applovin.exoplayer2.c.g gVar) throws p {
        if (!this.hi) {
            this.aeh++;
        }
        if (ai.acV >= 23 || !this.hi) {
            return;
        }
        by(gVar.rJ);
    }

    @Override // com.applovin.exoplayer2.f.j
    protected void a(v vVar, MediaFormat mediaFormat) {
        int integer;
        int integer2;
        com.applovin.exoplayer2.f.g jZ = jZ();
        if (jZ != null) {
            jZ.cJ(this.adY);
        }
        if (this.hi) {
            this.aek = vVar.dE;
            this.ael = vVar.height;
        } else {
            com.applovin.exoplayer2.l.a.checkNotNull(mediaFormat);
            boolean z = mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top");
            if (z) {
                integer = (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1;
            } else {
                integer = mediaFormat.getInteger("width");
            }
            this.aek = integer;
            if (z) {
                integer2 = (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1;
            } else {
                integer2 = mediaFormat.getInteger("height");
            }
            this.ael = integer2;
        }
        this.aen = vVar.dH;
        if (ai.acV >= 21) {
            if (vVar.dG == 90 || vVar.dG == 270) {
                int i2 = this.aek;
                this.aek = this.ael;
                this.ael = i2;
                this.aen = 1.0f / this.aen;
            }
        } else {
            this.aem = vVar.dG;
        }
        this.adO.y(vVar.dF);
    }

    @Override // com.applovin.exoplayer2.f.j
    protected void f(com.applovin.exoplayer2.c.g gVar) throws p {
        if (this.adV) {
            ByteBuffer byteBuffer = (ByteBuffer) com.applovin.exoplayer2.l.a.checkNotNull(gVar.rK);
            if (byteBuffer.remaining() >= 7) {
                byte b2 = byteBuffer.get();
                short s2 = byteBuffer.getShort();
                short s3 = byteBuffer.getShort();
                byte b3 = byteBuffer.get();
                byte b4 = byteBuffer.get();
                byteBuffer.position(0);
                if (b2 == -75 && s2 == 60 && s3 == 1 && b3 == 4 && b4 == 0) {
                    byte[] bArr = new byte[byteBuffer.remaining()];
                    byteBuffer.get(bArr);
                    byteBuffer.position(0);
                    a(jZ(), bArr);
                }
            }
        }
    }

    @Override // com.applovin.exoplayer2.f.j
    protected boolean a(long j2, long j3, com.applovin.exoplayer2.f.g gVar, ByteBuffer byteBuffer, int i2, int i3, int i4, long j4, boolean z, boolean z2, v vVar) throws p {
        long j5;
        boolean z3;
        com.applovin.exoplayer2.l.a.checkNotNull(gVar);
        if (this.aec == C.TIME_UNSET) {
            this.aec = j2;
        }
        if (j4 != this.aei) {
            this.adO.bw(j4);
            this.aei = j4;
        }
        long ku = ku();
        long j6 = j4 - ku;
        if (z && !z2) {
            a(gVar, i2, j6);
            return true;
        }
        double kn = kn();
        boolean z4 = P() == 2;
        long elapsedRealtime = SystemClock.elapsedRealtime() * 1000;
        long j7 = (long) ((j4 - j2) / kn);
        if (z4) {
            j7 -= elapsedRealtime - j3;
        }
        if (this.Hm == this.adW) {
            if (!bA(j7)) {
                return false;
            }
            a(gVar, i2, j6);
            bz(j7);
            return true;
        }
        long j8 = elapsedRealtime - this.aej;
        if (this.aeb ? this.adZ : !(z4 || this.aea)) {
            j5 = j8;
            z3 = false;
        } else {
            j5 = j8;
            z3 = true;
        }
        if (this.aed == C.TIME_UNSET && j2 >= ku && (z3 || (z4 && C(j7, j5)))) {
            long nanoTime = System.nanoTime();
            a(j6, nanoTime, vVar);
            if (ai.acV >= 21) {
                a(gVar, i2, j6, nanoTime);
            } else {
                c(gVar, i2, j6);
            }
            bz(j7);
            return true;
        }
        if (z4 && j2 != this.aec) {
            long nanoTime2 = System.nanoTime();
            long bD = this.adO.bD((j7 * 1000) + nanoTime2);
            long j9 = (bD - nanoTime2) / 1000;
            boolean z5 = this.aed != C.TIME_UNSET;
            if (b(j9, j3, z2) && h(j2, z5)) {
                return false;
            }
            if (a(j9, j3, z2)) {
                if (z5) {
                    a(gVar, i2, j6);
                } else {
                    b(gVar, i2, j6);
                }
                bz(j9);
                return true;
            }
            if (ai.acV >= 21) {
                if (j9 < 50000) {
                    a(j6, bD, vVar);
                    a(gVar, i2, j6, bD);
                    bz(j9);
                    return true;
                }
            } else if (j9 < WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS) {
                if (j9 > 11000) {
                    try {
                        Thread.sleep((j9 - WorkRequest.MIN_BACKOFF_MILLIS) / 1000);
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        return false;
                    }
                }
                a(j6, bD, vVar);
                c(gVar, i2, j6);
                bz(j9);
                return true;
            }
        }
        return false;
    }

    private void a(long j2, long j3, v vVar) {
        l lVar = this.aer;
        if (lVar != null) {
            lVar.a(j2, j3, vVar, ka());
        }
    }

    protected void by(long j2) throws p {
        aL(j2);
        qp();
        this.IL.rz++;
        qm();
        aN(j2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void qj() {
        kt();
    }

    @Override // com.applovin.exoplayer2.f.j
    protected void aN(long j2) {
        super.aN(j2);
        if (this.hi) {
            return;
        }
        this.aeh--;
    }

    @Override // com.applovin.exoplayer2.f.j
    protected void eB() {
        super.eB();
        ql();
    }

    protected boolean a(long j2, long j3, boolean z) {
        return bA(j2) && !z;
    }

    protected boolean b(long j2, long j3, boolean z) {
        return bB(j2) && !z;
    }

    protected boolean C(long j2, long j3) {
        return bA(j2) && j3 > 100000;
    }

    protected void a(com.applovin.exoplayer2.f.g gVar, int i2, long j2) {
        ah.bg("skipVideoBuffer");
        gVar.l(i2, false);
        ah.pV();
        this.IL.rA++;
    }

    protected void b(com.applovin.exoplayer2.f.g gVar, int i2, long j2) {
        ah.bg("dropVideoBuffer");
        gVar.l(i2, false);
        ah.pV();
        fR(1);
    }

    protected boolean h(long j2, boolean z) throws p {
        int e2 = e(j2);
        if (e2 == 0) {
            return false;
        }
        this.IL.rD++;
        int i2 = this.aeh + e2;
        if (z) {
            this.IL.rA += i2;
        } else {
            fR(i2);
        }
        ke();
        return true;
    }

    protected void fR(int i2) {
        this.IL.rB += i2;
        this.aef += i2;
        this.aeg += i2;
        this.IL.rC = Math.max(this.aeg, this.IL.rC);
        int i3 = this.adR;
        if (i3 <= 0 || this.aef < i3) {
            return;
        }
        qr();
    }

    protected void bz(long j2) {
        this.IL.af(j2);
        this.rE += j2;
        this.rF++;
    }

    protected void c(com.applovin.exoplayer2.f.g gVar, int i2, long j2) {
        qp();
        ah.bg("releaseOutputBuffer");
        gVar.l(i2, true);
        ah.pV();
        this.aej = SystemClock.elapsedRealtime() * 1000;
        this.IL.rz++;
        this.aeg = 0;
        qm();
    }

    protected void a(com.applovin.exoplayer2.f.g gVar, int i2, long j2, long j3) {
        qp();
        ah.bg("releaseOutputBuffer");
        gVar.i(i2, j3);
        ah.pV();
        this.aej = SystemClock.elapsedRealtime() * 1000;
        this.IL.rz++;
        this.aeg = 0;
        qm();
    }

    private boolean e(com.applovin.exoplayer2.f.i iVar) {
        return ai.acV >= 23 && !this.hi && !bo(iVar.name) && (!iVar.Hu || d.p(this.E));
    }

    private void qk() {
        this.aed = this.adQ > 0 ? SystemClock.elapsedRealtime() + this.adQ : C.TIME_UNSET;
    }

    private void ql() {
        com.applovin.exoplayer2.f.g jZ;
        this.adZ = false;
        if (ai.acV < 23 || !this.hi || (jZ = jZ()) == null) {
            return;
        }
        this.aeq = new b(jZ);
    }

    void qm() {
        this.aeb = true;
        if (this.adZ) {
            return;
        }
        this.adZ = true;
        this.adP.T(this.Hm);
        this.adX = true;
    }

    private void qn() {
        if (this.adX) {
            this.adP.T(this.Hm);
        }
    }

    private void qo() {
        this.aeo = null;
    }

    private void qp() {
        if (this.aek == -1 && this.ael == -1) {
            return;
        }
        o oVar = this.aeo;
        if (oVar != null && oVar.dE == this.aek && this.aeo.height == this.ael && this.aeo.afl == this.aem && this.aeo.dH == this.aen) {
            return;
        }
        o oVar2 = new o(this.aek, this.ael, this.aem, this.aen);
        this.aeo = oVar2;
        this.adP.b(oVar2);
    }

    private void qq() {
        o oVar = this.aeo;
        if (oVar != null) {
            this.adP.b(oVar);
        }
    }

    private void qr() {
        if (this.aef > 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            this.adP.l(this.aef, elapsedRealtime - this.aee);
            this.aef = 0;
            this.aee = elapsedRealtime;
        }
    }

    private void qs() {
        int i2 = this.rF;
        if (i2 != 0) {
            this.adP.f(this.rE, i2);
            this.rE = 0L;
            this.rF = 0;
        }
    }

    private static void a(com.applovin.exoplayer2.f.g gVar, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("hdr10-plus-info", bArr);
        gVar.u(bundle);
    }

    protected void a(com.applovin.exoplayer2.f.g gVar, Surface surface) {
        gVar.b(surface);
    }

    private static void a(MediaFormat mediaFormat, int i2) {
        mediaFormat.setFeatureEnabled("tunneled-playback", true);
        mediaFormat.setInteger("audio-session-id", i2);
    }

    protected MediaFormat a(v vVar, String str, a aVar, float f2, boolean z, int i2) {
        Pair<Integer, Integer> r2;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString(IMediaFormat.KEY_MIME, str);
        mediaFormat.setInteger("width", vVar.dE);
        mediaFormat.setInteger("height", vVar.height);
        t.a(mediaFormat, vVar.dB);
        t.a(mediaFormat, "frame-rate", vVar.dF);
        t.a(mediaFormat, "rotation-degrees", vVar.dG);
        t.a(mediaFormat, vVar.dK);
        if ("video/dolby-vision".equals(vVar.dz) && (r2 = com.applovin.exoplayer2.f.l.r(vVar)) != null) {
            t.a(mediaFormat, Scopes.PROFILE, ((Integer) r2.first).intValue());
        }
        mediaFormat.setInteger("max-width", aVar.dE);
        mediaFormat.setInteger("max-height", aVar.height);
        t.a(mediaFormat, "max-input-size", aVar.aes);
        if (ai.acV >= 23) {
            mediaFormat.setInteger("priority", 0);
            if (f2 != -1.0f) {
                mediaFormat.setFloat("operating-rate", f2);
            }
        }
        if (z) {
            mediaFormat.setInteger("no-post-process", 1);
            mediaFormat.setInteger("auto-frc", 0);
        }
        if (i2 != 0) {
            a(mediaFormat, i2);
        }
        return mediaFormat;
    }

    protected a b(com.applovin.exoplayer2.f.i iVar, v vVar, v[] vVarArr) {
        int a2;
        int i2 = vVar.dE;
        int i3 = vVar.height;
        int c2 = c(iVar, vVar);
        if (vVarArr.length == 1) {
            if (c2 != -1 && (a2 = a(iVar, vVar)) != -1) {
                c2 = Math.min((int) (c2 * 1.5f), a2);
            }
            return new a(i2, i3, c2);
        }
        int length = vVarArr.length;
        boolean z = false;
        for (int i4 = 0; i4 < length; i4++) {
            v vVar2 = vVarArr[i4];
            if (vVar.dK != null && vVar2.dK == null) {
                vVar2 = vVar2.bR().a(vVar.dK).bT();
            }
            if (iVar.a(vVar, vVar2).pZ != 0) {
                z |= vVar2.dE == -1 || vVar2.height == -1;
                i2 = Math.max(i2, vVar2.dE);
                i3 = Math.max(i3, vVar2.height);
                c2 = Math.max(c2, c(iVar, vVar2));
            }
        }
        if (z) {
            q.h("MediaCodecVideoRenderer", "Resolutions unknown. Codec max resolution: " + i2 + "x" + i3);
            Point b2 = b(iVar, vVar);
            if (b2 != null) {
                i2 = Math.max(i2, b2.x);
                i3 = Math.max(i3, b2.y);
                c2 = Math.max(c2, a(iVar, vVar.bR().J(i2).K(i3).bT()));
                q.h("MediaCodecVideoRenderer", "Codec max resolution adjusted to: " + i2 + "x" + i3);
            }
        }
        return new a(i2, i3, c2);
    }

    @Override // com.applovin.exoplayer2.f.j
    protected com.applovin.exoplayer2.f.h a(Throwable th, com.applovin.exoplayer2.f.i iVar) {
        return new g(th, iVar, this.Hm);
    }

    private static Point b(com.applovin.exoplayer2.f.i iVar, v vVar) {
        boolean z = vVar.height > vVar.dE;
        int i2 = z ? vVar.height : vVar.dE;
        int i3 = z ? vVar.dE : vVar.height;
        float f2 = i3 / i2;
        for (int i4 : adL) {
            int i5 = (int) (i4 * f2);
            if (i4 <= i2 || i5 <= i3) {
                break;
            }
            if (ai.acV >= 21) {
                int i6 = z ? i5 : i4;
                if (!z) {
                    i4 = i5;
                }
                Point D = iVar.D(i6, i4);
                if (iVar.a(D.x, D.y, vVar.dF)) {
                    return D;
                }
            } else {
                try {
                    int N = ai.N(i4, 16) * 16;
                    int N2 = ai.N(i5, 16) * 16;
                    if (N * N2 <= com.applovin.exoplayer2.f.l.kz()) {
                        int i7 = z ? N2 : N;
                        if (!z) {
                            N = N2;
                        }
                        return new Point(i7, N);
                    }
                } catch (l.b unused) {
                }
            }
        }
        return null;
    }

    protected static int c(com.applovin.exoplayer2.f.i iVar, v vVar) {
        if (vVar.dA != -1) {
            int size = vVar.dB.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                i2 += vVar.dB.get(i3).length;
            }
            return vVar.dA + i2;
        }
        return a(iVar, vVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0070, code lost:
    
        if (r3.equals(com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.VIDEO_H265) == false) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static int a(com.applovin.exoplayer2.f.i r10, com.applovin.exoplayer2.v r11) {
        /*
            Method dump skipped, instructions count: 248
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.m.h.a(com.applovin.exoplayer2.f.i, com.applovin.exoplayer2.v):int");
    }

    private static boolean qt() {
        return "NVIDIA".equals(ai.acX);
    }

    protected boolean bo(String str) {
        if (str.startsWith("OMX.google")) {
            return false;
        }
        synchronized (h.class) {
            if (!adM) {
                adN = qu();
                adM = true;
            }
        }
        return adN;
    }

    protected static final class a {
        public final int aes;
        public final int dE;
        public final int height;

        public a(int i2, int i3, int i4) {
            this.dE = i2;
            this.height = i3;
            this.aes = i4;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:454:0x07d3, code lost:
    
        if (r0.equals("NX573J") == false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0835, code lost:
    
        if (r0.equals("AFTN") == false) goto L610;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean qu() {
        /*
            Method dump skipped, instructions count: 3050
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.m.h.qu():boolean");
    }

    private final class b implements Handler.Callback, g.c {
        private final Handler jS;

        public b(com.applovin.exoplayer2.f.g gVar) {
            Handler a2 = ai.a(this);
            this.jS = a2;
            gVar.a(this, a2);
        }

        @Override // com.applovin.exoplayer2.f.g.c
        public void a(com.applovin.exoplayer2.f.g gVar, long j2, long j3) {
            if (ai.acV < 30) {
                this.jS.sendMessageAtFrontOfQueue(Message.obtain(this.jS, 0, (int) (j2 >> 32), (int) j2));
            } else {
                bC(j2);
            }
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            bC(ai.O(message.arg1, message.arg2));
            return true;
        }

        private void bC(long j2) {
            if (this != h.this.aeq) {
                return;
            }
            if (j2 == Long.MAX_VALUE) {
                h.this.qj();
                return;
            }
            try {
                h.this.by(j2);
            } catch (p e2) {
                h.this.b(e2);
            }
        }
    }
}
