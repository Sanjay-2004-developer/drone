package com.applovin.exoplayer2.f;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import com.applovin.exoplayer2.f.m;
import com.applovin.exoplayer2.v;
import java.io.IOException;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public interface g {

    public interface b {
        public static final b Hp = new m.b();

        g b(a aVar) throws IOException;
    }

    public interface c {
        void a(g gVar, long j2, long j3);
    }

    int a(MediaCodec.BufferInfo bufferInfo);

    void a(int i2, int i3, int i4, long j2, int i5);

    void a(int i2, int i3, com.applovin.exoplayer2.c.c cVar, long j2, int i4);

    void a(c cVar, Handler handler);

    void b(Surface surface);

    ByteBuffer cH(int i2);

    ByteBuffer cI(int i2);

    void cJ(int i2);

    void dI();

    void i(int i2, long j2);

    boolean jC();

    int jD();

    MediaFormat jE();

    void l(int i2, boolean z);

    void release();

    void u(Bundle bundle);

    public static final class a {
        public final i Hk;
        public final MediaFormat Hl;
        public final Surface Hm;
        public final MediaCrypto Hn;
        public final boolean Ho;
        public final v dU;
        public final int jF;

        public static a a(i iVar, MediaFormat mediaFormat, v vVar, MediaCrypto mediaCrypto) {
            return new a(iVar, mediaFormat, vVar, null, mediaCrypto, 0, false);
        }

        public static a a(i iVar, MediaFormat mediaFormat, v vVar, Surface surface, MediaCrypto mediaCrypto) {
            return new a(iVar, mediaFormat, vVar, surface, mediaCrypto, 0, false);
        }

        private a(i iVar, MediaFormat mediaFormat, v vVar, Surface surface, MediaCrypto mediaCrypto, int i2, boolean z) {
            this.Hk = iVar;
            this.Hl = mediaFormat;
            this.dU = vVar;
            this.Hm = surface;
            this.Hn = mediaCrypto;
            this.jF = i2;
            this.Ho = z;
        }
    }
}
