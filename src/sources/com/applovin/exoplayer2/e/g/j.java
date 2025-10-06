package com.applovin.exoplayer2.e.g;

import com.applovin.exoplayer2.l.y;
import java.io.IOException;

/* loaded from: classes.dex */
final class j {
    private static final int[] AO = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, 1635148593, 1752589105, 1751479857, 1635135537, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, 1903435808, 1297305174, 1684175153, 1769172332, 1885955686};

    public static boolean L(com.applovin.exoplayer2.e.i iVar) throws IOException {
        return a(iVar, true, false);
    }

    public static boolean e(com.applovin.exoplayer2.e.i iVar, boolean z) throws IOException {
        return a(iVar, false, z);
    }

    private static boolean a(com.applovin.exoplayer2.e.i iVar, boolean z, boolean z2) throws IOException {
        boolean z3;
        boolean z4;
        int i2;
        long mo123if = iVar.mo123if();
        long j2 = 4096;
        long j3 = -1;
        int i3 = (mo123if > (-1L) ? 1 : (mo123if == (-1L) ? 0 : -1));
        if (i3 != 0 && mo123if <= 4096) {
            j2 = mo123if;
        }
        int i4 = (int) j2;
        y yVar = new y(64);
        boolean z5 = false;
        int i5 = 0;
        boolean z6 = false;
        while (i5 < i4) {
            yVar.U(8);
            if (!iVar.b(yVar.hO(), z5 ? 1 : 0, 8, true)) {
                break;
            }
            long pv = yVar.pv();
            int px = yVar.px();
            if (pv == 1) {
                iVar.c(yVar.hO(), 8, 8);
                yVar.fA(16);
                pv = yVar.pz();
                i2 = 16;
            } else {
                if (pv == 0) {
                    long mo123if2 = iVar.mo123if();
                    if (mo123if2 != j3) {
                        pv = (mo123if2 - iVar.id()) + 8;
                    }
                }
                i2 = 8;
            }
            long j4 = i2;
            if (pv < j4) {
                return z5;
            }
            i5 += i2;
            if (px == 1836019574) {
                i4 += (int) pv;
                if (i3 != 0 && i4 > mo123if) {
                    i4 = (int) mo123if;
                }
                j3 = -1;
            } else {
                if (px == 1836019558 || px == 1836475768) {
                    z3 = true;
                    z4 = true;
                    break;
                }
                int i6 = i3;
                if ((i5 + pv) - j4 >= i4) {
                    break;
                }
                int i7 = (int) (pv - j4);
                i5 += i7;
                if (px == 1718909296) {
                    if (i7 < 8) {
                        return false;
                    }
                    yVar.U(i7);
                    iVar.c(yVar.hO(), 0, i7);
                    int i8 = i7 / 4;
                    int i9 = 0;
                    while (true) {
                        if (i9 >= i8) {
                            break;
                        }
                        if (i9 == 1) {
                            yVar.fz(4);
                        } else if (k(yVar.px(), z2)) {
                            z6 = true;
                            break;
                        }
                        i9++;
                    }
                    if (!z6) {
                        return false;
                    }
                } else if (i7 != 0) {
                    iVar.bI(i7);
                }
                i3 = i6;
                j3 = -1;
                z5 = false;
            }
        }
        z3 = true;
        z4 = false;
        if (z6 && z == z4) {
            return z3;
        }
        return false;
    }

    private static boolean k(int i2, boolean z) {
        if ((i2 >>> 8) == 3368816) {
            return true;
        }
        if (i2 == 1751476579 && z) {
            return true;
        }
        for (int i3 : AO) {
            if (i3 == i2) {
                return true;
            }
        }
        return false;
    }
}
