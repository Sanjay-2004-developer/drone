package com.applovin.exoplayer2.p039f;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.SystemClock;
import com.applovin.exoplayer2.AbstractC1085e;
import com.applovin.exoplayer2.C1253h;
import com.applovin.exoplayer2.C1446p;
import com.applovin.exoplayer2.C1468v;
import com.applovin.exoplayer2.C1469w;
import com.applovin.exoplayer2.p024c.C0943e;
import com.applovin.exoplayer2.p024c.C0945g;
import com.applovin.exoplayer2.p024c.C0946h;
import com.applovin.exoplayer2.p024c.InterfaceC0940b;
import com.applovin.exoplayer2.p027d.C1077n;
import com.applovin.exoplayer2.p027d.InterfaceC1069f;
import com.applovin.exoplayer2.p039f.C1198a;
import com.applovin.exoplayer2.p039f.C1209l;
import com.applovin.exoplayer2.p039f.InterfaceC1204g;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1389af;
import com.applovin.exoplayer2.p063l.C1391ah;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1409q;
import com.applovin.exoplayer2.p063l.C1414v;
import com.facebook.ads.AdError;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.applovin.exoplayer2.f.j */
/* loaded from: classes.dex */
public abstract class AbstractC1207j extends AbstractC1085e {

    /* renamed from: Hz */
    private static final byte[] f3843Hz = {0, 0, 1, 103, 66, -64, 11, -38, 37, -112, 0, 0, 1, 104, -50, 15, 19, 32, 0, 0, 1, 101, -120, -124, 13, -50, 113, 24, -96, 0, 47, -65, 28, 49, -61, 39, 93, 120};

    /* renamed from: HA */
    private final InterfaceC1204g.b f3844HA;

    /* renamed from: HB */
    private final float f3845HB;

    /* renamed from: HC */
    private final C0945g f3846HC;

    /* renamed from: HD */
    private final C0945g f3847HD;

    /* renamed from: HE */
    private final C0945g f3848HE;

    /* renamed from: HF */
    private final C1201d f3849HF;

    /* renamed from: HG */
    private final C1389af<C1468v> f3850HG;

    /* renamed from: HH */
    private final ArrayList<Long> f3851HH;

    /* renamed from: HI */
    private final MediaCodec.BufferInfo f3852HI;

    /* renamed from: HJ */
    private final long[] f3853HJ;

    /* renamed from: HK */
    private final long[] f3854HK;

    /* renamed from: HL */
    private final long[] f3855HL;

    /* renamed from: HM */
    private C1468v f3856HM;

    /* renamed from: HN */
    private InterfaceC1069f f3857HN;

    /* renamed from: HO */
    private InterfaceC1069f f3858HO;

    /* renamed from: HP */
    private MediaCrypto f3859HP;

    /* renamed from: HQ */
    private boolean f3860HQ;

    /* renamed from: HR */
    private long f3861HR;

    /* renamed from: HS */
    private float f3862HS;

    /* renamed from: HU */
    private float f3863HU;

    /* renamed from: HV */
    private InterfaceC1204g f3864HV;

    /* renamed from: HW */
    private C1468v f3865HW;

    /* renamed from: HX */
    private MediaFormat f3866HX;

    /* renamed from: HY */
    private boolean f3867HY;

    /* renamed from: HZ */
    private float f3868HZ;

    /* renamed from: Hk */
    private C1206i f3869Hk;

    /* renamed from: IA */
    private boolean f3870IA;

    /* renamed from: IB */
    private boolean f3871IB;

    /* renamed from: IC */
    private boolean f3872IC;

    /* renamed from: ID */
    private long f3873ID;

    /* renamed from: IE */
    private long f3874IE;

    /* renamed from: IF */
    private boolean f3875IF;

    /* renamed from: IG */
    private boolean f3876IG;

    /* renamed from: IH */
    private boolean f3877IH;

    /* renamed from: II */
    private boolean f3878II;

    /* renamed from: IJ */
    private boolean f3879IJ;

    /* renamed from: IK */
    private C1446p f3880IK;

    /* renamed from: IL */
    protected C0943e f3881IL;

    /* renamed from: IM */
    private long f3882IM;

    /* renamed from: IN */
    private long f3883IN;

    /* renamed from: IO */
    private int f3884IO;

    /* renamed from: Ia */
    private ArrayDeque<C1206i> f3885Ia;

    /* renamed from: Ib */
    private a f3886Ib;

    /* renamed from: Ic */
    private int f3887Ic;

    /* renamed from: Id */
    private boolean f3888Id;

    /* renamed from: Ie */
    private boolean f3889Ie;

    /* renamed from: If */
    private boolean f3890If;

    /* renamed from: Ig */
    private boolean f3891Ig;

    /* renamed from: Ih */
    private boolean f3892Ih;

    /* renamed from: Ii */
    private boolean f3893Ii;

    /* renamed from: Ij */
    private boolean f3894Ij;

    /* renamed from: Ik */
    private boolean f3895Ik;

    /* renamed from: Il */
    private boolean f3896Il;

    /* renamed from: Im */
    private boolean f3897Im;

    /* renamed from: In */
    private C1202e f3898In;

    /* renamed from: Io */
    private long f3899Io;

    /* renamed from: Ip */
    private int f3900Ip;

    /* renamed from: Iq */
    private int f3901Iq;

    /* renamed from: Ir */
    private boolean f3902Ir;

    /* renamed from: Is */
    private boolean f3903Is;

    /* renamed from: It */
    private boolean f3904It;

    /* renamed from: Iu */
    private boolean f3905Iu;

    /* renamed from: Iv */
    private boolean f3906Iv;

    /* renamed from: Iw */
    private boolean f3907Iw;

    /* renamed from: Ix */
    private int f3908Ix;

    /* renamed from: Iy */
    private int f3909Iy;

    /* renamed from: Iz */
    private int f3910Iz;

    /* renamed from: bf */
    private final boolean f3911bf;

    /* renamed from: bg */
    private final InterfaceC1208k f3912bg;

    /* renamed from: bi */
    private boolean f3913bi;

    /* renamed from: bj */
    private boolean f3914bj;

    /* renamed from: kT */
    private ByteBuffer f3915kT;

    /* renamed from: lS */
    private C1468v f3916lS;

    @Override // com.applovin.exoplayer2.AbstractC1085e, com.applovin.exoplayer2.InterfaceC0901as
    /* renamed from: Z */
    public final int mo2774Z() {
        return 8;
    }

