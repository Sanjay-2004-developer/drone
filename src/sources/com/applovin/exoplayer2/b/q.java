package com.applovin.exoplayer2.b;

import android.content.Context;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import com.applovin.exoplayer2.am;
import com.applovin.exoplayer2.ar;
import com.applovin.exoplayer2.as;
import com.applovin.exoplayer2.b.g;
import com.applovin.exoplayer2.b.h;
import com.applovin.exoplayer2.f.g;
import com.applovin.exoplayer2.f.l;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.v;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import tv.danmaku.ijk.media.player.misc.IMediaFormat;

/* loaded from: classes.dex */
public class q extends com.applovin.exoplayer2.f.j implements com.applovin.exoplayer2.l.s {
    private final Context E;
    private final g.a mo;
    private final h mp;
    private int mq;
    private boolean mr;
    private com.applovin.exoplayer2.v ms;
    private long mt;
    private boolean mu;
    private boolean mv;
    private boolean mw;
    private boolean mx;
    private ar.a my;

    @Override // com.applovin.exoplayer2.e, com.applovin.exoplayer2.ar
    public com.applovin.exoplayer2.l.s O() {
        return this;
    }

    @Override // com.applovin.exoplayer2.ar, com.applovin.exoplayer2.as
    public String getName() {
        return "MediaCodecAudioRenderer";
    }

    public q(Context context, com.applovin.exoplayer2.f.k kVar, boolean z, Handler handler, g gVar, h hVar) {
        this(context, g.b.Hp, kVar, z, handler, gVar, hVar);
    }

    public q(Context context, g.b bVar, com.applovin.exoplayer2.f.k kVar, boolean z, Handler handler, g gVar, h hVar) {
        super(1, bVar, kVar, z, 44100.0f);
        this.E = context.getApplicationContext();
        this.mp = hVar;
        this.mo = new g.a(handler, gVar);
        hVar.a(new a());
    }

    @Override // com.applovin.exoplayer2.f.j
    protected int a(com.applovin.exoplayer2.f.k kVar, com.applovin.exoplayer2.v vVar) throws l.b {
        if (!com.applovin.exoplayer2.l.u.aW(vVar.dz)) {
            return as.CC.ae(0);
        }
        int i2 = ai.acV >= 21 ? 32 : 0;
        boolean z = vVar.dR != 0;
        boolean q2 = q(vVar);
        int i3 = 8;
        if (q2 && this.mp.d(vVar) && (!z || com.applovin.exoplayer2.f.l.ky() != null)) {
            return as.CC.a(4, 8, i2);
        }
        if (MimeTypes.AUDIO_RAW.equals(vVar.dz) && !this.mp.d(vVar)) {
            return as.CC.ae(1);
        }
        if (!this.mp.d(ai.l(2, vVar.dL, vVar.dM))) {
            return as.CC.ae(1);
        }
        List<com.applovin.exoplayer2.f.i> a2 = a(kVar, vVar, false);
        if (a2.isEmpty()) {
            return as.CC.ae(1);
        }
        if (!q2) {
            return as.CC.ae(2);
        }
        com.applovin.exoplayer2.f.i iVar = a2.get(0);
        boolean l2 = iVar.l(vVar);
        if (l2 && iVar.n(vVar)) {
            i3 = 16;
        }
        return as.CC.a(l2 ? 4 : 3, i3, i2);
    }

    @Override // com.applovin.exoplayer2.f.j
    protected List<com.applovin.exoplayer2.f.i> a(com.applovin.exoplayer2.f.k kVar, com.applovin.exoplayer2.v vVar, boolean z) throws l.b {
        com.applovin.exoplayer2.f.i ky;
        String str = vVar.dz;
        if (str == null) {
            return Collections.emptyList();
        }
        if (this.mp.d(vVar) && (ky = com.applovin.exoplayer2.f.l.ky()) != null) {
            return Collections.singletonList(ky);
        }
        List<com.applovin.exoplayer2.f.i> a2 = com.applovin.exoplayer2.f.l.a(kVar.getDecoderInfos(str, z, false), vVar);
        if (MimeTypes.AUDIO_E_AC3_JOC.equals(str)) {
            ArrayList arrayList = new ArrayList(a2);
            arrayList.addAll(kVar.getDecoderInfos(MimeTypes.AUDIO_E_AC3, z, false));
            a2 = arrayList;
        }
        return Collections.unmodifiableList(a2);
    }

    @Override // com.applovin.exoplayer2.f.j
    protected boolean f(com.applovin.exoplayer2.v vVar) {
        return this.mp.d(vVar);
    }

