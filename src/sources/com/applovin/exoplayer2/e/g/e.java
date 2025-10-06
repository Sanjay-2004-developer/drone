package com.applovin.exoplayer2.e.g;

import android.net.Uri;
import android.util.Pair;
import android.util.SparseArray;
import com.applovin.exoplayer2.ai;
import com.applovin.exoplayer2.common.base.Function;
import com.applovin.exoplayer2.d.e;
import com.applovin.exoplayer2.e.g.a;
import com.applovin.exoplayer2.e.r;
import com.applovin.exoplayer2.e.u;
import com.applovin.exoplayer2.e.v;
import com.applovin.exoplayer2.e.x;
import com.applovin.exoplayer2.l.ag;
import com.applovin.exoplayer2.l.q;
import com.applovin.exoplayer2.l.y;
import com.applovin.exoplayer2.v;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* loaded from: classes.dex */
public class e implements com.applovin.exoplayer2.e.h {
    public static final com.applovin.exoplayer2.e.l vq = new com.applovin.exoplayer2.e.l() { // from class: com.applovin.exoplayer2.e.g.e$$ExternalSyntheticLambda1
        @Override // com.applovin.exoplayer2.e.l
        public /* synthetic */ com.applovin.exoplayer2.e.h[] a(Uri uri, Map map) {
            com.applovin.exoplayer2.e.h[] createExtractors;
            createExtractors = createExtractors();
            return createExtractors;
        }

        @Override // com.applovin.exoplayer2.e.l
        public final com.applovin.exoplayer2.e.h[] createExtractors() {
            com.applovin.exoplayer2.e.h[] ih;
            ih = e.ih();
            return ih;
        }
    };
    private static final byte[] zK = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
    private static final v zL = new v.a().m(MimeTypes.APPLICATION_EMSG).bT();
    private long Aa;
    private int Ab;
    private y Ac;
    private long Ad;
    private int Ae;
    private long Af;
    private long Ag;
    private b Ah;
    private int Ai;
    private boolean Aj;
    private x[] Ak;
    private x[] Al;
    private boolean Am;
    private long fH;
    private final int jF;
    private final y uO;
    private com.applovin.exoplayer2.e.j vG;
    private final y wm;
    private int xJ;
    private int xK;
    private final k zM;
    private final List<v> zN;
    private final SparseArray<b> zO;
    private final y zP;
    private final y zQ;
    private final byte[] zR;
    private final ag zS;
    private final com.applovin.exoplayer2.g.b.c zT;
    private final y zU;
    private final ArrayDeque<a.C0034a> zV;
    private final ArrayDeque<a> zW;
    private final x zX;
    private int zY;
    private int zZ;

    private static boolean cm(int i2) {
        return i2 == 1751411826 || i2 == 1835296868 || i2 == 1836476516 || i2 == 1936286840 || i2 == 1937011556 || i2 == 1937011827 || i2 == 1668576371 || i2 == 1937011555 || i2 == 1937011578 || i2 == 1937013298 || i2 == 1937007471 || i2 == 1668232756 || i2 == 1937011571 || i2 == 1952867444 || i2 == 1952868452 || i2 == 1953196132 || i2 == 1953654136 || i2 == 1953658222 || i2 == 1886614376 || i2 == 1935763834 || i2 == 1935763823 || i2 == 1936027235 || i2 == 1970628964 || i2 == 1935828848 || i2 == 1936158820 || i2 == 1701606260 || i2 == 1835362404 || i2 == 1701671783;
    }

    private static boolean cn(int i2) {
        return i2 == 1836019574 || i2 == 1953653099 || i2 == 1835297121 || i2 == 1835626086 || i2 == 1937007212 || i2 == 1836019558 || i2 == 1953653094 || i2 == 1836475768 || i2 == 1701082227;
    }

    protected k a(k kVar) {
        return kVar;
    }

    @Override // com.applovin.exoplayer2.e.h
    public void release() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.applovin.exoplayer2.e.h[] ih() {
        return new com.applovin.exoplayer2.e.h[]{new e()};
    }

    public e() {
        this(0);
    }

    public e(int i2) {
        this(i2, null);
    }

    public e(int i2, ag agVar) {
        this(i2, agVar, null, Collections.emptyList());
    }

    public e(int i2, ag agVar, k kVar, List<v> list) {
        this(i2, agVar, kVar, list, null);
    }

    public e(int i2, ag agVar, k kVar, List<v> list, x xVar) {
        this.jF = i2;
        this.zS = agVar;
        this.zM = kVar;
        this.zN = Collections.unmodifiableList(list);
        this.zX = xVar;
        this.zT = new com.applovin.exoplayer2.g.b.c();
        this.zU = new y(16);
        this.wm = new y(com.applovin.exoplayer2.l.v.abK);
        this.zP = new y(5);
        this.zQ = new y();
        byte[] bArr = new byte[16];
        this.zR = bArr;
        this.uO = new y(bArr);
        this.zV = new ArrayDeque<>();
        this.zW = new ArrayDeque<>();
        this.zO = new SparseArray<>();
        this.fH = C.TIME_UNSET;
        this.Af = C.TIME_UNSET;
        this.Ag = C.TIME_UNSET;
        this.vG = com.applovin.exoplayer2.e.j.uw;
        this.Ak = new x[0];
        this.Al = new x[0];
    }

    @Override // com.applovin.exoplayer2.e.h
    public boolean a(com.applovin.exoplayer2.e.i iVar) throws IOException {
        return j.L(iVar);
    }

