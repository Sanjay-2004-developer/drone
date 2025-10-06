package com.applovin.exoplayer2.e;

import com.applovin.exoplayer2.ai;
import java.io.IOException;

/* loaded from: classes.dex */
public final class m {

    public static final class a {
        public long uy;
    }

    public static boolean a(com.applovin.exoplayer2.l.y yVar, p pVar, int i2, a aVar) {
        int il = yVar.il();
        long pv = yVar.pv();
        long j2 = pv >>> 16;
        if (j2 != i2) {
            return false;
        }
        return a((int) (15 & (pv >> 4)), pVar) && b((int) ((pv >> 1) & 7), pVar) && !(((pv & 1) > 1L ? 1 : ((pv & 1) == 1L ? 0 : -1)) == 0) && a(yVar, pVar, ((j2 & 1) > 1L ? 1 : ((j2 & 1) == 1L ? 0 : -1)) == 0, aVar) && a(yVar, pVar, (int) ((pv >> 12) & 15)) && b(yVar, pVar, (int) ((pv >> 8) & 15)) && b(yVar, il);
    }

    public static boolean a(i iVar, p pVar, int i2, a aVar) throws IOException {
        long id = iVar.id();
        byte[] bArr = new byte[2];
        iVar.c(bArr, 0, 2);
        if ((((bArr[0] & 255) << 8) | (bArr[1] & 255)) != i2) {
            iVar.ic();
            iVar.bI((int) (id - iVar.ie()));
            return false;
        }
        com.applovin.exoplayer2.l.y yVar = new com.applovin.exoplayer2.l.y(16);
        System.arraycopy(bArr, 0, yVar.hO(), 0, 2);
        yVar.fA(k.a(iVar, yVar.hO(), 2, 14));
        iVar.ic();
        iVar.bI((int) (id - iVar.ie()));
        return a(yVar, pVar, i2, aVar);
    }

    public static long a(i iVar, p pVar) throws IOException {
        iVar.ic();
        iVar.bI(1);
        byte[] bArr = new byte[1];
        iVar.c(bArr, 0, 1);
        boolean z = (bArr[0] & 1) == 1;
        iVar.bI(2);
        int i2 = z ? 7 : 6;
        com.applovin.exoplayer2.l.y yVar = new com.applovin.exoplayer2.l.y(i2);
        yVar.fA(k.a(iVar, yVar.hO(), 0, i2));
        iVar.ic();
        a aVar = new a();
        if (!a(yVar, pVar, z, aVar)) {
            throw ai.c(null, null);
        }
        return aVar.uy;
    }

    public static int a(com.applovin.exoplayer2.l.y yVar, int i2) {
        switch (i2) {
            case 1:
                return 192;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i2 - 2);
            case 6:
                return yVar.po() + 1;
            case 7:
                return yVar.pp() + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return 256 << (i2 - 8);
            default:
                return -1;
        }
    }

    private static boolean a(int i2, p pVar) {
        return i2 <= 7 ? i2 == pVar.mI - 1 : i2 <= 10 && pVar.mI == 2;
    }

    private static boolean b(int i2, p pVar) {
        return i2 == 0 || i2 == pVar.uH;
    }

    private static boolean a(com.applovin.exoplayer2.l.y yVar, p pVar, boolean z, a aVar) {
        try {
            long pK = yVar.pK();
            if (!z) {
                pK *= pVar.uC;
            }
            aVar.uy = pK;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    private static boolean a(com.applovin.exoplayer2.l.y yVar, p pVar, int i2) {
        int a2 = a(yVar, i2);
        return a2 != -1 && a2 <= pVar.uC;
    }

    private static boolean b(com.applovin.exoplayer2.l.y yVar, p pVar, int i2) {
        int i3 = pVar.dM;
        if (i2 == 0) {
            return true;
        }
        if (i2 <= 11) {
            return i2 == pVar.uF;
        }
        if (i2 == 12) {
            return yVar.po() * 1000 == i3;
        }
        if (i2 > 14) {
            return false;
        }
        int pp = yVar.pp();
        if (i2 == 14) {
            pp *= 10;
        }
        return pp == i3;
    }

    private static boolean b(com.applovin.exoplayer2.l.y yVar, int i2) {
        return yVar.po() == com.applovin.exoplayer2.l.ai.c(yVar.hO(), i2, yVar.il() - 1, 0);
    }
}
