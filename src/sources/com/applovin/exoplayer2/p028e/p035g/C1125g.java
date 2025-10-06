package com.applovin.exoplayer2.p028e.p035g;

import android.net.Uri;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.Pair;
import com.applovin.exoplayer2.C0891ai;
import com.applovin.exoplayer2.C1468v;
import com.applovin.exoplayer2.common.base.Function;
import com.applovin.exoplayer2.p023b.C0912c;
import com.applovin.exoplayer2.p027d.C1068e;
import com.applovin.exoplayer2.p028e.C1188r;
import com.applovin.exoplayer2.p028e.C1191u;
import com.applovin.exoplayer2.p028e.C1193w;
import com.applovin.exoplayer2.p028e.InterfaceC1133h;
import com.applovin.exoplayer2.p028e.InterfaceC1143i;
import com.applovin.exoplayer2.p028e.InterfaceC1176j;
import com.applovin.exoplayer2.p028e.InterfaceC1182l;
import com.applovin.exoplayer2.p028e.InterfaceC1192v;
import com.applovin.exoplayer2.p028e.InterfaceC1194x;
import com.applovin.exoplayer2.p028e.p035g.AbstractC1119a;
import com.applovin.exoplayer2.p040g.C1212a;
import com.applovin.exoplayer2.p040g.p046f.C1242b;
import com.applovin.exoplayer2.p062k.InterfaceC1362g;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1414v;
import com.applovin.exoplayer2.p063l.C1417y;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* renamed from: com.applovin.exoplayer2.e.g.g */
/* loaded from: classes.dex */
public final class C1125g implements InterfaceC1133h, InterfaceC1192v {

    /* renamed from: vq */
    public static final InterfaceC1182l f3149vq = new InterfaceC1182l() { // from class: com.applovin.exoplayer2.e.g.g$$ExternalSyntheticLambda0
        @Override // com.applovin.exoplayer2.p028e.InterfaceC1182l
        /* renamed from: a */
        public /* synthetic */ InterfaceC1133h[] mo3848a(Uri uri, Map map) {
            InterfaceC1133h[] createExtractors;
            createExtractors = createExtractors();
            return createExtractors;
        }

        @Override // com.applovin.exoplayer2.p028e.InterfaceC1182l
        public final InterfaceC1133h[] createExtractors() {
            InterfaceC1133h[] m4188ih;
            m4188ih = C1125g.m4188ih();
            return m4188ih;
        }
    };

    /* renamed from: AA */
    private final List<C1212a.a> f3150AA;

    /* renamed from: AB */
    private int f3151AB;

    /* renamed from: AC */
    private a[] f3152AC;

    /* renamed from: AD */
    private long[][] f3153AD;

    /* renamed from: AE */
    private int f3154AE;

    /* renamed from: AF */
    private int f3155AF;

    /* renamed from: Aa */
    private long f3156Aa;

    /* renamed from: Ab */
    private int f3157Ab;

    /* renamed from: Ac */
    private C1417y f3158Ac;

    /* renamed from: Az */
    private final C1127i f3159Az;

    /* renamed from: fH */
    private long f3160fH;

    /* renamed from: jF */
    private final int f3161jF;

    /* renamed from: uO */
    private final C1417y f3162uO;

    /* renamed from: vG */
    private InterfaceC1176j f3163vG;

    /* renamed from: wm */
    private final C1417y f3164wm;

    /* renamed from: wn */
    private final C1417y f3165wn;

    /* renamed from: wu */
    private C1242b f3166wu;

    /* renamed from: xI */
    private int f3167xI;

    /* renamed from: xJ */
    private int f3168xJ;

    /* renamed from: xK */
    private int f3169xK;

    /* renamed from: zU */
    private final C1417y f3170zU;

    /* renamed from: zV */
    private final ArrayDeque<AbstractC1119a.a> f3171zV;

    /* renamed from: zY */
    private int f3172zY;

    /* renamed from: zZ */
    private int f3173zZ;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static /* synthetic */ C1129k m4178b(C1129k c1129k) {
        return c1129k;
    }

