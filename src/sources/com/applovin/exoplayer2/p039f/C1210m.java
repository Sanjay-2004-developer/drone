package com.applovin.exoplayer2.p039f;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import com.applovin.exoplayer2.p024c.C0941c;
import com.applovin.exoplayer2.p039f.InterfaceC1204g;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1391ah;
import com.applovin.exoplayer2.p063l.C1392ai;
import java.io.IOException;
import java.nio.ByteBuffer;

/* renamed from: com.applovin.exoplayer2.f.m */
/* loaded from: classes.dex */
public class C1210m implements InterfaceC1204g {

    /* renamed from: GB */
    private final Surface f3931GB;

    /* renamed from: Gw */
    private final MediaCodec f3932Gw;

    /* renamed from: IX */
    private ByteBuffer[] f3933IX;

    /* renamed from: IY */
    private ByteBuffer[] f3934IY;

    @Override // com.applovin.exoplayer2.p039f.InterfaceC1204g
    /* renamed from: jC */
    public boolean mo4548jC() {
        return false;
    }

    /* renamed from: com.applovin.exoplayer2.f.m$b */
    public static class b implements InterfaceC1204g.b {
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [com.applovin.exoplayer2.f.m$1] */
        /* JADX WARN: Type inference failed for: r0v1, types: [android.view.Surface] */
        /* JADX WARN: Type inference failed for: r0v3 */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v5 */
        @Override // com.applovin.exoplayer2.p039f.InterfaceC1204g.b
        /* renamed from: b */
        public InterfaceC1204g mo4556b(InterfaceC1204g.a aVar) throws IOException {
            MediaCodec mediaCodec;
            Surface surface;
            ?? r0 = 0;
            r0 = 0;
            r0 = 0;
            try {
                mediaCodec = m4751c(aVar);
                try {
                    C1391ah.m5838bg("configureCodec");
                    mediaCodec.configure(aVar.f3824Hl, aVar.f3825Hm, aVar.f3826Hn, aVar.f3829jF);
                    C1391ah.m5840pV();
                    if (!aVar.f3827Ho) {
                        surface = null;
                    } else if (C1392ai.acV >= 18) {
                        surface = a.m4750b(mediaCodec);
                    } else {
                        throw new IllegalStateException("Encoding from a surface is only supported on API 18 and up.");
                    }
                } catch (IOException e2) {
                    e = e2;
                } catch (RuntimeException e3) {
                    e = e3;
                }
                try {
                    C1391ah.m5838bg("startCodec");
                    mediaCodec.start();
                    C1391ah.m5840pV();
                    return new C1210m(mediaCodec, surface);
                } catch (IOException | RuntimeException e4) {
                    r0 = surface;
                    e = e4;
                    if (r0 != 0) {
                        r0.release();
                    }
                    if (mediaCodec != null) {
                        mediaCodec.release();
                    }
                    throw e;
                }
            } catch (IOException | RuntimeException e5) {
                e = e5;
                mediaCodec = null;
            }
        }

        /* renamed from: c */
        protected MediaCodec m4751c(InterfaceC1204g.a aVar) throws IOException {
            C1383a.checkNotNull(aVar.f3823Hk);
            String str = aVar.f3823Hk.name;
            C1391ah.m5838bg("createCodec:" + str);
            MediaCodec createByCodecName = MediaCodec.createByCodecName(str);
            C1391ah.m5840pV();
            return createByCodecName;
        }
    }

    private C1210m(MediaCodec mediaCodec, Surface surface) {
        this.f3932Gw = mediaCodec;
        this.f3931GB = surface;
        if (C1392ai.acV < 21) {
            this.f3933IX = mediaCodec.getInputBuffers();
            this.f3934IY = mediaCodec.getOutputBuffers();
        }
    }

    @Override // com.applovin.exoplayer2.p039f.InterfaceC1204g
    /* renamed from: jD */
    public int mo4549jD() {
        return this.f3932Gw.dequeueInputBuffer(0L);
    }

    @Override // com.applovin.exoplayer2.p039f.InterfaceC1204g
    /* renamed from: a */
    public int mo4538a(MediaCodec.BufferInfo bufferInfo) {
        int dequeueOutputBuffer;
        do {
            dequeueOutputBuffer = this.f3932Gw.dequeueOutputBuffer(bufferInfo, 0L);
            if (dequeueOutputBuffer == -3 && C1392ai.acV < 21) {
                this.f3934IY = this.f3932Gw.getOutputBuffers();
            }
        } while (dequeueOutputBuffer == -3);
        return dequeueOutputBuffer;
    }

