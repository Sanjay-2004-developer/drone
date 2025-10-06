package com.ironsource.mediationsdk;

import android.content.Context;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
import android.text.TextUtils;
import com.amazon.device.ads.DtbConstants;
import com.ironsource.environment.C6889c;
import com.ironsource.environment.C6905n;
import com.ironsource.environment.ContextProvider;
import com.ironsource.environment.globaldata.C6894a;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.eventsmodule.C6924b;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.auction.InterfaceC6982a;
import com.ironsource.mediationsdk.events.C7038i;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.C7142d;
import com.ironsource.mediationsdk.utils.C7144f;
import com.ironsource.mediationsdk.utils.IronSourceAES;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.services.C7300a;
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
import p000a.C0001b;
import p441p.C8901a;
import p441p.C8903c;

/* renamed from: com.ironsource.mediationsdk.g */
/* loaded from: classes3.dex */
public class C7043g {

    /* renamed from: A */
    private static final String f15768A = "bannerHeight";

    /* renamed from: B */
    private static final String f15769B = "bannerSize";

    /* renamed from: C */
    private static final String f15770C = "bannerWidth";

    /* renamed from: D */
    private static final String f15771D = "biddingAdditionalData";

    /* renamed from: E */
    private static final String f15772E = "browserUserAgent";

    /* renamed from: F */
    private static final String f15773F = "bundleId";

    /* renamed from: G */
    private static final String f15774G = "clientParams";

    /* renamed from: H */
    private static final String f15775H = "clientTimestamp";

    /* renamed from: I */
    private static final String f15776I = "consent";

    /* renamed from: J */
    private static final String f15777J = "connectionType";

    /* renamed from: K */
    private static final String f15778K = "deviceHeight";

    /* renamed from: L */
    private static final String f15779L = "deviceLang";

    /* renamed from: M */
    private static final String f15780M = "deviceMake";

    /* renamed from: N */
    private static final String f15781N = "deviceModel";

    /* renamed from: O */
    private static final String f15782O = "deviceOS";

    /* renamed from: P */
    private static final String f15783P = "deviceOSVersion";

    /* renamed from: Q */
    private static final String f15784Q = "deviceType";

    /* renamed from: R */
    private static final String f15785R = "deviceWidth";

    /* renamed from: S */
    private static final String f15786S = "fs";

    /* renamed from: T */
    private static final String f15787T = "instances";

    /* renamed from: U */
    private static final String f15788U = "instanceType";

    /* renamed from: V */
    private static final String f15789V = "isLimitAdTrackingEnabled";

    /* renamed from: W */
    private static final String f15790W = "metaData";

    /* renamed from: X */
    private static final String f15791X = "mobileCarrier";

    /* renamed from: Y */
    private static final String f15792Y = "performance";

    /* renamed from: Z */
    private static final String f15793Z = "SDKVersion";

    /* renamed from: a0 */
    private static final String f15794a0 = "secure";

    /* renamed from: b */
    private static final String f15795b = "AuctionDataUtils";

    /* renamed from: b0 */
    private static final String f15796b0 = "sessionDepth";

    /* renamed from: c */
    public static final String f15797c = "auctionId";

    /* renamed from: c0 */
    private static final String f15798c0 = "sessionId";

    /* renamed from: d */
    public static final String f15799d = "armData";

    /* renamed from: d0 */
    private static final String f15800d0 = "auid";

    /* renamed from: e */
    public static final String f15801e = "isAdUnitCapped";

    /* renamed from: e0 */
    private static final String f15802e0 = "";

    /* renamed from: f */
    public static final String f15803f = "settings";

    /* renamed from: f0 */
    public static final String f15804f0 = "isOneFlow";

    /* renamed from: g */
    public static final String f15805g = "waterfall";

    /* renamed from: g0 */
    public static final String f15806g0 = "dlpl";

    /* renamed from: h */
    public static final String f15807h = "genericParams";

    /* renamed from: h0 */
    public static final String f15808h0 = "mt";

    /* renamed from: i */
    public static final String f15809i = "configurations";

    /* renamed from: i0 */
    public static final String f15810i0 = "adUnit";

    /* renamed from: j */
    public static final String f15811j = "instances";

    /* renamed from: j0 */
    public static final String f15812j0 = "isDemandOnly";