    /* renamed from: a */
    protected float mo3110a(float f2, C1468v c1468v, C1468v[] c1468vArr) {
        return -1.0f;
    }

    /* renamed from: a */
    protected abstract int mo3112a(InterfaceC1208k interfaceC1208k, C1468v c1468v) throws C1209l.b;

    /* renamed from: a */
    protected abstract InterfaceC1204g.a mo3116a(C1206i c1206i, C1468v c1468v, MediaCrypto mediaCrypto, float f2);

    /* renamed from: a */
    protected abstract List<C1206i> mo3117a(InterfaceC1208k interfaceC1208k, C1468v c1468v, boolean z) throws C1209l.b;

    /* renamed from: a */
    protected void mo3120a(C0945g c0945g) throws C1446p {
    }

    /* renamed from: a */
    protected void mo3121a(C1468v c1468v, MediaFormat mediaFormat) throws C1446p {
    }

    /* renamed from: a */
    protected abstract boolean mo3123a(long j2, long j3, InterfaceC1204g interfaceC1204g, ByteBuffer byteBuffer, int i2, int i3, int i4, long j4, boolean z, boolean z2, C1468v c1468v) throws C1446p;

    /* renamed from: a */
    protected boolean mo4683a(C1206i c1206i) {
        return true;
    }

    @Override // com.applovin.exoplayer2.AbstractC1085e
    /* renamed from: aa */
    protected void mo3124aa() {
    }

    @Override // com.applovin.exoplayer2.AbstractC1085e
    /* renamed from: ab */
    protected void mo3125ab() {
    }

    /* renamed from: e */
    protected void mo3131e(String str, long j2, long j3) {
    }

    /* renamed from: eB */
    protected void mo3132eB() {
    }

    /* renamed from: eC */
    protected void mo3133eC() throws C1446p {
    }

    /* renamed from: f */
    protected void mo4687f(C0945g c0945g) throws C1446p {
    }

    /* renamed from: f */
    protected boolean mo3134f(C1468v c1468v) {
        return false;
    }

    /* renamed from: i */
    protected void mo3135i(Exception exc) {
    }

    /* renamed from: jY */
    protected boolean mo4689jY() {
        return false;
    }

    /* renamed from: v */
    protected void mo3136v(String str) {
    }

    /* renamed from: com.applovin.exoplayer2.f.j$a */
    public static class a extends Exception {

        /* renamed from: Hk */
        public final C1206i f3917Hk;

        /* renamed from: Hq */
        public final String f3918Hq;

        /* renamed from: IP */
        public final boolean f3919IP;

        /* renamed from: IQ */
        public final a f3920IQ;

        /* renamed from: eg */
        public final String f3921eg;

        public a(C1468v c1468v, Throwable th, boolean z, int i2) {
            this("Decoder init failed: [" + i2 + "], " + c1468v, th, c1468v.f5539dz, z, null, m4703cV(i2), null);
        }

        public a(C1468v c1468v, Throwable th, boolean z, C1206i c1206i) {
            this("Decoder init failed: " + c1206i.name + ", " + c1468v, th, c1468v.f5539dz, z, c1206i, C1392ai.acV >= 21 ? m4704g(th) : null, null);
        }

        private a(String str, Throwable th, String str2, boolean z, C1206i c1206i, String str3, a aVar) {
            super(str, th);
            this.f3921eg = str2;
            this.f3919IP = z;
            this.f3917Hk = c1206i;
            this.f3918Hq = str3;
            this.f3920IQ = aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public a m4701a(a aVar) {
            return new a(getMessage(), getCause(), this.f3921eg, this.f3919IP, this.f3917Hk, this.f3918Hq, aVar);
        }

        /* renamed from: g */
        private static String m4704g(Throwable th) {
            if (th instanceof MediaCodec.CodecException) {
                return ((MediaCodec.CodecException) th).getDiagnosticInfo();
            }
            return null;
        }

        /* renamed from: cV */
        private static String m4703cV(int i2) {
            return "com.applovin.exoplayer2.mediacodec.MediaCodecRenderer_" + (i2 < 0 ? "neg_" : "") + Math.abs(i2);
        }
    }

    public AbstractC1207j(int i2, InterfaceC1204g.b bVar, InterfaceC1208k interfaceC1208k, boolean z, float f2) {
        super(i2);
        this.f3844HA = bVar;
        this.f3912bg = (InterfaceC1208k) C1383a.checkNotNull(interfaceC1208k);
        this.f3911bf = z;
        this.f3845HB = f2;
        this.f3846HC = C0945g.m3277hf();
        this.f3847HD = new C0945g(0);
        this.f3848HE = new C0945g(2);
        C1201d c1201d = new C1201d();
        this.f3849HF = c1201d;
        this.f3850HG = new C1389af<>();
        this.f3851HH = new ArrayList<>();
        this.f3852HI = new MediaCodec.BufferInfo();
        this.f3862HS = 1.0f;
        this.f3863HU = 1.0f;
        this.f3861HR = C7963C.TIME_UNSET;
        this.f3853HJ = new long[10];
        this.f3854HK = new long[10];
        this.f3855HL = new long[10];
        this.f3882IM = C7963C.TIME_UNSET;
        this.f3883IN = C7963C.TIME_UNSET;
        c1201d.m3279by(0);
        c1201d.f2302rH.order(ByteOrder.nativeOrder());
        this.f3868HZ = -1.0f;
        this.f3887Ic = 0;
        this.f3908Ix = 0;
        this.f3900Ip = -1;
        this.f3901Iq = -1;
        this.f3899Io = C7963C.TIME_UNSET;
        this.f3873ID = C7963C.TIME_UNSET;
        this.f3874IE = C7963C.TIME_UNSET;
        this.f3909Iy = 0;
        this.f3910Iz = 0;
    }

    /* renamed from: M */
    public void m4679M(boolean z) {
        this.f3879IJ = z;
    }

    /* renamed from: N */
    public void m4680N(boolean z) {
        this.f3913bi = z;
    }

    /* renamed from: O */
    public void m4681O(boolean z) {
        this.f3914bj = z;
    }

    @Override // com.applovin.exoplayer2.InterfaceC0901as
    /* renamed from: b */
    public final int mo2775b(C1468v c1468v) throws C1446p {
        try {
            return mo3112a(this.f3912bg, c1468v);
        } catch (C1209l.b e2) {
            throw m3804a(e2, c1468v, IronSourceConstants.NT_INSTANCE_LOAD);
        }
    }

