package com.applovin.exoplayer2.p023b;

import android.content.Context;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import com.applovin.exoplayer2.C0895am;
import com.applovin.exoplayer2.C1446p;
import com.applovin.exoplayer2.C1468v;
import com.applovin.exoplayer2.C1469w;
import com.applovin.exoplayer2.InterfaceC0900ar;
import com.applovin.exoplayer2.InterfaceC0901as;
import com.applovin.exoplayer2.p023b.InterfaceC0916g;
import com.applovin.exoplayer2.p023b.InterfaceC0917h;
import com.applovin.exoplayer2.p024c.C0945g;
import com.applovin.exoplayer2.p024c.C0946h;
import com.applovin.exoplayer2.p039f.AbstractC1207j;
import com.applovin.exoplayer2.p039f.C1206i;
import com.applovin.exoplayer2.p039f.C1209l;
import com.applovin.exoplayer2.p039f.InterfaceC1204g;
import com.applovin.exoplayer2.p039f.InterfaceC1208k;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1409q;
import com.applovin.exoplayer2.p063l.C1412t;
import com.applovin.exoplayer2.p063l.C1413u;
import com.applovin.exoplayer2.p063l.InterfaceC1411s;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import tv.danmaku.ijk.media.player.misc.IMediaFormat;

/* renamed from: com.applovin.exoplayer2.b.q */
/* loaded from: classes.dex */
public class C0926q extends AbstractC1207j implements InterfaceC1411s {

    /* renamed from: E */
    private final Context f2139E;

    /* renamed from: mo */
    private final InterfaceC0916g.a f2140mo;

    /* renamed from: mp */
    private final InterfaceC0917h f2141mp;

    /* renamed from: mq */
    private int f2142mq;

    /* renamed from: mr */
    private boolean f2143mr;

    /* renamed from: ms */
    private C1468v f2144ms;

    /* renamed from: mt */
    private long f2145mt;

    /* renamed from: mu */
    private boolean f2146mu;

    /* renamed from: mv */
    private boolean f2147mv;

    /* renamed from: mw */
    private boolean f2148mw;

    /* renamed from: mx */
    private boolean f2149mx;

    /* renamed from: my */
    private InterfaceC0900ar.a f2150my;

    @Override // com.applovin.exoplayer2.AbstractC1085e, com.applovin.exoplayer2.InterfaceC0900ar
    /* renamed from: O */
    public InterfaceC1411s mo2754O() {
        return this;
    }

    @Override // com.applovin.exoplayer2.InterfaceC0900ar, com.applovin.exoplayer2.InterfaceC0901as
    public String getName() {
        return "MediaCodecAudioRenderer";
    }

    public C0926q(Context context, InterfaceC1208k interfaceC1208k, boolean z, Handler handler, InterfaceC0916g interfaceC0916g, InterfaceC0917h interfaceC0917h) {
        this(context, InterfaceC1204g.b.f3830Hp, interfaceC1208k, z, handler, interfaceC0916g, interfaceC0917h);
    }

    public C0926q(Context context, InterfaceC1204g.b bVar, InterfaceC1208k interfaceC1208k, boolean z, Handler handler, InterfaceC0916g interfaceC0916g, InterfaceC0917h interfaceC0917h) {
        super(1, bVar, interfaceC1208k, z, 44100.0f);
        this.f2139E = context.getApplicationContext();
        this.f2141mp = interfaceC0917h;
        this.f2140mo = new InterfaceC0916g.a(handler, interfaceC0916g);
        interfaceC0917h.mo2955a(new a());
    }