    @Override // com.applovin.exoplayer2.f.j
    protected g.a a(com.applovin.exoplayer2.f.i iVar, com.applovin.exoplayer2.v vVar, MediaCrypto mediaCrypto, float f2) {
        this.mq = a(iVar, vVar, af());
        this.mr = x(iVar.name);
        MediaFormat a2 = a(vVar, iVar.Hr, this.mq, f2);
        this.ms = MimeTypes.AUDIO_RAW.equals(iVar.eg) && !MimeTypes.AUDIO_RAW.equals(vVar.dz) ? vVar : null;
        return g.a.a(iVar, a2, vVar, mediaCrypto);
    }

    @Override // com.applovin.exoplayer2.f.j
    protected com.applovin.exoplayer2.c.h a(com.applovin.exoplayer2.f.i iVar, com.applovin.exoplayer2.v vVar, com.applovin.exoplayer2.v vVar2) {
        com.applovin.exoplayer2.c.h a2 = iVar.a(vVar, vVar2);
        int i2 = a2.rR;
        if (a(iVar, vVar2) > this.mq) {
            i2 |= 64;
        }
        int i3 = i2;
        return new com.applovin.exoplayer2.c.h(iVar.name, vVar, vVar2, i3 != 0 ? 0 : a2.pZ, i3);
    }

    @Override // com.applovin.exoplayer2.f.j
    protected float a(float f2, com.applovin.exoplayer2.v vVar, com.applovin.exoplayer2.v[] vVarArr) {
        int i2 = -1;
        for (com.applovin.exoplayer2.v vVar2 : vVarArr) {
            int i3 = vVar2.dM;
            if (i3 != -1) {
                i2 = Math.max(i2, i3);
            }
        }
        if (i2 == -1) {
            return -1.0f;
        }
        return f2 * i2;
    }

    @Override // com.applovin.exoplayer2.f.j
    protected void e(String str, long j2, long j3) {
        this.mo.c(str, j2, j3);
    }

    @Override // com.applovin.exoplayer2.f.j
    protected void v(String str) {
        this.mo.t(str);
    }

    @Override // com.applovin.exoplayer2.f.j
    protected void i(Exception exc) {
        com.applovin.exoplayer2.l.q.c("MediaCodecAudioRenderer", "Audio codec error", exc);
        this.mo.e(exc);
    }

    @Override // com.applovin.exoplayer2.f.j
    protected com.applovin.exoplayer2.c.h a(com.applovin.exoplayer2.w wVar) throws com.applovin.exoplayer2.p {
        com.applovin.exoplayer2.c.h a2 = super.a(wVar);
        this.mo.c(wVar.dU, a2);
        return a2;
    }

    @Override // com.applovin.exoplayer2.f.j
    protected void a(com.applovin.exoplayer2.v vVar, MediaFormat mediaFormat) throws com.applovin.exoplayer2.p {
        int i2;
        com.applovin.exoplayer2.v vVar2 = this.ms;
        int[] iArr = null;
        if (vVar2 != null) {
            vVar = vVar2;
        } else if (jZ() != null) {
            if (MimeTypes.AUDIO_RAW.equals(vVar.dz)) {
                i2 = vVar.dN;
            } else if (ai.acV >= 24 && mediaFormat.containsKey("pcm-encoding")) {
                i2 = mediaFormat.getInteger("pcm-encoding");
            } else if (mediaFormat.containsKey("v-bits-per-sample")) {
                i2 = ai.fI(mediaFormat.getInteger("v-bits-per-sample"));
            } else {
                i2 = MimeTypes.AUDIO_RAW.equals(vVar.dz) ? vVar.dN : 2;
            }
            com.applovin.exoplayer2.v bT = new v.a().m(MimeTypes.AUDIO_RAW).P(i2).Q(vVar.dO).R(vVar.dP).N(mediaFormat.getInteger("channel-count")).O(mediaFormat.getInteger("sample-rate")).bT();
            if (this.mr && bT.dL == 6 && vVar.dL < 6) {
                iArr = new int[vVar.dL];
                for (int i3 = 0; i3 < vVar.dL; i3++) {
                    iArr[i3] = i3;
                }
            }
            vVar = bT;
        }
        try {
            this.mp.a(vVar, 0, iArr);
        } catch (h.a e2) {
            throw a(e2, e2.dU, IronSourceConstants.errorCode_biddingDataException);
        }
    }

    protected void dQ() {
        this.mv = true;
    }

