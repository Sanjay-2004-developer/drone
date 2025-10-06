package com.applovin.exoplayer2.p028e.p035g;

import android.net.Uri;
import android.util.Pair;
import android.util.SparseArray;
import com.applovin.exoplayer2.C0891ai;
import com.applovin.exoplayer2.C1468v;
import com.applovin.exoplayer2.common.base.Function;
import com.applovin.exoplayer2.p023b.C0912c;
import com.applovin.exoplayer2.p027d.C1068e;
import com.applovin.exoplayer2.p028e.C1088b;
import com.applovin.exoplayer2.p028e.C1091c;
import com.applovin.exoplayer2.p028e.C1188r;
import com.applovin.exoplayer2.p028e.C1191u;
import com.applovin.exoplayer2.p028e.InterfaceC1133h;
import com.applovin.exoplayer2.p028e.InterfaceC1143i;
import com.applovin.exoplayer2.p028e.InterfaceC1176j;
import com.applovin.exoplayer2.p028e.InterfaceC1182l;
import com.applovin.exoplayer2.p028e.InterfaceC1192v;
import com.applovin.exoplayer2.p028e.InterfaceC1194x;
import com.applovin.exoplayer2.p028e.p035g.AbstractC1119a;
import com.applovin.exoplayer2.p040g.p042b.C1216a;
import com.applovin.exoplayer2.p040g.p042b.C1218c;
import com.applovin.exoplayer2.p062k.InterfaceC1362g;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1390ag;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1409q;
import com.applovin.exoplayer2.p063l.C1414v;
import com.applovin.exoplayer2.p063l.C1417y;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p382ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* renamed from: com.applovin.exoplayer2.e.g.e */
/* loaded from: classes.dex */
public class C1123e implements InterfaceC1133h {

    /* renamed from: vq */
    public static final InterfaceC1182l f3097vq = new InterfaceC1182l() { // from class: com.applovin.exoplayer2.e.g.e$$ExternalSyntheticLambda1
        @Override // com.applovin.exoplayer2.p028e.InterfaceC1182l
        /* renamed from: a */
        public /* synthetic */ InterfaceC1133h[] mo3848a(Uri uri, Map map) {
            InterfaceC1133h[] createExtractors;
            createExtractors = createExtractors();
            return createExtractors;
        }

        @Override // com.applovin.exoplayer2.p028e.InterfaceC1182l
        public final InterfaceC1133h[] createExtractors() {
            InterfaceC1133h[] m4136ih;
            m4136ih = C1123e.m4136ih();
            return m4136ih;
        }
    };

