package com.applovin.impl.mediation.p081d;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import com.applovin.impl.mediation.MaxAdWaterfallInfoImpl;
import com.applovin.impl.mediation.MaxErrorImpl;
import com.applovin.impl.mediation.MaxMediatedNetworkInfoImpl;
import com.applovin.impl.mediation.MaxNetworkResponseInfoImpl;
import com.applovin.impl.mediation.ads.AbstractC1558a;
import com.applovin.impl.mediation.p077b.AbstractC1561a;
import com.applovin.impl.mediation.p081d.C1584e;
import com.applovin.impl.mediation.p096e.C1635a;
import com.applovin.impl.mediation.p096e.C1637c;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.p104d.C1719f;
import com.applovin.impl.sdk.p105e.AbstractRunnableC1729d;
import com.applovin.impl.sdk.p105e.C1742q;
import com.applovin.impl.sdk.utils.AbstractC1812u;
import com.applovin.impl.sdk.utils.C1797f;
import com.applovin.impl.sdk.utils.C1804m;
import com.applovin.impl.sdk.utils.C1809r;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.MaxNetworkResponseInfo;
import com.applovin.sdk.AppLovinSdkUtils;
import com.ironsource.mediationsdk.C7043g;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.mediation.d.e */
/* loaded from: classes.dex */
public class C1584e extends AbstractRunnableC1729d {
    private static final AtomicBoolean awA = new AtomicBoolean();
    private final String adUnitId;
    private final List<MaxNetworkResponseInfo> akY;
    private final WeakReference<Context> alO;
    private final JSONObject awB;
    private final AbstractC1558a.a awC;
    private final Queue<AbstractC1561a> awD;
    private final Object awE;
    private final Queue<AbstractC1561a> awF;
    private final Object awG;
    private final int awH;
    private final AtomicBoolean awI;
    private final AtomicBoolean awJ;
    private final AtomicBoolean awK;
    private AbstractC1561a awL;
    private C1809r awM;
    private final MaxAdFormat format;
    private long startTimeMillis;

    /* renamed from: com.applovin.impl.mediation.d.e$b */
    private enum b {
        BIDDING,
        TAG
    }