    @Override // com.applovin.exoplayer2.f.j, com.applovin.exoplayer2.e
    protected void a(boolean z, boolean z2) throws com.applovin.exoplayer2.p {
        super.a(z, z2);
        this.mo.e(this.IL);
        if (ag().hi) {
            this.mp.dN();
        } else {
            this.mp.dO();
        }
    }

    @Override // com.applovin.exoplayer2.f.j, com.applovin.exoplayer2.e
    protected void a(long j2, boolean z) throws com.applovin.exoplayer2.p {
        super.a(j2, z);
        if (this.mx) {
            this.mp.dP();
        } else {
            this.mp.dI();
        }
        this.mt = j2;
        this.mu = true;
        this.mv = true;
    }

    @Override // com.applovin.exoplayer2.f.j, com.applovin.exoplayer2.e
    protected void aa() {
        super.aa();
        this.mp.dJ();
    }

    @Override // com.applovin.exoplayer2.f.j, com.applovin.exoplayer2.e
    protected void ab() {
        eD();
        this.mp.pause();
        super.ab();
    }

    @Override // com.applovin.exoplayer2.f.j, com.applovin.exoplayer2.e
    protected void ac() {
        this.mw = true;
        try {
            this.mp.dI();
            try {
                super.ac();
            } finally {
            }
        } catch (Throwable th) {
            try {
                super.ac();
                throw th;
            } finally {
            }
        }
    }

    @Override // com.applovin.exoplayer2.f.j, com.applovin.exoplayer2.e
    protected void ad() {
        try {
            super.ad();
        } finally {
            if (this.mw) {
                this.mw = false;
                this.mp.Y();
            }
        }
    }

    @Override // com.applovin.exoplayer2.f.j, com.applovin.exoplayer2.ar
    public boolean cR() {
        return super.cR() && this.mp.cR();
    }

    @Override // com.applovin.exoplayer2.f.j, com.applovin.exoplayer2.ar
    public boolean isReady() {
        return this.mp.dM() || super.isReady();
    }

    @Override // com.applovin.exoplayer2.l.s
    public long au() {
        if (P() == 2) {
            eD();
        }
        return this.mt;
    }

    @Override // com.applovin.exoplayer2.l.s
    public void a(am amVar) {
        this.mp.a(amVar);
    }

    @Override // com.applovin.exoplayer2.l.s
    public am av() {
        return this.mp.av();
    }

    @Override // com.applovin.exoplayer2.f.j
    protected void a(com.applovin.exoplayer2.c.g gVar) {
        if (!this.mu || gVar.gX()) {
            return;
        }
        if (Math.abs(gVar.rJ - this.mt) > 500000) {
            this.mt = gVar.rJ;
        }
        this.mu = false;
    }

    @Override // com.applovin.exoplayer2.f.j
    protected void eB() {
        super.eB();
        this.mp.dK();
    }

    @Override // com.applovin.exoplayer2.f.j
    protected boolean a(long j2, long j3, com.applovin.exoplayer2.f.g gVar, ByteBuffer byteBuffer, int i2, int i3, int i4, long j4, boolean z, boolean z2, com.applovin.exoplayer2.v vVar) throws com.applovin.exoplayer2.p {
        com.applovin.exoplayer2.l.a.checkNotNull(byteBuffer);
        if (this.ms != null && (i3 & 2) != 0) {
            ((com.applovin.exoplayer2.f.g) com.applovin.exoplayer2.l.a.checkNotNull(gVar)).l(i2, false);
            return true;
        }
        if (z) {
            if (gVar != null) {
                gVar.l(i2, false);
            }
            this.IL.rA += i4;
            this.mp.dK();
            return true;
        }
        try {
            if (!this.mp.a(byteBuffer, j4, i4)) {
                return false;
            }
            if (gVar != null) {
                gVar.l(i2, false);
            }
            this.IL.rz += i4;
            return true;
        } catch (h.b e2) {
            throw a(e2, e2.dU, e2.by, IronSourceConstants.errorCode_biddingDataException);
        } catch (h.e e3) {
            throw a(e3, vVar, e3.by, IronSourceConstants.errorCode_isReadyException);
        }
    }

    @Override // com.applovin.exoplayer2.f.j
    protected void eC() throws com.applovin.exoplayer2.p {
        try {
            this.mp.dL();
        } catch (h.e e2) {
            throw a(e2, e2.dU, e2.by, IronSourceConstants.errorCode_isReadyException);
        }
    }

