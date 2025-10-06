package com.applovin.impl.sdk.p105e;

import com.applovin.impl.p075b.C1525e;
import com.applovin.impl.p075b.C1533m;
import com.applovin.impl.p075b.EnumC1526f;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.p101ad.EnumC1691b;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.utils.C1816y;
import com.applovin.impl.sdk.utils.C1817z;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAdLoadListener;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.sdk.e.t */
/* loaded from: classes.dex */
public abstract class AbstractC1745t extends AbstractRunnableC1729d {
    private final AppLovinAdLoadListener aTG;
    private final a aUT;

    AbstractC1745t(C1525e c1525e, AppLovinAdLoadListener appLovinAdLoadListener, C1760n c1760n) {
        super("TaskProcessVastResponse", c1760n);
        if (c1525e == null) {
            throw new IllegalArgumentException("No context specified.");
        }
        this.aTG = appLovinAdLoadListener;
        this.aUT = (a) c1525e;
    }

    /* renamed from: a */
    public static AbstractC1745t m8945a(JSONObject jSONObject, JSONObject jSONObject2, EnumC1691b enumC1691b, AppLovinAdLoadListener appLovinAdLoadListener, C1760n c1760n) {
        return new c(new a(jSONObject, jSONObject2, enumC1691b, c1760n), appLovinAdLoadListener, c1760n);
    }

    /* renamed from: a */
    public static AbstractC1745t m8944a(String str, JSONObject jSONObject, JSONObject jSONObject2, EnumC1691b enumC1691b, AppLovinAdLoadListener appLovinAdLoadListener, C1760n c1760n) {
        return new b(str, new a(jSONObject, jSONObject2, enumC1691b, c1760n), appLovinAdLoadListener, c1760n);
    }

    /* renamed from: a */
    public static AbstractC1745t m8943a(C1816y c1816y, C1525e c1525e, AppLovinAdLoadListener appLovinAdLoadListener, C1760n c1760n) {
        return new d(c1816y, c1525e, appLovinAdLoadListener, c1760n);
    }

    /* renamed from: dw */
    protected C1816y m8948dw(String str) {
        try {
            return C1817z.m10004e(str, this.sdk);
        } catch (Throwable th) {
            C1820x c1820x = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10032c(this.tag, "Failed to process VAST response", th);
            }
            m8946a(EnumC1526f.XML_PARSING);
            return null;
        }
    }

    /* renamed from: a */
    void m8947a(C1816y c1816y) {
        int Mr = this.aUT.m7188Mr();
        C1820x c1820x = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f(this.tag, "Finished parsing XML at depth " + Mr);
        }
        this.aUT.m8949b(c1816y);
        if (C1533m.m7231d(c1816y)) {
            int intValue = ((Integer) this.sdk.m9165a(C1709b.aPs)).intValue();
            if (Mr < intValue) {
                C1820x c1820x2 = this.logger;
                if (C1820x.m10022Fn()) {
                    this.logger.m10033f(this.tag, "VAST response is wrapper. Resolving...");
                }
                this.sdk.m9106BO().m8932b(new C1751z(this.aUT, this.aTG, this.sdk));
                return;
            }
            C1820x c1820x3 = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10036i(this.tag, "Reached beyond max wrapper depth of " + intValue);
            }
            m8946a(EnumC1526f.WRAPPER_LIMIT_REACHED);
            return;
        }
        if (C1533m.m7232e(c1816y)) {
            C1820x c1820x4 = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10033f(this.tag, "VAST response is inline. Rendering ad...");
            }
            this.sdk.m9106BO().m8932b(new C1747v(this.aUT, this.aTG, this.sdk));
            return;
        }
        C1820x c1820x5 = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10036i(this.tag, "VAST response is an error");
        }
        m8946a(EnumC1526f.NO_WRAPPER_RESPONSE);
    }

    /* renamed from: a */
    void m8946a(EnumC1526f enumC1526f) {
        C1820x c1820x = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10036i(this.tag, "Failed to process VAST response due to VAST error code " + enumC1526f);
        }
        C1533m.m7222a(this.aUT, this.aTG, enumC1526f, -6, this.sdk);
    }

    /* renamed from: com.applovin.impl.sdk.e.t$c */
    private static final class c extends AbstractC1745t {
        private final JSONObject aUV;

        c(C1525e c1525e, AppLovinAdLoadListener appLovinAdLoadListener, C1760n c1760n) {
            super(c1525e, appLovinAdLoadListener, c1760n);
            this.aUV = c1525e.m7190Mt();
        }

        @Override // java.lang.Runnable
        public void run() {
            C1820x c1820x = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10033f(this.tag, "Processing SDK JSON response...");
            }
            String string = JsonUtils.getString(this.aUV, "xml", null);
            if (StringUtils.isValidString(string)) {
                if (string.length() < ((Integer) this.sdk.m9165a(C1709b.aPr)).intValue()) {
                    m8947a(m8948dw(string));
                    return;
                }
                C1820x c1820x2 = this.logger;
                if (C1820x.m10022Fn()) {
                    this.logger.m10036i(this.tag, "VAST response is over max length");
                }
                m8946a(EnumC1526f.XML_PARSING);
                return;
            }
            C1820x c1820x3 = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10036i(this.tag, "No VAST response received.");
            }
            m8946a(EnumC1526f.NO_WRAPPER_RESPONSE);
        }
    }

    /* renamed from: com.applovin.impl.sdk.e.t$b */
    private static final class b extends AbstractC1745t {
        private final String aUU;

        b(String str, C1525e c1525e, AppLovinAdLoadListener appLovinAdLoadListener, C1760n c1760n) {
            super(c1525e, appLovinAdLoadListener, c1760n);
            this.aUU = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            m8947a(m8948dw(this.aUU));
        }
    }

    /* renamed from: com.applovin.impl.sdk.e.t$d */
    private static final class d extends AbstractC1745t {
        private final C1816y aUW;

        d(C1816y c1816y, C1525e c1525e, AppLovinAdLoadListener appLovinAdLoadListener, C1760n c1760n) {
            super(c1525e, appLovinAdLoadListener, c1760n);
            if (c1816y == null) {
                throw new IllegalArgumentException("No response specified.");
            }
            if (c1525e == null) {
                throw new IllegalArgumentException("No context specified.");
            }
            if (appLovinAdLoadListener == null) {
                throw new IllegalArgumentException("No callback specified.");
            }
            this.aUW = c1816y;
        }

        @Override // java.lang.Runnable
        public void run() {
            C1820x c1820x = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10033f(this.tag, "Processing VAST Wrapper response...");
            }
            m8947a(this.aUW);
        }
    }

    /* renamed from: com.applovin.impl.sdk.e.t$a */
    private static final class a extends C1525e {
        a(JSONObject jSONObject, JSONObject jSONObject2, EnumC1691b enumC1691b, C1760n c1760n) {
            super(jSONObject, jSONObject2, enumC1691b, c1760n);
        }

        /* renamed from: b */
        void m8949b(C1816y c1816y) {
            if (c1816y == null) {
                throw new IllegalArgumentException("No aggregated vast response specified");
            }
            this.aXl.add(c1816y);
        }
    }
}