    /* renamed from: jX */
    protected final void m4688jX() throws C1446p {
        C1468v c1468v;
        if (this.f3864HV != null || this.f3904It || (c1468v = this.f3916lS) == null) {
            return;
        }
        if (this.f3858HO == null && mo3134f(c1468v)) {
            m4674o(this.f3916lS);
            return;
        }
        m4657d(this.f3858HO);
        String str = this.f3916lS.f5539dz;
        InterfaceC1069f interfaceC1069f = this.f3857HN;
        if (interfaceC1069f != null) {
            if (this.f3859HP == null) {
                C1077n m4659e = m4659e(interfaceC1069f);
                if (m4659e == null) {
                    if (this.f3857HN.mo3677ht() == null) {
                        return;
                    }
                } else {
                    try {
                        this.f3859HP = new MediaCrypto(m4659e.f2707ey, m4659e.f2708su);
                        this.f3860HQ = !m4659e.f2709tp && this.f3859HP.requiresSecureDecoderComponent(str);
                    } catch (MediaCryptoException e2) {
                        throw m3804a(e2, this.f3916lS, 6006);
                    }
                }
            }
            if (C1077n.f2706to) {
                int mo3669P = this.f3857HN.mo3669P();
                if (mo3669P == 1) {
                    InterfaceC1069f.a aVar = (InterfaceC1069f.a) C1383a.checkNotNull(this.f3857HN.mo3677ht());
                    throw m3804a(aVar, this.f3916lS, aVar.errorCode);
                }
                if (mo3669P != 4) {
                    return;
                }
            }
        }
        try {
            m4645a(this.f3859HP, this.f3860HQ);
        } catch (a e3) {
            throw m3804a(e3, this.f3916lS, IronSourceConstants.NT_LOAD);
        }
    }

    /* renamed from: b */
    protected final void m4686b(C1446p c1446p) {
        this.f3880IK = c1446p;
    }

    /* renamed from: aL */
    protected final void m4684aL(long j2) throws C1446p {
        boolean z;
        C1468v m5829bp = this.f3850HG.m5829bp(j2);
        if (m5829bp == null && this.f3867HY) {
            m5829bp = this.f3850HG.pollFirst();
        }
        if (m5829bp != null) {
            this.f3856HM = m5829bp;
            z = true;
        } else {
            z = false;
        }
        if (z || (this.f3867HY && this.f3856HM != null)) {
            mo3121a(this.f3856HM, this.f3866HX);
            this.f3867HY = false;
        }
    }

    /* renamed from: jZ */
    protected final InterfaceC1204g m4690jZ() {
        return this.f3864HV;
    }

    /* renamed from: ka */
    protected final MediaFormat m4691ka() {
        return this.f3866HX;
    }

    /* renamed from: kb */
    protected final C1206i m4692kb() {
        return this.f3869Hk;
    }

    @Override // com.applovin.exoplayer2.AbstractC1085e
    /* renamed from: a */
    protected void mo3122a(boolean z, boolean z2) throws C1446p {
        this.f3881IL = new C0943e();
    }

    @Override // com.applovin.exoplayer2.AbstractC1085e
    /* renamed from: a */
    protected void mo3806a(C1468v[] c1468vArr, long j2, long j3) throws C1446p {
        if (this.f3883IN == C7963C.TIME_UNSET) {
            C1383a.checkState(this.f3882IM == C7963C.TIME_UNSET);
            this.f3882IM = j2;
            this.f3883IN = j3;
            return;
        }
        int i2 = this.f3884IO;
        if (i2 == this.f3854HK.length) {
            C1409q.m6001h("MediaCodecRenderer", "Too many stream changes, so dropping offset: " + this.f3854HK[this.f3884IO - 1]);
        } else {
            this.f3884IO = i2 + 1;
        }
        long[] jArr = this.f3853HJ;
        int i3 = this.f3884IO;
        jArr[i3 - 1] = j2;
        this.f3854HK[i3 - 1] = j3;
        this.f3855HL[i3 - 1] = this.f3873ID;
    }

    @Override // com.applovin.exoplayer2.AbstractC1085e
    /* renamed from: a */
    protected void mo3118a(long j2, boolean z) throws C1446p {
        this.f3875IF = false;
        this.f3876IG = false;
        this.f3878II = false;
        if (this.f3904It) {
            this.f3849HF.clear();
            this.f3848HE.clear();
            this.f3905Iu = false;
        } else {
            m4694ke();
        }
        if (this.f3850HG.size() > 0) {
            this.f3877IH = true;
        }
        this.f3850HG.clear();
        int i2 = this.f3884IO;
        if (i2 != 0) {
            this.f3883IN = this.f3854HK[i2 - 1];
            this.f3882IM = this.f3853HJ[i2 - 1];
            this.f3884IO = 0;
        }
    }

    @Override // com.applovin.exoplayer2.AbstractC1085e, com.applovin.exoplayer2.InterfaceC0900ar
    /* renamed from: a */
    public void mo2765a(float f2, float f3) throws C1446p {
        this.f3862HS = f2;
        this.f3863HU = f3;
        m4675p(this.f3865HW);
    }

    @Override // com.applovin.exoplayer2.AbstractC1085e
    /* renamed from: ac */
    protected void mo3126ac() {
        this.f3916lS = null;
        this.f3882IM = C7963C.TIME_UNSET;
        this.f3883IN = C7963C.TIME_UNSET;
        this.f3884IO = 0;
        m4695kf();
    }

    @Override // com.applovin.exoplayer2.AbstractC1085e
    /* renamed from: ad */
    protected void mo3127ad() {
        try {
            m4660kc();
            m4693kd();
        } finally {
            m4654c((InterfaceC1069f) null);
        }
    }