    @Override // com.applovin.exoplayer2.e, com.applovin.exoplayer2.ao.b
    public void a(int i2, Object obj) throws com.applovin.exoplayer2.p {
        if (i2 == 2) {
            this.mp.h(((Float) obj).floatValue());
        }
        if (i2 == 3) {
            this.mp.a((d) obj);
            return;
        }
        if (i2 == 6) {
            this.mp.a((k) obj);
            return;
        }
        switch (i2) {
            case 9:
                this.mp.G(((Boolean) obj).booleanValue());
                break;
            case 10:
                this.mp.aw(((Integer) obj).intValue());
                break;
            case 11:
                this.my = (ar.a) obj;
                break;
            default:
                super.a(i2, obj);
                break;
        }
    }

    protected int a(com.applovin.exoplayer2.f.i iVar, com.applovin.exoplayer2.v vVar, com.applovin.exoplayer2.v[] vVarArr) {
        int a2 = a(iVar, vVar);
        if (vVarArr.length == 1) {
            return a2;
        }
        for (com.applovin.exoplayer2.v vVar2 : vVarArr) {
            if (iVar.a(vVar, vVar2).pZ != 0) {
                a2 = Math.max(a2, a(iVar, vVar2));
            }
        }
        return a2;
    }

    private int a(com.applovin.exoplayer2.f.i iVar, com.applovin.exoplayer2.v vVar) {
        if (!"OMX.google.raw.decoder".equals(iVar.name) || ai.acV >= 24 || (ai.acV == 23 && ai.isTv(this.E))) {
            return vVar.dA;
        }
        return -1;
    }

    protected MediaFormat a(com.applovin.exoplayer2.v vVar, String str, int i2, float f2) {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString(IMediaFormat.KEY_MIME, str);
        mediaFormat.setInteger("channel-count", vVar.dL);
        mediaFormat.setInteger("sample-rate", vVar.dM);
        com.applovin.exoplayer2.l.t.a(mediaFormat, vVar.dB);
        com.applovin.exoplayer2.l.t.a(mediaFormat, "max-input-size", i2);
        if (ai.acV >= 23) {
            mediaFormat.setInteger("priority", 0);
            if (f2 != -1.0f && !eE()) {
                mediaFormat.setFloat("operating-rate", f2);
            }
        }
        if (ai.acV <= 28 && "audio/ac4".equals(vVar.dz)) {
            mediaFormat.setInteger("ac4-is-sync", 1);
        }
        if (ai.acV >= 24 && this.mp.e(ai.l(4, vVar.dL, vVar.dM)) == 2) {
            mediaFormat.setInteger("pcm-encoding", 4);
        }
        return mediaFormat;
    }

    private void eD() {
        long F = this.mp.F(cR());
        if (F != Long.MIN_VALUE) {
            if (!this.mv) {
                F = Math.max(this.mt, F);
            }
            this.mt = F;
            this.mv = false;
        }
    }

    private static boolean eE() {
        return ai.acV == 23 && ("ZTE B2017G".equals(ai.acY) || "AXON 7 mini".equals(ai.acY));
    }

    private static boolean x(String str) {
        return ai.acV < 24 && "OMX.SEC.aac.dec".equals(str) && "samsung".equals(ai.acX) && (ai.acW.startsWith("zeroflte") || ai.acW.startsWith("herolte") || ai.acW.startsWith("heroqlte"));
    }

    private final class a implements h.c {
        private a() {
        }

        @Override // com.applovin.exoplayer2.b.h.c
        public void dQ() {
            q.this.dQ();
        }

        @Override // com.applovin.exoplayer2.b.h.c
        public void E(long j2) {
            q.this.mo.C(j2);
        }

        @Override // com.applovin.exoplayer2.b.h.c
        public void e(int i2, long j2, long j3) {
            q.this.mo.c(i2, j2, j3);
        }

        @Override // com.applovin.exoplayer2.b.h.c
        public void A(boolean z) {
            q.this.mo.D(z);
        }

        @Override // com.applovin.exoplayer2.b.h.c
        public void dR() {
            if (q.this.my != null) {
                q.this.my.bP();
            }
        }

        @Override // com.applovin.exoplayer2.b.h.c
        public void F(long j2) {
            if (q.this.my != null) {
                q.this.my.o(j2);
            }
        }

        @Override // com.applovin.exoplayer2.b.h.c
        public void b(Exception exc) {
            com.applovin.exoplayer2.l.q.c("MediaCodecAudioRenderer", "Audio sink error", exc);
            q.this.mo.d(exc);
        }
    }
}
