package com.ironsource.mediationsdk;

import com.ironsource.mediationsdk.impressionData.ImpressionData;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class p {

    /* renamed from: n, reason: collision with root package name */
    public static final String f10259n = "adMarkup";

    /* renamed from: o, reason: collision with root package name */
    public static final String f10260o = "instance";

    /* renamed from: p, reason: collision with root package name */
    public static final String f10261p = "adData";

    /* renamed from: q, reason: collision with root package name */
    public static final String f10262q = "price";

    /* renamed from: r, reason: collision with root package name */
    public static final String f10263r = "serverData";

    /* renamed from: s, reason: collision with root package name */
    public static final String f10264s = "loadTimeout";
    public static final String t = "order";
    public static final String u = "show";
    public static final String v = "price";
    public static final String w = "notifications";
    public static final String x = "burl";
    public static final String y = "lurl";
    public static final String z = "nurl";

    /* renamed from: a, reason: collision with root package name */
    private String f10265a;

    /* renamed from: b, reason: collision with root package name */
    private String f10266b;

    /* renamed from: c, reason: collision with root package name */
    private JSONObject f10267c;

    /* renamed from: d, reason: collision with root package name */
    private String f10268d;

    /* renamed from: e, reason: collision with root package name */
    private Integer f10269e;

    /* renamed from: f, reason: collision with root package name */
    private int f10270f;

    /* renamed from: g, reason: collision with root package name */
    private int f10271g;

    /* renamed from: h, reason: collision with root package name */
    private int f10272h;

    /* renamed from: i, reason: collision with root package name */
    private final List<String> f10273i;

    /* renamed from: j, reason: collision with root package name */
    private final List<String> f10274j;

    /* renamed from: k, reason: collision with root package name */
    private final List<String> f10275k;

    /* renamed from: l, reason: collision with root package name */
    private ImpressionData f10276l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f10277m;

    public p(String str) {
        this.f10265a = null;
        this.f10266b = "";
        this.f10267c = null;
        this.f10268d = "";
        this.f10269e = null;
        this.f10270f = -1;
        this.f10271g = -1;
        this.f10272h = -1;
        this.f10273i = new ArrayList();
        this.f10274j = new ArrayList();
        this.f10275k = new ArrayList();
        this.f10276l = null;
        this.f10277m = true;
        this.f10265a = str;
    }

    public p(JSONObject jSONObject) {
        this(jSONObject, -1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x007b A[Catch: Exception -> 0x00c7, TryCatch #0 {Exception -> 0x00c7, blocks: (B:3:0x003c, B:5:0x0042, B:6:0x0048, B:8:0x004e, B:9:0x0061, B:10:0x0063, B:12:0x007b, B:13:0x008e, B:15:0x00ac, B:16:0x00bb, B:20:0x0053, B:22:0x0059), top: B:2:0x003c }] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00ac A[Catch: Exception -> 0x00c7, TryCatch #0 {Exception -> 0x00c7, blocks: (B:3:0x003c, B:5:0x0042, B:6:0x0048, B:8:0x004e, B:9:0x0061, B:10:0x0063, B:12:0x007b, B:13:0x008e, B:15:0x00ac, B:16:0x00bb, B:20:0x0053, B:22:0x0059), top: B:2:0x003c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public p(org.json.JSONObject r13, int r14, org.json.JSONObject r15) {
        /*
            r12 = this;
            java.lang.String r0 = "loadTimeout"
            java.lang.String r1 = "notifications"
            java.lang.String r2 = "serverData"
            java.lang.String r3 = "adMarkup"
            java.lang.String r4 = "instance"
            r12.<init>()
            r5 = 0
            r12.f10265a = r5
            java.lang.String r6 = ""
            r12.f10266b = r6
            r12.f10267c = r5
            r12.f10268d = r6
            r12.f10269e = r5
            r6 = -1
            r12.f10270f = r6
            r12.f10271g = r6
            r12.f10272h = r6
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r12.f10273i = r6
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            r12.f10274j = r7
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            r12.f10275k = r8
            r12.f10276l = r5
            r9 = 1
            r12.f10277m = r9
            r10 = 0
            boolean r11 = r13.has(r4)     // Catch: java.lang.Exception -> Lc7
            if (r11 == 0) goto L48
            java.lang.String r4 = r13.getString(r4)     // Catch: java.lang.Exception -> Lc7
            r12.f10265a = r4     // Catch: java.lang.Exception -> Lc7
        L48:
            boolean r4 = r13.has(r3)     // Catch: java.lang.Exception -> Lc7
            if (r4 == 0) goto L53
            java.lang.String r2 = r13.getString(r3)     // Catch: java.lang.Exception -> Lc7
            goto L61
        L53:
            boolean r3 = r13.has(r2)     // Catch: java.lang.Exception -> Lc7
            if (r3 == 0) goto L63
            org.json.JSONObject r2 = r13.getJSONObject(r2)     // Catch: java.lang.Exception -> Lc7
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Exception -> Lc7
        L61:
            r12.f10266b = r2     // Catch: java.lang.Exception -> Lc7
        L63:
            java.lang.String r2 = "adData"
            org.json.JSONObject r2 = r13.optJSONObject(r2)     // Catch: java.lang.Exception -> Lc7
            r12.f10267c = r2     // Catch: java.lang.Exception -> Lc7
            java.lang.String r2 = "price"
            java.lang.String r3 = "0"
            java.lang.String r2 = r13.optString(r2, r3)     // Catch: java.lang.Exception -> Lc7
            r12.f10268d = r2     // Catch: java.lang.Exception -> Lc7
            boolean r2 = r13.has(r1)     // Catch: java.lang.Exception -> Lc7
            if (r2 == 0) goto L8e
            org.json.JSONObject r1 = r13.getJSONObject(r1)     // Catch: java.lang.Exception -> Lc7
            java.lang.String r2 = "burl"
            r12.a(r1, r2, r6)     // Catch: java.lang.Exception -> Lc7
            java.lang.String r2 = "lurl"
            r12.a(r1, r2, r7)     // Catch: java.lang.Exception -> Lc7
            java.lang.String r2 = "nurl"
            r12.a(r1, r2, r8)     // Catch: java.lang.Exception -> Lc7
        L8e:
            java.lang.String r1 = "armData"
            org.json.JSONObject r1 = r13.optJSONObject(r1)     // Catch: java.lang.Exception -> Lc7
            com.ironsource.mediationsdk.impressionData.ImpressionData r2 = new com.ironsource.mediationsdk.impressionData.ImpressionData     // Catch: java.lang.Exception -> Lc7
            r3 = 2
            org.json.JSONObject[] r3 = new org.json.JSONObject[r3]     // Catch: java.lang.Exception -> Lc7
            r3[r10] = r15     // Catch: java.lang.Exception -> Lc7
            r3[r9] = r1     // Catch: java.lang.Exception -> Lc7
            org.json.JSONObject r15 = p.c.a(r3)     // Catch: java.lang.Exception -> Lc7
            r2.<init>(r15)     // Catch: java.lang.Exception -> Lc7
            r12.f10276l = r2     // Catch: java.lang.Exception -> Lc7
            boolean r15 = r13.has(r0)     // Catch: java.lang.Exception -> Lc7
            if (r15 == 0) goto Lbb
            java.util.concurrent.TimeUnit r15 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.Exception -> Lc7
            long r0 = r13.getLong(r0)     // Catch: java.lang.Exception -> Lc7
            long r0 = r15.toSeconds(r0)     // Catch: java.lang.Exception -> Lc7
            int r15 = (int) r0     // Catch: java.lang.Exception -> Lc7
            java.lang.Integer r5 = java.lang.Integer.valueOf(r15)     // Catch: java.lang.Exception -> Lc7
        Lbb:
            r12.f10269e = r5     // Catch: java.lang.Exception -> Lc7
            java.lang.String r15 = "order"
            org.json.JSONObject r13 = r13.optJSONObject(r15)     // Catch: java.lang.Exception -> Lc7
            r12.a(r13, r14)     // Catch: java.lang.Exception -> Lc7
            goto Le1
        Lc7:
            r13 = move-exception
            r12.f10277m = r10
            com.ironsource.mediationsdk.logger.IronLog r14 = com.ironsource.mediationsdk.logger.IronLog.INTERNAL
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            java.lang.String r0 = "exception "
            r15.<init>(r0)
            java.lang.String r13 = r13.getMessage()
            r15.append(r13)
            java.lang.String r13 = r15.toString()
            r14.error(r13)
        Le1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.p.<init>(org.json.JSONObject, int, org.json.JSONObject):void");
    }

    private void a(JSONObject jSONObject, int i2) {
        this.f10270f = i2;
        this.f10271g = i2;
        this.f10272h = i2;
        if (jSONObject != null) {
            int optInt = jSONObject.optInt(u, i2);
            this.f10271g = optInt;
            this.f10272h = jSONObject.optInt("price", optInt);
        }
    }

    private void a(JSONObject jSONObject, String str, List<String> list) throws JSONException {
        if (jSONObject.has(str)) {
            list.addAll(p.c.b(jSONObject.getJSONArray(str)));
        }
    }

    public ImpressionData a(String str) {
        ImpressionData impressionData = this.f10276l;
        if (impressionData == null) {
            return null;
        }
        ImpressionData impressionData2 = new ImpressionData(impressionData);
        impressionData2.replaceMacroForPlacementWithValue(g.f9784q, str);
        return impressionData2;
    }

    public JSONObject a() {
        return this.f10267c;
    }

    public List<String> b() {
        return this.f10273i;
    }

    public String c() {
        return this.f10265a;
    }

    public int d() {
        return this.f10270f;
    }

    public Integer e() {
        return this.f10269e;
    }

    public List<String> f() {
        return this.f10274j;
    }

    public List<String> g() {
        return this.f10275k;
    }

    public String h() {
        return this.f10268d;
    }

    public int i() {
        return this.f10272h;
    }

    public String j() {
        return this.f10266b;
    }

    public int k() {
        return this.f10271g;
    }

    public boolean l() {
        return this.f10277m;
    }
}
