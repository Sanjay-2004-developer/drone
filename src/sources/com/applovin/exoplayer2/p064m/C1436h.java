package com.applovin.exoplayer2.p064m;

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
import com.applovin.exoplayer2.C1446p;
import com.applovin.exoplayer2.C1468v;
import com.applovin.exoplayer2.C1469w;
import com.applovin.exoplayer2.InterfaceC0901as;
import com.applovin.exoplayer2.p024c.C0945g;
import com.applovin.exoplayer2.p024c.C0946h;
import com.applovin.exoplayer2.p039f.AbstractC1207j;
import com.applovin.exoplayer2.p039f.C1205h;
import com.applovin.exoplayer2.p039f.C1206i;
import com.applovin.exoplayer2.p039f.C1209l;
import com.applovin.exoplayer2.p039f.InterfaceC1204g;
import com.applovin.exoplayer2.p039f.InterfaceC1208k;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1391ah;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1409q;
import com.applovin.exoplayer2.p063l.C1412t;
import com.applovin.exoplayer2.p063l.C1413u;
import com.applovin.exoplayer2.p064m.InterfaceC1442n;
import com.google.android.gms.common.Scopes;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;
import tv.danmaku.ijk.media.player.misc.IMediaFormat;

/* renamed from: com.applovin.exoplayer2.m.h */
/* loaded from: classes.dex */
public class C1436h extends AbstractC1207j {
    private static final int[] adL = {1920, 1600, 1440, 1280, 960, 854, 640, 540, DtbConstants.DEFAULT_PLAYER_HEIGHT};
    private static boolean adM;
    private static boolean adN;

    /* renamed from: E */
    private final Context f5139E;

    /* renamed from: Hm */
    private Surface f5140Hm;
    private final C1441m adO;
    private final InterfaceC1442n.a adP;
    private final long adQ;
    private final int adR;
    private final boolean adS;
    private a adT;
    private boolean adU;
    private boolean adV;
    private C1432d adW;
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
    private C1443o aeo;
    private int aep;
    b aeq;
    private InterfaceC1440l aer;

    /* renamed from: hi */
    private boolean f5141hi;

    /* renamed from: rE */
    private long f5142rE;

    /* renamed from: rF */
    private int f5143rF;

    /* renamed from: bA */
    private static boolean m6197bA(long j2) {
        return j2 < -30000;
    }

    /* renamed from: bB */
    private static boolean m6198bB(long j2) {
        return j2 < -500000;
    }

    @Override // com.applovin.exoplayer2.InterfaceC0900ar, com.applovin.exoplayer2.InterfaceC0901as
    public String getName() {
        return "MediaCodecVideoRenderer";
    }

    public C1436h(Context context, InterfaceC1208k interfaceC1208k, long j2, boolean z, Handler handler, InterfaceC1442n interfaceC1442n, int i2) {
        this(context, InterfaceC1204g.b.f3830Hp, interfaceC1208k, j2, z, handler, interfaceC1442n, i2);
    }

    public C1436h(Context context, InterfaceC1204g.b bVar, InterfaceC1208k interfaceC1208k, long j2, boolean z, Handler handler, InterfaceC1442n interfaceC1442n, int i2) {
        super(2, bVar, interfaceC1208k, z, 30.0f);
        this.adQ = j2;
        this.adR = i2;
        Context applicationContext = context.getApplicationContext();
        this.f5139E = applicationContext;
        this.adO = new C1441m(applicationContext);
        this.adP = new InterfaceC1442n.a(handler, interfaceC1442n);
        this.adS = m6210qt();
        this.aed = C7963C.TIME_UNSET;
        this.aek = -1;
        this.ael = -1;
        this.aen = -1.0f;
        this.adY = 1;
        this.aep = 0;
        m6205qo();
    }

    @Override // com.applovin.exoplayer2.p039f.AbstractC1207j
    /* renamed from: a */
    protected int mo3112a(InterfaceC1208k interfaceC1208k, C1468v c1468v) throws C1209l.b {
        int i2 = 0;
        if (!C1413u.m6014aX(c1468v.f5539dz)) {
            return InterfaceC0901as.CC.m2777ae(0);
        }
        boolean z = c1468v.f5511dC != null;
        List<C1206i> m6190a = m6190a(interfaceC1208k, c1468v, z, false);
        if (z && m6190a.isEmpty()) {
            m6190a = m6190a(interfaceC1208k, c1468v, false, false);
        }
        if (m6190a.isEmpty()) {
            return InterfaceC0901as.CC.m2777ae(1);
        }
        if (!m4676q(c1468v)) {
            return InterfaceC0901as.CC.m2777ae(2);
        }
        C1206i c1206i = m6190a.get(0);
        boolean m4635l = c1206i.m4635l(c1468v);
        int i3 = c1206i.m4637n(c1468v) ? 16 : 8;
        if (m4635l) {
            List<C1206i> m6190a2 = m6190a(interfaceC1208k, c1468v, z, true);
            if (!m6190a2.isEmpty()) {
                C1206i c1206i2 = m6190a2.get(0);
                if (c1206i2.m4635l(c1468v) && c1206i2.m4637n(c1468v)) {
                    i2 = 32;
                }
            }
        }
        return InterfaceC0901as.CC.m2776a(m4635l ? 4 : 3, i3, i2);
    }

