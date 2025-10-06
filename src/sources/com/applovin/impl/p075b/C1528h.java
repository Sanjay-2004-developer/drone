package com.applovin.impl.p075b;

import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.utils.C1816y;

/* renamed from: com.applovin.impl.b.h */
/* loaded from: classes.dex */
public class C1528h {
    private final String aXH;
    private final String aXI;

    private C1528h(String str, String str2) {
        this.aXH = str;
        this.aXI = str2;
    }

    /* renamed from: b */
    public static C1528h m7198b(C1816y c1816y, C1760n c1760n) {
        if (c1816y == null) {
            throw new IllegalArgumentException("No node specified.");
        }
        if (c1760n == null) {
            throw new IllegalArgumentException("No sdk specified.");
        }
        try {
            return new C1528h(c1816y.m9990LJ().get("apiFramework"), c1816y.m9991LK());
        } catch (Throwable th) {
            c1760n.m9105BN();
            if (C1820x.m10022Fn()) {
                c1760n.m9105BN().m10032c("VastJavaScriptResource", "Error occurred while initializing", th);
            }
            c1760n.m9156Cs().m9563g("VastJavaScriptResource", th);
            return null;
        }
    }

    /* renamed from: My */
    public String m7199My() {
        return this.aXH;
    }

    /* renamed from: Mz */
    public String m7200Mz() {
        return this.aXI;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C1528h c1528h = (C1528h) obj;
        String str = this.aXH;
        if (str == null ? c1528h.aXH != null : !str.equals(c1528h.aXH)) {
            return false;
        }
        String str2 = this.aXI;
        String str3 = c1528h.aXI;
        return str2 != null ? str2.equals(str3) : str3 == null;
    }

    public int hashCode() {
        String str = this.aXH;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.aXI;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "VastJavaScriptResource{apiFramework='" + this.aXH + "', javascriptResourceUrl='" + this.aXI + "'}";
    }
}