    @Override // com.applovin.exoplayer2.p039f.AbstractC1207j
    /* renamed from: a */
    protected int mo3112a(InterfaceC1208k interfaceC1208k, C1468v c1468v) throws C1209l.b {
        if (!C1413u.m6013aW(c1468v.f5539dz)) {
            return InterfaceC0901as.CC.m2777ae(0);
        }
        int i2 = C1392ai.acV >= 21 ? 32 : 0;
        boolean z = c1468v.f5526dR != 0;
        boolean q2 = m4676q(c1468v);
        int i3 = 8;
        if (q2 && this.f2141mp.mo2962d(c1468v) && (!z || C1209l.m4740ky() != null)) {
            return InterfaceC0901as.CC.m2776a(4, 8, i2);
        }
        if (MimeTypes.AUDIO_RAW.equals(c1468v.f5539dz) && !this.f2141mp.mo2962d(c1468v)) {
            return InterfaceC0901as.CC.m2777ae(1);
        }
        if (!this.f2141mp.mo2962d(C1392ai.m5913l(2, c1468v.f5520dL, c1468v.f5521dM))) {
            return InterfaceC0901as.CC.m2777ae(1);
        }
        List<C1206i> mo3117a = mo3117a(interfaceC1208k, c1468v, false);
        if (mo3117a.isEmpty()) {
            return InterfaceC0901as.CC.m2777ae(1);
        }
        if (!q2) {
            return InterfaceC0901as.CC.m2777ae(2);
        }
        C1206i c1206i = mo3117a.get(0);
        boolean m4635l = c1206i.m4635l(c1468v);
        if (m4635l && c1206i.m4637n(c1468v)) {
            i3 = 16;
        }
        return InterfaceC0901as.CC.m2776a(m4635l ? 4 : 3, i3, i2);
    }

    @Override // com.applovin.exoplayer2.p039f.AbstractC1207j
    /* renamed from: a */
    protected List<C1206i> mo3117a(InterfaceC1208k interfaceC1208k, C1468v c1468v, boolean z) throws C1209l.b {
        C1206i m4740ky;
        String str = c1468v.f5539dz;
        if (str == null) {
            return Collections.emptyList();
        }
        if (this.f2141mp.mo2962d(c1468v) && (m4740ky = C1209l.m4740ky()) != null) {
            return Collections.singletonList(m4740ky);
        }
        List<C1206i> m4715a = C1209l.m4715a(interfaceC1208k.getDecoderInfos(str, z, false), c1468v);
        if (MimeTypes.AUDIO_E_AC3_JOC.equals(str)) {
            ArrayList arrayList = new ArrayList(m4715a);
            arrayList.addAll(interfaceC1208k.getDecoderInfos(MimeTypes.AUDIO_E_AC3, z, false));
            m4715a = arrayList;
        }
        return Collections.unmodifiableList(m4715a);
    }

    @Override // com.applovin.exoplayer2.p039f.AbstractC1207j
    /* renamed from: f */
    protected boolean mo3134f(C1468v c1468v) {
        return this.f2141mp.mo2962d(c1468v);
    }

    @Override // com.applovin.exoplayer2.p039f.AbstractC1207j
    /* renamed from: a */
    protected InterfaceC1204g.a mo3116a(C1206i c1206i, C1468v c1468v, MediaCrypto mediaCrypto, float f2) {
        this.f2142mq = m3111a(c1206i, c1468v, m3808af());
        this.f2143mr = m3109x(c1206i.name);
        MediaFormat m3113a = m3113a(c1468v, c1206i.f3833Hr, this.f2142mq, f2);
        this.f2144ms = MimeTypes.AUDIO_RAW.equals(c1206i.f3841eg) && !MimeTypes.AUDIO_RAW.equals(c1468v.f5539dz) ? c1468v : null;
        return InterfaceC1204g.a.m4607a(c1206i, m3113a, c1468v, mediaCrypto);
    }

    @Override // com.applovin.exoplayer2.p039f.AbstractC1207j
    /* renamed from: a */
    protected C0946h mo3114a(C1206i c1206i, C1468v c1468v, C1468v c1468v2) {
        C0946h m4629a = c1206i.m4629a(c1468v, c1468v2);
        int i2 = m4629a.f2313rR;
        if (m3104a(c1206i, c1468v2) > this.f2142mq) {
            i2 |= 64;
        }
        int i3 = i2;
        return new C0946h(c1206i.name, c1468v, c1468v2, i3 != 0 ? 0 : m4629a.f2309pZ, i3);
    }

