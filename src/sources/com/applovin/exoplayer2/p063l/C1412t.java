package com.applovin.exoplayer2.p063l;

import android.media.MediaFormat;
import com.applovin.exoplayer2.p064m.C1430b;
import java.nio.ByteBuffer;
import java.util.List;

/* renamed from: com.applovin.exoplayer2.l.t */
/* loaded from: classes.dex */
public final class C1412t {
    /* renamed from: a */
    public static void m6012a(MediaFormat mediaFormat, List<byte[]> list) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            mediaFormat.setByteBuffer("csd-" + i2, ByteBuffer.wrap(list.get(i2)));
        }
    }

    /* renamed from: a */
    public static void m6010a(MediaFormat mediaFormat, String str, int i2) {
        if (i2 != -1) {
            mediaFormat.setInteger(str, i2);
        }
    }

    /* renamed from: a */
    public static void m6009a(MediaFormat mediaFormat, String str, float f2) {
        if (f2 != -1.0f) {
            mediaFormat.setFloat(str, f2);
        }
    }

    /* renamed from: a */
    public static void m6011a(MediaFormat mediaFormat, String str, byte[] bArr) {
        if (bArr != null) {
            mediaFormat.setByteBuffer(str, ByteBuffer.wrap(bArr));
        }
    }

    /* renamed from: a */
    public static void m6008a(MediaFormat mediaFormat, C1430b c1430b) {
        if (c1430b != null) {
            m6010a(mediaFormat, "color-transfer", c1430b.f5131yk);
            m6010a(mediaFormat, "color-standard", c1430b.f5130yj);
            m6010a(mediaFormat, "color-range", c1430b.f5132yl);
            m6011a(mediaFormat, "hdr-static-info", c1430b.adl);
        }
    }
}
