package com.applovin.exoplayer2.e.i;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import org.objectweb.asm.Opcodes;

/* loaded from: classes.dex */
public final class ae {
    public static boolean a(byte[] bArr, int i2, int i3, int i4) {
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

    public static int i(byte[] bArr, int i2, int i3) {
        while (i2 < i3 && bArr[i2] != 71) {
            i2++;
        }
        return i2;
    }

    public static long f(com.applovin.exoplayer2.l.y yVar, int i2, int i3) {
        yVar.fx(i2);
        if (yVar.pj() < 5) {
            return C.TIME_UNSET;
        }
        int px = yVar.px();
        if ((8388608 & px) != 0 || ((2096896 & px) >> 8) != i3) {
            return C.TIME_UNSET;
        }
        if (((px & 32) != 0) && yVar.po() >= 7 && yVar.pj() >= 7) {
            if ((yVar.po() & 16) == 16) {
                byte[] bArr = new byte[6];
                yVar.r(bArr, 0, 6);
                return E(bArr);
            }
        }
        return C.TIME_UNSET;
    }

    private static long E(byte[] bArr) {
        return ((bArr[0] & 255) << 25) | ((bArr[1] & 255) << 17) | ((bArr[2] & 255) << 9) | ((bArr[3] & 255) << 1) | ((255 & bArr[4]) >> 7);
    }
}