    /* renamed from: zK */
    private static final byte[] f3098zK = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};

    /* renamed from: zL */
    private static final C1468v f3099zL = new C1468v.a().m6711m(MimeTypes.APPLICATION_EMSG).m6702bT();

    /* renamed from: Aa */
    private long f3100Aa;

    /* renamed from: Ab */
    private int f3101Ab;

    /* renamed from: Ac */
    private C1417y f3102Ac;

    /* renamed from: Ad */
    private long f3103Ad;

    /* renamed from: Ae */
    private int f3104Ae;

    /* renamed from: Af */
    private long f3105Af;

    /* renamed from: Ag */
    private long f3106Ag;

    /* renamed from: Ah */
    private b f3107Ah;

    /* renamed from: Ai */
    private int f3108Ai;

    /* renamed from: Aj */
    private boolean f3109Aj;

    /* renamed from: Ak */
    private InterfaceC1194x[] f3110Ak;

    /* renamed from: Al */
    private InterfaceC1194x[] f3111Al;

    /* renamed from: Am */
    private boolean f3112Am;

    /* renamed from: fH */
    private long f3113fH;

    /* renamed from: jF */
    private final int f3114jF;

    /* renamed from: uO */
    private final C1417y f3115uO;

    /* renamed from: vG */
    private InterfaceC1176j f3116vG;

    /* renamed from: wm */
    private final C1417y f3117wm;

    /* renamed from: xJ */
    private int f3118xJ;

    /* renamed from: xK */
    private int f3119xK;

    /* renamed from: zM */
    private final C1129k f3120zM;

    /* renamed from: zN */
    private final List<C1468v> f3121zN;

    /* renamed from: zO */
    private final SparseArray<b> f3122zO;

    /* renamed from: zP */
    private final C1417y f3123zP;

    /* renamed from: zQ */
    private final C1417y f3124zQ;

    /* renamed from: zR */
    private final byte[] f3125zR;

    /* renamed from: zS */
    private final C1390ag f3126zS;

    /* renamed from: zT */
    private final C1218c f3127zT;

    /* renamed from: zU */
    private final C1417y f3128zU;

    /* renamed from: zV */
    private final ArrayDeque<AbstractC1119a.a> f3129zV;

    /* renamed from: zW */
    private final ArrayDeque<a> f3130zW;

    /* renamed from: zX */
    private final InterfaceC1194x f3131zX;

    /* renamed from: zY */
    private int f3132zY;

    /* renamed from: zZ */
    private int f3133zZ;

    /* renamed from: cm */
    private static boolean m4128cm(int i2) {
        return i2 == 1751411826 || i2 == 1835296868 || i2 == 1836476516 || i2 == 1936286840 || i2 == 1937011556 || i2 == 1937011827 || i2 == 1668576371 || i2 == 1937011555 || i2 == 1937011578 || i2 == 1937013298 || i2 == 1937007471 || i2 == 1668232756 || i2 == 1937011571 || i2 == 1952867444 || i2 == 1952868452 || i2 == 1953196132 || i2 == 1953654136 || i2 == 1953658222 || i2 == 1886614376 || i2 == 1935763834 || i2 == 1935763823 || i2 == 1936027235 || i2 == 1970628964 || i2 == 1935828848 || i2 == 1936158820 || i2 == 1701606260 || i2 == 1835362404 || i2 == 1701671783;
    }

    /* renamed from: cn */
    private static boolean m4129cn(int i2) {
        return i2 == 1836019574 || i2 == 1953653099 || i2 == 1835297121 || i2 == 1835626086 || i2 == 1937007212 || i2 == 1836019558 || i2 == 1953653094 || i2 == 1836475768 || i2 == 1701082227;
    }

    /* renamed from: a */
    protected C1129k m4141a(C1129k c1129k) {
        return c1129k;
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1133h
    public void release() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ih */
    public static /* synthetic */ InterfaceC1133h[] m4136ih() {
        return new InterfaceC1133h[]{new C1123e()};
    }

    public C1123e() {
        this(0);
    }

    public C1123e(int i2) {
        this(i2, null);
    }

    public C1123e(int i2, C1390ag c1390ag) {
        this(i2, c1390ag, null, Collections.emptyList());
    }

    public C1123e(int i2, C1390ag c1390ag, C1129k c1129k, List<C1468v> list) {
        this(i2, c1390ag, c1129k, list, null);
    }

    public C1123e(int i2, C1390ag c1390ag, C1129k c1129k, List<C1468v> list, InterfaceC1194x interfaceC1194x) {
        this.f3114jF = i2;
        this.f3126zS = c1390ag;
        this.f3120zM = c1129k;
        this.f3121zN = Collections.unmodifiableList(list);
        this.f3131zX = interfaceC1194x;
        this.f3127zT = new C1218c();
        this.f3128zU = new C1417y(16);
        this.f3117wm = new C1417y(C1414v.abK);
        this.f3123zP = new C1417y(5);
        this.f3124zQ = new C1417y();
        byte[] bArr = new byte[16];
        this.f3125zR = bArr;
        this.f3115uO = new C1417y(bArr);
        this.f3129zV = new ArrayDeque<>();
        this.f3130zW = new ArrayDeque<>();
        this.f3122zO = new SparseArray<>();
        this.f3113fH = C7963C.TIME_UNSET;
        this.f3105Af = C7963C.TIME_UNSET;
        this.f3106Ag = C7963C.TIME_UNSET;
        this.f3116vG = InterfaceC1176j.f3661uw;
        this.f3110Ak = new InterfaceC1194x[0];
        this.f3111Al = new InterfaceC1194x[0];
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1133h
    /* renamed from: a */
    public boolean mo3845a(InterfaceC1143i interfaceC1143i) throws IOException {
        return C1128j.m4206L(interfaceC1143i);
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1133h
    /* renamed from: a */
    public void mo3844a(InterfaceC1176j interfaceC1176j) {
        this.f3116vG = interfaceC1176j;
        m4134iL();
        m4135iM();
        C1129k c1129k = this.f3120zM;
        if (c1129k != null) {
            this.f3122zO.put(0, new b(interfaceC1176j.mo3931y(0, c1129k.f3196bs), new C1132n(this.f3120zM, new long[0], new int[0], 0, new long[0], new int[0], 0L), new C1121c(0, 0, 0, 0)));
            this.f3116vG.mo3930ig();
        }
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1133h
    /* renamed from: o */
    public void mo3847o(long j2, long j3) {
        int size = this.f3122zO.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.f3122zO.valueAt(i2).m4147iN();
        }
        this.f3130zW.clear();
        this.f3104Ae = 0;
        this.f3105Af = j3;
        this.f3129zV.clear();
        m4134iL();
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1133h
    /* renamed from: b */
    public int mo3846b(InterfaceC1143i interfaceC1143i, C1191u c1191u) throws IOException {
        while (true) {
            int i2 = this.f3132zY;
            if (i2 != 0) {
                if (i2 == 1) {
                    m4107H(interfaceC1143i);
                } else if (i2 == 2) {
                    m4108I(interfaceC1143i);
                } else if (m4109J(interfaceC1143i)) {
                    return 0;
                }
            } else if (!m4106G(interfaceC1143i)) {
                return -1;
            }
        }
    }

    /* renamed from: iL */
    private void m4134iL() {
        this.f3132zY = 0;
        this.f3101Ab = 0;
    }

    /* renamed from: G */
    private boolean m4106G(InterfaceC1143i interfaceC1143i) throws IOException {
        if (this.f3101Ab == 0) {
            if (!interfaceC1143i.mo3945a(this.f3128zU.m6079hO(), 0, 8, true)) {
                return false;
            }
            this.f3101Ab = 8;
            this.f3128zU.m6077fx(0);
            this.f3100Aa = this.f3128zU.m6105pv();
            this.f3133zZ = this.f3128zU.m6107px();
        }
        long j2 = this.f3100Aa;
        if (j2 == 1) {
            interfaceC1143i.mo3944a(this.f3128zU.m6079hO(), 8, 8);
            this.f3101Ab += 8;
            this.f3100Aa = this.f3128zU.m6087pF();
        } else if (j2 == 0) {
            long mo3927if = interfaceC1143i.mo3927if();
            if (mo3927if == -1 && !this.f3129zV.isEmpty()) {
                mo3927if = this.f3129zV.peek().f3058zl;
            }
            if (mo3927if != -1) {
                this.f3100Aa = (mo3927if - interfaceC1143i.mo3926ie()) + this.f3101Ab;
            }
        }
        if (this.f3100Aa < this.f3101Ab) {
            throw C0891ai.m2646p("Atom size less than header length (unsupported).");
        }
        long mo3926ie = interfaceC1143i.mo3926ie() - this.f3101Ab;
        int i2 = this.f3133zZ;
        if ((i2 == 1836019558 || i2 == 1835295092) && !this.f3112Am) {
            this.f3116vG.mo3929a(new InterfaceC1192v.b(this.f3113fH, mo3926ie));
            this.f3112Am = true;
        }
        if (this.f3133zZ == 1836019558) {
            int size = this.f3122zO.size();
            for (int i3 = 0; i3 < size; i3++) {
                C1131m c1131m = this.f3122zO.valueAt(i3).f3136Ao;
                c1131m.f3207AZ = mo3926ie;
                c1131m.f3209Bb = mo3926ie;
                c1131m.f3208Ba = mo3926ie;
            }
        }
        int i4 = this.f3133zZ;
        if (i4 == 1835295092) {
            this.f3107Ah = null;
            this.f3103Ad = mo3926ie + this.f3100Aa;
            this.f3132zY = 2;
            return true;
        }
        if (m4129cn(i4)) {
            long mo3926ie2 = (interfaceC1143i.mo3926ie() + this.f3100Aa) - 8;
            this.f3129zV.push(new AbstractC1119a.a(this.f3133zZ, mo3926ie2));
            if (this.f3100Aa == this.f3101Ab) {
                m4122au(mo3926ie2);
            } else {
                m4134iL();
            }
        } else if (m4128cm(this.f3133zZ)) {
            if (this.f3101Ab != 8) {
                throw C0891ai.m2646p("Leaf atom defines extended atom size (unsupported).");
            }
            long j3 = this.f3100Aa;
            if (j3 > 2147483647L) {
                throw C0891ai.m2646p("Leaf atom with length > 2147483647 (unsupported).");
            }
            C1417y c1417y = new C1417y((int) j3);
            System.arraycopy(this.f3128zU.m6079hO(), 0, c1417y.m6079hO(), 0, 8);
            this.f3102Ac = c1417y;
            this.f3132zY = 1;
        } else {
            if (this.f3100Aa > 2147483647L) {
                throw C0891ai.m2646p("Skipping atom with length > 2147483647 (unsupported).");
            }
            this.f3102Ac = null;
            this.f3132zY = 1;
        }
        return true;
    }

    /* renamed from: H */
    private void m4107H(InterfaceC1143i interfaceC1143i) throws IOException {
        int i2 = ((int) this.f3100Aa) - this.f3101Ab;
        C1417y c1417y = this.f3102Ac;
        if (c1417y != null) {
            interfaceC1143i.mo3944a(c1417y.m6079hO(), 8, i2);
            m4117a(new AbstractC1119a.b(this.f3133zZ, c1417y), interfaceC1143i.mo3926ie());
        } else {
            interfaceC1143i.mo3949bH(i2);
        }
        m4122au(interfaceC1143i.mo3926ie());
    }

    /* renamed from: au */
    private void m4122au(long j2) throws C0891ai {
        while (!this.f3129zV.isEmpty() && this.f3129zV.peek().f3058zl == j2) {
            m4130d(this.f3129zV.pop());
        }
        m4134iL();
    }

    /* renamed from: a */
    private void m4117a(AbstractC1119a.b bVar, long j2) throws C0891ai {
        if (!this.f3129zV.isEmpty()) {
            this.f3129zV.peek().m4066a(bVar);
            return;
        }
        if (bVar.f3057bs == 1936286840) {
            Pair<Long, C1091c> m4126c = m4126c(bVar.f3061zo, j2);
            this.f3106Ag = ((Long) m4126c.first).longValue();
            this.f3116vG.mo3929a((InterfaceC1192v) m4126c.second);
            this.f3112Am = true;
            return;
        }
        if (bVar.f3057bs == 1701671783) {
            m4137v(bVar.f3061zo);
        }
    }

    /* renamed from: d */
    private void m4130d(AbstractC1119a.a aVar) throws C0891ai {
        if (aVar.f3057bs == 1836019574) {
            m4131e(aVar);
        } else if (aVar.f3057bs == 1836019558) {
            m4132f(aVar);
        } else {
            if (this.f3129zV.isEmpty()) {
                return;
            }
            this.f3129zV.peek().m4065a(aVar);
        }
    }

    /* renamed from: e */
    private void m4131e(AbstractC1119a.a aVar) throws C0891ai {
        int i2 = 0;
        C1383a.checkState(this.f3120zM == null, "Unexpected moov box.");
        C1068e m4133i = m4133i(aVar.f3059zm);
        AbstractC1119a.a aVar2 = (AbstractC1119a.a) C1383a.checkNotNull(aVar.m4068cj(1836475768));
        SparseArray<C1121c> sparseArray = new SparseArray<>();
        int size = aVar2.f3059zm.size();
        long j2 = -9223372036854775807L;
        for (int i3 = 0; i3 < size; i3++) {
            AbstractC1119a.b bVar = aVar2.f3059zm.get(i3);
            if (bVar.f3057bs == 1953654136) {
                Pair<Integer, C1121c> m4138w = m4138w(bVar.f3061zo);
                sparseArray.put(((Integer) m4138w.first).intValue(), (C1121c) m4138w.second);
            } else if (bVar.f3057bs == 1835362404) {
                j2 = m4139x(bVar.f3061zo);
            }
        }
        List<C1132n> m4073a = C1120b.m4073a(aVar, new C1188r(), j2, m4133i, (this.f3114jF & 16) != 0, false, (Function<C1129k, C1129k>) new Function() { // from class: com.applovin.exoplayer2.e.g.e$$ExternalSyntheticLambda0
            @Override // com.applovin.exoplayer2.common.base.Function
            public final Object apply(Object obj) {
                return C1123e.this.m4141a((C1129k) obj);
            }
        });
        int size2 = m4073a.size();
        if (this.f3122zO.size() == 0) {
            while (i2 < size2) {
                C1132n c1132n = m4073a.get(i2);
                C1129k c1129k = c1132n.f3225AG;
                this.f3122zO.put(c1129k.f3200zD, new b(this.f3116vG.mo3931y(i2, c1129k.f3196bs), c1132n, m4111a(sparseArray, c1129k.f3200zD)));
                this.f3113fH = Math.max(this.f3113fH, c1129k.f3198fH);
                i2++;
            }
            this.f3116vG.mo3930ig();
            return;
        }
        C1383a.checkState(this.f3122zO.size() == size2);
        while (i2 < size2) {
            C1132n c1132n2 = m4073a.get(i2);
            C1129k c1129k2 = c1132n2.f3225AG;
            this.f3122zO.get(c1129k2.f3200zD).m4144a(c1132n2, m4111a(sparseArray, c1129k2.f3200zD));
            i2++;
        }
    }

    /* renamed from: a */
    private C1121c m4111a(SparseArray<C1121c> sparseArray, int i2) {
        if (sparseArray.size() == 1) {
            return sparseArray.valueAt(0);
        }
        return (C1121c) C1383a.checkNotNull(sparseArray.get(i2));
    }

    /* renamed from: f */
    private void m4132f(AbstractC1119a.a aVar) throws C0891ai {
        m4114a(aVar, this.f3122zO, this.f3120zM != null, this.f3114jF, this.f3125zR);
        C1068e m4133i = m4133i(aVar.f3059zm);
        if (m4133i != null) {
            int size = this.f3122zO.size();
            for (int i2 = 0; i2 < size; i2++) {
                this.f3122zO.valueAt(i2).m4146c(m4133i);
            }
        }
        if (this.f3105Af != C7963C.TIME_UNSET) {
            int size2 = this.f3122zO.size();
            for (int i3 = 0; i3 < size2; i3++) {
                this.f3122zO.valueAt(i3).m4145aw(this.f3105Af);
            }
            this.f3105Af = C7963C.TIME_UNSET;
        }
    }

    /* renamed from: iM */
    private void m4135iM() {
        int i2;
        InterfaceC1194x[] interfaceC1194xArr = new InterfaceC1194x[2];
        this.f3110Ak = interfaceC1194xArr;
        InterfaceC1194x interfaceC1194x = this.f3131zX;
        int i3 = 0;
        if (interfaceC1194x != null) {
            interfaceC1194xArr[0] = interfaceC1194x;
            i2 = 1;
        } else {
            i2 = 0;
        }
        int i4 = 100;
        if ((this.f3114jF & 4) != 0) {
            interfaceC1194xArr[i2] = this.f3116vG.mo3931y(100, 5);
            i4 = 101;
            i2++;
        }
        InterfaceC1194x[] interfaceC1194xArr2 = (InterfaceC1194x[]) C1392ai.m5899e(this.f3110Ak, i2);
        this.f3110Ak = interfaceC1194xArr2;
        for (InterfaceC1194x interfaceC1194x2 : interfaceC1194xArr2) {
            interfaceC1194x2.mo4061j(f3099zL);
        }
        this.f3111Al = new InterfaceC1194x[this.f3121zN.size()];
        while (i3 < this.f3111Al.length) {
            InterfaceC1194x mo3931y = this.f3116vG.mo3931y(i4, 3);
            mo3931y.mo4061j(this.f3121zN.get(i3));
            this.f3111Al[i3] = mo3931y;
            i3++;
            i4++;
        }
    }

    /* renamed from: v */
    private void m4137v(C1417y c1417y) {
        long m5898e;
        String str;
        long m5898e2;
        String str2;
        long m6105pv;
        long j2;
        if (this.f3110Ak.length == 0) {
            return;
        }
        c1417y.m6077fx(8);
        int m4062cf = AbstractC1119a.m4062cf(c1417y.m6107px());
        if (m4062cf == 0) {
            String str3 = (String) C1383a.checkNotNull(c1417y.m6090pI());
            String str4 = (String) C1383a.checkNotNull(c1417y.m6090pI());
            long m6105pv2 = c1417y.m6105pv();
            m5898e = C1392ai.m5898e(c1417y.m6105pv(), 1000000L, m6105pv2);
            long j3 = this.f3106Ag;
            long j4 = j3 != C7963C.TIME_UNSET ? j3 + m5898e : -9223372036854775807L;
            str = str3;
            m5898e2 = C1392ai.m5898e(c1417y.m6105pv(), 1000L, m6105pv2);
            str2 = str4;
            m6105pv = c1417y.m6105pv();
            j2 = j4;
        } else {
            if (m4062cf != 1) {
                C1409q.m6001h("FragmentedMp4Extractor", "Skipping unsupported emsg version: " + m4062cf);
                return;
            }
            long m6105pv3 = c1417y.m6105pv();
            j2 = C1392ai.m5898e(c1417y.m6087pF(), 1000000L, m6105pv3);
            long m5898e3 = C1392ai.m5898e(c1417y.m6105pv(), 1000L, m6105pv3);
            long m6105pv4 = c1417y.m6105pv();
            str = (String) C1383a.checkNotNull(c1417y.m6090pI());
            m5898e2 = m5898e3;
            m6105pv = m6105pv4;
            str2 = (String) C1383a.checkNotNull(c1417y.m6090pI());
            m5898e = -9223372036854775807L;
        }
        byte[] bArr = new byte[c1417y.m6093pj()];
        c1417y.m6110r(bArr, 0, c1417y.m6093pj());
        C1417y c1417y2 = new C1417y(this.f3127zT.m4770a(new C1216a(str, str2, m5898e2, m6105pv, bArr)));
        int m6093pj = c1417y2.m6093pj();
        for (InterfaceC1194x interfaceC1194x : this.f3110Ak) {
            c1417y2.m6077fx(0);
            interfaceC1194x.mo4060c(c1417y2, m6093pj);
        }
        if (j2 == C7963C.TIME_UNSET) {
            this.f3130zW.addLast(new a(m5898e, m6093pj));
            this.f3104Ae += m6093pj;
            return;
        }
        C1390ag c1390ag = this.f3126zS;
        if (c1390ag != null) {
            j2 = c1390ag.m5834bs(j2);
        }
        for (InterfaceC1194x interfaceC1194x2 : this.f3110Ak) {
            interfaceC1194x2.mo4058a(j2, 1, m6093pj, 0, null);
        }
    }

    /* renamed from: w */
    private static Pair<Integer, C1121c> m4138w(C1417y c1417y) {
        c1417y.m6077fx(12);
        return Pair.create(Integer.valueOf(c1417y.m6107px()), new C1121c(c1417y.m6107px() - 1, c1417y.m6107px(), c1417y.m6107px(), c1417y.m6107px()));
    }

    /* renamed from: x */
    private static long m4139x(C1417y c1417y) {
        c1417y.m6077fx(8);
        return AbstractC1119a.m4062cf(c1417y.m6107px()) == 0 ? c1417y.m6105pv() : c1417y.m6087pF();
    }

    /* renamed from: a */
    private static void m4114a(AbstractC1119a.a aVar, SparseArray<b> sparseArray, boolean z, int i2, byte[] bArr) throws C0891ai {
        int size = aVar.f3060zn.size();
        for (int i3 = 0; i3 < size; i3++) {
            AbstractC1119a.a aVar2 = aVar.f3060zn.get(i3);
            if (aVar2.f3057bs == 1953653094) {
                m4124b(aVar2, sparseArray, z, i2, bArr);
            }
        }
    }

    /* renamed from: b */
    private static void m4124b(AbstractC1119a.a aVar, SparseArray<b> sparseArray, boolean z, int i2, byte[] bArr) throws C0891ai {
        b m4113a = m4113a(((AbstractC1119a.b) C1383a.checkNotNull(aVar.m4067ci(1952868452))).f3061zo, sparseArray, z);
        if (m4113a == null) {
            return;
        }
        C1131m c1131m = m4113a.f3136Ao;
        long j2 = c1131m.f3222Bo;
        boolean z2 = c1131m.f3223Bp;
        m4113a.m4147iN();
        m4113a.f3145Ax = true;
        AbstractC1119a.b m4067ci = aVar.m4067ci(1952867444);
        if (m4067ci != null && (i2 & 2) == 0) {
            c1131m.f3222Bo = m4140y(m4067ci.f3061zo);
            c1131m.f3223Bp = true;
        } else {
            c1131m.f3222Bo = j2;
            c1131m.f3223Bp = z2;
        }
        m4115a(aVar, m4113a, i2);
        C1130l m4210cp = m4113a.f3137Ap.f3225AG.m4210cp(((C1121c) C1383a.checkNotNull(c1131m.f3206AY)).f3089zF);
        AbstractC1119a.b m4067ci2 = aVar.m4067ci(1935763834);
        if (m4067ci2 != null) {
            m4118a((C1130l) C1383a.checkNotNull(m4210cp), m4067ci2.f3061zo, c1131m);
        }
        AbstractC1119a.b m4067ci3 = aVar.m4067ci(1935763823);
        if (m4067ci3 != null) {
            m4120a(m4067ci3.f3061zo, c1131m);
        }
        AbstractC1119a.b m4067ci4 = aVar.m4067ci(1936027235);
        if (m4067ci4 != null) {
            m4125b(m4067ci4.f3061zo, c1131m);
        }
        m4116a(aVar, m4210cp != null ? m4210cp.f3204tc : null, c1131m);
        int size = aVar.f3059zm.size();
        for (int i3 = 0; i3 < size; i3++) {
            AbstractC1119a.b bVar = aVar.f3059zm.get(i3);
            if (bVar.f3057bs == 1970628964) {
                m4121a(bVar.f3061zo, c1131m, bArr);
            }
        }
    }

    /* renamed from: a */
    private static void m4115a(AbstractC1119a.a aVar, b bVar, int i2) throws C0891ai {
        List<AbstractC1119a.b> list = aVar.f3059zm;
        int size = list.size();
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            AbstractC1119a.b bVar2 = list.get(i5);
            if (bVar2.f3057bs == 1953658222) {
                C1417y c1417y = bVar2.f3061zo;
                c1417y.m6077fx(12);
                int m6085pD = c1417y.m6085pD();
                if (m6085pD > 0) {
                    i4 += m6085pD;
                    i3++;
                }
            }
        }
        bVar.f3141At = 0;
        bVar.f3140As = 0;
        bVar.f3139Ar = 0;
        bVar.f3136Ao.m4212A(i3, i4);
        int i6 = 0;
        int i7 = 0;
        for (int i8 = 0; i8 < size; i8++) {
            AbstractC1119a.b bVar3 = list.get(i8);
            if (bVar3.f3057bs == 1953658222) {
                i7 = m4110a(bVar, i6, i2, bVar3.f3061zo, i7);
                i6++;
            }
        }
    }

    /* renamed from: a */
    private static void m4118a(C1130l c1130l, C1417y c1417y, C1131m c1131m) throws C0891ai {
        int i2;
        int i3 = c1130l.f3202AW;
        c1417y.m6077fx(8);
        if ((AbstractC1119a.m4063cg(c1417y.m6107px()) & 1) == 1) {
            c1417y.m6078fz(8);
        }
        int m6098po = c1417y.m6098po();
        int m6085pD = c1417y.m6085pD();
        if (m6085pD > c1131m.f3224jA) {
            throw C0891ai.m2645c("Saiz sample count " + m6085pD + " is greater than fragment sample count" + c1131m.f3224jA, null);
        }
        if (m6098po == 0) {
            boolean[] zArr = c1131m.f3218Bk;
            i2 = 0;
            for (int i4 = 0; i4 < m6085pD; i4++) {
                int m6098po2 = c1417y.m6098po();
                i2 += m6098po2;
                zArr[i4] = m6098po2 > i3;
            }
        } else {
            i2 = (m6098po * m6085pD) + 0;
            Arrays.fill(c1131m.f3218Bk, 0, m6085pD, m6098po > i3);
        }
        Arrays.fill(c1131m.f3218Bk, m6085pD, c1131m.f3224jA, false);
        if (i2 > 0) {
            c1131m.m4216cq(i2);
        }
    }

    /* renamed from: a */
    private static void m4120a(C1417y c1417y, C1131m c1131m) throws C0891ai {
        c1417y.m6077fx(8);
        int m6107px = c1417y.m6107px();
        if ((AbstractC1119a.m4063cg(m6107px) & 1) == 1) {
            c1417y.m6078fz(8);
        }
        int m6085pD = c1417y.m6085pD();
        if (m6085pD != 1) {
            throw C0891ai.m2645c("Unexpected saio entry count: " + m6085pD, null);
        }
        c1131m.f3209Bb += AbstractC1119a.m4062cf(m6107px) == 0 ? c1417y.m6105pv() : c1417y.m6087pF();
    }

    /* renamed from: a */
    private static b m4113a(C1417y c1417y, SparseArray<b> sparseArray, boolean z) {
        int i2;
        int i3;
        int i4;
        int i5;
        c1417y.m6077fx(8);
        int m4063cg = AbstractC1119a.m4063cg(c1417y.m6107px());
        b valueAt = z ? sparseArray.valueAt(0) : sparseArray.get(c1417y.m6107px());
        if (valueAt == null) {
            return null;
        }
        if ((m4063cg & 1) != 0) {
            long m6087pF = c1417y.m6087pF();
            valueAt.f3136Ao.f3208Ba = m6087pF;
            valueAt.f3136Ao.f3209Bb = m6087pF;
        }
        C1121c c1121c = valueAt.f3138Aq;
        if ((m4063cg & 2) != 0) {
            i2 = c1417y.m6107px() - 1;
        } else {
            i2 = c1121c.f3089zF;
        }
        if ((m4063cg & 8) != 0) {
            i3 = c1417y.m6107px();
        } else {
            i3 = c1121c.f3090zG;
        }
        if ((m4063cg & 16) != 0) {
            i4 = c1417y.m6107px();
        } else {
            i4 = c1121c.f3088oW;
        }
        if ((m4063cg & 32) != 0) {
            i5 = c1417y.m6107px();
        } else {
            i5 = c1121c.f3087jF;
        }
        valueAt.f3136Ao.f3206AY = new C1121c(i2, i3, i4, i5);
        return valueAt;
    }

    /* renamed from: y */
    private static long m4140y(C1417y c1417y) {
        c1417y.m6077fx(8);
        return AbstractC1119a.m4062cf(c1417y.m6107px()) == 1 ? c1417y.m6087pF() : c1417y.m6105pv();
    }

    /* renamed from: a */
    private static int m4110a(b bVar, int i2, int i3, C1417y c1417y, int i4) throws C0891ai {
        boolean z;
        int i5;
        boolean z2;
        int i6;
        boolean z3;
        boolean z4;
        boolean z5;
        b bVar2 = bVar;
        c1417y.m6077fx(8);
        int m4063cg = AbstractC1119a.m4063cg(c1417y.m6107px());
        C1129k c1129k = bVar2.f3137Ap.f3225AG;
        C1131m c1131m = bVar2.f3136Ao;
        C1121c c1121c = (C1121c) C1392ai.m5848R(c1131m.f3206AY);
        c1131m.f3212Be[i2] = c1417y.m6085pD();
        c1131m.f3211Bd[i2] = c1131m.f3208Ba;
        if ((m4063cg & 1) != 0) {
            long[] jArr = c1131m.f3211Bd;
            jArr[i2] = jArr[i2] + c1417y.m6107px();
        }
        boolean z6 = (m4063cg & 4) != 0;
        int i7 = c1121c.f3087jF;
        if (z6) {
            i7 = c1417y.m6107px();
        }
        boolean z7 = (m4063cg & 256) != 0;
        boolean z8 = (m4063cg & 512) != 0;
        boolean z9 = (m4063cg & 1024) != 0;
        boolean z10 = (m4063cg & 2048) != 0;
        long j2 = 0;
        if (c1129k.f3193AS != null && c1129k.f3193AS.length == 1 && c1129k.f3193AS[0] == 0) {
            j2 = C1392ai.m5898e(((long[]) C1392ai.m5848R(c1129k.f3194AT))[0], 1000000L, c1129k.f3190AP);
        }
        int[] iArr = c1131m.f3213Bf;
        int[] iArr2 = c1131m.f3214Bg;
        long[] jArr2 = c1131m.f3215Bh;
        boolean[] zArr = c1131m.f3216Bi;
        int i8 = i7;
        boolean z11 = c1129k.f3196bs == 2 && (i3 & 1) != 0;
        int i9 = i4 + c1131m.f3212Be[i2];
        boolean z12 = z11;
        long j3 = c1129k.f3190AP;
        long j4 = j2;
        long j5 = c1131m.f3222Bo;
        int i10 = i4;
        while (i10 < i9) {
            int m4127cl = m4127cl(z7 ? c1417y.m6107px() : c1121c.f3090zG);
            if (z8) {
                z = z7;
                i5 = c1417y.m6107px();
            } else {
                z = z7;
                i5 = c1121c.f3088oW;
            }
            int m4127cl2 = m4127cl(i5);
            if (z9) {
                z2 = z6;
                i6 = c1417y.m6107px();
            } else if (i10 == 0 && z6) {
                z2 = z6;
                i6 = i8;
            } else {
                z2 = z6;
                i6 = c1121c.f3087jF;
            }
            if (z10) {
                z3 = z10;
                z4 = z8;
                z5 = z9;
                iArr2[i10] = (int) ((c1417y.m6107px() * 1000000) / j3);
            } else {
                z3 = z10;
                z4 = z8;
                z5 = z9;
                iArr2[i10] = 0;
            }
            jArr2[i10] = C1392ai.m5898e(j5, 1000000L, j3) - j4;
            if (!c1131m.f3223Bp) {
                jArr2[i10] = jArr2[i10] + bVar2.f3137Ap.f3227fH;
            }
            iArr[i10] = m4127cl2;
            zArr[i10] = ((i6 >> 16) & 1) == 0 && (!z12 || i10 == 0);
            j5 += m4127cl;
            i10++;
            bVar2 = bVar;
            z7 = z;
            j3 = j3;
            z6 = z2;
            z10 = z3;
            z8 = z4;
            z9 = z5;
        }
        c1131m.f3222Bo = j5;
        return i9;
    }

    /* renamed from: cl */
    private static int m4127cl(int i2) throws C0891ai {
        if (i2 >= 0) {
            return i2;
        }
        throw C0891ai.m2645c("Unexpected negative value: " + i2, null);
    }

    /* renamed from: a */
    private static void m4121a(C1417y c1417y, C1131m c1131m, byte[] bArr) throws C0891ai {
        c1417y.m6077fx(8);
        c1417y.m6110r(bArr, 0, 16);
        if (Arrays.equals(bArr, f3098zK)) {
            m4119a(c1417y, 16, c1131m);
        }
    }

    /* renamed from: b */
    private static void m4125b(C1417y c1417y, C1131m c1131m) throws C0891ai {
        m4119a(c1417y, 0, c1131m);
    }

    /* renamed from: a */
    private static void m4119a(C1417y c1417y, int i2, C1131m c1131m) throws C0891ai {
        c1417y.m6077fx(i2 + 8);
        int m4063cg = AbstractC1119a.m4063cg(c1417y.m6107px());
        if ((m4063cg & 1) != 0) {
            throw C0891ai.m2646p("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean z = (m4063cg & 2) != 0;
        int m6085pD = c1417y.m6085pD();
        if (m6085pD == 0) {
            Arrays.fill(c1131m.f3218Bk, 0, c1131m.f3224jA, false);
            return;
        }
        if (m6085pD != c1131m.f3224jA) {
            throw C0891ai.m2645c("Senc sample count " + m6085pD + " is different from fragment sample count" + c1131m.f3224jA, null);
        }
        Arrays.fill(c1131m.f3218Bk, 0, m6085pD, z);
        c1131m.m4216cq(c1417y.m6093pj());
        c1131m.m4213E(c1417y);
    }

    /* renamed from: a */
    private static void m4116a(AbstractC1119a.a aVar, String str, C1131m c1131m) throws C0891ai {
        byte[] bArr = null;
        C1417y c1417y = null;
        C1417y c1417y2 = null;
        for (int i2 = 0; i2 < aVar.f3059zm.size(); i2++) {
            AbstractC1119a.b bVar = aVar.f3059zm.get(i2);
            C1417y c1417y3 = bVar.f3061zo;
            if (bVar.f3057bs == 1935828848) {
                c1417y3.m6077fx(12);
                if (c1417y3.m6107px() == 1936025959) {
                    c1417y = c1417y3;
                }
            } else if (bVar.f3057bs == 1936158820) {
                c1417y3.m6077fx(12);
                if (c1417y3.m6107px() == 1936025959) {
                    c1417y2 = c1417y3;
                }
            }
        }
        if (c1417y == null || c1417y2 == null) {
            return;
        }
        c1417y.m6077fx(8);
        int m4062cf = AbstractC1119a.m4062cf(c1417y.m6107px());
        c1417y.m6078fz(4);
        if (m4062cf == 1) {
            c1417y.m6078fz(4);
        }
        if (c1417y.m6107px() != 1) {
            throw C0891ai.m2646p("Entry count in sbgp != 1 (unsupported).");
        }
        c1417y2.m6077fx(8);
        int m4062cf2 = AbstractC1119a.m4062cf(c1417y2.m6107px());
        c1417y2.m6078fz(4);
        if (m4062cf2 == 1) {
            if (c1417y2.m6105pv() == 0) {
                throw C0891ai.m2646p("Variable length description in sgpd found (unsupported)");
            }
        } else if (m4062cf2 >= 2) {
            c1417y2.m6078fz(4);
        }
        if (c1417y2.m6105pv() != 1) {
            throw C0891ai.m2646p("Entry count in sgpd != 1 (unsupported).");
        }
        c1417y2.m6078fz(1);
        int m6098po = c1417y2.m6098po();
        int i3 = (m6098po & PsExtractor.VIDEO_STREAM_MASK) >> 4;
        int i4 = m6098po & 15;
        boolean z = c1417y2.m6098po() == 1;
        if (z) {
            int m6098po2 = c1417y2.m6098po();
            byte[] bArr2 = new byte[16];
            c1417y2.m6110r(bArr2, 0, 16);
            if (m6098po2 == 0) {
                int m6098po3 = c1417y2.m6098po();
                bArr = new byte[m6098po3];
                c1417y2.m6110r(bArr, 0, m6098po3);
            }
            c1131m.f3217Bj = true;
            c1131m.f3219Bl = new C1130l(z, str, m6098po2, bArr2, i3, i4, bArr);
        }
    }

    /* renamed from: c */
    private static Pair<Long, C1091c> m4126c(C1417y c1417y, long j2) throws C0891ai {
        long m6087pF;
        long m6087pF2;
        c1417y.m6077fx(8);
        int m4062cf = AbstractC1119a.m4062cf(c1417y.m6107px());
        c1417y.m6078fz(4);
        long m6105pv = c1417y.m6105pv();
        if (m4062cf == 0) {
            m6087pF = c1417y.m6105pv();
            m6087pF2 = c1417y.m6105pv();
        } else {
            m6087pF = c1417y.m6087pF();
            m6087pF2 = c1417y.m6087pF();
        }
        long j3 = m6087pF;
        long j4 = j2 + m6087pF2;
        long m5898e = C1392ai.m5898e(j3, 1000000L, m6105pv);
        c1417y.m6078fz(2);
        int m6099pp = c1417y.m6099pp();
        int[] iArr = new int[m6099pp];
        long[] jArr = new long[m6099pp];
        long[] jArr2 = new long[m6099pp];
        long[] jArr3 = new long[m6099pp];
        long j5 = j3;
        long j6 = m5898e;
        int i2 = 0;
        while (i2 < m6099pp) {
            int m6107px = c1417y.m6107px();
            if ((m6107px & Integer.MIN_VALUE) != 0) {
                throw C0891ai.m2645c("Unhandled indirect reference", null);
            }
            long m6105pv2 = c1417y.m6105pv();
            iArr[i2] = m6107px & Integer.MAX_VALUE;
            jArr[i2] = j4;
            jArr3[i2] = j6;
            long j7 = j5 + m6105pv2;
            long[] jArr4 = jArr2;
            long[] jArr5 = jArr3;
            int i3 = m6099pp;
            long m5898e2 = C1392ai.m5898e(j7, 1000000L, m6105pv);
            jArr4[i2] = m5898e2 - jArr5[i2];
            c1417y.m6078fz(4);
            j4 += r1[i2];
            i2++;
            iArr = iArr;
            jArr3 = jArr5;
            jArr2 = jArr4;
            jArr = jArr;
            m6099pp = i3;
            j5 = j7;
            j6 = m5898e2;
        }
        return Pair.create(Long.valueOf(m5898e), new C1091c(iArr, jArr, jArr2, jArr3));
    }

    /* renamed from: I */
    private void m4108I(InterfaceC1143i interfaceC1143i) throws IOException {
        int size = this.f3122zO.size();
        long j2 = Long.MAX_VALUE;
        b bVar = null;
        for (int i2 = 0; i2 < size; i2++) {
            C1131m c1131m = this.f3122zO.valueAt(i2).f3136Ao;
            if (c1131m.f3221Bn && c1131m.f3209Bb < j2) {
                j2 = c1131m.f3209Bb;
                bVar = this.f3122zO.valueAt(i2);
            }
        }
        if (bVar == null) {
            this.f3132zY = 3;
            return;
        }
        int mo3926ie = (int) (j2 - interfaceC1143i.mo3926ie());
        if (mo3926ie < 0) {
            throw C0891ai.m2645c("Offset to encryption data was negative.", null);
        }
        interfaceC1143i.mo3949bH(mo3926ie);
        bVar.f3136Ao.m4214M(interfaceC1143i);
    }

    /* renamed from: J */
    private boolean m4109J(InterfaceC1143i interfaceC1143i) throws IOException {
        int mo4056a;
        b bVar = this.f3107Ah;
        Throwable th = null;
        if (bVar == null) {
            bVar = m4112a(this.f3122zO);
            if (bVar == null) {
                int mo3926ie = (int) (this.f3103Ad - interfaceC1143i.mo3926ie());
                if (mo3926ie < 0) {
                    throw C0891ai.m2645c("Offset to end of mdat was negative.", null);
                }
                interfaceC1143i.mo3949bH(mo3926ie);
                m4134iL();
                return false;
            }
            int m4149iP = (int) (bVar.m4149iP() - interfaceC1143i.mo3926ie());
            if (m4149iP < 0) {
                C1409q.m6001h("FragmentedMp4Extractor", "Ignoring negative offset to sample data.");
                m4149iP = 0;
            }
            interfaceC1143i.mo3949bH(m4149iP);
            this.f3107Ah = bVar;
        }
        int i2 = 4;
        int i3 = 1;
        if (this.f3132zY == 3) {
            this.f3108Ai = bVar.m4150iQ();
            if (bVar.f3139Ar < bVar.f3142Au) {
                interfaceC1143i.mo3949bH(this.f3108Ai);
                bVar.m4153iT();
                if (!bVar.m4152iS()) {
                    this.f3107Ah = null;
                }
                this.f3132zY = 3;
                return true;
            }
            if (bVar.f3137Ap.f3225AG.f3192AR == 1) {
                this.f3108Ai -= 8;
                interfaceC1143i.mo3949bH(8);
            }
            if ("audio/ac4".equals(bVar.f3137Ap.f3225AG.f3197dU.f5539dz)) {
                this.f3118xJ = bVar.m4155z(this.f3108Ai, 7);
                C0912c.m2903a(this.f3108Ai, this.f3115uO);
                bVar.f3147wl.mo4060c(this.f3115uO, 7);
                this.f3118xJ += 7;
            } else {
                this.f3118xJ = bVar.m4155z(this.f3108Ai, 0);
            }
            this.f3108Ai += this.f3118xJ;
            this.f3132zY = 4;
            this.f3119xK = 0;
        }
        C1129k c1129k = bVar.f3137Ap.f3225AG;
        InterfaceC1194x interfaceC1194x = bVar.f3147wl;
        long m4148iO = bVar.m4148iO();
        C1390ag c1390ag = this.f3126zS;
        if (c1390ag != null) {
            m4148iO = c1390ag.m5834bs(m4148iO);
        }
        long j2 = m4148iO;
        if (c1129k.f3199wo == 0) {
            while (true) {
                int i4 = this.f3118xJ;
                int i5 = this.f3108Ai;
                if (i4 >= i5) {
                    break;
                }
                this.f3118xJ += interfaceC1194x.mo4056a((InterfaceC1362g) interfaceC1143i, i5 - i4, false);
            }
        } else {
            byte[] m6079hO = this.f3123zP.m6079hO();
            m6079hO[0] = 0;
            m6079hO[1] = 0;
            m6079hO[2] = 0;
            int i6 = c1129k.f3199wo + 1;
            int i7 = 4 - c1129k.f3199wo;
            while (this.f3118xJ < this.f3108Ai) {
                int i8 = this.f3119xK;
                if (i8 == 0) {
                    interfaceC1143i.mo3944a(m6079hO, i7, i6);
                    this.f3123zP.m6077fx(0);
                    int m6107px = this.f3123zP.m6107px();
                    if (m6107px < i3) {
                        throw C0891ai.m2645c("Invalid NAL length", th);
                    }
                    this.f3119xK = m6107px - 1;
                    this.f3117wm.m6077fx(0);
                    interfaceC1194x.mo4060c(this.f3117wm, i2);
                    interfaceC1194x.mo4060c(this.f3123zP, i3);
                    this.f3109Aj = this.f3111Al.length > 0 && C1414v.m6029a(c1129k.f3197dU.f5539dz, m6079hO[i2]);
                    this.f3118xJ += 5;
                    this.f3108Ai += i7;
                } else {
                    if (this.f3109Aj) {
                        this.f3124zQ.m6069U(i8);
                        interfaceC1143i.mo3944a(this.f3124zQ.m6079hO(), 0, this.f3119xK);
                        interfaceC1194x.mo4060c(this.f3124zQ, this.f3119xK);
                        mo4056a = this.f3119xK;
                        int m6031i = C1414v.m6031i(this.f3124zQ.m6079hO(), this.f3124zQ.m6094pk());
                        this.f3124zQ.m6077fx(MimeTypes.VIDEO_H265.equals(c1129k.f3197dU.f5539dz) ? 1 : 0);
                        this.f3124zQ.m6074fA(m6031i);
                        C1088b.m3874a(j2, this.f3124zQ, this.f3111Al);
                    } else {
                        mo4056a = interfaceC1194x.mo4056a((InterfaceC1362g) interfaceC1143i, i8, false);
                    }
                    this.f3118xJ += mo4056a;
                    this.f3119xK -= mo4056a;
                    th = null;
                    i2 = 4;
                    i3 = 1;
                }
            }
        }
        int m4151iR = bVar.m4151iR();
        C1130l m4154iU = bVar.m4154iU();
        interfaceC1194x.mo4058a(j2, m4151iR, this.f3108Ai, 0, m4154iU != null ? m4154iU.f3205xZ : null);
        m4123av(j2);
        if (!bVar.m4152iS()) {
            this.f3107Ah = null;
        }
        this.f3132zY = 3;
        return true;
    }

    /* renamed from: av */
    private void m4123av(long j2) {
        while (!this.f3130zW.isEmpty()) {
            a removeFirst = this.f3130zW.removeFirst();
            this.f3104Ae -= removeFirst.f3135oW;
            long j3 = removeFirst.f3134An + j2;
            C1390ag c1390ag = this.f3126zS;
            if (c1390ag != null) {
                j3 = c1390ag.m5834bs(j3);
            }
            for (InterfaceC1194x interfaceC1194x : this.f3110Ak) {
                interfaceC1194x.mo4058a(j3, 1, removeFirst.f3135oW, this.f3104Ae, null);
            }
        }
    }

    /* renamed from: a */
    private static b m4112a(SparseArray<b> sparseArray) {
        int size = sparseArray.size();
        b bVar = null;
        long j2 = Long.MAX_VALUE;
        for (int i2 = 0; i2 < size; i2++) {
            b valueAt = sparseArray.valueAt(i2);
            if ((valueAt.f3145Ax || valueAt.f3139Ar != valueAt.f3137Ap.f3228jA) && (!valueAt.f3145Ax || valueAt.f3141At != valueAt.f3136Ao.f3210Bc)) {
                long m4149iP = valueAt.m4149iP();
                if (m4149iP < j2) {
                    bVar = valueAt;
                    j2 = m4149iP;
                }
            }
        }
        return bVar;
    }

    /* renamed from: i */
    private static C1068e m4133i(List<AbstractC1119a.b> list) {
        int size = list.size();
        ArrayList arrayList = null;
        for (int i2 = 0; i2 < size; i2++) {
            AbstractC1119a.b bVar = list.get(i2);
            if (bVar.f3057bs == 1886614376) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                byte[] m6079hO = bVar.f3061zo.m6079hO();
                UUID m4193x = C1126h.m4193x(m6079hO);
                if (m4193x == null) {
                    C1409q.m6001h("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList.add(new C1068e.a(m4193x, MimeTypes.VIDEO_MP4, m6079hO));
                }
            }
        }
        if (arrayList == null) {
            return null;
        }
        return new C1068e(arrayList);
    }

    /* renamed from: com.applovin.exoplayer2.e.g.e$a */
    private static final class a {

        /* renamed from: An */
        public final long f3134An;

        /* renamed from: oW */
        public final int f3135oW;

        public a(long j2, int i2) {
            this.f3134An = j2;
            this.f3135oW = i2;
        }
    }

    /* renamed from: com.applovin.exoplayer2.e.g.e$b */
    private static final class b {

        /* renamed from: Ap */
        public C1132n f3137Ap;

        /* renamed from: Aq */
        public C1121c f3138Aq;

        /* renamed from: Ar */
        public int f3139Ar;

        /* renamed from: As */
        public int f3140As;

        /* renamed from: At */
        public int f3141At;

        /* renamed from: Au */
        public int f3142Au;

        /* renamed from: Ax */
        private boolean f3145Ax;

        /* renamed from: wl */
        public final InterfaceC1194x f3147wl;

        /* renamed from: Ao */
        public final C1131m f3136Ao = new C1131m();

        /* renamed from: uO */
        public final C1417y f3146uO = new C1417y();

        /* renamed from: Av */
        private final C1417y f3143Av = new C1417y(1);

        /* renamed from: Aw */
        private final C1417y f3144Aw = new C1417y();

        public b(InterfaceC1194x interfaceC1194x, C1132n c1132n, C1121c c1121c) {
            this.f3147wl = interfaceC1194x;
            this.f3137Ap = c1132n;
            this.f3138Aq = c1121c;
            m4144a(c1132n, c1121c);
        }

        /* renamed from: a */
        public void m4144a(C1132n c1132n, C1121c c1121c) {
            this.f3137Ap = c1132n;
            this.f3138Aq = c1121c;
            this.f3147wl.mo4061j(c1132n.f3225AG.f3197dU);
            m4147iN();
        }

        /* renamed from: c */
        public void m4146c(C1068e c1068e) {
            C1130l m4210cp = this.f3137Ap.f3225AG.m4210cp(((C1121c) C1392ai.m5848R(this.f3136Ao.f3206AY)).f3089zF);
            this.f3147wl.mo4061j(this.f3137Ap.f3225AG.f3197dU.m6649bR().m6698a(c1068e.m3734B(m4210cp != null ? m4210cp.f3204tc : null)).m6702bT());
        }

        /* renamed from: iN */
        public void m4147iN() {
            this.f3136Ao.m4215Y();
            this.f3139Ar = 0;
            this.f3141At = 0;
            this.f3140As = 0;
            this.f3142Au = 0;
            this.f3145Ax = false;
        }

        /* renamed from: aw */
        public void m4145aw(long j2) {
            for (int i2 = this.f3139Ar; i2 < this.f3136Ao.f3224jA && this.f3136Ao.m4217cr(i2) < j2; i2++) {
                if (this.f3136Ao.f3216Bi[i2]) {
                    this.f3142Au = i2;
                }
            }
        }

        /* renamed from: iO */
        public long m4148iO() {
            if (!this.f3145Ax) {
                return this.f3137Ap.f3226Bq[this.f3139Ar];
            }
            return this.f3136Ao.m4217cr(this.f3139Ar);
        }

        /* renamed from: iP */
        public long m4149iP() {
            if (!this.f3145Ax) {
                return this.f3137Ap.f3230tS[this.f3139Ar];
            }
            return this.f3136Ao.f3211Bd[this.f3141At];
        }

        /* renamed from: iQ */
        public int m4150iQ() {
            if (!this.f3145Ax) {
                return this.f3137Ap.f3229tR[this.f3139Ar];
            }
            return this.f3136Ao.f3213Bf[this.f3139Ar];
        }

        /* renamed from: iR */
        public int m4151iR() {
            int i2;
            if (!this.f3145Ax) {
                i2 = this.f3137Ap.f3232zJ[this.f3139Ar];
            } else {
                i2 = this.f3136Ao.f3216Bi[this.f3139Ar] ? 1 : 0;
            }
            return m4154iU() != null ? i2 | 1073741824 : i2;
        }

        /* renamed from: iS */
        public boolean m4152iS() {
            this.f3139Ar++;
            if (!this.f3145Ax) {
                return false;
            }
            int i2 = this.f3140As + 1;
            this.f3140As = i2;
            int[] iArr = this.f3136Ao.f3212Be;
            int i3 = this.f3141At;
            if (i2 != iArr[i3]) {
                return true;
            }
            this.f3141At = i3 + 1;
            this.f3140As = 0;
            return false;
        }

        /* renamed from: z */
        public int m4155z(int i2, int i3) {
            C1417y c1417y;
            int length;
            C1130l m4154iU = m4154iU();
            if (m4154iU == null) {
                return 0;
            }
            if (m4154iU.f3202AW != 0) {
                c1417y = this.f3136Ao.f3220Bm;
                length = m4154iU.f3202AW;
            } else {
                byte[] bArr = (byte[]) C1392ai.m5848R(m4154iU.f3203AX);
                this.f3144Aw.m6081l(bArr, bArr.length);
                c1417y = this.f3144Aw;
                length = bArr.length;
            }
            boolean m4218cs = this.f3136Ao.m4218cs(this.f3139Ar);
            boolean z = m4218cs || i3 != 0;
            this.f3143Av.m6079hO()[0] = (byte) ((z ? 128 : 0) | length);
            this.f3143Av.m6077fx(0);
            this.f3147wl.mo4059a(this.f3143Av, 1, 1);
            this.f3147wl.mo4059a(c1417y, length, 1);
            if (!z) {
                return length + 1;
            }
            if (!m4218cs) {
                this.f3146uO.m6069U(8);
                byte[] m6079hO = this.f3146uO.m6079hO();
                m6079hO[0] = 0;
                m6079hO[1] = 1;
                m6079hO[2] = (byte) ((i3 >> 8) & 255);
                m6079hO[3] = (byte) (i3 & 255);
                m6079hO[4] = (byte) ((i2 >> 24) & 255);
                m6079hO[5] = (byte) ((i2 >> 16) & 255);
                m6079hO[6] = (byte) ((i2 >> 8) & 255);
                m6079hO[7] = (byte) (i2 & 255);
                this.f3147wl.mo4059a(this.f3146uO, 8, 1);
                return length + 1 + 8;
            }
            C1417y c1417y2 = this.f3136Ao.f3220Bm;
            int m6099pp = c1417y2.m6099pp();
            c1417y2.m6078fz(-2);
            int i4 = (m6099pp * 6) + 2;
            if (i3 != 0) {
                this.f3146uO.m6069U(i4);
                byte[] m6079hO2 = this.f3146uO.m6079hO();
                c1417y2.m6110r(m6079hO2, 0, i4);
                int i5 = (((m6079hO2[2] & 255) << 8) | (m6079hO2[3] & 255)) + i3;
                m6079hO2[2] = (byte) ((i5 >> 8) & 255);
                m6079hO2[3] = (byte) (i5 & 255);
                c1417y2 = this.f3146uO;
            }
            this.f3147wl.mo4059a(c1417y2, i4, 1);
            return length + 1 + i4;
        }

        /* renamed from: iT */
        public void m4153iT() {
            C1130l m4154iU = m4154iU();
            if (m4154iU == null) {
                return;
            }
            C1417y c1417y = this.f3136Ao.f3220Bm;
            if (m4154iU.f3202AW != 0) {
                c1417y.m6078fz(m4154iU.f3202AW);
            }
            if (this.f3136Ao.m4218cs(this.f3139Ar)) {
                c1417y.m6078fz(c1417y.m6099pp() * 6);
            }
        }

        /* renamed from: iU */
        public C1130l m4154iU() {
            C1130l m4210cp;
            if (!this.f3145Ax) {
                return null;
            }
            int i2 = ((C1121c) C1392ai.m5848R(this.f3136Ao.f3206AY)).f3089zF;
            if (this.f3136Ao.f3219Bl != null) {
                m4210cp = this.f3136Ao.f3219Bl;
            } else {
                m4210cp = this.f3137Ap.f3225AG.m4210cp(i2);
            }
            if (m4210cp == null || !m4210cp.f3201AV) {
                return null;
            }
            return m4210cp;
        }
    }
}
