package com.applovin.exoplayer2.p023b;

import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.applovin.exoplayer2.b.s */
/* loaded from: classes.dex */
public class C0928s {
    /* renamed from: i */
    public static int m3153i(byte[] bArr) {
        return bArr[9] & 255;
    }

    /* renamed from: j */
    public static List<byte[]> m3154j(byte[] bArr) {
        long m3152Z = m3152Z(m3155k(bArr));
        long m3152Z2 = m3152Z(3840L);
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(bArr);
        arrayList.add(m3151Y(m3152Z));
        arrayList.add(m3151Y(m3152Z2));
        return arrayList;
    }

    /* renamed from: k */
    private static int m3155k(byte[] bArr) {
        return (bArr[10] & 255) | ((bArr[11] & 255) << 8);
    }

    /* renamed from: Y */
    private static byte[] m3151Y(long j2) {
        return ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(j2).array();
    }

    /* renamed from: Z */
    private static long m3152Z(long j2) {
        return (j2 * C7963C.NANOS_PER_SECOND) / 48000;
    }
}