    @Override // com.applovin.exoplayer2.p039f.AbstractC1207j
    /* renamed from: a */
    protected float mo3110a(float f2, C1468v c1468v, C1468v[] c1468vArr) {
        int i2 = -1;
        for (C1468v c1468v2 : c1468vArr) {
            int i3 = c1468v2.f5521dM;
            if (i3 != -1) {
                i2 = Math.max(i2, i3);
            }
        }
        if (i2 == -1) {
            return -1.0f;
        }
        return f2 * i2;
    }

    @Override // com.applovin.exoplayer2.p039f.AbstractC1207j
    /* renamed from: e */
    protected void mo3131e(String str, long j2, long j3) {
        this.f2140mo.m2944c(str, j2, j3);
    }

    @Override // com.applovin.exoplayer2.p039f.AbstractC1207j
    /* renamed from: v */
    protected void mo3136v(String str) {
        this.f2140mo.m2949t(str);
    }

    @Override // com.applovin.exoplayer2.p039f.AbstractC1207j
    /* renamed from: i */
    protected void mo3135i(Exception exc) {
        C1409q.m5997c("MediaCodecAudioRenderer", "Audio codec error", exc);
        this.f2140mo.m2947e(exc);
    }

    @Override // com.applovin.exoplayer2.p039f.AbstractC1207j
    /* renamed from: a */
    protected C0946h mo3115a(C1469w c1469w) throws C1446p {
        C0946h mo3115a = super.mo3115a(c1469w);
        this.f2140mo.m2943c(c1469w.f5570dU, mo3115a);
        return mo3115a;
    }

    @Override // com.applovin.exoplayer2.p039f.AbstractC1207j
    /* renamed from: a */
    protected void mo3121a(C1468v c1468v, MediaFormat mediaFormat) throws C1446p {
        int i2;
        C1468v c1468v2 = this.f2144ms;
        int[] iArr = null;
        if (c1468v2 != null) {
            c1468v = c1468v2;
        } else if (m4690jZ() != null) {
            if (MimeTypes.AUDIO_RAW.equals(c1468v.f5539dz)) {
                i2 = c1468v.f5522dN;
            } else if (C1392ai.acV >= 24 && mediaFormat.containsKey("pcm-encoding")) {
                i2 = mediaFormat.getInteger("pcm-encoding");
            } else if (mediaFormat.containsKey("v-bits-per-sample")) {
                i2 = C1392ai.m5903fI(mediaFormat.getInteger("v-bits-per-sample"));
            } else {
                i2 = MimeTypes.AUDIO_RAW.equals(c1468v.f5539dz) ? c1468v.f5522dN : 2;
            }
            C1468v m6702bT = new C1468v.a().m6711m(MimeTypes.AUDIO_RAW).m6693P(i2).m6694Q(c1468v.f5523dO).m6695R(c1468v.f5524dP).m6691N(mediaFormat.getInteger("channel-count")).m6692O(mediaFormat.getInteger("sample-rate")).m6702bT();
            if (this.f2143mr && m6702bT.f5520dL == 6 && c1468v.f5520dL < 6) {
                iArr = new int[c1468v.f5520dL];
                for (int i3 = 0; i3 < c1468v.f5520dL; i3++) {
                    iArr[i3] = i3;
                }
            }
            c1468v = m6702bT;
        }
        try {
            this.f2141mp.mo2957a(c1468v, 0, iArr);
        } catch (InterfaceC0917h.a e2) {
            throw m3804a(e2, e2.f1993dU, IronSourceConstants.errorCode_biddingDataException);
        }
    }

    /* renamed from: dQ */
    protected void m3130dQ() {
        this.f2147mv = true;
    }

