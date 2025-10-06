package com.applovin.impl.mediation.d;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import com.applovin.impl.mediation.MaxAdWaterfallInfoImpl;
import com.applovin.impl.mediation.MaxErrorImpl;
import com.applovin.impl.mediation.MaxMediatedNetworkInfoImpl;
import com.applovin.impl.mediation.MaxNetworkResponseInfoImpl;
import com.applovin.impl.mediation.ads.a;
import com.applovin.impl.sdk.n;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.m;
import com.applovin.impl.sdk.utils.u;
import com.applovin.impl.sdk.x;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.MaxNetworkResponseInfo;
import com.applovin.sdk.AppLovinSdkUtils;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class f extends com.applovin.impl.sdk.e.d {
    private static final AtomicBoolean awA = new AtomicBoolean();
    private final List<MaxNetworkResponseInfo> akY;
    private final String awV;
    private final MaxAdFormat awW;
    private final JSONObject awX;
    private final List<com.applovin.impl.mediation.b.a> awY;
    private final a.InterfaceC0062a awZ;
    private final WeakReference<Context> axa;
    private long startTimeMillis;

    f(String str, MaxAdFormat maxAdFormat, Map<String, Object> map, JSONObject jSONObject, Context context, n nVar, a.InterfaceC0062a interfaceC0062a) {
        super("TaskProcessMediationWaterfall", nVar, str);
        this.awV = str;
        this.awW = maxAdFormat;
        this.awX = jSONObject;
        this.awZ = interfaceC0062a;
        this.axa = new WeakReference<>(context);
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, CampaignUnit.JSON_KEY_ADS, new JSONArray());
        this.awY = new ArrayList(jSONArray.length());
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            this.awY.add(com.applovin.impl.mediation.b.a.a(i2, map, JsonUtils.getJSONObject(jSONArray, i2, (JSONObject) null), jSONObject, nVar));
        }
        this.akY = new ArrayList(this.awY.size());
    }

    @Override // java.lang.Runnable
    public void run() {
        this.startTimeMillis = SystemClock.elapsedRealtime();
        if (this.awX.optBoolean("is_testing", false) && !this.sdk.CE().isEnabled() && awA.compareAndSet(false, true)) {
            AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.mediation.d.f$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    f.this.zJ();
                }
            });
        }
        if (this.awY.size() > 0) {
            x xVar = this.logger;
            if (x.Fn()) {
                this.logger.f(this.tag, "Starting waterfall for " + this.awW.getLabel() + " ad unit " + this.awV + " with " + this.awY.size() + " ad(s)...");
            }
            this.sdk.BO().b(new a(0, this.awY));
            return;
        }
        x xVar2 = this.logger;
        if (x.Fn()) {
            this.logger.h(this.tag, "No ads were returned from the server for " + this.awW.getLabel() + " ad unit " + this.awV);
        }
        u.a(this.awV, this.awW, this.awX, this.sdk);
        JSONObject jSONObject = JsonUtils.getJSONObject(this.awX, com.ironsource.mediationsdk.g.f9773f, new JSONObject());
        long j2 = JsonUtils.getLong(jSONObject, "alfdcs", 0L);
        final MaxErrorImpl maxErrorImpl = new MaxErrorImpl(204, "MAX returned no eligible ads from any mediated networks for this app/device.");
        if (j2 > 0) {
            long millis = TimeUnit.SECONDS.toMillis(j2);
            Runnable runnable = new Runnable() { // from class: com.applovin.impl.mediation.d.f$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    f.this.a(maxErrorImpl);
                }
            };
            if (JsonUtils.getBoolean(jSONObject, "alfdcs_iba", false).booleanValue()) {
                com.applovin.impl.sdk.utils.f.a(millis, this.sdk, runnable);
                return;
            } else {
                AppLovinSdkUtils.runOnUiThreadDelayed(runnable, millis);
                return;
            }
        }
        a(maxErrorImpl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void zJ() {
        u.a("MAX SDK Not Initialized In Test Mode", "Test ads may not load. Please force close and restart the app if you experience issues.", this.sdk.CF());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(com.applovin.impl.mediation.b.a aVar) {
        this.sdk.CC().l(aVar);
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.startTimeMillis;
        x xVar = this.logger;
        if (x.Fn()) {
            this.logger.g(this.tag, "Waterfall loaded in " + elapsedRealtime + "ms from " + aVar.yA() + " for " + this.awW.getLabel() + " ad unit " + this.awV);
        }
        aVar.setWaterfall(new MaxAdWaterfallInfoImpl(aVar, elapsedRealtime, this.akY));
        m.a((MaxAdListener) this.awZ, (MaxAd) aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public void a(MaxError maxError) {
        if (maxError.getCode() == 204) {
            this.sdk.BR().a(com.applovin.impl.sdk.d.f.aTj);
        } else if (maxError.getCode() == -5001) {
            this.sdk.BR().a(com.applovin.impl.sdk.d.f.aTk);
        } else {
            this.sdk.BR().a(com.applovin.impl.sdk.d.f.aTl);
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
        x xVar = this.logger;
        if (x.Fn()) {
            this.logger.g(this.tag, "Waterfall failed in " + elapsedRealtime + "ms for " + this.awW.getLabel() + " ad unit " + this.awV + " with error: " + maxError);
        }
        ((MaxErrorImpl) maxError).setWaterfall(new MaxAdWaterfallInfoImpl(null, JsonUtils.getString(this.awX, "waterfall_name", ""), JsonUtils.getString(this.awX, "waterfall_test_name", ""), elapsedRealtime, this.akY));
        m.a(this.awZ, this.awV, maxError);
    }

    private class a extends com.applovin.impl.sdk.e.d {
        private final com.applovin.impl.mediation.b.a aml;
        private final int axb;
        private final List<com.applovin.impl.mediation.b.a> axc;
        private final long startTimeMillis;

        /* JADX INFO: Access modifiers changed from: private */
        public void ch(String str) {
        }

        a(int i2, List<com.applovin.impl.mediation.b.a> list) {
            super(f.this.tag, f.this.sdk, f.this.awV);
            this.startTimeMillis = SystemClock.elapsedRealtime();
            this.axb = i2;
            this.aml = list.get(i2);
            this.axc = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            x xVar = this.logger;
            if (x.Fn()) {
                this.logger.f(this.tag, "Loading ad " + (this.axb + 1) + " of " + this.axc.size() + " from " + this.aml.yA() + " for " + f.this.awW.getLabel() + " ad unit " + f.this.awV);
            }
            ch("started to load ad");
            Context context = (Context) f.this.axa.get();
            this.sdk.Cy().loadThirdPartyMediatedAd(f.this.awV, this.aml, context instanceof Activity ? (Activity) context : this.sdk.CF(), new com.applovin.impl.mediation.e.a(f.this.awZ) { // from class: com.applovin.impl.mediation.d.f.a.1
                @Override // com.applovin.impl.mediation.e.a, com.applovin.mediation.MaxAdListener
                public void onAdLoaded(MaxAd maxAd) {
                    a.this.ch("loaded ad");
                    long elapsedRealtime = SystemClock.elapsedRealtime() - a.this.startTimeMillis;
                    x unused = a.this.logger;
                    if (x.Fn()) {
                        a.this.logger.f(a.this.tag, "Ad loaded in " + elapsedRealtime + "ms for " + f.this.awW.getLabel() + " ad unit " + f.this.awV);
                    }
                    com.applovin.impl.mediation.b.a aVar = (com.applovin.impl.mediation.b.a) maxAd;
                    a.this.a(aVar, MaxNetworkResponseInfo.AdLoadState.AD_LOADED, elapsedRealtime, null);
                    int i2 = a.this.axb;
                    while (true) {
                        i2++;
                        if (i2 >= a.this.axc.size()) {
                            f.this.h(aVar);
                            return;
                        } else {
                            a aVar2 = a.this;
                            aVar2.a((com.applovin.impl.mediation.b.a) aVar2.axc.get(i2), MaxNetworkResponseInfo.AdLoadState.AD_LOAD_NOT_ATTEMPTED, -1L, null);
                        }
                    }
                }

                @Override // com.applovin.impl.mediation.e.a, com.applovin.mediation.MaxAdListener
                public void onAdLoadFailed(String str, MaxError maxError) {
                    long elapsedRealtime = SystemClock.elapsedRealtime() - a.this.startTimeMillis;
                    x unused = a.this.logger;
                    if (x.Fn()) {
                        a.this.logger.f(a.this.tag, "Ad failed to load in " + elapsedRealtime + " ms for " + f.this.awW.getLabel() + " ad unit " + f.this.awV + " with error: " + maxError);
                    }
                    a.this.ch("failed to load ad: " + maxError.getCode());
                    a aVar = a.this;
                    aVar.a(aVar.aml, MaxNetworkResponseInfo.AdLoadState.FAILED_TO_LOAD, elapsedRealtime, maxError);
                    if (a.this.axb < a.this.axc.size() - 1) {
                        a.this.sdk.BO().a(f.this.new a(a.this.axb + 1, a.this.axc), com.applovin.impl.mediation.e.c.f(f.this.awW));
                    } else {
                        f.this.a(new MaxErrorImpl(-5001, "MAX returned eligible ads from mediated networks, but all ads failed to load. Inspect getWaterfall() for more info."));
                    }
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(com.applovin.impl.mediation.b.a aVar, MaxNetworkResponseInfo.AdLoadState adLoadState, long j2, MaxError maxError) {
            f.this.akY.add(new MaxNetworkResponseInfoImpl(adLoadState, new MaxMediatedNetworkInfoImpl(com.applovin.impl.mediation.e.c.a(aVar.vt(), this.sdk)), aVar.getCredentials(), aVar.isBidding(), j2, maxError));
        }
    }
}