    @Override // com.applovin.exoplayer2.p039f.AbstractC1207j
    /* renamed from: a */
    protected List<C1206i> mo3117a(InterfaceC1208k interfaceC1208k, C1468v c1468v, boolean z) throws C1209l.b {
        return m6190a(interfaceC1208k, c1468v, z, this.f5141hi);
    }

    /* renamed from: a */
    private static List<C1206i> m6190a(InterfaceC1208k interfaceC1208k, C1468v c1468v, boolean z, boolean z2) throws C1209l.b {
        Pair<Integer, Integer> m4742r;
        String str = c1468v.f5539dz;
        if (str == null) {
            return Collections.emptyList();
        }
        List<C1206i> m4715a = C1209l.m4715a(interfaceC1208k.getDecoderInfos(str, z, z2), c1468v);
        if ("video/dolby-vision".equals(str) && (m4742r = C1209l.m4742r(c1468v)) != null) {
            int intValue = ((Integer) m4742r.first).intValue();
            if (intValue == 16 || intValue == 256) {
                m4715a.addAll(interfaceC1208k.getDecoderInfos(MimeTypes.VIDEO_H265, z, z2));
            } else if (intValue == 512) {
                m4715a.addAll(interfaceC1208k.getDecoderInfos(MimeTypes.VIDEO_H264, z, z2));
            }
        }
        return Collections.unmodifiableList(m4715a);
    }

    @Override // com.applovin.exoplayer2.p039f.AbstractC1207j, com.applovin.exoplayer2.AbstractC1085e
    /* renamed from: a */
    protected void mo3122a(boolean z, boolean z2) throws C1446p {
        super.mo3122a(z, z2);
        boolean z3 = m3809ag().f1844hi;
        C1383a.checkState((z3 && this.aep == 0) ? false : true);
        if (this.f5141hi != z3) {
            this.f5141hi = z3;
            m4693kd();
        }
        this.adP.m6275e(this.f3881IL);
        this.adO.m6245qw();
        this.aea = z2;
        this.aeb = false;
    }

    @Override // com.applovin.exoplayer2.p039f.AbstractC1207j, com.applovin.exoplayer2.AbstractC1085e
    /* renamed from: a */
    protected void mo3118a(long j2, boolean z) throws C1446p {
        super.mo3118a(j2, z);
        m6203ql();
        this.adO.m6246qx();
        this.aei = C7963C.TIME_UNSET;
        this.aec = C7963C.TIME_UNSET;
        this.aeg = 0;
        if (z) {
            m6202qk();
        } else {
            this.aed = C7963C.TIME_UNSET;
        }
    }

    @Override // com.applovin.exoplayer2.p039f.AbstractC1207j, com.applovin.exoplayer2.InterfaceC0900ar
    public boolean isReady() {
        C1432d c1432d;
        if (super.isReady() && (this.adZ || (((c1432d = this.adW) != null && this.f5140Hm == c1432d) || m4690jZ() == null || this.f5141hi))) {
            this.aed = C7963C.TIME_UNSET;
            return true;
        }
        if (this.aed == C7963C.TIME_UNSET) {
            return false;
        }
        if (SystemClock.elapsedRealtime() < this.aed) {
            return true;
        }
        this.aed = C7963C.TIME_UNSET;
        return false;
    }

    @Override // com.applovin.exoplayer2.p039f.AbstractC1207j, com.applovin.exoplayer2.AbstractC1085e
    /* renamed from: aa */
    protected void mo3124aa() {
        super.mo3124aa();
        this.aef = 0;
        this.aee = SystemClock.elapsedRealtime();
        this.aej = SystemClock.elapsedRealtime() * 1000;
        this.f5142rE = 0L;
        this.f5143rF = 0;
        this.adO.m6238aa();
    }

    @Override // com.applovin.exoplayer2.p039f.AbstractC1207j, com.applovin.exoplayer2.AbstractC1085e
    /* renamed from: ab */
    protected void mo3125ab() {
        this.aed = C7963C.TIME_UNSET;
        m6208qr();
        m6209qs();
        this.adO.m6239ab();
        super.mo3125ab();
    }

