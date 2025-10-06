package com.applovin.exoplayer2;

import android.os.Bundle;
import com.applovin.exoplayer2.InterfaceC1211g;
import com.applovin.exoplayer2.p027d.C1068e;
import com.applovin.exoplayer2.p040g.C1212a;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1395c;
import com.applovin.exoplayer2.p064m.C1430b;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* renamed from: com.applovin.exoplayer2.v */
/* loaded from: classes.dex */
public final class C1468v implements InterfaceC1211g {

    /* renamed from: dA */
    public final int f5509dA;

    /* renamed from: dB */
    public final List<byte[]> f5510dB;

    /* renamed from: dC */
    public final C1068e f5511dC;

    /* renamed from: dD */
    public final long f5512dD;

    /* renamed from: dE */
    public final int f5513dE;

    /* renamed from: dF */
    public final float f5514dF;

    /* renamed from: dG */
    public final int f5515dG;

    /* renamed from: dH */
    public final float f5516dH;

    /* renamed from: dI */
    public final byte[] f5517dI;

    /* renamed from: dJ */
    public final int f5518dJ;

    /* renamed from: dK */
    public final C1430b f5519dK;

    /* renamed from: dL */
    public final int f5520dL;

    /* renamed from: dM */
    public final int f5521dM;

    /* renamed from: dN */
    public final int f5522dN;

    /* renamed from: dO */
    public final int f5523dO;

    /* renamed from: dP */
    public final int f5524dP;

    /* renamed from: dQ */
    public final int f5525dQ;

    /* renamed from: dR */
    public final int f5526dR;

    /* renamed from: dS */
    private int f5527dS;

    /* renamed from: do */
    public final String f5528do;

    /* renamed from: dp */
    public final String f5529dp;

    /* renamed from: dq */
    public final String f5530dq;

    /* renamed from: dr */
    public final int f5531dr;

    /* renamed from: ds */
    public final int f5532ds;

    /* renamed from: dt */
    public final int f5533dt;

    /* renamed from: du */
    public final int f5534du;

    /* renamed from: dv */
    public final int f5535dv;

    /* renamed from: dw */
    public final String f5536dw;

    /* renamed from: dx */
    public final C1212a f5537dx;

    /* renamed from: dy */
    public final String f5538dy;

    /* renamed from: dz */
    public final String f5539dz;
    public final int height;

    /* renamed from: dn */
    private static final C1468v f5508dn = new a().m6702bT();

    /* renamed from: br */
    public static final InterfaceC1211g.a<C1468v> f5507br = new InterfaceC1211g.a() { // from class: com.applovin.exoplayer2.v$$ExternalSyntheticLambda0
        @Override // com.applovin.exoplayer2.InterfaceC1211g.a
        public final InterfaceC1211g fromBundle(Bundle bundle) {
            C1468v m6644b;
            m6644b = C1468v.m6644b(bundle);
            return m6644b;
        }
    };

    /* renamed from: b */
    private static <T> T m6645b(T t, T t2) {
        return t != null ? t : t2;
    }

    /* renamed from: com.applovin.exoplayer2.v$a */
    public static final class a {

        /* renamed from: dA */
        private int f5540dA;

        /* renamed from: dB */
        private List<byte[]> f5541dB;

        /* renamed from: dC */
        private C1068e f5542dC;

        /* renamed from: dD */
        private long f5543dD;

        /* renamed from: dE */
        private int f5544dE;

        /* renamed from: dF */
        private float f5545dF;

        /* renamed from: dG */
        private int f5546dG;

        /* renamed from: dH */
        private float f5547dH;

        /* renamed from: dI */
        private byte[] f5548dI;

        /* renamed from: dJ */
        private int f5549dJ;

        /* renamed from: dK */
        private C1430b f5550dK;

        /* renamed from: dL */
        private int f5551dL;

        /* renamed from: dM */
        private int f5552dM;

        /* renamed from: dN */
        private int f5553dN;

        /* renamed from: dO */
        private int f5554dO;

        /* renamed from: dP */
        private int f5555dP;

        /* renamed from: dQ */
        private int f5556dQ;

        /* renamed from: dR */
        private int f5557dR;