    /* renamed from: kc */
    private void m4660kc() {
        this.f3906Iv = false;
        this.f3849HF.clear();
        this.f3848HE.clear();
        this.f3905Iu = false;
        this.f3904It = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: kd */
    protected void m4693kd() {
        try {
            InterfaceC1204g interfaceC1204g = this.f3864HV;
            if (interfaceC1204g != null) {
                interfaceC1204g.release();
                this.f3881IL.f2296rw++;
                mo3136v(this.f3869Hk.name);
            }
            this.f3864HV = null;
            try {
                MediaCrypto mediaCrypto = this.f3859HP;
                if (mediaCrypto != null) {
                    mediaCrypto.release();
                }
            } finally {
            }
        } catch (Throwable th) {
            this.f3864HV = null;
            try {
                MediaCrypto mediaCrypto2 = this.f3859HP;
                if (mediaCrypto2 != null) {
                    mediaCrypto2.release();
                }
                throw th;
            } finally {
            }
        }
    }

    @Override // com.applovin.exoplayer2.InterfaceC0900ar
    /* renamed from: g */
    public void mo2770g(long j2, long j3) throws C1446p {
        boolean z = false;
        if (this.f3878II) {
            this.f3878II = false;
            m4670ks();
        }
        C1446p c1446p = this.f3880IK;
        if (c1446p != null) {
            this.f3880IK = null;
            throw c1446p;
        }
        try {
            if (this.f3876IG) {
                mo3133eC();
                return;
            }
            if (this.f3916lS != null || m4656cU(2)) {
                m4688jX();
                if (this.f3904It) {
                    C1391ah.m5838bg("bypassRender");
                    while (m4678u(j2, j3)) {
                    }
                    C1391ah.m5840pV();
                } else if (this.f3864HV != null) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    C1391ah.m5838bg("drainAndFeed");
                    while (m4677t(j2, j3) && m4649aM(elapsedRealtime)) {
                    }
                    while (m4665km() && m4649aM(elapsedRealtime)) {
                    }
                    C1391ah.m5840pV();
                } else {
                    this.f3881IL.f2298ry += m3812e(j2);
                    m4656cU(1);
                }
                this.f3881IL.m3275he();
            }
        } catch (IllegalStateException e2) {
            if (m4652b(e2)) {
                mo3135i(e2);
                if (C1392ai.acV >= 21 && m4658d(e2)) {
                    z = true;
                }
                if (z) {
                    m4693kd();
                }
                throw m3805a(mo4682a(e2, m4692kb()), this.f3916lS, z, 4003);
            }
            throw e2;
        }
    }

    /* renamed from: ke */
    protected final boolean m4694ke() throws C1446p {
        boolean m4695kf = m4695kf();
        if (m4695kf) {
            m4688jX();
        }
        return m4695kf;
    }

    /* renamed from: kf */
    protected boolean m4695kf() {
        if (this.f3864HV == null) {
            return false;
        }
        if (this.f3910Iz == 3 || this.f3889Ie || ((this.f3890If && !this.f3872IC) || (this.f3891Ig && this.f3871IB))) {
            m4693kd();
            return true;
        }
        m4661kg();
        return false;
    }

    /* renamed from: kg */
    private void m4661kg() {
        try {
            this.f3864HV.mo4546dI();
        } finally {
            mo4696kh();
        }
    }

    /* renamed from: kh */
    protected void mo4696kh() {
        m4663kk();
        m4664kl();
        this.f3899Io = C7963C.TIME_UNSET;
        this.f3871IB = false;
        this.f3870IA = false;
        this.f3895Ik = false;
        this.f3896Il = false;
        this.f3902Ir = false;
        this.f3903Is = false;
        this.f3851HH.clear();
        this.f3873ID = C7963C.TIME_UNSET;
        this.f3874IE = C7963C.TIME_UNSET;
        C1202e c1202e = this.f3898In;
        if (c1202e != null) {
            c1202e.m4601Y();
        }
        this.f3909Iy = 0;
        this.f3910Iz = 0;
        this.f3908Ix = this.f3907Iw ? 1 : 0;
    }

    /* renamed from: ki */
    protected void m4697ki() {
        mo4696kh();
        this.f3880IK = null;
        this.f3898In = null;
        this.f3885Ia = null;
        this.f3869Hk = null;
        this.f3865HW = null;
        this.f3866HX = null;
        this.f3867HY = false;
        this.f3872IC = false;
        this.f3868HZ = -1.0f;
        this.f3887Ic = 0;
        this.f3888Id = false;
        this.f3889Ie = false;
        this.f3890If = false;
        this.f3891Ig = false;
        this.f3892Ih = false;
        this.f3893Ii = false;
        this.f3894Ij = false;
        this.f3897Im = false;
        this.f3907Iw = false;
        this.f3908Ix = 0;
        this.f3860HQ = false;
    }

    /* renamed from: a */
    protected C1205h mo4682a(Throwable th, C1206i c1206i) {
        return new C1205h(th, c1206i);
    }

    /* renamed from: cU */
    private boolean m4656cU(int i2) throws C1446p {
        C1469w ae = m3807ae();
        this.f3846HC.clear();
        int a2 = m3803a(ae, this.f3846HC, i2 | 4);
        if (a2 == -5) {
            mo3115a(ae);
            return true;
        }
        if (a2 != -4 || !this.f3846HC.m3261gY()) {
            return false;
        }
        this.f3875IF = true;
        m4670ks();
        return false;
    }

    /* renamed from: a */
    private void m4645a(MediaCrypto mediaCrypto, boolean z) throws a {
        if (this.f3885Ia == null) {
            try {
                List<C1206i> m4638P = m4638P(z);
                ArrayDeque<C1206i> arrayDeque = new ArrayDeque<>();
                this.f3885Ia = arrayDeque;
                if (this.f3911bf) {
                    arrayDeque.addAll(m4638P);
                } else if (!m4638P.isEmpty()) {
                    this.f3885Ia.add(m4638P.get(0));
                }
                this.f3886Ib = null;
            } catch (C1209l.b e2) {
                throw new a(this.f3916lS, e2, z, -49998);
            }
        }
        if (this.f3885Ia.isEmpty()) {
            throw new a(this.f3916lS, (Throwable) null, z, -49999);
        }
        while (this.f3864HV == null) {
            C1206i peekFirst = this.f3885Ia.peekFirst();
            if (!mo4683a(peekFirst)) {
                return;
            }
            try {
                m4646a(peekFirst, mediaCrypto);
            } catch (Exception e3) {
                C1409q.m5996b("MediaCodecRenderer", "Failed to initialize decoder: " + peekFirst, e3);
                this.f3885Ia.removeFirst();
                a aVar = new a(this.f3916lS, e3, z, peekFirst);
                mo3135i(aVar);
                if (this.f3886Ib != null) {
                    this.f3886Ib = this.f3886Ib.m4701a(aVar);
                } else {
                    this.f3886Ib = aVar;
                }
                if (this.f3885Ia.isEmpty()) {
                    throw this.f3886Ib;
                }
            }
        }
        this.f3885Ia = null;
    }

    /* renamed from: P */
    private List<C1206i> m4638P(boolean z) throws C1209l.b {
        List<C1206i> mo3117a = mo3117a(this.f3912bg, this.f3916lS, z);
        if (mo3117a.isEmpty() && z) {
            mo3117a = mo3117a(this.f3912bg, this.f3916lS, false);
            if (!mo3117a.isEmpty()) {
                C1409q.m6001h("MediaCodecRenderer", "Drm session requires secure decoder for " + this.f3916lS.f5539dz + ", but no secure decoder available. Trying to proceed with " + mo3117a + ".");
            }
        }
        return mo3117a;
    }