    @Override // com.applovin.exoplayer2.p039f.InterfaceC1204g
    /* renamed from: jE */
    public MediaFormat mo4550jE() {
        return this.f3932Gw.getOutputFormat();
    }

    @Override // com.applovin.exoplayer2.p039f.InterfaceC1204g
    /* renamed from: cH */
    public ByteBuffer mo4543cH(int i2) {
        if (C1392ai.acV >= 21) {
            return this.f3932Gw.getInputBuffer(i2);
        }
        return ((ByteBuffer[]) C1392ai.m5848R(this.f3933IX))[i2];
    }

    @Override // com.applovin.exoplayer2.p039f.InterfaceC1204g
    /* renamed from: cI */
    public ByteBuffer mo4544cI(int i2) {
        if (C1392ai.acV >= 21) {
            return this.f3932Gw.getOutputBuffer(i2);
        }
        return ((ByteBuffer[]) C1392ai.m5848R(this.f3934IY))[i2];
    }

    @Override // com.applovin.exoplayer2.p039f.InterfaceC1204g
    /* renamed from: a */
    public void mo4539a(int i2, int i3, int i4, long j2, int i5) {
        this.f3932Gw.queueInputBuffer(i2, i3, i4, j2, i5);
    }

    @Override // com.applovin.exoplayer2.p039f.InterfaceC1204g
    /* renamed from: a */
    public void mo4540a(int i2, int i3, C0941c c0941c, long j2, int i4) {
        this.f3932Gw.queueSecureInputBuffer(i2, i3, c0941c.m3266hb(), j2, i4);
    }

    @Override // com.applovin.exoplayer2.p039f.InterfaceC1204g
    /* renamed from: l */
    public void mo4551l(int i2, boolean z) {
        this.f3932Gw.releaseOutputBuffer(i2, z);
    }

    @Override // com.applovin.exoplayer2.p039f.InterfaceC1204g
    /* renamed from: i */
    public void mo4547i(int i2, long j2) {
        this.f3932Gw.releaseOutputBuffer(i2, j2);
    }

    @Override // com.applovin.exoplayer2.p039f.InterfaceC1204g
    /* renamed from: dI */
    public void mo4546dI() {
        this.f3932Gw.flush();
    }

    @Override // com.applovin.exoplayer2.p039f.InterfaceC1204g
    public void release() {
        this.f3933IX = null;
        this.f3934IY = null;
        Surface surface = this.f3931GB;
        if (surface != null) {
            surface.release();
        }
        this.f3932Gw.release();
    }

    @Override // com.applovin.exoplayer2.p039f.InterfaceC1204g
    /* renamed from: a */
    public void mo4541a(final InterfaceC1204g.c cVar, Handler handler) {
        this.f3932Gw.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: com.applovin.exoplayer2.f.m$$ExternalSyntheticLambda0
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j2, long j3) {
                C1210m.this.m4749a(cVar, mediaCodec, j2, j3);
            }
        }, handler);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m4749a(InterfaceC1204g.c cVar, MediaCodec mediaCodec, long j2, long j3) {
        cVar.mo4609a(this, j2, j3);
    }

    @Override // com.applovin.exoplayer2.p039f.InterfaceC1204g
    /* renamed from: b */
    public void mo4542b(Surface surface) {
        this.f3932Gw.setOutputSurface(surface);
    }

    @Override // com.applovin.exoplayer2.p039f.InterfaceC1204g
    /* renamed from: u */
    public void mo4552u(Bundle bundle) {
        this.f3932Gw.setParameters(bundle);
    }

    @Override // com.applovin.exoplayer2.p039f.InterfaceC1204g
    /* renamed from: cJ */
    public void mo4545cJ(int i2) {
        this.f3932Gw.setVideoScalingMode(i2);
    }

    /* renamed from: com.applovin.exoplayer2.f.m$a */
    private static final class a {
        /* renamed from: b */
        public static Surface m4750b(MediaCodec mediaCodec) {
            return mediaCodec.createInputSurface();
        }
    }
}
