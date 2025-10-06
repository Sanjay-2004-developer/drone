package com.applovin.impl.privacy;

import android.content.Context;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.p103c.C1711d;
import com.applovin.impl.sdk.p103c.C1712e;

/* renamed from: com.applovin.impl.privacy.a */
/* loaded from: classes.dex */
public class C1645a {
    private static final a axn = new a("Age Restricted User", C1711d.aRr);
    private static final a axo = new a("Has User Consent", C1711d.aRq);
    private static final a axp = new a("\"Do Not Sell\"", C1711d.aRs);

    /* renamed from: zO */
    public static a m8248zO() {
        return axn;
    }

    /* renamed from: zP */
    public static a m8249zP() {
        return axo;
    }

    /* renamed from: zQ */
    public static a m8250zQ() {
        return axp;
    }

    /* renamed from: a */
    public static boolean m8245a(boolean z, Context context) {
        return m8244a(C1711d.aRr, Boolean.valueOf(z), context);
    }

    /* renamed from: b */
    public static boolean m8246b(boolean z, Context context) {
        return m8244a(C1711d.aRq, Boolean.valueOf(z), context);
    }

    /* renamed from: c */
    public static boolean m8247c(boolean z, Context context) {
        return m8244a(C1711d.aRs, Boolean.valueOf(z), context);
    }

    /* renamed from: A */
    public static String m8242A(Context context) {
        return m8243a(axn, context) + m8243a(axo, context) + m8243a(axp, context);
    }

    /* renamed from: a */
    private static boolean m8244a(C1711d<Boolean> c1711d, Boolean bool, Context context) {
        if (context == null) {
            C1820x.m10024H("AppLovinSdk", "Failed to update compliance value for key: " + c1711d);
            return false;
        }
        Boolean bool2 = (Boolean) C1712e.m8727b(c1711d, (Object) null, context);
        C1712e.m8725a(c1711d, bool, context);
        return bool2 == null || bool2 != bool;
    }

    /* renamed from: a */
    private static String m8243a(a aVar, Context context) {
        return "\n" + aVar.name + " - " + aVar.m8253C(context);
    }

    /* renamed from: com.applovin.impl.privacy.a$a */
    public static class a {
        private final C1711d<Boolean> axq;
        private final String name;

        a(String str, C1711d<Boolean> c1711d) {
            this.name = str;
            this.axq = c1711d;
        }

        public String getName() {
            return this.name;
        }

        /* renamed from: B */
        public Boolean m8252B(Context context) {
            if (context == null) {
                C1820x.m10024H("AppLovinSdk", "Failed to get value for key: " + this.axq);
                return null;
            }
            return (Boolean) C1712e.m8727b(this.axq, (Object) null, context);
        }

        /* renamed from: C */
        public String m8253C(Context context) {
            Boolean m8252B = m8252B(context);
            return m8252B != null ? m8252B.toString() : "No value set";
        }
    }
}