    @Override // com.applovin.exoplayer2.p039f.AbstractC1207j, com.applovin.exoplayer2.AbstractC1085e
    /* renamed from: ac */
    protected void mo3126ac() {
        m6205qo();
        m6203ql();
        this.adX = false;
        this.adO.m6240ac();
        this.aeq = null;
        try {
            super.mo3126ac();
        } finally {
            this.adP.m6277f(this.f3881IL);
        }
    }

    @Override // com.applovin.exoplayer2.p039f.AbstractC1207j, com.applovin.exoplayer2.AbstractC1085e
    /* renamed from: ad */
    protected void mo3127ad() {
        try {
            super.mo3127ad();
            C1432d c1432d = this.adW;
            if (c1432d != null) {
                if (this.f5140Hm == c1432d) {
                    this.f5140Hm = null;
                }
                c1432d.release();
                this.adW = null;
            }
        } catch (Throwable th) {
            if (this.adW != null) {
                Surface surface = this.f5140Hm;
                C1432d c1432d2 = this.adW;
                if (surface == c1432d2) {
                    this.f5140Hm = null;
                }
                c1432d2.release();
                this.adW = null;
            }
            throw th;
        }
    }

    @Override // com.applovin.exoplayer2.AbstractC1085e, com.applovin.exoplayer2.C0897ao.b
    /* renamed from: a */
    public void mo2746a(int i2, Object obj) throws C1446p {
        if (i2 == 1) {
            m6188S(obj);
            return;
        }
        if (i2 == 7) {
            this.aer = (InterfaceC1440l) obj;
            return;
        }
        if (i2 == 10) {
            int intValue = ((Integer) obj).intValue();
            if (this.aep != intValue) {
                this.aep = intValue;
                if (this.f5141hi) {
                    m4693kd();
                    return;
                }
                return;
            }
            return;
        }
        if (i2 != 4) {
            if (i2 == 5) {
                this.adO.m6244fS(((Integer) obj).intValue());
                return;
            } else {
                super.mo2746a(i2, obj);
                return;
            }
        }
        this.adY = ((Integer) obj).intValue();
        InterfaceC1204g jZ = m4690jZ();
        if (jZ != null) {
            jZ.mo4545cJ(this.adY);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [com.applovin.exoplayer2.m.h] */
    /* JADX WARN: Type inference failed for: r5v8, types: [android.view.Surface] */
    /* renamed from: S */
    private void m6188S(Object obj) throws C1446p {
        C1432d c1432d = obj instanceof Surface ? (Surface) obj : null;
        if (c1432d == null) {
            C1432d c1432d2 = this.adW;
            if (c1432d2 != null) {
                c1432d = c1432d2;
            } else {
                C1206i kb = m4692kb();
                if (kb != null && m6200e(kb)) {
                    c1432d = C1432d.m6167c(this.f5139E, kb.f3836Hu);
                    this.adW = c1432d;
                }
            }
        }
        if (this.f5140Hm != c1432d) {
            this.f5140Hm = c1432d;
            this.adO.m6243c(c1432d);
            this.adX = false;
            int P = mo2755P();
            InterfaceC1204g jZ = m4690jZ();
            if (jZ != null) {
                if (C1392ai.acV >= 23 && c1432d != null && !this.adU) {
                    m6216a(jZ, c1432d);
                } else {
                    m4693kd();
                    m4688jX();
                }
            }
            if (c1432d != null && c1432d != this.adW) {
                m6207qq();
                m6203ql();
                if (P == 2) {
                    m6202qk();
                    return;
                }
                return;
            }
            m6205qo();
            m6203ql();
            return;
        }
        if (c1432d == null || c1432d == this.adW) {
            return;
        }
        m6207qq();
        m6204qn();
    }

    @Override // com.applovin.exoplayer2.p039f.AbstractC1207j
    /* renamed from: a */
    protected boolean mo4683a(C1206i c1206i) {
        return this.f5140Hm != null || m6200e(c1206i);
    }

    @Override // com.applovin.exoplayer2.p039f.AbstractC1207j
    /* renamed from: jY */
    protected boolean mo4689jY() {
        return this.f5141hi && C1392ai.acV < 23;
    }

    @Override // com.applovin.exoplayer2.p039f.AbstractC1207j
    /* renamed from: a */
    protected InterfaceC1204g.a mo3116a(C1206i c1206i, C1468v c1468v, MediaCrypto mediaCrypto, float f2) {
        C1432d c1432d = this.adW;
        if (c1432d != null && c1432d.f5134Hu != c1206i.f3836Hu) {
            this.adW.release();
            this.adW = null;
        }
        String str = c1206i.f3833Hr;
        a m6218b = m6218b(c1206i, c1468v, m3808af());
        this.adT = m6218b;
        MediaFormat m6213a = m6213a(c1468v, str, m6218b, f2, this.adS, this.f5141hi ? this.aep : 0);
        if (this.f5140Hm == null) {
            if (!m6200e(c1206i)) {
                throw new IllegalStateException();
            }
            if (this.adW == null) {
                this.adW = C1432d.m6167c(this.f5139E, c1206i.f3836Hu);
            }
            this.f5140Hm = this.adW;
        }
        return InterfaceC1204g.a.m4608a(c1206i, m6213a, c1468v, this.f5140Hm, mediaCrypto);
    }

    @Override // com.applovin.exoplayer2.p039f.AbstractC1207j
    /* renamed from: a */
    protected C0946h mo3114a(C1206i c1206i, C1468v c1468v, C1468v c1468v2) {
        C0946h m4629a = c1206i.m4629a(c1468v, c1468v2);
        int i2 = m4629a.f2313rR;
        if (c1468v2.f5513dE > this.adT.f5144dE || c1468v2.height > this.adT.height) {
            i2 |= 256;
        }
        if (m6199c(c1206i, c1468v2) > this.adT.aes) {
            i2 |= 64;
        }
        int i3 = i2;
        return new C0946h(c1206i.name, c1468v, c1468v2, i3 != 0 ? 0 : m4629a.f2309pZ, i3);
    }

    @Override // com.applovin.exoplayer2.p039f.AbstractC1207j
    /* renamed from: kh */
    protected void mo4696kh() {
        super.mo4696kh();
        this.aeh = 0;
    }

    @Override // com.applovin.exoplayer2.p039f.AbstractC1207j, com.applovin.exoplayer2.AbstractC1085e, com.applovin.exoplayer2.InterfaceC0900ar
    /* renamed from: a */
    public void mo2765a(float f2, float f3) throws C1446p {
        super.mo2765a(f2, f3);
        this.adO.m6247v(f2);
    }

    @Override // com.applovin.exoplayer2.p039f.AbstractC1207j
    /* renamed from: a */
    protected float mo3110a(float f2, C1468v c1468v, C1468v[] c1468vArr) {
        float f3 = -1.0f;
        for (C1468v c1468v2 : c1468vArr) {
            float f4 = c1468v2.f5514dF;
            if (f4 != -1.0f) {
                f3 = Math.max(f3, f4);
            }
        }
        if (f3 == -1.0f) {
            return -1.0f;
        }
        return f3 * f2;
    }

    @Override // com.applovin.exoplayer2.p039f.AbstractC1207j
    /* renamed from: e */
    protected void mo3131e(String str, long j2, long j3) {
        this.adP.m6274c(str, j2, j3);
        this.adU = m6221bo(str);
        this.adV = ((C1206i) C1383a.checkNotNull(m4692kb())).m4634jW();
        if (C1392ai.acV < 23 || !this.f5141hi) {
            return;
        }
        this.aeq = new b((InterfaceC1204g) C1383a.checkNotNull(m4690jZ()));
    }

    @Override // com.applovin.exoplayer2.p039f.AbstractC1207j
    /* renamed from: v */
    protected void mo3136v(String str) {
        this.adP.m6280t(str);
    }

    @Override // com.applovin.exoplayer2.p039f.AbstractC1207j
    /* renamed from: i */
    protected void mo3135i(Exception exc) {
        C1409q.m5997c("MediaCodecVideoRenderer", "Video codec error", exc);
        this.adP.m6278k(exc);
    }

    @Override // com.applovin.exoplayer2.p039f.AbstractC1207j
    /* renamed from: a */
    protected C0946h mo3115a(C1469w c1469w) throws C1446p {
        C0946h mo3115a = super.mo3115a(c1469w);
        this.adP.m6273c(c1469w.f5570dU, mo3115a);
        return mo3115a;
    }

    @Override // com.applovin.exoplayer2.p039f.AbstractC1207j
    /* renamed from: a */
    protected void mo3120a(C0945g c0945g) throws C1446p {
        if (!this.f5141hi) {
            this.aeh++;
        }
        if (C1392ai.acV >= 23 || !this.f5141hi) {
            return;
        }
        m6222by(c0945g.f2304rJ);
    }

    @Override // com.applovin.exoplayer2.p039f.AbstractC1207j
    /* renamed from: a */
    protected void mo3121a(C1468v c1468v, MediaFormat mediaFormat) {
        int integer;
        int integer2;
        InterfaceC1204g jZ = m4690jZ();
        if (jZ != null) {
            jZ.mo4545cJ(this.adY);
        }
        if (this.f5141hi) {
            this.aek = c1468v.f5513dE;
            this.ael = c1468v.height;
        } else {
            C1383a.checkNotNull(mediaFormat);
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
        this.aen = c1468v.f5516dH;
        if (C1392ai.acV >= 21) {
            if (c1468v.f5515dG == 90 || c1468v.f5515dG == 270) {
                int i2 = this.aek;
                this.aek = this.ael;
                this.ael = i2;
                this.aen = 1.0f / this.aen;
            }
        } else {
            this.aem = c1468v.f5515dG;
        }
        this.adO.m6248y(c1468v.f5514dF);
    }

    @Override // com.applovin.exoplayer2.p039f.AbstractC1207j
    /* renamed from: f */
    protected void mo4687f(C0945g c0945g) throws C1446p {
        if (this.adV) {
            ByteBuffer byteBuffer = (ByteBuffer) C1383a.checkNotNull(c0945g.f2305rK);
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
                    m6193a(m4690jZ(), bArr);
                }
            }
        }
    }

    @Override // com.applovin.exoplayer2.p039f.AbstractC1207j
    /* renamed from: a */
    protected boolean mo3123a(long j2, long j3, InterfaceC1204g interfaceC1204g, ByteBuffer byteBuffer, int i2, int i3, int i4, long j4, boolean z, boolean z2, C1468v c1468v) throws C1446p {
        long j5;
        boolean z3;
        C1383a.checkNotNull(interfaceC1204g);
        if (this.aec == C7963C.TIME_UNSET) {
            this.aec = j2;
        }
        if (j4 != this.aei) {
            this.adO.m6242bw(j4);
            this.aei = j4;
        }
        long ku = m4700ku();
        long j6 = j4 - ku;
        if (z && !z2) {
            m6214a(interfaceC1204g, i2, j6);
            return true;
        }
        double kn = m4698kn();
        boolean z4 = mo2755P() == 2;
        long elapsedRealtime = SystemClock.elapsedRealtime() * 1000;
        long j7 = (long) ((j4 - j2) / kn);
        if (z4) {
            j7 -= elapsedRealtime - j3;
        }
        if (this.f5140Hm == this.adW) {
            if (!m6197bA(j7)) {
                return false;
            }
            m6214a(interfaceC1204g, i2, j6);
            m6223bz(j7);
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
        if (this.aed == C7963C.TIME_UNSET && j2 >= ku && (z3 || (z4 && m6212C(j7, j5)))) {
            long nanoTime = System.nanoTime();
            m6191a(j6, nanoTime, c1468v);
            if (C1392ai.acV >= 21) {
                m6215a(interfaceC1204g, i2, j6, nanoTime);
            } else {
                m6224c(interfaceC1204g, i2, j6);
            }
            m6223bz(j7);
            return true;
        }
        if (z4 && j2 != this.aec) {
            long nanoTime2 = System.nanoTime();
            long m6241bD = this.adO.m6241bD((j7 * 1000) + nanoTime2);
            long j9 = (m6241bD - nanoTime2) / 1000;
            boolean z5 = this.aed != C7963C.TIME_UNSET;
            if (m6220b(j9, j3, z2) && m6226h(j2, z5)) {
                return false;
            }
            if (m6217a(j9, j3, z2)) {
                if (z5) {
                    m6214a(interfaceC1204g, i2, j6);
                } else {
                    m6219b(interfaceC1204g, i2, j6);
                }
                m6223bz(j9);
                return true;
            }
            if (C1392ai.acV >= 21) {
                if (j9 < 50000) {
                    m6191a(j6, m6241bD, c1468v);
                    m6215a(interfaceC1204g, i2, j6, m6241bD);
                    m6223bz(j9);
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
                m6191a(j6, m6241bD, c1468v);
                m6224c(interfaceC1204g, i2, j6);
                m6223bz(j9);
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    private void m6191a(long j2, long j3, C1468v c1468v) {
        InterfaceC1440l interfaceC1440l = this.aer;
        if (interfaceC1440l != null) {
            interfaceC1440l.mo2870a(j2, j3, c1468v, m4691ka());
        }
    }

    /* renamed from: by */
    protected void m6222by(long j2) throws C1446p {
        m4684aL(j2);
        m6206qp();
        this.f3881IL.f2299rz++;
        m6227qm();
        mo4685aN(j2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: qj */
    public void m6201qj() {
        m4699kt();
    }

    @Override // com.applovin.exoplayer2.p039f.AbstractC1207j
    /* renamed from: aN */
    protected void mo4685aN(long j2) {
        super.mo4685aN(j2);
        if (this.f5141hi) {
            return;
        }
        this.aeh--;
    }

    @Override // com.applovin.exoplayer2.p039f.AbstractC1207j
    /* renamed from: eB */
    protected void mo3132eB() {
        super.mo3132eB();
        m6203ql();
    }

    /* renamed from: a */
    protected boolean m6217a(long j2, long j3, boolean z) {
        return m6197bA(j2) && !z;
    }

    /* renamed from: b */
    protected boolean m6220b(long j2, long j3, boolean z) {
        return m6198bB(j2) && !z;
    }

    /* renamed from: C */
    protected boolean m6212C(long j2, long j3) {
        return m6197bA(j2) && j3 > 100000;
    }

    /* renamed from: a */
    protected void m6214a(InterfaceC1204g interfaceC1204g, int i2, long j2) {
        C1391ah.m5838bg("skipVideoBuffer");
        interfaceC1204g.mo4551l(i2, false);
        C1391ah.m5840pV();
        this.f3881IL.f2289rA++;
    }

    /* renamed from: b */
    protected void m6219b(InterfaceC1204g interfaceC1204g, int i2, long j2) {
        C1391ah.m5838bg("dropVideoBuffer");
        interfaceC1204g.mo4551l(i2, false);
        C1391ah.m5840pV();
        m6225fR(1);
    }

    /* renamed from: h */
    protected boolean m6226h(long j2, boolean z) throws C1446p {
        int e2 = m3812e(j2);
        if (e2 == 0) {
            return false;
        }
        this.f3881IL.f2292rD++;
        int i2 = this.aeh + e2;
        if (z) {
            this.f3881IL.f2289rA += i2;
        } else {
            m6225fR(i2);
        }
        m4694ke();
        return true;
    }

    /* renamed from: fR */
    protected void m6225fR(int i2) {
        this.f3881IL.f2290rB += i2;
        this.aef += i2;
        this.aeg += i2;
        this.f3881IL.f2291rC = Math.max(this.aeg, this.f3881IL.f2291rC);
        int i3 = this.adR;
        if (i3 <= 0 || this.aef < i3) {
            return;
        }
        m6208qr();
    }

    /* renamed from: bz */
    protected void m6223bz(long j2) {
        this.f3881IL.m3274af(j2);
        this.f5142rE += j2;
        this.f5143rF++;
    }

    /* renamed from: c */
    protected void m6224c(InterfaceC1204g interfaceC1204g, int i2, long j2) {
        m6206qp();
        C1391ah.m5838bg("releaseOutputBuffer");
        interfaceC1204g.mo4551l(i2, true);
        C1391ah.m5840pV();
        this.aej = SystemClock.elapsedRealtime() * 1000;
        this.f3881IL.f2299rz++;
        this.aeg = 0;
        m6227qm();
    }

    /* renamed from: a */
    protected void m6215a(InterfaceC1204g interfaceC1204g, int i2, long j2, long j3) {
        m6206qp();
        C1391ah.m5838bg("releaseOutputBuffer");
        interfaceC1204g.mo4547i(i2, j3);
        C1391ah.m5840pV();
        this.aej = SystemClock.elapsedRealtime() * 1000;
        this.f3881IL.f2299rz++;
        this.aeg = 0;
        m6227qm();
    }

    /* renamed from: e */
    private boolean m6200e(C1206i c1206i) {
        return C1392ai.acV >= 23 && !this.f5141hi && !m6221bo(c1206i.name) && (!c1206i.f3836Hu || C1432d.m6168p(this.f5139E));
    }

    /* renamed from: qk */
    private void m6202qk() {
        this.aed = this.adQ > 0 ? SystemClock.elapsedRealtime() + this.adQ : C7963C.TIME_UNSET;
    }

    /* renamed from: ql */
    private void m6203ql() {
        InterfaceC1204g jZ;
        this.adZ = false;
        if (C1392ai.acV < 23 || !this.f5141hi || (jZ = m4690jZ()) == null) {
            return;
        }
        this.aeq = new b(jZ);
    }

    /* renamed from: qm */
    void m6227qm() {
        this.aeb = true;
        if (this.adZ) {
            return;
        }
        this.adZ = true;
        this.adP.m6271T(this.f5140Hm);
        this.adX = true;
    }

    /* renamed from: qn */
    private void m6204qn() {
        if (this.adX) {
            this.adP.m6271T(this.f5140Hm);
        }
    }

    /* renamed from: qo */
    private void m6205qo() {
        this.aeo = null;
    }

    /* renamed from: qp */
    private void m6206qp() {
        if (this.aek == -1 && this.ael == -1) {
            return;
        }
        C1443o c1443o = this.aeo;
        if (c1443o != null && c1443o.f5154dE == this.aek && this.aeo.height == this.ael && this.aeo.afl == this.aem && this.aeo.f5155dH == this.aen) {
            return;
        }
        C1443o c1443o2 = new C1443o(this.aek, this.ael, this.aem, this.aen);
        this.aeo = c1443o2;
        this.adP.m6272b(c1443o2);
    }

    /* renamed from: qq */
    private void m6207qq() {
        C1443o c1443o = this.aeo;
        if (c1443o != null) {
            this.adP.m6272b(c1443o);
        }
    }

    /* renamed from: qr */
    private void m6208qr() {
        if (this.aef > 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            this.adP.m6279l(this.aef, elapsedRealtime - this.aee);
            this.aef = 0;
            this.aee = elapsedRealtime;
        }
    }

    /* renamed from: qs */
    private void m6209qs() {
        int i2 = this.f5143rF;
        if (i2 != 0) {
            this.adP.m6276f(this.f5142rE, i2);
            this.f5142rE = 0L;
            this.f5143rF = 0;
        }
    }

    /* renamed from: a */
    private static void m6193a(InterfaceC1204g interfaceC1204g, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("hdr10-plus-info", bArr);
        interfaceC1204g.mo4552u(bundle);
    }

    /* renamed from: a */
    protected void m6216a(InterfaceC1204g interfaceC1204g, Surface surface) {
        interfaceC1204g.mo4542b(surface);
    }

    /* renamed from: a */
    private static void m6192a(MediaFormat mediaFormat, int i2) {
        mediaFormat.setFeatureEnabled("tunneled-playback", true);
        mediaFormat.setInteger("audio-session-id", i2);
    }

    /* renamed from: a */
    protected MediaFormat m6213a(C1468v c1468v, String str, a aVar, float f2, boolean z, int i2) {
        Pair<Integer, Integer> m4742r;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString(IMediaFormat.KEY_MIME, str);
        mediaFormat.setInteger("width", c1468v.f5513dE);
        mediaFormat.setInteger("height", c1468v.height);
        C1412t.m6012a(mediaFormat, c1468v.f5510dB);
        C1412t.m6009a(mediaFormat, "frame-rate", c1468v.f5514dF);
        C1412t.m6010a(mediaFormat, "rotation-degrees", c1468v.f5515dG);
        C1412t.m6008a(mediaFormat, c1468v.f5519dK);
        if ("video/dolby-vision".equals(c1468v.f5539dz) && (m4742r = C1209l.m4742r(c1468v)) != null) {
            C1412t.m6010a(mediaFormat, Scopes.PROFILE, ((Integer) m4742r.first).intValue());
        }
        mediaFormat.setInteger("max-width", aVar.f5144dE);
        mediaFormat.setInteger("max-height", aVar.height);
        C1412t.m6010a(mediaFormat, "max-input-size", aVar.aes);
        if (C1392ai.acV >= 23) {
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
            m6192a(mediaFormat, i2);
        }
        return mediaFormat;
    }

    /* renamed from: b */
    protected a m6218b(C1206i c1206i, C1468v c1468v, C1468v[] c1468vArr) {
        int m6189a;
        int i2 = c1468v.f5513dE;
        int i3 = c1468v.height;
        int m6199c = m6199c(c1206i, c1468v);
        if (c1468vArr.length == 1) {
            if (m6199c != -1 && (m6189a = m6189a(c1206i, c1468v)) != -1) {
                m6199c = Math.min((int) (m6199c * 1.5f), m6189a);
            }
            return new a(i2, i3, m6199c);
        }
        int length = c1468vArr.length;
        boolean z = false;
        for (int i4 = 0; i4 < length; i4++) {
            C1468v c1468v2 = c1468vArr[i4];
            if (c1468v.f5519dK != null && c1468v2.f5519dK == null) {
                c1468v2 = c1468v2.m6649bR().m6699a(c1468v.f5519dK).m6702bT();
            }
            if (c1206i.m4629a(c1468v, c1468v2).f2309pZ != 0) {
                z |= c1468v2.f5513dE == -1 || c1468v2.height == -1;
                i2 = Math.max(i2, c1468v2.f5513dE);
                i3 = Math.max(i3, c1468v2.height);
                m6199c = Math.max(m6199c, m6199c(c1206i, c1468v2));
            }
        }
        if (z) {
            C1409q.m6001h("MediaCodecVideoRenderer", "Resolutions unknown. Codec max resolution: " + i2 + "x" + i3);
            Point m6196b = m6196b(c1206i, c1468v);
            if (m6196b != null) {
                i2 = Math.max(i2, m6196b.x);
                i3 = Math.max(i3, m6196b.y);
                m6199c = Math.max(m6199c, m6189a(c1206i, c1468v.m6649bR().m6687J(i2).m6688K(i3).m6702bT()));
                C1409q.m6001h("MediaCodecVideoRenderer", "Codec max resolution adjusted to: " + i2 + "x" + i3);
            }
        }
        return new a(i2, i3, m6199c);
    }

    @Override // com.applovin.exoplayer2.p039f.AbstractC1207j
    /* renamed from: a */
    protected C1205h mo4682a(Throwable th, C1206i c1206i) {
        return new C1435g(th, c1206i, this.f5140Hm);
    }

    /* renamed from: b */
    private static Point m6196b(C1206i c1206i, C1468v c1468v) {
        boolean z = c1468v.height > c1468v.f5513dE;
        int i2 = z ? c1468v.height : c1468v.f5513dE;
        int i3 = z ? c1468v.f5513dE : c1468v.height;
        float f2 = i3 / i2;
        for (int i4 : adL) {
            int i5 = (int) (i4 * f2);
            if (i4 <= i2 || i5 <= i3) {
                break;
            }
            if (C1392ai.acV >= 21) {
                int i6 = z ? i5 : i4;
                if (!z) {
                    i4 = i5;
                }
                Point m4628D = c1206i.m4628D(i6, i4);
                if (c1206i.m4630a(m4628D.x, m4628D.y, c1468v.f5514dF)) {
                    return m4628D;
                }
            } else {
                try {
                    int m5845N = C1392ai.m5845N(i4, 16) * 16;
                    int m5845N2 = C1392ai.m5845N(i5, 16) * 16;
                    if (m5845N * m5845N2 <= C1209l.m4741kz()) {
                        int i7 = z ? m5845N2 : m5845N;
                        if (!z) {
                            m5845N = m5845N2;
                        }
                        return new Point(i7, m5845N);
                    }
                } catch (C1209l.b unused) {
                }
            }
        }
        return null;
    }

    /* renamed from: c */
    protected static int m6199c(C1206i c1206i, C1468v c1468v) {
        if (c1468v.f5509dA != -1) {
            int size = c1468v.f5510dB.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                i2 += c1468v.f5510dB.get(i3).length;
            }
            return c1468v.f5509dA + i2;
        }
        return m6189a(c1206i, c1468v);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0070, code lost:
    
        if (r3.equals(com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.VIDEO_H265) == false) goto L18;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static int m6189a(com.applovin.exoplayer2.p039f.C1206i r10, com.applovin.exoplayer2.C1468v r11) {
        /*
            Method dump skipped, instructions count: 248
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.p064m.C1436h.m6189a(com.applovin.exoplayer2.f.i, com.applovin.exoplayer2.v):int");
    }

    /* renamed from: qt */
    private static boolean m6210qt() {
        return "NVIDIA".equals(C1392ai.acX);
    }

    /* renamed from: bo */
    protected boolean m6221bo(String str) {
        if (str.startsWith("OMX.google")) {
            return false;
        }
        synchronized (C1436h.class) {
            if (!adM) {
                adN = m6211qu();
                adM = true;
            }
        }
        return adN;
    }

    /* renamed from: com.applovin.exoplayer2.m.h$a */
    protected static final class a {
        public final int aes;

        /* renamed from: dE */
        public final int f5144dE;
        public final int height;

        public a(int i2, int i3, int i4) {
            this.f5144dE = i2;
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
    /* renamed from: qu */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean m6211qu() {
        /*
            Method dump skipped, instructions count: 3050
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.p064m.C1436h.m6211qu():boolean");
    }

    /* renamed from: com.applovin.exoplayer2.m.h$b */
    private final class b implements Handler.Callback, InterfaceC1204g.c {

        /* renamed from: jS */
        private final Handler f5145jS;

        public b(InterfaceC1204g interfaceC1204g) {
            Handler m5856a = C1392ai.m5856a(this);
            this.f5145jS = m5856a;
            interfaceC1204g.mo4541a(this, m5856a);
        }

        @Override // com.applovin.exoplayer2.p039f.InterfaceC1204g.c
        /* renamed from: a */
        public void mo4609a(InterfaceC1204g interfaceC1204g, long j2, long j3) {
            if (C1392ai.acV < 30) {
                this.f5145jS.sendMessageAtFrontOfQueue(Message.obtain(this.f5145jS, 0, (int) (j2 >> 32), (int) j2));
            } else {
                m6228bC(j2);
            }
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            m6228bC(C1392ai.m5846O(message.arg1, message.arg2));
            return true;
        }

        /* renamed from: bC */
        private void m6228bC(long j2) {
            if (this != C1436h.this.aeq) {
                return;
            }
            if (j2 == Long.MAX_VALUE) {
                C1436h.this.m6201qj();
                return;
            }
            try {
                C1436h.this.m6222by(j2);
            } catch (C1446p e2) {
                C1436h.this.m4686b(e2);
            }
        }
    }
}
