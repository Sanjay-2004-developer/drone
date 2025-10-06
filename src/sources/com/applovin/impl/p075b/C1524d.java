package com.applovin.impl.p075b;

import android.net.Uri;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.utils.C1816y;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* renamed from: com.applovin.impl.b.d */
/* loaded from: classes.dex */
public class C1524d {
    private Uri aXg;
    private C1529i aXh;
    private final Set<C1531k> aXi = new HashSet();
    private final Map<String, Set<C1531k>> aXj = new HashMap();

    /* renamed from: dE */
    private int f5584dE;
    private int height;

    private C1524d() {
    }

    /* renamed from: a */
    public static C1524d m7181a(C1816y c1816y, C1524d c1524d, C1525e c1525e, C1760n c1760n) {
        C1816y m9994dK;
        if (c1816y == null) {
            throw new IllegalArgumentException("No node specified.");
        }
        if (c1760n == null) {
            throw new IllegalArgumentException("No sdk specified.");
        }
        if (c1524d == null) {
            try {
                c1524d = new C1524d();
            } catch (Throwable th) {
                c1760n.m9105BN();
                if (C1820x.m10022Fn()) {
                    c1760n.m9105BN().m10032c("VastCompanionAd", "Error occurred while initializing", th);
                }
                c1760n.m9156Cs().m9563g("VastCompanionAd", th);
                return null;
            }
        }
        if (c1524d.f5584dE == 0 && c1524d.height == 0) {
            int parseInt = StringUtils.parseInt(c1816y.m9990LJ().get("width"));
            int parseInt2 = StringUtils.parseInt(c1816y.m9990LJ().get("height"));
            if (parseInt > 0 && parseInt2 > 0) {
                c1524d.f5584dE = parseInt;
                c1524d.height = parseInt2;
            }
        }
        c1524d.aXh = C1529i.m7201a(c1816y, c1524d.aXh, c1760n);
        if (c1524d.aXg == null && (m9994dK = c1816y.m9994dK("CompanionClickThrough")) != null) {
            String m9991LK = m9994dK.m9991LK();
            if (StringUtils.isValidString(m9991LK)) {
                c1524d.aXg = Uri.parse(m9991LK);
            }
        }
        C1533m.m7224a(c1816y.m9993dJ("CompanionClickTracking"), c1524d.aXi, c1525e, c1760n);
        C1533m.m7223a(c1816y, c1524d.aXj, c1525e, c1760n);
        return c1524d;
    }

    /* renamed from: Mn */
    public Uri m7182Mn() {
        return this.aXg;
    }

    /* renamed from: Mo */
    public C1529i m7183Mo() {
        return this.aXh;
    }

    /* renamed from: Mp */
    public Set<C1531k> m7184Mp() {
        return this.aXi;
    }

    /* renamed from: Mq */
    public Map<String, Set<C1531k>> m7185Mq() {
        return this.aXj;
    }

    public String toString() {
        return "VastCompanionAd{width=" + this.f5584dE + ", height=" + this.height + ", destinationUri=" + this.aXg + ", nonVideoResource=" + this.aXh + ", clickTrackers=" + this.aXi + ", eventTrackers=" + this.aXj + AbstractJsonLexerKt.END_OBJ;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1524d)) {
            return false;
        }
        C1524d c1524d = (C1524d) obj;
        if (this.f5584dE != c1524d.f5584dE || this.height != c1524d.height) {
            return false;
        }
        Uri uri = this.aXg;
        if (uri == null ? c1524d.aXg != null : !uri.equals(c1524d.aXg)) {
            return false;
        }
        C1529i c1529i = this.aXh;
        if (c1529i == null ? c1524d.aXh != null : !c1529i.equals(c1524d.aXh)) {
            return false;
        }
        Set<C1531k> set = this.aXi;
        if (set == null ? c1524d.aXi != null : !set.equals(c1524d.aXi)) {
            return false;
        }
        Map<String, Set<C1531k>> map = this.aXj;
        Map<String, Set<C1531k>> map2 = c1524d.aXj;
        return map != null ? map.equals(map2) : map2 == null;
    }

    public int hashCode() {
        int i2 = ((this.f5584dE * 31) + this.height) * 31;
        Uri uri = this.aXg;
        int hashCode = (i2 + (uri != null ? uri.hashCode() : 0)) * 31;
        C1529i c1529i = this.aXh;
        int hashCode2 = (hashCode + (c1529i != null ? c1529i.hashCode() : 0)) * 31;
        Set<C1531k> set = this.aXi;
        int hashCode3 = (hashCode2 + (set != null ? set.hashCode() : 0)) * 31;
        Map<String, Set<C1531k>> map = this.aXj;
        return hashCode3 + (map != null ? map.hashCode() : 0);
    }
}
