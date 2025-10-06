package com.applovin.exoplayer2.p039f;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import com.applovin.exoplayer2.C1468v;
import com.applovin.exoplayer2.p024c.C0941c;
import com.applovin.exoplayer2.p039f.C1210m;
import java.io.IOException;
import java.nio.ByteBuffer;

/* renamed from: com.applovin.exoplayer2.f.g */
/* loaded from: classes.dex */
public interface InterfaceC1204g {

    /* renamed from: com.applovin.exoplayer2.f.g$b */
    public interface b {

        /* renamed from: Hp */
        public static final b f3830Hp = new C1210m.b();

        /* renamed from: b */
        InterfaceC1204g mo4556b(a aVar) throws IOException;
    }

    /* renamed from: com.applovin.exoplayer2.f.g$c */
    public interface c {
        /* renamed from: a */
        void mo4609a(InterfaceC1204g interfaceC1204g, long j2, long j3);
    }

    /* renamed from: a */
    int mo4538a(MediaCodec.BufferInfo bufferInfo);

    /* renamed from: a */
    void mo4539a(int i2, int i3, int i4, long j2, int i5);

    /* renamed from: a */
    void mo4540a(int i2, int i3, C0941c c0941c, long j2, int i4);

    /* renamed from: a */
    void mo4541a(c cVar, Handler handler);

    /* renamed from: b */
    void mo4542b(Surface surface);

    /* renamed from: cH */
    ByteBuffer mo4543cH(int i2);

    /* renamed from: cI */
    ByteBuffer mo4544cI(int i2);

    /* renamed from: cJ */
    void mo4545cJ(int i2);

    /* renamed from: dI */
    void mo4546dI();

    /* renamed from: i */
    void mo4547i(int i2, long j2);

    /* renamed from: jC */
    boolean mo4548jC();

    /* renamed from: jD */
    int mo4549jD();

    /* renamed from: jE */
    MediaFormat mo4550jE();

    /* renamed from: l */
    void mo4551l(int i2, boolean z);

    void release();

    /* renamed from: u */
    void mo4552u(Bundle bundle);

    /* renamed from: com.applovin.exoplayer2.f.g$a */
    public static final class a {

        /* renamed from: Hk */
        public final C1206i f3823Hk;

        /* renamed from: Hl */
        public final MediaFormat f3824Hl;

        /* renamed from: Hm */
        public final Surface f3825Hm;

        /* renamed from: Hn */
        public final MediaCrypto f3826Hn;

        /* renamed from: Ho */
        public final boolean f3827Ho;

        /* renamed from: dU */
        public final C1468v f3828dU;

        /* renamed from: jF */
        public final int f3829jF;

        /* renamed from: a */
        public static a m4607a(C1206i c1206i, MediaFormat mediaFormat, C1468v c1468v, MediaCrypto mediaCrypto) {
            return new a(c1206i, mediaFormat, c1468v, null, mediaCrypto, 0, false);
        }

        /* renamed from: a */
        public static a m4608a(C1206i c1206i, MediaFormat mediaFormat, C1468v c1468v, Surface surface, MediaCrypto mediaCrypto) {
            return new a(c1206i, mediaFormat, c1468v, surface, mediaCrypto, 0, false);
        }

        private a(C1206i c1206i, MediaFormat mediaFormat, C1468v c1468v, Surface surface, MediaCrypto mediaCrypto, int i2, boolean z) {
            this.f3823Hk = c1206i;
            this.f3824Hl = mediaFormat;
            this.f3828dU = c1468v;
            this.f3825Hm = surface;
            this.f3826Hn = mediaCrypto;
            this.f3829jF = i2;
            this.f3827Ho = z;
        }
    }
}
