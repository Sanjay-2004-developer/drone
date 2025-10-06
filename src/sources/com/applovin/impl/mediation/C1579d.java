package com.applovin.impl.mediation;

import android.content.Context;
import android.os.SystemClock;
import com.applovin.impl.mediation.C1579d;
import com.applovin.impl.mediation.ads.AbstractC1558a;
import com.applovin.impl.mediation.p077b.AbstractC1561a;
import com.applovin.impl.mediation.p081d.C1581b;
import com.applovin.impl.mediation.p081d.C1582c;
import com.applovin.impl.mediation.p096e.C1637c;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.p103c.C1708a;
import com.applovin.impl.sdk.utils.AbstractC1812u;
import com.applovin.impl.sdk.utils.AppLovinSdkExtraParameterKey;
import com.applovin.impl.sdk.utils.C1804m;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxError;
import com.applovin.sdk.AppLovinSdkUtils;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;

/* renamed from: com.applovin.impl.mediation.d */
/* loaded from: classes.dex */
public class C1579d {
    private final Map<String, c> als = new HashMap(4);
    private final Object alt = new Object();
    private final Map<String, AbstractC1561a> alu = new HashMap(4);
    private final Object alv = new Object();
    private final Map<String, Integer> alw = new HashMap();
    private final Object alx = new Object();
    private final C1760n sdk;

    /* renamed from: com.applovin.impl.mediation.d$c */
    private static class c {
        private final AtomicBoolean alT;
        private int alU;
        private volatile AbstractC1558a.a alV;
        private final String loadTag;

        /* renamed from: e */
        static /* synthetic */ int m7643e(c cVar) {
            int i2 = cVar.alU;
            cVar.alU = i2 + 1;
            return i2;
        }

        private c(String str) {
            this.alT = new AtomicBoolean();
            this.loadTag = str;
        }
    }

    /* renamed from: com.applovin.impl.mediation.d$a */
    public enum a {
        PUBLISHER_INITIATED("publisher_initiated"),
        SEQUENTIAL_OR_PRECACHE("sequential_or_precache"),
        REFRESH("refresh"),
        EXPONENTIAL_RETRY("exponential_retry"),
        EXPIRED("expired"),
        NATIVE_AD_PLACER("native_ad_placer");


        /* renamed from: Jn */
        private final String f5592Jn;

        a(String str) {
            this.f5592Jn = str;
        }

        /* renamed from: tU */
        public String m7625tU() {
            return this.f5592Jn;
        }
    }

    public C1579d(C1760n c1760n) {
        this.sdk = c1760n;
    }

    /* renamed from: bw */
    public boolean m7621bw(String str) {
        boolean z;
        synchronized (this.alv) {
            z = this.alu.get(str) != null;
        }
        return z;
    }

    /* renamed from: o */
    public void m7623o(String str, String str2) {
        synchronized (this.alt) {
            this.als.remove(m7618q(str, str2));
        }
    }