        /* renamed from: do */
        private String f5558do;

        /* renamed from: dp */
        private String f5559dp;

        /* renamed from: dq */
        private String f5560dq;

        /* renamed from: dr */
        private int f5561dr;

        /* renamed from: ds */
        private int f5562ds;

        /* renamed from: dt */
        private int f5563dt;

        /* renamed from: du */
        private int f5564du;

        /* renamed from: dw */
        private String f5565dw;

        /* renamed from: dx */
        private C1212a f5566dx;

        /* renamed from: dy */
        private String f5567dy;

        /* renamed from: dz */
        private String f5568dz;
        private int height;

        public a() {
            this.f5563dt = -1;
            this.f5564du = -1;
            this.f5540dA = -1;
            this.f5543dD = Long.MAX_VALUE;
            this.f5544dE = -1;
            this.height = -1;
            this.f5545dF = -1.0f;
            this.f5547dH = 1.0f;
            this.f5549dJ = -1;
            this.f5551dL = -1;
            this.f5552dM = -1;
            this.f5553dN = -1;
            this.f5556dQ = -1;
            this.f5557dR = 0;
        }

        private a(C1468v c1468v) {
            this.f5558do = c1468v.f5528do;
            this.f5559dp = c1468v.f5529dp;
            this.f5560dq = c1468v.f5530dq;
            this.f5561dr = c1468v.f5531dr;
            this.f5562ds = c1468v.f5532ds;
            this.f5563dt = c1468v.f5533dt;
            this.f5564du = c1468v.f5534du;
            this.f5565dw = c1468v.f5536dw;
            this.f5566dx = c1468v.f5537dx;
            this.f5567dy = c1468v.f5538dy;
            this.f5568dz = c1468v.f5539dz;
            this.f5540dA = c1468v.f5509dA;
            this.f5541dB = c1468v.f5510dB;
            this.f5542dC = c1468v.f5511dC;
            this.f5543dD = c1468v.f5512dD;
            this.f5544dE = c1468v.f5513dE;
            this.height = c1468v.height;
            this.f5545dF = c1468v.f5514dF;
            this.f5546dG = c1468v.f5515dG;
            this.f5547dH = c1468v.f5516dH;
            this.f5548dI = c1468v.f5517dI;
            this.f5549dJ = c1468v.f5518dJ;
            this.f5550dK = c1468v.f5519dK;
            this.f5551dL = c1468v.f5520dL;
            this.f5552dM = c1468v.f5521dM;
            this.f5553dN = c1468v.f5522dN;
            this.f5554dO = c1468v.f5523dO;
            this.f5555dP = c1468v.f5524dP;
            this.f5556dQ = c1468v.f5525dQ;
            this.f5557dR = c1468v.f5526dR;
        }

        /* renamed from: g */
        public a m6706g(String str) {
            this.f5558do = str;
            return this;
        }

        /* renamed from: D */
        public a m6681D(int i2) {
            this.f5558do = Integer.toString(i2);
            return this;
        }

        /* renamed from: h */
        public a m6707h(String str) {
            this.f5559dp = str;
            return this;
        }

        /* renamed from: j */
        public a m6708j(String str) {
            this.f5560dq = str;
            return this;
        }

        /* renamed from: E */
        public a m6682E(int i2) {
            this.f5561dr = i2;
            return this;
        }

        /* renamed from: F */
        public a m6683F(int i2) {
            this.f5562ds = i2;
            return this;
        }

        /* renamed from: G */
        public a m6684G(int i2) {
            this.f5563dt = i2;
            return this;
        }

        /* renamed from: H */
        public a m6685H(int i2) {
            this.f5564du = i2;
            return this;
        }

        /* renamed from: k */
        public a m6709k(String str) {
            this.f5565dw = str;
            return this;
        }

        /* renamed from: b */
        public a m6701b(C1212a c1212a) {
            this.f5566dx = c1212a;
            return this;
        }

        /* renamed from: l */
        public a m6710l(String str) {
            this.f5567dy = str;
            return this;
        }

        /* renamed from: m */
        public a m6711m(String str) {
            this.f5568dz = str;
            return this;
        }

