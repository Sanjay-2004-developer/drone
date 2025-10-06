package com.applovin.exoplayer2.e.g;

import android.util.Pair;
import com.applovin.exoplayer2.common.a.s;
import com.applovin.exoplayer2.common.base.Function;
import com.applovin.exoplayer2.e.g.a;
import com.applovin.exoplayer2.e.r;
import com.applovin.exoplayer2.g.a;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.l.q;
import com.applovin.exoplayer2.l.u;
import com.applovin.exoplayer2.l.y;
import com.applovin.exoplayer2.v;
import com.cooingdv.rcufo.libs.verticalseekbar.VerticalSeekBar;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.objectweb.asm.Opcodes;

/* loaded from: classes.dex */
final class b {
    private static final byte[] zp = ai.bk("OpusHead");

    /* renamed from: com.applovin.exoplayer2.e.g.b$b, reason: collision with other inner class name */
    private interface InterfaceC0035b {
        int iI();

        int iJ();

        int iK();
    }

    private static int ck(int i2) {
        if (i2 == 1936684398) {
            return 1;
        }
        if (i2 == 1986618469) {
            return 2;
        }
        if (i2 == 1952807028 || i2 == 1935832172 || i2 == 1937072756 || i2 == 1668047728) {
            return 3;
        }
        return i2 == 1835365473 ? 5 : -1;
    }

