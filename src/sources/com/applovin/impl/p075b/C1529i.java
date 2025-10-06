package com.applovin.impl.p075b;

import android.net.Uri;
import android.webkit.URLUtil;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.utils.C1816y;
import com.applovin.impl.sdk.utils.StringUtils;

/* renamed from: com.applovin.impl.b.i */
/* loaded from: classes.dex */
public class C1529i {
    private a aXJ;
    private Uri aXK;
    private String aXL;

    /* renamed from: com.applovin.impl.b.i$a */
    public enum a {
        UNSPECIFIED,
        STATIC,
        IFRAME,
        HTML
    }

    private C1529i() {
    }

    /* renamed from: a */
    static C1529i m7201a(C1816y c1816y, C1529i c1529i, C1760n c1760n) {
        if (c1816y == null) {
            throw new IllegalArgumentException("No node specified.");
        }
        if (c1760n == null) {
            throw new IllegalArgumentException("No sdk specified.");
        }
        if (c1529i == null) {
            try {
                c1529i = new C1529i();
            } catch (Throwable th) {
                c1760n.m9105BN();
                if (C1820x.m10022Fn()) {
                    c1760n.m9105BN().m10032c("VastNonVideoResource", "Error occurred while initializing", th);
                }
                c1760n.m9156Cs().m9563g("VastNonVideoResource", th);
                return null;
            }
        }
        if (c1529i.aXK == null && !StringUtils.isValidString(c1529i.aXL)) {
            String m7202a = m7202a(c1816y, "StaticResource");
            if (URLUtil.isValidUrl(m7202a)) {
                c1529i.aXK = Uri.parse(m7202a);
                c1529i.aXJ = a.STATIC;
                return c1529i;
            }
            String m7202a2 = m7202a(c1816y, "IFrameResource");
            if (StringUtils.isValidString(m7202a2)) {
                c1529i.aXJ = a.IFRAME;
                if (URLUtil.isValidUrl(m7202a2)) {
                    c1529i.aXK = Uri.parse(m7202a2);
                } else {
                    c1529i.aXL = m7202a2;
                }
                return c1529i;
            }
            String m7202a3 = m7202a(c1816y, "HTMLResource");
            if (StringUtils.isValidString(m7202a3)) {
                c1529i.aXJ = a.HTML;
                if (URLUtil.isValidUrl(m7202a3)) {
                    c1529i.aXK = Uri.parse(m7202a3);
                } else {
                    c1529i.aXL = m7202a3;
                }
            }
        }
        return c1529i;
    }

    /* renamed from: a */
    private static String m7202a(C1816y c1816y, String str) {
        C1816y m9994dK = c1816y.m9994dK(str);
        if (m9994dK != null) {
            return m9994dK.m9991LK();
        }
        return null;
    }

    /* renamed from: MA */
    public a m7203MA() {
        return this.aXJ;
    }

    /* renamed from: MB */
    public Uri m7204MB() {
        return this.aXK;
    }

    /* renamed from: u */
    public void m7207u(Uri uri) {
        this.aXK = uri;
    }

    /* renamed from: MC */
    public String m7205MC() {
        return this.aXL;
    }

    /* renamed from: dR */
    public void m7206dR(String str) {
        this.aXL = str;
    }

    public String toString() {
        return "VastNonVideoResource{type=" + this.aXJ + ", resourceUri=" + this.aXK + ", resourceContents='" + this.aXL + "'}";
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1529i)) {
            return false;
        }
        C1529i c1529i = (C1529i) obj;
        if (this.aXJ != c1529i.aXJ) {
            return false;
        }
        Uri uri = this.aXK;
        if (uri == null ? c1529i.aXK != null : !uri.equals(c1529i.aXK)) {
            return false;
        }
        String str = this.aXL;
        String str2 = c1529i.aXL;
        return str != null ? str.equals(str2) : str2 == null;
    }

    public int hashCode() {
        a aVar = this.aXJ;
        int hashCode = (aVar != null ? aVar.hashCode() : 0) * 31;
        Uri uri = this.aXK;
        int hashCode2 = (hashCode + (uri != null ? uri.hashCode() : 0)) * 31;
        String str = this.aXL;
        return hashCode2 + (str != null ? str.hashCode() : 0);
    }
}