    /* renamed from: cm */
    private static boolean m4179cm(int i2) {
        return i2 == 1835296868 || i2 == 1836476516 || i2 == 1751411826 || i2 == 1937011556 || i2 == 1937011827 || i2 == 1937011571 || i2 == 1668576371 || i2 == 1701606260 || i2 == 1937011555 || i2 == 1937011578 || i2 == 1937013298 || i2 == 1937007471 || i2 == 1668232756 || i2 == 1953196132 || i2 == 1718909296 || i2 == 1969517665 || i2 == 1801812339 || i2 == 1768715124;
    }

    /* renamed from: cn */
    private static boolean m4180cn(int i2) {
        return i2 == 1836019574 || i2 == 1953653099 || i2 == 1835297121 || i2 == 1835626086 || i2 == 1937007212 || i2 == 1701082227 || i2 == 1835365473;
    }

    /* renamed from: co */
    private static int m4181co(int i2) {
        if (i2 != 1751476579) {
            return i2 != 1903435808 ? 0 : 1;
        }
        return 2;
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1192v
    /* renamed from: hU */
    public boolean mo3829hU() {
        return true;
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1133h
    public void release() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ih */
    public static /* synthetic */ InterfaceC1133h[] m4188ih() {
        return new InterfaceC1133h[]{new C1125g()};
    }

    public C1125g() {
        this(0);
    }

    public C1125g(int i2) {
        this.f3161jF = i2;
        this.f3172zY = (i2 & 4) != 0 ? 3 : 0;
        this.f3159Az = new C1127i();
        this.f3150AA = new ArrayList();
        this.f3170zU = new C1417y(16);
        this.f3171zV = new ArrayDeque<>();
        this.f3164wm = new C1417y(C1414v.abK);
        this.f3165wn = new C1417y(4);
        this.f3162uO = new C1417y();
        this.f3151AB = -1;
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1133h
    /* renamed from: a */
    public boolean mo3845a(InterfaceC1143i interfaceC1143i) throws IOException {
        return C1128j.m4208e(interfaceC1143i, (this.f3161jF & 2) != 0);
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1133h
    /* renamed from: a */
    public void mo3844a(InterfaceC1176j interfaceC1176j) {
        this.f3163vG = interfaceC1176j;
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1133h
    /* renamed from: o */
    public void mo3847o(long j2, long j3) {
        this.f3171zV.clear();
        this.f3157Ab = 0;
        this.f3151AB = -1;
        this.f3167xI = 0;
        this.f3168xJ = 0;
        this.f3169xK = 0;
        if (j2 == 0) {
            if (this.f3172zY != 3) {
                m4186iL();
                return;
            } else {
                this.f3159Az.m4204Y();
                this.f3150AA.clear();
                return;
            }
        }
        if (this.f3152AC != null) {
            m4176ay(j3);
        }
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1133h
    /* renamed from: b */
    public int mo3846b(InterfaceC1143i interfaceC1143i, C1191u c1191u) throws IOException {
        while (true) {
            int i2 = this.f3172zY;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 == 2) {
                        return m4184f(interfaceC1143i, c1191u);
                    }
                    if (i2 == 3) {
                        return m4183e(interfaceC1143i, c1191u);
                    }
                    throw new IllegalStateException();
                }
                if (m4182d(interfaceC1143i, c1191u)) {
                    return 1;
                }
            } else if (!m4169G(interfaceC1143i)) {
                return -1;
            }
        }
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1192v
    /* renamed from: dd */
    public long mo3828dd() {
        return this.f3160fH;
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1192v
    /* renamed from: ai */
    public InterfaceC1192v.a mo3827ai(long j2) {
        long j3;
        long j4;
        long j5;
        long j6;
        int m4220aB;
        if (((a[]) C1383a.checkNotNull(this.f3152AC)).length == 0) {
            return new InterfaceC1192v.a(C1193w.f3737uT);
        }
        int i2 = this.f3154AE;
        if (i2 != -1) {
            C1132n c1132n = this.f3152AC[i2].f3175AH;
            int m4171a = m4171a(c1132n, j2);
            if (m4171a == -1) {
                return new InterfaceC1192v.a(C1193w.f3737uT);
            }
            long j7 = c1132n.f3226Bq[m4171a];
            j3 = c1132n.f3230tS[m4171a];
            if (j7 >= j2 || m4171a >= c1132n.f3228jA - 1 || (m4220aB = c1132n.m4220aB(j2)) == -1 || m4220aB == m4171a) {
                j6 = -1;
                j5 = -9223372036854775807L;
            } else {
                j5 = c1132n.f3226Bq[m4220aB];
                j6 = c1132n.f3230tS[m4220aB];
            }
            j4 = j6;
            j2 = j7;
        } else {
            j3 = Long.MAX_VALUE;
            j4 = -1;
            j5 = -9223372036854775807L;
        }
        int i3 = 0;
        while (true) {
            a[] aVarArr = this.f3152AC;
            if (i3 >= aVarArr.length) {
                break;
            }
            if (i3 != this.f3154AE) {
                C1132n c1132n2 = aVarArr[i3].f3175AH;
                long m4172a = m4172a(c1132n2, j2, j3);
                if (j5 != C7963C.TIME_UNSET) {
                    j4 = m4172a(c1132n2, j5, j4);
                }
                j3 = m4172a;
            }
            i3++;
        }
        C1193w c1193w = new C1193w(j2, j3);
        if (j5 == C7963C.TIME_UNSET) {
            return new InterfaceC1192v.a(c1193w);
        }
        return new InterfaceC1192v.a(c1193w, new C1193w(j5, j4));
    }

    /* renamed from: iL */
    private void m4186iL() {
        this.f3172zY = 0;
        this.f3157Ab = 0;
    }

    /* renamed from: G */
    private boolean m4169G(InterfaceC1143i interfaceC1143i) throws IOException {
        AbstractC1119a.a peek;
        if (this.f3157Ab == 0) {
            if (!interfaceC1143i.mo3945a(this.f3170zU.m6079hO(), 0, 8, true)) {
                m4187iV();
                return false;
            }
            this.f3157Ab = 8;
            this.f3170zU.m6077fx(0);
            this.f3156Aa = this.f3170zU.m6105pv();
            this.f3173zZ = this.f3170zU.m6107px();
        }
        long j2 = this.f3156Aa;
        if (j2 == 1) {
            interfaceC1143i.mo3944a(this.f3170zU.m6079hO(), 8, 8);
            this.f3157Ab += 8;
            this.f3156Aa = this.f3170zU.m6087pF();
        } else if (j2 == 0) {
            long mo3927if = interfaceC1143i.mo3927if();
            if (mo3927if == -1 && (peek = this.f3171zV.peek()) != null) {
                mo3927if = peek.f3058zl;
            }
            if (mo3927if != -1) {
                this.f3156Aa = (mo3927if - interfaceC1143i.mo3926ie()) + this.f3157Ab;
            }
        }
        if (this.f3156Aa < this.f3157Ab) {
            throw C0891ai.m2646p("Atom size less than header length (unsupported).");
        }
        if (m4180cn(this.f3173zZ)) {
            long mo3926ie = interfaceC1143i.mo3926ie();
            long j3 = this.f3156Aa;
            int i2 = this.f3157Ab;
            long j4 = (mo3926ie + j3) - i2;
            if (j3 != i2 && this.f3173zZ == 1835365473) {
                m4170K(interfaceC1143i);
            }
            this.f3171zV.push(new AbstractC1119a.a(this.f3173zZ, j4));
            if (this.f3156Aa == this.f3157Ab) {
                m4174au(j4);
            } else {
                m4186iL();
            }
        } else if (m4179cm(this.f3173zZ)) {
            C1383a.checkState(this.f3157Ab == 8);
            C1383a.checkState(this.f3156Aa <= 2147483647L);
            C1417y c1417y = new C1417y((int) this.f3156Aa);
            System.arraycopy(this.f3170zU.m6079hO(), 0, c1417y.m6079hO(), 0, 8);
            this.f3158Ac = c1417y;
            this.f3172zY = 1;
        } else {
            m4177az(interfaceC1143i.mo3926ie() - this.f3157Ab);
            this.f3158Ac = null;
            this.f3172zY = 1;
        }
        return true;
    }

    /* renamed from: d */
    private boolean m4182d(InterfaceC1143i interfaceC1143i, C1191u c1191u) throws IOException {
        boolean z;
        long j2 = this.f3156Aa - this.f3157Ab;
        long mo3926ie = interfaceC1143i.mo3926ie() + j2;
        C1417y c1417y = this.f3158Ac;
        if (c1417y != null) {
            interfaceC1143i.mo3944a(c1417y.m6079hO(), this.f3157Ab, (int) j2);
            if (this.f3173zZ == 1718909296) {
                this.f3155AF = m4168D(c1417y);
            } else if (!this.f3171zV.isEmpty()) {
                this.f3171zV.peek().m4066a(new AbstractC1119a.b(this.f3173zZ, c1417y));
            }
        } else if (j2 < PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
            interfaceC1143i.mo3949bH((int) j2);
        } else {
            c1191u.f3732uc = interfaceC1143i.mo3926ie() + j2;
            z = true;
            m4174au(mo3926ie);
            return (z || this.f3172zY == 2) ? false : true;
        }
        z = false;
        m4174au(mo3926ie);
        if (z) {
        }
    }

    /* renamed from: e */
    private int m4183e(InterfaceC1143i interfaceC1143i, C1191u c1191u) throws IOException {
        int m4205a = this.f3159Az.m4205a(interfaceC1143i, c1191u, this.f3150AA);
        if (m4205a == 1 && c1191u.f3732uc == 0) {
            m4186iL();
        }
        return m4205a;
    }

    /* renamed from: au */
    private void m4174au(long j2) throws C0891ai {
        while (!this.f3171zV.isEmpty() && this.f3171zV.peek().f3058zl == j2) {
            AbstractC1119a.a pop = this.f3171zV.pop();
            if (pop.f3057bs == 1836019574) {
                m4185g(pop);
                this.f3171zV.clear();
                this.f3172zY = 2;
            } else if (!this.f3171zV.isEmpty()) {
                this.f3171zV.peek().m4065a(pop);
            }
        }
        if (this.f3172zY != 2) {
            m4186iL();
        }
    }

    /* renamed from: g */
    private void m4185g(AbstractC1119a.a aVar) throws C0891ai {
        C1212a c1212a;
        C1212a c1212a2;
        ArrayList arrayList;
        List<C1132n> list;
        int i2;
        int i3;
        ArrayList arrayList2 = new ArrayList();
        boolean z = this.f3155AF == 1;
        C1188r c1188r = new C1188r();
        AbstractC1119a.b m4067ci = aVar.m4067ci(1969517665);
        if (m4067ci != null) {
            Pair<C1212a, C1212a> m4080b = C1120b.m4080b(m4067ci);
            C1212a c1212a3 = (C1212a) m4080b.first;
            C1212a c1212a4 = (C1212a) m4080b.second;
            if (c1212a3 != null) {
                c1188r.m4508e(c1212a3);
            }
            c1212a = c1212a4;
            c1212a2 = c1212a3;
        } else {
            c1212a = null;
            c1212a2 = null;
        }
        AbstractC1119a.a m4068cj = aVar.m4068cj(1835365473);
        C1212a m4081b = m4068cj != null ? C1120b.m4081b(m4068cj) : null;
        List<C1132n> m4073a = C1120b.m4073a(aVar, c1188r, C7963C.TIME_UNSET, (C1068e) null, (this.f3161jF & 1) != 0, z, (Function<C1129k, C1129k>) new Function() { // from class: com.applovin.exoplayer2.e.g.g$$ExternalSyntheticLambda1
            @Override // com.applovin.exoplayer2.common.base.Function
            public final Object apply(Object obj) {
                C1129k m4178b;
                m4178b = C1125g.m4178b((C1129k) obj);
                return m4178b;
            }
        });
        InterfaceC1176j interfaceC1176j = (InterfaceC1176j) C1383a.checkNotNull(this.f3163vG);
        int size = m4073a.size();
        int i4 = 0;
        int i5 = -1;
        long j2 = C7963C.TIME_UNSET;
        while (i4 < size) {
            C1132n c1132n = m4073a.get(i4);
            if (c1132n.f3228jA == 0) {
                list = m4073a;
                i2 = size;
                arrayList = arrayList2;
            } else {
                C1129k c1129k = c1132n.f3225AG;
                int i6 = i5;
                arrayList = arrayList2;
                long j3 = c1129k.f3198fH != C7963C.TIME_UNSET ? c1129k.f3198fH : c1132n.f3227fH;
                long max = Math.max(j2, j3);
                list = m4073a;
                i2 = size;
                a aVar2 = new a(c1129k, c1132n, interfaceC1176j.mo3931y(i4, c1129k.f3196bs));
                int i7 = c1132n.f3231zH + 30;
                C1468v.a m6649bR = c1129k.f3197dU.m6649bR();
                m6649bR.m6686I(i7);
                if (c1129k.f3196bs == 2 && j3 > 0 && c1132n.f3228jA > 1) {
                    m6649bR.m6704d(c1132n.f3228jA / (j3 / 1000000.0f));
                }
                C1124f.m4162a(c1129k.f3196bs, c1188r, m6649bR);
                int i8 = c1129k.f3196bs;
                C1212a[] c1212aArr = new C1212a[2];
                c1212aArr[0] = c1212a;
                c1212aArr[1] = this.f3150AA.isEmpty() ? null : new C1212a(this.f3150AA);
                C1124f.m4163a(i8, c1212a2, m4081b, m6649bR, c1212aArr);
                aVar2.f3176vH.mo4061j(m6649bR.m6702bT());
                if (c1129k.f3196bs == 2) {
                    i3 = i6;
                    if (i3 == -1) {
                        i3 = arrayList.size();
                    }
                } else {
                    i3 = i6;
                }
                i5 = i3;
                arrayList.add(aVar2);
                j2 = max;
            }
            i4++;
            arrayList2 = arrayList;
            m4073a = list;
            size = i2;
        }
        this.f3154AE = i5;
        this.f3160fH = j2;
        a[] aVarArr = (a[]) arrayList2.toArray(new a[0]);
        this.f3152AC = aVarArr;
        this.f3153AD = m4173a(aVarArr);
        interfaceC1176j.mo3930ig();
        interfaceC1176j.mo3929a(this);
    }

    /* renamed from: f */
    private int m4184f(InterfaceC1143i interfaceC1143i, C1191u c1191u) throws IOException {
        long mo3926ie = interfaceC1143i.mo3926ie();
        if (this.f3151AB == -1) {
            int m4175ax = m4175ax(mo3926ie);
            this.f3151AB = m4175ax;
            if (m4175ax == -1) {
                return -1;
            }
        }
        a aVar = ((a[]) C1392ai.m5848R(this.f3152AC))[this.f3151AB];
        InterfaceC1194x interfaceC1194x = aVar.f3176vH;
        int i2 = aVar.f3177zB;
        long j2 = aVar.f3175AH.f3230tS[i2];
        int i3 = aVar.f3175AH.f3229tR[i2];
        long j3 = (j2 - mo3926ie) + this.f3167xI;
        if (j3 < 0 || j3 >= PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
            c1191u.f3732uc = j2;
            return 1;
        }
        if (aVar.f3174AG.f3192AR == 1) {
            j3 += 8;
            i3 -= 8;
        }
        interfaceC1143i.mo3949bH((int) j3);
        if (aVar.f3174AG.f3199wo != 0) {
            byte[] m6079hO = this.f3165wn.m6079hO();
            m6079hO[0] = 0;
            m6079hO[1] = 0;
            m6079hO[2] = 0;
            int i4 = aVar.f3174AG.f3199wo;
            int i5 = 4 - aVar.f3174AG.f3199wo;
            while (this.f3168xJ < i3) {
                int i6 = this.f3169xK;
                if (i6 == 0) {
                    interfaceC1143i.mo3944a(m6079hO, i5, i4);
                    this.f3167xI += i4;
                    this.f3165wn.m6077fx(0);
                    int m6107px = this.f3165wn.m6107px();
                    if (m6107px < 0) {
                        throw C0891ai.m2645c("Invalid NAL length", null);
                    }
                    this.f3169xK = m6107px;
                    this.f3164wm.m6077fx(0);
                    interfaceC1194x.mo4060c(this.f3164wm, 4);
                    this.f3168xJ += 4;
                    i3 += i5;
                } else {
                    int mo4056a = interfaceC1194x.mo4056a((InterfaceC1362g) interfaceC1143i, i6, false);
                    this.f3167xI += mo4056a;
                    this.f3168xJ += mo4056a;
                    this.f3169xK -= mo4056a;
                }
            }
        } else {
            if ("audio/ac4".equals(aVar.f3174AG.f3197dU.f5539dz)) {
                if (this.f3168xJ == 0) {
                    C0912c.m2903a(i3, this.f3162uO);
                    interfaceC1194x.mo4060c(this.f3162uO, 7);
                    this.f3168xJ += 7;
                }
                i3 += 7;
            }
            while (true) {
                int i7 = this.f3168xJ;
                if (i7 >= i3) {
                    break;
                }
                int mo4056a2 = interfaceC1194x.mo4056a((InterfaceC1362g) interfaceC1143i, i3 - i7, false);
                this.f3167xI += mo4056a2;
                this.f3168xJ += mo4056a2;
                this.f3169xK -= mo4056a2;
            }
        }
        interfaceC1194x.mo4058a(aVar.f3175AH.f3226Bq[i2], aVar.f3175AH.f3232zJ[i2], i3, 0, null);
        aVar.f3177zB++;
        this.f3151AB = -1;
        this.f3167xI = 0;
        this.f3168xJ = 0;
        this.f3169xK = 0;
        return 0;
    }

    /* renamed from: ax */
    private int m4175ax(long j2) {
        int i2 = -1;
        int i3 = -1;
        long j3 = Long.MAX_VALUE;
        boolean z = true;
        long j4 = Long.MAX_VALUE;
        boolean z2 = true;
        long j5 = Long.MAX_VALUE;
        for (int i4 = 0; i4 < ((a[]) C1392ai.m5848R(this.f3152AC)).length; i4++) {
            a aVar = this.f3152AC[i4];
            int i5 = aVar.f3177zB;
            if (i5 != aVar.f3175AH.f3228jA) {
                long j6 = aVar.f3175AH.f3230tS[i5];
                long j7 = ((long[][]) C1392ai.m5848R(this.f3153AD))[i4][i5];
                long j8 = j6 - j2;
                boolean z3 = j8 < 0 || j8 >= PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
                if ((!z3 && z2) || (z3 == z2 && j8 < j5)) {
                    z2 = z3;
                    j5 = j8;
                    i3 = i4;
                    j4 = j7;
                }
                if (j7 < j3) {
                    z = z3;
                    i2 = i4;
                    j3 = j7;
                }
            }
        }
        return (j3 == Long.MAX_VALUE || !z || j4 < j3 + 10485760) ? i3 : i2;
    }

    /* renamed from: ay */
    private void m4176ay(long j2) {
        for (a aVar : this.f3152AC) {
            C1132n c1132n = aVar.f3175AH;
            int m4219aA = c1132n.m4219aA(j2);
            if (m4219aA == -1) {
                m4219aA = c1132n.m4220aB(j2);
            }
            aVar.f3177zB = m4219aA;
        }
    }

    /* renamed from: iV */
    private void m4187iV() {
        if (this.f3155AF != 2 || (this.f3161jF & 2) == 0) {
            return;
        }
        InterfaceC1176j interfaceC1176j = (InterfaceC1176j) C1383a.checkNotNull(this.f3163vG);
        interfaceC1176j.mo3931y(0, 4).mo4061j(new C1468v.a().m6701b(this.f3166wu == null ? null : new C1212a(this.f3166wu)).m6702bT());
        interfaceC1176j.mo3930ig();
        interfaceC1176j.mo3929a(new InterfaceC1192v.b(C7963C.TIME_UNSET));
    }

    /* renamed from: K */
    private void m4170K(InterfaceC1143i interfaceC1143i) throws IOException {
        this.f3162uO.m6069U(8);
        interfaceC1143i.mo3951c(this.f3162uO.m6079hO(), 0, 8);
        C1120b.m4092p(this.f3162uO);
        interfaceC1143i.mo3949bH(this.f3162uO.m6080il());
        interfaceC1143i.mo3953ic();
    }

    /* renamed from: az */
    private void m4177az(long j2) {
        if (this.f3173zZ == 1836086884) {
            int i2 = this.f3157Ab;
            this.f3166wu = new C1242b(0L, j2, C7963C.TIME_UNSET, j2 + i2, this.f3156Aa - i2);
        }
    }

    /* renamed from: a */
    private static long[][] m4173a(a[] aVarArr) {
        long[][] jArr = new long[aVarArr.length][];
        int[] iArr = new int[aVarArr.length];
        long[] jArr2 = new long[aVarArr.length];
        boolean[] zArr = new boolean[aVarArr.length];
        for (int i2 = 0; i2 < aVarArr.length; i2++) {
            jArr[i2] = new long[aVarArr[i2].f3175AH.f3228jA];
            jArr2[i2] = aVarArr[i2].f3175AH.f3226Bq[0];
        }
        long j2 = 0;
        int i3 = 0;
        while (i3 < aVarArr.length) {
            long j3 = Long.MAX_VALUE;
            int i4 = -1;
            for (int i5 = 0; i5 < aVarArr.length; i5++) {
                if (!zArr[i5]) {
                    long j4 = jArr2[i5];
                    if (j4 <= j3) {
                        i4 = i5;
                        j3 = j4;
                    }
                }
            }
            int i6 = iArr[i4];
            jArr[i4][i6] = j2;
            j2 += aVarArr[i4].f3175AH.f3229tR[i6];
            int i7 = i6 + 1;
            iArr[i4] = i7;
            if (i7 < jArr[i4].length) {
                jArr2[i4] = aVarArr[i4].f3175AH.f3226Bq[i7];
            } else {
                zArr[i4] = true;
                i3++;
            }
        }
        return jArr;
    }

    /* renamed from: a */
    private static long m4172a(C1132n c1132n, long j2, long j3) {
        int m4171a = m4171a(c1132n, j2);
        return m4171a == -1 ? j3 : Math.min(c1132n.f3230tS[m4171a], j3);
    }

    /* renamed from: a */
    private static int m4171a(C1132n c1132n, long j2) {
        int m4219aA = c1132n.m4219aA(j2);
        return m4219aA == -1 ? c1132n.m4220aB(j2) : m4219aA;
    }

    /* renamed from: D */
    private static int m4168D(C1417y c1417y) {
        c1417y.m6077fx(8);
        int m4181co = m4181co(c1417y.m6107px());
        if (m4181co != 0) {
            return m4181co;
        }
        c1417y.m6078fz(4);
        while (c1417y.m6093pj() > 0) {
            int m4181co2 = m4181co(c1417y.m6107px());
            if (m4181co2 != 0) {
                return m4181co2;
            }
        }
        return 0;
    }

    /* renamed from: com.applovin.exoplayer2.e.g.g$a */
    private static final class a {

        /* renamed from: AG */
        public final C1129k f3174AG;

        /* renamed from: AH */
        public final C1132n f3175AH;

        /* renamed from: vH */
        public final InterfaceC1194x f3176vH;

        /* renamed from: zB */
        public int f3177zB;

        public a(C1129k c1129k, C1132n c1132n, InterfaceC1194x interfaceC1194x) {
            this.f3174AG = c1129k;
            this.f3175AH = c1132n;
            this.f3176vH = interfaceC1194x;
        }
    }
}