    /* renamed from: a */
    public void m7619a(String str, String str2, MaxAdFormat maxAdFormat, a aVar, Map<String, Object> map, Map<String, Object> map2, Context context, AbstractC1558a.a aVar2) {
        AbstractC1561a m7615bx = (this.sdk.m9133CE().m8091xj() || AbstractC1812u.m9936ak(C1760n.getApplicationContext())) ? null : m7615bx(str);
        if (m7615bx != null) {
            m7615bx.setLoadTag(str2);
            m7615bx.m7408xC().m8181uf().m7287a(aVar2);
            aVar2.onAdLoaded(m7615bx);
            if (m7615bx.m7429xz().endsWith("load")) {
                aVar2.onAdRevenuePaid(m7615bx);
            }
        }
        c m7617p = m7617p(str, str2);
        if (!m7617p.alT.compareAndSet(false, true)) {
            if (m7617p.alV != null && m7617p.alV != aVar2) {
                C1820x.m10021F("MediationAdLoadManager", "Attempting to load ad for same ad unit id (" + str + ") while another ad load is already in progress!");
            }
            m7617p.alV = aVar2;
            return;
        }
        if (m7615bx == null) {
            m7617p.alV = aVar2;
        }
        Map<String, Object> synchronizedMap = Collections.synchronizedMap(new HashMap());
        synchronizedMap.put("art", aVar.m7625tU());
        if (StringUtils.isValidString(str2)) {
            synchronizedMap.put("alt", str2);
        }
        m7613a(str, maxAdFormat, map, map2, synchronizedMap, context, new b(map, map2, synchronizedMap, m7617p, maxAdFormat, SystemClock.elapsedRealtime(), this, this.sdk, context));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m7613a(final String str, final MaxAdFormat maxAdFormat, final Map<String, Object> map, final Map<String, Object> map2, final Map<String, Object> map3, final Context context, final AbstractC1558a.a aVar) {
        final long elapsedRealtime = SystemClock.elapsedRealtime();
        this.sdk.m9106BO().m8929a(new C1581b(str, maxAdFormat, map, context, this.sdk, new C1581b.a() { // from class: com.applovin.impl.mediation.d.1
            @Override // com.applovin.impl.mediation.p081d.C1581b.a
            /* renamed from: a */
            public void mo7624a(JSONArray jSONArray) {
                map3.put("sct_ms", Long.valueOf(SystemClock.elapsedRealtime() - elapsedRealtime));
                map3.put("calfc", Integer.valueOf(C1579d.this.m7620bA(str)));
                C1579d.this.sdk.m9106BO().m8932b(new C1582c(str, maxAdFormat, map, map2, map3, jSONArray, context, C1579d.this.sdk, aVar));
            }
        }), C1637c.m8116f(maxAdFormat));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m7614b(AbstractC1561a abstractC1561a) {
        synchronized (this.alv) {
            if (this.alu.containsKey(abstractC1561a.getAdUnitId())) {
                C1820x.m10024H("AppLovinSdk", "Ad in cache already: " + abstractC1561a.getAdUnitId());
            }
            this.alu.put(abstractC1561a.getAdUnitId(), abstractC1561a);
        }
    }

    /* renamed from: bx */
    private AbstractC1561a m7615bx(String str) {
        AbstractC1561a abstractC1561a;
        synchronized (this.alv) {
            abstractC1561a = this.alu.get(str);
            this.alu.remove(str);
        }
        return abstractC1561a;
    }

    /* renamed from: p */
    private c m7617p(String str, String str2) {
        c cVar;
        synchronized (this.alt) {
            String m7618q = m7618q(str, str2);
            cVar = this.als.get(m7618q);
            if (cVar == null) {
                cVar = new c(str2);
                this.als.put(m7618q, cVar);
            }
        }
        return cVar;
    }

    /* renamed from: q */
    private String m7618q(String str, String str2) {
        String str3;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        if (str2 != null) {
            str3 = "-" + str2;
        } else {
            str3 = "";
        }
        sb.append(str3);
        return sb.toString();
    }

    /* renamed from: by */
    public void m7622by(String str) {
        synchronized (this.alx) {
            this.sdk.m9105BN();
            if (C1820x.m10022Fn()) {
                this.sdk.m9105BN().m10033f("MediationAdLoadManager", "Incrementing ad load failures count for ad unit ID: " + str);
            }
            Integer num = this.alw.get(str);
            if (num == null) {
                num = 0;
            }
            this.alw.put(str, Integer.valueOf(num.intValue() + 1));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: bz */
    public void m7616bz(String str) {
        synchronized (this.alx) {
            this.sdk.m9105BN();
            if (C1820x.m10022Fn()) {
                this.sdk.m9105BN().m10033f("MediationAdLoadManager", "Clearing ad load failures count for ad unit ID: " + str);
            }
            this.alw.remove(str);
        }
    }

    /* renamed from: bA */
    public int m7620bA(String str) {
        int intValue;
        synchronized (this.alx) {
            Integer num = this.alw.get(str);
            intValue = num != null ? num.intValue() : 0;
        }
        return intValue;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.applovin.impl.mediation.d$b */
    static class b implements AbstractC1558a.a {
        private final WeakReference<Context> alO;
        private final C1579d alP;
        private final c alQ;
        private final Map<String, Object> alR;
        private final int alS;
        private final Map<String, Object> extraParameters;
        private final MaxAdFormat format;
        private final Map<String, Object> localExtraParameters;
        private final C1760n sdk;
        private long startTimeMillis;

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdClicked(MaxAd maxAd) {
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdDisplayFailed(MaxAd maxAd, MaxError maxError) {
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdDisplayed(MaxAd maxAd) {
        }

        @Override // com.applovin.mediation.MaxAdRequestListener
        public void onAdRequestStarted(String str) {
        }

        @Override // com.applovin.mediation.MaxAdRevenueListener
        public void onAdRevenuePaid(MaxAd maxAd) {
        }

        private b(Map<String, Object> map, Map<String, Object> map2, Map<String, Object> map3, c cVar, MaxAdFormat maxAdFormat, long j2, C1579d c1579d, C1760n c1760n, Context context) {
            this.sdk = c1760n;
            this.alO = new WeakReference<>(context);
            this.alP = c1579d;
            this.alQ = cVar;
            this.format = maxAdFormat;
            this.extraParameters = map2;
            this.localExtraParameters = map;
            this.alR = map3;
            this.startTimeMillis = j2;
            if (CollectionUtils.getBoolean(map2, AppLovinSdkExtraParameterKey.DISABLE_AUTO_RETRIES)) {
                this.alS = -1;
            } else if (maxAdFormat.isAdViewAd() && CollectionUtils.getBoolean(map2, "auto_refresh_stopped")) {
                this.alS = Math.min(2, ((Integer) c1760n.m9165a(C1708a.aJV)).intValue());
            } else {
                this.alS = ((Integer) c1760n.m9165a(C1708a.aJV)).intValue();
            }
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoaded(MaxAd maxAd) {
            AbstractC1561a abstractC1561a = (AbstractC1561a) maxAd;
            abstractC1561a.setLoadTag(this.alQ.loadTag);
            abstractC1561a.setRequestLatencyMillis(SystemClock.elapsedRealtime() - this.startTimeMillis);
            this.alP.m7616bz(maxAd.getAdUnitId());
            this.alQ.alU = 0;
            if (this.alQ.alV == null) {
                this.alP.m7614b(abstractC1561a);
                this.alQ.alT.set(false);
                return;
            }
            abstractC1561a.m7408xC().m8181uf().m7287a(this.alQ.alV);
            this.alQ.alV.onAdLoaded(abstractC1561a);
            if (abstractC1561a.m7429xz().endsWith("load")) {
                this.alQ.alV.onAdRevenuePaid(abstractC1561a);
            }
            AbstractC1558a.a unused = this.alQ.alV;
            this.alQ.alV = null;
            if ((!this.sdk.m9178b(C1708a.aJU).contains(maxAd.getAdUnitId()) && !this.sdk.m9174a(C1708a.aJT, maxAd.getFormat())) || this.sdk.m9133CE().isEnabled() || this.sdk.m9133CE().m8091xj()) {
                this.alQ.alT.set(false);
                return;
            }
            Context context = this.alO.get();
            if (context == null) {
                context = C1760n.getApplicationContext();
            }
            this.startTimeMillis = SystemClock.elapsedRealtime();
            this.alR.put("art", a.SEQUENTIAL_OR_PRECACHE.m7625tU());
            this.alP.m7613a(maxAd.getAdUnitId(), maxAd.getFormat(), this.localExtraParameters, this.extraParameters, this.alR, context, this);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoadFailed(final String str, MaxError maxError) {
            this.alP.m7622by(str);
            if (!this.sdk.m9174a(C1708a.aJW, this.format) || this.alQ.alU >= this.alS) {
                this.alQ.alU = 0;
                this.alQ.alT.set(false);
                if (this.alQ.alV != null) {
                    MaxErrorImpl maxErrorImpl = (MaxErrorImpl) maxError;
                    maxErrorImpl.setLoadTag(this.alQ.loadTag);
                    maxErrorImpl.setRequestLatencyMillis(SystemClock.elapsedRealtime() - this.startTimeMillis);
                    C1804m.m9720a(this.alQ.alV, str, maxError);
                    this.alQ.alV = null;
                    return;
                }
                return;
            }
            c.m7643e(this.alQ);
            final int pow = (int) Math.pow(2.0d, this.alQ.alU);
            AppLovinSdkUtils.runOnUiThreadDelayed(new Runnable() { // from class: com.applovin.impl.mediation.d$b$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    C1579d.b.this.m7627d(pow, str);
                }
            }, TimeUnit.SECONDS.toMillis(pow));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: d */
        public /* synthetic */ void m7627d(int i2, String str) {
            this.extraParameters.put("retry_delay_sec", Integer.valueOf(i2));
            this.extraParameters.put("retry_attempt", Integer.valueOf(this.alQ.alU));
            Context context = this.alO.get();
            if (context == null) {
                context = C1760n.getApplicationContext();
            }
            this.alR.put("art", a.EXPONENTIAL_RETRY.m7625tU());
            this.alR.put("era", Integer.valueOf(this.alQ.alU));
            this.alP.m7613a(str, this.format, this.localExtraParameters, this.extraParameters, this.alR, context, this);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdHidden(MaxAd maxAd) {
            throw new IllegalStateException("Wrong callback invoked for ad: " + maxAd);
        }
    }
}
