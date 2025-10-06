package com.ironsource.mediationsdk.utils;

import android.content.Context;
import android.text.TextUtils;
import androidx.work.WorkRequest;
import com.ironsource.environment.StringUtils;
import com.ironsource.environment.globaldata.C6894a;
import com.ironsource.mediationsdk.C6994c0;
import com.ironsource.mediationsdk.C7043g;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adquality.C6944a;
import com.ironsource.mediationsdk.logger.C7062a;
import com.ironsource.mediationsdk.model.C7078i;
import com.ironsource.mediationsdk.model.C7079j;
import com.ironsource.mediationsdk.model.C7084o;
import com.ironsource.mediationsdk.model.C7086q;
import com.ironsource.mediationsdk.model.C7087r;
import com.ironsource.mediationsdk.model.C7089t;
import com.ironsource.mediationsdk.model.C7090u;
import com.ironsource.mediationsdk.model.C7093x;
import com.ironsource.mediationsdk.model.InterstitialPlacement;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.testSuite.C7125c;
import com.ironsource.sdk.constants.C7198a;
import com.ironsource.sdk.constants.C7199b;
import com.ironsource.services.C7300a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.mediationsdk.utils.n */
/* loaded from: classes3.dex */
public class C7152n {

    /* renamed from: W1 */
    public static final String f16849W1 = "appKey";

    /* renamed from: X1 */
    public static final String f16850X1 = "userId";

    /* renamed from: Y1 */
    public static final String f16851Y1 = "response";

    /* renamed from: A */
    private final boolean f16852A;

    /* renamed from: A0 */
    private final String f16853A0;

    /* renamed from: A1 */
    private final String f16854A1;

    /* renamed from: B */
    private final long f16855B;

    /* renamed from: B0 */
    private final String f16856B0;

    /* renamed from: B1 */
    private final String f16857B1;

    /* renamed from: C */
    private final boolean f16858C;

    /* renamed from: C0 */
    private final String f16859C0;

    /* renamed from: C1 */
    private final String f16860C1;

    /* renamed from: D */
    private final boolean f16861D;

    /* renamed from: D0 */
    private final String f16862D0;

    /* renamed from: D1 */
    private final String f16863D1;

    /* renamed from: E */
    private final int f16864E;

    /* renamed from: E0 */
    private final String f16865E0;

    /* renamed from: E1 */
    private final String f16866E1;

    /* renamed from: F */
    private final int f16867F;

    /* renamed from: F0 */
    private final String f16868F0;

    /* renamed from: F1 */
    private final String f16869F1;

    /* renamed from: G */
    private final int f16870G;

    /* renamed from: G0 */
    private final String f16871G0;

    /* renamed from: G1 */
    private final String f16872G1;

    /* renamed from: H */
    private final int f16873H;

    /* renamed from: H0 */
    private final String f16874H0;

    /* renamed from: H1 */
    private final String f16875H1;

    /* renamed from: I */
    private final boolean f16876I;

    /* renamed from: I0 */
    private final String f16877I0;

    /* renamed from: I1 */
    private final String f16878I1;

    /* renamed from: J */
    private final String f16879J;

    /* renamed from: J0 */
    private final String f16880J0;

    /* renamed from: J1 */
    private final String f16881J1;

    /* renamed from: K */
    private final String f16882K;

    /* renamed from: K0 */
    private final String f16883K0;

    /* renamed from: K1 */
    private final String f16884K1;

    /* renamed from: L */
    private final String f16885L;

    /* renamed from: L0 */
    private final String f16886L0;

    /* renamed from: L1 */
    private final String f16887L1;

    /* renamed from: M */
    private final String f16888M;

    /* renamed from: M0 */
    private final String f16889M0;

    /* renamed from: M1 */
    private final String f16890M1;

    /* renamed from: N */
    private final String f16891N;

    /* renamed from: N0 */
    private final String f16892N0;

    /* renamed from: N1 */
    private final String f16893N1;

    /* renamed from: O */
    private final String f16894O;

    /* renamed from: O0 */
    private final String f16895O0;

    /* renamed from: O1 */
    private C7089t f16896O1;

    /* renamed from: P */
    private final String f16897P;

    /* renamed from: P0 */
    private final String f16898P0;

    /* renamed from: P1 */
    private C7090u f16899P1;

    /* renamed from: Q */
    private final String f16900Q;

    /* renamed from: Q0 */
    private final String f16901Q0;

    /* renamed from: Q1 */
    private C7079j f16902Q1;

    /* renamed from: R */
    private final String f16903R;

    /* renamed from: R0 */
    private final String f16904R0;

    /* renamed from: R1 */
    private String f16905R1;

    /* renamed from: S */
    private final String f16906S;

    /* renamed from: S0 */
    private final String f16907S0;

    /* renamed from: S1 */
    private String f16908S1;

    /* renamed from: T */
    private final String f16909T;

    /* renamed from: T0 */
    private final String f16910T0;

    /* renamed from: T1 */
    private JSONObject f16911T1;

    /* renamed from: U */
    private final String f16912U;

    /* renamed from: U0 */
    private final String f16913U0;

    /* renamed from: U1 */
    private Context f16914U1;

    /* renamed from: V */
    private final String f16915V;

    /* renamed from: V0 */
    private final String f16916V0;

    /* renamed from: V1 */
    private a f16917V1;

    /* renamed from: W */
    private final String f16918W;

    /* renamed from: W0 */
    private final String f16919W0;

    /* renamed from: X */
    private final String f16920X;

    /* renamed from: X0 */
    private final String f16921X0;

    /* renamed from: Y */
    private final String f16922Y;

    /* renamed from: Y0 */
    private final String f16923Y0;

    /* renamed from: Z */
    private final String f16924Z;

    /* renamed from: Z0 */
    private final String f16925Z0;

    /* renamed from: a */
    private final String f16926a;

    /* renamed from: a0 */
    private final String f16927a0;

    /* renamed from: a1 */
    private final String f16928a1;

    /* renamed from: b */
    private final int f16929b;

    /* renamed from: b0 */
    private final String f16930b0;

    /* renamed from: b1 */
    private final String f16931b1;

    /* renamed from: c */
    private final boolean f16932c;

    /* renamed from: c0 */
    private final String f16933c0;

    /* renamed from: c1 */
    private final String f16934c1;

    /* renamed from: d */
    private final boolean f16935d;

    /* renamed from: d0 */
    private final String f16936d0;

    /* renamed from: d1 */
    private final String f16937d1;

    /* renamed from: e */
    private final boolean f16938e;

    /* renamed from: e0 */
    private final String f16939e0;

    /* renamed from: e1 */
    private final String f16940e1;

    /* renamed from: f */
    private final boolean f16941f;

    /* renamed from: f0 */
    private final String f16942f0;

    /* renamed from: f1 */
    private final String f16943f1;

    /* renamed from: g */
    private final int f16944g;

    /* renamed from: g0 */
    private final String f16945g0;

    /* renamed from: g1 */
    private final String f16946g1;

    /* renamed from: h */
    private final int f16947h;

    /* renamed from: h0 */
    private final String f16948h0;

    /* renamed from: h1 */
    private final String f16949h1;

    /* renamed from: i */
    private final int f16950i;

    /* renamed from: i0 */
    private final String f16951i0;

    /* renamed from: i1 */
    private final String f16952i1;

    /* renamed from: j */
    private final int f16953j;

    /* renamed from: j0 */
    private final String f16954j0;

    /* renamed from: j1 */
    private final String f16955j1;

    /* renamed from: k */
    private final boolean f16956k;

    /* renamed from: k0 */
    private final String f16957k0;

    /* renamed from: k1 */
    private final String f16958k1;

    /* renamed from: l */
    private final boolean f16959l;

    /* renamed from: l0 */
    private final String f16960l0;

    /* renamed from: l1 */
    private final String f16961l1;

    /* renamed from: m */
    private final boolean f16962m;

    /* renamed from: m0 */
    private final String f16963m0;

    /* renamed from: m1 */
    private final String f16964m1;

    /* renamed from: n */
    private final boolean f16965n;

    /* renamed from: n0 */
    private final String f16966n0;

    /* renamed from: n1 */
    private final String f16967n1;

    /* renamed from: o */
    private final int f16968o;

    /* renamed from: o0 */
    private final String f16969o0;

    /* renamed from: o1 */
    private final String f16970o1;

    /* renamed from: p */
    private final int f16971p;

    /* renamed from: p0 */
    private final String f16972p0;

    /* renamed from: p1 */
    private final String f16973p1;

    /* renamed from: q */
    private final int f16974q;

    /* renamed from: q0 */
    private final String f16975q0;

    /* renamed from: q1 */
    private final String f16976q1;

    /* renamed from: r */
    private final int f16977r;

    /* renamed from: r0 */
    private final String f16978r0;

    /* renamed from: r1 */
    private final String f16979r1;

    /* renamed from: s */
    private final int f16980s;

    /* renamed from: s0 */
    private final String f16981s0;

    /* renamed from: s1 */
    private final String f16982s1;

    /* renamed from: t */
    private final int f16983t;

    /* renamed from: t0 */
    private final String f16984t0;

    /* renamed from: t1 */
    private final String f16985t1;

    /* renamed from: u */
    private final int f16986u;

    /* renamed from: u0 */
    private final String f16987u0;

    /* renamed from: u1 */
    private final String f16988u1;

    /* renamed from: v */
    private final int f16989v;

    /* renamed from: v0 */
    private final String f16990v0;

    /* renamed from: v1 */
    private final String f16991v1;

    /* renamed from: w */
    private final int f16992w;

    /* renamed from: w0 */
    private final String f16993w0;

    /* renamed from: w1 */
    private final String f16994w1;

    /* renamed from: x */
    private final int f16995x;

    /* renamed from: x0 */
    private final String f16996x0;

    /* renamed from: x1 */
    private final String f16997x1;

    /* renamed from: y */
    private final int f16998y;

    /* renamed from: y0 */
    private final String f16999y0;

    /* renamed from: y1 */
    private final String f17000y1;

    /* renamed from: z */
    private final long f17001z;

    /* renamed from: z0 */
    private final String f17002z0;

    /* renamed from: z1 */
    private final String f17003z1;

    /* renamed from: com.ironsource.mediationsdk.utils.n$a */
    public enum a {
        NOT_SET,
        CACHE,
        SERVER
    }

