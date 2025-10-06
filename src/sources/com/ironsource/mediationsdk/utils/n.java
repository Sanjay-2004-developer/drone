package com.ironsource.mediationsdk.utils;

import android.content.Context;
import android.text.TextUtils;
import androidx.work.WorkRequest;
import com.ironsource.environment.StringUtils;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.c0;
import com.ironsource.mediationsdk.model.InterstitialPlacement;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.model.j;
import com.ironsource.mediationsdk.model.r;
import com.ironsource.mediationsdk.model.t;
import com.ironsource.mediationsdk.model.u;
import com.ironsource.mediationsdk.model.x;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class n {
    public static final String W1 = "appKey";
    public static final String X1 = "userId";
    public static final String Y1 = "response";
    private final boolean A;
    private final String A0;
    private final String A1;
    private final long B;
    private final String B0;
    private final String B1;
    private final boolean C;
    private final String C0;
    private final String C1;
    private final boolean D;
    private final String D0;
    private final String D1;
    private final int E;
    private final String E0;
    private final String E1;
    private final int F;
    private final String F0;
    private final String F1;
    private final int G;
    private final String G0;
    private final String G1;
    private final int H;
    private final String H0;
    private final String H1;
    private final boolean I;
    private final String I0;
    private final String I1;
    private final String J;
    private final String J0;
    private final String J1;
    private final String K;
    private final String K0;
    private final String K1;
    private final String L;
    private final String L0;
    private final String L1;
    private final String M;
    private final String M0;
    private final String M1;
    private final String N;
    private final String N0;
    private final String N1;
    private final String O;
    private final String O0;
    private t O1;
    private final String P;
    private final String P0;
    private u P1;
    private final String Q;
    private final String Q0;
    private com.ironsource.mediationsdk.model.j Q1;
    private final String R;
    private final String R0;
    private String R1;
    private final String S;
    private final String S0;
    private String S1;
    private final String T;
    private final String T0;
    private JSONObject T1;
    private final String U;
    private final String U0;
    private Context U1;
    private final String V;
    private final String V0;
    private a V1;
    private final String W;
    private final String W0;
    private final String X;
    private final String X0;
    private final String Y;
    private final String Y0;
    private final String Z;
    private final String Z0;

    /* renamed from: a, reason: collision with root package name */
    private final String f10669a;
    private final String a0;
    private final String a1;

    /* renamed from: b, reason: collision with root package name */
    private final int f10670b;
    private final String b0;
    private final String b1;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f10671c;
    private final String c0;
    private final String c1;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f10672d;
    private final String d0;
    private final String d1;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f10673e;
    private final String e0;
    private final String e1;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f10674f;
    private final String f0;
    private final String f1;

    /* renamed from: g, reason: collision with root package name */
    private final int f10675g;
    private final String g0;
    private final String g1;

    /* renamed from: h, reason: collision with root package name */
    private final int f10676h;
    private final String h0;
    private final String h1;

    /* renamed from: i, reason: collision with root package name */
    private final int f10677i;
    private final String i0;
    private final String i1;

    /* renamed from: j, reason: collision with root package name */
    private final int f10678j;
    private final String j0;
    private final String j1;

    /* renamed from: k, reason: collision with root package name */
    private final boolean f10679k;
    private final String k0;
    private final String k1;

    /* renamed from: l, reason: collision with root package name */
    private final boolean f10680l;
    private final String l0;
    private final String l1;

    /* renamed from: m, reason: collision with root package name */
    private final boolean f10681m;
    private final String m0;
    private final String m1;

    /* renamed from: n, reason: collision with root package name */
    private final boolean f10682n;
    private final String n0;
    private final String n1;

    /* renamed from: o, reason: collision with root package name */
    private final int f10683o;
    private final String o0;
    private final String o1;

    /* renamed from: p, reason: collision with root package name */
    private final int f10684p;
    private final String p0;
    private final String p1;

    /* renamed from: q, reason: collision with root package name */
    private final int f10685q;
    private final String q0;
    private final String q1;

    /* renamed from: r, reason: collision with root package name */
    private final int f10686r;
    private final String r0;
    private final String r1;

    /* renamed from: s, reason: collision with root package name */
    private final int f10687s;
    private final String s0;
    private final String s1;
    private final int t;
    private final String t0;
    private final String t1;
    private final int u;
    private final String u0;
    private final String u1;
    private final int v;
    private final String v0;
    private final String v1;
    private final int w;
    private final String w0;
    private final String w1;
    private final int x;
    private final String x0;
    private final String x1;
    private final int y;
    private final String y0;
    private final String y1;
    private final long z;
    private final String z0;
    private final String z1;

    public enum a {
        NOT_SET,
        CACHE,
        SERVER
    }

    public n(Context context, String str, String str2, String str3) {
        this.f10669a = "error";
        this.f10670b = 3;
        this.f10671c = false;
        this.f10672d = true;
        this.f10673e = false;
        this.f10674f = true;
        this.f10675g = 2;
        this.f10676h = 2;
        this.f10677i = 1;
        this.f10678j = 1;
        this.f10679k = true;
        this.f10680l = false;
        this.f10681m = false;
        this.f10682n = false;
        this.f10683o = 60;
        this.f10684p = 10000;
        this.f10685q = 10000;
        this.f10686r = -1;
        this.f10687s = 5000;
        this.t = 3;
        this.u = 3;
        this.v = 3;
        this.w = 0;
        this.x = 2;
        this.y = 15;
        this.z = WorkRequest.MIN_BACKOFF_MILLIS;
        this.A = false;
        this.B = 3000L;
        this.C = false;
        this.D = false;
        this.E = 30000;
        this.F = -1;
        this.G = 5000;
        this.H = 1;
        this.I = false;
        this.J = "providerOrder";
        this.K = "providerSettings";
        this.L = com.ironsource.mediationsdk.g.f9776i;
        this.M = "genericParams";
        this.N = "adUnits";
        this.O = "providerLoadName";
        this.P = "application";
        this.Q = "rewardedVideo";
        this.R = "interstitial";
        this.S = "offerwall";
        this.T = "banner";
        this.U = "nativeAd";
        this.V = "integration";
        this.W = "loggers";
        this.X = "segment";
        this.Y = "events";
        this.Z = "crashReporter";
        this.a0 = "token";
        this.b0 = "external";
        this.c0 = "mediationTypes";
        this.d0 = "providerDefaultInstance";
        this.e0 = "testSuite";
        this.f0 = com.ironsource.mediationsdk.testSuite.c.f10488b;
        this.g0 = "AdQuality";
        this.h0 = "initSDK";
        this.i0 = com.ironsource.mediationsdk.g.f9773f;
        this.j0 = "collectBiddingDataTimeout";
        this.k0 = "collectBiddingDataAsyncEnabled";
        this.l0 = "providers";
        this.m0 = "parallelInit";
        this.n0 = "waitUntilAllProvidersFinishInit";
        this.o0 = "threadPerManager";
        this.p0 = "sharedManagersThread";
        this.q0 = com.ironsource.mediationsdk.g.n0;
        this.r0 = com.ironsource.mediationsdk.g.o0;
        this.s0 = "adapterTimeOutInSeconds";
        this.t0 = "atim";
        this.u0 = "bannerInterval";
        this.v0 = "isOneFlow";
        this.w0 = "expiredDurationInMinutes";
        this.x0 = "server";
        this.y0 = "publisher";
        this.z0 = com.ironsource.mediationsdk.logger.a.f9985c;
        this.A0 = "sendUltraEvents";
        this.B0 = "sendEventsToggle";
        this.C0 = "eventsCompression";
        this.D0 = "eventsCompressionLevel";
        this.E0 = "serverEventsURL";
        this.F0 = "serverEventsType";
        this.G0 = "backupThreshold";
        this.H0 = "maxNumberOfEvents";
        this.I0 = "maxEventsPerBatch";
        this.J0 = "optOut";
        this.K0 = "optIn";
        this.L0 = "triggerEvents";
        this.M0 = "nonConnectivityEvents";
        this.N0 = "shouldSendPublisherLogsOnUIThread";
        this.O0 = "pixel";
        this.P0 = "pixelEventsUrl";
        this.Q0 = "pixelEventsEnabled";
        this.R0 = "placements";
        this.S0 = com.ironsource.sdk.constants.a.f11060i;
        this.T0 = "placementName";
        this.U0 = "delivery";
        this.V0 = "isDefault";
        this.W0 = "capping";
        this.X0 = "pacing";
        this.Y0 = com.ironsource.sdk.constants.b.f11209r;
        this.Z0 = "maxImpressions";
        this.a1 = "numOfSeconds";
        this.b1 = "unit";
        this.c1 = "virtualItemName";
        this.d1 = "virtualItemCount";
        this.e1 = com.ironsource.services.a.f12007n;
        this.f1 = com.ironsource.environment.globaldata.a.r0;
        this.g1 = "delayLoadFailure";
        this.h1 = "keysToInclude";
        this.i1 = "reporterURL";
        this.j1 = "reporterKeyword";
        this.k1 = "includeANR";
        this.l1 = "timeout";
        this.m1 = "setIgnoreDebugger";
        this.n1 = "adSourceName";
        this.o1 = IronSourceConstants.EVENTS_SUB_PROVIDER_ID;
        this.p1 = "mpis";
        this.q1 = "auction";
        this.r1 = "auctionData";
        this.s1 = "auctioneerURL";
        this.t1 = "extAuctioneerURL";
        this.u1 = "objectPerWaterfall";
        this.v1 = "minTimeBeforeFirstAuction";
        this.w1 = "timeToWaitBeforeAuction";
        this.x1 = "timeToWaitBeforeLoad";
        this.y1 = "auctionRetryInterval";
        this.z1 = "isLoadWhileShow";
        this.A1 = IronSourceConstants.AUCTION_TRIALS;
        this.B1 = "auctionTimeout";
        this.C1 = "auctionSavedHistory";
        this.D1 = "disableLoadWhileShowSupportFor";
        this.E1 = "timeToDeleteOldWaterfallAfterAuction";
        this.F1 = "compressAuctionRequest";
        this.G1 = "compressAuctionResponse";
        this.H1 = "encryptionVersion";
        this.I1 = "shouldSendBannerBURLFromImpression";
        this.J1 = "optInKeys";
        this.K1 = "tokenGenericParams";
        this.L1 = "oneToken";
        this.M1 = "compressToken";
        this.N1 = "compressExternalToken";
        this.V1 = a.NOT_SET;
        this.U1 = context;
        try {
            this.T1 = TextUtils.isEmpty(str3) ? new JSONObject() : new JSONObject(str3);
            p();
            n();
            o();
            this.R1 = TextUtils.isEmpty(str) ? "" : str;
            this.S1 = TextUtils.isEmpty(str2) ? "" : str2;
        } catch (JSONException e2) {
            e2.printStackTrace();
            a();
        }
    }

    public n(n nVar) {
        this.f10669a = "error";
        this.f10670b = 3;
        this.f10671c = false;
        this.f10672d = true;
        this.f10673e = false;
        this.f10674f = true;
        this.f10675g = 2;
        this.f10676h = 2;
        this.f10677i = 1;
        this.f10678j = 1;
        this.f10679k = true;
        this.f10680l = false;
        this.f10681m = false;
        this.f10682n = false;
        this.f10683o = 60;
        this.f10684p = 10000;
        this.f10685q = 10000;
        this.f10686r = -1;
        this.f10687s = 5000;
        this.t = 3;
        this.u = 3;
        this.v = 3;
        this.w = 0;
        this.x = 2;
        this.y = 15;
        this.z = WorkRequest.MIN_BACKOFF_MILLIS;
        this.A = false;
        this.B = 3000L;
        this.C = false;
        this.D = false;
        this.E = 30000;
        this.F = -1;
        this.G = 5000;
        this.H = 1;
        this.I = false;
        this.J = "providerOrder";
        this.K = "providerSettings";
        this.L = com.ironsource.mediationsdk.g.f9776i;
        this.M = "genericParams";
        this.N = "adUnits";
        this.O = "providerLoadName";
        this.P = "application";
        this.Q = "rewardedVideo";
        this.R = "interstitial";
        this.S = "offerwall";
        this.T = "banner";
        this.U = "nativeAd";
        this.V = "integration";
        this.W = "loggers";
        this.X = "segment";
        this.Y = "events";
        this.Z = "crashReporter";
        this.a0 = "token";
        this.b0 = "external";
        this.c0 = "mediationTypes";
        this.d0 = "providerDefaultInstance";
        this.e0 = "testSuite";
        this.f0 = com.ironsource.mediationsdk.testSuite.c.f10488b;
        this.g0 = "AdQuality";
        this.h0 = "initSDK";
        this.i0 = com.ironsource.mediationsdk.g.f9773f;
        this.j0 = "collectBiddingDataTimeout";
        this.k0 = "collectBiddingDataAsyncEnabled";
        this.l0 = "providers";
        this.m0 = "parallelInit";
        this.n0 = "waitUntilAllProvidersFinishInit";
        this.o0 = "threadPerManager";
        this.p0 = "sharedManagersThread";
        this.q0 = com.ironsource.mediationsdk.g.n0;
        this.r0 = com.ironsource.mediationsdk.g.o0;
        this.s0 = "adapterTimeOutInSeconds";
        this.t0 = "atim";
        this.u0 = "bannerInterval";
        this.v0 = "isOneFlow";
        this.w0 = "expiredDurationInMinutes";
        this.x0 = "server";
        this.y0 = "publisher";
        this.z0 = com.ironsource.mediationsdk.logger.a.f9985c;
        this.A0 = "sendUltraEvents";
        this.B0 = "sendEventsToggle";
        this.C0 = "eventsCompression";
        this.D0 = "eventsCompressionLevel";
        this.E0 = "serverEventsURL";
        this.F0 = "serverEventsType";
        this.G0 = "backupThreshold";
        this.H0 = "maxNumberOfEvents";
        this.I0 = "maxEventsPerBatch";
        this.J0 = "optOut";
        this.K0 = "optIn";
        this.L0 = "triggerEvents";
        this.M0 = "nonConnectivityEvents";
        this.N0 = "shouldSendPublisherLogsOnUIThread";
        this.O0 = "pixel";
        this.P0 = "pixelEventsUrl";
        this.Q0 = "pixelEventsEnabled";
        this.R0 = "placements";
        this.S0 = com.ironsource.sdk.constants.a.f11060i;
        this.T0 = "placementName";
        this.U0 = "delivery";
        this.V0 = "isDefault";
        this.W0 = "capping";
        this.X0 = "pacing";
        this.Y0 = com.ironsource.sdk.constants.b.f11209r;
        this.Z0 = "maxImpressions";
        this.a1 = "numOfSeconds";
        this.b1 = "unit";
        this.c1 = "virtualItemName";
        this.d1 = "virtualItemCount";
        this.e1 = com.ironsource.services.a.f12007n;
        this.f1 = com.ironsource.environment.globaldata.a.r0;
        this.g1 = "delayLoadFailure";
        this.h1 = "keysToInclude";
        this.i1 = "reporterURL";
        this.j1 = "reporterKeyword";
        this.k1 = "includeANR";
        this.l1 = "timeout";
        this.m1 = "setIgnoreDebugger";
        this.n1 = "adSourceName";
        this.o1 = IronSourceConstants.EVENTS_SUB_PROVIDER_ID;
        this.p1 = "mpis";
        this.q1 = "auction";
        this.r1 = "auctionData";
        this.s1 = "auctioneerURL";
        this.t1 = "extAuctioneerURL";
        this.u1 = "objectPerWaterfall";
        this.v1 = "minTimeBeforeFirstAuction";
        this.w1 = "timeToWaitBeforeAuction";
        this.x1 = "timeToWaitBeforeLoad";
        this.y1 = "auctionRetryInterval";
        this.z1 = "isLoadWhileShow";
        this.A1 = IronSourceConstants.AUCTION_TRIALS;
        this.B1 = "auctionTimeout";
        this.C1 = "auctionSavedHistory";
        this.D1 = "disableLoadWhileShowSupportFor";
        this.E1 = "timeToDeleteOldWaterfallAfterAuction";
        this.F1 = "compressAuctionRequest";
        this.G1 = "compressAuctionResponse";
        this.H1 = "encryptionVersion";
        this.I1 = "shouldSendBannerBURLFromImpression";
        this.J1 = "optInKeys";
        this.K1 = "tokenGenericParams";
        this.L1 = "oneToken";
        this.M1 = "compressToken";
        this.N1 = "compressExternalToken";
        this.V1 = a.NOT_SET;
        try {
            this.U1 = nVar.c();
            this.T1 = new JSONObject(nVar.T1.toString());
            this.R1 = nVar.R1;
            this.S1 = nVar.S1;
            this.O1 = nVar.h();
            this.P1 = nVar.i();
            this.Q1 = nVar.b();
            this.V1 = nVar.f();
        } catch (Exception unused) {
            a();
        }
    }

    private int a(JSONObject jSONObject, JSONObject jSONObject2, String str, int i2) {
        int i3 = 0;
        if (jSONObject.has(str)) {
            i3 = jSONObject.optInt(str, 0);
        } else if (jSONObject2.has(str)) {
            i3 = jSONObject2.optInt(str, 0);
        }
        return i3 == 0 ? i2 : i3;
    }

    private long a(JSONObject jSONObject, JSONObject jSONObject2, String str, long j2) {
        long optLong = jSONObject.has(str) ? jSONObject.optLong(str, 0L) : jSONObject2.has(str) ? jSONObject2.optLong(str, 0L) : 0L;
        return optLong == 0 ? j2 : optLong;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0042, code lost:
    
        if (r7.toString().equals(r6) != false) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.ironsource.mediationsdk.model.r a(org.json.JSONObject r10) {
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
            r1.a(r2)
            java.lang.String r2 = "capping"
            org.json.JSONObject r2 = r10.optJSONObject(r2)
            java.lang.String r4 = "enabled"
            r5 = 0
            if (r2 == 0) goto L59
            java.lang.String r6 = "unit"
            java.lang.String r6 = r2.optString(r6)
            boolean r7 = android.text.TextUtils.isEmpty(r6)
            if (r7 != 0) goto L45
            com.ironsource.mediationsdk.model.s r7 = com.ironsource.mediationsdk.model.s.PER_DAY
            java.lang.String r8 = r7.toString()
            boolean r8 = r8.equals(r6)
            if (r8 == 0) goto L38
        L36:
            r0 = r7
            goto L45
        L38:
            com.ironsource.mediationsdk.model.s r7 = com.ironsource.mediationsdk.model.s.PER_HOUR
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
            r1.a(r2, r0, r6)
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
            r1.a(r3, r0)
        L74:
            com.ironsource.mediationsdk.model.r r10 = r1.a()
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.utils.n.a(org.json.JSONObject):com.ironsource.mediationsdk.model.r");
    }

    public static a a(n nVar) {
        return nVar != null ? nVar.f() : a.NOT_SET;
    }

    private void a() {
        this.T1 = new JSONObject();
        this.R1 = "";
        this.S1 = "";
        this.O1 = new t();
        this.P1 = u.c();
        this.Q1 = new j.a().a();
    }

    private boolean a(String str) {
        String lowerCase = StringUtils.toLowerCase(str);
        return this.P1.a("Mediation") && (StringUtils.toLowerCase(IronSourceConstants.SUPERSONIC_CONFIG_NAME).equals(lowerCase) || StringUtils.toLowerCase(IronSourceConstants.IRONSOURCE_CONFIG_NAME).equals(lowerCase));
    }

    private boolean a(JSONObject jSONObject, JSONObject jSONObject2, String str, boolean z) {
        return jSONObject.has(str) ? jSONObject.optBoolean(str, z) : jSONObject2.has(str) ? jSONObject2.optBoolean(str, z) : z;
    }

    private int[] a(JSONObject jSONObject, String str) {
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

    private com.ironsource.mediationsdk.adquality.a b(JSONObject jSONObject) {
        com.ironsource.mediationsdk.adquality.a aVar = new com.ironsource.mediationsdk.adquality.a();
        JSONObject b2 = b(jSONObject, "AdQuality");
        if (b2 != null) {
            aVar.a(b2.optBoolean("initSDK"));
        }
        return aVar;
    }

    public static q b(n nVar) {
        if (nVar == null || !nVar.m()) {
            return q.a();
        }
        q j2 = nVar.b().getApplicationConfigurations().j();
        if (j2.f()) {
            return j2;
        }
        j2.a(nVar.i().b(IronSourceConstants.IRONSOURCE_CONFIG_NAME));
        return j2;
    }

    private JSONObject b(JSONObject jSONObject, String str) {
        if (jSONObject != null) {
            return jSONObject.optJSONObject(str);
        }
        return null;
    }

    private Context c() {
        return this.U1;
    }

    private com.ironsource.mediationsdk.model.i c(JSONObject jSONObject) {
        if (jSONObject != null) {
            int optInt = jSONObject.optInt(com.ironsource.sdk.constants.a.f11060i, -1);
            String optString = jSONObject.optString("placementName", "");
            boolean optBoolean = jSONObject.optBoolean("isDefault", false);
            r a2 = a(jSONObject);
            if (optInt >= 0 && !TextUtils.isEmpty(optString)) {
                com.ironsource.mediationsdk.model.i iVar = new com.ironsource.mediationsdk.model.i(optInt, optString, optBoolean, a2);
                if (a2 == null) {
                    return iVar;
                }
                m.a(this.U1, iVar);
                return iVar;
            }
        }
        return null;
    }

    private JSONObject c(JSONObject jSONObject, String str) {
        JSONObject b2 = b(jSONObject, str);
        return b2 != null ? b2 : new JSONObject();
    }

    private InterstitialPlacement d(JSONObject jSONObject) {
        if (jSONObject != null) {
            int optInt = jSONObject.optInt(com.ironsource.sdk.constants.a.f11060i, -1);
            String optString = jSONObject.optString("placementName", "");
            boolean optBoolean = jSONObject.optBoolean("isDefault", false);
            r a2 = a(jSONObject);
            if (optInt >= 0 && !TextUtils.isEmpty(optString)) {
                InterstitialPlacement interstitialPlacement = new InterstitialPlacement(optInt, optString, optBoolean, a2);
                if (a2 == null) {
                    return interstitialPlacement;
                }
                m.a(this.U1, interstitialPlacement);
                return interstitialPlacement;
            }
        }
        return null;
    }

    private com.ironsource.mediationsdk.model.o e(JSONObject jSONObject) {
        if (jSONObject != null) {
            int optInt = jSONObject.optInt(com.ironsource.sdk.constants.a.f11060i, -1);
            String optString = jSONObject.optString("placementName", "");
            boolean optBoolean = jSONObject.optBoolean("isDefault", false);
            r a2 = a(jSONObject);
            if (optInt >= 0 && !TextUtils.isEmpty(optString)) {
                com.ironsource.mediationsdk.model.o oVar = new com.ironsource.mediationsdk.model.o(optInt, optString, optBoolean, a2);
                if (a2 == null) {
                    return oVar;
                }
                m.a(this.U1, oVar);
                return oVar;
            }
        }
        return null;
    }

    private com.ironsource.mediationsdk.model.q f(JSONObject jSONObject) {
        if (jSONObject != null) {
            int optInt = jSONObject.optInt(com.ironsource.sdk.constants.a.f11060i, -1);
            String optString = jSONObject.optString("placementName", "");
            boolean optBoolean = jSONObject.optBoolean("isDefault", false);
            if (optInt >= 0 && !TextUtils.isEmpty(optString)) {
                return new com.ironsource.mediationsdk.model.q(optInt, optString, optBoolean);
            }
        }
        return null;
    }

    private Placement g(JSONObject jSONObject) {
        if (jSONObject != null) {
            int optInt = jSONObject.optInt(com.ironsource.sdk.constants.a.f11060i, -1);
            String optString = jSONObject.optString("placementName", "");
            boolean optBoolean = jSONObject.optBoolean("isDefault", false);
            String optString2 = jSONObject.optString("virtualItemName", "");
            int optInt2 = jSONObject.optInt("virtualItemCount", -1);
            r a2 = a(jSONObject);
            if (optInt >= 0 && !TextUtils.isEmpty(optString) && !TextUtils.isEmpty(optString2) && optInt2 > 0) {
                Placement placement = new Placement(optInt, optString, optBoolean, optString2, optInt2, a2);
                if (a2 == null) {
                    return placement;
                }
                m.a(this.U1, placement);
                return placement;
            }
        }
        return null;
    }

    private x h(JSONObject jSONObject) {
        x xVar = new x();
        JSONObject b2 = b(jSONObject, "testSuite");
        if (b2 != null) {
            xVar.b(b2.optString(com.ironsource.mediationsdk.testSuite.c.f10488b));
        }
        return xVar;
    }

    private boolean j() {
        JSONObject b2;
        JSONArray optJSONArray;
        JSONObject b3 = b(this.T1, "providerOrder");
        JSONArray names = b3.names();
        if (names == null) {
            return true;
        }
        JSONObject b4 = b(b(this.T1, com.ironsource.mediationsdk.g.f9776i), "adUnits");
        for (int i2 = 0; i2 < names.length(); i2++) {
            String optString = names.optString(i2);
            JSONArray optJSONArray2 = b3.optJSONArray(optString);
            if (optJSONArray2 != null && optJSONArray2.length() != 0 && (b2 = b(b4, optString)) != null && ((optJSONArray = b2.optJSONArray("placements")) == null || optJSONArray.length() == 0)) {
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void n() {
        /*
            Method dump skipped, instructions count: 3230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.utils.n.n():void");
    }

    private void o() {
        try {
            JSONObject b2 = b(this.T1, "providerOrder");
            JSONArray optJSONArray = b2.optJSONArray("rewardedVideo");
            JSONArray optJSONArray2 = b2.optJSONArray("interstitial");
            JSONArray optJSONArray3 = b2.optJSONArray("banner");
            JSONArray optJSONArray4 = b2.optJSONArray("nativeAd");
            this.O1 = new t();
            if (optJSONArray != null && b() != null && b().getRewardedVideoConfigurations() != null) {
                for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                    String optString = optJSONArray.optString(i2);
                    this.O1.d(optString);
                    NetworkSettings b3 = u.c().b(optString);
                    if (b3 != null) {
                        b3.setRewardedVideoPriority(i2);
                    }
                }
            }
            if (optJSONArray2 != null && b() != null && b().getInterstitialConfigurations() != null) {
                for (int i3 = 0; i3 < optJSONArray2.length(); i3++) {
                    String optString2 = optJSONArray2.optString(i3);
                    this.O1.b(optString2);
                    NetworkSettings b4 = u.c().b(optString2);
                    if (b4 != null) {
                        b4.setInterstitialPriority(i3);
                    }
                }
            }
            if (optJSONArray3 != null) {
                for (int i4 = 0; i4 < optJSONArray3.length(); i4++) {
                    String optString3 = optJSONArray3.optString(i4);
                    this.O1.a(optString3);
                    NetworkSettings b5 = u.c().b(optString3);
                    if (b5 != null) {
                        b5.setBannerPriority(i4);
                    }
                }
            }
            if (optJSONArray4 != null) {
                for (int i5 = 0; i5 < optJSONArray4.length(); i5++) {
                    String optString4 = optJSONArray4.optString(i5);
                    this.O1.c(optString4);
                    NetworkSettings b6 = u.c().b(optString4);
                    if (b6 != null) {
                        b6.setNativeAdPriority(i5);
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private void p() {
        JSONObject jSONObject;
        Iterator<String> it;
        n nVar;
        NetworkSettings networkSettings;
        n nVar2 = this;
        try {
            nVar2.P1 = u.c();
            JSONObject b2 = nVar2.b(nVar2.T1, "providerSettings");
            Iterator<String> keys = b2.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                JSONObject optJSONObject = b2.optJSONObject(next);
                if (optJSONObject != null) {
                    boolean optBoolean = optJSONObject.optBoolean("mpis", false);
                    String optString = optJSONObject.optString(IronSourceConstants.EVENTS_SUB_PROVIDER_ID, "0");
                    String optString2 = optJSONObject.optString("adSourceName", null);
                    String optString3 = optJSONObject.optString("providerLoadName", next);
                    String optString4 = optJSONObject.optString("providerDefaultInstance", optString3);
                    JSONObject b3 = nVar2.b(optJSONObject, "adUnits");
                    JSONObject b4 = nVar2.b(optJSONObject, "application");
                    JSONObject b5 = nVar2.b(b3, "rewardedVideo");
                    JSONObject b6 = nVar2.b(b3, "interstitial");
                    JSONObject b7 = nVar2.b(b3, "banner");
                    JSONObject b8 = nVar2.b(b3, "nativeAd");
                    JSONObject mergeJsons = IronSourceUtils.mergeJsons(b5, b4);
                    JSONObject mergeJsons2 = IronSourceUtils.mergeJsons(b6, b4);
                    JSONObject mergeJsons3 = IronSourceUtils.mergeJsons(b7, b4);
                    JSONObject mergeJsons4 = IronSourceUtils.mergeJsons(b8, b4);
                    if (nVar2.P1.a(next)) {
                        NetworkSettings b9 = nVar2.P1.b(next);
                        JSONObject rewardedVideoSettings = b9.getRewardedVideoSettings();
                        JSONObject interstitialSettings = b9.getInterstitialSettings();
                        JSONObject bannerSettings = b9.getBannerSettings();
                        JSONObject nativeAdSettings = b9.getNativeAdSettings();
                        b9.setRewardedVideoSettings(IronSourceUtils.mergeJsons(rewardedVideoSettings, mergeJsons));
                        b9.setInterstitialSettings(IronSourceUtils.mergeJsons(interstitialSettings, mergeJsons2));
                        b9.setBannerSettings(IronSourceUtils.mergeJsons(bannerSettings, mergeJsons3));
                        b9.setNativeAdSettings(IronSourceUtils.mergeJsons(nativeAdSettings, mergeJsons4));
                        b9.setIsMultipleInstances(optBoolean);
                        b9.setSubProviderId(optString);
                        b9.setAdSourceNameForEvents(optString2);
                    } else {
                        if (nVar2.a(optString3)) {
                            NetworkSettings b10 = nVar2.P1.b("Mediation");
                            JSONObject rewardedVideoSettings2 = b10.getRewardedVideoSettings();
                            JSONObject interstitialSettings2 = b10.getInterstitialSettings();
                            JSONObject bannerSettings2 = b10.getBannerSettings();
                            JSONObject nativeAdSettings2 = b10.getNativeAdSettings();
                            jSONObject = b2;
                            JSONObject jSONObject2 = new JSONObject(rewardedVideoSettings2.toString());
                            it = keys;
                            JSONObject jSONObject3 = new JSONObject(interstitialSettings2.toString());
                            try {
                                networkSettings = new NetworkSettings(next, optString3, optString4, b4, IronSourceUtils.mergeJsons(jSONObject2, mergeJsons), IronSourceUtils.mergeJsons(jSONObject3, mergeJsons2), IronSourceUtils.mergeJsons(new JSONObject(bannerSettings2.toString()), mergeJsons3), IronSourceUtils.mergeJsons(new JSONObject(nativeAdSettings2.toString()), mergeJsons4));
                                networkSettings.setIsMultipleInstances(optBoolean);
                                networkSettings.setSubProviderId(optString);
                                networkSettings.setAdSourceNameForEvents(optString2);
                                nVar = this;
                            } catch (Exception e2) {
                                e = e2;
                                e.printStackTrace();
                                return;
                            }
                        } else {
                            try {
                                jSONObject = b2;
                                it = keys;
                                nVar = nVar2;
                                networkSettings = new NetworkSettings(next, optString3, optString4, b4, mergeJsons, mergeJsons2, mergeJsons3, mergeJsons4);
                                networkSettings.setIsMultipleInstances(optBoolean);
                                networkSettings.setSubProviderId(optString);
                                networkSettings.setAdSourceNameForEvents(optString2);
                            } catch (Exception e3) {
                                e = e3;
                                e.printStackTrace();
                                return;
                            }
                        }
                        nVar.P1.a(networkSettings);
                        nVar2 = nVar;
                        b2 = jSONObject;
                        keys = it;
                    }
                }
            }
            nVar2.P1.a();
        } catch (Exception e4) {
            e = e4;
        }
    }

    public void a(a aVar) {
        this.V1 = aVar;
    }

    public com.ironsource.mediationsdk.model.j b() {
        return this.Q1;
    }

    public c0 d() {
        return new c0(this.R1, this.S1);
    }

    public List<IronSource.AD_UNIT> e() {
        t tVar;
        t tVar2;
        t tVar3;
        t tVar4;
        if (this.T1 == null || this.Q1 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (this.Q1.getRewardedVideoConfigurations() != null && (tVar4 = this.O1) != null && !tVar4.d().isEmpty()) {
            arrayList.add(IronSource.AD_UNIT.REWARDED_VIDEO);
        }
        if (this.Q1.getInterstitialConfigurations() != null && (tVar3 = this.O1) != null && !tVar3.b().isEmpty()) {
            arrayList.add(IronSource.AD_UNIT.INTERSTITIAL);
        }
        if (this.Q1.getOfferwallConfigurations() != null) {
            arrayList.add(IronSource.AD_UNIT.OFFERWALL);
        }
        if (this.Q1.getBannerConfigurations() != null && (tVar2 = this.O1) != null && !tVar2.a().isEmpty()) {
            arrayList.add(IronSource.AD_UNIT.BANNER);
        }
        if (this.Q1.getNativeAdConfigurations() != null && (tVar = this.O1) != null && !tVar.c().isEmpty()) {
            arrayList.add(IronSource.AD_UNIT.NATIVE_AD);
        }
        return arrayList;
    }

    public a f() {
        return this.V1;
    }

    public JSONObject g() {
        return this.T1;
    }

    public t h() {
        return this.O1;
    }

    public u i() {
        return this.P1;
    }

    public boolean k() {
        return b().getApplicationConfigurations().j().f();
    }

    public boolean l() {
        return !TextUtils.isEmpty(b().getTestSuiteSettings().b());
    }

    public boolean m() {
        JSONObject jSONObject = this.T1;
        return (((((jSONObject != null) && !jSONObject.has("error")) && this.O1 != null) && this.P1 != null) && this.Q1 != null) && j();
    }

    public String toString() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("appKey", this.R1);
            jSONObject.put("userId", this.S1);
            jSONObject.put(Y1, this.T1);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return jSONObject.toString();
    }
}
