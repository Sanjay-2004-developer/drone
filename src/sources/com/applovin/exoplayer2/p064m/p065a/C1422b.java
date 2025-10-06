package com.applovin.exoplayer2.p064m.p065a;

import com.applovin.exoplayer2.AbstractC1085e;
import com.applovin.exoplayer2.C1446p;
import com.applovin.exoplayer2.C1468v;
import com.applovin.exoplayer2.InterfaceC0901as;
import com.applovin.exoplayer2.p024c.C0945g;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1417y;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.nio.ByteBuffer;

/* renamed from: com.applovin.exoplayer2.m.a.b */
/* loaded from: classes.dex */
public final class C1422b extends AbstractC1085e {

    /* renamed from: HD */
    private final C0945g f5123HD;
    private long afm;
    private InterfaceC1421a afn;
    private long afo;

    /* renamed from: uO */
    private final C1417y f5124uO;

    @Override // com.applovin.exoplayer2.InterfaceC0900ar, com.applovin.exoplayer2.InterfaceC0901as
    public String getName() {
        return "CameraMotionRenderer";
    }

    @Override // com.applovin.exoplayer2.InterfaceC0900ar
    public boolean isReady() {
        return true;
    }

    public C1422b() {
        super(6);
        this.f5123HD = new C0945g(1);
        this.f5124uO = new C1417y();
    }

    @Override // com.applovin.exoplayer2.InterfaceC0901as
    /* renamed from: b */
    public int mo2775b(C1468v c1468v) {
        if (MimeTypes.APPLICATION_CAMERA_MOTION.equals(c1468v.f5539dz)) {
            return InterfaceC0901as.CC.m2777ae(4);
        }
        return InterfaceC0901as.CC.m2777ae(0);
    }

    @Override // com.applovin.exoplayer2.AbstractC1085e, com.applovin.exoplayer2.C0897ao.b
    /* renamed from: a */
    public void mo2746a(int i2, Object obj) throws C1446p {
        if (i2 == 8) {
            this.afn = (InterfaceC1421a) obj;
        } else {
            super.mo2746a(i2, obj);
        }
    }

    @Override // com.applovin.exoplayer2.AbstractC1085e
    /* renamed from: a */
    protected void mo3806a(C1468v[] c1468vArr, long j2, long j3) {
        this.afm = j3;
    }

    @Override // com.applovin.exoplayer2.AbstractC1085e
    /* renamed from: a */
    protected void mo3118a(long j2, boolean z) {
        this.afo = Long.MIN_VALUE;
        m6134qJ();
    }

    @Override // com.applovin.exoplayer2.AbstractC1085e
    /* renamed from: ac */
    protected void mo3126ac() {
        m6134qJ();
    }

    @Override // com.applovin.exoplayer2.InterfaceC0900ar
    /* renamed from: g */
    public void mo2770g(long j2, long j3) {
        while (!mo2757R() && this.afo < 100000 + j2) {
            this.f5123HD.clear();
            if (m3803a(m3807ae(), this.f5123HD, 0) != -4 || this.f5123HD.m3261gY()) {
                return;
            }
            this.afo = this.f5123HD.f2304rJ;
            if (this.afn != null && !this.f5123HD.m3260gX()) {
                this.f5123HD.m3281hh();
                float[] m6133n = m6133n((ByteBuffer) C1392ai.m5848R(this.f5123HD.f2302rH));
                if (m6133n != null) {
                    ((InterfaceC1421a) C1392ai.m5848R(this.afn)).mo2871a(this.afo - this.afm, m6133n);
                }
            }
        }
    }

    @Override // com.applovin.exoplayer2.InterfaceC0900ar
    /* renamed from: cR */
    public boolean mo2768cR() {
        return mo2757R();
    }

    /* renamed from: n */
    private float[] m6133n(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() != 16) {
            return null;
        }
        this.f5124uO.m6081l(byteBuffer.array(), byteBuffer.limit());
        this.f5124uO.m6077fx(byteBuffer.arrayOffset() + 4);
        float[] fArr = new float[3];
        for (int i2 = 0; i2 < 3; i2++) {
            fArr[i2] = Float.intBitsToFloat(this.f5124uO.m6108py());
        }
        return fArr;
    }

    /* renamed from: qJ */
    private void m6134qJ() {
        InterfaceC1421a interfaceC1421a = this.afn;
        if (interfaceC1421a != null) {
            interfaceC1421a.mo2872cZ();
        }
    }
}
