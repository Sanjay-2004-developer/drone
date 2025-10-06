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
import com.applovin.impl.mediation.p096e.C1635a;
import com.applovin.impl.mediation.p096e.C1637c;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.p104d.C1719f;
import com.applovin.impl.sdk.p105e.AbstractRunnableC1729d;
import com.applovin.impl.sdk.utils.AbstractC1812u;
import com.applovin.impl.sdk.utils.C1797f;
import com.applovin.impl.sdk.utils.C1804m;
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
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.mediation.d.f */
/* loaded from: classes.dex */
public class C1585f extends AbstractRunnableC1729d {
    private static final AtomicBoolean awA = new AtomicBoolean();
    private final List<MaxNetworkResponseInfo> akY;
    private final String awV;
    private final MaxAdFormat awW;
    private final JSONObject awX;
    private final List<AbstractC1561a> awY;
    private final AbstractC1558a.a awZ;
    private final WeakReference<Context> axa;
    private long startTimeMillis;

    C1585f(String str, MaxAdFormat maxAdFormat, Map<String, Object> map, JSONObject jSONObject, Context context, C1760n c1760n, AbstractC1558a.a aVar) {
        super("TaskProcessMediationWaterfall", c1760n, str);
        this.awV = str;
        this.awW = maxAdFormat;
        this.awX = jSONObject;
        this.awZ = aVar;
        this.axa = new WeakReference<>(context);
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, CampaignUnit.JSON_KEY_ADS, new JSONArray());
        this.awY = new ArrayList(jSONArray.length());
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            this.awY.add(AbstractC1561a.m7398a(i2, map, JsonUtils.getJSONObject(jSONArray, i2, (JSONObject) null), jSONObject, c1760n));
        }
        this.akY = new ArrayList(this.awY.size());
    }

    @Override // java.lang.Runnable
    public void run() {
        this.startTimeMillis = SystemClock.elapsedRealtime();
        if (this.awX.optBoolean("is_testing", false) && !this.sdk.m9133CE().isEnabled() && awA.compareAndSet(false, true)) {
            AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.mediation.d.f$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    C1585f.this.m7726zJ();
                }
            });
        }
        if (this.awY.size() > 0) {
            C1820x c1820x = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10033f(this.tag, "Starting waterfall for " + this.awW.getLabel() + " ad unit " + this.awV + " with " + this.awY.size() + " ad(s)...");
            }
            this.sdk.m9106BO().m8932b(new a(0, this.awY));
            return;
        }
        C1820x c1820x2 = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10035h(this.tag, "No ads were returned from the server for " + this.awW.getLabel() + " ad unit " + this.awV);
        }
        AbstractC1812u.m9919a(this.awV, this.awW, this.awX, this.sdk);
        JSONObject jSONObject = JsonUtils.getJSONObject(this.awX, C7043g.f15803f, new JSONObject());
        long j2 = JsonUtils.getLong(jSONObject, "alfdcs", 0L);
        final MaxErrorImpl maxErrorImpl = new MaxErrorImpl(204, "MAX returned no eligible ads from any mediated networks for this app/device.");
        if (j2 > 0) {
            long millis = TimeUnit.SECONDS.toMillis(j2);
            Runnable runnable = new Runnable() { // from class: com.applovin.impl.mediation.d.f$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    C1585f.this.m7715a(maxErrorImpl);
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
        m7715a(maxErrorImpl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zJ */
    public /* synthetic */ void m7726zJ() {
        AbstractC1812u.m9920a("MAX SDK Not Initialized In Test Mode", "Test ads may not load. Please force close and restart the app if you experience issues.", this.sdk.m9134CF());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public void m7725h(AbstractC1561a abstractC1561a) {
        this.sdk.m9131CC().m10039l(abstractC1561a);
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.startTimeMillis;
        C1820x c1820x = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10034g(this.tag, "Waterfall loaded in " + elapsedRealtime + "ms from " + abstractC1561a.m7484yA() + " for " + this.awW.getLabel() + " ad unit " + this.awV);
        }
        abstractC1561a.setWaterfall(new MaxAdWaterfallInfoImpl(abstractC1561a, elapsedRealtime, this.akY));
        C1804m.m9713a((MaxAdListener) this.awZ, (MaxAd) abstractC1561a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public void m7715a(MaxError maxError) {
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
            int i2 = 0;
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
            this.logger.m10034g(this.tag, "Waterfall failed in " + elapsedRealtime + "ms for " + this.awW.getLabel() + " ad unit " + this.awV + " with error: " + maxError);
        }
        ((MaxErrorImpl) maxError).setWaterfall(new MaxAdWaterfallInfoImpl(null, JsonUtils.getString(this.awX, "waterfall_name", ""), JsonUtils.getString(this.awX, "waterfall_test_name", ""), elapsedRealtime, this.akY));
        C1804m.m9720a(this.awZ, this.awV, maxError);
    }

    /* renamed from: com.applovin.impl.mediation.d.f$a */
    private class a extends AbstractRunnableC1729d {
        private final AbstractC1561a aml;
        private final int axb;
        private final List<AbstractC1561a> axc;
        private final long startTimeMillis;

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: ch */
        public void m7733ch(String str) {
        }

        a(int i2, List<AbstractC1561a> list) {
            super(C1585f.this.tag, C1585f.this.sdk, C1585f.this.awV);
            this.startTimeMillis = SystemClock.elapsedRealtime();
            this.axb = i2;
            this.aml = list.get(i2);
            this.axc = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            C1820x c1820x = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10033f(this.tag, "Loading ad " + (this.axb + 1) + " of " + this.axc.size() + " from " + this.aml.m7484yA() + " for " + C1585f.this.awW.getLabel() + " ad unit " + C1585f.this.awV);
            }
            m7733ch("started to load ad");
            Context context = (Context) C1585f.this.axa.get();
            this.sdk.m9162Cy().loadThirdPartyMediatedAd(C1585f.this.awV, this.aml, context instanceof Activity ? (Activity) context : this.sdk.m9134CF(), new C1635a(C1585f.this.awZ) { // from class: com.applovin.impl.mediation.d.f.a.1
                @Override // com.applovin.impl.mediation.p096e.C1635a, com.applovin.mediation.MaxAdListener
                public void onAdLoaded(MaxAd maxAd) {
                    a.this.m7733ch("loaded ad");
                    long elapsedRealtime = SystemClock.elapsedRealtime() - a.this.startTimeMillis;
                    C1820x unused = a.this.logger;
                    if (C1820x.m10022Fn()) {
                        a.this.logger.m10033f(a.this.tag, "Ad loaded in " + elapsedRealtime + "ms for " + C1585f.this.awW.getLabel() + " ad unit " + C1585f.this.awV);
                    }
                    AbstractC1561a abstractC1561a = (AbstractC1561a) maxAd;
                    a.this.m7728a(abstractC1561a, MaxNetworkResponseInfo.AdLoadState.AD_LOADED, elapsedRealtime, null);
                    int i2 = a.this.axb;
                    while (true) {
                        i2++;
                        if (i2 >= a.this.axc.size()) {
                            C1585f.this.m7725h(abstractC1561a);
                            return;
                        } else {
                            a aVar = a.this;
                            aVar.m7728a((AbstractC1561a) aVar.axc.get(i2), MaxNetworkResponseInfo.AdLoadState.AD_LOAD_NOT_ATTEMPTED, -1L, null);
                        }
                    }
                }

                @Override // com.applovin.impl.mediation.p096e.C1635a, com.applovin.mediation.MaxAdListener
                public void onAdLoadFailed(String str, MaxError maxError) {
                    long elapsedRealtime = SystemClock.elapsedRealtime() - a.this.startTimeMillis;
                    C1820x unused = a.this.logger;
                    if (C1820x.m10022Fn()) {
                        a.this.logger.m10033f(a.this.tag, "Ad failed to load in " + elapsedRealtime + " ms for " + C1585f.this.awW.getLabel() + " ad unit " + C1585f.this.awV + " with error: " + maxError);
                    }
                    a.this.m7733ch("failed to load ad: " + maxError.getCode());
                    a aVar = a.this;
                    aVar.m7728a(aVar.aml, MaxNetworkResponseInfo.AdLoadState.FAILED_TO_LOAD, elapsedRealtime, maxError);
                    if (a.this.axb < a.this.axc.size() - 1) {
                        a.this.sdk.m9106BO().m8929a(C1585f.this.new a(a.this.axb + 1, a.this.axc), C1637c.m8116f(C1585f.this.awW));
                    } else {
                        C1585f.this.m7715a(new MaxErrorImpl(-5001, "MAX returned eligible ads from mediated networks, but all ads failed to load. Inspect getWaterfall() for more info."));
                    }
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m7728a(AbstractC1561a abstractC1561a, MaxNetworkResponseInfo.AdLoadState adLoadState, long j2, MaxError maxError) {
            C1585f.this.akY.add(new MaxNetworkResponseInfoImpl(adLoadState, new MaxMediatedNetworkInfoImpl(C1637c.m8113a(abstractC1561a.m7482vt(), this.sdk)), abstractC1561a.getCredentials(), abstractC1561a.isBidding(), j2, maxError));
        }
    }
}
