package com.applovin.exoplayer2.m.a;

import com.applovin.exoplayer2.as;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.l.y;
import com.applovin.exoplayer2.p;
import com.applovin.exoplayer2.v;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class b extends com.applovin.exoplayer2.e {
    private final com.applovin.exoplayer2.c.g HD;
    private long afm;
    private a afn;
    private long afo;
    private final y uO;

    @Override // com.applovin.exoplayer2.ar, com.applovin.exoplayer2.as
    public String getName() {
        return "CameraMotionRenderer";
    }

    @Override // com.applovin.exoplayer2.ar
    public boolean isReady() {
        return true;
    }

    public b() {
        super(6);
        this.HD = new com.applovin.exoplayer2.c.g(1);
        this.uO = new y();
    }

    @Override // com.applovin.exoplayer2.as
    public int b(v vVar) {
        if (MimeTypes.APPLICATION_CAMERA_MOTION.equals(vVar.dz)) {
            return as.CC.ae(4);
        }
        return as.CC.ae(0);
    }

    @Override // com.applovin.exoplayer2.e, com.applovin.exoplayer2.ao.b
    public void a(int i2, Object obj) throws p {
        if (i2 == 8) {
            this.afn = (a) obj;
        } else {
            super.a(i2, obj);
        }
    }

    @Override // com.applovin.exoplayer2.e
    protected void a(v[] vVarArr, long j2, long j3) {
        this.afm = j3;
    }

    @Override // com.applovin.exoplayer2.e
    protected void a(long j2, boolean z) {
        this.afo = Long.MIN_VALUE;
        qJ();
    }

    @Override // com.applovin.exoplayer2.e
    protected void ac() {
        qJ();
    }

    @Override // com.applovin.exoplayer2.ar
    public void g(long j2, long j3) {
        while (!R() && this.afo < 100000 + j2) {
            this.HD.clear();
            if (a(ae(), this.HD, 0) != -4 || this.HD.gY()) {
                return;
            }
            this.afo = this.HD.rJ;
            if (this.afn != null && !this.HD.gX()) {
                this.HD.hh();
                float[] n2 = n((ByteBuffer) ai.R(this.HD.rH));
                if (n2 != null) {
                    ((a) ai.R(this.afn)).a(this.afo - this.afm, n2);
                }
            }
        }
    }

    @Override // com.applovin.exoplayer2.ar
    public boolean cR() {
        return R();
    }

    private float[] n(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() != 16) {
            return null;
        }
        this.uO.l(byteBuffer.array(), byteBuffer.limit());
        this.uO.fx(byteBuffer.arrayOffset() + 4);
        float[] fArr = new float[3];
        for (int i2 = 0; i2 < 3; i2++) {
            fArr[i2] = Float.intBitsToFloat(this.uO.py());
        }
        return fArr;
    }

    private void qJ() {
        a aVar = this.afn;
        if (aVar != null) {
            aVar.cZ();
        }
    }
}