    /* renamed from: k */
    public static final String f15813k = "${AUCTION_LOSS}";

    /* renamed from: k0 */
    public static final String f15814k0 = "doNotEncryptResponse";

    /* renamed from: l */
    public static final String f15815l = "${AUCTION_MBR}";

    /* renamed from: l0 */
    private static final String f15816l0 = "testSuite";

    /* renamed from: m */
    public static final String f15817m = "${AUCTION_PRICE}";

    /* renamed from: m0 */
    private static final String f15818m0 = "test";

    /* renamed from: n */
    public static final String f15819n = "${DYNAMIC_DEMAND_SOURCE}";

    /* renamed from: n0 */
    public static final String f15820n0 = "parallelLoad";

    /* renamed from: o */
    public static final String f15821o = "${INSTANCE}";

    /* renamed from: o0 */
    public static final String f15822o0 = "bidderExclusive";

    /* renamed from: p */
    public static final String f15823p = "${INSTANCE_TYPE}";

    /* renamed from: p0 */
    public static final String f15824p0 = "showPriorityEnabled";

    /* renamed from: q */
    public static final String f15825q = "${PLACEMENT_NAME}";

    /* renamed from: q0 */
    public static final boolean f15826q0 = false;

    /* renamed from: r */
    private static final String f15827r = "adMarkup";

    /* renamed from: r0 */
    private static C7043g f15828r0 = new C7043g();

    /* renamed from: s */
    private static final String f15829s = "dynamicDemandSource";

    /* renamed from: t */
    private static final String f15830t = "params";

    /* renamed from: u */
    private static final String f15831u = "advId";

    /* renamed from: v */
    private static final String f15832v = "advIdType";

    /* renamed from: w */
    private static final String f15833w = "applicationKey";

    /* renamed from: x */
    private static final String f15834x = "applicationUserId";

    /* renamed from: y */
    private static final String f15835y = "appVersion";

    /* renamed from: z */
    private static final String f15836z = "auctionData";

    /* renamed from: a */
    private final AtomicBoolean f15837a = new AtomicBoolean(false);

    /* renamed from: com.ironsource.mediationsdk.g$a */
    public static class a {

        /* renamed from: a */
        private String f15838a;

        /* renamed from: b */
        private List<C7098p> f15839b;

        /* renamed from: c */
        private C7098p f15840c;

        /* renamed from: d */
        private JSONObject f15841d;

        /* renamed from: e */
        private JSONObject f15842e;

        /* renamed from: f */
        private int f15843f;

        /* renamed from: g */
        private String f15844g;

        /* renamed from: h */
        private InterfaceC6982a f15845h;

        public a(String str) {
            this.f15838a = str;
        }

        /* renamed from: a */
        public String m21527a() {
            return this.f15838a;
        }

        /* renamed from: b */
        public JSONObject m21528b() {
            return this.f15842e;
        }

        /* renamed from: c */
        public int m21529c() {
            return this.f15843f;
        }

        /* renamed from: d */
        public String m21530d() {
            return this.f15844g;
        }

        /* renamed from: e */
        public C7098p m21531e() {
            return this.f15840c;
        }

        /* renamed from: f */
        public JSONObject m21532f() {
            return this.f15841d;
        }

        /* renamed from: g */
        public InterfaceC6982a m21533g() {
            return this.f15845h;
        }

        /* renamed from: h */
        public List<C7098p> m21534h() {
            return this.f15839b;
        }
    }

    /* renamed from: com.ironsource.mediationsdk.g$b */
    static class b implements Runnable {

        /* renamed from: d */
        private static final int f15846d = 15000;

        /* renamed from: a */
        private String f15847a;

        /* renamed from: b */
        private String f15848b;

        /* renamed from: c */
        private String f15849c;

