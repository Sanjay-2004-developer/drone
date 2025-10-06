package com.applovin.impl.sdk.utils;

import android.text.TextUtils;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.p103c.C1711d;
import com.applovin.impl.sdk.p103c.C1712e;
import java.util.Locale;
import java.util.UUID;

/* renamed from: com.applovin.impl.sdk.utils.t */
/* loaded from: classes.dex */
public final class C1811t {
    private final String aWl = m9864a(C1711d.aRn, (String) C1712e.m8727b(C1711d.aRm, (Object) null, C1760n.getApplicationContext()));
    private final String aWm;
    private String awc;
    private final C1760n sdk;

    public C1811t(C1760n c1760n) {
        this.sdk = c1760n;
        this.aWm = m9864a(C1711d.aRo, (String) c1760n.m9165a(C1709b.aKl));
        m9868cA(m9862Lu());
    }

    /* renamed from: Lu */
    private String m9862Lu() {
        if (!((Boolean) this.sdk.m9165a(C1709b.aOC)).booleanValue()) {
            this.sdk.m9179b(C1711d.aRl);
        }
        String str = (String) this.sdk.m9166a(C1711d.aRl);
        if (!StringUtils.isValidString(str)) {
            return null;
        }
        this.sdk.m9105BN();
        if (C1820x.m10022Fn()) {
            this.sdk.m9105BN().m10033f("AppLovinSdk", "Using identifier (" + str + ") from previous session");
        }
        return str;
    }

    /* renamed from: a */
    private String m9864a(C1711d<String> c1711d, String str) {
        String str2 = (String) C1712e.m8727b(c1711d, (Object) null, C1760n.getApplicationContext());
        if (StringUtils.isValidString(str2)) {
            return str2;
        }
        if (!StringUtils.isValidString(str)) {
            str = UUID.randomUUID().toString().toLowerCase(Locale.US);
        }
        C1712e.m8725a(c1711d, str, C1760n.getApplicationContext());
        return str;
    }

    /* renamed from: cA */
    public void m9868cA(String str) {
        if (((Boolean) this.sdk.m9165a(C1709b.aOC)).booleanValue()) {
            this.sdk.m9169a((C1711d<C1711d<String>>) C1711d.aRl, (C1711d<String>) str);
        }
        this.awc = str;
        this.sdk.m9145Ch().m9029z(str, m9867Lv());
    }

    /* renamed from: M */
    public static String m9863M(C1760n c1760n) {
        String str = (String) c1760n.m9166a(C1711d.aRp);
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        String valueOf = String.valueOf(((int) (Math.random() * 100.0d)) + 1);
        c1760n.m9169a((C1711d<C1711d<String>>) C1711d.aRp, (C1711d<String>) valueOf);
        return valueOf;
    }

    /* renamed from: Bz */
    public String m9866Bz() {
        return this.awc;
    }

    /* renamed from: BA */
    public String m9865BA() {
        return this.aWl;
    }

    /* renamed from: Lv */
    public String m9867Lv() {
        return this.aWm;
    }
}