    @Override // com.applovin.exoplayer2.p039f.AbstractC1207j, com.applovin.exoplayer2.AbstractC1085e
    /* renamed from: a */
    protected void mo3122a(boolean z, boolean z2) throws C1446p {
        super.mo3122a(z, z2);
        this.f2140mo.m2946e(this.f3881IL);
        if (m3809ag().f1844hi) {
            this.f2141mp.mo2968dN();
        } else {
            this.f2141mp.mo2969dO();
        }
    }

    @Override // com.applovin.exoplayer2.p039f.AbstractC1207j, com.applovin.exoplayer2.AbstractC1085e
    /* renamed from: a */
    protected void mo3118a(long j2, boolean z) throws C1446p {
        super.mo3118a(j2, z);
        if (this.f2149mx) {
            this.f2141mp.mo2970dP();
        } else {
            this.f2141mp.mo2963dI();
        }
        this.f2145mt = j2;
        this.f2146mu = true;
        this.f2147mv = true;
    }

    @Override // com.applovin.exoplayer2.p039f.AbstractC1207j, com.applovin.exoplayer2.AbstractC1085e
    /* renamed from: aa */
    protected void mo3124aa() {
        super.mo3124aa();
        this.f2141mp.mo2964dJ();
    }

    @Override // com.applovin.exoplayer2.p039f.AbstractC1207j, com.applovin.exoplayer2.AbstractC1085e
    /* renamed from: ab */
    protected void mo3125ab() {
        m3107eD();
        this.f2141mp.pause();
        super.mo3125ab();
    }

    @Override // com.applovin.exoplayer2.p039f.AbstractC1207j, com.applovin.exoplayer2.AbstractC1085e
    /* renamed from: ac */
    protected void mo3126ac() {
        this.f2148mw = true;
        try {
            this.f2141mp.mo2963dI();
            try {
                super.mo3126ac();
            } finally {
            }
        } catch (Throwable th) {
            try {
                super.mo3126ac();
                throw th;
            } finally {
            }
        }
    }

    @Override // com.applovin.exoplayer2.p039f.AbstractC1207j, com.applovin.exoplayer2.AbstractC1085e
    /* renamed from: ad */
    protected void mo3127ad() {
        try {
            super.mo3127ad();
        } finally {
            if (this.f2148mw) {
                this.f2148mw = false;
                this.f2141mp.mo2952Y();
            }
        }
    }

    @Override // com.applovin.exoplayer2.p039f.AbstractC1207j, com.applovin.exoplayer2.InterfaceC0900ar
    /* renamed from: cR */
    public boolean mo2768cR() {
        return super.mo2768cR() && this.f2141mp.mo2961cR();
    }

    @Override // com.applovin.exoplayer2.p039f.AbstractC1207j, com.applovin.exoplayer2.InterfaceC0900ar
    public boolean isReady() {
        return this.f2141mp.mo2967dM() || super.isReady();
    }

    @Override // com.applovin.exoplayer2.p063l.InterfaceC1411s
    /* renamed from: au */
    public long mo3128au() {
        if (mo2755P() == 2) {
            m3107eD();
        }
        return this.f2145mt;
    }

    @Override // com.applovin.exoplayer2.p063l.InterfaceC1411s
    /* renamed from: a */
    public void mo3119a(C0895am c0895am) {
        this.f2141mp.mo2953a(c0895am);
    }

    @Override // com.applovin.exoplayer2.p063l.InterfaceC1411s
    /* renamed from: av */
    public C0895am mo3129av() {
        return this.f2141mp.mo2959av();
    }

    @Override // com.applovin.exoplayer2.p039f.AbstractC1207j
    /* renamed from: a */
    protected void mo3120a(C0945g c0945g) {
        if (!this.f2146mu || c0945g.m3260gX()) {
            return;
        }
        if (Math.abs(c0945g.f2304rJ - this.f2145mt) > 500000) {
            this.f2145mt = c0945g.f2304rJ;
        }
        this.f2146mu = false;
    }

