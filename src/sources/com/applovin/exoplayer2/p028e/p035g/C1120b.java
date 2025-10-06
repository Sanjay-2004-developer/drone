package com.applovin.exoplayer2.p028e.p035g;

import android.util.Pair;
import com.applovin.exoplayer2.C0891ai;
import com.applovin.exoplayer2.C1468v;
import com.applovin.exoplayer2.common.base.Function;
import com.applovin.exoplayer2.common.p025a.AbstractC0992s;
import com.applovin.exoplayer2.p027d.C1068e;
import com.applovin.exoplayer2.p028e.C1181k;
import com.applovin.exoplayer2.p028e.C1188r;
import com.applovin.exoplayer2.p028e.p035g.AbstractC1119a;
import com.applovin.exoplayer2.p040g.C1212a;
import com.applovin.exoplayer2.p040g.p046f.C1241a;
import com.applovin.exoplayer2.p040g.p046f.C1244d;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1409q;
import com.applovin.exoplayer2.p063l.C1413u;
import com.applovin.exoplayer2.p063l.C1417y;
import com.applovin.exoplayer2.p064m.C1420a;
import com.applovin.exoplayer2.p064m.C1430b;
import com.applovin.exoplayer2.p064m.C1431c;
import com.applovin.exoplayer2.p064m.C1434f;
import com.cooingdv.rcufo.libs.verticalseekbar.VerticalSeekBar;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p382ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.objectweb.asm.Opcodes;

/* renamed from: com.applovin.exoplayer2.e.g.b */
/* loaded from: classes.dex */
final class C1120b {

    /* renamed from: zp */
    private static final byte[] f3062zp = C1392ai.m5887bk("OpusHead");

    /* renamed from: com.applovin.exoplayer2.e.g.b$b */
    private interface b {
        /* renamed from: iI */
        int mo4099iI();

        /* renamed from: iJ */
        int mo4100iJ();

        /* renamed from: iK */
        int mo4101iK();
    }

    /* renamed from: ck */
    private static int m4084ck(int i2) {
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

    /* renamed from: a */
    public static List<C1132n> m4073a(AbstractC1119a.a aVar, C1188r c1188r, long j2, C1068e c1068e, boolean z, boolean z2, Function<C1129k, C1129k> function) throws C0891ai {
        C1129k apply;
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < aVar.f3060zn.size(); i2++) {
            AbstractC1119a.a aVar2 = aVar.f3060zn.get(i2);
            if (aVar2.f3057bs == 1953653099 && (apply = function.apply(m4070a(aVar2, (AbstractC1119a.b) C1383a.checkNotNull(aVar.m4067ci(1836476516)), j2, c1068e, z, z2))) != null) {
                arrayList.add(m4072a(apply, (AbstractC1119a.a) C1383a.checkNotNull(((AbstractC1119a.a) C1383a.checkNotNull(((AbstractC1119a.a) C1383a.checkNotNull(aVar2.m4068cj(1835297121))).m4068cj(1835626086))).m4068cj(1937007212)), c1188r));
            }
        }
        return arrayList;
    }

    /* renamed from: b */
    public static Pair<C1212a, C1212a> m4080b(AbstractC1119a.b bVar) {
        C1417y c1417y = bVar.f3061zo;
        c1417y.m6077fx(8);
        C1212a c1212a = null;
        C1212a c1212a2 = null;
        while (c1417y.m6093pj() >= 8) {
            int m6080il = c1417y.m6080il();
            int m6107px = c1417y.m6107px();
            int m6107px2 = c1417y.m6107px();
            if (m6107px2 == 1835365473) {
                c1417y.m6077fx(m6080il);
                c1212a = m4087g(c1417y, m6080il + m6107px);
            } else if (m6107px2 == 1936553057) {
                c1417y.m6077fx(m6080il);
                c1212a2 = m4089i(c1417y, m6080il + m6107px);
            }
            c1417y.m6077fx(m6080il + m6107px);
        }
        return Pair.create(c1212a, c1212a2);
    }

