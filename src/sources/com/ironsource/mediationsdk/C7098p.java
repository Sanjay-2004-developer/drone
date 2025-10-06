package com.ironsource.mediationsdk;

import com.ironsource.mediationsdk.impressionData.ImpressionData;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import p441p.C8903c;

/* renamed from: com.ironsource.mediationsdk.p */
/* loaded from: classes3.dex */
public class C7098p {

    /* renamed from: n */
    public static final String f16384n = "adMarkup";

    /* renamed from: o */
    public static final String f16385o = "instance";

    /* renamed from: p */
    public static final String f16386p = "adData";

    /* renamed from: q */
    public static final String f16387q = "price";

    /* renamed from: r */
    public static final String f16388r = "serverData";

    /* renamed from: s */
    public static final String f16389s = "loadTimeout";

    /* renamed from: t */
    public static final String f16390t = "order";

    /* renamed from: u */
    public static final String f16391u = "show";

    /* renamed from: v */
    public static final String f16392v = "price";

    /* renamed from: w */
    public static final String f16393w = "notifications";

    /* renamed from: x */
    public static final String f16394x = "burl";

    /* renamed from: y */
    public static final String f16395y = "lurl";

    /* renamed from: z */
    public static final String f16396z = "nurl";

    /* renamed from: a */
    private String f16397a;

    /* renamed from: b */
    private String f16398b;

    /* renamed from: c */
    private JSONObject f16399c;

    /* renamed from: d */
    private String f16400d;

    /* renamed from: e */
    private Integer f16401e;

    /* renamed from: f */
    private int f16402f;

    /* renamed from: g */
    private int f16403g;

    /* renamed from: h */
    private int f16404h;

    /* renamed from: i */
    private final List<String> f16405i;

    /* renamed from: j */
    private final List<String> f16406j;

    /* renamed from: k */
    private final List<String> f16407k;

    /* renamed from: l */
    private ImpressionData f16408l;

    /* renamed from: m */
    private boolean f16409m;

    public C7098p(String str) {
        this.f16397a = null;
        this.f16398b = "";
        this.f16399c = null;
        this.f16400d = "";
        this.f16401e = null;
        this.f16402f = -1;
        this.f16403g = -1;
        this.f16404h = -1;
        this.f16405i = new ArrayList();
        this.f16406j = new ArrayList();
        this.f16407k = new ArrayList();
        this.f16408l = null;
        this.f16409m = true;
        this.f16397a = str;
    }

