package com.applovin.impl.sdk;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.StrictMode;
import android.text.TextUtils;
import android.view.MotionEvent;
import com.amazon.aps.shared.util.APSSharedUtil;
import com.applovin.adview.AppLovinAdView;
import com.applovin.impl.adview.C1496b;
import com.applovin.impl.adview.activity.p074b.AbstractC1489a;
import com.applovin.impl.sdk.AppLovinAdServiceImpl;
import com.applovin.impl.sdk.C1703b;
import com.applovin.impl.sdk.array.ArrayService;
import com.applovin.impl.sdk.network.C1782h;
import com.applovin.impl.sdk.p101ad.AbstractC1694e;
import com.applovin.impl.sdk.p101ad.AppLovinAdImpl;
import com.applovin.impl.sdk.p101ad.C1692c;
import com.applovin.impl.sdk.p101ad.C1693d;
import com.applovin.impl.sdk.p101ad.C1695f;
import com.applovin.impl.sdk.p101ad.EnumC1691b;
import com.applovin.impl.sdk.p101ad.InterfaceC1696g;
import com.applovin.impl.sdk.p101ad.InterfaceC1698i;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.p104d.C1714a;
import com.applovin.impl.sdk.p105e.AbstractRunnableC1729d;
import com.applovin.impl.sdk.p105e.C1738m;
import com.applovin.impl.sdk.p105e.C1739n;
import com.applovin.impl.sdk.p105e.C1740o;
import com.applovin.impl.sdk.p105e.C1742q;
import com.applovin.impl.sdk.p105e.C1743r;
import com.applovin.impl.sdk.utils.AbstractC1812u;
import com.applovin.impl.sdk.utils.AppLovinSdkExtraParameterKey;
import com.applovin.impl.sdk.utils.C1800i;
import com.applovin.impl.sdk.utils.C1804m;
import com.applovin.impl.sdk.utils.C1810s;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinAdService;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdType;
import com.applovin.sdk.AppLovinSdkUtils;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class AppLovinAdServiceImpl implements C1703b.a, AppLovinAdService {
    private final Map<C1693d, C1671c> als;
    private final Object alt = new Object();
    private final Map<String, String> azs = new HashMap();
    private final AtomicReference<JSONObject> azt = new AtomicReference<>();
    private final C1820x logger;
    private final C1760n sdk;

    AppLovinAdServiceImpl(C1760n c1760n) {
        this.sdk = c1760n;
        this.logger = c1760n.m9105BN();
        HashMap hashMap = new HashMap(6);
        this.als = hashMap;
        hashMap.put(C1693d.m8525FU(), new C1671c());
        hashMap.put(C1693d.m8526FV(), new C1671c());
        hashMap.put(C1693d.m8527FW(), new C1671c());
        hashMap.put(C1693d.m8528FX(), new C1671c());
        hashMap.put(C1693d.m8529FY(), new C1671c());
        hashMap.put(C1693d.m8530FZ(), new C1671c());
    }

    @Override // com.applovin.sdk.AppLovinAdService
    public void loadNextAd(AppLovinAdSize appLovinAdSize, AppLovinAdLoadListener appLovinAdLoadListener) {
        m8384a(C1693d.m8533a(appLovinAdSize, AppLovinAdType.REGULAR), appLovinAdLoadListener);
    }

    @Override // com.applovin.sdk.AppLovinAdService
    public void loadNextAdForZoneId(String str, AppLovinAdLoadListener appLovinAdLoadListener) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("No zone id specified");
        }
        if (C1820x.m10022Fn()) {
            this.logger.m10033f("AppLovinAdService", "Loading next ad of zone {" + str + "}");
        }
        m8384a(C1693d.m8536cQ(str), appLovinAdLoadListener);
    }

    @Override // com.applovin.sdk.AppLovinAdService
    public String getBidToken() {
        String bidToken;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f("AppLovinAdService", "getBidToken()");
        }
        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
        if (this.sdk.m9112BV() != null) {
            bidToken = this.sdk.m9112BV().getBidToken();
        } else {
            bidToken = this.sdk.m9110BS().getBidToken();
        }
        StrictMode.setThreadPolicy(allowThreadDiskReads);
        if (StringUtils.isValidString(bidToken) && C1820x.m10022Fn()) {
            this.logger.m10033f("AppLovinAdService", "Successfully retrieved bid token");
        }
        return bidToken;
    }

    @Override // com.applovin.sdk.AppLovinAdService
    public void loadNextAdForAdToken(String str, AppLovinAdLoadListener appLovinAdLoadListener) {
        String trim = str != null ? str.trim() : null;
        if (TextUtils.isEmpty(trim)) {
            C1820x.m10024H("AppLovinAdService", "Empty ad token");
            m8382a(new AppLovinError(-8, "Empty ad token"), appLovinAdLoadListener);
            return;
        }
        C1692c c1692c = new C1692c(trim, this.sdk);
        AppLovinAdLoadListener c1669a = ((Boolean) this.sdk.m9165a(C1709b.aKE)).booleanValue() ? new C1669a(appLovinAdLoadListener) : appLovinAdLoadListener;
        if (c1692c.m8520FP() == C1692c.a.REGULAR) {
            if (C1820x.m10022Fn()) {
                this.logger.m10033f("AppLovinAdService", "Loading next ad for token: " + c1692c);
            }
            m8388a(new C1740o(c1692c, c1669a, this.sdk));
            return;
        }
        if (c1692c.m8520FP() == C1692c.a.AD_RESPONSE_JSON) {
            JSONObject m8522FR = c1692c.m8522FR();
            if (m8522FR != null) {
                C1800i.m9693j(m8522FR, this.sdk);
                C1800i.m9692i(m8522FR, this.sdk);
                C1800i.m9694k(m8522FR, this.sdk);
                C1753g.m8987o(this.sdk);
                if (JsonUtils.getJSONArray(m8522FR, CampaignUnit.JSON_KEY_ADS, new JSONArray()).length() > 0) {
                    if (C1820x.m10022Fn()) {
                        this.logger.m10033f("AppLovinAdService", "Rendering ad for token: " + c1692c);
                    }
                    m8388a(new C1743r(m8522FR, AbstractC1812u.m9969l(m8522FR, this.sdk), EnumC1691b.DECODED_AD_TOKEN_JSON, c1669a, this.sdk));
                    return;
                }
                if (C1820x.m10022Fn()) {
                    this.logger.m10036i("AppLovinAdService", "No ad returned from the server for token: " + c1692c);
                }
                m8382a(AppLovinError.NO_FILL, appLovinAdLoadListener);
                return;
            }
            String str2 = "Unable to retrieve ad response JSON from token: " + c1692c.m8523mQ();
            AppLovinError appLovinError = new AppLovinError(-8, str2);
            C1820x.m10024H("AppLovinAdService", str2);
            m8382a(appLovinError, appLovinAdLoadListener);
            return;
        }
        AppLovinError appLovinError2 = new AppLovinError(-8, "Invalid token type");
        C1820x.m10024H("AppLovinAdService", "Invalid token type");
        m8382a(appLovinError2, appLovinAdLoadListener);
    }

    @Override // com.applovin.sdk.AppLovinAdService
    public void loadNextAdForZoneIds(List<String> list, AppLovinAdLoadListener appLovinAdLoadListener) {
        List<String> removeTrimmedEmptyStrings = CollectionUtils.removeTrimmedEmptyStrings(list);
        if (removeTrimmedEmptyStrings == null || removeTrimmedEmptyStrings.isEmpty()) {
            C1820x.m10024H("AppLovinAdService", "No zones were provided");
            m8394b(new AppLovinError(-7, ""), appLovinAdLoadListener);
            return;
        }
        if (C1820x.m10022Fn()) {
            this.logger.m10033f("AppLovinAdService", "Loading next ad for zones: " + removeTrimmedEmptyStrings);
        }
        m8388a(new C1738m(removeTrimmedEmptyStrings, appLovinAdLoadListener, this.sdk));
    }

    public void loadNextIncentivizedAd(String str, AppLovinAdLoadListener appLovinAdLoadListener) {
        if (C1820x.m10022Fn()) {
            this.logger.m10033f("AppLovinAdService", "Loading next incentivized ad of zone {" + str + "}");
        }
        m8384a(C1693d.m8537cR(str), appLovinAdLoadListener);
    }

    public void loadNextAd(String str, AppLovinAdSize appLovinAdSize, AppLovinAdLoadListener appLovinAdLoadListener) {
        if (C1820x.m10022Fn()) {
            this.logger.m10033f("AppLovinAdService", "Loading next ad of zone {" + str + "} with size " + appLovinAdSize);
        }
        m8384a(C1693d.m8534a(appLovinAdSize, AppLovinAdType.REGULAR, str), appLovinAdLoadListener);
    }

    /* renamed from: a */
    private void m8384a(C1693d c1693d, AppLovinAdLoadListener appLovinAdLoadListener) {
        if (c1693d == null) {
            throw new IllegalArgumentException("No zone specified");
        }
        if (appLovinAdLoadListener == null) {
            throw new IllegalArgumentException("No callback specified");
        }
        this.sdk.m9105BN();
        if (C1820x.m10022Fn()) {
            this.sdk.m9105BN().m10033f("AppLovinAdService", "Loading next ad of zone {" + c1693d + "}...");
        }
        C1671c m8398g = m8398g(c1693d);
        synchronized (m8398g.azC) {
            m8398g.azF.add(appLovinAdLoadListener);
            if (!m8398g.azD) {
                m8398g.azD = true;
                m8383a(c1693d, new C1670b(c1693d, m8398g));
            } else if (C1820x.m10022Fn()) {
                this.logger.m10033f("AppLovinAdService", "Already waiting on an ad load...");
            }
        }
    }

    /* renamed from: a */
    private void m8388a(AbstractRunnableC1729d abstractRunnableC1729d) {
        if (!this.sdk.isEnabled()) {
            C1820x.m10021F("AppLovinSdk", "Attempted to load ad before SDK initialization. Please wait until after the SDK has initialized, e.g. AppLovinSdk.initializeSdk(Context, SdkInitializationListener).");
        }
        this.sdk.m9117Bl();
        this.sdk.m9106BO().m8929a(abstractRunnableC1729d, C1742q.b.MAIN);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m8389a(final AppLovinAd appLovinAd, final AppLovinAdLoadListener appLovinAdLoadListener) {
        AppLovinSdkUtils.runOnUiThread(true, new Runnable() { // from class: com.applovin.impl.sdk.AppLovinAdServiceImpl$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                AppLovinAdServiceImpl.this.m8390a(appLovinAdLoadListener, appLovinAd);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m8390a(AppLovinAdLoadListener appLovinAdLoadListener, AppLovinAd appLovinAd) {
        try {
            appLovinAdLoadListener.adReceived(appLovinAd);
        } catch (Throwable th) {
            C1820x.m10027e("AppLovinAdService", "Unable to notify listener about a newly loaded ad", th);
            this.sdk.m9156Cs().m9562d("AppLovinAdService", "notifyAdLoadedCallback", th);
        }
    }

    /* renamed from: a */
    private void m8382a(AppLovinError appLovinError, AppLovinAdLoadListener appLovinAdLoadListener) {
        if (appLovinAdLoadListener instanceof InterfaceC1698i) {
            ((InterfaceC1698i) appLovinAdLoadListener).failedToReceiveAdV2(appLovinError);
        } else {
            appLovinAdLoadListener.failedToReceiveAd(appLovinError.getCode());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m8394b(final AppLovinError appLovinError, final AppLovinAdLoadListener appLovinAdLoadListener) {
        AppLovinSdkUtils.runOnUiThread(true, new Runnable() { // from class: com.applovin.impl.sdk.AppLovinAdServiceImpl$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                AppLovinAdServiceImpl.this.m8395c(appLovinError, appLovinAdLoadListener);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public /* synthetic */ void m8395c(AppLovinError appLovinError, AppLovinAdLoadListener appLovinAdLoadListener) {
        try {
            m8382a(appLovinError, appLovinAdLoadListener);
        } catch (Throwable th) {
            C1820x.m10027e("AppLovinAdService", "Unable to notify listener about ad load failure", th);
            this.sdk.m9156Cs().m9562d("AppLovinAdService", "notifyAdLoadFailedCallback".concat(appLovinAdLoadListener instanceof InterfaceC1698i ? "V2" : ""), th);
        }
    }

    public AppLovinAd dequeueAd(C1693d c1693d) {
        AppLovinAdImpl m8741b = this.sdk.m9138Ca().m8741b(c1693d);
        if (C1820x.m10022Fn()) {
            this.logger.m10033f("AppLovinAdService", "Dequeued ad: " + m8741b + " for zone: " + c1693d + APSSharedUtil.TRUNCATE_SEPARATOR);
        }
        return m8741b;
    }

    public void addCustomQueryParams(Map<String, String> map) {
        synchronized (this.azs) {
            this.azs.putAll(map);
        }
    }

    public Map<String, String> getAndResetCustomQueryParams() {
        Map<String, String> map;
        synchronized (this.azs) {
            map = CollectionUtils.map(this.azs);
            this.azs.clear();
        }
        return map;
    }

    public void setCustomPostBody(JSONObject jSONObject) {
        this.azt.set(jSONObject);
    }

    public JSONObject getAndResetCustomPostBody() {
        return this.azt.getAndSet(null);
    }

    public void trackAndLaunchVideoClick(final AbstractC1694e abstractC1694e, final Uri uri, MotionEvent motionEvent, Bundle bundle, final AbstractC1489a abstractC1489a, final Context context) {
        if (abstractC1694e == null) {
            if (C1820x.m10022Fn()) {
                this.logger.m10036i("AppLovinAdService", "Unable to track video click. No ad specified");
                return;
            }
            return;
        }
        if (bundle != null && Boolean.parseBoolean(bundle.getString("skip_click_tracking"))) {
            if (C1820x.m10022Fn()) {
                this.logger.m10033f("AppLovinAdService", "Skipping tracking for VIDEO click on an ad...");
            }
        } else {
            if (C1820x.m10022Fn()) {
                this.logger.m10033f("AppLovinAdService", "Tracking VIDEO click on an ad...");
            }
            boolean z = bundle != null && Boolean.parseBoolean(bundle.getString("install_click"));
            maybeSubmitPersistentPostbacks(abstractC1694e.m8621a(motionEvent, z));
            if (this.sdk.m9113BW() != null) {
                this.sdk.m9113BW().m8488a(abstractC1694e.m8625d(motionEvent, true, z), motionEvent);
            }
        }
        if (abstractC1694e.isDirectDownloadEnabled()) {
            this.sdk.m9155Cr().startDirectInstallOrDownloadProcess(abstractC1694e, bundle, new ArrayService.DirectDownloadListener() { // from class: com.applovin.impl.sdk.AppLovinAdServiceImpl.1
                @Override // com.applovin.impl.sdk.array.ArrayService.DirectDownloadListener
                public void onAppDetailsDisplayed() {
                    AppLovinAdServiceImpl.this.sdk.m9142Ce().pauseForClick();
                }

                @Override // com.applovin.impl.sdk.array.ArrayService.DirectDownloadListener
                public void onAppDetailsDismissed() {
                    AppLovinAdServiceImpl.this.sdk.m9142Ce().resumeForClick();
                }

                @Override // com.applovin.impl.sdk.array.ArrayService.DirectDownloadListener
                public void onFailure() {
                    C1820x unused = AppLovinAdServiceImpl.this.logger;
                    if (C1820x.m10022Fn()) {
                        AppLovinAdServiceImpl.this.logger.m10033f("AppLovinAdService", "Could not execute Direct Install/Direct Download - falling back to normal click logic");
                    }
                    AppLovinAdServiceImpl.this.m8385a(abstractC1694e, uri, abstractC1489a, context);
                }
            });
        } else {
            m8385a(abstractC1694e, uri, abstractC1489a, context);
        }
    }

    public void trackAndLaunchClick(final AbstractC1694e abstractC1694e, final AppLovinAdView appLovinAdView, final C1496b c1496b, final Uri uri, MotionEvent motionEvent, boolean z, Bundle bundle) {
        if (abstractC1694e == null) {
            if (C1820x.m10022Fn()) {
                this.logger.m10036i("AppLovinAdService", "Unable to track ad view click. No ad specified");
                return;
            }
            return;
        }
        if (bundle != null && Boolean.parseBoolean(bundle.getString("skip_click_tracking"))) {
            if (C1820x.m10022Fn()) {
                this.logger.m10033f("AppLovinAdService", "Skipping tracking for click on an ad...");
            }
        } else {
            if (C1820x.m10022Fn()) {
                this.logger.m10033f("AppLovinAdService", "Tracking click on an ad...");
            }
            boolean z2 = bundle != null && Boolean.parseBoolean(bundle.getString("install_click"));
            maybeSubmitPersistentPostbacks(abstractC1694e.m8622a(motionEvent, z, z2));
            if (this.sdk.m9113BW() != null) {
                this.sdk.m9113BW().m8488a(abstractC1694e.m8625d(motionEvent, false, z2), motionEvent);
            }
        }
        if (appLovinAdView != null && uri != null) {
            if (abstractC1694e.isDirectDownloadEnabled()) {
                this.sdk.m9155Cr().startDirectInstallOrDownloadProcess(abstractC1694e, bundle, new ArrayService.DirectDownloadListener() { // from class: com.applovin.impl.sdk.AppLovinAdServiceImpl.2
                    @Override // com.applovin.impl.sdk.array.ArrayService.DirectDownloadListener
                    public void onAppDetailsDisplayed() {
                        AppLovinAdServiceImpl.this.sdk.m9142Ce().pauseForClick();
                        C1496b c1496b2 = c1496b;
                        if (c1496b2 != null) {
                            c1496b2.m6979qX();
                            C1804m.m9708a(c1496b.m6973qQ(), abstractC1694e, appLovinAdView);
                        }
                    }

                    @Override // com.applovin.impl.sdk.array.ArrayService.DirectDownloadListener
                    public void onAppDetailsDismissed() {
                        if (c1496b != null) {
                            AppLovinAdServiceImpl.this.sdk.m9142Ce().resumeForClick();
                            C1804m.m9753b(c1496b.m6973qQ(), abstractC1694e, appLovinAdView);
                        }
                    }

                    @Override // com.applovin.impl.sdk.array.ArrayService.DirectDownloadListener
                    public void onFailure() {
                        C1820x unused = AppLovinAdServiceImpl.this.logger;
                        if (C1820x.m10022Fn()) {
                            AppLovinAdServiceImpl.this.logger.m10033f("AppLovinAdService", "Could not execute Direct Install/Direct Download - falling back to normal click logic");
                        }
                        AppLovinAdServiceImpl.this.m8386a(abstractC1694e, appLovinAdView, c1496b, uri);
                    }
                });
                return;
            } else {
                m8386a(abstractC1694e, appLovinAdView, c1496b, uri);
                return;
            }
        }
        if (C1820x.m10022Fn()) {
            this.logger.m10036i("AppLovinAdService", "Unable to launch click - adView has been prematurely destroyed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m8385a(AbstractC1694e abstractC1694e, Uri uri, AbstractC1489a abstractC1489a, Context context) {
        if (m8396cx(uri.getScheme())) {
            m8376a(uri, abstractC1694e, (C1496b) null, abstractC1489a);
        } else if (C1810s.m9860s(uri)) {
            m8375a(uri, abstractC1694e, (AppLovinAdView) null, (C1496b) null, context, this.sdk);
        } else {
            C1810s.m9858a(uri, context, this.sdk);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m8386a(AbstractC1694e abstractC1694e, AppLovinAdView appLovinAdView, C1496b c1496b, Uri uri) {
        if (m8396cx(uri.getScheme())) {
            m8376a(uri, abstractC1694e, c1496b, (AbstractC1489a) null);
        } else if (C1810s.m9860s(uri)) {
            m8375a(uri, abstractC1694e, appLovinAdView, c1496b, appLovinAdView.getContext(), this.sdk);
        } else {
            m8374a(uri, abstractC1694e, appLovinAdView, c1496b);
        }
    }

    public void trackImpression(AbstractC1694e abstractC1694e) {
        if (abstractC1694e == null) {
            if (C1820x.m10022Fn()) {
                this.logger.m10036i("AppLovinAdService", "Unable to track impression click. No ad specified");
            }
        } else {
            if (C1820x.m10022Fn()) {
                this.logger.m10033f("AppLovinAdService", "Tracking impression on ad...");
            }
            maybeSubmitPersistentPostbacks(abstractC1694e.mo7126Hj());
            if (this.sdk.m9113BW() != null) {
                this.sdk.m9113BW().m8487I(abstractC1694e.getPrivacySandboxImpressionAttributionUrls());
            }
        }
    }

    public void trackVideoEnd(AbstractC1694e abstractC1694e, long j2, int i2, boolean z) {
        if (abstractC1694e == null) {
            if (C1820x.m10022Fn()) {
                this.logger.m10036i("AppLovinAdService", "Unable to track video end. No ad specified");
                return;
            }
            return;
        }
        if (C1820x.m10022Fn()) {
            this.logger.m10033f("AppLovinAdService", "Tracking video end on ad...");
        }
        List<C1714a> m8603Hg = abstractC1694e.m8603Hg();
        if (m8603Hg != null && !m8603Hg.isEmpty()) {
            String l2 = Long.toString(System.currentTimeMillis());
            for (C1714a c1714a : m8603Hg) {
                if (StringUtils.isValidString(c1714a.m8747JK())) {
                    String m8372a = m8372a(c1714a.m8747JK(), j2, i2, l2, z);
                    String m8372a2 = m8372a(c1714a.m8745Iv(), j2, i2, l2, z);
                    if (m8372a != null) {
                        m8387a(new C1714a(m8372a, m8372a2));
                    } else if (C1820x.m10022Fn()) {
                        this.logger.m10036i("AppLovinAdService", "Failed to parse url: " + c1714a.m8747JK());
                    }
                } else if (C1820x.m10022Fn()) {
                    this.logger.m10035h("AppLovinAdService", "Requested a postback dispatch for an empty video end URL; nothing to do...");
                }
            }
            return;
        }
        if (C1820x.m10022Fn()) {
            this.logger.m10035h("AppLovinAdService", "Unable to submit persistent postback for AD #" + abstractC1694e.getAdIdNumber() + ". Missing video end tracking URL.");
        }
    }

    /* renamed from: a */
    private String m8372a(String str, long j2, int i2, String str2, boolean z) {
        try {
            if (!StringUtils.isValidString(str)) {
                return null;
            }
            if (i2 < 0 || i2 > 100) {
                i2 = 0;
            }
            return Uri.parse(str).buildUpon().appendQueryParameter("et_s", Long.toString(j2)).appendQueryParameter("pv", Integer.toString(i2)).appendQueryParameter("vid_ts", str2).appendQueryParameter("uvs", Boolean.toString(z)).build().toString();
        } catch (Throwable th) {
            if (C1820x.m10022Fn()) {
                this.logger.m10032c("AppLovinAdService", "Unknown error parsing the video end url: " + str, th);
            }
            this.sdk.m9156Cs().m9562d("AppLovinAdService", "buildVideoEndUrl", th);
            return null;
        }
    }

    /* renamed from: a */
    private void m8374a(Uri uri, AbstractC1694e abstractC1694e, AppLovinAdView appLovinAdView, C1496b c1496b) {
        if (C1810s.m9858a(uri, appLovinAdView.getContext(), this.sdk)) {
            C1804m.m9775c(c1496b.m6973qQ(), abstractC1694e, appLovinAdView);
        }
        c1496b.m6979qX();
    }

    /* renamed from: cx */
    private boolean m8396cx(String str) {
        String str2 = this.sdk.getSettings().getExtraParameters().get(AppLovinSdkExtraParameterKey.FORWARDING_CLICK_SCHEME);
        return StringUtils.isValidString(str2) && StringUtils.isValidString(str) && str.equalsIgnoreCase(str2);
    }

    /* renamed from: a */
    private void m8376a(Uri uri, AbstractC1694e abstractC1694e, C1496b c1496b, final AbstractC1489a abstractC1489a) {
        if (C1820x.m10022Fn()) {
            this.logger.m10033f("AppLovinAdService", "Forwarding click " + uri);
        }
        abstractC1694e.setMaxAdValue("forwarding_clicked_url", uri.toString());
        String str = this.sdk.getSettings().getExtraParameters().get(AppLovinSdkExtraParameterKey.CLOSE_AD_ON_FORWARDING_CLICK_SCHEME);
        if (StringUtils.isValidString(str) && Boolean.parseBoolean(str)) {
            if (abstractC1489a != null) {
                AppLovinSdkUtils.runOnUiThread(true, new Runnable() { // from class: com.applovin.impl.sdk.AppLovinAdServiceImpl$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        AppLovinAdServiceImpl.this.m8397f(abstractC1489a);
                    }
                });
            } else {
                if (c1496b == null || AbstractC1812u.m9953c(abstractC1694e.getSize())) {
                    return;
                }
                if (C1820x.m10022Fn()) {
                    this.logger.m10033f("AppLovinAdService", "Closing ad after forwarding click");
                }
                c1496b.m6976qU();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public /* synthetic */ void m8397f(AbstractC1489a abstractC1489a) {
        if (abstractC1489a != null) {
            if (C1820x.m10022Fn()) {
                this.logger.m10033f("AppLovinAdService", "Dismissing ad after forwarding click");
            }
            abstractC1489a.dismiss();
        }
    }

    /* renamed from: a */
    private void m8375a(Uri uri, AbstractC1694e abstractC1694e, AppLovinAdView appLovinAdView, C1496b c1496b, Context context, C1760n c1760n) {
        if (uri != null && StringUtils.isValidString(uri.getQuery())) {
            Uri m8370a = m8370a(uri, "primaryUrl");
            List<Uri> m8393b = m8393b(uri, "primaryTrackingUrl");
            Uri m8370a2 = m8370a(uri, "fallbackUrl");
            List<Uri> m8393b2 = m8393b(uri, "fallbackTrackingUrl");
            if (m8370a == null && m8370a2 == null) {
                c1760n.m9105BN();
                if (C1820x.m10022Fn()) {
                    c1760n.m9105BN().m10036i("AppLovinAdService", "Failed to parse both primary and backup URLs for Deep Link+ command");
                    return;
                }
                return;
            }
            if (!m8391a(m8370a, "primary", m8393b, abstractC1694e, appLovinAdView, c1496b, context, c1760n)) {
                m8391a(m8370a2, "backup", m8393b2, abstractC1694e, appLovinAdView, c1496b, context, c1760n);
            }
            if (c1496b != null) {
                c1496b.m6979qX();
                return;
            }
            return;
        }
        c1760n.m9105BN();
        if (C1820x.m10022Fn()) {
            c1760n.m9105BN().m10036i("AppLovinAdService", "Failed to execute Deep Link+ command - no query parameters found");
        }
    }

    /* renamed from: a */
    private boolean m8391a(Uri uri, String str, List<Uri> list, AbstractC1694e abstractC1694e, AppLovinAdView appLovinAdView, C1496b c1496b, Context context, C1760n c1760n) {
        c1760n.m9105BN();
        if (C1820x.m10022Fn()) {
            c1760n.m9105BN().m10033f("AppLovinAdService", "Opening " + str + " URL: " + uri);
        }
        boolean m9858a = C1810s.m9858a(uri, context, c1760n);
        if (m9858a) {
            c1760n.m9105BN();
            if (C1820x.m10022Fn()) {
                c1760n.m9105BN().m10033f("AppLovinAdService", "URL opened successfully, dispatching tracking URLs: " + list);
            }
            Iterator<Uri> it = list.iterator();
            while (it.hasNext()) {
                c1760n.m9157Ct().dispatchPostbackAsync(it.next().toString(), null);
            }
            if (c1496b != null) {
                C1804m.m9775c(c1496b.m6973qQ(), abstractC1694e, appLovinAdView);
            }
        } else {
            c1760n.m9105BN();
            if (C1820x.m10022Fn()) {
                c1760n.m9105BN().m10036i("AppLovinAdService", "URL failed to open");
            }
        }
        return m9858a;
    }

    /* renamed from: a */
    private Uri m8370a(Uri uri, String str) {
        try {
            return Uri.parse(uri.getQueryParameter(str));
        } catch (Throwable th) {
            this.sdk.m9105BN();
            if (C1820x.m10022Fn()) {
                this.sdk.m9105BN().m10035h("AppLovinAdService", "Unable to parse query parameter into Uri: " + str);
            }
            this.sdk.m9156Cs().m9562d("AppLovinAdService", "buildDeepLinkPlusUrl", th);
            return null;
        }
    }

    /* renamed from: b */
    private List<Uri> m8393b(Uri uri, String str) {
        List<String> queryParameters = uri.getQueryParameters(str);
        ArrayList arrayList = new ArrayList(queryParameters.size());
        Iterator<String> it = queryParameters.iterator();
        while (it.hasNext()) {
            try {
                arrayList.add(Uri.parse(it.next()));
            } catch (Throwable th) {
                this.sdk.m9105BN();
                if (C1820x.m10022Fn()) {
                    this.sdk.m9105BN().m10035h("AppLovinAdService", "Unable to parse query parameter into Uri: " + str);
                }
                this.sdk.m9156Cs().m9562d("AppLovinAdService", "buildDeepLinkPlusUrlList", th);
            }
        }
        return arrayList;
    }

    public void trackFullScreenAdClosed(AbstractC1694e abstractC1694e, long j2, List<Long> list, long j3, boolean z, int i2) {
        if (abstractC1694e == null) {
            if (C1820x.m10022Fn()) {
                this.logger.m10036i("AppLovinAdService", "Unable to track ad closed. No ad specified.");
                return;
            }
            return;
        }
        if (C1820x.m10022Fn()) {
            this.logger.m10033f("AppLovinAdService", "Tracking ad closed...");
        }
        List<C1714a> m8604Hh = abstractC1694e.m8604Hh();
        if (m8604Hh != null && !m8604Hh.isEmpty()) {
            for (C1714a c1714a : m8604Hh) {
                String m8373a = m8373a(c1714a.m8747JK(), j2, j3, list, z, i2);
                String m8373a2 = m8373a(c1714a.m8745Iv(), j2, j3, list, z, i2);
                if (StringUtils.isValidString(m8373a)) {
                    m8387a(new C1714a(m8373a, m8373a2));
                } else if (C1820x.m10022Fn()) {
                    this.logger.m10036i("AppLovinAdService", "Failed to parse url: " + c1714a.m8747JK());
                }
            }
            return;
        }
        if (C1820x.m10022Fn()) {
            this.logger.m10035h("AppLovinAdService", "Unable to track ad closed for AD #" + abstractC1694e.getAdIdNumber() + ". Missing ad close tracking URL." + abstractC1694e.getAdIdNumber());
        }
    }

    /* renamed from: a */
    private String m8373a(String str, long j2, long j3, List<Long> list, boolean z, int i2) {
        if (!StringUtils.isValidString(str)) {
            return null;
        }
        Uri.Builder appendQueryParameter = Uri.parse(str).buildUpon().appendQueryParameter("et_ms", Long.toString(j2)).appendQueryParameter("vs_ms", Long.toString(j3));
        if (list != null && list.size() > 0) {
            appendQueryParameter.appendQueryParameter("ec_ms", list.toString());
        }
        if (i2 != C1755i.aAb) {
            appendQueryParameter.appendQueryParameter("musw_ch", Boolean.toString(z));
            appendQueryParameter.appendQueryParameter("musw_st", Boolean.toString(C1755i.m8991gx(i2)));
        }
        return appendQueryParameter.build().toString();
    }

    public void trackAppKilled(AbstractC1694e abstractC1694e) {
        if (abstractC1694e == null) {
            if (C1820x.m10022Fn()) {
                this.logger.m10036i("AppLovinAdService", "Unable to track app killed. No ad specified");
                return;
            }
            return;
        }
        if (C1820x.m10022Fn()) {
            this.logger.m10033f("AppLovinAdService", "Tracking app killed during ad...");
        }
        List<C1714a> m8605Hi = abstractC1694e.m8605Hi();
        if (m8605Hi != null && !m8605Hi.isEmpty()) {
            for (C1714a c1714a : m8605Hi) {
                m8387a(new C1714a(c1714a.m8747JK(), c1714a.m8745Iv()));
            }
            return;
        }
        if (C1820x.m10022Fn()) {
            this.logger.m10035h("AppLovinAdService", "Unable to track app killed during AD #" + abstractC1694e.getAdIdNumber() + ". Missing app killed tracking URL.");
        }
    }

    public void maybeSubmitPersistentPostbacks(List<C1714a> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<C1714a> it = list.iterator();
        while (it.hasNext()) {
            m8387a(it.next());
        }
    }

    /* renamed from: a */
    private void m8387a(C1714a c1714a) {
        if (StringUtils.isValidString(c1714a.m8747JK())) {
            this.sdk.m9158Cu().m9333a(C1782h.m9338ID().m9375dd(c1714a.m8747JK()).m9376de(StringUtils.isValidString(c1714a.m8745Iv()) ? c1714a.m8745Iv() : null).m9378o(c1714a.m8744HS()).m9368aV(false).m9371aY(c1714a.m8746Ix()).m9367IF());
        } else if (C1820x.m10022Fn()) {
            this.logger.m10035h("AppLovinAdService", "Requested a postback dispatch for a null URL; nothing to do...");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m8383a(C1693d c1693d, C1670b c1670b) {
        AppLovinAdImpl m8739a = this.sdk.m9138Ca().m8739a(c1693d);
        if (m8739a != null && !m8739a.isExpired()) {
            if (C1820x.m10022Fn()) {
                this.logger.m10033f("AppLovinAdService", "Using pre-loaded ad: " + m8739a + " for " + c1693d);
            }
            c1670b.adReceived(m8739a);
            return;
        }
        m8388a(new C1739n(c1693d, c1670b, this.sdk));
    }

    /* renamed from: g */
    private C1671c m8398g(C1693d c1693d) {
        C1671c c1671c;
        synchronized (this.alt) {
            c1671c = this.als.get(c1693d);
            if (c1671c == null) {
                c1671c = new C1671c();
                this.als.put(c1693d, c1671c);
            }
        }
        return c1671c;
    }

    @Override // com.applovin.impl.sdk.C1703b.a
    public void onAdExpired(InterfaceC1696g interfaceC1696g) {
        AppLovinAdImpl appLovinAdImpl = (AppLovinAdImpl) interfaceC1696g;
        C1693d adZone = appLovinAdImpl.getAdZone();
        if (C1820x.m10022Fn()) {
            this.logger.m10035h("AppLovinAdService", "Ad expired for zone: " + adZone);
        }
        this.sdk.m9138Ca().m8742b(appLovinAdImpl);
        if (this.sdk.m9121Br() || !((Boolean) this.sdk.m9165a(C1709b.aMe)).booleanValue()) {
            return;
        }
        C1671c m8398g = m8398g(adZone);
        synchronized (m8398g.azC) {
            if (!m8398g.azD) {
                this.sdk.m9105BN();
                if (C1820x.m10022Fn()) {
                    this.sdk.m9105BN().m10033f("AppLovinAdService", "Reloading ad after expiration for zone {" + adZone + "}...");
                }
                m8398g.azD = true;
                m8398g.azE = true;
                m8383a(adZone, new C1670b(adZone, m8398g));
            } else if (C1820x.m10022Fn()) {
                this.logger.m10033f("AppLovinAdService", "Cancelled expired ad reload. Already waiting on an ad load...");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.applovin.impl.sdk.AppLovinAdServiceImpl$b */
    class C1670b implements InterfaceC1698i {
        private final int alS;
        private final C1693d azA;
        private final C1671c azB;

        private C1670b(C1693d c1693d, C1671c c1671c) {
            this.azA = c1693d;
            this.azB = c1671c;
            if (!Boolean.parseBoolean(AppLovinAdServiceImpl.this.sdk.getSettings().getExtraParameters().get(AppLovinSdkExtraParameterKey.DISABLE_AUTO_RETRIES))) {
                this.alS = ((Integer) AppLovinAdServiceImpl.this.sdk.m9165a(C1709b.aKJ)).intValue();
            } else {
                this.alS = -1;
            }
        }

        @Override // com.applovin.sdk.AppLovinAdLoadListener
        public void adReceived(AppLovinAd appLovinAd) {
            if (!(appLovinAd instanceof C1695f)) {
                AppLovinAdImpl appLovinAdImpl = (AppLovinAdImpl) appLovinAd;
                AppLovinAdServiceImpl.this.sdk.m9138Ca().m8740a(appLovinAdImpl);
                if (appLovinAdImpl.canExpire()) {
                    AppLovinAdServiceImpl.this.sdk.m9139Cb().m8659a(appLovinAdImpl, AppLovinAdServiceImpl.this);
                }
                appLovinAd = new C1695f(appLovinAdImpl.getAdZone(), AppLovinAdServiceImpl.this.sdk);
            }
            Collection emptySet = Collections.emptySet();
            synchronized (this.azB.azC) {
                if (!this.azB.azE) {
                    emptySet = new HashSet(this.azB.azF);
                    this.azB.azF.clear();
                }
                this.azB.alU = 0;
                this.azB.azD = false;
                this.azB.azE = false;
            }
            Iterator it = emptySet.iterator();
            while (it.hasNext()) {
                AppLovinAdServiceImpl.this.m8389a(appLovinAd, (AppLovinAdLoadListener) it.next());
            }
        }

        @Override // com.applovin.sdk.AppLovinAdLoadListener
        public void failedToReceiveAd(int i2) {
            failedToReceiveAdV2(new AppLovinError(i2, ""));
        }

        @Override // com.applovin.impl.sdk.p101ad.InterfaceC1698i
        public void failedToReceiveAdV2(AppLovinError appLovinError) {
            Collections.emptySet();
            synchronized (this.azB.azC) {
                AppLovinAdSize size = this.azA.getSize();
                if (m8400b(size) && this.azB.alU < this.alS) {
                    this.azB.alU++;
                    int pow = (int) Math.pow(2.0d, this.azB.alU);
                    C1820x unused = AppLovinAdServiceImpl.this.logger;
                    if (C1820x.m10022Fn()) {
                        AppLovinAdServiceImpl.this.logger.m10033f("AppLovinAdService", "Failed to load ad of zone {" + this.azA.m8539mQ() + "} with size " + size + ". Current retry attempt: " + this.azB.alU + " of " + this.alS + ". Retrying again in " + pow + " seconds...");
                    }
                    AppLovinSdkUtils.runOnUiThreadDelayed(new Runnable() { // from class: com.applovin.impl.sdk.AppLovinAdServiceImpl$b$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            AppLovinAdServiceImpl.C1670b.this.m8399AS();
                        }
                    }, TimeUnit.SECONDS.toMillis(pow));
                } else {
                    HashSet hashSet = new HashSet(this.azB.azF);
                    this.azB.azF.clear();
                    this.azB.alU = 0;
                    this.azB.azD = false;
                    this.azB.azE = false;
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        AppLovinAdServiceImpl.this.m8394b(appLovinError, (AppLovinAdLoadListener) it.next());
                    }
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: AS */
        public /* synthetic */ void m8399AS() {
            AppLovinAdServiceImpl.this.m8383a(this.azA, this);
        }

        /* renamed from: b */
        private boolean m8400b(AppLovinAdSize appLovinAdSize) {
            return appLovinAdSize == null ? ((Boolean) AppLovinAdServiceImpl.this.sdk.m9165a(C1709b.aKL)).booleanValue() : AppLovinAdServiceImpl.this.sdk.m9178b(C1709b.aKK).contains(appLovinAdSize.getLabel());
        }
    }

    /* renamed from: com.applovin.impl.sdk.AppLovinAdServiceImpl$a */
    private class C1669a implements InterfaceC1698i {
        private AppLovinAdLoadListener avU;

        public C1669a(AppLovinAdLoadListener appLovinAdLoadListener) {
            this.avU = appLovinAdLoadListener;
        }

        @Override // com.applovin.sdk.AppLovinAdLoadListener
        public void adReceived(AppLovinAd appLovinAd) {
            if (!(appLovinAd instanceof C1695f)) {
                AppLovinAdImpl appLovinAdImpl = (AppLovinAdImpl) appLovinAd;
                AppLovinAdServiceImpl.this.sdk.m9138Ca().m8740a(appLovinAdImpl);
                if (appLovinAdImpl.canExpire()) {
                    AppLovinAdServiceImpl.this.sdk.m9139Cb().m8659a(appLovinAdImpl, AppLovinAdServiceImpl.this);
                }
                appLovinAd = new C1695f(appLovinAdImpl.getAdZone(), AppLovinAdServiceImpl.this.sdk);
            }
            AppLovinAdLoadListener appLovinAdLoadListener = this.avU;
            if (appLovinAdLoadListener == null) {
                if (((Boolean) AppLovinAdServiceImpl.this.sdk.m9165a(C1709b.aKF)).booleanValue()) {
                    throw new IllegalStateException("Unable to notify listener about ad load");
                }
            } else {
                appLovinAdLoadListener.adReceived(appLovinAd);
            }
        }

        @Override // com.applovin.sdk.AppLovinAdLoadListener
        public void failedToReceiveAd(int i2) {
            failedToReceiveAdV2(new AppLovinError(i2, ""));
        }

        @Override // com.applovin.impl.sdk.p101ad.InterfaceC1698i
        public void failedToReceiveAdV2(AppLovinError appLovinError) {
            AppLovinAdServiceImpl.this.m8394b(appLovinError, this.avU);
            this.avU = null;
        }
    }

    /* renamed from: com.applovin.impl.sdk.AppLovinAdServiceImpl$c */
    private static class C1671c {
        int alU;
        final Object azC;
        boolean azD;
        boolean azE;
        final Collection<AppLovinAdLoadListener> azF;

        private C1671c() {
            this.azC = new Object();
            this.azF = new HashSet();
        }

        public String toString() {
            return "AdLoadState{, isWaitingForAd=" + this.azD + ", isReloadingExpiredAd=" + this.azE + ", pendingAdListeners=" + this.azF + AbstractJsonLexerKt.END_OBJ;
        }
    }

    public String toString() {
        return "AppLovinAdService{adLoadStates=" + this.als + AbstractJsonLexerKt.END_OBJ;
    }
}