    /* renamed from: b */
    public static C1212a m4081b(AbstractC1119a.a aVar) {
        AbstractC1119a.b m4067ci = aVar.m4067ci(1751411826);
        AbstractC1119a.b m4067ci2 = aVar.m4067ci(1801812339);
        AbstractC1119a.b m4067ci3 = aVar.m4067ci(1768715124);
        if (m4067ci == null || m4067ci2 == null || m4067ci3 == null || m4095s(m4067ci.f3061zo) != 1835299937) {
            return null;
        }
        C1417y c1417y = m4067ci2.f3061zo;
        c1417y.m6077fx(12);
        int m6107px = c1417y.m6107px();
        String[] strArr = new String[m6107px];
        for (int i2 = 0; i2 < m6107px; i2++) {
            int m6107px2 = c1417y.m6107px();
            c1417y.m6078fz(4);
            strArr[i2] = c1417y.m6075fB(m6107px2 - 8);
        }
        C1417y c1417y2 = m4067ci3.f3061zo;
        c1417y2.m6077fx(8);
        ArrayList arrayList = new ArrayList();
        while (c1417y2.m6093pj() > 8) {
            int m6080il = c1417y2.m6080il();
            int m6107px3 = c1417y2.m6107px();
            int m6107px4 = c1417y2.m6107px() - 1;
            if (m6107px4 >= 0 && m6107px4 < m6107px) {
                C1241a m4161a = C1124f.m4161a(c1417y2, m6080il + m6107px3, strArr[m6107px4]);
                if (m4161a != null) {
                    arrayList.add(m4161a);
                }
            } else {
                C1409q.m6001h("AtomParsers", "Skipped metadata with unknown key index: " + m6107px4);
            }
            c1417y2.m6077fx(m6080il + m6107px3);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new C1212a(arrayList);
    }

    /* renamed from: p */
    public static void m4092p(C1417y c1417y) {
        int m6080il = c1417y.m6080il();
        c1417y.m6078fz(4);
        if (c1417y.m6107px() != 1751411826) {
            m6080il += 4;
        }
        c1417y.m6077fx(m6080il);
    }

    /* renamed from: a */
    private static C1129k m4070a(AbstractC1119a.a aVar, AbstractC1119a.b bVar, long j2, C1068e c1068e, boolean z, boolean z2) throws C0891ai {
        AbstractC1119a.b bVar2;
        long j3;
        long[] jArr;
        long[] jArr2;
        AbstractC1119a.a m4068cj;
        Pair<long[], long[]> m4082c;
        AbstractC1119a.a aVar2 = (AbstractC1119a.a) C1383a.checkNotNull(aVar.m4068cj(1835297121));
        int m4084ck = m4084ck(m4095s(((AbstractC1119a.b) C1383a.checkNotNull(aVar2.m4067ci(1751411826))).f3061zo));
        if (m4084ck == -1) {
            return null;
        }
        f m4094r = m4094r(((AbstractC1119a.b) C1383a.checkNotNull(aVar.m4067ci(1953196132))).f3061zo);
        long j4 = C7963C.TIME_UNSET;
        if (j2 == C7963C.TIME_UNSET) {
            bVar2 = bVar;
            j3 = m4094r.f3086zE;
        } else {
            bVar2 = bVar;
            j3 = j2;
        }
        long m4093q = m4093q(bVar2.f3061zo);
        if (j3 != C7963C.TIME_UNSET) {
            j4 = C1392ai.m5898e(j3, 1000000L, m4093q);
        }
        long j5 = j4;
        AbstractC1119a.a aVar3 = (AbstractC1119a.a) C1383a.checkNotNull(((AbstractC1119a.a) C1383a.checkNotNull(aVar2.m4068cj(1835626086))).m4068cj(1937007212));
        Pair<Long, String> m4096t = m4096t(((AbstractC1119a.b) C1383a.checkNotNull(aVar2.m4067ci(1835296868))).f3061zo);
        c m4069a = m4069a(((AbstractC1119a.b) C1383a.checkNotNull(aVar3.m4067ci(1937011556))).f3061zo, m4094r.f3085zD, m4094r.f3084dG, (String) m4096t.second, c1068e, z2);
        if (z || (m4068cj = aVar.m4068cj(1701082227)) == null || (m4082c = m4082c(m4068cj)) == null) {
            jArr = null;
            jArr2 = null;
        } else {
            long[] jArr3 = (long[]) m4082c.first;
            jArr2 = (long[]) m4082c.second;
            jArr = jArr3;
        }
        if (m4069a.f3072dU == null) {
            return null;
        }
        return new C1129k(m4094r.f3085zD, m4084ck, ((Long) m4096t.first).longValue(), m4093q, j5, m4069a.f3072dU, m4069a.f3075zy, m4069a.f3074zx, m4069a.f3073wo, jArr, jArr2);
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
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static com.applovin.exoplayer2.p028e.p035g.C1132n m4072a(com.applovin.exoplayer2.p028e.p035g.C1129k r38, com.applovin.exoplayer2.p028e.p035g.AbstractC1119a.a r39, com.applovin.exoplayer2.p028e.C1188r r40) throws com.applovin.exoplayer2.C0891ai {
        /*
            Method dump skipped, instructions count: 1318
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.p028e.p035g.C1120b.m4072a(com.applovin.exoplayer2.e.g.k, com.applovin.exoplayer2.e.g.a$a, com.applovin.exoplayer2.e.r):com.applovin.exoplayer2.e.g.n");
    }

    /* renamed from: g */
    private static C1212a m4087g(C1417y c1417y, int i2) {
        c1417y.m6078fz(8);
        m4092p(c1417y);
        while (c1417y.m6080il() < i2) {
            int m6080il = c1417y.m6080il();
            int m6107px = c1417y.m6107px();
            if (c1417y.m6107px() == 1768715124) {
                c1417y.m6077fx(m6080il);
                return m4088h(c1417y, m6080il + m6107px);
            }
            c1417y.m6077fx(m6080il + m6107px);
        }
        return null;
    }

    /* renamed from: h */
    private static C1212a m4088h(C1417y c1417y, int i2) {
        c1417y.m6078fz(8);
        ArrayList arrayList = new ArrayList();
        while (c1417y.m6080il() < i2) {
            C1212a.a m4167z = C1124f.m4167z(c1417y);
            if (m4167z != null) {
                arrayList.add(m4167z);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new C1212a(arrayList);
    }

    /* renamed from: i */
    private static C1212a m4089i(C1417y c1417y, int i2) {
        c1417y.m6078fz(12);
        while (c1417y.m6080il() < i2) {
            int m6080il = c1417y.m6080il();
            int m6107px = c1417y.m6107px();
            if (c1417y.m6107px() == 1935766900) {
                if (m6107px < 14) {
                    return null;
                }
                c1417y.m6078fz(5);
                int m6098po = c1417y.m6098po();
                if (m6098po != 12 && m6098po != 13) {
                    return null;
                }
                float f2 = m6098po == 12 ? 240.0f : 120.0f;
                c1417y.m6078fz(1);
                return new C1212a(new C1244d(f2, c1417y.m6098po()));
            }
            c1417y.m6077fx(m6080il + m6107px);
        }
        return null;
    }

    /* renamed from: q */
    private static long m4093q(C1417y c1417y) {
        c1417y.m6077fx(8);
        c1417y.m6078fz(AbstractC1119a.m4062cf(c1417y.m6107px()) != 0 ? 16 : 8);
        return c1417y.m6105pv();
    }

    /* renamed from: r */
    private static f m4094r(C1417y c1417y) {
        boolean z;
        c1417y.m6077fx(8);
        int m4062cf = AbstractC1119a.m4062cf(c1417y.m6107px());
        c1417y.m6078fz(m4062cf == 0 ? 8 : 16);
        int m6107px = c1417y.m6107px();
        c1417y.m6078fz(4);
        int m6080il = c1417y.m6080il();
        int i2 = m4062cf == 0 ? 4 : 8;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            if (i4 >= i2) {
                z = true;
                break;
            }
            if (c1417y.m6079hO()[m6080il + i4] != -1) {
                z = false;
                break;
            }
            i4++;
        }
        long j2 = C7963C.TIME_UNSET;
        if (z) {
            c1417y.m6078fz(i2);
        } else {
            long m6105pv = m4062cf == 0 ? c1417y.m6105pv() : c1417y.m6087pF();
            if (m6105pv != 0) {
                j2 = m6105pv;
            }
        }
        c1417y.m6078fz(16);
        int m6107px2 = c1417y.m6107px();
        int m6107px3 = c1417y.m6107px();
        c1417y.m6078fz(4);
        int m6107px4 = c1417y.m6107px();
        int m6107px5 = c1417y.m6107px();
        if (m6107px2 == 0 && m6107px3 == 65536 && m6107px4 == -65536 && m6107px5 == 0) {
            i3 = 90;
        } else if (m6107px2 == 0 && m6107px3 == -65536 && m6107px4 == 65536 && m6107px5 == 0) {
            i3 = VerticalSeekBar.ROTATION_ANGLE_CW_270;
        } else if (m6107px2 == -65536 && m6107px3 == 0 && m6107px4 == 0 && m6107px5 == -65536) {
            i3 = Opcodes.GETFIELD;
        }
        return new f(m6107px, j2, i3);
    }

    /* renamed from: s */
    private static int m4095s(C1417y c1417y) {
        c1417y.m6077fx(16);
        return c1417y.m6107px();
    }

    /* renamed from: t */
    private static Pair<Long, String> m4096t(C1417y c1417y) {
        c1417y.m6077fx(8);
        int m4062cf = AbstractC1119a.m4062cf(c1417y.m6107px());
        c1417y.m6078fz(m4062cf == 0 ? 8 : 16);
        long m6105pv = c1417y.m6105pv();
        c1417y.m6078fz(m4062cf == 0 ? 4 : 8);
        int m6099pp = c1417y.m6099pp();
        return Pair.create(Long.valueOf(m6105pv), "" + ((char) (((m6099pp >> 10) & 31) + 96)) + ((char) (((m6099pp >> 5) & 31) + 96)) + ((char) ((m6099pp & 31) + 96)));
    }

    /* renamed from: a */
    private static c m4069a(C1417y c1417y, int i2, int i3, String str, C1068e c1068e, boolean z) throws C0891ai {
        int i4;
        c1417y.m6077fx(12);
        int m6107px = c1417y.m6107px();
        c cVar = new c(m6107px);
        for (int i5 = 0; i5 < m6107px; i5++) {
            int m6080il = c1417y.m6080il();
            int m6107px2 = c1417y.m6107px();
            C1181k.m4468a(m6107px2 > 0, "childAtomSize must be positive");
            int m6107px3 = c1417y.m6107px();
            if (m6107px3 == 1635148593 || m6107px3 == 1635148595 || m6107px3 == 1701733238 || m6107px3 == 1831958048 || m6107px3 == 1836070006 || m6107px3 == 1752589105 || m6107px3 == 1751479857 || m6107px3 == 1932670515 || m6107px3 == 1211250227 || m6107px3 == 1987063864 || m6107px3 == 1987063865 || m6107px3 == 1635135537 || m6107px3 == 1685479798 || m6107px3 == 1685479729 || m6107px3 == 1685481573 || m6107px3 == 1685481521) {
                i4 = m6080il;
                m4074a(c1417y, m6107px3, i4, m6107px2, i2, i3, c1068e, cVar, i5);
            } else if (m6107px3 == 1836069985 || m6107px3 == 1701733217 || m6107px3 == 1633889587 || m6107px3 == 1700998451 || m6107px3 == 1633889588 || m6107px3 == 1685353315 || m6107px3 == 1685353317 || m6107px3 == 1685353320 || m6107px3 == 1685353324 || m6107px3 == 1685353336 || m6107px3 == 1935764850 || m6107px3 == 1935767394 || m6107px3 == 1819304813 || m6107px3 == 1936684916 || m6107px3 == 1953984371 || m6107px3 == 778924082 || m6107px3 == 778924083 || m6107px3 == 1835557169 || m6107px3 == 1835560241 || m6107px3 == 1634492771 || m6107px3 == 1634492791 || m6107px3 == 1970037111 || m6107px3 == 1332770163 || m6107px3 == 1716281667) {
                i4 = m6080il;
                m4076a(c1417y, m6107px3, m6080il, m6107px2, i2, str, z, c1068e, cVar, i5);
            } else {
                if (m6107px3 == 1414810956 || m6107px3 == 1954034535 || m6107px3 == 2004251764 || m6107px3 == 1937010800 || m6107px3 == 1664495672) {
                    m4075a(c1417y, m6107px3, m6080il, m6107px2, i2, str, cVar);
                } else if (m6107px3 == 1835365492) {
                    m4077a(c1417y, m6107px3, m6080il, i2, cVar);
                } else if (m6107px3 == 1667329389) {
                    cVar.f3072dU = new C1468v.a().m6681D(i2).m6711m(MimeTypes.APPLICATION_CAMERA_MOTION).m6702bT();
                }
                i4 = m6080il;
            }
            c1417y.m6077fx(i4 + m6107px2);
        }
        return cVar;
    }

    /* renamed from: a */
    private static void m4075a(C1417y c1417y, int i2, int i3, int i4, int i5, String str, c cVar) {
        c1417y.m6077fx(i3 + 8 + 8);
        String str2 = MimeTypes.APPLICATION_TTML;
        AbstractC0992s abstractC0992s = null;
        long j2 = Long.MAX_VALUE;
        if (i2 != 1414810956) {
            if (i2 == 1954034535) {
                int i6 = (i4 - 8) - 8;
                byte[] bArr = new byte[i6];
                c1417y.m6110r(bArr, 0, i6);
                abstractC0992s = AbstractC0992s.m3517u(bArr);
                str2 = MimeTypes.APPLICATION_TX3G;
            } else if (i2 == 2004251764) {
                str2 = MimeTypes.APPLICATION_MP4VTT;
            } else if (i2 == 1937010800) {
                j2 = 0;
            } else if (i2 == 1664495672) {
                cVar.f3075zy = 1;
                str2 = MimeTypes.APPLICATION_MP4CEA608;
            } else {
                throw new IllegalStateException();
            }
        }
        cVar.f3072dU = new C1468v.a().m6681D(i5).m6711m(str2).m6708j(str).m6712p(j2).m6703c(abstractC0992s).m6702bT();
    }

    /* renamed from: a */
    private static void m4074a(C1417y c1417y, int i2, int i3, int i4, int i5, int i6, C1068e c1068e, c cVar, int i7) throws C0891ai {
        C1068e c1068e2;
        String str;
        C1417y c1417y2 = c1417y;
        int i8 = i3;
        int i9 = i4;
        C1068e c1068e3 = c1068e;
        c1417y2.m6077fx(i8 + 8 + 8);
        c1417y2.m6078fz(16);
        int m6099pp = c1417y.m6099pp();
        int m6099pp2 = c1417y.m6099pp();
        c1417y2.m6078fz(50);
        int m6080il = c1417y.m6080il();
        int i10 = i2;
        if (i10 == 1701733238) {
            Pair<Integer, C1130l> m4083c = m4083c(c1417y2, i8, i9);
            if (m4083c != null) {
                i10 = ((Integer) m4083c.first).intValue();
                c1068e3 = c1068e3 == null ? null : c1068e3.m3734B(((C1130l) m4083c.second).f3204tc);
                cVar.f3074zx[i7] = (C1130l) m4083c.second;
            }
            c1417y2.m6077fx(m6080il);
        }
        String str2 = MimeTypes.VIDEO_H263;
        String str3 = i10 == 1831958048 ? MimeTypes.VIDEO_MPEG : i10 == 1211250227 ? MimeTypes.VIDEO_H263 : null;
        float f2 = 1.0f;
        int i11 = -1;
        String str4 = null;
        List<byte[]> list = null;
        byte[] bArr = null;
        C1430b c1430b = null;
        boolean z = false;
        while (true) {
            if (m6080il - i8 >= i9) {
                c1068e2 = c1068e3;
                break;
            }
            c1417y2.m6077fx(m6080il);
            int m6080il2 = c1417y.m6080il();
            String str5 = str2;
            int m6107px = c1417y.m6107px();
            if (m6107px == 0) {
                c1068e2 = c1068e3;
                if (c1417y.m6080il() - i8 == i9) {
                    break;
                }
            } else {
                c1068e2 = c1068e3;
            }
            C1181k.m4468a(m6107px > 0, "childAtomSize must be positive");
            int m6107px2 = c1417y.m6107px();
            if (m6107px2 == 1635148611) {
                C1181k.m4468a(str3 == null, (String) null);
                c1417y2.m6077fx(m6080il2 + 8);
                C1420a m6130as = C1420a.m6130as(c1417y);
                list = m6130as.f5119dB;
                cVar.f3073wo = m6130as.f5122wo;
                if (!z) {
                    f2 = m6130as.acy;
                }
                str4 = m6130as.f5121dw;
                str = MimeTypes.VIDEO_H264;
            } else if (m6107px2 == 1752589123) {
                C1181k.m4468a(str3 == null, (String) null);
                c1417y2.m6077fx(m6080il2 + 8);
                C1434f m6187av = C1434f.m6187av(c1417y);
                list = m6187av.f5136dB;
                cVar.f3073wo = m6187av.f5138wo;
                str4 = m6187av.f5137dw;
                str = MimeTypes.VIDEO_H265;
            } else {
                if (m6107px2 == 1685480259 || m6107px2 == 1685485123) {
                    C1431c m6166au = C1431c.m6166au(c1417y);
                    if (m6166au != null) {
                        str4 = m6166au.f5133dw;
                        str3 = "video/dolby-vision";
                    }
                } else if (m6107px2 == 1987076931) {
                    C1181k.m4468a(str3 == null, (String) null);
                    str = i10 == 1987063864 ? MimeTypes.VIDEO_VP8 : MimeTypes.VIDEO_VP9;
                } else if (m6107px2 == 1635135811) {
                    C1181k.m4468a(str3 == null, (String) null);
                    str3 = "video/av01";
                } else if (m6107px2 == 1681012275) {
                    C1181k.m4468a(str3 == null, (String) null);
                    str3 = str5;
                } else if (m6107px2 == 1702061171) {
                    C1181k.m4468a(str3 == null, (String) null);
                    Pair<String, byte[]> m4091k = m4091k(c1417y2, m6080il2);
                    String str6 = (String) m4091k.first;
                    byte[] bArr2 = (byte[]) m4091k.second;
                    if (bArr2 != null) {
                        list = AbstractC0992s.m3517u(bArr2);
                    }
                    str3 = str6;
                } else if (m6107px2 == 1885434736) {
                    f2 = m4090j(c1417y2, m6080il2);
                    z = true;
                } else if (m6107px2 == 1937126244) {
                    bArr = m4086e(c1417y2, m6080il2, m6107px);
                } else if (m6107px2 == 1936995172) {
                    int m6098po = c1417y.m6098po();
                    c1417y2.m6078fz(3);
                    if (m6098po == 0) {
                        int m6098po2 = c1417y.m6098po();
                        if (m6098po2 == 0) {
                            i11 = 0;
                        } else if (m6098po2 == 1) {
                            i11 = 1;
                        } else if (m6098po2 == 2) {
                            i11 = 2;
                        } else if (m6098po2 == 3) {
                            i11 = 3;
                        }
                    }
                } else if (m6107px2 == 1668246642) {
                    int m6107px3 = c1417y.m6107px();
                    boolean z2 = m6107px3 == 1852009592;
                    if (z2 || m6107px3 == 1852009571) {
                        int m6099pp3 = c1417y.m6099pp();
                        int m6099pp4 = c1417y.m6099pp();
                        c1417y2.m6078fz(2);
                        c1430b = new C1430b(C1430b.m6163fN(m6099pp3), z2 && (c1417y.m6098po() & 128) != 0 ? 1 : 2, C1430b.m6164fO(m6099pp4), null);
                    } else {
                        C1409q.m6001h("AtomParsers", "Unsupported color type: " + AbstractC1119a.m4064ch(m6107px3));
                    }
                }
                m6080il += m6107px;
                c1417y2 = c1417y;
                i8 = i3;
                i9 = i4;
                str2 = str5;
                c1068e3 = c1068e2;
            }
            str3 = str;
            m6080il += m6107px;
            c1417y2 = c1417y;
            i8 = i3;
            i9 = i4;
            str2 = str5;
            c1068e3 = c1068e2;
        }
        if (str3 == null) {
            return;
        }
        cVar.f3072dU = new C1468v.a().m6681D(i5).m6711m(str3).m6709k(str4).m6687J(m6099pp).m6688K(m6099pp2).m6705e(f2).m6689L(i6).m6700a(bArr).m6690M(i11).m6703c(list).m6698a(c1068e2).m6699a(c1430b).m6702bT();
    }

    /* renamed from: a */
    private static void m4077a(C1417y c1417y, int i2, int i3, int i4, c cVar) {
        c1417y.m6077fx(i3 + 8 + 8);
        if (i2 == 1835365492) {
            c1417y.m6090pI();
            String m6090pI = c1417y.m6090pI();
            if (m6090pI != null) {
                cVar.f3072dU = new C1468v.a().m6681D(i4).m6711m(m6090pI).m6702bT();
            }
        }
    }

    /* renamed from: c */
    private static Pair<long[], long[]> m4082c(AbstractC1119a.a aVar) {
        AbstractC1119a.b m4067ci = aVar.m4067ci(1701606260);
        if (m4067ci == null) {
            return null;
        }
        C1417y c1417y = m4067ci.f3061zo;
        c1417y.m6077fx(8);
        int m4062cf = AbstractC1119a.m4062cf(c1417y.m6107px());
        int m6085pD = c1417y.m6085pD();
        long[] jArr = new long[m6085pD];
        long[] jArr2 = new long[m6085pD];
        for (int i2 = 0; i2 < m6085pD; i2++) {
            jArr[i2] = m4062cf == 1 ? c1417y.m6087pF() : c1417y.m6105pv();
            jArr2[i2] = m4062cf == 1 ? c1417y.m6109pz() : c1417y.m6107px();
            if (c1417y.m6101pr() != 1) {
                throw new IllegalArgumentException("Unsupported media rate.");
            }
            c1417y.m6078fz(2);
        }
        return Pair.create(jArr, jArr2);
    }

    /* renamed from: j */
    private static float m4090j(C1417y c1417y, int i2) {
        c1417y.m6077fx(i2 + 8);
        return c1417y.m6085pD() / c1417y.m6085pD();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0153  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void m4076a(com.applovin.exoplayer2.p063l.C1417y r20, int r21, int r22, int r23, int r24, java.lang.String r25, boolean r26, com.applovin.exoplayer2.p027d.C1068e r27, com.applovin.exoplayer2.p028e.p035g.C1120b.c r28, int r29) throws com.applovin.exoplayer2.C0891ai {
        /*
            Method dump skipped, instructions count: 769
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.p028e.p035g.C1120b.m4076a(com.applovin.exoplayer2.l.y, int, int, int, int, java.lang.String, boolean, com.applovin.exoplayer2.d.e, com.applovin.exoplayer2.e.g.b$c, int):void");
    }

    /* renamed from: b */
    private static int m4079b(C1417y c1417y, int i2, int i3) throws C0891ai {
        int m6080il = c1417y.m6080il();
        while (m6080il - i2 < i3) {
            c1417y.m6077fx(m6080il);
            int m6107px = c1417y.m6107px();
            C1181k.m4468a(m6107px > 0, "childAtomSize must be positive");
            if (c1417y.m6107px() == 1702061171) {
                return m6080il;
            }
            m6080il += m6107px;
        }
        return -1;
    }

    /* renamed from: k */
    private static Pair<String, byte[]> m4091k(C1417y c1417y, int i2) {
        c1417y.m6077fx(i2 + 8 + 4);
        c1417y.m6078fz(1);
        m4097u(c1417y);
        c1417y.m6078fz(2);
        int m6098po = c1417y.m6098po();
        if ((m6098po & 128) != 0) {
            c1417y.m6078fz(2);
        }
        if ((m6098po & 64) != 0) {
            c1417y.m6078fz(c1417y.m6099pp());
        }
        if ((m6098po & 32) != 0) {
            c1417y.m6078fz(2);
        }
        c1417y.m6078fz(1);
        m4097u(c1417y);
        String m6023fv = C1413u.m6023fv(c1417y.m6098po());
        if (MimeTypes.AUDIO_MPEG.equals(m6023fv) || MimeTypes.AUDIO_DTS.equals(m6023fv) || MimeTypes.AUDIO_DTS_HD.equals(m6023fv)) {
            return Pair.create(m6023fv, null);
        }
        c1417y.m6078fz(12);
        c1417y.m6078fz(1);
        int m4097u = m4097u(c1417y);
        byte[] bArr = new byte[m4097u];
        c1417y.m6110r(bArr, 0, m4097u);
        return Pair.create(m6023fv, bArr);
    }

    /* renamed from: c */
    private static Pair<Integer, C1130l> m4083c(C1417y c1417y, int i2, int i3) throws C0891ai {
        Pair<Integer, C1130l> m4085d;
        int m6080il = c1417y.m6080il();
        while (m6080il - i2 < i3) {
            c1417y.m6077fx(m6080il);
            int m6107px = c1417y.m6107px();
            C1181k.m4468a(m6107px > 0, "childAtomSize must be positive");
            if (c1417y.m6107px() == 1936289382 && (m4085d = m4085d(c1417y, m6080il, m6107px)) != null) {
                return m4085d;
            }
            m6080il += m6107px;
        }
        return null;
    }

    /* renamed from: d */
    static Pair<Integer, C1130l> m4085d(C1417y c1417y, int i2, int i3) throws C0891ai {
        int i4 = i2 + 8;
        String str = null;
        Integer num = null;
        int i5 = -1;
        int i6 = 0;
        while (i4 - i2 < i3) {
            c1417y.m6077fx(i4);
            int m6107px = c1417y.m6107px();
            int m6107px2 = c1417y.m6107px();
            if (m6107px2 == 1718775137) {
                num = Integer.valueOf(c1417y.m6107px());
            } else if (m6107px2 == 1935894637) {
                c1417y.m6078fz(4);
                str = c1417y.m6075fB(4);
            } else if (m6107px2 == 1935894633) {
                i5 = i4;
                i6 = m6107px;
            }
            i4 += m6107px;
        }
        if (!C7963C.CENC_TYPE_cenc.equals(str) && !C7963C.CENC_TYPE_cbc1.equals(str) && !C7963C.CENC_TYPE_cens.equals(str) && !C7963C.CENC_TYPE_cbcs.equals(str)) {
            return null;
        }
        C1181k.m4468a(num != null, "frma atom is mandatory");
        C1181k.m4468a(i5 != -1, "schi atom is mandatory");
        C1130l m4071a = m4071a(c1417y, i5, i6, str);
        C1181k.m4468a(m4071a != null, "tenc atom is mandatory");
        return Pair.create(num, (C1130l) C1392ai.m5848R(m4071a));
    }

    /* renamed from: a */
    private static C1130l m4071a(C1417y c1417y, int i2, int i3, String str) {
        int i4;
        int i5;
        int i6 = i2 + 8;
        while (true) {
            byte[] bArr = null;
            if (i6 - i2 >= i3) {
                return null;
            }
            c1417y.m6077fx(i6);
            int m6107px = c1417y.m6107px();
            if (c1417y.m6107px() == 1952804451) {
                int m4062cf = AbstractC1119a.m4062cf(c1417y.m6107px());
                c1417y.m6078fz(1);
                if (m4062cf == 0) {
                    c1417y.m6078fz(1);
                    i5 = 0;
                    i4 = 0;
                } else {
                    int m6098po = c1417y.m6098po();
                    i4 = m6098po & 15;
                    i5 = (m6098po & PsExtractor.VIDEO_STREAM_MASK) >> 4;
                }
                boolean z = c1417y.m6098po() == 1;
                int m6098po2 = c1417y.m6098po();
                byte[] bArr2 = new byte[16];
                c1417y.m6110r(bArr2, 0, 16);
                if (z && m6098po2 == 0) {
                    int m6098po3 = c1417y.m6098po();
                    bArr = new byte[m6098po3];
                    c1417y.m6110r(bArr, 0, m6098po3);
                }
                return new C1130l(z, str, m6098po2, bArr2, i5, i4, bArr);
            }
            i6 += m6107px;
        }
    }

    /* renamed from: e */
    private static byte[] m4086e(C1417y c1417y, int i2, int i3) {
        int i4 = i2 + 8;
        while (i4 - i2 < i3) {
            c1417y.m6077fx(i4);
            int m6107px = c1417y.m6107px();
            if (c1417y.m6107px() == 1886547818) {
                return Arrays.copyOfRange(c1417y.m6079hO(), i4, m6107px + i4);
            }
            i4 += m6107px;
        }
        return null;
    }

    /* renamed from: u */
    private static int m4097u(C1417y c1417y) {
        int m6098po = c1417y.m6098po();
        int i2 = m6098po & 127;
        while ((m6098po & 128) == 128) {
            m6098po = c1417y.m6098po();
            i2 = (i2 << 7) | (m6098po & 127);
        }
        return i2;
    }

    /* renamed from: a */
    private static boolean m4078a(long[] jArr, long j2, long j3, long j4) {
        int length = jArr.length - 1;
        return jArr[0] <= j3 && j3 < jArr[C1392ai.m5912k(4, 0, length)] && jArr[C1392ai.m5912k(jArr.length - 4, 0, length)] < j4 && j4 <= j2;
    }

    /* renamed from: com.applovin.exoplayer2.e.g.b$a */
    private static final class a {

        /* renamed from: Y */
        public int f3063Y;

        /* renamed from: fR */
        public final int f3064fR;

        /* renamed from: zq */
        public int f3065zq;

        /* renamed from: zr */
        public long f3066zr;

        /* renamed from: zs */
        private final boolean f3067zs;

        /* renamed from: zt */
        private final C1417y f3068zt;

        /* renamed from: zu */
        private final C1417y f3069zu;

        /* renamed from: zv */
        private int f3070zv;

        /* renamed from: zw */
        private int f3071zw;

        public a(C1417y c1417y, C1417y c1417y2, boolean z) throws C0891ai {
            this.f3069zu = c1417y;
            this.f3068zt = c1417y2;
            this.f3067zs = z;
            c1417y2.m6077fx(12);
            this.f3064fR = c1417y2.m6085pD();
            c1417y.m6077fx(12);
            this.f3071zw = c1417y.m6085pD();
            C1181k.m4468a(c1417y.m6107px() == 1, "first_chunk must be 1");
            this.f3063Y = -1;
        }

        /* renamed from: iH */
        public boolean m4098iH() {
            long m6105pv;
            int i2 = this.f3063Y + 1;
            this.f3063Y = i2;
            if (i2 == this.f3064fR) {
                return false;
            }
            if (this.f3067zs) {
                m6105pv = this.f3068zt.m6087pF();
            } else {
                m6105pv = this.f3068zt.m6105pv();
            }
            this.f3066zr = m6105pv;
            if (this.f3063Y == this.f3070zv) {
                this.f3065zq = this.f3069zu.m6085pD();
                this.f3069zu.m6078fz(4);
                int i3 = this.f3071zw - 1;
                this.f3071zw = i3;
                this.f3070zv = i3 > 0 ? this.f3069zu.m6085pD() - 1 : -1;
            }
            return true;
        }
    }

    /* renamed from: com.applovin.exoplayer2.e.g.b$f */
    private static final class f {

        /* renamed from: dG */
        private final int f3084dG;

        /* renamed from: zD */
        private final int f3085zD;

        /* renamed from: zE */
        private final long f3086zE;

        public f(int i2, long j2, int i3) {
            this.f3085zD = i2;
            this.f3086zE = j2;
            this.f3084dG = i3;
        }
    }

    /* renamed from: com.applovin.exoplayer2.e.g.b$c */
    private static final class c {

        /* renamed from: dU */
        public C1468v f3072dU;

        /* renamed from: wo */
        public int f3073wo;

        /* renamed from: zx */
        public final C1130l[] f3074zx;

        /* renamed from: zy */
        public int f3075zy = 0;

        public c(int i2) {
            this.f3074zx = new C1130l[i2];
        }
    }

    /* renamed from: com.applovin.exoplayer2.e.g.b$d */
    static final class d implements b {

        /* renamed from: jA */
        private final int f3076jA;

        /* renamed from: zo */
        private final C1417y f3077zo;

        /* renamed from: zz */
        private final int f3078zz;

        public d(AbstractC1119a.b bVar, C1468v c1468v) {
            C1417y c1417y = bVar.f3061zo;
            this.f3077zo = c1417y;
            c1417y.m6077fx(12);
            int m6085pD = c1417y.m6085pD();
            if (MimeTypes.AUDIO_RAW.equals(c1468v.f5539dz)) {
                int m5847P = C1392ai.m5847P(c1468v.f5522dN, c1468v.f5520dL);
                if (m6085pD == 0 || m6085pD % m5847P != 0) {
                    C1409q.m6001h("AtomParsers", "Audio sample size mismatch. stsd sample size: " + m5847P + ", stsz sample size: " + m6085pD);
                    m6085pD = m5847P;
                }
            }
            this.f3078zz = m6085pD == 0 ? -1 : m6085pD;
            this.f3076jA = c1417y.m6085pD();
        }

        @Override // com.applovin.exoplayer2.p028e.p035g.C1120b.b
        /* renamed from: iI */
        public int mo4099iI() {
            return this.f3076jA;
        }

        @Override // com.applovin.exoplayer2.p028e.p035g.C1120b.b
        /* renamed from: iJ */
        public int mo4100iJ() {
            return this.f3078zz;
        }

        @Override // com.applovin.exoplayer2.p028e.p035g.C1120b.b
        /* renamed from: iK */
        public int mo4101iK() {
            int i2 = this.f3078zz;
            return i2 == -1 ? this.f3077zo.m6085pD() : i2;
        }
    }

    /* renamed from: com.applovin.exoplayer2.e.g.b$e */
    static final class e implements b {

        /* renamed from: jA */
        private final int f3079jA;

        /* renamed from: zA */
        private final int f3080zA;

        /* renamed from: zB */
        private int f3081zB;

        /* renamed from: zC */
        private int f3082zC;

        /* renamed from: zo */
        private final C1417y f3083zo;

        @Override // com.applovin.exoplayer2.p028e.p035g.C1120b.b
        /* renamed from: iJ */
        public int mo4100iJ() {
            return -1;
        }

        public e(AbstractC1119a.b bVar) {
            C1417y c1417y = bVar.f3061zo;
            this.f3083zo = c1417y;
            c1417y.m6077fx(12);
            this.f3080zA = c1417y.m6085pD() & 255;
            this.f3079jA = c1417y.m6085pD();
        }

        @Override // com.applovin.exoplayer2.p028e.p035g.C1120b.b
        /* renamed from: iI */
        public int mo4099iI() {
            return this.f3079jA;
        }

        @Override // com.applovin.exoplayer2.p028e.p035g.C1120b.b
        /* renamed from: iK */
        public int mo4101iK() {
            int i2 = this.f3080zA;
            if (i2 == 8) {
                return this.f3083zo.m6098po();
            }
            if (i2 == 16) {
                return this.f3083zo.m6099pp();
            }
            int i3 = this.f3081zB;
            this.f3081zB = i3 + 1;
            if (i3 % 2 == 0) {
                int m6098po = this.f3083zo.m6098po();
                this.f3082zC = m6098po;
                return (m6098po & PsExtractor.VIDEO_STREAM_MASK) >> 4;
            }
            return this.f3082zC & 15;
        }
    }
}
