package com.applovin.impl.sdk.nativeAd;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.URLUtil;
import androidx.core.app.NotificationCompat;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.amazon.aps.shared.util.APSSharedUtil;
import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.e.q;
import com.applovin.impl.sdk.e.t;
import com.applovin.impl.sdk.n;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdImpl;
import com.applovin.impl.sdk.nativeAd.a;
import com.applovin.impl.sdk.network.i;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.u;
import com.applovin.impl.sdk.x;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinSdkUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class e extends com.applovin.impl.sdk.e.d implements a.InterfaceC0082a, AppLovinAdLoadListener {
    private final JSONObject adObject;
    private String advertiser;
    private final AppLovinNativeAdLoadListener awg;
    private String body;
    private String callToAction;
    private Uri clickDestinationBackupUri;
    private Uri clickDestinationUri;
    private final List<String> clickTrackingUrls;
    private final JSONObject fullResponse;
    private Uri iconUri;
    private final List<i> impressionRequests;
    private final List<String> jsTrackers;
    private Uri mainImageUri;
    private Uri privacyDestinationUri;
    private Uri privacyIconUri;
    private Double starRating;
    private String title;
    private com.applovin.impl.b.a vastAd;
    private final List<i> viewableMRC100Requests;
    private final List<i> viewableMRC50Requests;
    private final List<i> viewableVideo50Requests;

    public e(JSONObject jSONObject, JSONObject jSONObject2, AppLovinNativeAdLoadListener appLovinNativeAdLoadListener, n nVar) {
        super("TaskRenderNativeAd", nVar);
        this.title = "";
        this.advertiser = "";
        this.body = "";
        this.starRating = null;
        this.callToAction = "";
        this.iconUri = null;
        this.mainImageUri = null;
        this.privacyIconUri = null;
        this.privacyDestinationUri = null;
        this.clickDestinationUri = null;
        this.clickDestinationBackupUri = null;
        this.clickTrackingUrls = new ArrayList();
        this.jsTrackers = new ArrayList();
        this.impressionRequests = new ArrayList();
        this.viewableMRC50Requests = new ArrayList();
        this.viewableMRC100Requests = new ArrayList();
        this.viewableVideo50Requests = new ArrayList();
        this.adObject = jSONObject;
        this.fullResponse = jSONObject2;
        this.awg = appLovinNativeAdLoadListener;
    }

    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.String, org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.String, org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r2v81 */
    /* JADX WARN: Type inference failed for: r2v9 */
    @Override // java.lang.Runnable
    public void run() {
        ?? r2 = 0;
        String string = JsonUtils.getString(this.adObject, "privacy_icon_url", null);
        if (URLUtil.isValidUrl(string)) {
            this.privacyIconUri = Uri.parse(string);
        }
        String string2 = JsonUtils.getString(this.adObject, CampaignEx.JSON_KEY_PRIVACY_URL, null);
        if (URLUtil.isValidUrl(string2)) {
            this.privacyDestinationUri = Uri.parse(string2);
        }
        JSONObject jSONObject = JsonUtils.getJSONObject(this.adObject, "ortb_response", (JSONObject) null);
        if (jSONObject == null || jSONObject.length() == 0) {
            x xVar = this.logger;
            if (x.Fn()) {
                this.logger.i(this.tag, "No oRtb response provided: " + this.adObject);
            }
            cS("No oRtb response provided");
            return;
        }
        String string3 = JsonUtils.getString(jSONObject, "version", null);
        JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONObject, "value", (JSONObject) null);
        x xVar2 = this.logger;
        if (x.Fn()) {
            this.logger.f(this.tag, "Rendering native ad for oRTB version: " + string3);
        }
        JSONObject jSONObject3 = JsonUtils.getJSONObject(jSONObject2, "native", jSONObject2);
        J(JsonUtils.getJSONObject(jSONObject3, "link", (JSONObject) null));
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject3, "assets", null);
        if (jSONArray == null || jSONArray.length() == 0) {
            x xVar3 = this.logger;
            if (x.Fn()) {
                this.logger.i(this.tag, "Unable to retrieve assets - failing ad load: " + this.adObject);
            }
            cS("Unable to retrieve assets");
            return;
        }
        String str = "";
        int i2 = 0;
        while (i2 < jSONArray.length()) {
            JSONObject jSONObject4 = JsonUtils.getJSONObject(jSONArray, i2, (JSONObject) r2);
            if (jSONObject4.has("title")) {
                this.title = JsonUtils.getString(JsonUtils.getJSONObject(jSONObject4, "title", (JSONObject) r2), "text", r2);
                x xVar4 = this.logger;
                if (x.Fn()) {
                    this.logger.f(this.tag, "Processed title: " + this.title);
                }
            } else if (jSONObject4.has("link")) {
                J(JsonUtils.getJSONObject(jSONObject4, "link", (JSONObject) r2));
            } else if (jSONObject4.has("img")) {
                int i3 = JsonUtils.getInt(jSONObject4, "id", -1);
                JSONObject jSONObject5 = JsonUtils.getJSONObject(jSONObject4, "img", (JSONObject) r2);
                int i4 = JsonUtils.getInt(jSONObject5, "type", -1);
                String string4 = JsonUtils.getString(jSONObject5, "url", r2);
                if (i4 == 1 || 3 == i3) {
                    this.iconUri = Uri.parse(string4);
                    x xVar5 = this.logger;
                    if (x.Fn()) {
                        this.logger.f(this.tag, "Processed icon URL: " + this.iconUri);
                    }
                } else if (i4 == 3 || 2 == i3) {
                    this.mainImageUri = Uri.parse(string4);
                    x xVar6 = this.logger;
                    if (x.Fn()) {
                        this.logger.f(this.tag, "Processed main image URL: " + this.mainImageUri);
                    }
                } else {
                    x xVar7 = this.logger;
                    if (x.Fn()) {
                        this.logger.h(this.tag, "Unrecognized image: " + jSONObject4);
                    }
                    int i5 = JsonUtils.getInt(jSONObject5, "w", -1);
                    int i6 = JsonUtils.getInt(jSONObject5, ApsMetricsDataMap.APSMETRICS_FIELD_HOSTNAME, -1);
                    if (i5 <= 0 || i6 <= 0) {
                        x xVar8 = this.logger;
                        if (x.Fn()) {
                            this.logger.h(this.tag, "Skipping...");
                        }
                    } else if (i5 / i6 > 1.0d) {
                        x xVar9 = this.logger;
                        if (x.Fn()) {
                            this.logger.f(this.tag, "Inferring main image from " + i5 + "x" + i6 + APSSharedUtil.TRUNCATE_SEPARATOR);
                        }
                        this.mainImageUri = Uri.parse(string4);
                    } else {
                        x xVar10 = this.logger;
                        if (x.Fn()) {
                            this.logger.f(this.tag, "Inferring icon image from " + i5 + "x" + i6 + APSSharedUtil.TRUNCATE_SEPARATOR);
                        }
                        this.iconUri = Uri.parse(string4);
                    }
                }
            } else if (jSONObject4.has("video")) {
                str = JsonUtils.getString(JsonUtils.getJSONObject(jSONObject4, "video", (JSONObject) null), "vasttag", null);
                if (StringUtils.isValidString(str)) {
                    x xVar11 = this.logger;
                    if (x.Fn()) {
                        this.logger.f(this.tag, "Processed VAST video");
                    }
                } else {
                    x xVar12 = this.logger;
                    if (x.Fn()) {
                        this.logger.h(this.tag, "Ignoring invalid \"vasttag\" for video: " + jSONObject4);
                    }
                }
            } else if (jSONObject4.has("data")) {
                int i7 = JsonUtils.getInt(jSONObject4, "id", -1);
                JSONObject jSONObject6 = JsonUtils.getJSONObject(jSONObject4, "data", (JSONObject) null);
                int i8 = JsonUtils.getInt(jSONObject6, "type", -1);
                String string5 = JsonUtils.getString(jSONObject6, "value", null);
                if (i8 == 1 || i7 == 8) {
                    this.advertiser = string5;
                    x xVar13 = this.logger;
                    if (x.Fn()) {
                        this.logger.f(this.tag, "Processed advertiser: " + this.advertiser);
                    }
                } else if (i8 == 2 || i7 == 4) {
                    this.body = string5;
                    x xVar14 = this.logger;
                    if (x.Fn()) {
                        this.logger.f(this.tag, "Processed body: " + this.body);
                    }
                } else if (i8 == 12 || i7 == 5) {
                    this.callToAction = string5;
                    x xVar15 = this.logger;
                    if (x.Fn()) {
                        this.logger.f(this.tag, "Processed cta: " + this.callToAction);
                    }
                } else if (i8 == 3 || i7 == 6) {
                    double a2 = u.a(string5, -1.0d);
                    if (a2 == -1.0d) {
                        x xVar16 = this.logger;
                        if (x.Fn()) {
                            this.logger.f(this.tag, "Received invalid star rating: " + string5);
                        }
                    } else {
                        this.starRating = Double.valueOf(a2);
                        x xVar17 = this.logger;
                        if (x.Fn()) {
                            this.logger.f(this.tag, "Processed star rating: " + this.starRating);
                        }
                    }
                } else {
                    x xVar18 = this.logger;
                    if (x.Fn()) {
                        this.logger.h(this.tag, "Skipping unsupported data: " + jSONObject4);
                    }
                }
            } else {
                x xVar19 = this.logger;
                if (x.Fn()) {
                    this.logger.i(this.tag, "Unsupported asset object: " + jSONObject4);
                }
            }
            i2++;
            r2 = 0;
        }
        String string6 = JsonUtils.getString(jSONObject3, "jstracker", null);
        if (StringUtils.isValidString(string6)) {
            this.jsTrackers.add(string6);
            x xVar20 = this.logger;
            if (x.Fn()) {
                this.logger.f(this.tag, "Processed jstracker: " + string6);
            }
        }
        Object obj = null;
        JSONArray jSONArray2 = JsonUtils.getJSONArray(jSONObject3, "imptrackers", null);
        if (jSONArray2 != null) {
            int i9 = 0;
            while (i9 < jSONArray2.length()) {
                Object objectAtIndex = JsonUtils.getObjectAtIndex(jSONArray2, i9, obj);
                if (objectAtIndex instanceof String) {
                    String str2 = (String) objectAtIndex;
                    if (!TextUtils.isEmpty(str2)) {
                        this.impressionRequests.add(new i.a(this.sdk).cW(str2).aU(false).aS(false).Ig());
                        x xVar21 = this.logger;
                        if (x.Fn()) {
                            this.logger.f(this.tag, "Processed imptracker URL: " + str2);
                        }
                    }
                }
                i9++;
                obj = null;
            }
        }
        ?? r22 = 0;
        JSONArray jSONArray3 = JsonUtils.getJSONArray(jSONObject3, "eventtrackers", null);
        if (jSONArray3 != null) {
            int i10 = 0;
            while (i10 < jSONArray3.length()) {
                JSONObject jSONObject7 = JsonUtils.getJSONObject(jSONArray3, i10, (JSONObject) r22);
                int i11 = JsonUtils.getInt(jSONObject7, NotificationCompat.CATEGORY_EVENT, -1);
                int i12 = JsonUtils.getInt(jSONObject7, "method", -1);
                String string7 = JsonUtils.getString(jSONObject7, "url", r22);
                if (!TextUtils.isEmpty(string7)) {
                    if (i12 != 1 && i12 != 2) {
                        x xVar22 = this.logger;
                        if (x.Fn()) {
                            this.logger.i(this.tag, "Unsupported method for event tracker: " + jSONObject7);
                        }
                    } else if (i12 == 2 && string7.startsWith("<script")) {
                        this.jsTrackers.add(string7);
                    } else {
                        i Ig = new i.a(this.sdk).cW(string7).aU(false).aS(false).bb(i12 == 2).Ig();
                        if (i11 == 1) {
                            this.impressionRequests.add(Ig);
                            x xVar23 = this.logger;
                            if (x.Fn()) {
                                this.logger.f(this.tag, "Processed impression URL: " + string7);
                            }
                        } else if (i11 == 2) {
                            this.viewableMRC50Requests.add(Ig);
                            x xVar24 = this.logger;
                            if (x.Fn()) {
                                this.logger.f(this.tag, "Processed viewable MRC50 URL: " + string7);
                            }
                        } else if (i11 == 3) {
                            this.viewableMRC100Requests.add(Ig);
                            x xVar25 = this.logger;
                            if (x.Fn()) {
                                this.logger.f(this.tag, "Processed viewable MRC100 URL: " + string7);
                            }
                        } else {
                            if (i11 == 4) {
                                this.viewableVideo50Requests.add(Ig);
                                x xVar26 = this.logger;
                                if (x.Fn()) {
                                    this.logger.f(this.tag, "Processed viewable video 50 URL: " + string7);
                                }
                            } else if (i11 == 555) {
                                x xVar27 = this.logger;
                                if (x.Fn()) {
                                    this.logger.f(this.tag, "Ignoring processing of OMID URL: " + string7);
                                }
                            } else {
                                x xVar28 = this.logger;
                                if (x.Fn()) {
                                    this.logger.i(this.tag, "Unsupported event tracker: " + jSONObject7);
                                }
                            }
                            i10++;
                            r22 = 0;
                        }
                        i10++;
                        r22 = 0;
                    }
                }
                i10++;
                r22 = 0;
            }
        }
        if (StringUtils.isValidString(str)) {
            x xVar29 = this.logger;
            if (x.Fn()) {
                this.logger.f(this.tag, "Processing VAST video...");
            }
            this.sdk.BO().b(t.a(str, JsonUtils.shallowCopy(this.adObject), JsonUtils.shallowCopy(this.fullResponse), com.applovin.impl.sdk.ad.b.UNKNOWN, this, this.sdk));
            return;
        }
        HJ();
    }

    private void J(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        String string = JsonUtils.getString(jSONObject, "url", null);
        if (StringUtils.isValidString(string)) {
            this.clickDestinationUri = Uri.parse(string);
            x xVar = this.logger;
            if (x.Fn()) {
                this.logger.f(this.tag, "Processed click destination URL: " + this.clickDestinationUri);
            }
        }
        String string2 = JsonUtils.getString(jSONObject, "fallback", null);
        if (StringUtils.isValidString(string2)) {
            this.clickDestinationBackupUri = Uri.parse(string2);
            x xVar2 = this.logger;
            if (x.Fn()) {
                this.logger.f(this.tag, "Processed click destination backup URL: " + this.clickDestinationBackupUri);
            }
        }
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, "clicktrackers", null);
        if (jSONArray != null) {
            try {
                this.clickTrackingUrls.addAll(JsonUtils.toList(jSONArray));
                x xVar3 = this.logger;
                if (x.Fn()) {
                    this.logger.f(this.tag, "Processed click tracking URLs: " + this.clickTrackingUrls);
                }
            } catch (Throwable th) {
                x xVar4 = this.logger;
                if (x.Fn()) {
                    this.logger.c(this.tag, "Failed to render click tracking URLs", th);
                }
            }
        }
    }

    @Override // com.applovin.sdk.AppLovinAdLoadListener
    public void adReceived(AppLovinAd appLovinAd) {
        x xVar = this.logger;
        if (x.Fn()) {
            this.logger.f(this.tag, "VAST ad rendered successfully");
        }
        this.vastAd = (com.applovin.impl.b.a) appLovinAd;
        HJ();
    }

    @Override // com.applovin.sdk.AppLovinAdLoadListener
    public void failedToReceiveAd(int i2) {
        x xVar = this.logger;
        if (x.Fn()) {
            this.logger.i(this.tag, "VAST ad failed to render");
        }
        HJ();
    }

    private void HJ() {
        AppLovinNativeAdImpl build = new AppLovinNativeAdImpl.Builder(JsonUtils.shallowCopy(this.adObject), JsonUtils.shallowCopy(this.fullResponse), this.sdk).setTitle(this.title).setAdvertiser(this.advertiser).setBody(this.body).setCallToAction(this.callToAction).setStarRating(this.starRating).setIconUri(this.iconUri).setMainImageUri(this.mainImageUri).setPrivacyIconUri(this.privacyIconUri).setVastAd(this.vastAd).setPrivacyDestinationUri(this.privacyDestinationUri).setClickDestinationUri(this.clickDestinationUri).setClickDestinationBackupUri(this.clickDestinationBackupUri).setClickTrackingUrls(this.clickTrackingUrls).setJsTrackers(this.jsTrackers).setImpressionRequests(this.impressionRequests).setViewableMRC50Requests(this.viewableMRC50Requests).setViewableMRC100Requests(this.viewableMRC100Requests).setViewableVideo50Requests(this.viewableVideo50Requests).build();
        build.getAdEventTracker().IJ();
        x xVar = this.logger;
        if (x.Fn()) {
            this.logger.f(this.tag, "Starting cache task for type: " + build.getType() + APSSharedUtil.TRUNCATE_SEPARATOR);
        }
        this.sdk.BO().a(new a(build, this.sdk, this), q.b.MAIN);
    }

    @Override // com.applovin.impl.sdk.nativeAd.a.InterfaceC0082a
    public void a(AppLovinNativeAdImpl appLovinNativeAdImpl) {
        x xVar = this.logger;
        if (x.Fn()) {
            this.logger.f(this.tag, "Successfully cached and loaded ad");
        }
        b(appLovinNativeAdImpl);
    }

    private void b(final AppLovinNativeAdImpl appLovinNativeAdImpl) {
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.nativeAd.e$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                e.this.c(appLovinNativeAdImpl);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(AppLovinNativeAdImpl appLovinNativeAdImpl) {
        x xVar = this.logger;
        if (x.Fn()) {
            this.logger.f(this.tag, "Preparing native ad view components...");
        }
        try {
            appLovinNativeAdImpl.setUpNativeAdViewComponents();
            x xVar2 = this.logger;
            if (x.Fn()) {
                this.logger.f(this.tag, "Successfully prepared native ad view components");
            }
            appLovinNativeAdImpl.getAdEventTracker().IK();
            this.awg.onNativeAdLoaded(appLovinNativeAdImpl);
        } catch (Throwable th) {
            x xVar3 = this.logger;
            if (x.Fn()) {
                this.logger.c(this.tag, "Failed to prepare native ad view components", th);
            }
            cS(th.getMessage());
            this.sdk.Cs().d(this.tag, "prepareNativeComponents", th);
        }
    }

    private void cS(String str) {
        this.awg.onNativeAdLoadFailed(new AppLovinError(-6, str));
    }
}