    public C7152n(Context context, String str, String str2, String str3) {
        this.f16926a = "error";
        this.f16929b = 3;
        this.f16932c = false;
        this.f16935d = true;
        this.f16938e = false;
        this.f16941f = true;
        this.f16944g = 2;
        this.f16947h = 2;
        this.f16950i = 1;
        this.f16953j = 1;
        this.f16956k = true;
        this.f16959l = false;
        this.f16962m = false;
        this.f16965n = false;
        this.f16968o = 60;
        this.f16971p = 10000;
        this.f16974q = 10000;
        this.f16977r = -1;
        this.f16980s = 5000;
        this.f16983t = 3;
        this.f16986u = 3;
        this.f16989v = 3;
        this.f16992w = 0;
        this.f16995x = 2;
        this.f16998y = 15;
        this.f17001z = WorkRequest.MIN_BACKOFF_MILLIS;
        this.f16852A = false;
        this.f16855B = 3000L;
        this.f16858C = false;
        this.f16861D = false;
        this.f16864E = 30000;
        this.f16867F = -1;
        this.f16870G = 5000;
        this.f16873H = 1;
        this.f16876I = false;
        this.f16879J = "providerOrder";
        this.f16882K = "providerSettings";
        this.f16885L = C7043g.f15809i;
        this.f16888M = "genericParams";
        this.f16891N = "adUnits";
        this.f16894O = "providerLoadName";
        this.f16897P = "application";
        this.f16900Q = "rewardedVideo";
        this.f16903R = "interstitial";
        this.f16906S = "offerwall";
        this.f16909T = "banner";
        this.f16912U = "nativeAd";
        this.f16915V = "integration";
        this.f16918W = "loggers";
        this.f16920X = "segment";
        this.f16922Y = "events";
        this.f16924Z = "crashReporter";
        this.f16927a0 = "token";
        this.f16930b0 = "external";
        this.f16933c0 = "mediationTypes";
        this.f16936d0 = "providerDefaultInstance";
        this.f16939e0 = "testSuite";
        this.f16942f0 = C7125c.f16636b;
        this.f16945g0 = "AdQuality";
        this.f16948h0 = "initSDK";
        this.f16951i0 = C7043g.f15803f;
        this.f16954j0 = "collectBiddingDataTimeout";
        this.f16957k0 = "collectBiddingDataAsyncEnabled";
        this.f16960l0 = "providers";
        this.f16963m0 = "parallelInit";
        this.f16966n0 = "waitUntilAllProvidersFinishInit";
        this.f16969o0 = "threadPerManager";
        this.f16972p0 = "sharedManagersThread";
        this.f16975q0 = C7043g.f15820n0;
        this.f16978r0 = C7043g.f15822o0;
        this.f16981s0 = "adapterTimeOutInSeconds";
        this.f16984t0 = "atim";
        this.f16987u0 = "bannerInterval";
        this.f16990v0 = "isOneFlow";
        this.f16993w0 = "expiredDurationInMinutes";
        this.f16996x0 = "server";
        this.f16999y0 = "publisher";
        this.f17002z0 = C7062a.f16102c;
        this.f16853A0 = "sendUltraEvents";
        this.f16856B0 = "sendEventsToggle";
        this.f16859C0 = "eventsCompression";
        this.f16862D0 = "eventsCompressionLevel";
        this.f16865E0 = "serverEventsURL";
        this.f16868F0 = "serverEventsType";
        this.f16871G0 = "backupThreshold";
        this.f16874H0 = "maxNumberOfEvents";
        this.f16877I0 = "maxEventsPerBatch";
        this.f16880J0 = "optOut";
        this.f16883K0 = "optIn";
        this.f16886L0 = "triggerEvents";
        this.f16889M0 = "nonConnectivityEvents";
        this.f16892N0 = "shouldSendPublisherLogsOnUIThread";
        this.f16895O0 = "pixel";
        this.f16898P0 = "pixelEventsUrl";
        this.f16901Q0 = "pixelEventsEnabled";
        this.f16904R0 = "placements";
        this.f16907S0 = C7198a.f17390i;
        this.f16910T0 = "placementName";
        this.f16913U0 = "delivery";
        this.f16916V0 = "isDefault";
        this.f16919W0 = "capping";
        this.f16921X0 = "pacing";
        this.f16923Y0 = C7199b.f17741r;
        this.f16925Z0 = "maxImpressions";
        this.f16928a1 = "numOfSeconds";
        this.f16931b1 = "unit";
        this.f16934c1 = "virtualItemName";
        this.f16937d1 = "virtualItemCount";
        this.f16940e1 = C7300a.f18621n;
        this.f16943f1 = C6894a.f14684r0;
        this.f16946g1 = "delayLoadFailure";
        this.f16949h1 = "keysToInclude";
        this.f16952i1 = "reporterURL";
        this.f16955j1 = "reporterKeyword";
        this.f16958k1 = "includeANR";
        this.f16961l1 = "timeout";
        this.f16964m1 = "setIgnoreDebugger";
        this.f16967n1 = "adSourceName";
        this.f16970o1 = IronSourceConstants.EVENTS_SUB_PROVIDER_ID;
        this.f16973p1 = "mpis";
        this.f16976q1 = "auction";
        this.f16979r1 = "auctionData";
        this.f16982s1 = "auctioneerURL";
        this.f16985t1 = "extAuctioneerURL";
        this.f16988u1 = "objectPerWaterfall";
        this.f16991v1 = "minTimeBeforeFirstAuction";
        this.f16994w1 = "timeToWaitBeforeAuction";
        this.f16997x1 = "timeToWaitBeforeLoad";
        this.f17000y1 = "auctionRetryInterval";
        this.f17003z1 = "isLoadWhileShow";
        this.f16854A1 = IronSourceConstants.AUCTION_TRIALS;
        this.f16857B1 = "auctionTimeout";
        this.f16860C1 = "auctionSavedHistory";
        this.f16863D1 = "disableLoadWhileShowSupportFor";
        this.f16866E1 = "timeToDeleteOldWaterfallAfterAuction";
        this.f16869F1 = "compressAuctionRequest";
        this.f16872G1 = "compressAuctionResponse";
        this.f16875H1 = "encryptionVersion";
        this.f16878I1 = "shouldSendBannerBURLFromImpression";
        this.f16881J1 = "optInKeys";
        this.f16884K1 = "tokenGenericParams";
        this.f16887L1 = "oneToken";
        this.f16890M1 = "compressToken";
        this.f16893N1 = "compressExternalToken";
        this.f16917V1 = a.NOT_SET;
        this.f16914U1 = context;
        try {
            this.f16911T1 = TextUtils.isEmpty(str3) ? new JSONObject() : new JSONObject(str3);
            m22706p();
            m22704n();
            m22705o();
            this.f16905R1 = TextUtils.isEmpty(str) ? "" : str;
            this.f16908S1 = TextUtils.isEmpty(str2) ? "" : str2;
        } catch (JSONException e2) {
            e2.printStackTrace();
            m22688a();
        }
    }

    public C7152n(C7152n c7152n) {
        this.f16926a = "error";
        this.f16929b = 3;
        this.f16932c = false;
        this.f16935d = true;
        this.f16938e = false;
        this.f16941f = true;
        this.f16944g = 2;
        this.f16947h = 2;
        this.f16950i = 1;
        this.f16953j = 1;
        this.f16956k = true;
        this.f16959l = false;
        this.f16962m = false;
        this.f16965n = false;
        this.f16968o = 60;
        this.f16971p = 10000;
        this.f16974q = 10000;
        this.f16977r = -1;
        this.f16980s = 5000;
        this.f16983t = 3;
        this.f16986u = 3;
        this.f16989v = 3;
        this.f16992w = 0;
        this.f16995x = 2;
        this.f16998y = 15;
        this.f17001z = WorkRequest.MIN_BACKOFF_MILLIS;
        this.f16852A = false;
        this.f16855B = 3000L;
        this.f16858C = false;
        this.f16861D = false;
        this.f16864E = 30000;
        this.f16867F = -1;
        this.f16870G = 5000;
        this.f16873H = 1;
        this.f16876I = false;
        this.f16879J = "providerOrder";
        this.f16882K = "providerSettings";
        this.f16885L = C7043g.f15809i;
        this.f16888M = "genericParams";
        this.f16891N = "adUnits";
        this.f16894O = "providerLoadName";
        this.f16897P = "application";
        this.f16900Q = "rewardedVideo";
        this.f16903R = "interstitial";
        this.f16906S = "offerwall";
        this.f16909T = "banner";
        this.f16912U = "nativeAd";
        this.f16915V = "integration";
        this.f16918W = "loggers";
        this.f16920X = "segment";
        this.f16922Y = "events";
        this.f16924Z = "crashReporter";
        this.f16927a0 = "token";
        this.f16930b0 = "external";
        this.f16933c0 = "mediationTypes";
        this.f16936d0 = "providerDefaultInstance";
        this.f16939e0 = "testSuite";
        this.f16942f0 = C7125c.f16636b;
        this.f16945g0 = "AdQuality";
        this.f16948h0 = "initSDK";
        this.f16951i0 = C7043g.f15803f;
        this.f16954j0 = "collectBiddingDataTimeout";
        this.f16957k0 = "collectBiddingDataAsyncEnabled";
        this.f16960l0 = "providers";
        this.f16963m0 = "parallelInit";
        this.f16966n0 = "waitUntilAllProvidersFinishInit";
        this.f16969o0 = "threadPerManager";
        this.f16972p0 = "sharedManagersThread";
        this.f16975q0 = C7043g.f15820n0;
        this.f16978r0 = C7043g.f15822o0;
        this.f16981s0 = "adapterTimeOutInSeconds";
        this.f16984t0 = "atim";
        this.f16987u0 = "bannerInterval";
        this.f16990v0 = "isOneFlow";
        this.f16993w0 = "expiredDurationInMinutes";
        this.f16996x0 = "server";
        this.f16999y0 = "publisher";
        this.f17002z0 = C7062a.f16102c;
        this.f16853A0 = "sendUltraEvents";
        this.f16856B0 = "sendEventsToggle";
        this.f16859C0 = "eventsCompression";
        this.f16862D0 = "eventsCompressionLevel";
        this.f16865E0 = "serverEventsURL";
        this.f16868F0 = "serverEventsType";
        this.f16871G0 = "backupThreshold";
        this.f16874H0 = "maxNumberOfEvents";
        this.f16877I0 = "maxEventsPerBatch";
        this.f16880J0 = "optOut";
        this.f16883K0 = "optIn";
        this.f16886L0 = "triggerEvents";
        this.f16889M0 = "nonConnectivityEvents";
        this.f16892N0 = "shouldSendPublisherLogsOnUIThread";
        this.f16895O0 = "pixel";
        this.f16898P0 = "pixelEventsUrl";
        this.f16901Q0 = "pixelEventsEnabled";
        this.f16904R0 = "placements";
        this.f16907S0 = C7198a.f17390i;
        this.f16910T0 = "placementName";
        this.f16913U0 = "delivery";
        this.f16916V0 = "isDefault";
        this.f16919W0 = "capping";
        this.f16921X0 = "pacing";
        this.f16923Y0 = C7199b.f17741r;
        this.f16925Z0 = "maxImpressions";
        this.f16928a1 = "numOfSeconds";
        this.f16931b1 = "unit";
        this.f16934c1 = "virtualItemName";
        this.f16937d1 = "virtualItemCount";
        this.f16940e1 = C7300a.f18621n;
        this.f16943f1 = C6894a.f14684r0;
        this.f16946g1 = "delayLoadFailure";
        this.f16949h1 = "keysToInclude";
        this.f16952i1 = "reporterURL";
        this.f16955j1 = "reporterKeyword";
        this.f16958k1 = "includeANR";
        this.f16961l1 = "timeout";
        this.f16964m1 = "setIgnoreDebugger";
        this.f16967n1 = "adSourceName";
        this.f16970o1 = IronSourceConstants.EVENTS_SUB_PROVIDER_ID;
        this.f16973p1 = "mpis";
        this.f16976q1 = "auction";
        this.f16979r1 = "auctionData";
        this.f16982s1 = "auctioneerURL";
        this.f16985t1 = "extAuctioneerURL";
        this.f16988u1 = "objectPerWaterfall";
        this.f16991v1 = "minTimeBeforeFirstAuction";
        this.f16994w1 = "timeToWaitBeforeAuction";
        this.f16997x1 = "timeToWaitBeforeLoad";
        this.f17000y1 = "auctionRetryInterval";
        this.f17003z1 = "isLoadWhileShow";
        this.f16854A1 = IronSourceConstants.AUCTION_TRIALS;
        this.f16857B1 = "auctionTimeout";
        this.f16860C1 = "auctionSavedHistory";
        this.f16863D1 = "disableLoadWhileShowSupportFor";
        this.f16866E1 = "timeToDeleteOldWaterfallAfterAuction";
        this.f16869F1 = "compressAuctionRequest";
        this.f16872G1 = "compressAuctionResponse";
        this.f16875H1 = "encryptionVersion";
        this.f16878I1 = "shouldSendBannerBURLFromImpression";
        this.f16881J1 = "optInKeys";
        this.f16884K1 = "tokenGenericParams";
        this.f16887L1 = "oneToken";
        this.f16890M1 = "compressToken";
        this.f16893N1 = "compressExternalToken";
        this.f16917V1 = a.NOT_SET;
        try {
            this.f16914U1 = c7152n.m22695c();
            this.f16911T1 = new JSONObject(c7152n.f16911T1.toString());
            this.f16905R1 = c7152n.f16905R1;
            this.f16908S1 = c7152n.f16908S1;
            this.f16896O1 = c7152n.m22713h();
            this.f16899P1 = c7152n.m22714i();
            this.f16902Q1 = c7152n.m22708b();
            this.f16917V1 = c7152n.m22711f();
        } catch (Exception unused) {
            m22688a();
        }
    }

    /* renamed from: a */
    private int m22684a(JSONObject jSONObject, JSONObject jSONObject2, String str, int i2) {
        int i3 = 0;
        if (jSONObject.has(str)) {
            i3 = jSONObject.optInt(str, 0);
        } else if (jSONObject2.has(str)) {
            i3 = jSONObject2.optInt(str, 0);
        }
        return i3 == 0 ? i2 : i3;
    }