    @Override // com.applovin.exoplayer2.p039f.AbstractC1207j
    /* renamed from: eB */
    protected void mo3132eB() {
        super.mo3132eB();
        this.f2141mp.mo2965dK();
    }

    @Override // com.applovin.exoplayer2.p039f.AbstractC1207j
    /* renamed from: a */
    protected boolean mo3123a(long j2, long j3, InterfaceC1204g interfaceC1204g, ByteBuffer byteBuffer, int i2, int i3, int i4, long j4, boolean z, boolean z2, C1468v c1468v) throws C1446p {
        C1383a.checkNotNull(byteBuffer);
        if (this.f2144ms != null && (i3 & 2) != 0) {
            ((InterfaceC1204g) C1383a.checkNotNull(interfaceC1204g)).mo4551l(i2, false);
            return true;
        }
        if (z) {
            if (interfaceC1204g != null) {
                interfaceC1204g.mo4551l(i2, false);
            }
            this.f3881IL.f2289rA += i4;
            this.f2141mp.mo2965dK();
            return true;
        }
        try {
            if (!this.f2141mp.mo2958a(byteBuffer, j4, i4)) {
                return false;
            }
            if (interfaceC1204g != null) {
                interfaceC1204g.mo4551l(i2, false);
            }
            this.f3881IL.f2299rz += i4;
            return true;
        } catch (InterfaceC0917h.b e2) {
            throw m3805a(e2, e2.f1995dU, e2.f1994by, IronSourceConstants.errorCode_biddingDataException);
        } catch (InterfaceC0917h.e e3) {
            throw m3805a(e3, c1468v, e3.f1999by, IronSourceConstants.errorCode_isReadyException);
        }
    }

    @Override // com.applovin.exoplayer2.p039f.AbstractC1207j
    /* renamed from: eC */
    protected void mo3133eC() throws C1446p {
        try {
            this.f2141mp.mo2966dL();
        } catch (InterfaceC0917h.e e2) {
            throw m3805a(e2, e2.f2000dU, e2.f1999by, IronSourceConstants.errorCode_isReadyException);
        }
    }

    @Override // com.applovin.exoplayer2.AbstractC1085e, com.applovin.exoplayer2.C0897ao.b
    /* renamed from: a */
    public void mo2746a(int i2, Object obj) throws C1446p {
        if (i2 == 2) {
            this.f2141mp.mo2972h(((Float) obj).floatValue());
        }
        if (i2 == 3) {
            this.f2141mp.mo2954a((C0913d) obj);
            return;
        }
        if (i2 == 6) {
            this.f2141mp.mo2956a((C0920k) obj);
            return;
        }
        switch (i2) {
            case 9:
                this.f2141mp.mo2951G(((Boolean) obj).booleanValue());
                break;
            case 10:
                this.f2141mp.mo2960aw(((Integer) obj).intValue());
                break;
            case 11:
                this.f2150my = (InterfaceC0900ar.a) obj;
                break;
            default:
                super.mo2746a(i2, obj);
                break;
        }
    }

    /* renamed from: a */
    protected int m3111a(C1206i c1206i, C1468v c1468v, C1468v[] c1468vArr) {
        int m3104a = m3104a(c1206i, c1468v);
        if (c1468vArr.length == 1) {
            return m3104a;
        }
        for (C1468v c1468v2 : c1468vArr) {
            if (c1206i.m4629a(c1468v, c1468v2).f2309pZ != 0) {
                m3104a = Math.max(m3104a, m3104a(c1206i, c1468v2));
            }
        }
        return m3104a;
    }

    /* renamed from: a */
    private int m3104a(C1206i c1206i, C1468v c1468v) {
        if (!"OMX.google.raw.decoder".equals(c1206i.name) || C1392ai.acV >= 24 || (C1392ai.acV == 23 && C1392ai.isTv(this.f2139E))) {
            return c1468v.f5509dA;
        }
        return -1;
    }

