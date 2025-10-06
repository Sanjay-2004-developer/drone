package com.applovin.impl.privacy.p098a;

import com.applovin.impl.privacy.C1645a;
import com.applovin.impl.privacy.p098a.C1649d;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.p103c.C1711d;
import java.util.List;

/* renamed from: com.applovin.impl.privacy.a.b */
/* loaded from: classes.dex */
public class C1647b {
    /* renamed from: h */
    public static List<C1650e> m8254h(C1760n c1760n) {
        if (c1760n.m9149Cl().isEnabled()) {
            return C1655j.m8320m(c1760n);
        }
        return null;
    }

    /* renamed from: i */
    public static List<C1650e> m8255i(C1760n c1760n) {
        Boolean m8252B;
        if (!c1760n.m9149Cl().isEnabled()) {
            return null;
        }
        if (c1760n.m9149Cl().m8275zX() == C1649d.a.UNIFIED && (m8252B = C1645a.m8248zO().m8252B(C1760n.getApplicationContext())) != null && m8252B.booleanValue()) {
            return null;
        }
        boolean m9103BL = c1760n.m9103BL();
        Boolean bool = (Boolean) c1760n.m9176b((C1711d<C1711d<Boolean>>) C1711d.aRt, (C1711d<Boolean>) false);
        if (m9103BL) {
            if (bool.booleanValue()) {
                return m8256j(c1760n);
            }
            return null;
        }
        return m8256j(c1760n);
    }

    /* renamed from: j */
    private static List<C1650e> m8256j(C1760n c1760n) {
        if (c1760n.m9149Cl().getTermsOfServiceUri() != null) {
            return C1655j.m8319l(c1760n);
        }
        return C1655j.m8318k(c1760n);
    }
}
