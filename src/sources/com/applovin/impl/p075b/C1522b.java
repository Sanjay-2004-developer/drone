package com.applovin.impl.p075b;

import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.utils.C1816y;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: com.applovin.impl.b.b */
/* loaded from: classes.dex */
public class C1522b {
    private final String aXc;
    private final List<C1528h> aXd;
    private final Set<C1531k> aXe;
    private final String verificationParameters;

    private C1522b(String str, List<C1528h> list, String str2, Set<C1531k> set) {
        this.aXc = str;
        this.aXd = list;
        this.verificationParameters = str2;
        this.aXe = set;
    }

    /* renamed from: a */
    public static C1522b m7175a(C1816y c1816y, C1525e c1525e, C1760n c1760n) {
        try {
            String str = c1816y.m9990LJ().get("vendor");
            C1816y m9995dL = c1816y.m9995dL("VerificationParameters");
            String m9991LK = m9995dL != null ? m9995dL.m9991LK() : null;
            List<C1816y> m9993dJ = c1816y.m9993dJ("JavaScriptResource");
            ArrayList arrayList = new ArrayList(m9993dJ.size());
            Iterator<C1816y> it = m9993dJ.iterator();
            while (it.hasNext()) {
                C1528h m7198b = C1528h.m7198b(it.next(), c1760n);
                if (m7198b != null) {
                    arrayList.add(m7198b);
                }
            }
            HashMap hashMap = new HashMap();
            C1533m.m7223a(c1816y, hashMap, c1525e, c1760n);
            return new C1522b(str, arrayList, m9991LK, (Set) hashMap.get("verificationNotExecuted"));
        } catch (Throwable th) {
            c1760n.m9105BN();
            if (C1820x.m10022Fn()) {
                c1760n.m9105BN().m10032c("VastAdVerification", "Error occurred while initializing", th);
            }
            c1760n.m9156Cs().m9563g("VastAdVerification", th);
            return null;
        }
    }

    /* renamed from: Mj */
    public String m7176Mj() {
        return this.aXc;
    }

    /* renamed from: Mk */
    public List<C1528h> m7177Mk() {
        return this.aXd;
    }

    public String getVerificationParameters() {
        return this.verificationParameters;
    }

    /* renamed from: Ml */
    public Set<C1531k> m7178Ml() {
        return this.aXe;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C1522b c1522b = (C1522b) obj;
        String str = this.aXc;
        if (str == null ? c1522b.aXc != null : !str.equals(c1522b.aXc)) {
            return false;
        }
        List<C1528h> list = this.aXd;
        if (list == null ? c1522b.aXd != null : !list.equals(c1522b.aXd)) {
            return false;
        }
        String str2 = this.verificationParameters;
        if (str2 == null ? c1522b.verificationParameters != null : !str2.equals(c1522b.verificationParameters)) {
            return false;
        }
        Set<C1531k> set = this.aXe;
        Set<C1531k> set2 = c1522b.aXe;
        return set != null ? set.equals(set2) : set2 == null;
    }

    public int hashCode() {
        String str = this.aXc;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        List<C1528h> list = this.aXd;
        int hashCode2 = (hashCode + (list != null ? list.hashCode() : 0)) * 31;
        String str2 = this.verificationParameters;
        int hashCode3 = (hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        Set<C1531k> set = this.aXe;
        return hashCode3 + (set != null ? set.hashCode() : 0);
    }

    public String toString() {
        return "VastAdVerification{vendorId='" + this.aXc + "'javascriptResources='" + this.aXd + "'verificationParameters='" + this.verificationParameters + "'errorEventTrackers='" + this.aXe + "'}";
    }
}
