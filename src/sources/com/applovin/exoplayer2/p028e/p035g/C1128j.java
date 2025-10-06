package com.applovin.exoplayer2.p028e.p035g;

import com.applovin.exoplayer2.p028e.InterfaceC1143i;
import com.applovin.exoplayer2.p063l.C1417y;
import java.io.IOException;

/* renamed from: com.applovin.exoplayer2.e.g.j */
/* loaded from: classes.dex */
final class C1128j {

    /* renamed from: AO */
    private static final int[] f3189AO = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, 1635148593, 1752589105, 1751479857, 1635135537, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, 1903435808, 1297305174, 1684175153, 1769172332, 1885955686};

    /* renamed from: L */
    public static boolean m4206L(InterfaceC1143i interfaceC1143i) throws IOException {
        return m4207a(interfaceC1143i, true, false);
    }

    /* renamed from: e */
    public static boolean m4208e(InterfaceC1143i interfaceC1143i, boolean z) throws IOException {
        return m4207a(interfaceC1143i, false, z);
    }

    /* renamed from: a */
    private static boolean m4207a(InterfaceC1143i interfaceC1143i, boolean z, boolean z2) throws IOException {
        boolean z3;
        boolean z4;
        int i2;
        long mo3927if = interfaceC1143i.mo3927if();
        long j2 = 4096;
        long j3 = -1;
        int i3 = (mo3927if > (-1L) ? 1 : (mo3927if == (-1L) ? 0 : -1));
        if (i3 != 0 && mo3927if <= 4096) {
            j2 = mo3927if;
        }
        int i4 = (int) j2;
        C1417y c1417y = new C1417y(64);
        boolean z5 = false;
        int i5 = 0;
        boolean z6 = false;
        while (i5 < i4) {
            c1417y.m6069U(8);
            if (!interfaceC1143i.mo3947b(c1417y.m6079hO(), z5 ? 1 : 0, 8, true)) {
                break;
            }
            long m6105pv = c1417y.m6105pv();
            int m6107px = c1417y.m6107px();
            if (m6105pv == 1) {
                interfaceC1143i.mo3951c(c1417y.m6079hO(), 8, 8);
                c1417y.m6074fA(16);
                m6105pv = c1417y.m6109pz();
                i2 = 16;
            } else {
                if (m6105pv == 0) {
                    long mo3927if2 = interfaceC1143i.mo3927if();
                    if (mo3927if2 != j3) {
                        m6105pv = (mo3927if2 - interfaceC1143i.mo3925id()) + 8;
                    }
                }
                i2 = 8;
            }
            long j4 = i2;
            if (m6105pv < j4) {
                return z5;
            }
            i5 += i2;
            if (m6107px == 1836019574) {
                i4 += (int) m6105pv;
                if (i3 != 0 && i4 > mo3927if) {
                    i4 = (int) mo3927if;
                }
                j3 = -1;
            } else {
                if (m6107px == 1836019558 || m6107px == 1836475768) {
                    z3 = true;
                    z4 = true;
                    break;
                }
                int i6 = i3;
                if ((i5 + m6105pv) - j4 >= i4) {
                    break;
                }
                int i7 = (int) (m6105pv - j4);
                i5 += i7;
                if (m6107px == 1718909296) {
                    if (i7 < 8) {
                        return false;
                    }
                    c1417y.m6069U(i7);
                    interfaceC1143i.mo3951c(c1417y.m6079hO(), 0, i7);
                    int i8 = i7 / 4;
                    int i9 = 0;
                    while (true) {
                        if (i9 >= i8) {
                            break;
                        }
                        if (i9 == 1) {
                            c1417y.m6078fz(4);
                        } else if (m4209k(c1417y.m6107px(), z2)) {
                            z6 = true;
                            break;
                        }
                        i9++;
                    }
                    if (!z6) {
                        return false;
                    }
                } else if (i7 != 0) {
                    interfaceC1143i.mo3950bI(i7);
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

    /* renamed from: k */
    private static boolean m4209k(int i2, boolean z) {
        if ((i2 >>> 8) == 3368816) {
            return true;
        }
        if (i2 == 1751476579 && z) {
            return true;
        }
        for (int i3 : f3189AO) {
            if (i3 == i2) {
                return true;
            }
        }
        return false;
    }
}
