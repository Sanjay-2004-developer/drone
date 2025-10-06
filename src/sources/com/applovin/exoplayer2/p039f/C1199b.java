package com.applovin.exoplayer2.p039f;

import android.media.MediaCodec;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.applovin.exoplayer2.common.base.Ascii;
import com.applovin.exoplayer2.p024c.C0941c;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1399g;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: com.applovin.exoplayer2.f.b */
/* loaded from: classes.dex */
class C1199b {

    /* renamed from: GF */
    private static final ArrayDeque<a> f3783GF = new ArrayDeque<>();

    /* renamed from: GG */
    private static final Object f3784GG = new Object();

    /* renamed from: GH */
    private final HandlerThread f3785GH;

    /* renamed from: GI */
    private final AtomicReference<RuntimeException> f3786GI;

    /* renamed from: GJ */
    private final C1399g f3787GJ;

    /* renamed from: GK */
    private final boolean f3788GK;

    /* renamed from: GL */
    private boolean f3789GL;

    /* renamed from: Gw */
    private final MediaCodec f3790Gw;

    /* renamed from: jS */
    private Handler f3791jS;

    public C1199b(MediaCodec mediaCodec, HandlerThread handlerThread, boolean z) {
        this(mediaCodec, handlerThread, z, new C1399g());
    }

    C1199b(MediaCodec mediaCodec, HandlerThread handlerThread, boolean z, C1399g c1399g) {
        this.f3790Gw = mediaCodec;
        this.f3785GH = handlerThread;
        this.f3787GJ = c1399g;
        this.f3786GI = new AtomicReference<>();
        this.f3788GK = z || m4569jL();
    }

