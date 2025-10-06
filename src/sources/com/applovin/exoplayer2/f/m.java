package com.applovin.exoplayer2.f;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import com.applovin.exoplayer2.f.g;
import com.applovin.exoplayer2.l.ah;
import com.applovin.exoplayer2.l.ai;
import java.io.IOException;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public class m implements g {
    private final Surface GB;
    private final MediaCodec Gw;
    private ByteBuffer[] IX;
    private ByteBuffer[] IY;

    @Override // com.applovin.exoplayer2.f.g
    public boolean jC() {
        return false;
    }

    public static class b implements g.b {
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [com.applovin.exoplayer2.f.m$1] */
        /* JADX WARN: Type inference failed for: r0v1, types: [android.view.Surface] */
        /* JADX WARN: Type inference failed for: r0v3 */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v5 */
        @Override // com.applovin.exoplayer2.f.g.b
        public g b(g.a aVar) throws IOException {
            MediaCodec mediaCodec;
            Surface surface;
            ?? r0 = 0;
            r0 = 0;
            r0 = 0;
            try {
                mediaCodec = c(aVar);
                try {
                    ah.bg("configureCodec");
                    mediaCodec.configure(aVar.Hl, aVar.Hm, aVar.Hn, aVar.jF);
                    ah.pV();
                    if (!aVar.Ho) {
                        surface = null;
                    } else if (ai.acV >= 18) {
                        surface = a.b(mediaCodec);
                    } else {
                        throw new IllegalStateException("Encoding from a surface is only supported on API 18 and up.");
                    }
                } catch (IOException e2) {
                    e = e2;
                } catch (RuntimeException e3) {
                    e = e3;
                }
                try {
                    ah.bg("startCodec");
                    mediaCodec.start();
                    ah.pV();
                    return new m(mediaCodec, surface);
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

        protected MediaCodec c(g.a aVar) throws IOException {
            com.applovin.exoplayer2.l.a.checkNotNull(aVar.Hk);
            String str = aVar.Hk.name;
            ah.bg("createCodec:" + str);
            MediaCodec createByCodecName = MediaCodec.createByCodecName(str);
            ah.pV();
            return createByCodecName;
        }
    }

    private m(MediaCodec mediaCodec, Surface surface) {
        this.Gw = mediaCodec;
        this.GB = surface;
        if (ai.acV < 21) {
            this.IX = mediaCodec.getInputBuffers();
            this.IY = mediaCodec.getOutputBuffers();
        }
    }

    @Override // com.applovin.exoplayer2.f.g
    public int jD() {
        return this.Gw.dequeueInputBuffer(0L);
    }

    @Override // com.applovin.exoplayer2.f.g
    public int a(MediaCodec.BufferInfo bufferInfo) {
        int dequeueOutputBuffer;
        do {
            dequeueOutputBuffer = this.Gw.dequeueOutputBuffer(bufferInfo, 0L);
            if (dequeueOutputBuffer == -3 && ai.acV < 21) {
                this.IY = this.Gw.getOutputBuffers();
            }
        } while (dequeueOutputBuffer == -3);
        return dequeueOutputBuffer;
    }

    @Override // com.applovin.exoplayer2.f.g
    public MediaFormat jE() {
        return this.Gw.getOutputFormat();
    }

    @Override // com.applovin.exoplayer2.f.g
    public ByteBuffer cH(int i2) {
        if (ai.acV >= 21) {
            return this.Gw.getInputBuffer(i2);
        }
        return ((ByteBuffer[]) ai.R(this.IX))[i2];
    }

    @Override // com.applovin.exoplayer2.f.g
    public ByteBuffer cI(int i2) {
        if (ai.acV >= 21) {
            return this.Gw.getOutputBuffer(i2);
        }
        return ((ByteBuffer[]) ai.R(this.IY))[i2];
    }

    @Override // com.applovin.exoplayer2.f.g
    public void a(int i2, int i3, int i4, long j2, int i5) {
        this.Gw.queueInputBuffer(i2, i3, i4, j2, i5);
    }

    @Override // com.applovin.exoplayer2.f.g
    public void a(int i2, int i3, com.applovin.exoplayer2.c.c cVar, long j2, int i4) {
        this.Gw.queueSecureInputBuffer(i2, i3, cVar.hb(), j2, i4);
    }

    @Override // com.applovin.exoplayer2.f.g
    public void l(int i2, boolean z) {
        this.Gw.releaseOutputBuffer(i2, z);
    }

    @Override // com.applovin.exoplayer2.f.g
    public void i(int i2, long j2) {
        this.Gw.releaseOutputBuffer(i2, j2);
    }

    @Override // com.applovin.exoplayer2.f.g
    public void dI() {
        this.Gw.flush();
    }

    @Override // com.applovin.exoplayer2.f.g
    public void release() {
        this.IX = null;
        this.IY = null;
        Surface surface = this.GB;
        if (surface != null) {
            surface.release();
        }
        this.Gw.release();
    }

    @Override // com.applovin.exoplayer2.f.g
    public void a(final g.c cVar, Handler handler) {
        this.Gw.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: com.applovin.exoplayer2.f.m$$ExternalSyntheticLambda0
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j2, long j3) {
                m.this.a(cVar, mediaCodec, j2, j3);
            }
        }, handler);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(g.c cVar, MediaCodec mediaCodec, long j2, long j3) {
        cVar.a(this, j2, j3);
    }

    @Override // com.applovin.exoplayer2.f.g
    public void b(Surface surface) {
        this.Gw.setOutputSurface(surface);
    }

    @Override // com.applovin.exoplayer2.f.g
    public void u(Bundle bundle) {
        this.Gw.setParameters(bundle);
    }

    @Override // com.applovin.exoplayer2.f.g
    public void cJ(int i2) {
        this.Gw.setVideoScalingMode(i2);
    }

    private static final class a {
        public static Surface b(MediaCodec mediaCodec) {
            return mediaCodec.createInputSurface();
        }
    }
}