        /* renamed from: I */
        public a m6686I(int i2) {
            this.f5540dA = i2;
            return this;
        }

        /* renamed from: c */
        public a m6703c(List<byte[]> list) {
            this.f5541dB = list;
            return this;
        }

        /* renamed from: a */
        public a m6698a(C1068e c1068e) {
            this.f5542dC = c1068e;
            return this;
        }

        /* renamed from: p */
        public a m6712p(long j2) {
            this.f5543dD = j2;
            return this;
        }

        /* renamed from: J */
        public a m6687J(int i2) {
            this.f5544dE = i2;
            return this;
        }

        /* renamed from: K */
        public a m6688K(int i2) {
            this.height = i2;
            return this;
        }

        /* renamed from: d */
        public a m6704d(float f2) {
            this.f5545dF = f2;
            return this;
        }

        /* renamed from: L */
        public a m6689L(int i2) {
            this.f5546dG = i2;
            return this;
        }

        /* renamed from: e */
        public a m6705e(float f2) {
            this.f5547dH = f2;
            return this;
        }

        /* renamed from: a */
        public a m6700a(byte[] bArr) {
            this.f5548dI = bArr;
            return this;
        }

        /* renamed from: M */
        public a m6690M(int i2) {
            this.f5549dJ = i2;
            return this;
        }

        /* renamed from: a */
        public a m6699a(C1430b c1430b) {
            this.f5550dK = c1430b;
            return this;
        }

        /* renamed from: N */
        public a m6691N(int i2) {
            this.f5551dL = i2;
            return this;
        }

        /* renamed from: O */
        public a m6692O(int i2) {
            this.f5552dM = i2;
            return this;
        }

        /* renamed from: P */
        public a m6693P(int i2) {
            this.f5553dN = i2;
            return this;
        }

        /* renamed from: Q */
        public a m6694Q(int i2) {
            this.f5554dO = i2;
            return this;
        }

        /* renamed from: R */
        public a m6695R(int i2) {
            this.f5555dP = i2;
            return this;
        }

        /* renamed from: S */
        public a m6696S(int i2) {
            this.f5556dQ = i2;
            return this;
        }

        /* renamed from: T */
        public a m6697T(int i2) {
            this.f5557dR = i2;
            return this;
        }

        /* renamed from: bT */
        public C1468v m6702bT() {
            return new C1468v(this);
        }
    }

    private C1468v(a aVar) {
        this.f5528do = aVar.f5558do;
        this.f5529dp = aVar.f5559dp;
        this.f5530dq = C1392ai.m5886bj(aVar.f5560dq);
        this.f5531dr = aVar.f5561dr;
        this.f5532ds = aVar.f5562ds;
        int i2 = aVar.f5563dt;
        this.f5533dt = i2;
        int i3 = aVar.f5564du;
        this.f5534du = i3;
        this.f5535dv = i3 != -1 ? i3 : i2;
        this.f5536dw = aVar.f5565dw;
        this.f5537dx = aVar.f5566dx;
        this.f5538dy = aVar.f5567dy;
        this.f5539dz = aVar.f5568dz;
        this.f5509dA = aVar.f5540dA;
        this.f5510dB = aVar.f5541dB == null ? Collections.emptyList() : aVar.f5541dB;
        C1068e c1068e = aVar.f5542dC;
        this.f5511dC = c1068e;
        this.f5512dD = aVar.f5543dD;
        this.f5513dE = aVar.f5544dE;
        this.height = aVar.height;
        this.f5514dF = aVar.f5545dF;
        this.f5515dG = aVar.f5546dG == -1 ? 0 : aVar.f5546dG;
        this.f5516dH = aVar.f5547dH == -1.0f ? 1.0f : aVar.f5547dH;
        this.f5517dI = aVar.f5548dI;
        this.f5518dJ = aVar.f5549dJ;
        this.f5519dK = aVar.f5550dK;
        this.f5520dL = aVar.f5551dL;
        this.f5521dM = aVar.f5552dM;
        this.f5522dN = aVar.f5553dN;
        this.f5523dO = aVar.f5554dO == -1 ? 0 : aVar.f5554dO;
        this.f5524dP = aVar.f5555dP != -1 ? aVar.f5555dP : 0;
        this.f5525dQ = aVar.f5556dQ;
        if (aVar.f5557dR != 0 || c1068e == null) {
            this.f5526dR = aVar.f5557dR;
        } else {
            this.f5526dR = 1;
        }
    }

