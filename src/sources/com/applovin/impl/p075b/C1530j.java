package com.applovin.impl.p075b;

import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.utils.C1816y;
import com.applovin.impl.sdk.utils.StringUtils;

/* renamed from: com.applovin.impl.b.j */
/* loaded from: classes.dex */
public class C1530j {
    private String name;
    private String version;

    private C1530j() {
    }

    /* renamed from: a */
    public static C1530j m7208a(C1816y c1816y, C1530j c1530j, C1760n c1760n) {
        if (c1816y == null) {
            throw new IllegalArgumentException("No node specified.");
        }
        if (c1760n == null) {
            throw new IllegalArgumentException("No sdk specified.");
        }
        if (c1530j == null) {
            try {
                c1530j = new C1530j();
            } catch (Throwable th) {
                c1760n.m9105BN();
                if (C1820x.m10022Fn()) {
                    c1760n.m9105BN().m10032c("VastSystemInfo", "Error occurred while initializing", th);
                }
                c1760n.m9156Cs().m9563g("VastSystemInfo", th);
                return null;
            }
        }
        if (!StringUtils.isValidString(c1530j.name)) {
            String m9991LK = c1816y.m9991LK();
            if (StringUtils.isValidString(m9991LK)) {
                c1530j.name = m9991LK;
            }
        }
        if (!StringUtils.isValidString(c1530j.version)) {
            String str = c1816y.m9990LJ().get("version");
            if (StringUtils.isValidString(str)) {
                c1530j.version = str;
            }
        }
        return c1530j;
    }

    public String toString() {
        return "VastSystemInfo{name='" + this.name + "', version='" + this.version + "'}";
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1530j)) {
            return false;
        }
        C1530j c1530j = (C1530j) obj;
        String str = this.name;
        if (str == null ? c1530j.name != null : !str.equals(c1530j.name)) {
            return false;
        }
        String str2 = this.version;
        String str3 = c1530j.version;
        return str2 != null ? str2.equals(str3) : str3 == null;
    }

    public int hashCode() {
        String str = this.name;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.version;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }
}