    public C1584e(String str, MaxAdFormat maxAdFormat, Map<String, Object> map, JSONObject jSONObject, Context context, C1760n c1760n, AbstractC1558a.a aVar) {
        super("TaskProcessMediationWaterfallV2", c1760n, str);
        this.awD = new LinkedList();
        this.awE = new Object();
        this.awF = new LinkedList();
        this.awG = new Object();
        this.awI = new AtomicBoolean();
        this.awJ = new AtomicBoolean();
        this.awK = new AtomicBoolean();
        this.adUnitId = str;
        this.format = maxAdFormat;
        this.awB = jSONObject;
        this.awC = aVar;
        this.alO = new WeakReference<>(context);
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, CampaignUnit.JSON_KEY_ADS, new JSONArray());
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            AbstractC1561a m7398a = AbstractC1561a.m7398a(i2, map, JsonUtils.getJSONObject(jSONArray, i2, (JSONObject) null), jSONObject, c1760n);
            if (m7398a.isBidding()) {
                this.awF.add(m7398a);
            } else {
                this.awD.add(m7398a);
            }
        }
        int size = this.awD.size() + this.awF.size();
        this.awH = size;
        this.akY = new ArrayList(size);
    }

    @Override // java.lang.Runnable
    public void run() {
        this.startTimeMillis = SystemClock.elapsedRealtime();
        if (this.awB.optBoolean("is_testing", false) && !this.sdk.m9133CE().isEnabled() && awA.compareAndSet(false, true)) {
            AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.mediation.d.e$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    C1584e.this.m7698zJ();
                }
            });
        }
        if (this.awH == 0) {
            C1820x c1820x = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10035h(this.tag, "No ads were returned from the server for " + this.format.getLabel() + " ad unit " + this.adUnitId);
            }
            AbstractC1812u.m9919a(this.adUnitId, this.format, this.awB, this.sdk);
            JSONObject jSONObject = JsonUtils.getJSONObject(this.awB, C7043g.f15803f, new JSONObject());
            long j2 = JsonUtils.getLong(jSONObject, "alfdcs", 0L);
            final MaxErrorImpl maxErrorImpl = new MaxErrorImpl(204, "MAX returned no eligible ads from any mediated networks for this app/device.");
            if (j2 > 0) {
                long millis = TimeUnit.SECONDS.toMillis(j2);
                Runnable runnable = new Runnable() { // from class: com.applovin.impl.mediation.d.e$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        C1584e.this.m7669a(maxErrorImpl);
                    }
                };
                if (JsonUtils.getBoolean(jSONObject, "alfdcs_iba", false).booleanValue()) {
                    C1797f.m9643a(millis, this.sdk, runnable);
                    return;
                } else {
                    AppLovinSdkUtils.runOnUiThreadDelayed(runnable, millis);
                    return;
                }
            }
            m7669a(maxErrorImpl);
            return;
        }
        C1820x c1820x2 = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f(this.tag, "Starting waterfall for " + this.format.getLabel() + " ad unit " + this.adUnitId + " with " + this.awH + " ad(s)...");
        }
        m7677a(b.TAG);
        m7677a(b.BIDDING);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zJ */
    public /* synthetic */ void m7698zJ() {
        AbstractC1812u.m9920a("MAX SDK Not Initialized In Test Mode", "Test ads may not load. Please force close and restart the app if you experience issues.", this.sdk.m9134CF());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m7677a(b bVar) {
        AbstractC1561a m7682c = m7682c(bVar);
        if (m7682c == null) {
            m7687d(bVar);
            return false;
        }
        this.sdk.m9106BO().m8929a(new a(m7682c, bVar), C1742q.b.MEDIATION_MAIN);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public AbstractC1561a m7678b(b bVar) {
        return m7665a(bVar, true);
    }

    /* renamed from: c */
    private AbstractC1561a m7682c(b bVar) {
        return m7665a(bVar, false);
    }

    /* renamed from: a */
    private AbstractC1561a m7665a(b bVar, boolean z) {
        AbstractC1561a peek;
        AbstractC1561a peek2;
        if (bVar == b.BIDDING) {
            synchronized (this.awG) {
                peek2 = z ? this.awF.peek() : this.awF.poll();
            }
            return peek2;
        }
        synchronized (this.awE) {
            peek = z ? this.awD.peek() : this.awD.poll();
        }
        return peek;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m7687d(b bVar) {
        if (b.BIDDING == bVar) {
            this.awI.compareAndSet(false, true);
        } else if (b.TAG == bVar) {
            this.awJ.compareAndSet(false, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public void m7692h(AbstractC1561a abstractC1561a) {
        m7670a(abstractC1561a, (AbstractC1561a) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m7670a(AbstractC1561a abstractC1561a, AbstractC1561a abstractC1561a2) {
        if (this.awK.compareAndSet(false, true)) {
            m7697zI();
            m7696zH();
            this.sdk.m9131CC().m10037b(abstractC1561a, abstractC1561a2);
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.startTimeMillis;
            C1820x c1820x = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10034g(this.tag, "Waterfall loaded in " + elapsedRealtime + "ms from " + abstractC1561a.m7484yA() + " for " + this.format + " ad unit " + this.adUnitId);
            }
            abstractC1561a.setWaterfall(new MaxAdWaterfallInfoImpl(abstractC1561a, elapsedRealtime, this.akY));
            C1804m.m9713a((MaxAdListener) this.awC, (MaxAd) abstractC1561a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public void m7669a(MaxError maxError) {
        int i2 = 0;
        if (this.awK.compareAndSet(false, true)) {
            if (maxError.getCode() == 204) {
                this.sdk.m9109BR().m8783a(C1719f.aTj);
            } else if (maxError.getCode() == -5001) {
                this.sdk.m9109BR().m8783a(C1719f.aTk);
            } else {
                this.sdk.m9109BR().m8783a(C1719f.aTl);
            }
            ArrayList arrayList = new ArrayList(this.akY.size());
            for (MaxNetworkResponseInfo maxNetworkResponseInfo : this.akY) {
                if (maxNetworkResponseInfo.getAdLoadState() == MaxNetworkResponseInfo.AdLoadState.FAILED_TO_LOAD) {
                    arrayList.add(maxNetworkResponseInfo);
                }
            }
            if (arrayList.size() > 0) {
                StringBuilder sb = new StringBuilder("======FAILED AD LOADS======\n");
                while (i2 < arrayList.size()) {
                    MaxNetworkResponseInfo maxNetworkResponseInfo2 = (MaxNetworkResponseInfo) arrayList.get(i2);
                    i2++;
                    sb.append(i2);
                    sb.append(") ");
                    sb.append(maxNetworkResponseInfo2.getMediatedNetwork().getName());
                    sb.append("\n..code: ");
                    sb.append(maxNetworkResponseInfo2.getError().getCode());
                    sb.append("\n..message: ");
                    sb.append(maxNetworkResponseInfo2.getError().getMessage());
                    sb.append("\n");
                }
                ((MaxErrorImpl) maxError).setAdLoadFailureInfo(sb.toString());
            }
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.startTimeMillis;
            C1820x c1820x = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10034g(this.tag, "Waterfall failed in " + elapsedRealtime + "ms for " + this.format + " ad unit " + this.adUnitId + " with error: " + maxError);
            }
            ((MaxErrorImpl) maxError).setWaterfall(new MaxAdWaterfallInfoImpl(null, JsonUtils.getString(this.awB, "waterfall_name", ""), JsonUtils.getString(this.awB, "waterfall_test_name", ""), elapsedRealtime, this.akY));
            C1804m.m9720a(this.awC, this.adUnitId, maxError);
        }
    }

    /* renamed from: zH */
    private void m7696zH() {
        m7676a(this.awD);
        m7676a(this.awF);
    }

    /* renamed from: a */
    private void m7676a(Queue<AbstractC1561a> queue) {
        Iterator<AbstractC1561a> it = queue.iterator();
        while (it.hasNext()) {
            m7671a(it.next(), MaxNetworkResponseInfo.AdLoadState.AD_LOAD_NOT_ATTEMPTED, -1L, null);
        }
    }

    /* renamed from: zI */
    private void m7697zI() {
        C1809r c1809r = this.awM;
        if (c1809r == null) {
            return;
        }
        c1809r.m9855tT();
        this.awM = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m7671a(AbstractC1561a abstractC1561a, MaxNetworkResponseInfo.AdLoadState adLoadState, long j2, MaxError maxError) {
        this.akY.add(new MaxNetworkResponseInfoImpl(adLoadState, new MaxMediatedNetworkInfoImpl(C1637c.m8113a(abstractC1561a.m7482vt(), this.sdk)), abstractC1561a.getCredentials(), abstractC1561a.isBidding(), j2, maxError));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.applovin.impl.mediation.d.e$a */
    class a extends AbstractRunnableC1729d {
        private final AbstractC1561a aml;
        private final String awN;
        private final b awO;
        private final int awP;
        private final long startTimeMillis;

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: ch */
        public void m7704ch(String str) {
        }

        private a(AbstractC1561a abstractC1561a, b bVar) {
            super(C1584e.this.tag, C1584e.this.sdk, C1584e.this.adUnitId);
            this.awN = this.tag + ":" + bVar;
            this.startTimeMillis = SystemClock.elapsedRealtime();
            this.aml = abstractC1561a;
            this.awO = bVar;
            this.awP = abstractC1561a.m7401ah() + 1;
        }

        @Override // java.lang.Runnable
        public void run() {
            C1820x c1820x = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10033f(this.awN, "Loading ad " + this.awP + " of " + C1584e.this.awH + " from " + this.aml.m7484yA() + " for " + C1584e.this.format + " ad unit " + C1584e.this.adUnitId);
            }
            m7704ch("started to load ad");
            Context context = (Context) C1584e.this.alO.get();
            this.sdk.m9162Cy().loadThirdPartyMediatedAd(C1584e.this.adUnitId, this.aml, context instanceof Activity ? (Activity) context : this.sdk.m9134CF(), new AnonymousClass1(C1584e.this.awC));
        }

        /* renamed from: com.applovin.impl.mediation.d.e$a$1, reason: invalid class name */
        class AnonymousClass1 extends C1635a {
            AnonymousClass1(AbstractC1558a.a aVar) {
                super(aVar);
            }

            @Override // com.applovin.impl.mediation.p096e.C1635a, com.applovin.mediation.MaxAdListener
            public void onAdLoaded(MaxAd maxAd) {
                boolean z;
                long m7423xt;
                AbstractC1561a abstractC1561a;
                a.this.m7704ch("loaded ad");
                AbstractC1561a abstractC1561a2 = (AbstractC1561a) maxAd;
                long elapsedRealtime = SystemClock.elapsedRealtime() - a.this.startTimeMillis;
                C1820x unused = a.this.logger;
                if (C1820x.m10022Fn()) {
                    a.this.logger.m10033f(a.this.awN, "Ad (" + a.this.awP + ") loaded in " + elapsedRealtime + "ms for " + C1584e.this.format + " ad unit " + C1584e.this.adUnitId);
                }
                C1584e.this.m7671a(abstractC1561a2, MaxNetworkResponseInfo.AdLoadState.AD_LOADED, elapsedRealtime, null);
                C1584e.this.m7687d(a.this.awO);
                if (b.BIDDING == a.this.awO) {
                    z = C1584e.this.awJ.get();
                    m7423xt = abstractC1561a2.m7424xu();
                } else {
                    z = C1584e.this.awI.get();
                    m7423xt = abstractC1561a2.m7423xt();
                }
                if (!z && m7423xt != 0) {
                    C1584e.this.awL = abstractC1561a2;
                    if (m7423xt < 0) {
                        return;
                    }
                    C1584e.this.awM = C1809r.m9852b(m7423xt, a.this.sdk, new Runnable() { // from class: com.applovin.impl.mediation.d.e$a$1$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            C1584e.a.AnonymousClass1.this.m7713zK();
                        }
                    });
                    return;
                }
                if (a.this.m7711i(abstractC1561a2)) {
                    abstractC1561a = abstractC1561a2;
                    abstractC1561a2 = C1584e.this.awL;
                } else {
                    abstractC1561a = C1584e.this.awL;
                }
                C1584e.this.m7670a(abstractC1561a2, abstractC1561a);
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: zK */
            public /* synthetic */ void m7713zK() {
                C1584e.this.m7692h(C1584e.this.awL);
            }

            @Override // com.applovin.impl.mediation.p096e.C1635a, com.applovin.mediation.MaxAdListener
            public void onAdLoadFailed(String str, MaxError maxError) {
                long elapsedRealtime = SystemClock.elapsedRealtime() - a.this.startTimeMillis;
                C1820x unused = a.this.logger;
                if (C1820x.m10022Fn()) {
                    a.this.logger.m10033f(a.this.awN, "Ad (" + a.this.awP + ") failed to load in " + elapsedRealtime + "ms for " + C1584e.this.format + " ad unit " + str + " with error: " + maxError);
                }
                a.this.m7704ch("failed to load ad: " + maxError.getCode());
                C1584e.this.m7671a(a.this.aml, MaxNetworkResponseInfo.AdLoadState.FAILED_TO_LOAD, elapsedRealtime, maxError);
                if (C1584e.this.awK.get()) {
                    return;
                }
                if (C1584e.this.awL != null) {
                    if (a.this.m7711i(C1584e.this.m7678b(a.this.awO))) {
                        C1584e.this.m7692h(C1584e.this.awL);
                        return;
                    }
                }
                if ((!C1584e.this.m7677a(a.this.awO)) && C1584e.this.awJ.get() && C1584e.this.awI.get()) {
                    C1584e.this.m7669a(new MaxErrorImpl(-5001, "MAX returned eligible ads from mediated networks, but all ads failed to load. Inspect getWaterfall() for more info."));
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: i */
        public boolean m7711i(AbstractC1561a abstractC1561a) {
            if (C1584e.this.awL == null) {
                return false;
            }
            if (abstractC1561a == null) {
                return true;
            }
            double m7425xv = C1584e.this.awL.m7425xv();
            double m7425xv2 = abstractC1561a.m7425xv();
            return (m7425xv < 0.0d || m7425xv2 < 0.0d) ? C1584e.this.awL.m7401ah() < abstractC1561a.m7401ah() : m7425xv > m7425xv2;
        }
    }
}
