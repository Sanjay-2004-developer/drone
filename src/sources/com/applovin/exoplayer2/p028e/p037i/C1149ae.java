package com.applovin.exoplayer2.p028e.p037i;

import com.applovin.exoplayer2.p063l.C1417y;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import org.objectweb.asm.Opcodes;

/* renamed from: com.applovin.exoplayer2.e.i.ae */
/* loaded from: classes.dex */
public final class C1149ae {
    /* renamed from: a */
    public static boolean m4314a(byte[] bArr, int i2, int i3, int i4) {
        int i5 = 0;
        for (int i6 = -4; i6 <= 4; i6++) {
            int i7 = (i6 * Opcodes.NEWARRAY) + i4;
            if (i7 < i2 || i7 >= i3 || bArr[i7] != 71) {
                i5 = 0;
            } else {
                i5++;
                if (i5 == 5) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: i */
    public static int m4316i(byte[] bArr, int i2, int i3) {
        while (i2 < i3 && bArr[i2] != 71) {
            i2++;
        }
        return i2;
    }

    /* renamed from: f */
    public static long m4315f(C1417y c1417y, int i2, int i3) {
        c1417y.m6077fx(i2);
        if (c1417y.m6093pj() < 5) {
            return C7963C.TIME_UNSET;
        }
        int m6107px = c1417y.m6107px();
        if ((8388608 & m6107px) != 0 || ((2096896 & m6107px) >> 8) != i3) {
            return C7963C.TIME_UNSET;
        }
        if (((m6107px & 32) != 0) && c1417y.m6098po() >= 7 && c1417y.m6093pj() >= 7) {
            if ((c1417y.m6098po() & 16) == 16) {
                byte[] bArr = new byte[6];
                c1417y.m6110r(bArr, 0, 6);
                return m4313E(bArr);
            }
        }
        return C7963C.TIME_UNSET;
    }

    /* renamed from: E */
    private static long m4313E(byte[] bArr) {
        return ((bArr[0] & 255) << 25) | ((bArr[1] & 255) << 17) | ((bArr[2] & 255) << 9) | ((bArr[3] & 255) << 1) | ((255 & bArr[4]) >> 7);
    }
}