    /* renamed from: a */
    protected MediaFormat m3113a(C1468v c1468v, String str, int i2, float f2) {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString(IMediaFormat.KEY_MIME, str);
        mediaFormat.setInteger("channel-count", c1468v.f5520dL);
        mediaFormat.setInteger("sample-rate", c1468v.f5521dM);
        C1412t.m6012a(mediaFormat, c1468v.f5510dB);
        C1412t.m6010a(mediaFormat, "max-input-size", i2);
        if (C1392ai.acV >= 23) {
            mediaFormat.setInteger("priority", 0);
            if (f2 != -1.0f && !m3108eE()) {
                mediaFormat.setFloat("operating-rate", f2);
            }
        }
        if (C1392ai.acV <= 28 && "audio/ac4".equals(c1468v.f5539dz)) {
            mediaFormat.setInteger("ac4-is-sync", 1);
        }
        if (C1392ai.acV >= 24 && this.f2141mp.mo2971e(C1392ai.m5913l(4, c1468v.f5520dL, c1468v.f5521dM)) == 2) {
            mediaFormat.setInteger("pcm-encoding", 4);
        }
        return mediaFormat;
    }

    /* renamed from: eD */
    private void m3107eD() {
        long mo2950F = this.f2141mp.mo2950F(mo2768cR());
        if (mo2950F != Long.MIN_VALUE) {
            if (!this.f2147mv) {
                mo2950F = Math.max(this.f2145mt, mo2950F);
            }
            this.f2145mt = mo2950F;
            this.f2147mv = false;
        }
    }

    /* renamed from: eE */
    private static boolean m3108eE() {
        return C1392ai.acV == 23 && ("ZTE B2017G".equals(C1392ai.acY) || "AXON 7 mini".equals(C1392ai.acY));
    }

    /* renamed from: x */
    private static boolean m3109x(String str) {
        return C1392ai.acV < 24 && "OMX.SEC.aac.dec".equals(str) && "samsung".equals(C1392ai.acX) && (C1392ai.acW.startsWith("zeroflte") || C1392ai.acW.startsWith("herolte") || C1392ai.acW.startsWith("heroqlte"));
    }

    /* renamed from: com.applovin.exoplayer2.b.q$a */
    private final class a implements InterfaceC0917h.c {
        private a() {
        }

        @Override // com.applovin.exoplayer2.p023b.InterfaceC0917h.c
        /* renamed from: dQ */
        public void mo2977dQ() {
            C0926q.this.m3130dQ();
        }

        @Override // com.applovin.exoplayer2.p023b.InterfaceC0917h.c
        /* renamed from: E */
        public void mo2974E(long j2) {
            C0926q.this.f2140mo.m2940C(j2);
        }

        @Override // com.applovin.exoplayer2.p023b.InterfaceC0917h.c
        /* renamed from: e */
        public void mo2979e(int i2, long j2, long j3) {
            C0926q.this.f2140mo.m2942c(i2, j2, j3);
        }

        @Override // com.applovin.exoplayer2.p023b.InterfaceC0917h.c
        /* renamed from: A */
        public void mo2973A(boolean z) {
            C0926q.this.f2140mo.m2941D(z);
        }

        @Override // com.applovin.exoplayer2.p023b.InterfaceC0917h.c
        /* renamed from: dR */
        public void mo2978dR() {
            if (C0926q.this.f2150my != null) {
                C0926q.this.f2150my.mo2772bP();
            }
        }

        @Override // com.applovin.exoplayer2.p023b.InterfaceC0917h.c
        /* renamed from: F */
        public void mo2975F(long j2) {
            if (C0926q.this.f2150my != null) {
                C0926q.this.f2150my.mo2773o(j2);
            }
        }

        @Override // com.applovin.exoplayer2.p023b.InterfaceC0917h.c
        /* renamed from: b */
        public void mo2976b(Exception exc) {
            C1409q.m5997c("MediaCodecAudioRenderer", "Audio sink error", exc);
            C0926q.this.f2140mo.m2945d(exc);
        }
    }
}