    /* renamed from: a */
    private long m22685a(JSONObject jSONObject, JSONObject jSONObject2, String str, long j2) {
        long optLong = jSONObject.has(str) ? jSONObject.optLong(str, 0L) : jSONObject2.has(str) ? jSONObject2.optLong(str, 0L) : 0L;
        return optLong == 0 ? j2 : optLong;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0042, code lost:
    
        if (r7.toString().equals(r6) != false) goto L11;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.ironsource.mediationsdk.model.C7087r m22686a(org.json.JSONObject r10) {
        /*
            r9 = this;
            r0 = 0
            if (r10 != 0) goto L4
            return r0
        L4:
            com.ironsource.mediationsdk.model.r$b r1 = new com.ironsource.mediationsdk.model.r$b
            r1.<init>()
            java.lang.String r2 = "delivery"
            r3 = 1
            boolean r2 = r10.optBoolean(r2, r3)
            r1.m22065a(r2)
            java.lang.String r2 = "capping"
            org.json.JSONObject r2 = r10.optJSONObject(r2)
            java.lang.String r4 = "enabled"
            r5 = 0
            if (r2 == 0) goto L59
            java.lang.String r6 = "unit"
            java.lang.String r6 = r2.optString(r6)
            boolean r7 = android.text.TextUtils.isEmpty(r6)
            if (r7 != 0) goto L45
            com.ironsource.mediationsdk.model.s r7 = com.ironsource.mediationsdk.model.EnumC7088s.PER_DAY
            java.lang.String r8 = r7.toString()
            boolean r8 = r8.equals(r6)
            if (r8 == 0) goto L38
        L36:
            r0 = r7
            goto L45
        L38:
            com.ironsource.mediationsdk.model.s r7 = com.ironsource.mediationsdk.model.EnumC7088s.PER_HOUR
            java.lang.String r8 = r7.toString()
            boolean r6 = r8.equals(r6)
            if (r6 == 0) goto L45
            goto L36
        L45:
            java.lang.String r6 = "maxImpressions"
            int r6 = r2.optInt(r6, r5)
            boolean r2 = r2.optBoolean(r4, r5)
            if (r2 == 0) goto L55
            if (r6 <= 0) goto L55
            r2 = 1
            goto L56
        L55:
            r2 = 0
        L56:
            r1.m22067a(r2, r0, r6)
        L59:
            java.lang.String r0 = "pacing"
            org.json.JSONObject r10 = r10.optJSONObject(r0)
            if (r10 == 0) goto L74
            java.lang.String r0 = "numOfSeconds"
            int r0 = r10.optInt(r0, r5)
            boolean r10 = r10.optBoolean(r4, r5)
            if (r10 == 0) goto L70
            if (r0 <= 0) goto L70
            goto L71
        L70:
            r3 = 0
        L71:
            r1.m22066a(r3, r0)
        L74:
            com.ironsource.mediationsdk.model.r r10 = r1.m22068a()
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.utils.C7152n.m22686a(org.json.JSONObject):com.ironsource.mediationsdk.model.r");
    }

    /* renamed from: a */
    public static a m22687a(C7152n c7152n) {
        return c7152n != null ? c7152n.m22711f() : a.NOT_SET;
    }

    /* renamed from: a */
    private void m22688a() {
        this.f16911T1 = new JSONObject();
        this.f16905R1 = "";
        this.f16908S1 = "";
        this.f16896O1 = new C7089t();
        this.f16899P1 = C7090u.m22077c();
        this.f16902Q1 = new C7079j.a().m21975a();
    }

    /* renamed from: a */
    private boolean m22689a(String str) {
        String lowerCase = StringUtils.toLowerCase(str);
        return this.f16899P1.m22081a("Mediation") && (StringUtils.toLowerCase(IronSourceConstants.SUPERSONIC_CONFIG_NAME).equals(lowerCase) || StringUtils.toLowerCase(IronSourceConstants.IRONSOURCE_CONFIG_NAME).equals(lowerCase));
    }

    /* renamed from: a */
    private boolean m22690a(JSONObject jSONObject, JSONObject jSONObject2, String str, boolean z) {
        return jSONObject.has(str) ? jSONObject.optBoolean(str, z) : jSONObject2.has(str) ? jSONObject2.optBoolean(str, z) : z;
    }

    /* renamed from: a */
    private int[] m22691a(JSONObject jSONObject, String str) {
        JSONArray optJSONArray = jSONObject.optJSONArray(str);
        if (optJSONArray == null) {
            return null;
        }
        int[] iArr = new int[optJSONArray.length()];
        for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
            iArr[i2] = optJSONArray.optInt(i2);
        }
        return iArr;
    }

    /* renamed from: b */
    private C6944a m22692b(JSONObject jSONObject) {
        C6944a c6944a = new C6944a();
        JSONObject m22694b = m22694b(jSONObject, "AdQuality");
        if (m22694b != null) {
            c6944a.m20790a(m22694b.optBoolean("initSDK"));
        }
        return c6944a;
    }

    /* renamed from: b */
    public static C7155q m22693b(C7152n c7152n) {
        if (c7152n == null || !c7152n.m22717m()) {
            return C7155q.m22721a();
        }
        C7155q m21905j = c7152n.m22708b().getApplicationConfigurations().m21905j();
        if (m21905j.m22731f()) {
            return m21905j;
        }
        m21905j.m22722a(c7152n.m22714i().m22082b(IronSourceConstants.IRONSOURCE_CONFIG_NAME));
        return m21905j;
    }

    /* renamed from: b */
    private JSONObject m22694b(JSONObject jSONObject, String str) {
        if (jSONObject != null) {
            return jSONObject.optJSONObject(str);
        }
        return null;
    }

    /* renamed from: c */
    private Context m22695c() {
        return this.f16914U1;
    }

    /* renamed from: c */
    private C7078i m22696c(JSONObject jSONObject) {
        if (jSONObject != null) {
            int optInt = jSONObject.optInt(C7198a.f17390i, -1);
            String optString = jSONObject.optString("placementName", "");
            boolean optBoolean = jSONObject.optBoolean("isDefault", false);
            C7087r m22686a = m22686a(jSONObject);
            if (optInt >= 0 && !TextUtils.isEmpty(optString)) {
                C7078i c7078i = new C7078i(optInt, optString, optBoolean, m22686a);
                if (m22686a == null) {
                    return c7078i;
                }
                C7151m.m22667a(this.f16914U1, c7078i);
                return c7078i;
            }
        }
        return null;
    }

    /* renamed from: c */
    private JSONObject m22697c(JSONObject jSONObject, String str) {
        JSONObject m22694b = m22694b(jSONObject, str);
        return m22694b != null ? m22694b : new JSONObject();
    }

    /* renamed from: d */
    private InterstitialPlacement m22698d(JSONObject jSONObject) {
        if (jSONObject != null) {
            int optInt = jSONObject.optInt(C7198a.f17390i, -1);
            String optString = jSONObject.optString("placementName", "");
            boolean optBoolean = jSONObject.optBoolean("isDefault", false);
            C7087r m22686a = m22686a(jSONObject);
            if (optInt >= 0 && !TextUtils.isEmpty(optString)) {
                InterstitialPlacement interstitialPlacement = new InterstitialPlacement(optInt, optString, optBoolean, m22686a);
                if (m22686a == null) {
                    return interstitialPlacement;
                }
                C7151m.m22665a(this.f16914U1, interstitialPlacement);
                return interstitialPlacement;
            }
        }
        return null;
    }

    /* renamed from: e */
    private C7084o m22699e(JSONObject jSONObject) {
        if (jSONObject != null) {
            int optInt = jSONObject.optInt(C7198a.f17390i, -1);
            String optString = jSONObject.optString("placementName", "");
            boolean optBoolean = jSONObject.optBoolean("isDefault", false);
            C7087r m22686a = m22686a(jSONObject);
            if (optInt >= 0 && !TextUtils.isEmpty(optString)) {
                C7084o c7084o = new C7084o(optInt, optString, optBoolean, m22686a);
                if (m22686a == null) {
                    return c7084o;
                }
                C7151m.m22668a(this.f16914U1, c7084o);
                return c7084o;
            }
        }
        return null;
    }

    /* renamed from: f */
    private C7086q m22700f(JSONObject jSONObject) {
        if (jSONObject != null) {
            int optInt = jSONObject.optInt(C7198a.f17390i, -1);
            String optString = jSONObject.optString("placementName", "");
            boolean optBoolean = jSONObject.optBoolean("isDefault", false);
            if (optInt >= 0 && !TextUtils.isEmpty(optString)) {
                return new C7086q(optInt, optString, optBoolean);
            }
        }
        return null;
    }

    /* renamed from: g */
    private Placement m22701g(JSONObject jSONObject) {
        if (jSONObject != null) {
            int optInt = jSONObject.optInt(C7198a.f17390i, -1);
            String optString = jSONObject.optString("placementName", "");
            boolean optBoolean = jSONObject.optBoolean("isDefault", false);
            String optString2 = jSONObject.optString("virtualItemName", "");
            int optInt2 = jSONObject.optInt("virtualItemCount", -1);
            C7087r m22686a = m22686a(jSONObject);
            if (optInt >= 0 && !TextUtils.isEmpty(optString) && !TextUtils.isEmpty(optString2) && optInt2 > 0) {
                Placement placement = new Placement(optInt, optString, optBoolean, optString2, optInt2, m22686a);
                if (m22686a == null) {
                    return placement;
                }
                C7151m.m22666a(this.f16914U1, placement);
                return placement;
            }
        }
        return null;
    }

    /* renamed from: h */
    private C7093x m22702h(JSONObject jSONObject) {
        C7093x c7093x = new C7093x();
        JSONObject m22694b = m22694b(jSONObject, "testSuite");
        if (m22694b != null) {
            c7093x.m22110b(m22694b.optString(C7125c.f16636b));
        }
        return c7093x;
    }

    /* renamed from: j */
    private boolean m22703j() {
        JSONObject m22694b;
        JSONArray optJSONArray;
        JSONObject m22694b2 = m22694b(this.f16911T1, "providerOrder");
        JSONArray names = m22694b2.names();
        if (names == null) {
            return true;
        }
        JSONObject m22694b3 = m22694b(m22694b(this.f16911T1, C7043g.f15809i), "adUnits");
        for (int i2 = 0; i2 < names.length(); i2++) {
            String optString = names.optString(i2);
            JSONArray optJSONArray2 = m22694b2.optJSONArray(optString);
            if (optJSONArray2 != null && optJSONArray2.length() != 0 && (m22694b = m22694b(m22694b3, optString)) != null && ((optJSONArray = m22694b.optJSONArray("placements")) == null || optJSONArray.length() == 0)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x0538 A[Catch: Exception -> 0x0c98, TryCatch #0 {Exception -> 0x0c98, blocks: (B:3:0x0004, B:5:0x0073, B:8:0x008d, B:10:0x0099, B:14:0x00e2, B:16:0x0189, B:17:0x0196, B:19:0x019c, B:22:0x01b0, B:24:0x01b8, B:25:0x01c1, B:27:0x01c7, B:30:0x01d7, B:32:0x01df, B:33:0x01e8, B:35:0x01ee, B:38:0x01fe, B:40:0x0206, B:41:0x020d, B:43:0x0213, B:46:0x0221, B:48:0x022a, B:51:0x02d2, B:53:0x02d8, B:56:0x02fb, B:59:0x0305, B:61:0x030b, B:63:0x0317, B:65:0x031a, B:70:0x033b, B:72:0x03e1, B:73:0x03ee, B:75:0x03f4, B:78:0x0408, B:80:0x0410, B:81:0x0419, B:83:0x041f, B:86:0x042f, B:88:0x0437, B:89:0x0440, B:91:0x0446, B:94:0x0456, B:96:0x045e, B:97:0x0465, B:99:0x046b, B:102:0x0479, B:104:0x0484, B:105:0x0501, B:108:0x050b, B:110:0x0511, B:112:0x051b, B:114:0x051e, B:119:0x0538, B:121:0x05f8, B:122:0x0605, B:124:0x060b, B:127:0x061f, B:129:0x0627, B:130:0x0630, B:132:0x0636, B:135:0x0646, B:137:0x064e, B:138:0x0657, B:140:0x065d, B:143:0x066d, B:145:0x0675, B:146:0x067c, B:148:0x0682, B:151:0x0690, B:153:0x069b, B:155:0x06a5, B:156:0x0734, B:159:0x0744, B:161:0x074a, B:163:0x0754, B:165:0x0757, B:170:0x077c, B:172:0x082e, B:173:0x083b, B:175:0x0841, B:178:0x0855, B:180:0x085d, B:181:0x0866, B:183:0x086c, B:186:0x087c, B:188:0x0884, B:189:0x088d, B:191:0x0893, B:194:0x08a3, B:196:0x08ab, B:197:0x08b2, B:199:0x08b8, B:202:0x08c6, B:204:0x08d3, B:206:0x08db, B:207:0x0959, B:210:0x0969, B:212:0x096f, B:214:0x0979, B:216:0x097c, B:220:0x0997, B:222:0x09d6, B:223:0x09df, B:225:0x09e5, B:228:0x09f5, B:230:0x09fd, B:231:0x0a06, B:233:0x0a0c, B:236:0x0a1c, B:238:0x0a24, B:239:0x0a2b, B:241:0x0a31, B:244:0x0a3f, B:246:0x0a47, B:247:0x0a4e, B:249:0x0a54, B:252:0x0a62, B:255:0x0a7c, B:257:0x0a82, B:259:0x0a8c, B:261:0x0a8f, B:264:0x0a9c, B:266:0x0aa5, B:269:0x0aae, B:271:0x0ab4, B:273:0x0abe, B:275:0x0ac6, B:276:0x0ac9, B:277:0x0add, B:279:0x0ae6, B:280:0x0afe, B:282:0x0b03, B:283:0x0b21, B:285:0x0b4b, B:288:0x0b8f, B:290:0x0b95, B:294:0x0ba3, B:295:0x0bc1, B:298:0x0bce, B:300:0x0bda, B:302:0x0be7, B:303:0x0beb, B:304:0x0bf0, B:306:0x0bf9, B:307:0x0c02, B:309:0x0c66, B:311:0x0c6e, B:313:0x0c85, B:318:0x0bc8, B:326:0x0940, B:328:0x094c, B:334:0x0721, B:336:0x072b, B:342:0x04f5, B:348:0x02e5), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00e2 A[Catch: Exception -> 0x0c98, TRY_ENTER, TryCatch #0 {Exception -> 0x0c98, blocks: (B:3:0x0004, B:5:0x0073, B:8:0x008d, B:10:0x0099, B:14:0x00e2, B:16:0x0189, B:17:0x0196, B:19:0x019c, B:22:0x01b0, B:24:0x01b8, B:25:0x01c1, B:27:0x01c7, B:30:0x01d7, B:32:0x01df, B:33:0x01e8, B:35:0x01ee, B:38:0x01fe, B:40:0x0206, B:41:0x020d, B:43:0x0213, B:46:0x0221, B:48:0x022a, B:51:0x02d2, B:53:0x02d8, B:56:0x02fb, B:59:0x0305, B:61:0x030b, B:63:0x0317, B:65:0x031a, B:70:0x033b, B:72:0x03e1, B:73:0x03ee, B:75:0x03f4, B:78:0x0408, B:80:0x0410, B:81:0x0419, B:83:0x041f, B:86:0x042f, B:88:0x0437, B:89:0x0440, B:91:0x0446, B:94:0x0456, B:96:0x045e, B:97:0x0465, B:99:0x046b, B:102:0x0479, B:104:0x0484, B:105:0x0501, B:108:0x050b, B:110:0x0511, B:112:0x051b, B:114:0x051e, B:119:0x0538, B:121:0x05f8, B:122:0x0605, B:124:0x060b, B:127:0x061f, B:129:0x0627, B:130:0x0630, B:132:0x0636, B:135:0x0646, B:137:0x064e, B:138:0x0657, B:140:0x065d, B:143:0x066d, B:145:0x0675, B:146:0x067c, B:148:0x0682, B:151:0x0690, B:153:0x069b, B:155:0x06a5, B:156:0x0734, B:159:0x0744, B:161:0x074a, B:163:0x0754, B:165:0x0757, B:170:0x077c, B:172:0x082e, B:173:0x083b, B:175:0x0841, B:178:0x0855, B:180:0x085d, B:181:0x0866, B:183:0x086c, B:186:0x087c, B:188:0x0884, B:189:0x088d, B:191:0x0893, B:194:0x08a3, B:196:0x08ab, B:197:0x08b2, B:199:0x08b8, B:202:0x08c6, B:204:0x08d3, B:206:0x08db, B:207:0x0959, B:210:0x0969, B:212:0x096f, B:214:0x0979, B:216:0x097c, B:220:0x0997, B:222:0x09d6, B:223:0x09df, B:225:0x09e5, B:228:0x09f5, B:230:0x09fd, B:231:0x0a06, B:233:0x0a0c, B:236:0x0a1c, B:238:0x0a24, B:239:0x0a2b, B:241:0x0a31, B:244:0x0a3f, B:246:0x0a47, B:247:0x0a4e, B:249:0x0a54, B:252:0x0a62, B:255:0x0a7c, B:257:0x0a82, B:259:0x0a8c, B:261:0x0a8f, B:264:0x0a9c, B:266:0x0aa5, B:269:0x0aae, B:271:0x0ab4, B:273:0x0abe, B:275:0x0ac6, B:276:0x0ac9, B:277:0x0add, B:279:0x0ae6, B:280:0x0afe, B:282:0x0b03, B:283:0x0b21, B:285:0x0b4b, B:288:0x0b8f, B:290:0x0b95, B:294:0x0ba3, B:295:0x0bc1, B:298:0x0bce, B:300:0x0bda, B:302:0x0be7, B:303:0x0beb, B:304:0x0bf0, B:306:0x0bf9, B:307:0x0c02, B:309:0x0c66, B:311:0x0c6e, B:313:0x0c85, B:318:0x0bc8, B:326:0x0940, B:328:0x094c, B:334:0x0721, B:336:0x072b, B:342:0x04f5, B:348:0x02e5), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0743  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x077c A[Catch: Exception -> 0x0c98, TryCatch #0 {Exception -> 0x0c98, blocks: (B:3:0x0004, B:5:0x0073, B:8:0x008d, B:10:0x0099, B:14:0x00e2, B:16:0x0189, B:17:0x0196, B:19:0x019c, B:22:0x01b0, B:24:0x01b8, B:25:0x01c1, B:27:0x01c7, B:30:0x01d7, B:32:0x01df, B:33:0x01e8, B:35:0x01ee, B:38:0x01fe, B:40:0x0206, B:41:0x020d, B:43:0x0213, B:46:0x0221, B:48:0x022a, B:51:0x02d2, B:53:0x02d8, B:56:0x02fb, B:59:0x0305, B:61:0x030b, B:63:0x0317, B:65:0x031a, B:70:0x033b, B:72:0x03e1, B:73:0x03ee, B:75:0x03f4, B:78:0x0408, B:80:0x0410, B:81:0x0419, B:83:0x041f, B:86:0x042f, B:88:0x0437, B:89:0x0440, B:91:0x0446, B:94:0x0456, B:96:0x045e, B:97:0x0465, B:99:0x046b, B:102:0x0479, B:104:0x0484, B:105:0x0501, B:108:0x050b, B:110:0x0511, B:112:0x051b, B:114:0x051e, B:119:0x0538, B:121:0x05f8, B:122:0x0605, B:124:0x060b, B:127:0x061f, B:129:0x0627, B:130:0x0630, B:132:0x0636, B:135:0x0646, B:137:0x064e, B:138:0x0657, B:140:0x065d, B:143:0x066d, B:145:0x0675, B:146:0x067c, B:148:0x0682, B:151:0x0690, B:153:0x069b, B:155:0x06a5, B:156:0x0734, B:159:0x0744, B:161:0x074a, B:163:0x0754, B:165:0x0757, B:170:0x077c, B:172:0x082e, B:173:0x083b, B:175:0x0841, B:178:0x0855, B:180:0x085d, B:181:0x0866, B:183:0x086c, B:186:0x087c, B:188:0x0884, B:189:0x088d, B:191:0x0893, B:194:0x08a3, B:196:0x08ab, B:197:0x08b2, B:199:0x08b8, B:202:0x08c6, B:204:0x08d3, B:206:0x08db, B:207:0x0959, B:210:0x0969, B:212:0x096f, B:214:0x0979, B:216:0x097c, B:220:0x0997, B:222:0x09d6, B:223:0x09df, B:225:0x09e5, B:228:0x09f5, B:230:0x09fd, B:231:0x0a06, B:233:0x0a0c, B:236:0x0a1c, B:238:0x0a24, B:239:0x0a2b, B:241:0x0a31, B:244:0x0a3f, B:246:0x0a47, B:247:0x0a4e, B:249:0x0a54, B:252:0x0a62, B:255:0x0a7c, B:257:0x0a82, B:259:0x0a8c, B:261:0x0a8f, B:264:0x0a9c, B:266:0x0aa5, B:269:0x0aae, B:271:0x0ab4, B:273:0x0abe, B:275:0x0ac6, B:276:0x0ac9, B:277:0x0add, B:279:0x0ae6, B:280:0x0afe, B:282:0x0b03, B:283:0x0b21, B:285:0x0b4b, B:288:0x0b8f, B:290:0x0b95, B:294:0x0ba3, B:295:0x0bc1, B:298:0x0bce, B:300:0x0bda, B:302:0x0be7, B:303:0x0beb, B:304:0x0bf0, B:306:0x0bf9, B:307:0x0c02, B:309:0x0c66, B:311:0x0c6e, B:313:0x0c85, B:318:0x0bc8, B:326:0x0940, B:328:0x094c, B:334:0x0721, B:336:0x072b, B:342:0x04f5, B:348:0x02e5), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0968  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0997 A[Catch: Exception -> 0x0c98, TryCatch #0 {Exception -> 0x0c98, blocks: (B:3:0x0004, B:5:0x0073, B:8:0x008d, B:10:0x0099, B:14:0x00e2, B:16:0x0189, B:17:0x0196, B:19:0x019c, B:22:0x01b0, B:24:0x01b8, B:25:0x01c1, B:27:0x01c7, B:30:0x01d7, B:32:0x01df, B:33:0x01e8, B:35:0x01ee, B:38:0x01fe, B:40:0x0206, B:41:0x020d, B:43:0x0213, B:46:0x0221, B:48:0x022a, B:51:0x02d2, B:53:0x02d8, B:56:0x02fb, B:59:0x0305, B:61:0x030b, B:63:0x0317, B:65:0x031a, B:70:0x033b, B:72:0x03e1, B:73:0x03ee, B:75:0x03f4, B:78:0x0408, B:80:0x0410, B:81:0x0419, B:83:0x041f, B:86:0x042f, B:88:0x0437, B:89:0x0440, B:91:0x0446, B:94:0x0456, B:96:0x045e, B:97:0x0465, B:99:0x046b, B:102:0x0479, B:104:0x0484, B:105:0x0501, B:108:0x050b, B:110:0x0511, B:112:0x051b, B:114:0x051e, B:119:0x0538, B:121:0x05f8, B:122:0x0605, B:124:0x060b, B:127:0x061f, B:129:0x0627, B:130:0x0630, B:132:0x0636, B:135:0x0646, B:137:0x064e, B:138:0x0657, B:140:0x065d, B:143:0x066d, B:145:0x0675, B:146:0x067c, B:148:0x0682, B:151:0x0690, B:153:0x069b, B:155:0x06a5, B:156:0x0734, B:159:0x0744, B:161:0x074a, B:163:0x0754, B:165:0x0757, B:170:0x077c, B:172:0x082e, B:173:0x083b, B:175:0x0841, B:178:0x0855, B:180:0x085d, B:181:0x0866, B:183:0x086c, B:186:0x087c, B:188:0x0884, B:189:0x088d, B:191:0x0893, B:194:0x08a3, B:196:0x08ab, B:197:0x08b2, B:199:0x08b8, B:202:0x08c6, B:204:0x08d3, B:206:0x08db, B:207:0x0959, B:210:0x0969, B:212:0x096f, B:214:0x0979, B:216:0x097c, B:220:0x0997, B:222:0x09d6, B:223:0x09df, B:225:0x09e5, B:228:0x09f5, B:230:0x09fd, B:231:0x0a06, B:233:0x0a0c, B:236:0x0a1c, B:238:0x0a24, B:239:0x0a2b, B:241:0x0a31, B:244:0x0a3f, B:246:0x0a47, B:247:0x0a4e, B:249:0x0a54, B:252:0x0a62, B:255:0x0a7c, B:257:0x0a82, B:259:0x0a8c, B:261:0x0a8f, B:264:0x0a9c, B:266:0x0aa5, B:269:0x0aae, B:271:0x0ab4, B:273:0x0abe, B:275:0x0ac6, B:276:0x0ac9, B:277:0x0add, B:279:0x0ae6, B:280:0x0afe, B:282:0x0b03, B:283:0x0b21, B:285:0x0b4b, B:288:0x0b8f, B:290:0x0b95, B:294:0x0ba3, B:295:0x0bc1, B:298:0x0bce, B:300:0x0bda, B:302:0x0be7, B:303:0x0beb, B:304:0x0bf0, B:306:0x0bf9, B:307:0x0c02, B:309:0x0c66, B:311:0x0c6e, B:313:0x0c85, B:318:0x0bc8, B:326:0x0940, B:328:0x094c, B:334:0x0721, B:336:0x072b, B:342:0x04f5, B:348:0x02e5), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0aa5 A[Catch: Exception -> 0x0c98, TryCatch #0 {Exception -> 0x0c98, blocks: (B:3:0x0004, B:5:0x0073, B:8:0x008d, B:10:0x0099, B:14:0x00e2, B:16:0x0189, B:17:0x0196, B:19:0x019c, B:22:0x01b0, B:24:0x01b8, B:25:0x01c1, B:27:0x01c7, B:30:0x01d7, B:32:0x01df, B:33:0x01e8, B:35:0x01ee, B:38:0x01fe, B:40:0x0206, B:41:0x020d, B:43:0x0213, B:46:0x0221, B:48:0x022a, B:51:0x02d2, B:53:0x02d8, B:56:0x02fb, B:59:0x0305, B:61:0x030b, B:63:0x0317, B:65:0x031a, B:70:0x033b, B:72:0x03e1, B:73:0x03ee, B:75:0x03f4, B:78:0x0408, B:80:0x0410, B:81:0x0419, B:83:0x041f, B:86:0x042f, B:88:0x0437, B:89:0x0440, B:91:0x0446, B:94:0x0456, B:96:0x045e, B:97:0x0465, B:99:0x046b, B:102:0x0479, B:104:0x0484, B:105:0x0501, B:108:0x050b, B:110:0x0511, B:112:0x051b, B:114:0x051e, B:119:0x0538, B:121:0x05f8, B:122:0x0605, B:124:0x060b, B:127:0x061f, B:129:0x0627, B:130:0x0630, B:132:0x0636, B:135:0x0646, B:137:0x064e, B:138:0x0657, B:140:0x065d, B:143:0x066d, B:145:0x0675, B:146:0x067c, B:148:0x0682, B:151:0x0690, B:153:0x069b, B:155:0x06a5, B:156:0x0734, B:159:0x0744, B:161:0x074a, B:163:0x0754, B:165:0x0757, B:170:0x077c, B:172:0x082e, B:173:0x083b, B:175:0x0841, B:178:0x0855, B:180:0x085d, B:181:0x0866, B:183:0x086c, B:186:0x087c, B:188:0x0884, B:189:0x088d, B:191:0x0893, B:194:0x08a3, B:196:0x08ab, B:197:0x08b2, B:199:0x08b8, B:202:0x08c6, B:204:0x08d3, B:206:0x08db, B:207:0x0959, B:210:0x0969, B:212:0x096f, B:214:0x0979, B:216:0x097c, B:220:0x0997, B:222:0x09d6, B:223:0x09df, B:225:0x09e5, B:228:0x09f5, B:230:0x09fd, B:231:0x0a06, B:233:0x0a0c, B:236:0x0a1c, B:238:0x0a24, B:239:0x0a2b, B:241:0x0a31, B:244:0x0a3f, B:246:0x0a47, B:247:0x0a4e, B:249:0x0a54, B:252:0x0a62, B:255:0x0a7c, B:257:0x0a82, B:259:0x0a8c, B:261:0x0a8f, B:264:0x0a9c, B:266:0x0aa5, B:269:0x0aae, B:271:0x0ab4, B:273:0x0abe, B:275:0x0ac6, B:276:0x0ac9, B:277:0x0add, B:279:0x0ae6, B:280:0x0afe, B:282:0x0b03, B:283:0x0b21, B:285:0x0b4b, B:288:0x0b8f, B:290:0x0b95, B:294:0x0ba3, B:295:0x0bc1, B:298:0x0bce, B:300:0x0bda, B:302:0x0be7, B:303:0x0beb, B:304:0x0bf0, B:306:0x0bf9, B:307:0x0c02, B:309:0x0c66, B:311:0x0c6e, B:313:0x0c85, B:318:0x0bc8, B:326:0x0940, B:328:0x094c, B:334:0x0721, B:336:0x072b, B:342:0x04f5, B:348:0x02e5), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0ae6 A[Catch: Exception -> 0x0c98, TryCatch #0 {Exception -> 0x0c98, blocks: (B:3:0x0004, B:5:0x0073, B:8:0x008d, B:10:0x0099, B:14:0x00e2, B:16:0x0189, B:17:0x0196, B:19:0x019c, B:22:0x01b0, B:24:0x01b8, B:25:0x01c1, B:27:0x01c7, B:30:0x01d7, B:32:0x01df, B:33:0x01e8, B:35:0x01ee, B:38:0x01fe, B:40:0x0206, B:41:0x020d, B:43:0x0213, B:46:0x0221, B:48:0x022a, B:51:0x02d2, B:53:0x02d8, B:56:0x02fb, B:59:0x0305, B:61:0x030b, B:63:0x0317, B:65:0x031a, B:70:0x033b, B:72:0x03e1, B:73:0x03ee, B:75:0x03f4, B:78:0x0408, B:80:0x0410, B:81:0x0419, B:83:0x041f, B:86:0x042f, B:88:0x0437, B:89:0x0440, B:91:0x0446, B:94:0x0456, B:96:0x045e, B:97:0x0465, B:99:0x046b, B:102:0x0479, B:104:0x0484, B:105:0x0501, B:108:0x050b, B:110:0x0511, B:112:0x051b, B:114:0x051e, B:119:0x0538, B:121:0x05f8, B:122:0x0605, B:124:0x060b, B:127:0x061f, B:129:0x0627, B:130:0x0630, B:132:0x0636, B:135:0x0646, B:137:0x064e, B:138:0x0657, B:140:0x065d, B:143:0x066d, B:145:0x0675, B:146:0x067c, B:148:0x0682, B:151:0x0690, B:153:0x069b, B:155:0x06a5, B:156:0x0734, B:159:0x0744, B:161:0x074a, B:163:0x0754, B:165:0x0757, B:170:0x077c, B:172:0x082e, B:173:0x083b, B:175:0x0841, B:178:0x0855, B:180:0x085d, B:181:0x0866, B:183:0x086c, B:186:0x087c, B:188:0x0884, B:189:0x088d, B:191:0x0893, B:194:0x08a3, B:196:0x08ab, B:197:0x08b2, B:199:0x08b8, B:202:0x08c6, B:204:0x08d3, B:206:0x08db, B:207:0x0959, B:210:0x0969, B:212:0x096f, B:214:0x0979, B:216:0x097c, B:220:0x0997, B:222:0x09d6, B:223:0x09df, B:225:0x09e5, B:228:0x09f5, B:230:0x09fd, B:231:0x0a06, B:233:0x0a0c, B:236:0x0a1c, B:238:0x0a24, B:239:0x0a2b, B:241:0x0a31, B:244:0x0a3f, B:246:0x0a47, B:247:0x0a4e, B:249:0x0a54, B:252:0x0a62, B:255:0x0a7c, B:257:0x0a82, B:259:0x0a8c, B:261:0x0a8f, B:264:0x0a9c, B:266:0x0aa5, B:269:0x0aae, B:271:0x0ab4, B:273:0x0abe, B:275:0x0ac6, B:276:0x0ac9, B:277:0x0add, B:279:0x0ae6, B:280:0x0afe, B:282:0x0b03, B:283:0x0b21, B:285:0x0b4b, B:288:0x0b8f, B:290:0x0b95, B:294:0x0ba3, B:295:0x0bc1, B:298:0x0bce, B:300:0x0bda, B:302:0x0be7, B:303:0x0beb, B:304:0x0bf0, B:306:0x0bf9, B:307:0x0c02, B:309:0x0c66, B:311:0x0c6e, B:313:0x0c85, B:318:0x0bc8, B:326:0x0940, B:328:0x094c, B:334:0x0721, B:336:0x072b, B:342:0x04f5, B:348:0x02e5), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0b03 A[Catch: Exception -> 0x0c98, TryCatch #0 {Exception -> 0x0c98, blocks: (B:3:0x0004, B:5:0x0073, B:8:0x008d, B:10:0x0099, B:14:0x00e2, B:16:0x0189, B:17:0x0196, B:19:0x019c, B:22:0x01b0, B:24:0x01b8, B:25:0x01c1, B:27:0x01c7, B:30:0x01d7, B:32:0x01df, B:33:0x01e8, B:35:0x01ee, B:38:0x01fe, B:40:0x0206, B:41:0x020d, B:43:0x0213, B:46:0x0221, B:48:0x022a, B:51:0x02d2, B:53:0x02d8, B:56:0x02fb, B:59:0x0305, B:61:0x030b, B:63:0x0317, B:65:0x031a, B:70:0x033b, B:72:0x03e1, B:73:0x03ee, B:75:0x03f4, B:78:0x0408, B:80:0x0410, B:81:0x0419, B:83:0x041f, B:86:0x042f, B:88:0x0437, B:89:0x0440, B:91:0x0446, B:94:0x0456, B:96:0x045e, B:97:0x0465, B:99:0x046b, B:102:0x0479, B:104:0x0484, B:105:0x0501, B:108:0x050b, B:110:0x0511, B:112:0x051b, B:114:0x051e, B:119:0x0538, B:121:0x05f8, B:122:0x0605, B:124:0x060b, B:127:0x061f, B:129:0x0627, B:130:0x0630, B:132:0x0636, B:135:0x0646, B:137:0x064e, B:138:0x0657, B:140:0x065d, B:143:0x066d, B:145:0x0675, B:146:0x067c, B:148:0x0682, B:151:0x0690, B:153:0x069b, B:155:0x06a5, B:156:0x0734, B:159:0x0744, B:161:0x074a, B:163:0x0754, B:165:0x0757, B:170:0x077c, B:172:0x082e, B:173:0x083b, B:175:0x0841, B:178:0x0855, B:180:0x085d, B:181:0x0866, B:183:0x086c, B:186:0x087c, B:188:0x0884, B:189:0x088d, B:191:0x0893, B:194:0x08a3, B:196:0x08ab, B:197:0x08b2, B:199:0x08b8, B:202:0x08c6, B:204:0x08d3, B:206:0x08db, B:207:0x0959, B:210:0x0969, B:212:0x096f, B:214:0x0979, B:216:0x097c, B:220:0x0997, B:222:0x09d6, B:223:0x09df, B:225:0x09e5, B:228:0x09f5, B:230:0x09fd, B:231:0x0a06, B:233:0x0a0c, B:236:0x0a1c, B:238:0x0a24, B:239:0x0a2b, B:241:0x0a31, B:244:0x0a3f, B:246:0x0a47, B:247:0x0a4e, B:249:0x0a54, B:252:0x0a62, B:255:0x0a7c, B:257:0x0a82, B:259:0x0a8c, B:261:0x0a8f, B:264:0x0a9c, B:266:0x0aa5, B:269:0x0aae, B:271:0x0ab4, B:273:0x0abe, B:275:0x0ac6, B:276:0x0ac9, B:277:0x0add, B:279:0x0ae6, B:280:0x0afe, B:282:0x0b03, B:283:0x0b21, B:285:0x0b4b, B:288:0x0b8f, B:290:0x0b95, B:294:0x0ba3, B:295:0x0bc1, B:298:0x0bce, B:300:0x0bda, B:302:0x0be7, B:303:0x0beb, B:304:0x0bf0, B:306:0x0bf9, B:307:0x0c02, B:309:0x0c66, B:311:0x0c6e, B:313:0x0c85, B:318:0x0bc8, B:326:0x0940, B:328:0x094c, B:334:0x0721, B:336:0x072b, B:342:0x04f5, B:348:0x02e5), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0b4b A[Catch: Exception -> 0x0c98, TryCatch #0 {Exception -> 0x0c98, blocks: (B:3:0x0004, B:5:0x0073, B:8:0x008d, B:10:0x0099, B:14:0x00e2, B:16:0x0189, B:17:0x0196, B:19:0x019c, B:22:0x01b0, B:24:0x01b8, B:25:0x01c1, B:27:0x01c7, B:30:0x01d7, B:32:0x01df, B:33:0x01e8, B:35:0x01ee, B:38:0x01fe, B:40:0x0206, B:41:0x020d, B:43:0x0213, B:46:0x0221, B:48:0x022a, B:51:0x02d2, B:53:0x02d8, B:56:0x02fb, B:59:0x0305, B:61:0x030b, B:63:0x0317, B:65:0x031a, B:70:0x033b, B:72:0x03e1, B:73:0x03ee, B:75:0x03f4, B:78:0x0408, B:80:0x0410, B:81:0x0419, B:83:0x041f, B:86:0x042f, B:88:0x0437, B:89:0x0440, B:91:0x0446, B:94:0x0456, B:96:0x045e, B:97:0x0465, B:99:0x046b, B:102:0x0479, B:104:0x0484, B:105:0x0501, B:108:0x050b, B:110:0x0511, B:112:0x051b, B:114:0x051e, B:119:0x0538, B:121:0x05f8, B:122:0x0605, B:124:0x060b, B:127:0x061f, B:129:0x0627, B:130:0x0630, B:132:0x0636, B:135:0x0646, B:137:0x064e, B:138:0x0657, B:140:0x065d, B:143:0x066d, B:145:0x0675, B:146:0x067c, B:148:0x0682, B:151:0x0690, B:153:0x069b, B:155:0x06a5, B:156:0x0734, B:159:0x0744, B:161:0x074a, B:163:0x0754, B:165:0x0757, B:170:0x077c, B:172:0x082e, B:173:0x083b, B:175:0x0841, B:178:0x0855, B:180:0x085d, B:181:0x0866, B:183:0x086c, B:186:0x087c, B:188:0x0884, B:189:0x088d, B:191:0x0893, B:194:0x08a3, B:196:0x08ab, B:197:0x08b2, B:199:0x08b8, B:202:0x08c6, B:204:0x08d3, B:206:0x08db, B:207:0x0959, B:210:0x0969, B:212:0x096f, B:214:0x0979, B:216:0x097c, B:220:0x0997, B:222:0x09d6, B:223:0x09df, B:225:0x09e5, B:228:0x09f5, B:230:0x09fd, B:231:0x0a06, B:233:0x0a0c, B:236:0x0a1c, B:238:0x0a24, B:239:0x0a2b, B:241:0x0a31, B:244:0x0a3f, B:246:0x0a47, B:247:0x0a4e, B:249:0x0a54, B:252:0x0a62, B:255:0x0a7c, B:257:0x0a82, B:259:0x0a8c, B:261:0x0a8f, B:264:0x0a9c, B:266:0x0aa5, B:269:0x0aae, B:271:0x0ab4, B:273:0x0abe, B:275:0x0ac6, B:276:0x0ac9, B:277:0x0add, B:279:0x0ae6, B:280:0x0afe, B:282:0x0b03, B:283:0x0b21, B:285:0x0b4b, B:288:0x0b8f, B:290:0x0b95, B:294:0x0ba3, B:295:0x0bc1, B:298:0x0bce, B:300:0x0bda, B:302:0x0be7, B:303:0x0beb, B:304:0x0bf0, B:306:0x0bf9, B:307:0x0c02, B:309:0x0c66, B:311:0x0c6e, B:313:0x0c85, B:318:0x0bc8, B:326:0x0940, B:328:0x094c, B:334:0x0721, B:336:0x072b, B:342:0x04f5, B:348:0x02e5), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0ba3 A[Catch: Exception -> 0x0c98, TryCatch #0 {Exception -> 0x0c98, blocks: (B:3:0x0004, B:5:0x0073, B:8:0x008d, B:10:0x0099, B:14:0x00e2, B:16:0x0189, B:17:0x0196, B:19:0x019c, B:22:0x01b0, B:24:0x01b8, B:25:0x01c1, B:27:0x01c7, B:30:0x01d7, B:32:0x01df, B:33:0x01e8, B:35:0x01ee, B:38:0x01fe, B:40:0x0206, B:41:0x020d, B:43:0x0213, B:46:0x0221, B:48:0x022a, B:51:0x02d2, B:53:0x02d8, B:56:0x02fb, B:59:0x0305, B:61:0x030b, B:63:0x0317, B:65:0x031a, B:70:0x033b, B:72:0x03e1, B:73:0x03ee, B:75:0x03f4, B:78:0x0408, B:80:0x0410, B:81:0x0419, B:83:0x041f, B:86:0x042f, B:88:0x0437, B:89:0x0440, B:91:0x0446, B:94:0x0456, B:96:0x045e, B:97:0x0465, B:99:0x046b, B:102:0x0479, B:104:0x0484, B:105:0x0501, B:108:0x050b, B:110:0x0511, B:112:0x051b, B:114:0x051e, B:119:0x0538, B:121:0x05f8, B:122:0x0605, B:124:0x060b, B:127:0x061f, B:129:0x0627, B:130:0x0630, B:132:0x0636, B:135:0x0646, B:137:0x064e, B:138:0x0657, B:140:0x065d, B:143:0x066d, B:145:0x0675, B:146:0x067c, B:148:0x0682, B:151:0x0690, B:153:0x069b, B:155:0x06a5, B:156:0x0734, B:159:0x0744, B:161:0x074a, B:163:0x0754, B:165:0x0757, B:170:0x077c, B:172:0x082e, B:173:0x083b, B:175:0x0841, B:178:0x0855, B:180:0x085d, B:181:0x0866, B:183:0x086c, B:186:0x087c, B:188:0x0884, B:189:0x088d, B:191:0x0893, B:194:0x08a3, B:196:0x08ab, B:197:0x08b2, B:199:0x08b8, B:202:0x08c6, B:204:0x08d3, B:206:0x08db, B:207:0x0959, B:210:0x0969, B:212:0x096f, B:214:0x0979, B:216:0x097c, B:220:0x0997, B:222:0x09d6, B:223:0x09df, B:225:0x09e5, B:228:0x09f5, B:230:0x09fd, B:231:0x0a06, B:233:0x0a0c, B:236:0x0a1c, B:238:0x0a24, B:239:0x0a2b, B:241:0x0a31, B:244:0x0a3f, B:246:0x0a47, B:247:0x0a4e, B:249:0x0a54, B:252:0x0a62, B:255:0x0a7c, B:257:0x0a82, B:259:0x0a8c, B:261:0x0a8f, B:264:0x0a9c, B:266:0x0aa5, B:269:0x0aae, B:271:0x0ab4, B:273:0x0abe, B:275:0x0ac6, B:276:0x0ac9, B:277:0x0add, B:279:0x0ae6, B:280:0x0afe, B:282:0x0b03, B:283:0x0b21, B:285:0x0b4b, B:288:0x0b8f, B:290:0x0b95, B:294:0x0ba3, B:295:0x0bc1, B:298:0x0bce, B:300:0x0bda, B:302:0x0be7, B:303:0x0beb, B:304:0x0bf0, B:306:0x0bf9, B:307:0x0c02, B:309:0x0c66, B:311:0x0c6e, B:313:0x0c85, B:318:0x0bc8, B:326:0x0940, B:328:0x094c, B:334:0x0721, B:336:0x072b, B:342:0x04f5, B:348:0x02e5), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0bda A[Catch: Exception -> 0x0c98, TryCatch #0 {Exception -> 0x0c98, blocks: (B:3:0x0004, B:5:0x0073, B:8:0x008d, B:10:0x0099, B:14:0x00e2, B:16:0x0189, B:17:0x0196, B:19:0x019c, B:22:0x01b0, B:24:0x01b8, B:25:0x01c1, B:27:0x01c7, B:30:0x01d7, B:32:0x01df, B:33:0x01e8, B:35:0x01ee, B:38:0x01fe, B:40:0x0206, B:41:0x020d, B:43:0x0213, B:46:0x0221, B:48:0x022a, B:51:0x02d2, B:53:0x02d8, B:56:0x02fb, B:59:0x0305, B:61:0x030b, B:63:0x0317, B:65:0x031a, B:70:0x033b, B:72:0x03e1, B:73:0x03ee, B:75:0x03f4, B:78:0x0408, B:80:0x0410, B:81:0x0419, B:83:0x041f, B:86:0x042f, B:88:0x0437, B:89:0x0440, B:91:0x0446, B:94:0x0456, B:96:0x045e, B:97:0x0465, B:99:0x046b, B:102:0x0479, B:104:0x0484, B:105:0x0501, B:108:0x050b, B:110:0x0511, B:112:0x051b, B:114:0x051e, B:119:0x0538, B:121:0x05f8, B:122:0x0605, B:124:0x060b, B:127:0x061f, B:129:0x0627, B:130:0x0630, B:132:0x0636, B:135:0x0646, B:137:0x064e, B:138:0x0657, B:140:0x065d, B:143:0x066d, B:145:0x0675, B:146:0x067c, B:148:0x0682, B:151:0x0690, B:153:0x069b, B:155:0x06a5, B:156:0x0734, B:159:0x0744, B:161:0x074a, B:163:0x0754, B:165:0x0757, B:170:0x077c, B:172:0x082e, B:173:0x083b, B:175:0x0841, B:178:0x0855, B:180:0x085d, B:181:0x0866, B:183:0x086c, B:186:0x087c, B:188:0x0884, B:189:0x088d, B:191:0x0893, B:194:0x08a3, B:196:0x08ab, B:197:0x08b2, B:199:0x08b8, B:202:0x08c6, B:204:0x08d3, B:206:0x08db, B:207:0x0959, B:210:0x0969, B:212:0x096f, B:214:0x0979, B:216:0x097c, B:220:0x0997, B:222:0x09d6, B:223:0x09df, B:225:0x09e5, B:228:0x09f5, B:230:0x09fd, B:231:0x0a06, B:233:0x0a0c, B:236:0x0a1c, B:238:0x0a24, B:239:0x0a2b, B:241:0x0a31, B:244:0x0a3f, B:246:0x0a47, B:247:0x0a4e, B:249:0x0a54, B:252:0x0a62, B:255:0x0a7c, B:257:0x0a82, B:259:0x0a8c, B:261:0x0a8f, B:264:0x0a9c, B:266:0x0aa5, B:269:0x0aae, B:271:0x0ab4, B:273:0x0abe, B:275:0x0ac6, B:276:0x0ac9, B:277:0x0add, B:279:0x0ae6, B:280:0x0afe, B:282:0x0b03, B:283:0x0b21, B:285:0x0b4b, B:288:0x0b8f, B:290:0x0b95, B:294:0x0ba3, B:295:0x0bc1, B:298:0x0bce, B:300:0x0bda, B:302:0x0be7, B:303:0x0beb, B:304:0x0bf0, B:306:0x0bf9, B:307:0x0c02, B:309:0x0c66, B:311:0x0c6e, B:313:0x0c85, B:318:0x0bc8, B:326:0x0940, B:328:0x094c, B:334:0x0721, B:336:0x072b, B:342:0x04f5, B:348:0x02e5), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0bf9 A[Catch: Exception -> 0x0c98, TryCatch #0 {Exception -> 0x0c98, blocks: (B:3:0x0004, B:5:0x0073, B:8:0x008d, B:10:0x0099, B:14:0x00e2, B:16:0x0189, B:17:0x0196, B:19:0x019c, B:22:0x01b0, B:24:0x01b8, B:25:0x01c1, B:27:0x01c7, B:30:0x01d7, B:32:0x01df, B:33:0x01e8, B:35:0x01ee, B:38:0x01fe, B:40:0x0206, B:41:0x020d, B:43:0x0213, B:46:0x0221, B:48:0x022a, B:51:0x02d2, B:53:0x02d8, B:56:0x02fb, B:59:0x0305, B:61:0x030b, B:63:0x0317, B:65:0x031a, B:70:0x033b, B:72:0x03e1, B:73:0x03ee, B:75:0x03f4, B:78:0x0408, B:80:0x0410, B:81:0x0419, B:83:0x041f, B:86:0x042f, B:88:0x0437, B:89:0x0440, B:91:0x0446, B:94:0x0456, B:96:0x045e, B:97:0x0465, B:99:0x046b, B:102:0x0479, B:104:0x0484, B:105:0x0501, B:108:0x050b, B:110:0x0511, B:112:0x051b, B:114:0x051e, B:119:0x0538, B:121:0x05f8, B:122:0x0605, B:124:0x060b, B:127:0x061f, B:129:0x0627, B:130:0x0630, B:132:0x0636, B:135:0x0646, B:137:0x064e, B:138:0x0657, B:140:0x065d, B:143:0x066d, B:145:0x0675, B:146:0x067c, B:148:0x0682, B:151:0x0690, B:153:0x069b, B:155:0x06a5, B:156:0x0734, B:159:0x0744, B:161:0x074a, B:163:0x0754, B:165:0x0757, B:170:0x077c, B:172:0x082e, B:173:0x083b, B:175:0x0841, B:178:0x0855, B:180:0x085d, B:181:0x0866, B:183:0x086c, B:186:0x087c, B:188:0x0884, B:189:0x088d, B:191:0x0893, B:194:0x08a3, B:196:0x08ab, B:197:0x08b2, B:199:0x08b8, B:202:0x08c6, B:204:0x08d3, B:206:0x08db, B:207:0x0959, B:210:0x0969, B:212:0x096f, B:214:0x0979, B:216:0x097c, B:220:0x0997, B:222:0x09d6, B:223:0x09df, B:225:0x09e5, B:228:0x09f5, B:230:0x09fd, B:231:0x0a06, B:233:0x0a0c, B:236:0x0a1c, B:238:0x0a24, B:239:0x0a2b, B:241:0x0a31, B:244:0x0a3f, B:246:0x0a47, B:247:0x0a4e, B:249:0x0a54, B:252:0x0a62, B:255:0x0a7c, B:257:0x0a82, B:259:0x0a8c, B:261:0x0a8f, B:264:0x0a9c, B:266:0x0aa5, B:269:0x0aae, B:271:0x0ab4, B:273:0x0abe, B:275:0x0ac6, B:276:0x0ac9, B:277:0x0add, B:279:0x0ae6, B:280:0x0afe, B:282:0x0b03, B:283:0x0b21, B:285:0x0b4b, B:288:0x0b8f, B:290:0x0b95, B:294:0x0ba3, B:295:0x0bc1, B:298:0x0bce, B:300:0x0bda, B:302:0x0be7, B:303:0x0beb, B:304:0x0bf0, B:306:0x0bf9, B:307:0x0c02, B:309:0x0c66, B:311:0x0c6e, B:313:0x0c85, B:318:0x0bc8, B:326:0x0940, B:328:0x094c, B:334:0x0721, B:336:0x072b, B:342:0x04f5, B:348:0x02e5), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:313:0x0c85 A[Catch: Exception -> 0x0c98, TRY_LEAVE, TryCatch #0 {Exception -> 0x0c98, blocks: (B:3:0x0004, B:5:0x0073, B:8:0x008d, B:10:0x0099, B:14:0x00e2, B:16:0x0189, B:17:0x0196, B:19:0x019c, B:22:0x01b0, B:24:0x01b8, B:25:0x01c1, B:27:0x01c7, B:30:0x01d7, B:32:0x01df, B:33:0x01e8, B:35:0x01ee, B:38:0x01fe, B:40:0x0206, B:41:0x020d, B:43:0x0213, B:46:0x0221, B:48:0x022a, B:51:0x02d2, B:53:0x02d8, B:56:0x02fb, B:59:0x0305, B:61:0x030b, B:63:0x0317, B:65:0x031a, B:70:0x033b, B:72:0x03e1, B:73:0x03ee, B:75:0x03f4, B:78:0x0408, B:80:0x0410, B:81:0x0419, B:83:0x041f, B:86:0x042f, B:88:0x0437, B:89:0x0440, B:91:0x0446, B:94:0x0456, B:96:0x045e, B:97:0x0465, B:99:0x046b, B:102:0x0479, B:104:0x0484, B:105:0x0501, B:108:0x050b, B:110:0x0511, B:112:0x051b, B:114:0x051e, B:119:0x0538, B:121:0x05f8, B:122:0x0605, B:124:0x060b, B:127:0x061f, B:129:0x0627, B:130:0x0630, B:132:0x0636, B:135:0x0646, B:137:0x064e, B:138:0x0657, B:140:0x065d, B:143:0x066d, B:145:0x0675, B:146:0x067c, B:148:0x0682, B:151:0x0690, B:153:0x069b, B:155:0x06a5, B:156:0x0734, B:159:0x0744, B:161:0x074a, B:163:0x0754, B:165:0x0757, B:170:0x077c, B:172:0x082e, B:173:0x083b, B:175:0x0841, B:178:0x0855, B:180:0x085d, B:181:0x0866, B:183:0x086c, B:186:0x087c, B:188:0x0884, B:189:0x088d, B:191:0x0893, B:194:0x08a3, B:196:0x08ab, B:197:0x08b2, B:199:0x08b8, B:202:0x08c6, B:204:0x08d3, B:206:0x08db, B:207:0x0959, B:210:0x0969, B:212:0x096f, B:214:0x0979, B:216:0x097c, B:220:0x0997, B:222:0x09d6, B:223:0x09df, B:225:0x09e5, B:228:0x09f5, B:230:0x09fd, B:231:0x0a06, B:233:0x0a0c, B:236:0x0a1c, B:238:0x0a24, B:239:0x0a2b, B:241:0x0a31, B:244:0x0a3f, B:246:0x0a47, B:247:0x0a4e, B:249:0x0a54, B:252:0x0a62, B:255:0x0a7c, B:257:0x0a82, B:259:0x0a8c, B:261:0x0a8f, B:264:0x0a9c, B:266:0x0aa5, B:269:0x0aae, B:271:0x0ab4, B:273:0x0abe, B:275:0x0ac6, B:276:0x0ac9, B:277:0x0add, B:279:0x0ae6, B:280:0x0afe, B:282:0x0b03, B:283:0x0b21, B:285:0x0b4b, B:288:0x0b8f, B:290:0x0b95, B:294:0x0ba3, B:295:0x0bc1, B:298:0x0bce, B:300:0x0bda, B:302:0x0be7, B:303:0x0beb, B:304:0x0bf0, B:306:0x0bf9, B:307:0x0c02, B:309:0x0c66, B:311:0x0c6e, B:313:0x0c85, B:318:0x0bc8, B:326:0x0940, B:328:0x094c, B:334:0x0721, B:336:0x072b, B:342:0x04f5, B:348:0x02e5), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:317:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0bc8 A[Catch: Exception -> 0x0c98, TryCatch #0 {Exception -> 0x0c98, blocks: (B:3:0x0004, B:5:0x0073, B:8:0x008d, B:10:0x0099, B:14:0x00e2, B:16:0x0189, B:17:0x0196, B:19:0x019c, B:22:0x01b0, B:24:0x01b8, B:25:0x01c1, B:27:0x01c7, B:30:0x01d7, B:32:0x01df, B:33:0x01e8, B:35:0x01ee, B:38:0x01fe, B:40:0x0206, B:41:0x020d, B:43:0x0213, B:46:0x0221, B:48:0x022a, B:51:0x02d2, B:53:0x02d8, B:56:0x02fb, B:59:0x0305, B:61:0x030b, B:63:0x0317, B:65:0x031a, B:70:0x033b, B:72:0x03e1, B:73:0x03ee, B:75:0x03f4, B:78:0x0408, B:80:0x0410, B:81:0x0419, B:83:0x041f, B:86:0x042f, B:88:0x0437, B:89:0x0440, B:91:0x0446, B:94:0x0456, B:96:0x045e, B:97:0x0465, B:99:0x046b, B:102:0x0479, B:104:0x0484, B:105:0x0501, B:108:0x050b, B:110:0x0511, B:112:0x051b, B:114:0x051e, B:119:0x0538, B:121:0x05f8, B:122:0x0605, B:124:0x060b, B:127:0x061f, B:129:0x0627, B:130:0x0630, B:132:0x0636, B:135:0x0646, B:137:0x064e, B:138:0x0657, B:140:0x065d, B:143:0x066d, B:145:0x0675, B:146:0x067c, B:148:0x0682, B:151:0x0690, B:153:0x069b, B:155:0x06a5, B:156:0x0734, B:159:0x0744, B:161:0x074a, B:163:0x0754, B:165:0x0757, B:170:0x077c, B:172:0x082e, B:173:0x083b, B:175:0x0841, B:178:0x0855, B:180:0x085d, B:181:0x0866, B:183:0x086c, B:186:0x087c, B:188:0x0884, B:189:0x088d, B:191:0x0893, B:194:0x08a3, B:196:0x08ab, B:197:0x08b2, B:199:0x08b8, B:202:0x08c6, B:204:0x08d3, B:206:0x08db, B:207:0x0959, B:210:0x0969, B:212:0x096f, B:214:0x0979, B:216:0x097c, B:220:0x0997, B:222:0x09d6, B:223:0x09df, B:225:0x09e5, B:228:0x09f5, B:230:0x09fd, B:231:0x0a06, B:233:0x0a0c, B:236:0x0a1c, B:238:0x0a24, B:239:0x0a2b, B:241:0x0a31, B:244:0x0a3f, B:246:0x0a47, B:247:0x0a4e, B:249:0x0a54, B:252:0x0a62, B:255:0x0a7c, B:257:0x0a82, B:259:0x0a8c, B:261:0x0a8f, B:264:0x0a9c, B:266:0x0aa5, B:269:0x0aae, B:271:0x0ab4, B:273:0x0abe, B:275:0x0ac6, B:276:0x0ac9, B:277:0x0add, B:279:0x0ae6, B:280:0x0afe, B:282:0x0b03, B:283:0x0b21, B:285:0x0b4b, B:288:0x0b8f, B:290:0x0b95, B:294:0x0ba3, B:295:0x0bc1, B:298:0x0bce, B:300:0x0bda, B:302:0x0be7, B:303:0x0beb, B:304:0x0bf0, B:306:0x0bf9, B:307:0x0c02, B:309:0x0c66, B:311:0x0c6e, B:313:0x0c85, B:318:0x0bc8, B:326:0x0940, B:328:0x094c, B:334:0x0721, B:336:0x072b, B:342:0x04f5, B:348:0x02e5), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0bbf  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0afb  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x0a92  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x097f  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x075c  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x0523  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x033b A[Catch: Exception -> 0x0c98, TryCatch #0 {Exception -> 0x0c98, blocks: (B:3:0x0004, B:5:0x0073, B:8:0x008d, B:10:0x0099, B:14:0x00e2, B:16:0x0189, B:17:0x0196, B:19:0x019c, B:22:0x01b0, B:24:0x01b8, B:25:0x01c1, B:27:0x01c7, B:30:0x01d7, B:32:0x01df, B:33:0x01e8, B:35:0x01ee, B:38:0x01fe, B:40:0x0206, B:41:0x020d, B:43:0x0213, B:46:0x0221, B:48:0x022a, B:51:0x02d2, B:53:0x02d8, B:56:0x02fb, B:59:0x0305, B:61:0x030b, B:63:0x0317, B:65:0x031a, B:70:0x033b, B:72:0x03e1, B:73:0x03ee, B:75:0x03f4, B:78:0x0408, B:80:0x0410, B:81:0x0419, B:83:0x041f, B:86:0x042f, B:88:0x0437, B:89:0x0440, B:91:0x0446, B:94:0x0456, B:96:0x045e, B:97:0x0465, B:99:0x046b, B:102:0x0479, B:104:0x0484, B:105:0x0501, B:108:0x050b, B:110:0x0511, B:112:0x051b, B:114:0x051e, B:119:0x0538, B:121:0x05f8, B:122:0x0605, B:124:0x060b, B:127:0x061f, B:129:0x0627, B:130:0x0630, B:132:0x0636, B:135:0x0646, B:137:0x064e, B:138:0x0657, B:140:0x065d, B:143:0x066d, B:145:0x0675, B:146:0x067c, B:148:0x0682, B:151:0x0690, B:153:0x069b, B:155:0x06a5, B:156:0x0734, B:159:0x0744, B:161:0x074a, B:163:0x0754, B:165:0x0757, B:170:0x077c, B:172:0x082e, B:173:0x083b, B:175:0x0841, B:178:0x0855, B:180:0x085d, B:181:0x0866, B:183:0x086c, B:186:0x087c, B:188:0x0884, B:189:0x088d, B:191:0x0893, B:194:0x08a3, B:196:0x08ab, B:197:0x08b2, B:199:0x08b8, B:202:0x08c6, B:204:0x08d3, B:206:0x08db, B:207:0x0959, B:210:0x0969, B:212:0x096f, B:214:0x0979, B:216:0x097c, B:220:0x0997, B:222:0x09d6, B:223:0x09df, B:225:0x09e5, B:228:0x09f5, B:230:0x09fd, B:231:0x0a06, B:233:0x0a0c, B:236:0x0a1c, B:238:0x0a24, B:239:0x0a2b, B:241:0x0a31, B:244:0x0a3f, B:246:0x0a47, B:247:0x0a4e, B:249:0x0a54, B:252:0x0a62, B:255:0x0a7c, B:257:0x0a82, B:259:0x0a8c, B:261:0x0a8f, B:264:0x0a9c, B:266:0x0aa5, B:269:0x0aae, B:271:0x0ab4, B:273:0x0abe, B:275:0x0ac6, B:276:0x0ac9, B:277:0x0add, B:279:0x0ae6, B:280:0x0afe, B:282:0x0b03, B:283:0x0b21, B:285:0x0b4b, B:288:0x0b8f, B:290:0x0b95, B:294:0x0ba3, B:295:0x0bc1, B:298:0x0bce, B:300:0x0bda, B:302:0x0be7, B:303:0x0beb, B:304:0x0bf0, B:306:0x0bf9, B:307:0x0c02, B:309:0x0c66, B:311:0x0c6e, B:313:0x0c85, B:318:0x0bc8, B:326:0x0940, B:328:0x094c, B:334:0x0721, B:336:0x072b, B:342:0x04f5, B:348:0x02e5), top: B:2:0x0004 }] */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void m22704n() {
        /*
            Method dump skipped, instructions count: 3230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.utils.C7152n.m22704n():void");
    }

    /* renamed from: o */
    private void m22705o() {
        try {
            JSONObject m22694b = m22694b(this.f16911T1, "providerOrder");
            JSONArray optJSONArray = m22694b.optJSONArray("rewardedVideo");
            JSONArray optJSONArray2 = m22694b.optJSONArray("interstitial");
            JSONArray optJSONArray3 = m22694b.optJSONArray("banner");
            JSONArray optJSONArray4 = m22694b.optJSONArray("nativeAd");
            this.f16896O1 = new C7089t();
            if (optJSONArray != null && m22708b() != null && m22708b().getRewardedVideoConfigurations() != null) {
                for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                    String optString = optJSONArray.optString(i2);
                    this.f16896O1.m22076d(optString);
                    NetworkSettings m22082b = C7090u.m22077c().m22082b(optString);
                    if (m22082b != null) {
                        m22082b.setRewardedVideoPriority(i2);
                    }
                }
            }
            if (optJSONArray2 != null && m22708b() != null && m22708b().getInterstitialConfigurations() != null) {
                for (int i3 = 0; i3 < optJSONArray2.length(); i3++) {
                    String optString2 = optJSONArray2.optString(i3);
                    this.f16896O1.m22072b(optString2);
                    NetworkSettings m22082b2 = C7090u.m22077c().m22082b(optString2);
                    if (m22082b2 != null) {
                        m22082b2.setInterstitialPriority(i3);
                    }
                }
            }
            if (optJSONArray3 != null) {
                for (int i4 = 0; i4 < optJSONArray3.length(); i4++) {
                    String optString3 = optJSONArray3.optString(i4);
                    this.f16896O1.m22070a(optString3);
                    NetworkSettings m22082b3 = C7090u.m22077c().m22082b(optString3);
                    if (m22082b3 != null) {
                        m22082b3.setBannerPriority(i4);
                    }
                }
            }
            if (optJSONArray4 != null) {
                for (int i5 = 0; i5 < optJSONArray4.length(); i5++) {
                    String optString4 = optJSONArray4.optString(i5);
                    this.f16896O1.m22074c(optString4);
                    NetworkSettings m22082b4 = C7090u.m22077c().m22082b(optString4);
                    if (m22082b4 != null) {
                        m22082b4.setNativeAdPriority(i5);
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: p */
    private void m22706p() {
        JSONObject jSONObject;
        Iterator<String> it;
        C7152n c7152n;
        NetworkSettings networkSettings;
        C7152n c7152n2 = this;
        try {
            c7152n2.f16899P1 = C7090u.m22077c();
            JSONObject m22694b = c7152n2.m22694b(c7152n2.f16911T1, "providerSettings");
            Iterator<String> keys = m22694b.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                JSONObject optJSONObject = m22694b.optJSONObject(next);
                if (optJSONObject != null) {
                    boolean optBoolean = optJSONObject.optBoolean("mpis", false);
                    String optString = optJSONObject.optString(IronSourceConstants.EVENTS_SUB_PROVIDER_ID, "0");
                    String optString2 = optJSONObject.optString("adSourceName", null);
                    String optString3 = optJSONObject.optString("providerLoadName", next);
                    String optString4 = optJSONObject.optString("providerDefaultInstance", optString3);
                    JSONObject m22694b2 = c7152n2.m22694b(optJSONObject, "adUnits");
                    JSONObject m22694b3 = c7152n2.m22694b(optJSONObject, "application");
                    JSONObject m22694b4 = c7152n2.m22694b(m22694b2, "rewardedVideo");
                    JSONObject m22694b5 = c7152n2.m22694b(m22694b2, "interstitial");
                    JSONObject m22694b6 = c7152n2.m22694b(m22694b2, "banner");
                    JSONObject m22694b7 = c7152n2.m22694b(m22694b2, "nativeAd");
                    JSONObject mergeJsons = IronSourceUtils.mergeJsons(m22694b4, m22694b3);
                    JSONObject mergeJsons2 = IronSourceUtils.mergeJsons(m22694b5, m22694b3);
                    JSONObject mergeJsons3 = IronSourceUtils.mergeJsons(m22694b6, m22694b3);
                    JSONObject mergeJsons4 = IronSourceUtils.mergeJsons(m22694b7, m22694b3);
                    if (c7152n2.f16899P1.m22081a(next)) {
                        NetworkSettings m22082b = c7152n2.f16899P1.m22082b(next);
                        JSONObject rewardedVideoSettings = m22082b.getRewardedVideoSettings();
                        JSONObject interstitialSettings = m22082b.getInterstitialSettings();
                        JSONObject bannerSettings = m22082b.getBannerSettings();
                        JSONObject nativeAdSettings = m22082b.getNativeAdSettings();
                        m22082b.setRewardedVideoSettings(IronSourceUtils.mergeJsons(rewardedVideoSettings, mergeJsons));
                        m22082b.setInterstitialSettings(IronSourceUtils.mergeJsons(interstitialSettings, mergeJsons2));
                        m22082b.setBannerSettings(IronSourceUtils.mergeJsons(bannerSettings, mergeJsons3));
                        m22082b.setNativeAdSettings(IronSourceUtils.mergeJsons(nativeAdSettings, mergeJsons4));
                        m22082b.setIsMultipleInstances(optBoolean);
                        m22082b.setSubProviderId(optString);
                        m22082b.setAdSourceNameForEvents(optString2);
                    } else {
                        if (c7152n2.m22689a(optString3)) {
                            NetworkSettings m22082b2 = c7152n2.f16899P1.m22082b("Mediation");
                            JSONObject rewardedVideoSettings2 = m22082b2.getRewardedVideoSettings();
                            JSONObject interstitialSettings2 = m22082b2.getInterstitialSettings();
                            JSONObject bannerSettings2 = m22082b2.getBannerSettings();
                            JSONObject nativeAdSettings2 = m22082b2.getNativeAdSettings();
                            jSONObject = m22694b;
                            JSONObject jSONObject2 = new JSONObject(rewardedVideoSettings2.toString());
                            it = keys;
                            JSONObject jSONObject3 = new JSONObject(interstitialSettings2.toString());
                            try {
                                networkSettings = new NetworkSettings(next, optString3, optString4, m22694b3, IronSourceUtils.mergeJsons(jSONObject2, mergeJsons), IronSourceUtils.mergeJsons(jSONObject3, mergeJsons2), IronSourceUtils.mergeJsons(new JSONObject(bannerSettings2.toString()), mergeJsons3), IronSourceUtils.mergeJsons(new JSONObject(nativeAdSettings2.toString()), mergeJsons4));
                                networkSettings.setIsMultipleInstances(optBoolean);
                                networkSettings.setSubProviderId(optString);
                                networkSettings.setAdSourceNameForEvents(optString2);
                                c7152n = this;
                            } catch (Exception e2) {
                                e = e2;
                                e.printStackTrace();
                                return;
                            }
                        } else {
                            try {
                                jSONObject = m22694b;
                                it = keys;
                                c7152n = c7152n2;
                                networkSettings = new NetworkSettings(next, optString3, optString4, m22694b3, mergeJsons, mergeJsons2, mergeJsons3, mergeJsons4);
                                networkSettings.setIsMultipleInstances(optBoolean);
                                networkSettings.setSubProviderId(optString);
                                networkSettings.setAdSourceNameForEvents(optString2);
                            } catch (Exception e3) {
                                e = e3;
                                e.printStackTrace();
                                return;
                            }
                        }
                        c7152n.f16899P1.m22080a(networkSettings);
                        c7152n2 = c7152n;
                        m22694b = jSONObject;
                        keys = it;
                    }
                }
            }
            c7152n2.f16899P1.m22079a();
        } catch (Exception e4) {
            e = e4;
        }
    }

    /* renamed from: a */
    public void m22707a(a aVar) {
        this.f16917V1 = aVar;
    }

    /* renamed from: b */
    public C7079j m22708b() {
        return this.f16902Q1;
    }

    /* renamed from: d */
    public C6994c0 m22709d() {
        return new C6994c0(this.f16905R1, this.f16908S1);
    }

    /* renamed from: e */
    public List<IronSource.AD_UNIT> m22710e() {
        C7089t c7089t;
        C7089t c7089t2;
        C7089t c7089t3;
        C7089t c7089t4;
        if (this.f16911T1 == null || this.f16902Q1 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (this.f16902Q1.getRewardedVideoConfigurations() != null && (c7089t4 = this.f16896O1) != null && !c7089t4.m22075d().isEmpty()) {
            arrayList.add(IronSource.AD_UNIT.REWARDED_VIDEO);
        }
        if (this.f16902Q1.getInterstitialConfigurations() != null && (c7089t3 = this.f16896O1) != null && !c7089t3.m22071b().isEmpty()) {
            arrayList.add(IronSource.AD_UNIT.INTERSTITIAL);
        }
        if (this.f16902Q1.getOfferwallConfigurations() != null) {
            arrayList.add(IronSource.AD_UNIT.OFFERWALL);
        }
        if (this.f16902Q1.getBannerConfigurations() != null && (c7089t2 = this.f16896O1) != null && !c7089t2.m22069a().isEmpty()) {
            arrayList.add(IronSource.AD_UNIT.BANNER);
        }
        if (this.f16902Q1.getNativeAdConfigurations() != null && (c7089t = this.f16896O1) != null && !c7089t.m22073c().isEmpty()) {
            arrayList.add(IronSource.AD_UNIT.NATIVE_AD);
        }
        return arrayList;
    }

    /* renamed from: f */
    public a m22711f() {
        return this.f16917V1;
    }

    /* renamed from: g */
    public JSONObject m22712g() {
        return this.f16911T1;
    }

    /* renamed from: h */
    public C7089t m22713h() {
        return this.f16896O1;
    }

    /* renamed from: i */
    public C7090u m22714i() {
        return this.f16899P1;
    }

    /* renamed from: k */
    public boolean m22715k() {
        return m22708b().getApplicationConfigurations().m21905j().m22731f();
    }

    /* renamed from: l */
    public boolean m22716l() {
        return !TextUtils.isEmpty(m22708b().getTestSuiteSettings().m22109b());
    }

    /* renamed from: m */
    public boolean m22717m() {
        JSONObject jSONObject = this.f16911T1;
        return (((((jSONObject != null) && !jSONObject.has("error")) && this.f16896O1 != null) && this.f16899P1 != null) && this.f16902Q1 != null) && m22703j();
    }

    public String toString() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("appKey", this.f16905R1);
            jSONObject.put("userId", this.f16908S1);
            jSONObject.put(f16851Y1, this.f16911T1);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return jSONObject.toString();
    }
}