    public void start() {
        if (this.f3789GL) {
            return;
        }
        this.f3785GH.start();
        this.f3791jS = new Handler(this.f3785GH.getLooper()) { // from class: com.applovin.exoplayer2.f.b.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                C1199b.this.m4558a(message);
            }
        };
        this.f3789GL = true;
    }

    /* renamed from: a */
    public void m4570a(int i2, int i3, int i4, long j2, int i5) {
        m4565hk();
        a m4568jK = m4568jK();
        m4568jK.m4576c(i2, i3, i4, j2, i5);
        ((Handler) C1392ai.m5848R(this.f3791jS)).obtainMessage(0, m4568jK).sendToTarget();
    }

    /* renamed from: a */
    public void m4571a(int i2, int i3, C0941c c0941c, long j2, int i4) {
        m4565hk();
        a m4568jK = m4568jK();
        m4568jK.m4576c(i2, i3, 0, j2, i4);
        m4559a(c0941c, m4568jK.f3793GN);
        ((Handler) C1392ai.m5848R(this.f3791jS)).obtainMessage(1, m4568jK).sendToTarget();
    }

    /* renamed from: dI */
    public void m4573dI() {
        if (this.f3789GL) {
            try {
                m4566jI();
            } catch (InterruptedException e2) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e2);
            }
        }
    }

    /* renamed from: jG */
    public void m4574jG() {
        if (this.f3789GL) {
            m4573dI();
            this.f3785GH.quit();
        }
        this.f3789GL = false;
    }

    /* renamed from: jH */
    public void m4575jH() throws InterruptedException {
        m4567jJ();
    }

    /* renamed from: hk */
    private void m4565hk() {
        RuntimeException andSet = this.f3786GI.getAndSet(null);
        if (andSet != null) {
            throw andSet;
        }
    }

    /* renamed from: jI */
    private void m4566jI() throws InterruptedException {
        ((Handler) C1392ai.m5848R(this.f3791jS)).removeCallbacksAndMessages(null);
        m4567jJ();
        m4565hk();
    }

    /* renamed from: jJ */
    private void m4567jJ() throws InterruptedException {
        this.f3787GJ.m5951oO();
        ((Handler) C1392ai.m5848R(this.f3791jS)).obtainMessage(2).sendToTarget();
        this.f3787GJ.m5952oP();
    }

    /* renamed from: b */
    void m4572b(RuntimeException runtimeException) {
        this.f3786GI.set(runtimeException);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m4558a(Message message) {
        a aVar;
        int i2 = message.what;
        if (i2 == 0) {
            aVar = (a) message.obj;
            m4563b(aVar.f3795Y, aVar.f3797oU, aVar.f3798oW, aVar.f3794GO, aVar.f3796jF);
        } else if (i2 != 1) {
            if (i2 == 2) {
                this.f3787GJ.m5950oN();
            } else {
                m4572b(new IllegalStateException(String.valueOf(message.what)));
            }
            aVar = null;
        } else {
            aVar = (a) message.obj;
            m4557a(aVar.f3795Y, aVar.f3797oU, aVar.f3793GN, aVar.f3794GO, aVar.f3796jF);
        }
        if (aVar != null) {
            m4560a(aVar);
        }
    }

    /* renamed from: b */
    private void m4563b(int i2, int i3, int i4, long j2, int i5) {
        try {
            this.f3790Gw.queueInputBuffer(i2, i3, i4, j2, i5);
        } catch (RuntimeException e2) {
            m4572b(e2);
        }
    }

    /* renamed from: a */
    private void m4557a(int i2, int i3, MediaCodec.CryptoInfo cryptoInfo, long j2, int i4) {
        try {
            if (this.f3788GK) {
                synchronized (f3784GG) {
                    this.f3790Gw.queueSecureInputBuffer(i2, i3, cryptoInfo, j2, i4);
                }
                return;
            }
            this.f3790Gw.queueSecureInputBuffer(i2, i3, cryptoInfo, j2, i4);
        } catch (RuntimeException e2) {
            m4572b(e2);
        }
    }

    /* renamed from: jK */
    private static a m4568jK() {
        ArrayDeque<a> arrayDeque = f3783GF;
        synchronized (arrayDeque) {
            if (arrayDeque.isEmpty()) {
                return new a();
            }
            return arrayDeque.removeFirst();
        }
    }

    /* renamed from: a */
    private static void m4560a(a aVar) {
        ArrayDeque<a> arrayDeque = f3783GF;
        synchronized (arrayDeque) {
            arrayDeque.add(aVar);
        }
    }

    /* renamed from: com.applovin.exoplayer2.f.b$a */
    private static class a {

        /* renamed from: GN */
        public final MediaCodec.CryptoInfo f3793GN = new MediaCodec.CryptoInfo();

        /* renamed from: GO */
        public long f3794GO;

        /* renamed from: Y */
        public int f3795Y;

        /* renamed from: jF */
        public int f3796jF;

        /* renamed from: oU */
        public int f3797oU;

        /* renamed from: oW */
        public int f3798oW;

        a() {
        }

        /* renamed from: c */
        public void m4576c(int i2, int i3, int i4, long j2, int i5) {
            this.f3795Y = i2;
            this.f3797oU = i3;
            this.f3798oW = i4;
            this.f3794GO = j2;
            this.f3796jF = i5;
        }
    }

    /* renamed from: jL */
    private static boolean m4569jL() {
        String lowerCase = Ascii.toLowerCase(C1392ai.acX);
        return lowerCase.contains("samsung") || lowerCase.contains("motorola");
    }

    /* renamed from: a */
    private static void m4559a(C0941c c0941c, MediaCodec.CryptoInfo cryptoInfo) {
        cryptoInfo.numSubSamples = c0941c.f2282rp;
        cryptoInfo.numBytesOfClearData = m4562a(c0941c.f2280rn, cryptoInfo.numBytesOfClearData);
        cryptoInfo.numBytesOfEncryptedData = m4562a(c0941c.f2281ro, cryptoInfo.numBytesOfEncryptedData);
        cryptoInfo.key = (byte[]) C1383a.checkNotNull(m4564c(c0941c.f2278rl, cryptoInfo.key));
        cryptoInfo.iv = (byte[]) C1383a.checkNotNull(m4564c(c0941c.f2277rk, cryptoInfo.iv));
        cryptoInfo.mode = c0941c.f2279rm;
        if (C1392ai.acV >= 24) {
            cryptoInfo.setPattern(new MediaCodec.CryptoInfo.Pattern(c0941c.f2283rq, c0941c.f2284rr));
        }
    }

    /* renamed from: a */
    private static int[] m4562a(int[] iArr, int[] iArr2) {
        if (iArr == null) {
            return iArr2;
        }
        if (iArr2 == null || iArr2.length < iArr.length) {
            return Arrays.copyOf(iArr, iArr.length);
        }
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        return iArr2;
    }

    /* renamed from: c */
    private static byte[] m4564c(byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            return bArr2;
        }
        if (bArr2 == null || bArr2.length < bArr.length) {
            return Arrays.copyOf(bArr, bArr.length);
        }
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }
}