    public C7098p(JSONObject jSONObject) {
        this(jSONObject, -1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x007b A[Catch: Exception -> 0x00c7, TryCatch #0 {Exception -> 0x00c7, blocks: (B:3:0x003c, B:5:0x0042, B:6:0x0048, B:8:0x004e, B:9:0x0061, B:10:0x0063, B:12:0x007b, B:13:0x008e, B:15:0x00ac, B:16:0x00bb, B:20:0x0053, B:22:0x0059), top: B:2:0x003c }] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00ac A[Catch: Exception -> 0x00c7, TryCatch #0 {Exception -> 0x00c7, blocks: (B:3:0x003c, B:5:0x0042, B:6:0x0048, B:8:0x004e, B:9:0x0061, B:10:0x0063, B:12:0x007b, B:13:0x008e, B:15:0x00ac, B:16:0x00bb, B:20:0x0053, B:22:0x0059), top: B:2:0x003c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C7098p(org.json.JSONObject r13, int r14, org.json.JSONObject r15) {
        /*
            r12 = this;
            java.lang.String r0 = "loadTimeout"
            java.lang.String r1 = "notifications"
            java.lang.String r2 = "serverData"
            java.lang.String r3 = "adMarkup"
            java.lang.String r4 = "instance"
            r12.<init>()
            r5 = 0
            r12.f16397a = r5
            java.lang.String r6 = ""
            r12.f16398b = r6
            r12.f16399c = r5
            r12.f16400d = r6
            r12.f16401e = r5
            r6 = -1
            r12.f16402f = r6
            r12.f16403g = r6
            r12.f16404h = r6
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r12.f16405i = r6
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            r12.f16406j = r7
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            r12.f16407k = r8
            r12.f16408l = r5
            r9 = 1
            r12.f16409m = r9
            r10 = 0
            boolean r11 = r13.has(r4)     // Catch: java.lang.Exception -> Lc7
            if (r11 == 0) goto L48
            java.lang.String r4 = r13.getString(r4)     // Catch: java.lang.Exception -> Lc7
            r12.f16397a = r4     // Catch: java.lang.Exception -> Lc7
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
            r12.f16398b = r2     // Catch: java.lang.Exception -> Lc7
        L63:
            java.lang.String r2 = "adData"
            org.json.JSONObject r2 = r13.optJSONObject(r2)     // Catch: java.lang.Exception -> Lc7
            r12.f16399c = r2     // Catch: java.lang.Exception -> Lc7
            java.lang.String r2 = "price"
            java.lang.String r3 = "0"
            java.lang.String r2 = r13.optString(r2, r3)     // Catch: java.lang.Exception -> Lc7
            r12.f16400d = r2     // Catch: java.lang.Exception -> Lc7
            boolean r2 = r13.has(r1)     // Catch: java.lang.Exception -> Lc7
            if (r2 == 0) goto L8e
            org.json.JSONObject r1 = r13.getJSONObject(r1)     // Catch: java.lang.Exception -> Lc7
            java.lang.String r2 = "burl"
            r12.m22204a(r1, r2, r6)     // Catch: java.lang.Exception -> Lc7
            java.lang.String r2 = "lurl"
            r12.m22204a(r1, r2, r7)     // Catch: java.lang.Exception -> Lc7
            java.lang.String r2 = "nurl"
            r12.m22204a(r1, r2, r8)     // Catch: java.lang.Exception -> Lc7
        L8e:
            java.lang.String r1 = "armData"
            org.json.JSONObject r1 = r13.optJSONObject(r1)     // Catch: java.lang.Exception -> Lc7
            com.ironsource.mediationsdk.impressionData.ImpressionData r2 = new com.ironsource.mediationsdk.impressionData.ImpressionData     // Catch: java.lang.Exception -> Lc7
            r3 = 2
            org.json.JSONObject[] r3 = new org.json.JSONObject[r3]     // Catch: java.lang.Exception -> Lc7
            r3[r10] = r15     // Catch: java.lang.Exception -> Lc7
            r3[r9] = r1     // Catch: java.lang.Exception -> Lc7
            org.json.JSONObject r15 = p441p.C8903c.m29415a(r3)     // Catch: java.lang.Exception -> Lc7
            r2.<init>(r15)     // Catch: java.lang.Exception -> Lc7
            r12.f16408l = r2     // Catch: java.lang.Exception -> Lc7
            boolean r15 = r13.has(r0)     // Catch: java.lang.Exception -> Lc7
            if (r15 == 0) goto Lbb
            java.util.concurrent.TimeUnit r15 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.Exception -> Lc7
            long r0 = r13.getLong(r0)     // Catch: java.lang.Exception -> Lc7
            long r0 = r15.toSeconds(r0)     // Catch: java.lang.Exception -> Lc7
            int r15 = (int) r0     // Catch: java.lang.Exception -> Lc7
            java.lang.Integer r5 = java.lang.Integer.valueOf(r15)     // Catch: java.lang.Exception -> Lc7
        Lbb:
            r12.f16401e = r5     // Catch: java.lang.Exception -> Lc7
            java.lang.String r15 = "order"
            org.json.JSONObject r13 = r13.optJSONObject(r15)     // Catch: java.lang.Exception -> Lc7
            r12.m22203a(r13, r14)     // Catch: java.lang.Exception -> Lc7
            goto Le1
        Lc7:
            r13 = move-exception
            r12.f16409m = r10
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
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.C7098p.<init>(org.json.JSONObject, int, org.json.JSONObject):void");
    }

    /* renamed from: a */
    private void m22203a(JSONObject jSONObject, int i2) {
        this.f16402f = i2;
        this.f16403g = i2;
        this.f16404h = i2;
        if (jSONObject != null) {
            int optInt = jSONObject.optInt(f16391u, i2);
            this.f16403g = optInt;
            this.f16404h = jSONObject.optInt("price", optInt);
        }
    }

    /* renamed from: a */
    private void m22204a(JSONObject jSONObject, String str, List<String> list) throws JSONException {
        if (jSONObject.has(str)) {
            list.addAll(C8903c.m29418b(jSONObject.getJSONArray(str)));
        }
    }

    /* renamed from: a */
    public ImpressionData m22205a(String str) {
        ImpressionData impressionData = this.f16408l;
        if (impressionData == null) {
            return null;
        }
        ImpressionData impressionData2 = new ImpressionData(impressionData);
        impressionData2.replaceMacroForPlacementWithValue(C7043g.f15825q, str);
        return impressionData2;
    }

    /* renamed from: a */
    public JSONObject m22206a() {
        return this.f16399c;
    }

    /* renamed from: b */
    public List<String> m22207b() {
        return this.f16405i;
    }

    /* renamed from: c */
    public String m22208c() {
        return this.f16397a;
    }

    /* renamed from: d */
    public int m22209d() {
        return this.f16402f;
    }

    /* renamed from: e */
    public Integer m22210e() {
        return this.f16401e;
    }

    /* renamed from: f */
    public List<String> m22211f() {
        return this.f16406j;
    }

    /* renamed from: g */
    public List<String> m22212g() {
        return this.f16407k;
    }

    /* renamed from: h */
    public String m22213h() {
        return this.f16400d;
    }

    /* renamed from: i */
    public int m22214i() {
        return this.f16404h;
    }

    /* renamed from: j */
    public String m22215j() {
        return this.f16398b;
    }

    /* renamed from: k */
    public int m22216k() {
        return this.f16403g;
    }

    /* renamed from: l */
    public boolean m22217l() {
        return this.f16409m;
    }
}
