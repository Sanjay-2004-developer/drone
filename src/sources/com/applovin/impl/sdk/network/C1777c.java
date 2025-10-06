package com.applovin.impl.sdk.network;

import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.utils.C1807p;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.sdk.network.c */
/* loaded from: classes.dex */
public class C1777c<T> {
    private String aHC;
    private Map<String, String> aHD;
    private final JSONObject aHE;
    private String aHF;
    private final int aHG;
    private int aHH;
    private final int aHI;
    private final int aHJ;
    private final boolean aHK;
    private final boolean aHL;
    private final boolean aHM;
    private final boolean aHN;
    private final C1807p.a aHO;
    private final boolean aHP;
    private final boolean aHQ;
    private String aHr;
    private final T aHt;
    private Map<String, String> awy;

    protected C1777c(a<T> aVar) {
        this.aHr = aVar.aHr;
        this.aHC = aVar.aHC;
        this.aHD = aVar.aHD;
        this.awy = aVar.awy;
        this.aHE = aVar.aHE;
        this.aHF = aVar.aHF;
        this.aHt = aVar.aHt;
        this.aHG = aVar.aHH;
        this.aHH = aVar.aHH;
        this.aHI = aVar.aHI;
        this.aHJ = aVar.aHJ;
        this.aHK = aVar.aHK;
        this.aHL = aVar.aHL;
        this.aHM = aVar.aHM;
        this.aHN = aVar.aHN;
        this.aHO = aVar.aHO;
        this.aHP = aVar.aHP;
        this.aHQ = aVar.aHQ;
    }

    /* renamed from: zL */
    public String m9248zL() {
        return this.aHr;
    }

    /* renamed from: cU */
    public void m9244cU(String str) {
        this.aHr = str;
    }

    /* renamed from: HQ */
    public String m9228HQ() {
        return this.aHC;
    }

    /* renamed from: cV */
    public void m9245cV(String str) {
        this.aHC = str;
    }

    /* renamed from: HR */
    public Map<String, String> m9229HR() {
        return this.aHD;
    }

    /* renamed from: HS */
    public Map<String, String> m9230HS() {
        return this.awy;
    }

    /* renamed from: vS */
    public JSONObject m9247vS() {
        return this.aHE;
    }

    /* renamed from: HT */
    public String m9231HT() {
        return this.aHF;
    }

    /* renamed from: HU */
    public T m9232HU() {
        return this.aHt;
    }

    /* renamed from: HV */
    public int m9233HV() {
        return this.aHH;
    }

    /* renamed from: HW */
    public int m9234HW() {
        return this.aHG - this.aHH;
    }

    /* renamed from: gD */
    public void m9246gD(int i2) {
        this.aHH = i2;
    }

    /* renamed from: HX */
    public int m9235HX() {
        return this.aHI;
    }

    /* renamed from: HY */
    public int m9236HY() {
        return this.aHJ;
    }

    /* renamed from: HZ */
    public boolean m9237HZ() {
        return this.aHK;
    }

    /* renamed from: Ia */
    public boolean m9238Ia() {
        return this.aHL;
    }

    /* renamed from: Ib */
    public boolean m9239Ib() {
        return this.aHM;
    }

    /* renamed from: Ic */
    public boolean m9240Ic() {
        return this.aHN;
    }

    /* renamed from: Id */
    public C1807p.a m9241Id() {
        return this.aHO;
    }

    /* renamed from: Ie */
    public boolean m9242Ie() {
        return this.aHP;
    }

    /* renamed from: If */
    public boolean m9243If() {
        return this.aHQ;
    }