    @Override // com.applovin.exoplayer2.e.h
    public void a(com.applovin.exoplayer2.e.j jVar) {
        this.vG = jVar;
        iL();
        iM();
        k kVar = this.zM;
        if (kVar != null) {
            this.zO.put(0, new b(jVar.y(0, kVar.bs), new n(this.zM, new long[0], new int[0], 0, new long[0], new int[0], 0L), new c(0, 0, 0, 0)));
            this.vG.ig();
        }
    }

    @Override // com.applovin.exoplayer2.e.h
    public void o(long j2, long j3) {
        int size = this.zO.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.zO.valueAt(i2).iN();
        }
        this.zW.clear();
        this.Ae = 0;
        this.Af = j3;
        this.zV.clear();
        iL();
    }

    @Override // com.applovin.exoplayer2.e.h
    public int b(com.applovin.exoplayer2.e.i iVar, u uVar) throws IOException {
        while (true) {
            int i2 = this.zY;
            if (i2 != 0) {
                if (i2 == 1) {
                    H(iVar);
                } else if (i2 == 2) {
                    I(iVar);
                } else if (J(iVar)) {
                    return 0;
                }
            } else if (!G(iVar)) {
                return -1;
            }
        }
    }

    private void iL() {
        this.zY = 0;
        this.Ab = 0;
    }

    private boolean G(com.applovin.exoplayer2.e.i iVar) throws IOException {
        if (this.Ab == 0) {
            if (!iVar.a(this.zU.hO(), 0, 8, true)) {
                return false;
            }
            this.Ab = 8;
            this.zU.fx(0);
            this.Aa = this.zU.pv();
            this.zZ = this.zU.px();
        }
        long j2 = this.Aa;
        if (j2 == 1) {
            iVar.a(this.zU.hO(), 8, 8);
            this.Ab += 8;
            this.Aa = this.zU.pF();
        } else if (j2 == 0) {
            long mo123if = iVar.mo123if();
            if (mo123if == -1 && !this.zV.isEmpty()) {
                mo123if = this.zV.peek().zl;
            }
            if (mo123if != -1) {
                this.Aa = (mo123if - iVar.ie()) + this.Ab;
            }
        }
        if (this.Aa < this.Ab) {
            throw ai.p("Atom size less than header length (unsupported).");
        }
        long ie = iVar.ie() - this.Ab;
        int i2 = this.zZ;
        if ((i2 == 1836019558 || i2 == 1835295092) && !this.Am) {
            this.vG.a(new v.b(this.fH, ie));
            this.Am = true;
        }
        if (this.zZ == 1836019558) {
            int size = this.zO.size();
            for (int i3 = 0; i3 < size; i3++) {
                m mVar = this.zO.valueAt(i3).Ao;
                mVar.AZ = ie;
                mVar.Bb = ie;
                mVar.Ba = ie;
            }
        }
        int i4 = this.zZ;
        if (i4 == 1835295092) {
            this.Ah = null;
            this.Ad = ie + this.Aa;
            this.zY = 2;
            return true;
        }
        if (cn(i4)) {
            long ie2 = (iVar.ie() + this.Aa) - 8;
            this.zV.push(new a.C0034a(this.zZ, ie2));
            if (this.Aa == this.Ab) {
                au(ie2);
            } else {
                iL();
            }
        } else if (cm(this.zZ)) {
            if (this.Ab != 8) {
                throw ai.p("Leaf atom defines extended atom size (unsupported).");
            }
            long j3 = this.Aa;
            if (j3 > 2147483647L) {
                throw ai.p("Leaf atom with length > 2147483647 (unsupported).");
            }
            y yVar = new y((int) j3);
            System.arraycopy(this.zU.hO(), 0, yVar.hO(), 0, 8);
            this.Ac = yVar;
            this.zY = 1;
        } else {
            if (this.Aa > 2147483647L) {
                throw ai.p("Skipping atom with length > 2147483647 (unsupported).");
            }
            this.Ac = null;
            this.zY = 1;
        }
        return true;
    }

    private void H(com.applovin.exoplayer2.e.i iVar) throws IOException {
        int i2 = ((int) this.Aa) - this.Ab;
        y yVar = this.Ac;
        if (yVar != null) {
            iVar.a(yVar.hO(), 8, i2);
            a(new a.b(this.zZ, yVar), iVar.ie());
        } else {
            iVar.bH(i2);
        }
        au(iVar.ie());
    }

    private void au(long j2) throws ai {
        while (!this.zV.isEmpty() && this.zV.peek().zl == j2) {
            d(this.zV.pop());
        }
        iL();
    }

    private void a(a.b bVar, long j2) throws ai {
        if (!this.zV.isEmpty()) {
            this.zV.peek().a(bVar);
            return;
        }
        if (bVar.bs == 1936286840) {
            Pair<Long, com.applovin.exoplayer2.e.c> c2 = c(bVar.zo, j2);
            this.Ag = ((Long) c2.first).longValue();
            this.vG.a((com.applovin.exoplayer2.e.v) c2.second);
            this.Am = true;
            return;
        }
        if (bVar.bs == 1701671783) {
            v(bVar.zo);
        }
    }

    private void d(a.C0034a c0034a) throws ai {
        if (c0034a.bs == 1836019574) {
            e(c0034a);
        } else if (c0034a.bs == 1836019558) {
            f(c0034a);
        } else {
            if (this.zV.isEmpty()) {
                return;
            }
            this.zV.peek().a(c0034a);
        }
    }

    private void e(a.C0034a c0034a) throws ai {
        int i2 = 0;
        com.applovin.exoplayer2.l.a.checkState(this.zM == null, "Unexpected moov box.");
        com.applovin.exoplayer2.d.e i3 = i(c0034a.zm);
        a.C0034a c0034a2 = (a.C0034a) com.applovin.exoplayer2.l.a.checkNotNull(c0034a.cj(1836475768));
        SparseArray<c> sparseArray = new SparseArray<>();
        int size = c0034a2.zm.size();
        long j2 = -9223372036854775807L;
        for (int i4 = 0; i4 < size; i4++) {
            a.b bVar = c0034a2.zm.get(i4);
            if (bVar.bs == 1953654136) {
                Pair<Integer, c> w = w(bVar.zo);
                sparseArray.put(((Integer) w.first).intValue(), (c) w.second);
            } else if (bVar.bs == 1835362404) {
                j2 = x(bVar.zo);
            }
        }
        List<n> a2 = com.applovin.exoplayer2.e.g.b.a(c0034a, new r(), j2, i3, (this.jF & 16) != 0, false, (Function<k, k>) new Function() { // from class: com.applovin.exoplayer2.e.g.e$$ExternalSyntheticLambda0
            @Override // com.applovin.exoplayer2.common.base.Function
            public final Object apply(Object obj) {
                return e.this.a((k) obj);
            }
        });
        int size2 = a2.size();
        if (this.zO.size() == 0) {
            while (i2 < size2) {
                n nVar = a2.get(i2);
                k kVar = nVar.AG;
                this.zO.put(kVar.zD, new b(this.vG.y(i2, kVar.bs), nVar, a(sparseArray, kVar.zD)));
                this.fH = Math.max(this.fH, kVar.fH);
                i2++;
            }
            this.vG.ig();
            return;
        }
        com.applovin.exoplayer2.l.a.checkState(this.zO.size() == size2);
        while (i2 < size2) {
            n nVar2 = a2.get(i2);
            k kVar2 = nVar2.AG;
            this.zO.get(kVar2.zD).a(nVar2, a(sparseArray, kVar2.zD));
            i2++;
        }
    }

    private c a(SparseArray<c> sparseArray, int i2) {
        if (sparseArray.size() == 1) {
            return sparseArray.valueAt(0);
        }
        return (c) com.applovin.exoplayer2.l.a.checkNotNull(sparseArray.get(i2));
    }

    private void f(a.C0034a c0034a) throws ai {
        a(c0034a, this.zO, this.zM != null, this.jF, this.zR);
        com.applovin.exoplayer2.d.e i2 = i(c0034a.zm);
        if (i2 != null) {
            int size = this.zO.size();
            for (int i3 = 0; i3 < size; i3++) {
                this.zO.valueAt(i3).c(i2);
            }
        }
        if (this.Af != C.TIME_UNSET) {
            int size2 = this.zO.size();
            for (int i4 = 0; i4 < size2; i4++) {
                this.zO.valueAt(i4).aw(this.Af);
            }
            this.Af = C.TIME_UNSET;
        }
    }

    private void iM() {
        int i2;
        x[] xVarArr = new x[2];
        this.Ak = xVarArr;
        x xVar = this.zX;
        int i3 = 0;
        if (xVar != null) {
            xVarArr[0] = xVar;
            i2 = 1;
        } else {
            i2 = 0;
        }
        int i4 = 100;
        if ((this.jF & 4) != 0) {
            xVarArr[i2] = this.vG.y(100, 5);
            i4 = 101;
            i2++;
        }
        x[] xVarArr2 = (x[]) com.applovin.exoplayer2.l.ai.e(this.Ak, i2);
        this.Ak = xVarArr2;
        for (x xVar2 : xVarArr2) {
            xVar2.j(zL);
        }
        this.Al = new x[this.zN.size()];
        while (i3 < this.Al.length) {
            x y = this.vG.y(i4, 3);
            y.j(this.zN.get(i3));
            this.Al[i3] = y;
            i3++;
            i4++;
        }
    }

    private void v(y yVar) {
        long e2;
        String str;
        long e3;
        String str2;
        long pv;
        long j2;
        if (this.Ak.length == 0) {
            return;
        }
        yVar.fx(8);
        int cf = com.applovin.exoplayer2.e.g.a.cf(yVar.px());
        if (cf == 0) {
            String str3 = (String) com.applovin.exoplayer2.l.a.checkNotNull(yVar.pI());
            String str4 = (String) com.applovin.exoplayer2.l.a.checkNotNull(yVar.pI());
            long pv2 = yVar.pv();
            e2 = com.applovin.exoplayer2.l.ai.e(yVar.pv(), 1000000L, pv2);
            long j3 = this.Ag;
            long j4 = j3 != C.TIME_UNSET ? j3 + e2 : -9223372036854775807L;
            str = str3;
            e3 = com.applovin.exoplayer2.l.ai.e(yVar.pv(), 1000L, pv2);
            str2 = str4;
            pv = yVar.pv();
            j2 = j4;
        } else {
            if (cf != 1) {
                q.h("FragmentedMp4Extractor", "Skipping unsupported emsg version: " + cf);
                return;
            }
            long pv3 = yVar.pv();
            j2 = com.applovin.exoplayer2.l.ai.e(yVar.pF(), 1000000L, pv3);
            long e4 = com.applovin.exoplayer2.l.ai.e(yVar.pv(), 1000L, pv3);
            long pv4 = yVar.pv();
            str = (String) com.applovin.exoplayer2.l.a.checkNotNull(yVar.pI());
            e3 = e4;
            pv = pv4;
            str2 = (String) com.applovin.exoplayer2.l.a.checkNotNull(yVar.pI());
            e2 = -9223372036854775807L;
        }
        byte[] bArr = new byte[yVar.pj()];
        yVar.r(bArr, 0, yVar.pj());
        y yVar2 = new y(this.zT.a(new com.applovin.exoplayer2.g.b.a(str, str2, e3, pv, bArr)));
        int pj = yVar2.pj();
        for (x xVar : this.Ak) {
            yVar2.fx(0);
            xVar.c(yVar2, pj);
        }
        if (j2 == C.TIME_UNSET) {
            this.zW.addLast(new a(e2, pj));
            this.Ae += pj;
            return;
        }
        ag agVar = this.zS;
        if (agVar != null) {
            j2 = agVar.bs(j2);
        }
        for (x xVar2 : this.Ak) {
            xVar2.a(j2, 1, pj, 0, null);
        }
    }

    private static Pair<Integer, c> w(y yVar) {
        yVar.fx(12);
        return Pair.create(Integer.valueOf(yVar.px()), new c(yVar.px() - 1, yVar.px(), yVar.px(), yVar.px()));
    }

    private static long x(y yVar) {
        yVar.fx(8);
        return com.applovin.exoplayer2.e.g.a.cf(yVar.px()) == 0 ? yVar.pv() : yVar.pF();
    }

    private static void a(a.C0034a c0034a, SparseArray<b> sparseArray, boolean z, int i2, byte[] bArr) throws ai {
        int size = c0034a.zn.size();
        for (int i3 = 0; i3 < size; i3++) {
            a.C0034a c0034a2 = c0034a.zn.get(i3);
            if (c0034a2.bs == 1953653094) {
                b(c0034a2, sparseArray, z, i2, bArr);
            }
        }
    }

    private static void b(a.C0034a c0034a, SparseArray<b> sparseArray, boolean z, int i2, byte[] bArr) throws ai {
        b a2 = a(((a.b) com.applovin.exoplayer2.l.a.checkNotNull(c0034a.ci(1952868452))).zo, sparseArray, z);
        if (a2 == null) {
            return;
        }
        m mVar = a2.Ao;
        long j2 = mVar.Bo;
        boolean z2 = mVar.Bp;
        a2.iN();
        a2.Ax = true;
        a.b ci = c0034a.ci(1952867444);
        if (ci != null && (i2 & 2) == 0) {
            mVar.Bo = y(ci.zo);
            mVar.Bp = true;
        } else {
            mVar.Bo = j2;
            mVar.Bp = z2;
        }
        a(c0034a, a2, i2);
        l cp = a2.Ap.AG.cp(((c) com.applovin.exoplayer2.l.a.checkNotNull(mVar.AY)).zF);
        a.b ci2 = c0034a.ci(1935763834);
        if (ci2 != null) {
            a((l) com.applovin.exoplayer2.l.a.checkNotNull(cp), ci2.zo, mVar);
        }
        a.b ci3 = c0034a.ci(1935763823);
        if (ci3 != null) {
            a(ci3.zo, mVar);
        }
        a.b ci4 = c0034a.ci(1936027235);
        if (ci4 != null) {
            b(ci4.zo, mVar);
        }
        a(c0034a, cp != null ? cp.tc : null, mVar);
        int size = c0034a.zm.size();
        for (int i3 = 0; i3 < size; i3++) {
            a.b bVar = c0034a.zm.get(i3);
            if (bVar.bs == 1970628964) {
                a(bVar.zo, mVar, bArr);
            }
        }
    }

    private static void a(a.C0034a c0034a, b bVar, int i2) throws ai {
        List<a.b> list = c0034a.zm;
        int size = list.size();
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            a.b bVar2 = list.get(i5);
            if (bVar2.bs == 1953658222) {
                y yVar = bVar2.zo;
                yVar.fx(12);
                int pD = yVar.pD();
                if (pD > 0) {
                    i4 += pD;
                    i3++;
                }
            }
        }
        bVar.At = 0;
        bVar.As = 0;
        bVar.Ar = 0;
        bVar.Ao.A(i3, i4);
        int i6 = 0;
        int i7 = 0;
        for (int i8 = 0; i8 < size; i8++) {
            a.b bVar3 = list.get(i8);
            if (bVar3.bs == 1953658222) {
                i7 = a(bVar, i6, i2, bVar3.zo, i7);
                i6++;
            }
        }
    }

    private static void a(l lVar, y yVar, m mVar) throws ai {
        int i2;
        int i3 = lVar.AW;
        yVar.fx(8);
        if ((com.applovin.exoplayer2.e.g.a.cg(yVar.px()) & 1) == 1) {
            yVar.fz(8);
        }
        int po = yVar.po();
        int pD = yVar.pD();
        if (pD > mVar.jA) {
            throw ai.c("Saiz sample count " + pD + " is greater than fragment sample count" + mVar.jA, null);
        }
        if (po == 0) {
            boolean[] zArr = mVar.Bk;
            i2 = 0;
            for (int i4 = 0; i4 < pD; i4++) {
                int po2 = yVar.po();
                i2 += po2;
                zArr[i4] = po2 > i3;
            }
        } else {
            i2 = (po * pD) + 0;
            Arrays.fill(mVar.Bk, 0, pD, po > i3);
        }
        Arrays.fill(mVar.Bk, pD, mVar.jA, false);
        if (i2 > 0) {
            mVar.cq(i2);
        }
    }

    private static void a(y yVar, m mVar) throws ai {
        yVar.fx(8);
        int px = yVar.px();
        if ((com.applovin.exoplayer2.e.g.a.cg(px) & 1) == 1) {
            yVar.fz(8);
        }
        int pD = yVar.pD();
        if (pD != 1) {
            throw ai.c("Unexpected saio entry count: " + pD, null);
        }
        mVar.Bb += com.applovin.exoplayer2.e.g.a.cf(px) == 0 ? yVar.pv() : yVar.pF();
    }

    private static b a(y yVar, SparseArray<b> sparseArray, boolean z) {
        int i2;
        int i3;
        int i4;
        int i5;
        yVar.fx(8);
        int cg = com.applovin.exoplayer2.e.g.a.cg(yVar.px());
        b valueAt = z ? sparseArray.valueAt(0) : sparseArray.get(yVar.px());
        if (valueAt == null) {
            return null;
        }
        if ((cg & 1) != 0) {
            long pF = yVar.pF();
            valueAt.Ao.Ba = pF;
            valueAt.Ao.Bb = pF;
        }
        c cVar = valueAt.Aq;
        if ((cg & 2) != 0) {
            i2 = yVar.px() - 1;
        } else {
            i2 = cVar.zF;
        }
        if ((cg & 8) != 0) {
            i3 = yVar.px();
        } else {
            i3 = cVar.zG;
        }
        if ((cg & 16) != 0) {
            i4 = yVar.px();
        } else {
            i4 = cVar.oW;
        }
        if ((cg & 32) != 0) {
            i5 = yVar.px();
        } else {
            i5 = cVar.jF;
        }
        valueAt.Ao.AY = new c(i2, i3, i4, i5);
        return valueAt;
    }

    private static long y(y yVar) {
        yVar.fx(8);
        return com.applovin.exoplayer2.e.g.a.cf(yVar.px()) == 1 ? yVar.pF() : yVar.pv();
    }

    private static int a(b bVar, int i2, int i3, y yVar, int i4) throws ai {
        boolean z;
        int i5;
        boolean z2;
        int i6;
        boolean z3;
        boolean z4;
        boolean z5;
        b bVar2 = bVar;
        yVar.fx(8);
        int cg = com.applovin.exoplayer2.e.g.a.cg(yVar.px());
        k kVar = bVar2.Ap.AG;
        m mVar = bVar2.Ao;
        c cVar = (c) com.applovin.exoplayer2.l.ai.R(mVar.AY);
        mVar.Be[i2] = yVar.pD();
        mVar.Bd[i2] = mVar.Ba;
        if ((cg & 1) != 0) {
            long[] jArr = mVar.Bd;
            jArr[i2] = jArr[i2] + yVar.px();
        }
        boolean z6 = (cg & 4) != 0;
        int i7 = cVar.jF;
        if (z6) {
            i7 = yVar.px();
        }
        boolean z7 = (cg & 256) != 0;
        boolean z8 = (cg & 512) != 0;
        boolean z9 = (cg & 1024) != 0;
        boolean z10 = (cg & 2048) != 0;
        long j2 = 0;
        if (kVar.AS != null && kVar.AS.length == 1 && kVar.AS[0] == 0) {
            j2 = com.applovin.exoplayer2.l.ai.e(((long[]) com.applovin.exoplayer2.l.ai.R(kVar.AT))[0], 1000000L, kVar.AP);
        }
        int[] iArr = mVar.Bf;
        int[] iArr2 = mVar.Bg;
        long[] jArr2 = mVar.Bh;
        boolean[] zArr = mVar.Bi;
        int i8 = i7;
        boolean z11 = kVar.bs == 2 && (i3 & 1) != 0;
        int i9 = i4 + mVar.Be[i2];
        boolean z12 = z11;
        long j3 = kVar.AP;
        long j4 = j2;
        long j5 = mVar.Bo;
        int i10 = i4;
        while (i10 < i9) {
            int cl = cl(z7 ? yVar.px() : cVar.zG);
            if (z8) {
                z = z7;
                i5 = yVar.px();
            } else {
                z = z7;
                i5 = cVar.oW;
            }
            int cl2 = cl(i5);
            if (z9) {
                z2 = z6;
                i6 = yVar.px();
            } else if (i10 == 0 && z6) {
                z2 = z6;
                i6 = i8;
            } else {
                z2 = z6;
                i6 = cVar.jF;
            }
            if (z10) {
                z3 = z10;
                z4 = z8;
                z5 = z9;
                iArr2[i10] = (int) ((yVar.px() * 1000000) / j3);
            } else {
                z3 = z10;
                z4 = z8;
                z5 = z9;
                iArr2[i10] = 0;
            }
            jArr2[i10] = com.applovin.exoplayer2.l.ai.e(j5, 1000000L, j3) - j4;
            if (!mVar.Bp) {
                jArr2[i10] = jArr2[i10] + bVar2.Ap.fH;
            }
            iArr[i10] = cl2;
            zArr[i10] = ((i6 >> 16) & 1) == 0 && (!z12 || i10 == 0);
            j5 += cl;
            i10++;
            bVar2 = bVar;
            z7 = z;
            j3 = j3;
            z6 = z2;
            z10 = z3;
            z8 = z4;
            z9 = z5;
        }
        mVar.Bo = j5;
        return i9;
    }

    private static int cl(int i2) throws ai {
        if (i2 >= 0) {
            return i2;
        }
        throw ai.c("Unexpected negative value: " + i2, null);
    }

    private static void a(y yVar, m mVar, byte[] bArr) throws ai {
        yVar.fx(8);
        yVar.r(bArr, 0, 16);
        if (Arrays.equals(bArr, zK)) {
            a(yVar, 16, mVar);
        }
    }

    private static void b(y yVar, m mVar) throws ai {
        a(yVar, 0, mVar);
    }

    private static void a(y yVar, int i2, m mVar) throws ai {
        yVar.fx(i2 + 8);
        int cg = com.applovin.exoplayer2.e.g.a.cg(yVar.px());
        if ((cg & 1) != 0) {
            throw ai.p("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean z = (cg & 2) != 0;
        int pD = yVar.pD();
        if (pD == 0) {
            Arrays.fill(mVar.Bk, 0, mVar.jA, false);
            return;
        }
        if (pD != mVar.jA) {
            throw ai.c("Senc sample count " + pD + " is different from fragment sample count" + mVar.jA, null);
        }
        Arrays.fill(mVar.Bk, 0, pD, z);
        mVar.cq(yVar.pj());
        mVar.E(yVar);
    }

    private static void a(a.C0034a c0034a, String str, m mVar) throws ai {
        byte[] bArr = null;
        y yVar = null;
        y yVar2 = null;
        for (int i2 = 0; i2 < c0034a.zm.size(); i2++) {
            a.b bVar = c0034a.zm.get(i2);
            y yVar3 = bVar.zo;
            if (bVar.bs == 1935828848) {
                yVar3.fx(12);
                if (yVar3.px() == 1936025959) {
                    yVar = yVar3;
                }
            } else if (bVar.bs == 1936158820) {
                yVar3.fx(12);
                if (yVar3.px() == 1936025959) {
                    yVar2 = yVar3;
                }
            }
        }
        if (yVar == null || yVar2 == null) {
            return;
        }
        yVar.fx(8);
        int cf = com.applovin.exoplayer2.e.g.a.cf(yVar.px());
        yVar.fz(4);
        if (cf == 1) {
            yVar.fz(4);
        }
        if (yVar.px() != 1) {
            throw ai.p("Entry count in sbgp != 1 (unsupported).");
        }
        yVar2.fx(8);
        int cf2 = com.applovin.exoplayer2.e.g.a.cf(yVar2.px());
        yVar2.fz(4);
        if (cf2 == 1) {
            if (yVar2.pv() == 0) {
                throw ai.p("Variable length description in sgpd found (unsupported)");
            }
        } else if (cf2 >= 2) {
            yVar2.fz(4);
        }
        if (yVar2.pv() != 1) {
            throw ai.p("Entry count in sgpd != 1 (unsupported).");
        }
        yVar2.fz(1);
        int po = yVar2.po();
        int i3 = (po & PsExtractor.VIDEO_STREAM_MASK) >> 4;
        int i4 = po & 15;
        boolean z = yVar2.po() == 1;
        if (z) {
            int po2 = yVar2.po();
            byte[] bArr2 = new byte[16];
            yVar2.r(bArr2, 0, 16);
            if (po2 == 0) {
                int po3 = yVar2.po();
                bArr = new byte[po3];
                yVar2.r(bArr, 0, po3);
            }
            mVar.Bj = true;
            mVar.Bl = new l(z, str, po2, bArr2, i3, i4, bArr);
        }
    }

    private static Pair<Long, com.applovin.exoplayer2.e.c> c(y yVar, long j2) throws ai {
        long pF;
        long pF2;
        yVar.fx(8);
        int cf = com.applovin.exoplayer2.e.g.a.cf(yVar.px());
        yVar.fz(4);
        long pv = yVar.pv();
        if (cf == 0) {
            pF = yVar.pv();
            pF2 = yVar.pv();
        } else {
            pF = yVar.pF();
            pF2 = yVar.pF();
        }
        long j3 = pF;
        long j4 = j2 + pF2;
        long e2 = com.applovin.exoplayer2.l.ai.e(j3, 1000000L, pv);
        yVar.fz(2);
        int pp = yVar.pp();
        int[] iArr = new int[pp];
        long[] jArr = new long[pp];
        long[] jArr2 = new long[pp];
        long[] jArr3 = new long[pp];
        long j5 = j3;
        long j6 = e2;
        int i2 = 0;
        while (i2 < pp) {
            int px = yVar.px();
            if ((px & Integer.MIN_VALUE) != 0) {
                throw ai.c("Unhandled indirect reference", null);
            }
            long pv2 = yVar.pv();
            iArr[i2] = px & Integer.MAX_VALUE;
            jArr[i2] = j4;
            jArr3[i2] = j6;
            long j7 = j5 + pv2;
            long[] jArr4 = jArr2;
            long[] jArr5 = jArr3;
            int i3 = pp;
            long e3 = com.applovin.exoplayer2.l.ai.e(j7, 1000000L, pv);
            jArr4[i2] = e3 - jArr5[i2];
            yVar.fz(4);
            j4 += r1[i2];
            i2++;
            iArr = iArr;
            jArr3 = jArr5;
            jArr2 = jArr4;
            jArr = jArr;
            pp = i3;
            j5 = j7;
            j6 = e3;
        }
        return Pair.create(Long.valueOf(e2), new com.applovin.exoplayer2.e.c(iArr, jArr, jArr2, jArr3));
    }

    private void I(com.applovin.exoplayer2.e.i iVar) throws IOException {
        int size = this.zO.size();
        long j2 = Long.MAX_VALUE;
        b bVar = null;
        for (int i2 = 0; i2 < size; i2++) {
            m mVar = this.zO.valueAt(i2).Ao;
            if (mVar.Bn && mVar.Bb < j2) {
                j2 = mVar.Bb;
                bVar = this.zO.valueAt(i2);
            }
        }
        if (bVar == null) {
            this.zY = 3;
            return;
        }
        int ie = (int) (j2 - iVar.ie());
        if (ie < 0) {
            throw ai.c("Offset to encryption data was negative.", null);
        }
        iVar.bH(ie);
        bVar.Ao.M(iVar);
    }

    private boolean J(com.applovin.exoplayer2.e.i iVar) throws IOException {
        int a2;
        b bVar = this.Ah;
        Throwable th = null;
        if (bVar == null) {
            bVar = a(this.zO);
            if (bVar == null) {
                int ie = (int) (this.Ad - iVar.ie());
                if (ie < 0) {
                    throw ai.c("Offset to end of mdat was negative.", null);
                }
                iVar.bH(ie);
                iL();
                return false;
            }
            int iP = (int) (bVar.iP() - iVar.ie());
            if (iP < 0) {
                q.h("FragmentedMp4Extractor", "Ignoring negative offset to sample data.");
                iP = 0;
            }
            iVar.bH(iP);
            this.Ah = bVar;
        }
        int i2 = 4;
        int i3 = 1;
        if (this.zY == 3) {
            this.Ai = bVar.iQ();
            if (bVar.Ar < bVar.Au) {
                iVar.bH(this.Ai);
                bVar.iT();
                if (!bVar.iS()) {
                    this.Ah = null;
                }
                this.zY = 3;
                return true;
            }
            if (bVar.Ap.AG.AR == 1) {
                this.Ai -= 8;
                iVar.bH(8);
            }
            if ("audio/ac4".equals(bVar.Ap.AG.dU.dz)) {
                this.xJ = bVar.z(this.Ai, 7);
                com.applovin.exoplayer2.b.c.a(this.Ai, this.uO);
                bVar.wl.c(this.uO, 7);
                this.xJ += 7;
            } else {
                this.xJ = bVar.z(this.Ai, 0);
            }
            this.Ai += this.xJ;
            this.zY = 4;
            this.xK = 0;
        }
        k kVar = bVar.Ap.AG;
        x xVar = bVar.wl;
        long iO = bVar.iO();
        ag agVar = this.zS;
        if (agVar != null) {
            iO = agVar.bs(iO);
        }
        long j2 = iO;
        if (kVar.wo == 0) {
            while (true) {
                int i4 = this.xJ;
                int i5 = this.Ai;
                if (i4 >= i5) {
                    break;
                }
                this.xJ += xVar.a((com.applovin.exoplayer2.k.g) iVar, i5 - i4, false);
            }
        } else {
            byte[] hO = this.zP.hO();
            hO[0] = 0;
            hO[1] = 0;
            hO[2] = 0;
            int i6 = kVar.wo + 1;
            int i7 = 4 - kVar.wo;
            while (this.xJ < this.Ai) {
                int i8 = this.xK;
                if (i8 == 0) {
                    iVar.a(hO, i7, i6);
                    this.zP.fx(0);
                    int px = this.zP.px();
                    if (px < i3) {
                        throw ai.c("Invalid NAL length", th);
                    }
                    this.xK = px - 1;
                    this.wm.fx(0);
                    xVar.c(this.wm, i2);
                    xVar.c(this.zP, i3);
                    this.Aj = this.Al.length > 0 && com.applovin.exoplayer2.l.v.a(kVar.dU.dz, hO[i2]);
                    this.xJ += 5;
                    this.Ai += i7;
                } else {
                    if (this.Aj) {
                        this.zQ.U(i8);
                        iVar.a(this.zQ.hO(), 0, this.xK);
                        xVar.c(this.zQ, this.xK);
                        a2 = this.xK;
                        int i9 = com.applovin.exoplayer2.l.v.i(this.zQ.hO(), this.zQ.pk());
                        this.zQ.fx(MimeTypes.VIDEO_H265.equals(kVar.dU.dz) ? 1 : 0);
                        this.zQ.fA(i9);
                        com.applovin.exoplayer2.e.b.a(j2, this.zQ, this.Al);
                    } else {
                        a2 = xVar.a((com.applovin.exoplayer2.k.g) iVar, i8, false);
                    }
                    this.xJ += a2;
                    this.xK -= a2;
                    th = null;
                    i2 = 4;
                    i3 = 1;
                }
            }
        }
        int iR = bVar.iR();
        l iU = bVar.iU();
        xVar.a(j2, iR, this.Ai, 0, iU != null ? iU.xZ : null);
        av(j2);
        if (!bVar.iS()) {
            this.Ah = null;
        }
        this.zY = 3;
        return true;
    }

    private void av(long j2) {
        while (!this.zW.isEmpty()) {
            a removeFirst = this.zW.removeFirst();
            this.Ae -= removeFirst.oW;
            long j3 = removeFirst.An + j2;
            ag agVar = this.zS;
            if (agVar != null) {
                j3 = agVar.bs(j3);
            }
            for (x xVar : this.Ak) {
                xVar.a(j3, 1, removeFirst.oW, this.Ae, null);
            }
        }
    }

    private static b a(SparseArray<b> sparseArray) {
        int size = sparseArray.size();
        b bVar = null;
        long j2 = Long.MAX_VALUE;
        for (int i2 = 0; i2 < size; i2++) {
            b valueAt = sparseArray.valueAt(i2);
            if ((valueAt.Ax || valueAt.Ar != valueAt.Ap.jA) && (!valueAt.Ax || valueAt.At != valueAt.Ao.Bc)) {
                long iP = valueAt.iP();
                if (iP < j2) {
                    bVar = valueAt;
                    j2 = iP;
                }
            }
        }
        return bVar;
    }

    private static com.applovin.exoplayer2.d.e i(List<a.b> list) {
        int size = list.size();
        ArrayList arrayList = null;
        for (int i2 = 0; i2 < size; i2++) {
            a.b bVar = list.get(i2);
            if (bVar.bs == 1886614376) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                byte[] hO = bVar.zo.hO();
                UUID x = h.x(hO);
                if (x == null) {
                    q.h("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList.add(new e.a(x, MimeTypes.VIDEO_MP4, hO));
                }
            }
        }
        if (arrayList == null) {
            return null;
        }
        return new com.applovin.exoplayer2.d.e(arrayList);
    }

    private static final class a {
        public final long An;
        public final int oW;

        public a(long j2, int i2) {
            this.An = j2;
            this.oW = i2;
        }
    }

    private static final class b {
        public n Ap;
        public c Aq;
        public int Ar;
        public int As;
        public int At;
        public int Au;
        private boolean Ax;
        public final x wl;
        public final m Ao = new m();
        public final y uO = new y();
        private final y Av = new y(1);
        private final y Aw = new y();

        public b(x xVar, n nVar, c cVar) {
            this.wl = xVar;
            this.Ap = nVar;
            this.Aq = cVar;
            a(nVar, cVar);
        }

        public void a(n nVar, c cVar) {
            this.Ap = nVar;
            this.Aq = cVar;
            this.wl.j(nVar.AG.dU);
            iN();
        }

        public void c(com.applovin.exoplayer2.d.e eVar) {
            l cp = this.Ap.AG.cp(((c) com.applovin.exoplayer2.l.ai.R(this.Ao.AY)).zF);
            this.wl.j(this.Ap.AG.dU.bR().a(eVar.B(cp != null ? cp.tc : null)).bT());
        }

        public void iN() {
            this.Ao.Y();
            this.Ar = 0;
            this.At = 0;
            this.As = 0;
            this.Au = 0;
            this.Ax = false;
        }

        public void aw(long j2) {
            for (int i2 = this.Ar; i2 < this.Ao.jA && this.Ao.cr(i2) < j2; i2++) {
                if (this.Ao.Bi[i2]) {
                    this.Au = i2;
                }
            }
        }

        public long iO() {
            if (!this.Ax) {
                return this.Ap.Bq[this.Ar];
            }
            return this.Ao.cr(this.Ar);
        }

        public long iP() {
            if (!this.Ax) {
                return this.Ap.tS[this.Ar];
            }
            return this.Ao.Bd[this.At];
        }

        public int iQ() {
            if (!this.Ax) {
                return this.Ap.tR[this.Ar];
            }
            return this.Ao.Bf[this.Ar];
        }

        public int iR() {
            int i2;
            if (!this.Ax) {
                i2 = this.Ap.zJ[this.Ar];
            } else {
                i2 = this.Ao.Bi[this.Ar] ? 1 : 0;
            }
            return iU() != null ? i2 | 1073741824 : i2;
        }

        public boolean iS() {
            this.Ar++;
            if (!this.Ax) {
                return false;
            }
            int i2 = this.As + 1;
            this.As = i2;
            int[] iArr = this.Ao.Be;
            int i3 = this.At;
            if (i2 != iArr[i3]) {
                return true;
            }
            this.At = i3 + 1;
            this.As = 0;
            return false;
        }

        public int z(int i2, int i3) {
            y yVar;
            int length;
            l iU = iU();
            if (iU == null) {
                return 0;
            }
            if (iU.AW != 0) {
                yVar = this.Ao.Bm;
                length = iU.AW;
            } else {
                byte[] bArr = (byte[]) com.applovin.exoplayer2.l.ai.R(iU.AX);
                this.Aw.l(bArr, bArr.length);
                yVar = this.Aw;
                length = bArr.length;
            }
            boolean cs = this.Ao.cs(this.Ar);
            boolean z = cs || i3 != 0;
            this.Av.hO()[0] = (byte) ((z ? 128 : 0) | length);
            this.Av.fx(0);
            this.wl.a(this.Av, 1, 1);
            this.wl.a(yVar, length, 1);
            if (!z) {
                return length + 1;
            }
            if (!cs) {
                this.uO.U(8);
                byte[] hO = this.uO.hO();
                hO[0] = 0;
                hO[1] = 1;
                hO[2] = (byte) ((i3 >> 8) & 255);
                hO[3] = (byte) (i3 & 255);
                hO[4] = (byte) ((i2 >> 24) & 255);
                hO[5] = (byte) ((i2 >> 16) & 255);
                hO[6] = (byte) ((i2 >> 8) & 255);
                hO[7] = (byte) (i2 & 255);
                this.wl.a(this.uO, 8, 1);
                return length + 1 + 8;
            }
            y yVar2 = this.Ao.Bm;
            int pp = yVar2.pp();
            yVar2.fz(-2);
            int i4 = (pp * 6) + 2;
            if (i3 != 0) {
                this.uO.U(i4);
                byte[] hO2 = this.uO.hO();
                yVar2.r(hO2, 0, i4);
                int i5 = (((hO2[2] & 255) << 8) | (hO2[3] & 255)) + i3;
                hO2[2] = (byte) ((i5 >> 8) & 255);
                hO2[3] = (byte) (i5 & 255);
                yVar2 = this.uO;
            }
            this.wl.a(yVar2, i4, 1);
            return length + 1 + i4;
        }

        public void iT() {
            l iU = iU();
            if (iU == null) {
                return;
            }
            y yVar = this.Ao.Bm;
            if (iU.AW != 0) {
                yVar.fz(iU.AW);
            }
            if (this.Ao.cs(this.Ar)) {
                yVar.fz(yVar.pp() * 6);
            }
        }

        public l iU() {
            l cp;
            if (!this.Ax) {
                return null;
            }
            int i2 = ((c) com.applovin.exoplayer2.l.ai.R(this.Ao.AY)).zF;
            if (this.Ao.Bl != null) {
                cp = this.Ao.Bl;
            } else {
                cp = this.Ap.AG.cp(i2);
            }
            if (cp == null || !cp.AV) {
                return null;
            }
            return cp;
        }
    }
}
