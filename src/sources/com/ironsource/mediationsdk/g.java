package com.ironsource.mediationsdk;

import android.content.Context;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
import android.text.TextUtils;
import com.amazon.device.ads.DtbConstants;
import com.ironsource.environment.ContextProvider;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.auction.a;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.IronSourceAES;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class g {
    private static final String A = "bannerHeight";
    private static final String B = "bannerSize";
    private static final String C = "bannerWidth";
    private static final String D = "biddingAdditionalData";
    private static final String E = "browserUserAgent";
    private static final String F = "bundleId";
    private static final String G = "clientParams";
    private static final String H = "clientTimestamp";
    private static final String I = "consent";
    private static final String J = "connectionType";
    private static final String K = "deviceHeight";
    private static final String L = "deviceLang";
    private static final String M = "deviceMake";
    private static final String N = "deviceModel";
    private static final String O = "deviceOS";
    private static final String P = "deviceOSVersion";
    private static final String Q = "deviceType";
    private static final String R = "deviceWidth";
    private static final String S = "fs";
    private static final String T = "instances";
    private static final String U = "instanceType";
    private static final String V = "isLimitAdTrackingEnabled";
    private static final String W = "metaData";
    private static final String X = "mobileCarrier";
    private static final String Y = "performance";
    private static final String Z = "SDKVersion";
    private static final String a0 = "secure";

    /* renamed from: b, reason: collision with root package name */
    private static final String f9769b = "AuctionDataUtils";
    private static final String b0 = "sessionDepth";

    /* renamed from: c, reason: collision with root package name */
    public static final String f9770c = "auctionId";
    private static final String c0 = "sessionId";

    /* renamed from: d, reason: collision with root package name */
    public static final String f9771d = "armData";
    private static final String d0 = "auid";

    /* renamed from: e, reason: collision with root package name */
    public static final String f9772e = "isAdUnitCapped";
    private static final String e0 = "";

    /* renamed from: f, reason: collision with root package name */
    public static final String f9773f = "settings";
    public static final String f0 = "isOneFlow";

    /* renamed from: g, reason: collision with root package name */
    public static final String f9774g = "waterfall";
    public static final String g0 = "dlpl";

    /* renamed from: h, reason: collision with root package name */
    public static final String f9775h = "genericParams";
    public static final String h0 = "mt";

    /* renamed from: i, reason: collision with root package name */
    public static final String f9776i = "configurations";
    public static final String i0 = "adUnit";

    /* renamed from: j, reason: collision with root package name */
    public static final String f9777j = "instances";
    public static final String j0 = "isDemandOnly";

    /* renamed from: k, reason: collision with root package name */
    public static final String f9778k = "${AUCTION_LOSS}";
    public static final String k0 = "doNotEncryptResponse";

    /* renamed from: l, reason: collision with root package name */
    public static final String f9779l = "${AUCTION_MBR}";
    private static final String l0 = "testSuite";

    /* renamed from: m, reason: collision with root package name */
    public static final String f9780m = "${AUCTION_PRICE}";
    private static final String m0 = "test";

    /* renamed from: n, reason: collision with root package name */
    public static final String f9781n = "${DYNAMIC_DEMAND_SOURCE}";
    public static final String n0 = "parallelLoad";

    /* renamed from: o, reason: collision with root package name */
    public static final String f9782o = "${INSTANCE}";
    public static final String o0 = "bidderExclusive";

    /* renamed from: p, reason: collision with root package name */
    public static final String f9783p = "${INSTANCE_TYPE}";
    public static final String p0 = "showPriorityEnabled";

    /* renamed from: q, reason: collision with root package name */
    public static final String f9784q = "${PLACEMENT_NAME}";
    public static final boolean q0 = false;

    /* renamed from: r, reason: collision with root package name */
    private static final String f9785r = "adMarkup";
    private static g r0 = new g();

    /* renamed from: s, reason: collision with root package name */
    private static final String f9786s = "dynamicDemandSource";
    private static final String t = "params";
    private static final String u = "advId";
    private static final String v = "advIdType";
    private static final String w = "applicationKey";
    private static final String x = "applicationUserId";
    private static final String y = "appVersion";
    private static final String z = "auctionData";

    /* renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f9787a = new AtomicBoolean(false);

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private String f9788a;

        /* renamed from: b, reason: collision with root package name */
        private List<p> f9789b;

        /* renamed from: c, reason: collision with root package name */
        private p f9790c;

        /* renamed from: d, reason: collision with root package name */
        private JSONObject f9791d;

        /* renamed from: e, reason: collision with root package name */
        private JSONObject f9792e;

        /* renamed from: f, reason: collision with root package name */
        private int f9793f;

        /* renamed from: g, reason: collision with root package name */
        private String f9794g;

        /* renamed from: h, reason: collision with root package name */
        private com.ironsource.mediationsdk.auction.a f9795h;

        public a(String str) {
            this.f9788a = str;
        }

        public String a() {
            return this.f9788a;
        }

        public JSONObject b() {
            return this.f9792e;
        }

        public int c() {
            return this.f9793f;
        }

        public String d() {
            return this.f9794g;
        }

        public p e() {
            return this.f9790c;
        }

        public JSONObject f() {
            return this.f9791d;
        }

        public com.ironsource.mediationsdk.auction.a g() {
            return this.f9795h;
        }

        public List<p> h() {
            return this.f9789b;
        }
    }

    static class b implements Runnable {

        /* renamed from: d, reason: collision with root package name */
        private static final int f9796d = 15000;

        /* renamed from: a, reason: collision with root package name */
        private String f9797a;

        /* renamed from: b, reason: collision with root package name */
        private String f9798b;

        /* renamed from: c, reason: collision with root package name */
        private String f9799c;

        public b(String str, String str2, String str3) {
            this.f9797a = str;
            this.f9798b = str2;
            this.f9799c = str3;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0057 A[Catch: Exception -> 0x0087, TRY_LEAVE, TryCatch #0 {Exception -> 0x0087, blocks: (B:3:0x0020, B:10:0x0057), top: B:2:0x0020 }] */
        /* JADX WARN: Removed duplicated region for block: B:14:? A[RETURN, SYNTHETIC] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void run() {
            /*
                r8 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = r8.f9797a
                r0.append(r1)
                java.lang.String r1 = ";"
                r0.append(r1)
                java.lang.String r2 = r8.f9798b
                r0.append(r2)
                r0.append(r1)
                java.lang.String r2 = r8.f9799c
                r0.append(r2)
                java.lang.String r0 = r0.toString()
                java.net.URL r2 = new java.net.URL     // Catch: java.lang.Exception -> L87
                java.lang.String r3 = r8.f9799c     // Catch: java.lang.Exception -> L87
                r2.<init>(r3)     // Catch: java.lang.Exception -> L87
                java.net.URLConnection r2 = r2.openConnection()     // Catch: java.lang.Exception -> L87
                java.net.HttpURLConnection r2 = (java.net.HttpURLConnection) r2     // Catch: java.lang.Exception -> L87
                java.lang.String r3 = "GET"
                r2.setRequestMethod(r3)     // Catch: java.lang.Exception -> L87
                r3 = 15000(0x3a98, float:2.102E-41)
                r2.setReadTimeout(r3)     // Catch: java.lang.Exception -> L87
                r2.setConnectTimeout(r3)     // Catch: java.lang.Exception -> L87
                r2.connect()     // Catch: java.lang.Exception -> L87
                int r3 = r2.getResponseCode()     // Catch: java.lang.Exception -> L87
                java.lang.String r4 = r2.getResponseMessage()     // Catch: java.lang.Exception -> L87
                r2.disconnect()     // Catch: java.lang.Exception -> L87
                r2 = 200(0xc8, float:2.8E-43)
                r5 = 1
                if (r3 == r2) goto L54
                r2 = 204(0xcc, float:2.86E-43)
                if (r3 != r2) goto L52
                goto L54
            L52:
                r2 = 0
                goto L55
            L54:
                r2 = 1
            L55:
                if (r2 != 0) goto La8
                org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Exception -> L87
                r2.<init>()     // Catch: java.lang.Exception -> L87
                java.lang.String r6 = "provider"
                java.lang.String r7 = "Mediation"
                r2.put(r6, r7)     // Catch: java.lang.Exception -> L87
                java.lang.String r6 = "programmatic"
                r2.put(r6, r5)     // Catch: java.lang.Exception -> L87
                java.lang.String r5 = "ext1"
                r2.put(r5, r0)     // Catch: java.lang.Exception -> L87
                java.lang.String r5 = "errorCode"
                r2.put(r5, r3)     // Catch: java.lang.Exception -> L87
                java.lang.String r3 = "reason"
                r2.put(r3, r4)     // Catch: java.lang.Exception -> L87
                com.ironsource.eventsmodule.b r3 = new com.ironsource.eventsmodule.b     // Catch: java.lang.Exception -> L87
                r4 = 81320(0x13da8, float:1.13954E-40)
                r3.<init>(r4, r2)     // Catch: java.lang.Exception -> L87
                com.ironsource.mediationsdk.events.i r2 = com.ironsource.mediationsdk.events.i.i()     // Catch: java.lang.Exception -> L87
                r2.a(r3)     // Catch: java.lang.Exception -> L87
                goto La8
            L87:
                r2 = move-exception
                r2.printStackTrace()
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                java.lang.String r4 = "Send auction url failed with params - "
                r3.<init>(r4)
                r3.append(r0)
                r3.append(r1)
                java.lang.String r0 = r2.getMessage()
                r3.append(r0)
                java.lang.String r0 = r3.toString()
                com.ironsource.mediationsdk.logger.IronLog r1 = com.ironsource.mediationsdk.logger.IronLog.INTERNAL
                r1.error(r0)
            La8:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.g.b.run():void");
        }
    }

    private enum c {
        NOT_SECURE,
        SECURE
    }

    private c a() {
        c cVar = c.SECURE;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 28) {
            if (!NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted()) {
                return cVar;
            }
        } else if (i2 >= 23) {
            if (!((ContextProvider.getInstance().getApplicationContext().getApplicationInfo().flags & 134217728) != 0)) {
                return cVar;
            }
        }
        return c.NOT_SECURE;
    }

    private String a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return "";
        }
        double parseDouble = Double.parseDouble(str);
        return Double.parseDouble(str2) == 0.0d ? "" : String.valueOf(Math.round((parseDouble / r7) * 1000.0d) / 1000.0d);
    }

    private JSONObject a(JSONObject jSONObject, List<String> list) {
        if (list.isEmpty()) {
            list = com.ironsource.environment.n.y1;
        }
        return d(jSONObject, list);
    }

    private String b() {
        return Locale.getDefault().getLanguage();
    }

    private JSONObject b(JSONObject jSONObject, List<String> list) {
        return list.isEmpty() ? jSONObject : d(jSONObject, list);
    }

    public static g c() {
        return r0;
    }

    private JSONObject c(JSONObject jSONObject, List<String> list) {
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObject != null) {
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                try {
                    String a2 = a(com.ironsource.environment.n.z1, next);
                    if ((list.isEmpty() && !com.ironsource.environment.n.y1.contains(a2) && !a2.startsWith(com.ironsource.environment.n.r1)) || list.contains(a2)) {
                        jSONObject2.put(a2, jSONObject.opt(next));
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }
        return jSONObject2;
    }

    private JSONObject d(JSONObject jSONObject, List<String> list) {
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObject != null) {
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                try {
                    if (list.contains(next)) {
                        jSONObject2.put(next, jSONObject.opt(next));
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }
        return jSONObject2;
    }

    public p a(String str, List<p> list) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (list.get(i2).c().equals(str)) {
                return list.get(i2);
            }
        }
        return null;
    }

    public String a(String str, int i2, p pVar, String str2, String str3, String str4) {
        String h2 = pVar.h();
        return a(str, pVar.c(), i2, c().d(pVar.j()), h2, c().a(h2, str2), str3, str4);
    }

    public String a(String str, String str2, int i2, String str3, String str4, String str5, String str6, String str7) {
        return str.replace(f9780m, str4).replace(f9778k, str6).replace(f9779l, str5).replace(f9782o, str2).replace(f9783p, Integer.toString(i2)).replace(f9781n, str3).replace(f9784q, str7);
    }

    String a(HashMap<String, String> hashMap, String str) {
        return hashMap.containsKey(str) ? hashMap.get(str) : str;
    }

    String a(JSONObject jSONObject) {
        return IronSourceAES.encode(com.ironsource.mediationsdk.utils.f.b().c(), jSONObject.toString());
    }

    String a(JSONObject jSONObject, String str) {
        if (!jSONObject.has(str)) {
            return str;
        }
        int i2 = 0;
        String str2 = str;
        while (jSONObject.has(str2)) {
            i2++;
            str2 = str + "_" + i2;
        }
        return str2;
    }

    JSONObject a(Context context, Map<String, Object> map, List<String> list, k kVar, int i2, String str, com.ironsource.mediationsdk.utils.d dVar, ISBannerSize iSBannerSize, JSONObject jSONObject, boolean z2, boolean z3) throws JSONException {
        String str2;
        JSONObject jSONObject2 = new JSONObject();
        Iterator<String> it = map.keySet().iterator();
        while (true) {
            str2 = "";
            if (!it.hasNext()) {
                break;
            }
            String next = it.next();
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("instanceType", 2);
            jSONObject3.put(D, new JSONObject((Map) map.get(next)));
            jSONObject3.put(Y, kVar != null ? kVar.a(next) : "");
            if (z3) {
                jSONObject3.put(m0, 1);
            }
            jSONObject2.put(next, jSONObject3);
        }
        if (list != null) {
            for (String str3 : list) {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("instanceType", 1);
                jSONObject4.put(Y, kVar != null ? kVar.a(str3) : "");
                jSONObject2.put(str3, jSONObject4);
            }
        }
        ConcurrentHashMap<String, List<String>> c2 = d.b().c();
        c2.putAll(h0.b().c());
        JSONObject jSONObject5 = new JSONObject();
        for (Map.Entry<String, List<String>> entry : c2.entrySet()) {
            jSONObject5.put(entry.getKey(), TextUtils.join(",", entry.getValue()));
        }
        a(new a.b(null).a(), false);
        JSONObject jSONObject6 = new JSONObject();
        String q2 = g0.o().q();
        if (!TextUtils.isEmpty(q2)) {
            jSONObject6.put("applicationUserId", q2);
        }
        Boolean j2 = g0.o().j();
        if (j2 != null) {
            jSONObject6.put("consent", j2.booleanValue() ? 1 : 0);
        }
        jSONObject6.put("mobileCarrier", com.ironsource.services.a.x(context));
        jSONObject6.put("connectionType", IronSourceUtils.getConnectionType(context));
        jSONObject6.put("deviceOS", DtbConstants.NATIVE_OS_NAME);
        jSONObject6.put("deviceWidth", context.getResources().getConfiguration().screenWidthDp);
        jSONObject6.put("deviceHeight", context.getResources().getConfiguration().screenHeightDp);
        jSONObject6.put("deviceOSVersion", Build.VERSION.SDK_INT + "(" + Build.VERSION.RELEASE + ")");
        jSONObject6.put("deviceModel", Build.MODEL);
        jSONObject6.put("deviceMake", Build.MANUFACTURER);
        jSONObject6.put("bundleId", context.getPackageName());
        jSONObject6.put("appVersion", com.ironsource.environment.c.b(context, context.getPackageName()));
        jSONObject6.put("clientTimestamp", new Date().getTime());
        jSONObject6.put("fs", IronSourceUtils.getFirstSession(context) ? 1 : 0);
        jSONObject6.put(E, com.ironsource.services.a.f());
        jSONObject6.put(Q, IronSourceUtils.getDeviceType(context));
        jSONObject6.put(L, b());
        jSONObject6.put(a0, a().ordinal());
        if (iSBannerSize != null) {
            jSONObject6.put("bannerSize", iSBannerSize.getDescription());
            jSONObject6.put(C, iSBannerSize.getWidth());
            jSONObject6.put(A, iSBannerSize.getHeight());
        }
        String N2 = com.ironsource.services.a.N(context);
        if (TextUtils.isEmpty(N2)) {
            N2 = com.ironsource.services.a.z(context);
            if (!TextUtils.isEmpty(N2)) {
                str2 = IronSourceConstants.TYPE_UUID;
            }
        } else {
            str2 = IronSourceConstants.TYPE_GAID;
        }
        if (!TextUtils.isEmpty(N2)) {
            jSONObject6.put("advId", N2);
            jSONObject6.put("advIdType", str2);
        }
        String O2 = com.ironsource.services.a.O(context);
        if (!TextUtils.isEmpty(O2)) {
            jSONObject6.put("isLimitAdTrackingEnabled", O2);
        }
        String P2 = com.ironsource.services.a.P(context);
        if (!TextUtils.isEmpty(P2)) {
            jSONObject6.put("asid", P2);
        }
        String f2 = com.ironsource.services.a.f(context);
        if (!TextUtils.isEmpty(f2)) {
            jSONObject6.put("auid", f2);
        }
        JSONObject jSONObject7 = new JSONObject();
        jSONObject7.put("applicationKey", g0.o().p());
        jSONObject7.put("SDKVersion", IronSourceUtils.getSDKVersion());
        jSONObject7.put(G, jSONObject6);
        jSONObject7.put("sessionDepth", i2);
        jSONObject7.put("sessionId", str);
        jSONObject7.put("instances", jSONObject2);
        jSONObject7.put(z, dVar.a());
        jSONObject7.put(W, jSONObject5);
        if (jSONObject != null) {
            jSONObject7.put(com.ironsource.environment.globaldata.a.J0, jSONObject);
        }
        if (z2) {
            jSONObject7.put(l0, 1);
        }
        return jSONObject7;
    }

    JSONObject a(o oVar) throws JSONException {
        boolean z2;
        boolean z3;
        ISBannerSize iSBannerSize;
        IronSource.AD_UNIT b2 = oVar.b();
        boolean isEncryptedResponse = oVar.getIsEncryptedResponse();
        Map<String, Object> e2 = oVar.e();
        List<String> i2 = oVar.i();
        k auctionHistory = oVar.getAuctionHistory();
        int sessionDepth = oVar.getSessionDepth();
        ISBannerSize bannerSize = oVar.getBannerSize();
        IronSourceSegment segment = oVar.getSegment();
        boolean testSuiteLaunched = oVar.getTestSuiteLaunched();
        boolean useTestAds = oVar.getUseTestAds();
        ArrayList<n> h2 = oVar.h();
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        Iterator<String> it = e2.keySet().iterator();
        while (true) {
            z2 = testSuiteLaunched;
            z3 = isEncryptedResponse;
            String str = "";
            iSBannerSize = bannerSize;
            if (!it.hasNext()) {
                break;
            }
            String next = it.next();
            Iterator<String> it2 = it;
            JSONObject jSONObject3 = new JSONObject();
            IronSourceSegment ironSourceSegment = segment;
            jSONObject3.put(com.ironsource.environment.globaldata.a.h0, 2);
            jSONObject3.put(com.ironsource.environment.globaldata.a.Y, new JSONObject((Map) e2.get(next)));
            if (auctionHistory != null) {
                str = auctionHistory.a(next);
            }
            jSONObject3.put(com.ironsource.environment.globaldata.a.k0, str);
            jSONObject3.put("ts", useTestAds ? 1 : 0);
            jSONObject2.put(next, jSONObject3);
            testSuiteLaunched = z2;
            isEncryptedResponse = z3 ? 1 : 0;
            bannerSize = iSBannerSize;
            it = it2;
            segment = ironSourceSegment;
        }
        IronSourceSegment ironSourceSegment2 = segment;
        for (String str2 : i2) {
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put(com.ironsource.environment.globaldata.a.h0, 1);
            jSONObject4.put(com.ironsource.environment.globaldata.a.k0, auctionHistory != null ? auctionHistory.a(str2) : "");
            jSONObject2.put(str2, jSONObject4);
        }
        Iterator<n> it3 = h2.iterator();
        while (it3.hasNext()) {
            n next2 = it3.next();
            JSONObject jSONObject5 = new JSONObject();
            jSONObject5.put(com.ironsource.environment.globaldata.a.h0, next2.e() ? 2 : 1);
            Map<String, Object> f2 = next2.f();
            if (!f2.isEmpty()) {
                jSONObject5.put(com.ironsource.environment.globaldata.a.Y, new JSONObject(f2));
            }
            jSONObject5.put(com.ironsource.environment.globaldata.a.k0, auctionHistory != null ? auctionHistory.a(next2.g()) : "");
            jSONObject5.put("ts", useTestAds ? 1 : 0);
            if (!next2.getPlumbus().isEmpty()) {
                jSONObject5.put(g0, next2.getPlumbus());
            }
            jSONObject2.put(next2.g(), jSONObject5);
        }
        jSONObject.put(com.ironsource.environment.globaldata.a.g0, jSONObject2);
        if (oVar.getIsOneFlow()) {
            jSONObject.put(com.ironsource.environment.globaldata.a.W0, 1);
        }
        if (oVar.getIsDemandOnly()) {
            jSONObject.put("do", 1);
        }
        JSONObject a2 = new a.b(p.a.a(b2)).a();
        a(a2, false);
        a2.put(com.ironsource.environment.globaldata.a.i0, sessionDepth);
        a2.put(com.ironsource.environment.globaldata.a.j0, a().ordinal());
        if (ironSourceSegment2 != null) {
            a2.put(com.ironsource.environment.globaldata.a.J0, ironSourceSegment2.toJson());
        }
        jSONObject.put(com.ironsource.environment.globaldata.a.d0, a2);
        if (iSBannerSize != null) {
            JSONObject jSONObject6 = new JSONObject();
            jSONObject6.put(com.ironsource.environment.globaldata.a.a0, iSBannerSize.getDescription());
            jSONObject6.put(com.ironsource.environment.globaldata.a.c0, iSBannerSize.getWidth());
            jSONObject6.put(com.ironsource.environment.globaldata.a.b0, iSBannerSize.getHeight());
            jSONObject.put(com.ironsource.environment.globaldata.a.Z, jSONObject6);
        }
        jSONObject.put(com.ironsource.environment.globaldata.a.X, b2.toString());
        jSONObject.put(com.ironsource.environment.globaldata.a.e0, !z3 ? 1 : 0);
        Object remove = a2.remove(com.ironsource.environment.globaldata.a.S0);
        if (remove != null) {
            jSONObject.put(com.ironsource.environment.globaldata.a.S0, remove);
        }
        if (z2) {
            jSONObject.put(com.ironsource.environment.globaldata.a.Q0, 1);
        }
        return jSONObject;
    }

    public JSONObject a(String str) {
        try {
            return new JSONObject(IronSourceAES.decode(com.ironsource.mediationsdk.utils.f.b().c(), str));
        } catch (Exception unused) {
            return null;
        }
    }

    JSONObject a(JSONObject jSONObject, JSONObject jSONObject2, List<String> list) {
        JSONObject a2 = a(e1.f().g(), list);
        a(a2, c(jSONObject, list));
        a(a2, b(jSONObject2, list));
        return a2;
    }

    public void a(String str, String str2, String str3) {
        IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(new b(str, str2, str3));
    }

    void a(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject2 == null) {
            return;
        }
        Iterator<String> keys = jSONObject2.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            try {
                jSONObject.put(a(jSONObject, next), jSONObject2.opt(next));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public void a(JSONObject jSONObject, boolean z2) {
        if (jSONObject == null || jSONObject.length() <= 0 || TextUtils.isEmpty(jSONObject.optString(com.ironsource.environment.globaldata.a.L0)) || !this.f9787a.compareAndSet(false, true)) {
            return;
        }
        com.ironsource.mediationsdk.events.i.i().a(new com.ironsource.eventsmodule.b(IronSourceConstants.TROUBLESHOOTING_MEDIATION_TCS_CALCULATED, IronSourceUtils.getMediationAdditionalData(z2, true, -1)));
    }

    public a b(JSONObject jSONObject) throws JSONException {
        String optString = jSONObject.optString("auctionId");
        if (TextUtils.isEmpty(optString)) {
            throw new JSONException("Invalid auction response - auction id is missing");
        }
        a aVar = new a(optString);
        if (jSONObject.has(f9773f)) {
            JSONObject jSONObject2 = jSONObject.getJSONObject(f9773f);
            aVar.f9790c = new p(jSONObject2);
            r3 = jSONObject2.has(f9771d) ? jSONObject2.optJSONObject(f9771d) : null;
            if (jSONObject2.has("genericParams")) {
                aVar.f9791d = jSONObject2.optJSONObject("genericParams");
            }
            if (jSONObject2.has(f9776i)) {
                aVar.f9792e = jSONObject2.optJSONObject(f9776i);
            }
            if (jSONObject2.has("instances")) {
                aVar.f9795h = new a.C0225a(jSONObject2.optJSONObject("instances"));
            }
        }
        aVar.f9789b = new ArrayList();
        if (jSONObject.has(f9774g)) {
            JSONArray jSONArray = jSONObject.getJSONArray(f9774g);
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                p pVar = new p(jSONArray.getJSONObject(i2), i2, r3);
                if (!pVar.l()) {
                    aVar.f9793f = 1002;
                    aVar.f9794g = "waterfall " + i2;
                    IronLog.INTERNAL.verbose("AuctionResponseItem " + i2 + " not valid - parsing error");
                    throw new JSONException("invalid response");
                }
                aVar.f9789b.add(pVar);
            }
        }
        return aVar;
    }

    public String b(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return str;
            }
            JSONObject jSONObject = new JSONObject(str);
            return jSONObject.has("adMarkup") ? jSONObject.getString("adMarkup") : str;
        } catch (JSONException e2) {
            e2.printStackTrace();
            IronLog.INTERNAL.error("exception " + e2.getMessage());
            return str;
        }
    }

    public Map<String, String> c(String str) {
        HashMap hashMap = new HashMap();
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("params")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("params");
                Iterator<String> keys = jSONObject2.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    Object obj = jSONObject2.get(next);
                    if (obj instanceof String) {
                        hashMap.put(next, (String) obj);
                    }
                }
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
            IronLog.INTERNAL.error("exception " + e2.getMessage());
        }
        return hashMap;
    }

    public String d(String str) {
        String str2 = "";
        try {
            if (TextUtils.isEmpty(str) || !p.c.a(str)) {
                return "";
            }
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("params")) {
                return "";
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject("params");
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.verbose("parameters = " + jSONObject2);
            if (!jSONObject2.has("dynamicDemandSource")) {
                return "";
            }
            str2 = jSONObject2.getString("dynamicDemandSource");
            ironLog.verbose("demand source = " + str2);
            return str2;
        } catch (JSONException e2) {
            e2.printStackTrace();
            IronLog.INTERNAL.error("exception " + e2.getMessage());
            return str2;
        }
    }
}