        public b(String str, String str2, String str3) {
            this.f15847a = str;
            this.f15848b = str2;
            this.f15849c = str3;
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
                java.lang.String r1 = r8.f15847a
                r0.append(r1)
                java.lang.String r1 = ";"
                r0.append(r1)
                java.lang.String r2 = r8.f15848b
                r0.append(r2)
                r0.append(r1)
                java.lang.String r2 = r8.f15849c
                r0.append(r2)
                java.lang.String r0 = r0.toString()
                java.net.URL r2 = new java.net.URL     // Catch: java.lang.Exception -> L87
                java.lang.String r3 = r8.f15849c     // Catch: java.lang.Exception -> L87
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
                com.ironsource.mediationsdk.events.i r2 = com.ironsource.mediationsdk.events.C7038i.m21482i()     // Catch: java.lang.Exception -> L87
                r2.mo20696a(r3)     // Catch: java.lang.Exception -> L87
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
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.C7043g.b.run():void");
        }
    }

    /* renamed from: com.ironsource.mediationsdk.g$c */
    private enum c {
        NOT_SECURE,
        SECURE
    }

    /* renamed from: a */
    private c m21494a() {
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

    /* renamed from: a */
    private String m21495a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return "";
        }
        double parseDouble = Double.parseDouble(str);
        return Double.parseDouble(str2) == 0.0d ? "" : String.valueOf(Math.round((parseDouble / r7) * 1000.0d) / 1000.0d);
    }

    /* renamed from: a */
    private JSONObject m21496a(JSONObject jSONObject, List<String> list) {
        if (list.isEmpty()) {
            list = C6905n.f14886y1;
        }
        return m21501d(jSONObject, list);
    }

    /* renamed from: b */
    private String m21497b() {
        return Locale.getDefault().getLanguage();
    }

    /* renamed from: b */
    private JSONObject m21498b(JSONObject jSONObject, List<String> list) {
        return list.isEmpty() ? jSONObject : m21501d(jSONObject, list);
    }

    /* renamed from: c */
    public static C7043g m21499c() {
        return f15828r0;
    }

    /* renamed from: c */
    private JSONObject m21500c(JSONObject jSONObject, List<String> list) {
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObject != null) {
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                try {
                    String m21505a = m21505a(C6905n.f14889z1, next);
                    if ((list.isEmpty() && !C6905n.f14886y1.contains(m21505a) && !m21505a.startsWith(C6905n.f14865r1)) || list.contains(m21505a)) {
                        jSONObject2.put(m21505a, jSONObject.opt(next));
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }
        return jSONObject2;
    }

    /* renamed from: d */
    private JSONObject m21501d(JSONObject jSONObject, List<String> list) {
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

    /* renamed from: a */
    public C7098p m21502a(String str, List<C7098p> list) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (list.get(i2).m22208c().equals(str)) {
                return list.get(i2);
            }
        }
        return null;
    }

    /* renamed from: a */
    public String m21503a(String str, int i2, C7098p c7098p, String str2, String str3, String str4) {
        String m22213h = c7098p.m22213h();
        return m21504a(str, c7098p.m22208c(), i2, m21499c().m21518d(c7098p.m22215j()), m22213h, m21499c().m21495a(m22213h, str2), str3, str4);
    }

    /* renamed from: a */
    public String m21504a(String str, String str2, int i2, String str3, String str4, String str5, String str6, String str7) {
        return str.replace(f15817m, str4).replace(f15813k, str6).replace(f15815l, str5).replace(f15821o, str2).replace(f15823p, Integer.toString(i2)).replace(f15819n, str3).replace(f15825q, str7);
    }

    /* renamed from: a */
    String m21505a(HashMap<String, String> hashMap, String str) {
        return hashMap.containsKey(str) ? hashMap.get(str) : str;
    }

    /* renamed from: a */
    String m21506a(JSONObject jSONObject) {
        return IronSourceAES.encode(C7144f.m22609b().m22611c(), jSONObject.toString());
    }

    /* renamed from: a */
    String m21507a(JSONObject jSONObject, String str) {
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

    /* renamed from: a */
    JSONObject m21508a(Context context, Map<String, Object> map, List<String> list, C7058k c7058k, int i2, String str, C7142d c7142d, ISBannerSize iSBannerSize, JSONObject jSONObject, boolean z, boolean z2) throws JSONException {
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
            jSONObject3.put(f15771D, new JSONObject((Map) map.get(next)));
            jSONObject3.put(f15792Y, c7058k != null ? c7058k.m21832a(next) : "");
            if (z2) {
                jSONObject3.put(f15818m0, 1);
            }
            jSONObject2.put(next, jSONObject3);
        }
        if (list != null) {
            for (String str3 : list) {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("instanceType", 1);
                jSONObject4.put(f15792Y, c7058k != null ? c7058k.m21832a(str3) : "");
                jSONObject2.put(str3, jSONObject4);
            }
        }
        ConcurrentHashMap<String, List<String>> m21237c = C6996d.m21220b().m21237c();
        m21237c.putAll(C7049h0.m21734b().m21739c());
        JSONObject jSONObject5 = new JSONObject();
        for (Map.Entry<String, List<String>> entry : m21237c.entrySet()) {
            jSONObject5.put(entry.getKey(), TextUtils.join(",", entry.getValue()));
        }
        m21514a(new C0001b(null).m2a(), false);
        JSONObject jSONObject6 = new JSONObject();
        String m21682q = C7044g0.m21602o().m21682q();
        if (!TextUtils.isEmpty(m21682q)) {
            jSONObject6.put("applicationUserId", m21682q);
        }
        Boolean m21675j = C7044g0.m21602o().m21675j();
        if (m21675j != null) {
            jSONObject6.put("consent", m21675j.booleanValue() ? 1 : 0);
        }
        jSONObject6.put("mobileCarrier", C7300a.m23944x(context));
        jSONObject6.put("connectionType", IronSourceUtils.getConnectionType(context));
        jSONObject6.put("deviceOS", DtbConstants.NATIVE_OS_NAME);
        jSONObject6.put("deviceWidth", context.getResources().getConfiguration().screenWidthDp);
        jSONObject6.put("deviceHeight", context.getResources().getConfiguration().screenHeightDp);
        jSONObject6.put("deviceOSVersion", Build.VERSION.SDK_INT + "(" + Build.VERSION.RELEASE + ")");
        jSONObject6.put("deviceModel", Build.MODEL);
        jSONObject6.put("deviceMake", Build.MANUFACTURER);
        jSONObject6.put("bundleId", context.getPackageName());
        jSONObject6.put("appVersion", C6889c.m20533b(context, context.getPackageName()));
        jSONObject6.put("clientTimestamp", new Date().getTime());
        jSONObject6.put("fs", IronSourceUtils.getFirstSession(context) ? 1 : 0);
        jSONObject6.put(f15772E, C7300a.m23912f());
        jSONObject6.put(f15784Q, IronSourceUtils.getDeviceType(context));
        jSONObject6.put(f15779L, m21497b());
        jSONObject6.put(f15794a0, m21494a().ordinal());
        if (iSBannerSize != null) {
            jSONObject6.put("bannerSize", iSBannerSize.getDescription());
            jSONObject6.put(f15770C, iSBannerSize.getWidth());
            jSONObject6.put(f15768A, iSBannerSize.getHeight());
        }
        String m23890N = C7300a.m23890N(context);
        if (TextUtils.isEmpty(m23890N)) {
            m23890N = C7300a.m23946z(context);
            if (!TextUtils.isEmpty(m23890N)) {
                str2 = IronSourceConstants.TYPE_UUID;
            }
        } else {
            str2 = IronSourceConstants.TYPE_GAID;
        }
        if (!TextUtils.isEmpty(m23890N)) {
            jSONObject6.put("advId", m23890N);
            jSONObject6.put("advIdType", str2);
        }
        String m23891O = C7300a.m23891O(context);
        if (!TextUtils.isEmpty(m23891O)) {
            jSONObject6.put("isLimitAdTrackingEnabled", m23891O);
        }
        String m23892P = C7300a.m23892P(context);
        if (!TextUtils.isEmpty(m23892P)) {
            jSONObject6.put("asid", m23892P);
        }
        String m23913f = C7300a.m23913f(context);
        if (!TextUtils.isEmpty(m23913f)) {
            jSONObject6.put("auid", m23913f);
        }
        JSONObject jSONObject7 = new JSONObject();
        jSONObject7.put("applicationKey", C7044g0.m21602o().m21681p());
        jSONObject7.put("SDKVersion", IronSourceUtils.getSDKVersion());
        jSONObject7.put(f15774G, jSONObject6);
        jSONObject7.put("sessionDepth", i2);
        jSONObject7.put("sessionId", str);
        jSONObject7.put("instances", jSONObject2);
        jSONObject7.put(f15836z, c7142d.m22589a());
        jSONObject7.put(f15790W, jSONObject5);
        if (jSONObject != null) {
            jSONObject7.put(C6894a.f14618J0, jSONObject);
        }
        if (z) {
            jSONObject7.put(f15816l0, 1);
        }
        return jSONObject7;
    }

    /* renamed from: a */
    JSONObject m21509a(C7096o c7096o) throws JSONException {
        boolean z;
        boolean z2;
        ISBannerSize iSBannerSize;
        IronSource.AD_UNIT m22182b = c7096o.m22182b();
        boolean isEncryptedResponse = c7096o.getIsEncryptedResponse();
        Map<String, Object> m22189e = c7096o.m22189e();
        List<String> m22193i = c7096o.m22193i();
        C7058k auctionHistory = c7096o.getAuctionHistory();
        int sessionDepth = c7096o.getSessionDepth();
        ISBannerSize bannerSize = c7096o.getBannerSize();
        IronSourceSegment segment = c7096o.getSegment();
        boolean testSuiteLaunched = c7096o.getTestSuiteLaunched();
        boolean useTestAds = c7096o.getUseTestAds();
        ArrayList<C7094n> m22192h = c7096o.m22192h();
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        Iterator<String> it = m22189e.keySet().iterator();
        while (true) {
            z = testSuiteLaunched;
            z2 = isEncryptedResponse;
            String str = "";
            iSBannerSize = bannerSize;
            if (!it.hasNext()) {
                break;
            }
            String next = it.next();
            Iterator<String> it2 = it;
            JSONObject jSONObject3 = new JSONObject();
            IronSourceSegment ironSourceSegment = segment;
            jSONObject3.put(C6894a.f14664h0, 2);
            jSONObject3.put(C6894a.f14647Y, new JSONObject((Map) m22189e.get(next)));
            if (auctionHistory != null) {
                str = auctionHistory.m21832a(next);
            }
            jSONObject3.put(C6894a.f14670k0, str);
            jSONObject3.put("ts", useTestAds ? 1 : 0);
            jSONObject2.put(next, jSONObject3);
            testSuiteLaunched = z;
            isEncryptedResponse = z2 ? 1 : 0;
            bannerSize = iSBannerSize;
            it = it2;
            segment = ironSourceSegment;
        }
        IronSourceSegment ironSourceSegment2 = segment;
        for (String str2 : m22193i) {
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put(C6894a.f14664h0, 1);
            jSONObject4.put(C6894a.f14670k0, auctionHistory != null ? auctionHistory.m21832a(str2) : "");
            jSONObject2.put(str2, jSONObject4);
        }
        Iterator<C7094n> it3 = m22192h.iterator();
        while (it3.hasNext()) {
            C7094n next2 = it3.next();
            JSONObject jSONObject5 = new JSONObject();
            jSONObject5.put(C6894a.f14664h0, next2.m22122e() ? 2 : 1);
            Map<String, Object> m22123f = next2.m22123f();
            if (!m22123f.isEmpty()) {
                jSONObject5.put(C6894a.f14647Y, new JSONObject(m22123f));
            }
            jSONObject5.put(C6894a.f14670k0, auctionHistory != null ? auctionHistory.m21832a(next2.m22124g()) : "");
            jSONObject5.put("ts", useTestAds ? 1 : 0);
            if (!next2.getPlumbus().isEmpty()) {
                jSONObject5.put(f15806g0, next2.getPlumbus());
            }
            jSONObject2.put(next2.m22124g(), jSONObject5);
        }
        jSONObject.put(C6894a.f14662g0, jSONObject2);
        if (c7096o.getIsOneFlow()) {
            jSONObject.put(C6894a.f14644W0, 1);
        }
        if (c7096o.getIsDemandOnly()) {
            jSONObject.put("do", 1);
        }
        JSONObject m2a = new C0001b(C8901a.m29405a(m22182b)).m2a();
        m21514a(m2a, false);
        m2a.put(C6894a.f14666i0, sessionDepth);
        m2a.put(C6894a.f14668j0, m21494a().ordinal());
        if (ironSourceSegment2 != null) {
            m2a.put(C6894a.f14618J0, ironSourceSegment2.toJson());
        }
        jSONObject.put(C6894a.f14656d0, m2a);
        if (iSBannerSize != null) {
            JSONObject jSONObject6 = new JSONObject();
            jSONObject6.put(C6894a.f14650a0, iSBannerSize.getDescription());
            jSONObject6.put(C6894a.f14654c0, iSBannerSize.getWidth());
            jSONObject6.put(C6894a.f14652b0, iSBannerSize.getHeight());
            jSONObject.put(C6894a.f14648Z, jSONObject6);
        }
        jSONObject.put(C6894a.f14645X, m22182b.toString());
        jSONObject.put(C6894a.f14658e0, !z2 ? 1 : 0);
        Object remove = m2a.remove(C6894a.f14636S0);
        if (remove != null) {
            jSONObject.put(C6894a.f14636S0, remove);
        }
        if (z) {
            jSONObject.put(C6894a.f14632Q0, 1);
        }
        return jSONObject;
    }

    /* renamed from: a */
    public JSONObject m21510a(String str) {
        try {
            return new JSONObject(IronSourceAES.decode(C7144f.m22609b().m22611c(), str));
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    JSONObject m21511a(JSONObject jSONObject, JSONObject jSONObject2, List<String> list) {
        JSONObject m21496a = m21496a(C7029e1.m21396f().m21401g(), list);
        m21513a(m21496a, m21500c(jSONObject, list));
        m21513a(m21496a, m21498b(jSONObject2, list));
        return m21496a;
    }

    /* renamed from: a */
    public void m21512a(String str, String str2, String str3) {
        IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(new b(str, str2, str3));
    }

    /* renamed from: a */
    void m21513a(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject2 == null) {
            return;
        }
        Iterator<String> keys = jSONObject2.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            try {
                jSONObject.put(m21507a(jSONObject, next), jSONObject2.opt(next));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public void m21514a(JSONObject jSONObject, boolean z) {
        if (jSONObject == null || jSONObject.length() <= 0 || TextUtils.isEmpty(jSONObject.optString(C6894a.f14622L0)) || !this.f15837a.compareAndSet(false, true)) {
            return;
        }
        C7038i.m21482i().mo20696a(new C6924b(IronSourceConstants.TROUBLESHOOTING_MEDIATION_TCS_CALCULATED, IronSourceUtils.getMediationAdditionalData(z, true, -1)));
    }

    /* renamed from: b */
    public a m21515b(JSONObject jSONObject) throws JSONException {
        String optString = jSONObject.optString("auctionId");
        if (TextUtils.isEmpty(optString)) {
            throw new JSONException("Invalid auction response - auction id is missing");
        }
        a aVar = new a(optString);
        if (jSONObject.has(f15803f)) {
            JSONObject jSONObject2 = jSONObject.getJSONObject(f15803f);
            aVar.f15840c = new C7098p(jSONObject2);
            r3 = jSONObject2.has(f15799d) ? jSONObject2.optJSONObject(f15799d) : null;
            if (jSONObject2.has("genericParams")) {
                aVar.f15841d = jSONObject2.optJSONObject("genericParams");
            }
            if (jSONObject2.has(f15809i)) {
                aVar.f15842e = jSONObject2.optJSONObject(f15809i);
            }
            if (jSONObject2.has("instances")) {
                aVar.f15845h = new InterfaceC6982a.a(jSONObject2.optJSONObject("instances"));
            }
        }
        aVar.f15839b = new ArrayList();
        if (jSONObject.has(f15805g)) {
            JSONArray jSONArray = jSONObject.getJSONArray(f15805g);
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                C7098p c7098p = new C7098p(jSONArray.getJSONObject(i2), i2, r3);
                if (!c7098p.m22217l()) {
                    aVar.f15843f = 1002;
                    aVar.f15844g = "waterfall " + i2;
                    IronLog.INTERNAL.verbose("AuctionResponseItem " + i2 + " not valid - parsing error");
                    throw new JSONException("invalid response");
                }
                aVar.f15839b.add(c7098p);
            }
        }
        return aVar;
    }

    /* renamed from: b */
    public String m21516b(String str) {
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

    /* renamed from: c */
    public Map<String, String> m21517c(String str) {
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

    /* renamed from: d */
    public String m21518d(String str) {
        String str2 = "";
        try {
            if (TextUtils.isEmpty(str) || !C8903c.m29416a(str)) {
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