    public static List<n> a(a.C0034a c0034a, r rVar, long j2, com.applovin.exoplayer2.d.e eVar, boolean z, boolean z2, Function<k, k> function) throws com.applovin.exoplayer2.ai {
        k apply;
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < c0034a.zn.size(); i2++) {
            a.C0034a c0034a2 = c0034a.zn.get(i2);
            if (c0034a2.bs == 1953653099 && (apply = function.apply(a(c0034a2, (a.b) com.applovin.exoplayer2.l.a.checkNotNull(c0034a.ci(1836476516)), j2, eVar, z, z2))) != null) {
                arrayList.add(a(apply, (a.C0034a) com.applovin.exoplayer2.l.a.checkNotNull(((a.C0034a) com.applovin.exoplayer2.l.a.checkNotNull(((a.C0034a) com.applovin.exoplayer2.l.a.checkNotNull(c0034a2.cj(1835297121))).cj(1835626086))).cj(1937007212)), rVar));
            }
        }
        return arrayList;
    }

    public static Pair<com.applovin.exoplayer2.g.a, com.applovin.exoplayer2.g.a> b(a.b bVar) {
        y yVar = bVar.zo;
        yVar.fx(8);
        com.applovin.exoplayer2.g.a aVar = null;
        com.applovin.exoplayer2.g.a aVar2 = null;
        while (yVar.pj() >= 8) {
            int il = yVar.il();
            int px = yVar.px();
            int px2 = yVar.px();
            if (px2 == 1835365473) {
                yVar.fx(il);
                aVar = g(yVar, il + px);
            } else if (px2 == 1936553057) {
                yVar.fx(il);
                aVar2 = i(yVar, il + px);
            }
            yVar.fx(il + px);
        }
        return Pair.create(aVar, aVar2);
    }

    public static com.applovin.exoplayer2.g.a b(a.C0034a c0034a) {
        a.b ci = c0034a.ci(1751411826);
        a.b ci2 = c0034a.ci(1801812339);
        a.b ci3 = c0034a.ci(1768715124);
        if (ci == null || ci2 == null || ci3 == null || s(ci.zo) != 1835299937) {
            return null;
        }
        y yVar = ci2.zo;
        yVar.fx(12);
        int px = yVar.px();
        String[] strArr = new String[px];
        for (int i2 = 0; i2 < px; i2++) {
            int px2 = yVar.px();
            yVar.fz(4);
            strArr[i2] = yVar.fB(px2 - 8);
        }
        y yVar2 = ci3.zo;
        yVar2.fx(8);
        ArrayList arrayList = new ArrayList();
        while (yVar2.pj() > 8) {
            int il = yVar2.il();
            int px3 = yVar2.px();
            int px4 = yVar2.px() - 1;
            if (px4 >= 0 && px4 < px) {
                com.applovin.exoplayer2.g.f.a a2 = com.applovin.exoplayer2.e.g.f.a(yVar2, il + px3, strArr[px4]);
                if (a2 != null) {
                    arrayList.add(a2);
                }
            } else {
                q.h("AtomParsers", "Skipped metadata with unknown key index: " + px4);
            }
            yVar2.fx(il + px3);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new com.applovin.exoplayer2.g.a(arrayList);
    }

    public static void p(y yVar) {
        int il = yVar.il();
        yVar.fz(4);
        if (yVar.px() != 1751411826) {
            il += 4;
        }
        yVar.fx(il);
    }

    private static k a(a.C0034a c0034a, a.b bVar, long j2, com.applovin.exoplayer2.d.e eVar, boolean z, boolean z2) throws com.applovin.exoplayer2.ai {
        a.b bVar2;
        long j3;
        long[] jArr;
        long[] jArr2;
        a.C0034a cj;
        Pair<long[], long[]> c2;
        a.C0034a c0034a2 = (a.C0034a) com.applovin.exoplayer2.l.a.checkNotNull(c0034a.cj(1835297121));
        int ck = ck(s(((a.b) com.applovin.exoplayer2.l.a.checkNotNull(c0034a2.ci(1751411826))).zo));
        if (ck == -1) {
            return null;
        }
        f r2 = r(((a.b) com.applovin.exoplayer2.l.a.checkNotNull(c0034a.ci(1953196132))).zo);
        long j4 = C.TIME_UNSET;
        if (j2 == C.TIME_UNSET) {
            bVar2 = bVar;
            j3 = r2.zE;
        } else {
            bVar2 = bVar;
            j3 = j2;
        }
        long q2 = q(bVar2.zo);
        if (j3 != C.TIME_UNSET) {
            j4 = ai.e(j3, 1000000L, q2);
        }
        long j5 = j4;
        a.C0034a c0034a3 = (a.C0034a) com.applovin.exoplayer2.l.a.checkNotNull(((a.C0034a) com.applovin.exoplayer2.l.a.checkNotNull(c0034a2.cj(1835626086))).cj(1937007212));
        Pair<Long, String> t = t(((a.b) com.applovin.exoplayer2.l.a.checkNotNull(c0034a2.ci(1835296868))).zo);
        c a2 = a(((a.b) com.applovin.exoplayer2.l.a.checkNotNull(c0034a3.ci(1937011556))).zo, r2.zD, r2.dG, (String) t.second, eVar, z2);
        if (z || (cj = c0034a.cj(1701082227)) == null || (c2 = c(cj)) == null) {
            jArr = null;
            jArr2 = null;
        } else {
            long[] jArr3 = (long[]) c2.first;
            jArr2 = (long[]) c2.second;
            jArr = jArr3;
        }
        if (a2.dU == null) {
            return null;
        }
        return new k(r2.zD, ck, ((Long) t.first).longValue(), q2, j5, a2.dU, a2.zy, a2.zx, a2.wo, jArr, jArr2);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x043e  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0443  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x044a  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0450  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0456  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0466  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0459  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0452  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x044d  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0446  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x03b5  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x03d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static com.applovin.exoplayer2.e.g.n a(com.applovin.exoplayer2.e.g.k r38, com.applovin.exoplayer2.e.g.a.C0034a r39, com.applovin.exoplayer2.e.r r40) throws com.applovin.exoplayer2.ai {
        /*
            Method dump skipped, instructions count: 1318
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.e.g.b.a(com.applovin.exoplayer2.e.g.k, com.applovin.exoplayer2.e.g.a$a, com.applovin.exoplayer2.e.r):com.applovin.exoplayer2.e.g.n");
    }

    private static com.applovin.exoplayer2.g.a g(y yVar, int i2) {
        yVar.fz(8);
        p(yVar);
        while (yVar.il() < i2) {
            int il = yVar.il();
            int px = yVar.px();
            if (yVar.px() == 1768715124) {
                yVar.fx(il);
                return h(yVar, il + px);
            }
            yVar.fx(il + px);
        }
        return null;
    }

    private static com.applovin.exoplayer2.g.a h(y yVar, int i2) {
        yVar.fz(8);
        ArrayList arrayList = new ArrayList();
        while (yVar.il() < i2) {
            a.InterfaceC0040a z = com.applovin.exoplayer2.e.g.f.z(yVar);
            if (z != null) {
                arrayList.add(z);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new com.applovin.exoplayer2.g.a(arrayList);
    }

    private static com.applovin.exoplayer2.g.a i(y yVar, int i2) {
        yVar.fz(12);
        while (yVar.il() < i2) {
            int il = yVar.il();
            int px = yVar.px();
            if (yVar.px() == 1935766900) {
                if (px < 14) {
                    return null;
                }
                yVar.fz(5);
                int po = yVar.po();
                if (po != 12 && po != 13) {
                    return null;
                }
                float f2 = po == 12 ? 240.0f : 120.0f;
                yVar.fz(1);
                return new com.applovin.exoplayer2.g.a(new com.applovin.exoplayer2.g.f.d(f2, yVar.po()));
            }
            yVar.fx(il + px);
        }
        return null;
    }

    private static long q(y yVar) {
        yVar.fx(8);
        yVar.fz(com.applovin.exoplayer2.e.g.a.cf(yVar.px()) != 0 ? 16 : 8);
        return yVar.pv();
    }

    private static f r(y yVar) {
        boolean z;
        yVar.fx(8);
        int cf = com.applovin.exoplayer2.e.g.a.cf(yVar.px());
        yVar.fz(cf == 0 ? 8 : 16);
        int px = yVar.px();
        yVar.fz(4);
        int il = yVar.il();
        int i2 = cf == 0 ? 4 : 8;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            if (i4 >= i2) {
                z = true;
                break;
            }
            if (yVar.hO()[il + i4] != -1) {
                z = false;
                break;
            }
            i4++;
        }
        long j2 = C.TIME_UNSET;
        if (z) {
            yVar.fz(i2);
        } else {
            long pv = cf == 0 ? yVar.pv() : yVar.pF();
            if (pv != 0) {
                j2 = pv;
            }
        }
        yVar.fz(16);
        int px2 = yVar.px();
        int px3 = yVar.px();
        yVar.fz(4);
        int px4 = yVar.px();
        int px5 = yVar.px();
        if (px2 == 0 && px3 == 65536 && px4 == -65536 && px5 == 0) {
            i3 = 90;
        } else if (px2 == 0 && px3 == -65536 && px4 == 65536 && px5 == 0) {
            i3 = VerticalSeekBar.ROTATION_ANGLE_CW_270;
        } else if (px2 == -65536 && px3 == 0 && px4 == 0 && px5 == -65536) {
            i3 = Opcodes.GETFIELD;
        }
        return new f(px, j2, i3);
    }

    private static int s(y yVar) {
        yVar.fx(16);
        return yVar.px();
    }

    private static Pair<Long, String> t(y yVar) {
        yVar.fx(8);
        int cf = com.applovin.exoplayer2.e.g.a.cf(yVar.px());
        yVar.fz(cf == 0 ? 8 : 16);
        long pv = yVar.pv();
        yVar.fz(cf == 0 ? 4 : 8);
        int pp = yVar.pp();
        return Pair.create(Long.valueOf(pv), "" + ((char) (((pp >> 10) & 31) + 96)) + ((char) (((pp >> 5) & 31) + 96)) + ((char) ((pp & 31) + 96)));
    }

    private static c a(y yVar, int i2, int i3, String str, com.applovin.exoplayer2.d.e eVar, boolean z) throws com.applovin.exoplayer2.ai {
        int i4;
        yVar.fx(12);
        int px = yVar.px();
        c cVar = new c(px);
        for (int i5 = 0; i5 < px; i5++) {
            int il = yVar.il();
            int px2 = yVar.px();
            com.applovin.exoplayer2.e.k.a(px2 > 0, "childAtomSize must be positive");
            int px3 = yVar.px();
            if (px3 == 1635148593 || px3 == 1635148595 || px3 == 1701733238 || px3 == 1831958048 || px3 == 1836070006 || px3 == 1752589105 || px3 == 1751479857 || px3 == 1932670515 || px3 == 1211250227 || px3 == 1987063864 || px3 == 1987063865 || px3 == 1635135537 || px3 == 1685479798 || px3 == 1685479729 || px3 == 1685481573 || px3 == 1685481521) {
                i4 = il;
                a(yVar, px3, i4, px2, i2, i3, eVar, cVar, i5);
            } else if (px3 == 1836069985 || px3 == 1701733217 || px3 == 1633889587 || px3 == 1700998451 || px3 == 1633889588 || px3 == 1685353315 || px3 == 1685353317 || px3 == 1685353320 || px3 == 1685353324 || px3 == 1685353336 || px3 == 1935764850 || px3 == 1935767394 || px3 == 1819304813 || px3 == 1936684916 || px3 == 1953984371 || px3 == 778924082 || px3 == 778924083 || px3 == 1835557169 || px3 == 1835560241 || px3 == 1634492771 || px3 == 1634492791 || px3 == 1970037111 || px3 == 1332770163 || px3 == 1716281667) {
                i4 = il;
                a(yVar, px3, il, px2, i2, str, z, eVar, cVar, i5);
            } else {
                if (px3 == 1414810956 || px3 == 1954034535 || px3 == 2004251764 || px3 == 1937010800 || px3 == 1664495672) {
                    a(yVar, px3, il, px2, i2, str, cVar);
                } else if (px3 == 1835365492) {
                    a(yVar, px3, il, i2, cVar);
                } else if (px3 == 1667329389) {
                    cVar.dU = new v.a().D(i2).m(MimeTypes.APPLICATION_CAMERA_MOTION).bT();
                }
                i4 = il;
            }
            yVar.fx(i4 + px2);
        }
        return cVar;
    }

    private static void a(y yVar, int i2, int i3, int i4, int i5, String str, c cVar) {
        yVar.fx(i3 + 8 + 8);
        String str2 = MimeTypes.APPLICATION_TTML;
        s sVar = null;
        long j2 = Long.MAX_VALUE;
        if (i2 != 1414810956) {
            if (i2 == 1954034535) {
                int i6 = (i4 - 8) - 8;
                byte[] bArr = new byte[i6];
                yVar.r(bArr, 0, i6);
                sVar = s.u(bArr);
                str2 = MimeTypes.APPLICATION_TX3G;
            } else if (i2 == 2004251764) {
                str2 = MimeTypes.APPLICATION_MP4VTT;
            } else if (i2 == 1937010800) {
                j2 = 0;
            } else if (i2 == 1664495672) {
                cVar.zy = 1;
                str2 = MimeTypes.APPLICATION_MP4CEA608;
            } else {
                throw new IllegalStateException();
            }
        }
        cVar.dU = new v.a().D(i5).m(str2).j(str).p(j2).c(sVar).bT();
    }

    private static void a(y yVar, int i2, int i3, int i4, int i5, int i6, com.applovin.exoplayer2.d.e eVar, c cVar, int i7) throws com.applovin.exoplayer2.ai {
        com.applovin.exoplayer2.d.e eVar2;
        String str;
        y yVar2 = yVar;
        int i8 = i3;
        int i9 = i4;
        com.applovin.exoplayer2.d.e eVar3 = eVar;
        yVar2.fx(i8 + 8 + 8);
        yVar2.fz(16);
        int pp = yVar.pp();
        int pp2 = yVar.pp();
        yVar2.fz(50);
        int il = yVar.il();
        int i10 = i2;
        if (i10 == 1701733238) {
            Pair<Integer, l> c2 = c(yVar2, i8, i9);
            if (c2 != null) {
                i10 = ((Integer) c2.first).intValue();
                eVar3 = eVar3 == null ? null : eVar3.B(((l) c2.second).tc);
                cVar.zx[i7] = (l) c2.second;
            }
            yVar2.fx(il);
        }
        String str2 = MimeTypes.VIDEO_H263;
        String str3 = i10 == 1831958048 ? MimeTypes.VIDEO_MPEG : i10 == 1211250227 ? MimeTypes.VIDEO_H263 : null;
        float f2 = 1.0f;
        int i11 = -1;
        String str4 = null;
        List<byte[]> list = null;
        byte[] bArr = null;
        com.applovin.exoplayer2.m.b bVar = null;
        boolean z = false;
        while (true) {
            if (il - i8 >= i9) {
                eVar2 = eVar3;
                break;
            }
            yVar2.fx(il);
            int il2 = yVar.il();
            String str5 = str2;
            int px = yVar.px();
            if (px == 0) {
                eVar2 = eVar3;
                if (yVar.il() - i8 == i9) {
                    break;
                }
            } else {
                eVar2 = eVar3;
            }
            com.applovin.exoplayer2.e.k.a(px > 0, "childAtomSize must be positive");
            int px2 = yVar.px();
            if (px2 == 1635148611) {
                com.applovin.exoplayer2.e.k.a(str3 == null, (String) null);
                yVar2.fx(il2 + 8);
                com.applovin.exoplayer2.m.a as = com.applovin.exoplayer2.m.a.as(yVar);
                list = as.dB;
                cVar.wo = as.wo;
                if (!z) {
                    f2 = as.acy;
                }
                str4 = as.dw;
                str = MimeTypes.VIDEO_H264;
            } else if (px2 == 1752589123) {
                com.applovin.exoplayer2.e.k.a(str3 == null, (String) null);
                yVar2.fx(il2 + 8);
                com.applovin.exoplayer2.m.f av = com.applovin.exoplayer2.m.f.av(yVar);
                list = av.dB;
                cVar.wo = av.wo;
                str4 = av.dw;
                str = MimeTypes.VIDEO_H265;
            } else {
                if (px2 == 1685480259 || px2 == 1685485123) {
                    com.applovin.exoplayer2.m.c au = com.applovin.exoplayer2.m.c.au(yVar);
                    if (au != null) {
                        str4 = au.dw;
                        str3 = "video/dolby-vision";
                    }
                } else if (px2 == 1987076931) {
                    com.applovin.exoplayer2.e.k.a(str3 == null, (String) null);
                    str = i10 == 1987063864 ? MimeTypes.VIDEO_VP8 : MimeTypes.VIDEO_VP9;
                } else if (px2 == 1635135811) {
                    com.applovin.exoplayer2.e.k.a(str3 == null, (String) null);
                    str3 = "video/av01";
                } else if (px2 == 1681012275) {
                    com.applovin.exoplayer2.e.k.a(str3 == null, (String) null);
                    str3 = str5;
                } else if (px2 == 1702061171) {
                    com.applovin.exoplayer2.e.k.a(str3 == null, (String) null);
                    Pair<String, byte[]> k2 = k(yVar2, il2);
                    String str6 = (String) k2.first;
                    byte[] bArr2 = (byte[]) k2.second;
                    if (bArr2 != null) {
                        list = s.u(bArr2);
                    }
                    str3 = str6;
                } else if (px2 == 1885434736) {
                    f2 = j(yVar2, il2);
                    z = true;
                } else if (px2 == 1937126244) {
                    bArr = e(yVar2, il2, px);
                } else if (px2 == 1936995172) {
                    int po = yVar.po();
                    yVar2.fz(3);
                    if (po == 0) {
                        int po2 = yVar.po();
                        if (po2 == 0) {
                            i11 = 0;
                        } else if (po2 == 1) {
                            i11 = 1;
                        } else if (po2 == 2) {
                            i11 = 2;
                        } else if (po2 == 3) {
                            i11 = 3;
                        }
                    }
                } else if (px2 == 1668246642) {
                    int px3 = yVar.px();
                    boolean z2 = px3 == 1852009592;
                    if (z2 || px3 == 1852009571) {
                        int pp3 = yVar.pp();
                        int pp4 = yVar.pp();
                        yVar2.fz(2);
                        bVar = new com.applovin.exoplayer2.m.b(com.applovin.exoplayer2.m.b.fN(pp3), z2 && (yVar.po() & 128) != 0 ? 1 : 2, com.applovin.exoplayer2.m.b.fO(pp4), null);
                    } else {
                        q.h("AtomParsers", "Unsupported color type: " + com.applovin.exoplayer2.e.g.a.ch(px3));
                    }
                }
                il += px;
                yVar2 = yVar;
                i8 = i3;
                i9 = i4;
                str2 = str5;
                eVar3 = eVar2;
            }
            str3 = str;
            il += px;
            yVar2 = yVar;
            i8 = i3;
            i9 = i4;
            str2 = str5;
            eVar3 = eVar2;
        }
        if (str3 == null) {
            return;
        }
        cVar.dU = new v.a().D(i5).m(str3).k(str4).J(pp).K(pp2).e(f2).L(i6).a(bArr).M(i11).c(list).a(eVar2).a(bVar).bT();
    }

    private static void a(y yVar, int i2, int i3, int i4, c cVar) {
        yVar.fx(i3 + 8 + 8);
        if (i2 == 1835365492) {
            yVar.pI();
            String pI = yVar.pI();
            if (pI != null) {
                cVar.dU = new v.a().D(i4).m(pI).bT();
            }
        }
    }

    private static Pair<long[], long[]> c(a.C0034a c0034a) {
        a.b ci = c0034a.ci(1701606260);
        if (ci == null) {
            return null;
        }
        y yVar = ci.zo;
        yVar.fx(8);
        int cf = com.applovin.exoplayer2.e.g.a.cf(yVar.px());
        int pD = yVar.pD();
        long[] jArr = new long[pD];
        long[] jArr2 = new long[pD];
        for (int i2 = 0; i2 < pD; i2++) {
            jArr[i2] = cf == 1 ? yVar.pF() : yVar.pv();
            jArr2[i2] = cf == 1 ? yVar.pz() : yVar.px();
            if (yVar.pr() != 1) {
                throw new IllegalArgumentException("Unsupported media rate.");
            }
            yVar.fz(2);
        }
        return Pair.create(jArr, jArr2);
    }

    private static float j(y yVar, int i2) {
        yVar.fx(i2 + 8);
        return yVar.pD() / yVar.pD();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0153  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void a(com.applovin.exoplayer2.l.y r20, int r21, int r22, int r23, int r24, java.lang.String r25, boolean r26, com.applovin.exoplayer2.d.e r27, com.applovin.exoplayer2.e.g.b.c r28, int r29) throws com.applovin.exoplayer2.ai {
        /*
            Method dump skipped, instructions count: 769
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.e.g.b.a(com.applovin.exoplayer2.l.y, int, int, int, int, java.lang.String, boolean, com.applovin.exoplayer2.d.e, com.applovin.exoplayer2.e.g.b$c, int):void");
    }

    private static int b(y yVar, int i2, int i3) throws com.applovin.exoplayer2.ai {
        int il = yVar.il();
        while (il - i2 < i3) {
            yVar.fx(il);
            int px = yVar.px();
            com.applovin.exoplayer2.e.k.a(px > 0, "childAtomSize must be positive");
            if (yVar.px() == 1702061171) {
                return il;
            }
            il += px;
        }
        return -1;
    }

    private static Pair<String, byte[]> k(y yVar, int i2) {
        yVar.fx(i2 + 8 + 4);
        yVar.fz(1);
        u(yVar);
        yVar.fz(2);
        int po = yVar.po();
        if ((po & 128) != 0) {
            yVar.fz(2);
        }
        if ((po & 64) != 0) {
            yVar.fz(yVar.pp());
        }
        if ((po & 32) != 0) {
            yVar.fz(2);
        }
        yVar.fz(1);
        u(yVar);
        String fv = u.fv(yVar.po());
        if (MimeTypes.AUDIO_MPEG.equals(fv) || MimeTypes.AUDIO_DTS.equals(fv) || MimeTypes.AUDIO_DTS_HD.equals(fv)) {
            return Pair.create(fv, null);
        }
        yVar.fz(12);
        yVar.fz(1);
        int u = u(yVar);
        byte[] bArr = new byte[u];
        yVar.r(bArr, 0, u);
        return Pair.create(fv, bArr);
    }

    private static Pair<Integer, l> c(y yVar, int i2, int i3) throws com.applovin.exoplayer2.ai {
        Pair<Integer, l> d2;
        int il = yVar.il();
        while (il - i2 < i3) {
            yVar.fx(il);
            int px = yVar.px();
            com.applovin.exoplayer2.e.k.a(px > 0, "childAtomSize must be positive");
            if (yVar.px() == 1936289382 && (d2 = d(yVar, il, px)) != null) {
                return d2;
            }
            il += px;
        }
        return null;
    }

    static Pair<Integer, l> d(y yVar, int i2, int i3) throws com.applovin.exoplayer2.ai {
        int i4 = i2 + 8;
        String str = null;
        Integer num = null;
        int i5 = -1;
        int i6 = 0;
        while (i4 - i2 < i3) {
            yVar.fx(i4);
            int px = yVar.px();
            int px2 = yVar.px();
            if (px2 == 1718775137) {
                num = Integer.valueOf(yVar.px());
            } else if (px2 == 1935894637) {
                yVar.fz(4);
                str = yVar.fB(4);
            } else if (px2 == 1935894633) {
                i5 = i4;
                i6 = px;
            }
            i4 += px;
        }
        if (!C.CENC_TYPE_cenc.equals(str) && !C.CENC_TYPE_cbc1.equals(str) && !C.CENC_TYPE_cens.equals(str) && !C.CENC_TYPE_cbcs.equals(str)) {
            return null;
        }
        com.applovin.exoplayer2.e.k.a(num != null, "frma atom is mandatory");
        com.applovin.exoplayer2.e.k.a(i5 != -1, "schi atom is mandatory");
        l a2 = a(yVar, i5, i6, str);
        com.applovin.exoplayer2.e.k.a(a2 != null, "tenc atom is mandatory");
        return Pair.create(num, (l) ai.R(a2));
    }

    private static l a(y yVar, int i2, int i3, String str) {
        int i4;
        int i5;
        int i6 = i2 + 8;
        while (true) {
            byte[] bArr = null;
            if (i6 - i2 >= i3) {
                return null;
            }
            yVar.fx(i6);
            int px = yVar.px();
            if (yVar.px() == 1952804451) {
                int cf = com.applovin.exoplayer2.e.g.a.cf(yVar.px());
                yVar.fz(1);
                if (cf == 0) {
                    yVar.fz(1);
                    i5 = 0;
                    i4 = 0;
                } else {
                    int po = yVar.po();
                    i4 = po & 15;
                    i5 = (po & PsExtractor.VIDEO_STREAM_MASK) >> 4;
                }
                boolean z = yVar.po() == 1;
                int po2 = yVar.po();
                byte[] bArr2 = new byte[16];
                yVar.r(bArr2, 0, 16);
                if (z && po2 == 0) {
                    int po3 = yVar.po();
                    bArr = new byte[po3];
                    yVar.r(bArr, 0, po3);
                }
                return new l(z, str, po2, bArr2, i5, i4, bArr);
            }
            i6 += px;
        }
    }

    private static byte[] e(y yVar, int i2, int i3) {
        int i4 = i2 + 8;
        while (i4 - i2 < i3) {
            yVar.fx(i4);
            int px = yVar.px();
            if (yVar.px() == 1886547818) {
                return Arrays.copyOfRange(yVar.hO(), i4, px + i4);
            }
            i4 += px;
        }
        return null;
    }

    private static int u(y yVar) {
        int po = yVar.po();
        int i2 = po & 127;
        while ((po & 128) == 128) {
            po = yVar.po();
            i2 = (i2 << 7) | (po & 127);
        }
        return i2;
    }

    private static boolean a(long[] jArr, long j2, long j3, long j4) {
        int length = jArr.length - 1;
        return jArr[0] <= j3 && j3 < jArr[ai.k(4, 0, length)] && jArr[ai.k(jArr.length - 4, 0, length)] < j4 && j4 <= j2;
    }

    private static final class a {
        public int Y;
        public final int fR;
        public int zq;
        public long zr;
        private final boolean zs;
        private final y zt;
        private final y zu;
        private int zv;
        private int zw;

        public a(y yVar, y yVar2, boolean z) throws com.applovin.exoplayer2.ai {
            this.zu = yVar;
            this.zt = yVar2;
            this.zs = z;
            yVar2.fx(12);
            this.fR = yVar2.pD();
            yVar.fx(12);
            this.zw = yVar.pD();
            com.applovin.exoplayer2.e.k.a(yVar.px() == 1, "first_chunk must be 1");
            this.Y = -1;
        }

        public boolean iH() {
            long pv;
            int i2 = this.Y + 1;
            this.Y = i2;
            if (i2 == this.fR) {
                return false;
            }
            if (this.zs) {
                pv = this.zt.pF();
            } else {
                pv = this.zt.pv();
            }
            this.zr = pv;
            if (this.Y == this.zv) {
                this.zq = this.zu.pD();
                this.zu.fz(4);
                int i3 = this.zw - 1;
                this.zw = i3;
                this.zv = i3 > 0 ? this.zu.pD() - 1 : -1;
            }
            return true;
        }
    }

    private static final class f {
        private final int dG;
        private final int zD;
        private final long zE;

        public f(int i2, long j2, int i3) {
            this.zD = i2;
            this.zE = j2;
            this.dG = i3;
        }
    }

    private static final class c {
        public v dU;
        public int wo;
        public final l[] zx;
        public int zy = 0;

        public c(int i2) {
            this.zx = new l[i2];
        }
    }

    static final class d implements InterfaceC0035b {
        private final int jA;
        private final y zo;
        private final int zz;

        public d(a.b bVar, v vVar) {
            y yVar = bVar.zo;
            this.zo = yVar;
            yVar.fx(12);
            int pD = yVar.pD();
            if (MimeTypes.AUDIO_RAW.equals(vVar.dz)) {
                int P = ai.P(vVar.dN, vVar.dL);
                if (pD == 0 || pD % P != 0) {
                    q.h("AtomParsers", "Audio sample size mismatch. stsd sample size: " + P + ", stsz sample size: " + pD);
                    pD = P;
                }
            }
            this.zz = pD == 0 ? -1 : pD;
            this.jA = yVar.pD();
        }

        @Override // com.applovin.exoplayer2.e.g.b.InterfaceC0035b
        public int iI() {
            return this.jA;
        }

        @Override // com.applovin.exoplayer2.e.g.b.InterfaceC0035b
        public int iJ() {
            return this.zz;
        }

        @Override // com.applovin.exoplayer2.e.g.b.InterfaceC0035b
        public int iK() {
            int i2 = this.zz;
            return i2 == -1 ? this.zo.pD() : i2;
        }
    }

    static final class e implements InterfaceC0035b {
        private final int jA;
        private final int zA;
        private int zB;
        private int zC;
        private final y zo;

        @Override // com.applovin.exoplayer2.e.g.b.InterfaceC0035b
        public int iJ() {
            return -1;
        }

        public e(a.b bVar) {
            y yVar = bVar.zo;
            this.zo = yVar;
            yVar.fx(12);
            this.zA = yVar.pD() & 255;
            this.jA = yVar.pD();
        }

        @Override // com.applovin.exoplayer2.e.g.b.InterfaceC0035b
        public int iI() {
            return this.jA;
        }

        @Override // com.applovin.exoplayer2.e.g.b.InterfaceC0035b
        public int iK() {
            int i2 = this.zA;
            if (i2 == 8) {
                return this.zo.po();
            }
            if (i2 == 16) {
                return this.zo.pp();
            }
            int i3 = this.zB;
            this.zB = i3 + 1;
            if (i3 % 2 == 0) {
                int po = this.zo.po();
                this.zC = po;
                return (po & PsExtractor.VIDEO_STREAM_MASK) >> 4;
            }
            return this.zC & 15;
        }
    }
}