    /* renamed from: o */
    private void m4674o(C1468v c1468v) {
        m4660kc();
        String str = c1468v.f5539dz;
        if (!MimeTypes.AUDIO_AAC.equals(str) && !MimeTypes.AUDIO_MPEG.equals(str) && !MimeTypes.AUDIO_OPUS.equals(str)) {
            this.f3849HF.m4594cQ(1);
        } else {
            this.f3849HF.m4594cQ(32);
        }
        this.f3904It = true;
    }

    /* renamed from: a */
    private void m4646a(C1206i c1206i, MediaCrypto mediaCrypto) throws Exception {
        InterfaceC1204g mo4556b;
        String str = c1206i.name;
        float mo3110a = C1392ai.acV < 23 ? -1.0f : mo3110a(this.f3863HU, this.f3916lS, m3808af());
        float f2 = mo3110a > this.f3845HB ? mo3110a : -1.0f;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        C1391ah.m5838bg("createCodec:" + str);
        InterfaceC1204g.a mo3116a = mo3116a(c1206i, this.f3916lS, mediaCrypto, f2);
        if (this.f3879IJ && C1392ai.acV >= 23) {
            mo4556b = new C1198a.a(mo2752M(), this.f3913bi, this.f3914bj).mo4556b(mo3116a);
        } else {
            mo4556b = this.f3844HA.mo4556b(mo3116a);
        }
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        this.f3864HV = mo4556b;
        this.f3869Hk = c1206i;
        this.f3868HZ = f2;
        this.f3865HW = this.f3916lS;
        this.f3887Ic = m4640R(str);
        this.f3888Id = m4648a(str, this.f3865HW);
        this.f3889Ie = m4639Q(str);
        this.f3890If = m4641S(str);
        this.f3891Ig = m4642T(str);
        this.f3892Ih = m4644V(str);
        this.f3893Ii = m4643U(str);
        this.f3894Ij = m4653b(str, this.f3865HW);
        this.f3897Im = m4651b(c1206i) || mo4689jY();
        if (mo4556b.mo4548jC()) {
            this.f3907Iw = true;
            this.f3908Ix = 1;
            this.f3895Ik = this.f3887Ic != 0;
        }
        if ("c2.android.mp3.decoder".equals(c1206i.name)) {
            this.f3898In = new C1202e();
        }
        if (mo2755P() == 2) {
            this.f3899Io = SystemClock.elapsedRealtime() + 1000;
        }
        this.f3881IL.f2295rv++;
        mo3131e(str, elapsedRealtime2, elapsedRealtime2 - elapsedRealtime);
    }

    /* renamed from: aM */
    private boolean m4649aM(long j2) {
        return this.f3861HR == C7963C.TIME_UNSET || SystemClock.elapsedRealtime() - j2 < this.f3861HR;
    }

    /* renamed from: kj */
    private boolean m4662kj() {
        return this.f3901Iq >= 0;
    }

    /* renamed from: kk */
    private void m4663kk() {
        this.f3900Ip = -1;
        this.f3847HD.f2302rH = null;
    }

    /* renamed from: kl */
    private void m4664kl() {
        this.f3901Iq = -1;
        this.f3915kT = null;
    }

    /* renamed from: c */
    private void m4654c(InterfaceC1069f interfaceC1069f) {
        InterfaceC1069f.CC.m3743a(this.f3858HO, interfaceC1069f);
        this.f3858HO = interfaceC1069f;
    }

    /* renamed from: d */
    private void m4657d(InterfaceC1069f interfaceC1069f) {
        InterfaceC1069f.CC.m3743a(this.f3857HN, interfaceC1069f);
        this.f3857HN = interfaceC1069f;
    }

