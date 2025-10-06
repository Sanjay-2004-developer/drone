package com.applovin.exoplayer2.p039f;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import java.util.ArrayDeque;

/* renamed from: com.applovin.exoplayer2.f.c */
/* loaded from: classes.dex */
final class C1200c extends MediaCodec.Callback {

    /* renamed from: GP */
    private final HandlerThread f3799GP;

    /* renamed from: GV */
    private MediaFormat f3804GV;

    /* renamed from: GW */
    private MediaFormat f3805GW;

    /* renamed from: GX */
    private MediaCodec.CodecException f3806GX;

    /* renamed from: GY */
    private long f3807GY;

    /* renamed from: GZ */
    private boolean f3808GZ;

    /* renamed from: Ha */
    private IllegalStateException f3809Ha;

    /* renamed from: jS */
    private Handler f3810jS;

    /* renamed from: rT */
    private final Object f3811rT = new Object();

    /* renamed from: GQ */
    private final C1203f f3800GQ = new C1203f();

    /* renamed from: GR */
    private final C1203f f3801GR = new C1203f();

    /* renamed from: GT */
    private final ArrayDeque<MediaCodec.BufferInfo> f3802GT = new ArrayDeque<>();

    /* renamed from: GU */
    private final ArrayDeque<MediaFormat> f3803GU = new ArrayDeque<>();

    C1200c(HandlerThread handlerThread) {
        this.f3799GP = handlerThread;
    }

    /* renamed from: a */
    public void m4588a(MediaCodec mediaCodec) {
        C1383a.checkState(this.f3810jS == null);
        this.f3799GP.start();
        Handler handler = new Handler(this.f3799GP.getLooper());
        mediaCodec.setCallback(this, handler);
        this.f3810jS = handler;
    }

    /* renamed from: jG */
    public void m4592jG() {
        synchronized (this.f3811rT) {
            this.f3808GZ = true;
            this.f3799GP.quit();
            m4583jM();
        }
    }

    /* renamed from: jD */
    public int m4590jD() {
        synchronized (this.f3811rT) {
            int i2 = -1;
            if (m4584jN()) {
                return -1;
            }
            m4582hk();
            if (!this.f3800GQ.isEmpty()) {
                i2 = this.f3800GQ.m4606jT();
            }
            return i2;
        }
    }

    /* renamed from: a */
    public int m4587a(MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.f3811rT) {
            if (m4584jN()) {
                return -1;
            }
            m4582hk();
            if (this.f3801GR.isEmpty()) {
                return -1;
            }
            int m4606jT = this.f3801GR.m4606jT();
            if (m4606jT >= 0) {
                C1383a.m5792N(this.f3804GV);
                MediaCodec.BufferInfo remove = this.f3802GT.remove();
                bufferInfo.set(remove.offset, remove.size, remove.presentationTimeUs, remove.flags);
            } else if (m4606jT == -2) {
                this.f3804GV = this.f3803GU.remove();
            }
            return m4606jT;
        }
    }

    /* renamed from: jE */
    public MediaFormat m4591jE() {
        MediaFormat mediaFormat;
        synchronized (this.f3811rT) {
            mediaFormat = this.f3804GV;
            if (mediaFormat == null) {
                throw new IllegalStateException();
            }
        }
        return mediaFormat;
    }

    /* renamed from: a */
    public void m4589a(final Runnable runnable) {
        synchronized (this.f3811rT) {
            this.f3807GY++;
            ((Handler) C1392ai.m5848R(this.f3810jS)).post(new Runnable() { // from class: com.applovin.exoplayer2.f.c$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    C1200c.this.m4581d(runnable);
                }
            });
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onInputBufferAvailable(MediaCodec mediaCodec, int i2) {
        synchronized (this.f3811rT) {
            this.f3800GQ.m4605cR(i2);
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputBufferAvailable(MediaCodec mediaCodec, int i2, MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.f3811rT) {
            MediaFormat mediaFormat = this.f3805GW;
            if (mediaFormat != null) {
                m4577a(mediaFormat);
                this.f3805GW = null;
            }
            this.f3801GR.m4605cR(i2);
            this.f3802GT.add(bufferInfo);
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        synchronized (this.f3811rT) {
            this.f3806GX = codecException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        synchronized (this.f3811rT) {
            m4577a(mediaFormat);
            this.f3805GW = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void m4581d(Runnable runnable) {
        synchronized (this.f3811rT) {
            m4580c(runnable);
        }
    }

    /* renamed from: c */
    private void m4580c(Runnable runnable) {
        if (this.f3808GZ) {
            return;
        }
        long j2 = this.f3807GY - 1;
        this.f3807GY = j2;
        if (j2 > 0) {
            return;
        }
        if (j2 < 0) {
            m4578a(new IllegalStateException());
            return;
        }
        m4583jM();
        try {
            runnable.run();
        } catch (IllegalStateException e2) {
            m4578a(e2);
        } catch (Exception e3) {
            m4578a(new IllegalStateException(e3));
        }
    }

    /* renamed from: jM */
    private void m4583jM() {
        if (!this.f3803GU.isEmpty()) {
            this.f3805GW = this.f3803GU.getLast();
        }
        this.f3800GQ.clear();
        this.f3801GR.clear();
        this.f3802GT.clear();
        this.f3803GU.clear();
        this.f3806GX = null;
    }

    /* renamed from: jN */
    private boolean m4584jN() {
        return this.f3807GY > 0 || this.f3808GZ;
    }

    /* renamed from: a */
    private void m4577a(MediaFormat mediaFormat) {
        this.f3801GR.m4605cR(-2);
        this.f3803GU.add(mediaFormat);
    }

    /* renamed from: hk */
    private void m4582hk() {
        m4585jO();
        m4586jP();
    }

    /* renamed from: jO */
    private void m4585jO() {
        IllegalStateException illegalStateException = this.f3809Ha;
        if (illegalStateException == null) {
            return;
        }
        this.f3809Ha = null;
        throw illegalStateException;
    }

    /* renamed from: jP */
    private void m4586jP() {
        MediaCodec.CodecException codecException = this.f3806GX;
        if (codecException == null) {
            return;
        }
        this.f3806GX = null;
        throw codecException;
    }

    /* renamed from: a */
    private void m4578a(IllegalStateException illegalStateException) {
        synchronized (this.f3811rT) {
            this.f3809Ha = illegalStateException;
        }
    }
}
