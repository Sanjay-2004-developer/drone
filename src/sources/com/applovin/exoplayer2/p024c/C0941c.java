package com.applovin.exoplayer2.p024c;

import android.media.MediaCodec;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;

/* renamed from: com.applovin.exoplayer2.c.c */
/* loaded from: classes.dex */
public final class C0941c {

    /* renamed from: rk */
    public byte[] f2277rk;

    /* renamed from: rl */
    public byte[] f2278rl;

    /* renamed from: rm */
    public int f2279rm;

    /* renamed from: rn */
    public int[] f2280rn;

    /* renamed from: ro */
    public int[] f2281ro;

    /* renamed from: rp */
    public int f2282rp;

    /* renamed from: rq */
    public int f2283rq;

    /* renamed from: rr */
    public int f2284rr;

    /* renamed from: rs */
    private final MediaCodec.CryptoInfo f2285rs;

    /* renamed from: rt */
    private final a f2286rt;

    /* JADX WARN: Multi-variable type inference failed */
    public C0941c() {
        MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
        this.f2285rs = cryptoInfo;
        this.f2286rt = C1392ai.acV >= 24 ? new a(cryptoInfo) : null;
    }

    /* renamed from: a */
    public void m3264a(int i2, int[] iArr, int[] iArr2, byte[] bArr, byte[] bArr2, int i3, int i4, int i5) {
        this.f2282rp = i2;
        this.f2280rn = iArr;
        this.f2281ro = iArr2;
        this.f2278rl = bArr;
        this.f2277rk = bArr2;
        this.f2279rm = i3;
        this.f2283rq = i4;
        this.f2284rr = i5;
        this.f2285rs.numSubSamples = i2;
        this.f2285rs.numBytesOfClearData = iArr;
        this.f2285rs.numBytesOfEncryptedData = iArr2;
        this.f2285rs.key = bArr;
        this.f2285rs.iv = bArr2;
        this.f2285rs.mode = i3;
        if (C1392ai.acV >= 24) {
            ((a) C1383a.checkNotNull(this.f2286rt)).m3268x(i4, i5);
        }
    }

    /* renamed from: hb */
    public MediaCodec.CryptoInfo m3266hb() {
        return this.f2285rs;
    }

    /* renamed from: bw */
    public void m3265bw(int i2) {
        if (i2 == 0) {
            return;
        }
        if (this.f2280rn == null) {
            int[] iArr = new int[1];
            this.f2280rn = iArr;
            this.f2285rs.numBytesOfClearData = iArr;
        }
        int[] iArr2 = this.f2280rn;
        iArr2[0] = iArr2[0] + i2;
    }

    /* renamed from: com.applovin.exoplayer2.c.c$a */
    private static final class a {

        /* renamed from: rs */
        private final MediaCodec.CryptoInfo f2287rs;

        /* renamed from: ru */
        private final MediaCodec.CryptoInfo.Pattern f2288ru;

        private a(MediaCodec.CryptoInfo cryptoInfo) {
            this.f2287rs = cryptoInfo;
            this.f2288ru = new MediaCodec.CryptoInfo.Pattern(0, 0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: x */
        public void m3268x(int i2, int i3) {
            this.f2288ru.set(i2, i3);
            this.f2287rs.setPattern(this.f2288ru);
        }
    }
}
