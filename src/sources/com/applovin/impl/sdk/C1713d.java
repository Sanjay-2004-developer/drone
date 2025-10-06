package com.applovin.impl.sdk;

import com.amazon.aps.shared.util.APSSharedUtil;
import com.applovin.impl.sdk.p101ad.AppLovinAdImpl;
import com.applovin.impl.sdk.p101ad.C1693d;
import com.applovin.impl.sdk.p101ad.C1695f;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.applovin.impl.sdk.d */
/* loaded from: classes.dex */
public class C1713d {
    private final C1820x logger;
    private final C1760n sdk;
    private final Map<C1693d, C1822z> alu = new HashMap();
    private final Map<C1693d, C1822z> ayW = new HashMap();
    private final Object ayV = new Object();

    C1713d(C1760n c1760n) {
        this.sdk = c1760n;
        this.logger = c1760n.m9105BN();
        for (C1693d c1693d : C1693d.m8524FT()) {
            this.alu.put(c1693d, new C1822z());
            this.ayW.put(c1693d, new C1822z());
        }
    }

    /* renamed from: a */
    public AppLovinAdImpl m8739a(C1693d c1693d) {
        C1695f c1695f;
        synchronized (this.ayV) {
            C1822z m8736d = m8736d(c1693d);
            if (m8736d.m10047Fq() > 0) {
                m8737e(c1693d).m10050c(m8736d.m10048Fr());
                c1695f = new C1695f(c1693d, this.sdk);
            } else {
                c1695f = null;
            }
        }
        if (c1695f != null) {
            if (C1820x.m10022Fn()) {
                this.logger.m10033f("AdPreloadManager", "Retrieved ad of zone " + c1693d + APSSharedUtil.TRUNCATE_SEPARATOR);
            }
        } else if (C1820x.m10022Fn()) {
            this.logger.m10033f("AdPreloadManager", "Unable to retrieve ad of zone " + c1693d + APSSharedUtil.TRUNCATE_SEPARATOR);
        }
        return c1695f;
    }

    /* renamed from: a */
    void m8740a(AppLovinAdImpl appLovinAdImpl) {
        synchronized (this.ayV) {
            m8736d(appLovinAdImpl.getAdZone()).m10050c(appLovinAdImpl);
            if (C1820x.m10022Fn()) {
                this.logger.m10033f("AdPreloadManager", "Ad enqueued: " + appLovinAdImpl);
            }
        }
    }

    /* renamed from: b */
    public AppLovinAdImpl m8741b(C1693d c1693d) {
        AppLovinAdImpl m10048Fr;
        synchronized (this.ayV) {
            m10048Fr = m8738f(c1693d).m10048Fr();
        }
        return m10048Fr;
    }

    /* renamed from: c */
    public AppLovinAdBase m8743c(C1693d c1693d) {
        AppLovinAdImpl m10049Fs;
        synchronized (this.ayV) {
            m10049Fs = m8738f(c1693d).m10049Fs();
        }
        return m10049Fs;
    }

    /* renamed from: b */
    public void m8742b(AppLovinAdImpl appLovinAdImpl) {
        synchronized (this.ayV) {
            m8738f(appLovinAdImpl.getAdZone()).m10051d(appLovinAdImpl);
        }
    }

    /* renamed from: d */
    private C1822z m8736d(C1693d c1693d) {
        C1822z c1822z;
        synchronized (this.ayV) {
            c1822z = this.alu.get(c1693d);
            if (c1822z == null) {
                c1822z = new C1822z();
                this.alu.put(c1693d, c1822z);
            }
        }
        return c1822z;
    }

    /* renamed from: e */
    private C1822z m8737e(C1693d c1693d) {
        C1822z c1822z;
        synchronized (this.ayV) {
            c1822z = this.ayW.get(c1693d);
            if (c1822z == null) {
                c1822z = new C1822z();
                this.ayW.put(c1693d, c1822z);
            }
        }
        return c1822z;
    }

    /* renamed from: f */
    private C1822z m8738f(C1693d c1693d) {
        synchronized (this.ayV) {
            C1822z m8737e = m8737e(c1693d);
            if (m8737e.m10047Fq() > 0) {
                return m8737e;
            }
            return m8736d(c1693d);
        }
    }
}
