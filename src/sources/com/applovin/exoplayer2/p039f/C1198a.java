package com.applovin.exoplayer2.p039f;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import com.applovin.exoplayer2.common.base.Supplier;
import com.applovin.exoplayer2.p024c.C0941c;
import com.applovin.exoplayer2.p039f.C1198a;
import com.applovin.exoplayer2.p039f.InterfaceC1204g;
import com.applovin.exoplayer2.p063l.C1391ah;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Objects;

/* renamed from: com.applovin.exoplayer2.f.a */
/* loaded from: classes.dex */
final class C1198a implements InterfaceC1204g {

    /* renamed from: GA */
    private boolean f3772GA;

    /* renamed from: GB */
    private Surface f3773GB;

    /* renamed from: Gw */
    private final MediaCodec f3774Gw;

    /* renamed from: Gx */
    private final C1200c f3775Gx;

    /* renamed from: Gy */
    private final C1199b f3776Gy;

    /* renamed from: Gz */
    private final boolean f3777Gz;

    /* renamed from: Z */
    private int f3778Z;

    @Override // com.applovin.exoplayer2.p039f.InterfaceC1204g
    /* renamed from: jC */
    public boolean mo4548jC() {
        return false;
    }

    /* renamed from: com.applovin.exoplayer2.f.a$a */
    public static final class a implements InterfaceC1204g.b {

        /* renamed from: GC */
        private final Supplier<HandlerThread> f3779GC;

        /* renamed from: GD */
        private final Supplier<HandlerThread> f3780GD;

        /* renamed from: GE */
        private final boolean f3781GE;

        /* renamed from: Gz */
        private final boolean f3782Gz;