    public String toString() {
        return "HttpRequest {endpoint=" + this.aHr + ", backupEndpoint=" + this.aHF + ", httpMethod=" + this.aHC + ", httpHeaders=" + this.awy + ", body=" + this.aHE + ", emptyResponse=" + this.aHt + ", initialRetryAttempts=" + this.aHG + ", retryAttemptsLeft=" + this.aHH + ", timeoutMillis=" + this.aHI + ", retryDelayMillis=" + this.aHJ + ", exponentialRetries=" + this.aHK + ", retryOnAllErrors=" + this.aHL + ", retryOnNoConnection=" + this.aHM + ", encodingEnabled=" + this.aHN + ", encodingType=" + this.aHO + ", trackConnectionSpeed=" + this.aHP + ", gzipBodyEncoding=" + this.aHQ + AbstractJsonLexerKt.END_OBJ;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1777c)) {
            return false;
        }
        C1777c c1777c = (C1777c) obj;
        String str = this.aHr;
        if (str == null ? c1777c.aHr != null : !str.equals(c1777c.aHr)) {
            return false;
        }
        Map<String, String> map = this.aHD;
        if (map == null ? c1777c.aHD != null : !map.equals(c1777c.aHD)) {
            return false;
        }
        Map<String, String> map2 = this.awy;
        if (map2 == null ? c1777c.awy != null : !map2.equals(c1777c.awy)) {
            return false;
        }
        String str2 = this.aHF;
        if (str2 == null ? c1777c.aHF != null : !str2.equals(c1777c.aHF)) {
            return false;
        }
        String str3 = this.aHC;
        if (str3 == null ? c1777c.aHC != null : !str3.equals(c1777c.aHC)) {
            return false;
        }
        JSONObject jSONObject = this.aHE;
        if (jSONObject == null ? c1777c.aHE != null : !jSONObject.equals(c1777c.aHE)) {
            return false;
        }
        T t = this.aHt;
        if (t == null ? c1777c.aHt == null : t.equals(c1777c.aHt)) {
            return this.aHG == c1777c.aHG && this.aHH == c1777c.aHH && this.aHI == c1777c.aHI && this.aHJ == c1777c.aHJ && this.aHK == c1777c.aHK && this.aHL == c1777c.aHL && this.aHM == c1777c.aHM && this.aHN == c1777c.aHN && this.aHO == c1777c.aHO && this.aHP == c1777c.aHP && this.aHQ == c1777c.aHQ;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = super.hashCode() * 31;
        String str = this.aHr;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.aHF;
        int hashCode3 = (hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.aHC;
        int hashCode4 = (hashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        T t = this.aHt;
        int hashCode5 = ((((((((((((((((((((((hashCode4 + (t != null ? t.hashCode() : 0)) * 31) + this.aHG) * 31) + this.aHH) * 31) + this.aHI) * 31) + this.aHJ) * 31) + (this.aHK ? 1 : 0)) * 31) + (this.aHL ? 1 : 0)) * 31) + (this.aHM ? 1 : 0)) * 31) + (this.aHN ? 1 : 0)) * 31) + this.aHO.getValue()) * 31) + (this.aHP ? 1 : 0)) * 31) + (this.aHQ ? 1 : 0);
        Map<String, String> map = this.aHD;
        if (map != null) {
            hashCode5 = (hashCode5 * 31) + map.hashCode();
        }
        Map<String, String> map2 = this.awy;
        if (map2 != null) {
            hashCode5 = (hashCode5 * 31) + map2.hashCode();
        }
        JSONObject jSONObject = this.aHE;
        if (jSONObject == null) {
            return hashCode5;
        }
        char[] charArray = jSONObject.toString().toCharArray();
        Arrays.sort(charArray);
        return (hashCode5 * 31) + new String(charArray).hashCode();
    }

    /* renamed from: D */
    public static <T> a<T> m9227D(C1760n c1760n) {
        return new a<>(c1760n);
    }

    /* renamed from: com.applovin.impl.sdk.network.c$a */
    public static class a<T> {
        String aHC;
        JSONObject aHE;
        String aHF;
        int aHI;
        int aHJ;
        boolean aHK;
        boolean aHL;
        boolean aHM;
        boolean aHN;
        C1807p.a aHO;
        boolean aHP;
        boolean aHQ;
        String aHr;
        T aHt;
        Map<String, String> awy;
        int aHH = 1;
        Map<String, String> aHD = new HashMap();

        public a(C1760n c1760n) {
            this.aHI = ((Integer) c1760n.m9165a(C1709b.aNL)).intValue();
            this.aHJ = ((Integer) c1760n.m9165a(C1709b.aNK)).intValue();
            this.aHL = ((Boolean) c1760n.m9165a(C1709b.aNJ)).booleanValue();
            this.aHM = ((Boolean) c1760n.m9165a(C1709b.aOi)).booleanValue();
            this.aHN = ((Boolean) c1760n.m9165a(C1709b.aPL)).booleanValue();
            this.aHO = C1807p.a.m9843gW(((Integer) c1760n.m9165a(C1709b.aPM)).intValue());
            this.aHQ = ((Boolean) c1760n.m9165a(C1709b.aQj)).booleanValue();
        }

        /* renamed from: cW */
        public a<T> mo9259cW(String str) {
            this.aHr = str;
            return this;
        }

        /* renamed from: cX */
        public a<T> mo9260cX(String str) {
            this.aHC = str;
            return this;
        }

        /* renamed from: k */
        public a<T> mo9265k(Map<String, String> map) {
            this.aHD = map;
            return this;
        }

        /* renamed from: l */
        public a<T> mo9266l(Map<String, String> map) {
            this.awy = map;
            return this;
        }

        /* renamed from: K */
        public a<T> mo9250K(JSONObject jSONObject) {
            this.aHE = jSONObject;
            return this;
        }

        /* renamed from: cY */
        public a<T> mo9261cY(String str) {
            this.aHF = str;
            return this;
        }

        /* renamed from: ad */
        public a<T> mo9258ad(T t) {
            this.aHt = t;
            return this;
        }

        /* renamed from: gE */
        public a<T> mo9262gE(int i2) {
            this.aHH = i2;
            return this;
        }

        /* renamed from: gF */
        public a<T> mo9263gF(int i2) {
            this.aHI = i2;
            return this;
        }

        /* renamed from: gG */
        public a<T> mo9264gG(int i2) {
            this.aHJ = i2;
            return this;
        }

        /* renamed from: aP */
        public a<T> m9252aP(boolean z) {
            this.aHK = z;
            return this;
        }

        /* renamed from: aQ */
        public a<T> m9253aQ(boolean z) {
            this.aHL = z;
            return this;
        }

        /* renamed from: aR */
        public a<T> m9254aR(boolean z) {
            this.aHM = z;
            return this;
        }

        /* renamed from: aS */
        public a<T> mo9255aS(boolean z) {
            this.aHN = z;
            return this;
        }

        /* renamed from: a */
        public a<T> mo9251a(C1807p.a aVar) {
            this.aHO = aVar;
            return this;
        }

        /* renamed from: aT */
        public a<T> m9256aT(boolean z) {
            this.aHP = z;
            return this;
        }

        /* renamed from: aU */
        public a<T> mo9257aU(boolean z) {
            this.aHQ = z;
            return this;
        }

        /* renamed from: Ig */
        public C1777c<T> mo9249Ig() {
            return new C1777c<>(this);
        }
    }
}