    /* renamed from: bR */
    public a m6649bR() {
        return new a();
    }

    /* renamed from: B */
    public C1468v m6647B(int i2) {
        return m6649bR().m6697T(i2).m6702bT();
    }

    /* renamed from: bS */
    public int m6650bS() {
        int i2;
        int i3 = this.f5513dE;
        if (i3 == -1 || (i2 = this.height) == -1) {
            return -1;
        }
        return i3 * i2;
    }

    public String toString() {
        return "Format(" + this.f5528do + ", " + this.f5529dp + ", " + this.f5538dy + ", " + this.f5539dz + ", " + this.f5536dw + ", " + this.f5535dv + ", " + this.f5530dq + ", [" + this.f5513dE + ", " + this.height + ", " + this.f5514dF + "], [" + this.f5520dL + ", " + this.f5521dM + "])";
    }

    public int hashCode() {
        if (this.f5527dS == 0) {
            String str = this.f5528do;
            int hashCode = (IronSourceError.ERROR_NON_EXISTENT_INSTANCE + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f5529dp;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.f5530dq;
            int hashCode3 = (((((((((hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.f5531dr) * 31) + this.f5532ds) * 31) + this.f5533dt) * 31) + this.f5534du) * 31;
            String str4 = this.f5536dw;
            int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            C1212a c1212a = this.f5537dx;
            int hashCode5 = (hashCode4 + (c1212a == null ? 0 : c1212a.hashCode())) * 31;
            String str5 = this.f5538dy;
            int hashCode6 = (hashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.f5539dz;
            this.f5527dS = ((((((((((((((((((((((((((((((hashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.f5509dA) * 31) + ((int) this.f5512dD)) * 31) + this.f5513dE) * 31) + this.height) * 31) + Float.floatToIntBits(this.f5514dF)) * 31) + this.f5515dG) * 31) + Float.floatToIntBits(this.f5516dH)) * 31) + this.f5518dJ) * 31) + this.f5520dL) * 31) + this.f5521dM) * 31) + this.f5522dN) * 31) + this.f5523dO) * 31) + this.f5524dP) * 31) + this.f5525dQ) * 31) + this.f5526dR;
        }
        return this.f5527dS;
    }

    public boolean equals(Object obj) {
        int i2;
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C1468v c1468v = (C1468v) obj;
        int i3 = this.f5527dS;
        return (i3 == 0 || (i2 = c1468v.f5527dS) == 0 || i3 == i2) && this.f5531dr == c1468v.f5531dr && this.f5532ds == c1468v.f5532ds && this.f5533dt == c1468v.f5533dt && this.f5534du == c1468v.f5534du && this.f5509dA == c1468v.f5509dA && this.f5512dD == c1468v.f5512dD && this.f5513dE == c1468v.f5513dE && this.height == c1468v.height && this.f5515dG == c1468v.f5515dG && this.f5518dJ == c1468v.f5518dJ && this.f5520dL == c1468v.f5520dL && this.f5521dM == c1468v.f5521dM && this.f5522dN == c1468v.f5522dN && this.f5523dO == c1468v.f5523dO && this.f5524dP == c1468v.f5524dP && this.f5525dQ == c1468v.f5525dQ && this.f5526dR == c1468v.f5526dR && Float.compare(this.f5514dF, c1468v.f5514dF) == 0 && Float.compare(this.f5516dH, c1468v.f5516dH) == 0 && C1392ai.m5926r(this.f5528do, c1468v.f5528do) && C1392ai.m5926r(this.f5529dp, c1468v.f5529dp) && C1392ai.m5926r(this.f5536dw, c1468v.f5536dw) && C1392ai.m5926r(this.f5538dy, c1468v.f5538dy) && C1392ai.m5926r(this.f5539dz, c1468v.f5539dz) && C1392ai.m5926r(this.f5530dq, c1468v.f5530dq) && Arrays.equals(this.f5517dI, c1468v.f5517dI) && C1392ai.m5926r(this.f5537dx, c1468v.f5537dx) && C1392ai.m5926r(this.f5519dK, c1468v.f5519dK) && C1392ai.m5926r(this.f5511dC, c1468v.f5511dC) && m6648a(c1468v);
    }

    /* renamed from: a */
    public boolean m6648a(C1468v c1468v) {
        if (this.f5510dB.size() != c1468v.f5510dB.size()) {
            return false;
        }
        for (int i2 = 0; i2 < this.f5510dB.size(); i2++) {
            if (!Arrays.equals(this.f5510dB.get(i2), c1468v.f5510dB.get(i2))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static C1468v m6644b(Bundle bundle) {
        a aVar = new a();
        C1395c.m5935F(bundle);
        int i2 = 0;
        String string = bundle.getString(m6646t(0));
        C1468v c1468v = f5508dn;
        aVar.m6706g((String) m6645b(string, c1468v.f5528do)).m6707h((String) m6645b(bundle.getString(m6646t(1)), c1468v.f5529dp)).m6708j((String) m6645b(bundle.getString(m6646t(2)), c1468v.f5530dq)).m6682E(bundle.getInt(m6646t(3), c1468v.f5531dr)).m6683F(bundle.getInt(m6646t(4), c1468v.f5532ds)).m6684G(bundle.getInt(m6646t(5), c1468v.f5533dt)).m6685H(bundle.getInt(m6646t(6), c1468v.f5534du)).m6709k((String) m6645b(bundle.getString(m6646t(7)), c1468v.f5536dw)).m6701b((C1212a) m6645b((C1212a) bundle.getParcelable(m6646t(8)), c1468v.f5537dx)).m6710l((String) m6645b(bundle.getString(m6646t(9)), c1468v.f5538dy)).m6711m((String) m6645b(bundle.getString(m6646t(10)), c1468v.f5539dz)).m6686I(bundle.getInt(m6646t(11), c1468v.f5509dA));
        ArrayList arrayList = new ArrayList();
        while (true) {
            byte[] byteArray = bundle.getByteArray(m6643C(i2));
            if (byteArray != null) {
                arrayList.add(byteArray);
                i2++;
            } else {
                a m6698a = aVar.m6703c(arrayList).m6698a((C1068e) bundle.getParcelable(m6646t(13)));
                String m6646t = m6646t(14);
                C1468v c1468v2 = f5508dn;
                m6698a.m6712p(bundle.getLong(m6646t, c1468v2.f5512dD)).m6687J(bundle.getInt(m6646t(15), c1468v2.f5513dE)).m6688K(bundle.getInt(m6646t(16), c1468v2.height)).m6704d(bundle.getFloat(m6646t(17), c1468v2.f5514dF)).m6689L(bundle.getInt(m6646t(18), c1468v2.f5515dG)).m6705e(bundle.getFloat(m6646t(19), c1468v2.f5516dH)).m6700a(bundle.getByteArray(m6646t(20))).m6690M(bundle.getInt(m6646t(21), c1468v2.f5518dJ)).m6699a((C1430b) C1395c.m5938a(C1430b.f5128br, bundle.getBundle(m6646t(22)))).m6691N(bundle.getInt(m6646t(23), c1468v2.f5520dL)).m6692O(bundle.getInt(m6646t(24), c1468v2.f5521dM)).m6693P(bundle.getInt(m6646t(25), c1468v2.f5522dN)).m6694Q(bundle.getInt(m6646t(26), c1468v2.f5523dO)).m6695R(bundle.getInt(m6646t(27), c1468v2.f5524dP)).m6696S(bundle.getInt(m6646t(28), c1468v2.f5525dQ)).m6697T(bundle.getInt(m6646t(29), c1468v2.f5526dR));
                return aVar.m6702bT();
            }
        }
    }

    /* renamed from: t */
    private static String m6646t(int i2) {
        return Integer.toString(i2, 36);
    }

    /* renamed from: C */
    private static String m6643C(int i2) {
        return m6646t(12) + "_" + Integer.toString(i2, 36);
    }
}