        public a(final int i2, boolean z, boolean z2) {
            this(new Supplier() { // from class: com.applovin.exoplayer2.f.a$a$$ExternalSyntheticLambda0
                @Override // com.applovin.exoplayer2.common.base.Supplier
                public final Object get() {
                    HandlerThread m4554cP;
                    m4554cP = C1198a.a.m4554cP(i2);
                    return m4554cP;
                }
            }, new Supplier() { // from class: com.applovin.exoplayer2.f.a$a$$ExternalSyntheticLambda1
                @Override // com.applovin.exoplayer2.common.base.Supplier
                public final Object get() {
                    HandlerThread m4553cO;
                    m4553cO = C1198a.a.m4553cO(i2);
                    return m4553cO;
                }
            }, z, z2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: cP */
        public static /* synthetic */ HandlerThread m4554cP(int i2) {
            return new HandlerThread(C1198a.m4533cK(i2));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: cO */
        public static /* synthetic */ HandlerThread m4553cO(int i2) {
            return new HandlerThread(C1198a.m4534cL(i2));
        }

        a(Supplier<HandlerThread> supplier, Supplier<HandlerThread> supplier2, boolean z, boolean z2) {
            this.f3779GC = supplier;
            this.f3780GD = supplier2;
            this.f3781GE = z;
            this.f3782Gz = z2;
        }

        @Override // com.applovin.exoplayer2.p039f.InterfaceC1204g.b
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C1198a mo4556b(InterfaceC1204g.a aVar) throws IOException {
            MediaCodec mediaCodec;
            C1198a c1198a;
            String str = aVar.f3823Hk.name;
            C1198a c1198a2 = null;
            try {
                C1391ah.m5838bg("createCodec:" + str);
                mediaCodec = MediaCodec.createByCodecName(str);
                try {
                    c1198a = new C1198a(mediaCodec, this.f3779GC.get(), this.f3780GD.get(), this.f3781GE, this.f3782Gz);
                } catch (Exception e2) {
                    e = e2;
                }
            } catch (Exception e3) {
                e = e3;
                mediaCodec = null;
            }
            try {
                C1391ah.m5840pV();
                c1198a.m4529a(aVar.f3824Hl, aVar.f3825Hm, aVar.f3826Hn, aVar.f3829jF, aVar.f3827Ho);
                return c1198a;
            } catch (Exception e4) {
                e = e4;
                c1198a2 = c1198a;
                if (c1198a2 != null) {
                    c1198a2.release();
                } else if (mediaCodec != null) {
                    mediaCodec.release();
                }
                throw e;
            }
        }
    }

    private C1198a(MediaCodec mediaCodec, HandlerThread handlerThread, HandlerThread handlerThread2, boolean z, boolean z2) {
        this.f3774Gw = mediaCodec;
        this.f3775Gx = new C1200c(handlerThread);
        this.f3776Gy = new C1199b(mediaCodec, handlerThread2, z);
        this.f3777Gz = z2;
        this.f3778Z = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m4529a(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i2, boolean z) {
        this.f3775Gx.m4588a(this.f3774Gw);
        C1391ah.m5838bg("configureCodec");
        this.f3774Gw.configure(mediaFormat, surface, mediaCrypto, i2);
        C1391ah.m5840pV();
        if (z) {
            this.f3773GB = this.f3774Gw.createInputSurface();
        }
        this.f3776Gy.start();
        C1391ah.m5838bg("startCodec");
        this.f3774Gw.start();
        C1391ah.m5840pV();
        this.f3778Z = 1;
    }

    @Override // com.applovin.exoplayer2.p039f.InterfaceC1204g
    /* renamed from: a */
    public void mo4539a(int i2, int i3, int i4, long j2, int i5) {
        this.f3776Gy.m4570a(i2, i3, i4, j2, i5);
    }

    @Override // com.applovin.exoplayer2.p039f.InterfaceC1204g
    /* renamed from: a */
    public void mo4540a(int i2, int i3, C0941c c0941c, long j2, int i4) {
        this.f3776Gy.m4571a(i2, i3, c0941c, j2, i4);
    }

    @Override // com.applovin.exoplayer2.p039f.InterfaceC1204g
    /* renamed from: l */
    public void mo4551l(int i2, boolean z) {
        this.f3774Gw.releaseOutputBuffer(i2, z);
    }

    @Override // com.applovin.exoplayer2.p039f.InterfaceC1204g
    /* renamed from: i */
    public void mo4547i(int i2, long j2) {
        this.f3774Gw.releaseOutputBuffer(i2, j2);
    }

    @Override // com.applovin.exoplayer2.p039f.InterfaceC1204g
    /* renamed from: jD */
    public int mo4549jD() {
        return this.f3775Gx.m4590jD();
    }

    @Override // com.applovin.exoplayer2.p039f.InterfaceC1204g
    /* renamed from: a */
    public int mo4538a(MediaCodec.BufferInfo bufferInfo) {
        return this.f3775Gx.m4587a(bufferInfo);
    }

    @Override // com.applovin.exoplayer2.p039f.InterfaceC1204g
    /* renamed from: jE */
    public MediaFormat mo4550jE() {
        return this.f3775Gx.m4591jE();
    }

    @Override // com.applovin.exoplayer2.p039f.InterfaceC1204g
    /* renamed from: cH */
    public ByteBuffer mo4543cH(int i2) {
        return this.f3774Gw.getInputBuffer(i2);
    }

    @Override // com.applovin.exoplayer2.p039f.InterfaceC1204g
    /* renamed from: cI */
    public ByteBuffer mo4544cI(int i2) {
        return this.f3774Gw.getOutputBuffer(i2);
    }

    @Override // com.applovin.exoplayer2.p039f.InterfaceC1204g
    /* renamed from: dI */
    public void mo4546dI() {
        this.f3776Gy.m4573dI();
        this.f3774Gw.flush();
        C1200c c1200c = this.f3775Gx;
        final MediaCodec mediaCodec = this.f3774Gw;
        Objects.requireNonNull(mediaCodec);
        c1200c.m4589a(new Runnable() { // from class: com.applovin.exoplayer2.f.a$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                mediaCodec.start();
            }
        });
    }

    @Override // com.applovin.exoplayer2.p039f.InterfaceC1204g
    public void release() {
        try {
            if (this.f3778Z == 1) {
                this.f3776Gy.m4574jG();
                this.f3775Gx.m4592jG();
            }
            this.f3778Z = 2;
        } finally {
            Surface surface = this.f3773GB;
            if (surface != null) {
                surface.release();
            }
            if (!this.f3772GA) {
                this.f3774Gw.release();
                this.f3772GA = true;
            }
        }
    }

    @Override // com.applovin.exoplayer2.p039f.InterfaceC1204g
    /* renamed from: a */
    public void mo4541a(final InterfaceC1204g.c cVar, Handler handler) {
        m4537jF();
        this.f3774Gw.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: com.applovin.exoplayer2.f.a$$ExternalSyntheticLambda0
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j2, long j3) {
                C1198a.this.m4531a(cVar, mediaCodec, j2, j3);
            }
        }, handler);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m4531a(InterfaceC1204g.c cVar, MediaCodec mediaCodec, long j2, long j3) {
        cVar.mo4609a(this, j2, j3);
    }

    @Override // com.applovin.exoplayer2.p039f.InterfaceC1204g
    /* renamed from: b */
    public void mo4542b(Surface surface) {
        m4537jF();
        this.f3774Gw.setOutputSurface(surface);
    }

    @Override // com.applovin.exoplayer2.p039f.InterfaceC1204g
    /* renamed from: u */
    public void mo4552u(Bundle bundle) {
        m4537jF();
        this.f3774Gw.setParameters(bundle);
    }

    @Override // com.applovin.exoplayer2.p039f.InterfaceC1204g
    /* renamed from: cJ */
    public void mo4545cJ(int i2) {
        m4537jF();
        this.f3774Gw.setVideoScalingMode(i2);
    }

    /* renamed from: jF */
    private void m4537jF() {
        if (this.f3777Gz) {
            try {
                this.f3776Gy.m4575jH();
            } catch (InterruptedException e2) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: cK */
    public static String m4533cK(int i2) {
        return m4532c(i2, "ExoPlayer:MediaCodecAsyncAdapter:");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: cL */
    public static String m4534cL(int i2) {
        return m4532c(i2, "ExoPlayer:MediaCodecQueueingThread:");
    }

    /* renamed from: c */
    private static String m4532c(int i2, String str) {
        StringBuilder sb = new StringBuilder(str);
        if (i2 == 1) {
            sb.append("Audio");
        } else if (i2 == 2) {
            sb.append("Video");
        } else {
            sb.append("Unknown(");
            sb.append(i2);
            sb.append(")");
        }
        return sb.toString();
    }
}