    /* renamed from: km */
    private boolean m4665km() throws C1446p {
        InterfaceC1204g interfaceC1204g = this.f3864HV;
        if (interfaceC1204g == null || this.f3909Iy == 2 || this.f3875IF) {
            return false;
        }
        if (this.f3900Ip < 0) {
            int mo4549jD = interfaceC1204g.mo4549jD();
            this.f3900Ip = mo4549jD;
            if (mo4549jD < 0) {
                return false;
            }
            this.f3847HD.f2302rH = this.f3864HV.mo4543cH(mo4549jD);
            this.f3847HD.clear();
        }
        if (this.f3909Iy == 1) {
            if (!this.f3897Im) {
                this.f3871IB = true;
                this.f3864HV.mo4539a(this.f3900Ip, 0, 0, 0L, 4);
                m4663kk();
            }
            this.f3909Iy = 2;
            return false;
        }
        if (this.f3895Ik) {
            this.f3895Ik = false;
            ByteBuffer byteBuffer = this.f3847HD.f2302rH;
            byte[] bArr = f3843Hz;
            byteBuffer.put(bArr);
            this.f3864HV.mo4539a(this.f3900Ip, 0, bArr.length, 0L, 0);
            m4663kk();
            this.f3870IA = true;
            return true;
        }
        if (this.f3908Ix == 1) {
            for (int i2 = 0; i2 < this.f3865HW.f5510dB.size(); i2++) {
                this.f3847HD.f2302rH.put(this.f3865HW.f5510dB.get(i2));
            }
            this.f3908Ix = 2;
        }
        int position = this.f3847HD.f2302rH.position();
        C1469w ae = m3807ae();
        try {
            int a2 = m3803a(ae, this.f3847HD, 0);
            if (mo2757R()) {
                this.f3874IE = this.f3873ID;
            }
            if (a2 == -3) {
                return false;
            }
            if (a2 == -5) {
                if (this.f3908Ix == 2) {
                    this.f3847HD.clear();
                    this.f3908Ix = 1;
                }
                mo3115a(ae);
                return true;
            }
            if (this.f3847HD.m3261gY()) {
                if (this.f3908Ix == 2) {
                    this.f3847HD.clear();
                    this.f3908Ix = 1;
                }
                this.f3875IF = true;
                if (!this.f3870IA) {
                    m4670ks();
                    return false;
                }
                try {
                    if (!this.f3897Im) {
                        this.f3871IB = true;
                        this.f3864HV.mo4539a(this.f3900Ip, 0, 0, 0L, 4);
                        m4663kk();
                    }
                    return false;
                } catch (MediaCodec.CryptoException e2) {
                    throw m3804a(e2, this.f3916lS, C1253h.m4882r(e2.getErrorCode()));
                }
            }
            if (!this.f3870IA && !this.f3847HD.m3262gZ()) {
                this.f3847HD.clear();
                if (this.f3908Ix == 2) {
                    this.f3908Ix = 1;
                }
                return true;
            }
            boolean m3280hg = this.f3847HD.m3280hg();
            if (m3280hg) {
                this.f3847HD.f2301rG.m3265bw(position);
            }
            if (this.f3888Id && !m3280hg) {
                C1414v.m6034m(this.f3847HD.f2302rH);
                if (this.f3847HD.f2302rH.position() == 0) {
                    return true;
                }
                this.f3888Id = false;
            }
            long j2 = this.f3847HD.f2304rJ;
            C1202e c1202e = this.f3898In;
            if (c1202e != null) {
                j2 = c1202e.m4602a(this.f3916lS, this.f3847HD);
                this.f3873ID = Math.max(this.f3873ID, this.f3898In.m4603k(this.f3916lS));
            }
            long j3 = j2;
            if (this.f3847HD.m3260gX()) {
                this.f3851HH.add(Long.valueOf(j3));
            }
            if (this.f3877IH) {
                this.f3850HG.m5828a(j3, this.f3916lS);
                this.f3877IH = false;
            }
            this.f3873ID = Math.max(this.f3873ID, j3);
            this.f3847HD.m3281hh();
            if (this.f3847HD.m3263ha()) {
                mo4687f(this.f3847HD);
            }
            mo3120a(this.f3847HD);
            try {
                if (m3280hg) {
                    this.f3864HV.mo4540a(this.f3900Ip, 0, this.f3847HD.f2301rG, j3, 0);
                } else {
                    this.f3864HV.mo4539a(this.f3900Ip, 0, this.f3847HD.f2302rH.limit(), j3, 0);
                }
                m4663kk();
                this.f3870IA = true;
                this.f3908Ix = 0;
                this.f3881IL.f2297rx++;
                return true;
            } catch (MediaCodec.CryptoException e3) {
                throw m3804a(e3, this.f3916lS, C1253h.m4882r(e3.getErrorCode()));
            }
        } catch (C0945g.a e4) {
            mo3135i(e4);
            m4656cU(0);
            m4661kg();
            return true;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0080, code lost:
    
        if (m4667kp() == false) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00cf, code lost:
    
        r7 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00b2, code lost:
    
        if (m4667kp() == false) goto L69;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected com.applovin.exoplayer2.p024c.C0946h mo3115a(com.applovin.exoplayer2.C1469w r12) throws com.applovin.exoplayer2.C1446p {
        /*
            Method dump skipped, instructions count: 248
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.p039f.AbstractC1207j.mo3115a(com.applovin.exoplayer2.w):com.applovin.exoplayer2.c.h");
    }

    /* renamed from: aN */
    protected void mo4685aN(long j2) {
        while (true) {
            int i2 = this.f3884IO;
            if (i2 == 0 || j2 < this.f3855HL[0]) {
                return;
            }
            long[] jArr = this.f3853HJ;
            this.f3882IM = jArr[0];
            this.f3883IN = this.f3854HK[0];
            int i3 = i2 - 1;
            this.f3884IO = i3;
            System.arraycopy(jArr, 1, jArr, 0, i3);
            long[] jArr2 = this.f3854HK;
            System.arraycopy(jArr2, 1, jArr2, 0, this.f3884IO);
            long[] jArr3 = this.f3855HL;
            System.arraycopy(jArr3, 1, jArr3, 0, this.f3884IO);
            mo3132eB();
        }
    }

    /* renamed from: a */
    protected C0946h mo3114a(C1206i c1206i, C1468v c1468v, C1468v c1468v2) {
        return new C0946h(c1206i.name, c1468v, c1468v2, 0, 1);
    }

    @Override // com.applovin.exoplayer2.InterfaceC0900ar
    /* renamed from: cR */
    public boolean mo2768cR() {
        return this.f3876IG;
    }

    @Override // com.applovin.exoplayer2.InterfaceC0900ar
    public boolean isReady() {
        return this.f3916lS != null && (m3811ai() || m4662kj() || (this.f3899Io != C7963C.TIME_UNSET && SystemClock.elapsedRealtime() < this.f3899Io));
    }

    /* renamed from: kn */
    protected float m4698kn() {
        return this.f3862HS;
    }

    /* renamed from: p */
    private boolean m4675p(C1468v c1468v) throws C1446p {
        if (C1392ai.acV >= 23 && this.f3864HV != null && this.f3910Iz != 3 && mo2755P() != 0) {
            float mo3110a = mo3110a(this.f3863HU, c1468v, m3808af());
            float f2 = this.f3868HZ;
            if (f2 == mo3110a) {
                return true;
            }
            if (mo3110a == -1.0f) {
                m4668kq();
                return false;
            }
            if (f2 == -1.0f && mo3110a <= this.f3845HB) {
                return true;
            }
            Bundle bundle = new Bundle();
            bundle.putFloat("operating-rate", mo3110a);
            this.f3864HV.mo4552u(bundle);
            this.f3868HZ = mo3110a;
        }
        return true;
    }

    /* renamed from: ko */
    private boolean m4666ko() {
        if (this.f3870IA) {
            this.f3909Iy = 1;
            if (this.f3889Ie || this.f3891Ig) {
                this.f3910Iz = 3;
                return false;
            }
            this.f3910Iz = 1;
        }
        return true;
    }

    /* renamed from: kp */
    private boolean m4667kp() throws C1446p {
        if (this.f3870IA) {
            this.f3909Iy = 1;
            if (this.f3889Ie || this.f3891Ig) {
                this.f3910Iz = 3;
                return false;
            }
            this.f3910Iz = 2;
        } else {
            m4672kw();
        }
        return true;
    }

    /* renamed from: kq */
    private void m4668kq() throws C1446p {
        if (this.f3870IA) {
            this.f3909Iy = 1;
            this.f3910Iz = 3;
        } else {
            m4671kv();
        }
    }

    /* renamed from: t */
    private boolean m4677t(long j2, long j3) throws C1446p {
        boolean z;
        boolean mo3123a;
        int mo4538a;
        if (!m4662kj()) {
            if (this.f3892Ih && this.f3871IB) {
                try {
                    mo4538a = this.f3864HV.mo4538a(this.f3852HI);
                } catch (IllegalStateException unused) {
                    m4670ks();
                    if (this.f3876IG) {
                        m4693kd();
                    }
                    return false;
                }
            } else {
                mo4538a = this.f3864HV.mo4538a(this.f3852HI);
            }
            if (mo4538a < 0) {
                if (mo4538a == -2) {
                    m4669kr();
                    return true;
                }
                if (this.f3897Im && (this.f3875IF || this.f3909Iy == 2)) {
                    m4670ks();
                }
                return false;
            }
            if (this.f3896Il) {
                this.f3896Il = false;
                this.f3864HV.mo4551l(mo4538a, false);
                return true;
            }
            if (this.f3852HI.size == 0 && (this.f3852HI.flags & 4) != 0) {
                m4670ks();
                return false;
            }
            this.f3901Iq = mo4538a;
            ByteBuffer mo4544cI = this.f3864HV.mo4544cI(mo4538a);
            this.f3915kT = mo4544cI;
            if (mo4544cI != null) {
                mo4544cI.position(this.f3852HI.offset);
                this.f3915kT.limit(this.f3852HI.offset + this.f3852HI.size);
            }
            if (this.f3893Ii && this.f3852HI.presentationTimeUs == 0 && (this.f3852HI.flags & 4) != 0) {
                long j4 = this.f3873ID;
                if (j4 != C7963C.TIME_UNSET) {
                    this.f3852HI.presentationTimeUs = j4;
                }
            }
            this.f3902Ir = m4650aO(this.f3852HI.presentationTimeUs);
            this.f3903Is = this.f3874IE == this.f3852HI.presentationTimeUs;
            m4684aL(this.f3852HI.presentationTimeUs);
        }
        if (this.f3892Ih && this.f3871IB) {
            try {
                z = false;
                try {
                    mo3123a = mo3123a(j2, j3, this.f3864HV, this.f3915kT, this.f3901Iq, this.f3852HI.flags, 1, this.f3852HI.presentationTimeUs, this.f3902Ir, this.f3903Is, this.f3856HM);
                } catch (IllegalStateException unused2) {
                    m4670ks();
                    if (this.f3876IG) {
                        m4693kd();
                    }
                    return z;
                }
            } catch (IllegalStateException unused3) {
                z = false;
            }
        } else {
            z = false;
            mo3123a = mo3123a(j2, j3, this.f3864HV, this.f3915kT, this.f3901Iq, this.f3852HI.flags, 1, this.f3852HI.presentationTimeUs, this.f3902Ir, this.f3903Is, this.f3856HM);
        }
        if (mo3123a) {
            mo4685aN(this.f3852HI.presentationTimeUs);
            boolean z2 = (this.f3852HI.flags & 4) != 0;
            m4664kl();
            if (!z2) {
                return true;
            }
            m4670ks();
        }
        return z;
    }

    /* renamed from: kr */
    private void m4669kr() {
        this.f3872IC = true;
        MediaFormat mo4550jE = this.f3864HV.mo4550jE();
        if (this.f3887Ic != 0 && mo4550jE.getInteger("width") == 32 && mo4550jE.getInteger("height") == 32) {
            this.f3896Il = true;
            return;
        }
        if (this.f3894Ij) {
            mo4550jE.setInteger("channel-count", 1);
        }
        this.f3866HX = mo4550jE;
        this.f3867HY = true;
    }

    /* renamed from: ks */
    private void m4670ks() throws C1446p {
        int i2 = this.f3910Iz;
        if (i2 == 1) {
            m4661kg();
            return;
        }
        if (i2 == 2) {
            m4661kg();
            m4672kw();
        } else if (i2 == 3) {
            m4671kv();
        } else {
            this.f3876IG = true;
            mo3133eC();
        }
    }

    /* renamed from: kt */
    protected final void m4699kt() {
        this.f3878II = true;
    }

    /* renamed from: ku */
    protected final long m4700ku() {
        return this.f3883IN;
    }

    /* renamed from: q */
    protected static boolean m4676q(C1468v c1468v) {
        return c1468v.f5526dR == 0 || c1468v.f5526dR == 2;
    }

    /* renamed from: a */
    private boolean m4647a(C1206i c1206i, C1468v c1468v, InterfaceC1069f interfaceC1069f, InterfaceC1069f interfaceC1069f2) throws C1446p {
        C1077n m4659e;
        if (interfaceC1069f == interfaceC1069f2) {
            return false;
        }
        if (interfaceC1069f2 == null || interfaceC1069f == null || C1392ai.acV < 23 || C1253h.f4079an.equals(interfaceC1069f.mo3678hu()) || C1253h.f4079an.equals(interfaceC1069f2.mo3678hu()) || (m4659e = m4659e(interfaceC1069f2)) == null) {
            return true;
        }
        return !c1206i.f3836Hu && (m4659e.f2709tp ? false : interfaceC1069f2.mo3668A(c1468v.f5539dz));
    }

    /* renamed from: kv */
    private void m4671kv() throws C1446p {
        m4693kd();
        m4688jX();
    }

    /* renamed from: aO */
    private boolean m4650aO(long j2) {
        int size = this.f3851HH.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (this.f3851HH.get(i2).longValue() == j2) {
                this.f3851HH.remove(i2);
                return true;
            }
        }
        return false;
    }

    /* renamed from: kw */
    private void m4672kw() throws C1446p {
        try {
            this.f3859HP.setMediaDrmSession(m4659e(this.f3858HO).f2708su);
            m4657d(this.f3858HO);
            this.f3909Iy = 0;
            this.f3910Iz = 0;
        } catch (MediaCryptoException e2) {
            throw m3804a(e2, this.f3916lS, 6006);
        }
    }

    /* renamed from: e */
    private C1077n m4659e(InterfaceC1069f interfaceC1069f) throws C1446p {
        InterfaceC0940b mo3679hv = interfaceC1069f.mo3679hv();
        if (mo3679hv != null && !(mo3679hv instanceof C1077n)) {
            throw m3804a(new IllegalArgumentException("Expecting FrameworkCryptoConfig but found: " + mo3679hv), this.f3916lS, AdError.MEDIAVIEW_MISSING_ERROR_CODE);
        }
        return (C1077n) mo3679hv;
    }

    /* renamed from: u */
    private boolean m4678u(long j2, long j3) throws C1446p {
        C1383a.checkState(!this.f3876IG);
        if (this.f3849HF.m4599jS()) {
            if (!mo3123a(j2, j3, null, this.f3849HF.f2302rH, this.f3901Iq, 0, this.f3849HF.m4596iI(), this.f3849HF.m4597jQ(), this.f3849HF.m3260gX(), this.f3849HF.m3261gY(), this.f3856HM)) {
                return false;
            }
            mo4685aN(this.f3849HF.m4598jR());
            this.f3849HF.clear();
        }
        if (this.f3875IF) {
            this.f3876IG = true;
            return false;
        }
        if (this.f3905Iu) {
            C1383a.checkState(this.f3849HF.m4595d(this.f3848HE));
            this.f3905Iu = false;
        }
        if (this.f3906Iv) {
            if (this.f3849HF.m4599jS()) {
                return true;
            }
            m4660kc();
            this.f3906Iv = false;
            m4688jX();
            if (!this.f3904It) {
                return false;
            }
        }
        m4673kx();
        if (this.f3849HF.m4599jS()) {
            this.f3849HF.m3281hh();
        }
        return this.f3849HF.m4599jS() || this.f3875IF || this.f3906Iv;
    }

    /* renamed from: kx */
    private void m4673kx() throws C1446p {
        C1383a.checkState(!this.f3875IF);
        C1469w ae = m3807ae();
        this.f3848HE.clear();
        do {
            this.f3848HE.clear();
            int a2 = m3803a(ae, this.f3848HE, 0);
            if (a2 == -5) {
                mo3115a(ae);
                return;
            }
            if (a2 != -4) {
                if (a2 != -3) {
                    throw new IllegalStateException();
                }
                return;
            } else {
                if (this.f3848HE.m3261gY()) {
                    this.f3875IF = true;
                    return;
                }
                if (this.f3877IH) {
                    C1468v c1468v = (C1468v) C1383a.checkNotNull(this.f3916lS);
                    this.f3856HM = c1468v;
                    mo3121a(c1468v, (MediaFormat) null);
                    this.f3877IH = false;
                }
                this.f3848HE.m3281hh();
            }
        } while (this.f3849HF.m4595d(this.f3848HE));
        this.f3905Iu = true;
    }

    /* renamed from: b */
    private static boolean m4652b(IllegalStateException illegalStateException) {
        if (C1392ai.acV >= 21 && m4655c(illegalStateException)) {
            return true;
        }
        StackTraceElement[] stackTrace = illegalStateException.getStackTrace();
        return stackTrace.length > 0 && stackTrace[0].getClassName().equals("android.media.MediaCodec");
    }

    /* renamed from: c */
    private static boolean m4655c(IllegalStateException illegalStateException) {
        return illegalStateException instanceof MediaCodec.CodecException;
    }

    /* renamed from: d */
    private static boolean m4658d(IllegalStateException illegalStateException) {
        if (illegalStateException instanceof MediaCodec.CodecException) {
            return ((MediaCodec.CodecException) illegalStateException).isRecoverable();
        }
        return false;
    }

    /* renamed from: Q */
    private static boolean m4639Q(String str) {
        return C1392ai.acV < 18 || (C1392ai.acV == 18 && ("OMX.SEC.avc.dec".equals(str) || "OMX.SEC.avc.dec.secure".equals(str))) || (C1392ai.acV == 19 && C1392ai.acY.startsWith("SM-G800") && ("OMX.Exynos.avc.dec".equals(str) || "OMX.Exynos.avc.dec.secure".equals(str)));
    }

    /* renamed from: R */
    private int m4640R(String str) {
        if (C1392ai.acV <= 25 && "OMX.Exynos.avc.dec.secure".equals(str) && (C1392ai.acY.startsWith("SM-T585") || C1392ai.acY.startsWith("SM-A510") || C1392ai.acY.startsWith("SM-A520") || C1392ai.acY.startsWith("SM-J700"))) {
            return 2;
        }
        if (C1392ai.acV >= 24) {
            return 0;
        }
        if ("OMX.Nvidia.h264.decode".equals(str) || "OMX.Nvidia.h264.decode.secure".equals(str)) {
            return ("flounder".equals(C1392ai.acW) || "flounder_lte".equals(C1392ai.acW) || "grouper".equals(C1392ai.acW) || "tilapia".equals(C1392ai.acW)) ? 1 : 0;
        }
        return 0;
    }

    /* renamed from: a */
    private static boolean m4648a(String str, C1468v c1468v) {
        return C1392ai.acV < 21 && c1468v.f5510dB.isEmpty() && "OMX.MTK.VIDEO.DECODER.AVC".equals(str);
    }

    /* renamed from: S */
    private static boolean m4641S(String str) {
        return C1392ai.acV == 29 && "c2.android.aac.decoder".equals(str);
    }

    /* renamed from: b */
    private static boolean m4651b(C1206i c1206i) {
        String str = c1206i.name;
        return (C1392ai.acV <= 25 && "OMX.rk.video_decoder.avc".equals(str)) || (C1392ai.acV <= 17 && "OMX.allwinner.video.decoder.avc".equals(str)) || ((C1392ai.acV <= 29 && ("OMX.broadcom.video_decoder.tunnel".equals(str) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str))) || ("Amazon".equals(C1392ai.acX) && "AFTS".equals(C1392ai.acY) && c1206i.f3836Hu));
    }

    /* renamed from: T */
    private static boolean m4642T(String str) {
        return (C1392ai.acV <= 23 && "OMX.google.vorbis.decoder".equals(str)) || (C1392ai.acV <= 19 && (("hb2000".equals(C1392ai.acW) || "stvm8".equals(C1392ai.acW)) && ("OMX.amlogic.avc.decoder.awesome".equals(str) || "OMX.amlogic.avc.decoder.awesome.secure".equals(str))));
    }

    /* renamed from: U */
    private static boolean m4643U(String str) {
        return C1392ai.acV < 21 && "OMX.SEC.mp3.dec".equals(str) && "samsung".equals(C1392ai.acX) && (C1392ai.acW.startsWith("baffin") || C1392ai.acW.startsWith("grand") || C1392ai.acW.startsWith("fortuna") || C1392ai.acW.startsWith("gprimelte") || C1392ai.acW.startsWith("j2y18lte") || C1392ai.acW.startsWith("ms01"));
    }

    /* renamed from: V */
    private static boolean m4644V(String str) {
        return C1392ai.acV == 21 && "OMX.google.aac.decoder".equals(str);
    }

    /* renamed from: b */
    private static boolean m4653b(String str, C1468v c1468v) {
        return C1392ai.acV <= 18 && c1468v.f5520dL == 1 && "OMX.MTK.AUDIO.DECODER.MP3".equals(str);
    }
}
