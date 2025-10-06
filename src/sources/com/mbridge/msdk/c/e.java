package com.mbridge.msdk.c;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.applovin.sdk.AppLovinEventTypes;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.o;
import com.mbridge.msdk.foundation.tools.t;
import com.mbridge.msdk.foundation.tools.w;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Setting.java */
/* loaded from: classes3.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static int f12295a = 1500;
    private String M;
    private String X;
    private Map<String, a> aF;
    private b aH;
    private String aL;
    private String aM;
    private ArrayList<Integer> aQ;
    private HashMap<String, String> aR;
    private String aX;
    private com.mbridge.msdk.c.a am;
    private com.mbridge.msdk.c.b an;
    private JSONObject ap;
    private JSONArray aq;
    private long at;
    private int au;

    /* renamed from: c, reason: collision with root package name */
    private String f12297c;

    /* renamed from: d, reason: collision with root package name */
    private int f12298d;

    /* renamed from: f, reason: collision with root package name */
    private long f12300f;

    /* renamed from: g, reason: collision with root package name */
    private Map<String, String> f12301g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f12302h;

    /* renamed from: i, reason: collision with root package name */
    private long f12303i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f12304j;

    /* renamed from: k, reason: collision with root package name */
    private long f12305k;

    /* renamed from: l, reason: collision with root package name */
    private long f12306l;

    /* renamed from: m, reason: collision with root package name */
    private long f12307m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f12308n;

    /* renamed from: o, reason: collision with root package name */
    private int f12309o;

    /* renamed from: p, reason: collision with root package name */
    private int f12310p;

    /* renamed from: q, reason: collision with root package name */
    private long f12311q;

    /* renamed from: r, reason: collision with root package name */
    private int f12312r;

    /* renamed from: s, reason: collision with root package name */
    private int f12313s;
    private String t;
    private int u;
    private List<com.mbridge.msdk.foundation.entity.a> v;
    private int z;

    /* renamed from: b, reason: collision with root package name */
    private int f12296b = 0;

    /* renamed from: e, reason: collision with root package name */
    private long f12299e = 86400;
    private boolean w = false;
    private int x = 3;
    private boolean y = true;
    private String A = com.mbridge.msdk.foundation.same.net.g.d.a().f13869e;
    private String B = com.mbridge.msdk.foundation.same.net.g.d.a().f13870f;
    private int C = 120;
    private String D = "";
    private String E = "";
    private String F = "1.0";
    private int G = 1;
    private int H = 1;
    private int I = 1;
    private int J = 0;
    private int K = 1;
    private int L = 0;
    private int N = 30;
    private int O = 5;
    private int P = 0;
    private int Q = 0;
    private int R = 9377;
    private int S = 0;
    private int T = 0;
    private int U = 0;
    private int V = 2;
    private int W = 10;
    private boolean Y = false;
    private JSONArray Z = new JSONArray();
    private JSONArray aa = new JSONArray();
    private int ab = 0;
    private int ac = 0;
    private int ad = 0;
    private int ae = 3;
    private int af = 600;
    private int ag = 10;
    private int ah = 8000;
    private int ai = 8000;
    private int aj = IronSourceConstants.RV_AUCTION_REQUEST;
    private int ak = f12295a;
    private int al = 1;
    private String ao = "";
    private boolean ar = false;
    private List<Integer> as = new ArrayList();
    private String av = "";
    private String aw = "";
    private String ax = "";
    private String ay = "";
    private String az = "";
    private String aA = "";
    private String aB = "";
    private String aC = "";
    private String aD = "";
    private String aE = "";
    private int aG = 0;
    private int aI = 0;
    private String aJ = "";
    private String aK = "";
    private int aN = 0;
    private boolean aO = false;
    private int aP = 120;
    private int aS = 0;
    private int aT = 0;
    private int aU = 0;
    private int aV = 0;
    private int aW = 0;
    private int aY = 1;
    private String aZ = "";

    public final void a(int i2) {
        this.z = i2;
    }

    public final int a() {
        return this.z;
    }

    public final List<com.mbridge.msdk.foundation.entity.a> b() {
        return this.v;
    }

    public final String c() {
        return this.D;
    }

    public final int d() {
        return this.C;
    }

    public final void b(int i2) {
        this.C = i2;
    }

    public final int e() {
        return this.f12296b;
    }

    public final void c(int i2) {
        this.f12296b = i2;
    }

    public final void a(boolean z) {
        this.Y = z;
    }

    public final boolean f() {
        return this.Y;
    }

    public final com.mbridge.msdk.c.b g() {
        return this.an;
    }

    public final com.mbridge.msdk.c.a h() {
        return this.am;
    }

    public final JSONArray i() {
        return this.aq;
    }

    public final JSONObject j() {
        return this.ap;
    }

    public final String k() {
        return this.E;
    }

    public final String l() {
        return this.F;
    }

    public final int m() {
        return this.aj;
    }

    public final int n() {
        return this.ah;
    }

    public final int o() {
        return this.ai;
    }

    public final void b(boolean z) {
        this.ar = z;
    }

    public final boolean p() {
        return this.ar;
    }

    public final int q() {
        return this.ac;
    }

    public final int r() {
        return this.ad;
    }

    public final int s() {
        return this.ae;
    }

    public final int t() {
        return this.af;
    }

    public final int u() {
        return this.ag;
    }

    public final int v() {
        return this.ab;
    }

    public final JSONArray w() {
        return this.Z;
    }

    public final JSONArray x() {
        return this.aa;
    }

    public final String y() {
        return this.X;
    }

    public final void a(String str) {
        this.X = str;
    }

    public final void d(int i2) {
        if (i2 > 0) {
            this.W = i2;
        }
    }

    public final int z() {
        return this.W;
    }

    public final void e(int i2) {
        this.S = i2;
    }

    public final int A() {
        return this.S;
    }

    public final void f(int i2) {
        this.T = i2;
    }

    public final int B() {
        return this.T;
    }

    public final void g(int i2) {
        this.U = i2;
    }

    public final int C() {
        return this.U;
    }

    public final void h(int i2) {
        this.V = i2;
    }

    public final int D() {
        return this.V;
    }

    public final String E() {
        return this.A;
    }

    public final String F() {
        return this.B;
    }

    public final boolean i(int i2) {
        return this.as.contains(Integer.valueOf(i2));
    }

    public final int G() {
        return this.G;
    }

    public final void j(int i2) {
        this.G = i2;
    }

    public final int H() {
        return this.H;
    }

    public final void k(int i2) {
        this.H = i2;
    }

    public final int I() {
        return this.I;
    }

    public final void l(int i2) {
        this.I = i2;
    }

    public final int J() {
        return this.J;
    }

    public final void m(int i2) {
        this.J = i2;
    }

    public final int K() {
        return this.K;
    }

    public final void n(int i2) {
        this.K = i2;
    }

    public final int L() {
        return this.L;
    }

    public final void o(int i2) {
        this.L = i2;
    }

    public final int M() {
        return this.u;
    }

    public final void p(int i2) {
        this.u = i2;
    }

    public final String N() {
        return this.t;
    }

    public final void b(String str) {
        this.t = str;
    }

    public final int O() {
        return this.f12313s;
    }

    public final int P() {
        return this.f12312r;
    }

    public final long Q() {
        if (this.f12311q <= 0) {
            this.f12311q = 7200L;
        }
        return this.f12311q;
    }

    public final void a(long j2) {
        this.f12311q = j2;
    }

    public final int R() {
        return this.au;
    }

    public final void q(int i2) {
        this.au = i2;
    }

    public final long S() {
        return this.at;
    }

    public final void b(long j2) {
        this.at = j2;
    }

    public final boolean T() {
        return this.f12308n;
    }

    public final void c(boolean z) {
        this.f12308n = z;
    }

    public final long U() {
        return this.f12307m;
    }

    public final boolean V() {
        return this.f12304j;
    }

    public final void d(boolean z) {
        this.f12304j = z;
    }

    public final long W() {
        return this.f12305k;
    }

    public final void c(long j2) {
        this.f12305k = j2;
    }

    public final void d(long j2) {
        this.f12306l = j2;
    }

    public final String toString() {
        return " cfc=" + this.f12298d + " getpf=" + this.f12299e + " rurl=" + this.f12304j;
    }

    public final int X() {
        return this.f12298d;
    }

    public final void r(int i2) {
        this.f12298d = i2;
    }

    public final long Y() {
        return this.f12299e;
    }

    /* JADX WARN: Removed duplicated region for block: B:154:0x05b0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:178:0x069c A[Catch: Exception -> 0x06be, TryCatch #12 {Exception -> 0x06be, blocks: (B:7:0x0020, B:10:0x006d, B:13:0x00b5, B:32:0x0157, B:34:0x0239, B:35:0x0244, B:37:0x025a, B:38:0x0293, B:41:0x02af, B:43:0x02c9, B:45:0x02cf, B:46:0x02d5, B:48:0x02db, B:50:0x02e1, B:52:0x02e8, B:55:0x02eb, B:57:0x02f1, B:58:0x02fb, B:60:0x035e, B:62:0x0366, B:65:0x036d, B:67:0x0373, B:68:0x037b, B:70:0x0381, B:73:0x038d, B:76:0x0393, B:96:0x0451, B:105:0x0497, B:126:0x051f, B:132:0x0540, B:134:0x054e, B:136:0x055e, B:137:0x0567, B:176:0x0690, B:178:0x069c, B:179:0x06a6, B:181:0x06b2, B:211:0x068d, B:214:0x058b, B:220:0x057a, B:223:0x053e, B:231:0x048e, B:258:0x0355, B:260:0x025f, B:262:0x0269, B:264:0x026f, B:265:0x0275, B:267:0x027b, B:269:0x0291, B:272:0x0154, B:273:0x00b1, B:274:0x0069, B:98:0x0469, B:101:0x047b, B:104:0x0486, B:149:0x058d, B:187:0x0609, B:207:0x0688, B:155:0x05b0, B:157:0x05ba, B:159:0x05c4, B:161:0x05cc, B:166:0x05e0, B:168:0x05ea, B:170:0x05f2, B:189:0x060e, B:191:0x0618, B:193:0x0622, B:195:0x062a, B:197:0x063f, B:198:0x064f, B:200:0x0659, B:202:0x0661, B:204:0x0676, B:234:0x0307, B:235:0x0319, B:237:0x031f, B:240:0x032b, B:243:0x0335, B:246:0x0343, B:253:0x034b, B:255:0x0351, B:15:0x010b, B:17:0x0113, B:19:0x0119, B:20:0x011f, B:22:0x0125, B:24:0x012f, B:26:0x0148, B:30:0x0150, B:128:0x0530, B:131:0x053b), top: B:6:0x0020, inners: #1, #2, #6, #7, #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x06b2 A[Catch: Exception -> 0x06be, TRY_LEAVE, TryCatch #12 {Exception -> 0x06be, blocks: (B:7:0x0020, B:10:0x006d, B:13:0x00b5, B:32:0x0157, B:34:0x0239, B:35:0x0244, B:37:0x025a, B:38:0x0293, B:41:0x02af, B:43:0x02c9, B:45:0x02cf, B:46:0x02d5, B:48:0x02db, B:50:0x02e1, B:52:0x02e8, B:55:0x02eb, B:57:0x02f1, B:58:0x02fb, B:60:0x035e, B:62:0x0366, B:65:0x036d, B:67:0x0373, B:68:0x037b, B:70:0x0381, B:73:0x038d, B:76:0x0393, B:96:0x0451, B:105:0x0497, B:126:0x051f, B:132:0x0540, B:134:0x054e, B:136:0x055e, B:137:0x0567, B:176:0x0690, B:178:0x069c, B:179:0x06a6, B:181:0x06b2, B:211:0x068d, B:214:0x058b, B:220:0x057a, B:223:0x053e, B:231:0x048e, B:258:0x0355, B:260:0x025f, B:262:0x0269, B:264:0x026f, B:265:0x0275, B:267:0x027b, B:269:0x0291, B:272:0x0154, B:273:0x00b1, B:274:0x0069, B:98:0x0469, B:101:0x047b, B:104:0x0486, B:149:0x058d, B:187:0x0609, B:207:0x0688, B:155:0x05b0, B:157:0x05ba, B:159:0x05c4, B:161:0x05cc, B:166:0x05e0, B:168:0x05ea, B:170:0x05f2, B:189:0x060e, B:191:0x0618, B:193:0x0622, B:195:0x062a, B:197:0x063f, B:198:0x064f, B:200:0x0659, B:202:0x0661, B:204:0x0676, B:234:0x0307, B:235:0x0319, B:237:0x031f, B:240:0x032b, B:243:0x0335, B:246:0x0343, B:253:0x034b, B:255:0x0351, B:15:0x010b, B:17:0x0113, B:19:0x0119, B:20:0x011f, B:22:0x0125, B:24:0x012f, B:26:0x0148, B:30:0x0150, B:128:0x0530, B:131:0x053b), top: B:6:0x0020, inners: #1, #2, #6, #7, #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:188:0x060e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.mbridge.msdk.c.e c(java.lang.String r17) {
        /*
            Method dump skipped, instructions count: 1737
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.c.e.c(java.lang.String):com.mbridge.msdk.c.e");
    }

    public final long Z() {
        return this.f12303i;
    }

    public final long aa() {
        return this.f12300f * 1000;
    }

    public final void e(long j2) {
        this.f12300f = j2;
    }

    public static String a(Context context, String str) {
        try {
            e b2 = f.a().b(com.mbridge.msdk.foundation.controller.b.d().h());
            if (b2 != null && b2.f12301g != null) {
                String host = Uri.parse(str).getHost();
                Iterator<Map.Entry<String, String>> it = b2.f12301g.entrySet().iterator();
                while (it.hasNext()) {
                    String key = it.next().getKey();
                    if (!TextUtils.isEmpty(host) && host.contains(key)) {
                        String str2 = b2.f12301g.get(key);
                        return TextUtils.isEmpty(str2) ? "" : str2.replace("{gaid}", w.a());
                    }
                }
                return "";
            }
            return "";
        } catch (Throwable unused) {
            return "";
        }
    }

    public final void e(boolean z) {
        this.f12302h = z;
    }

    public final int ab() {
        return this.f12309o;
    }

    public final int ac() {
        return this.f12310p;
    }

    public final String ad() {
        return this.av;
    }

    public final String ae() {
        return this.aw;
    }

    public final String af() {
        return this.ax;
    }

    public final String ag() {
        return this.ay;
    }

    public final String ah() {
        return this.az;
    }

    public final void ai() {
        String language = Locale.getDefault().getLanguage();
        if (!((TextUtils.isEmpty(this.av) || TextUtils.isEmpty(this.aw) || TextUtils.isEmpty(this.ax) || TextUtils.isEmpty(this.ay)) ? false : true)) {
            if (!TextUtils.isEmpty(language) && language.equals("zh")) {
                this.av = "确认关闭？";
                this.aw = "关闭后您将不会获得任何奖励噢~ ";
                this.ax = "确认关闭";
                this.ay = "继续观看";
            } else {
                this.av = "Confirm to close? ";
                this.aw = "You will not be rewarded after closing the window";
                this.ax = "Close it";
                this.ay = "Continue";
            }
        }
        if ((TextUtils.isEmpty(this.av) || TextUtils.isEmpty(this.aw) || TextUtils.isEmpty(this.ax) || TextUtils.isEmpty(this.az)) ? false : true) {
            return;
        }
        if (!TextUtils.isEmpty(language) && language.equals("zh")) {
            this.av = "确认关闭？";
            this.aw = "关闭后您将不会获得任何奖励噢~ ";
            this.ax = "确认关闭";
            this.az = "继续试玩";
            return;
        }
        this.av = "Confirm to close? ";
        this.aw = "You will not be rewarded after closing the window";
        this.ax = "Close it";
        this.az = "Continue";
    }

    public final String aj() {
        return this.aA;
    }

    public final String ak() {
        return this.aB;
    }

    public final String al() {
        return this.aC;
    }

    public final Map<String, a> am() {
        return this.aF;
    }

    private static Map<String, a> f(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            HashMap hashMap = new HashMap();
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                a aVar = new a();
                JSONObject optJSONObject = jSONObject.optJSONObject(next);
                if (optJSONObject != null) {
                    aVar.a(optJSONObject);
                }
                hashMap.put(next, aVar);
            }
            return hashMap;
        } catch (JSONException e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
            return null;
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
            return null;
        }
    }

    public final int an() {
        return this.N;
    }

    public final int ao() {
        return this.O;
    }

    public final int ap() {
        return this.P;
    }

    public final int aq() {
        return this.Q;
    }

    public final boolean ar() {
        return this.w;
    }

    public final int as() {
        return this.x;
    }

    public final boolean at() {
        return this.y;
    }

    public final b au() {
        return this.aH;
    }

    public final int av() {
        return this.al;
    }

    public final void s(int i2) {
        this.al = i2;
    }

    /* compiled from: Setting.java */
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private String f12318a;

        /* renamed from: b, reason: collision with root package name */
        private String f12319b;

        /* renamed from: c, reason: collision with root package name */
        private String f12320c;

        /* renamed from: d, reason: collision with root package name */
        private String f12321d;

        /* renamed from: e, reason: collision with root package name */
        private String f12322e;

        /* renamed from: f, reason: collision with root package name */
        private JSONArray f12323f;

        public static b a(JSONObject jSONObject) {
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            b bVar = new b();
            Context g2 = com.mbridge.msdk.foundation.controller.b.d().g();
            bVar.f12318a = jSONObject.optString("title", g2.getString(t.a(g2, "mbridge_cm_feedback_dialog_title", "string")));
            bVar.f12319b = jSONObject.optString("cancel", g2.getString(t.a(g2, "mbridge_cm_feedback_dialog_close_close", "string")));
            bVar.f12320c = jSONObject.optString("submit", g2.getString(t.a(g2, "mbridge_cm_feedback_dialog_close_submit", "string")));
            bVar.f12321d = jSONObject.optString("submit_notice", g2.getString(t.a(g2, "mbridge_cm_feedback_dialog_submit_notice", "string")));
            bVar.f12322e = jSONObject.optString("privacy", g2.getString(t.a(g2, "mbridge_cm_feedback_dialog_privacy_des", "string")));
            JSONArray optJSONArray = jSONObject.optJSONArray(AppLovinEventTypes.USER_VIEWED_CONTENT);
            bVar.f12323f = optJSONArray;
            if (optJSONArray == null) {
                JSONArray jSONArray = new JSONArray();
                bVar.f12323f = jSONArray;
                jSONArray.put(g2.getString(t.a(g2, "mbridge_cm_feedback_dialog_content_not_play", "string")));
                bVar.f12323f.put(g2.getString(t.a(g2, "mbridge_cm_feedback_dialog_content_sound_problems", "string")));
                bVar.f12323f.put(g2.getString(t.a(g2, "mbridge_cm_feedback_dialog_content_misleading", "string")));
                bVar.f12323f.put(g2.getString(t.a(g2, "mbridge_cm_feedback_dialog_content_fraud", "string")));
                bVar.f12323f.put(g2.getString(t.a(g2, "mbridge_cm_feedback_dialog_content_por_violence", "string")));
                bVar.f12323f.put(g2.getString(t.a(g2, "mbridge_cm_feedback_dialog_content_other", "string")));
            }
            return bVar;
        }

        public final String a() {
            return this.f12318a;
        }

        public final String b() {
            return this.f12319b;
        }

        public final String c() {
            return this.f12320c;
        }

        public final String d() {
            return this.f12321d;
        }

        public final String e() {
            return this.f12322e;
        }

        public final JSONArray f() {
            return this.f12323f;
        }
    }

    /* compiled from: Setting.java */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private List<String> f12314a;

        /* renamed from: b, reason: collision with root package name */
        private List<String> f12315b;

        /* renamed from: c, reason: collision with root package name */
        private List<String> f12316c;

        /* renamed from: d, reason: collision with root package name */
        private List<String> f12317d;

        public final List<String> a() {
            return this.f12314a;
        }

        public final List<String> b() {
            return this.f12315b;
        }

        public final List<String> c() {
            return this.f12316c;
        }

        public final List<String> d() {
            return this.f12317d;
        }

        public final void a(JSONObject jSONObject) {
            try {
                JSONArray optJSONArray = jSONObject.optJSONArray("x");
                if (optJSONArray != null) {
                    this.f12314a = o.a(optJSONArray);
                }
                JSONArray optJSONArray2 = jSONObject.optJSONArray("y");
                if (optJSONArray2 != null) {
                    this.f12315b = o.a(optJSONArray2);
                }
                JSONArray optJSONArray3 = jSONObject.optJSONArray("width");
                if (optJSONArray3 != null) {
                    this.f12316c = o.a(optJSONArray3);
                }
                JSONArray optJSONArray4 = jSONObject.optJSONArray("height");
                if (optJSONArray4 != null) {
                    this.f12317d = o.a(optJSONArray4);
                }
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    e2.printStackTrace();
                }
            }
        }
    }

    public final String aw() {
        return this.aK;
    }

    public final void d(String str) {
        this.aK = str;
    }

    public final String ax() {
        return this.aJ;
    }

    public final void e(String str) {
        this.aJ = str;
    }

    public final String ay() {
        return this.aL;
    }

    public final String az() {
        return this.aM;
    }

    public final int aA() {
        return this.aN;
    }

    public final void t(int i2) {
        this.aN = i2;
    }

    public final boolean aB() {
        return this.aO;
    }

    public final void f(boolean z) {
        this.aO = z;
    }

    public final int aC() {
        return this.aP;
    }

    public final void u(int i2) {
        this.aP = i2;
    }

    public final ArrayList<Integer> aD() {
        return this.aQ;
    }

    public final HashMap<String, String> aE() {
        return this.aR;
    }

    public final int aF() {
        return this.aS;
    }

    public final int aG() {
        return this.aT;
    }

    public final void v(int i2) {
        this.aT = i2;
    }

    public final String aH() {
        return this.f12297c;
    }

    public final int aI() {
        return this.aU;
    }

    public final void w(int i2) {
        this.aU = i2;
    }

    public final int aJ() {
        return this.aV;
    }

    public final void x(int i2) {
        this.aV = i2;
    }

    public final int aK() {
        return this.aY;
    }

    public final void y(int i2) {
        this.aY = i2;
    }

    public final String aL() {
        return this.aZ;
    }

    public final String aM() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("cc", this.f12297c);
            jSONObject.put("cfc", this.f12298d);
            jSONObject.put("cfb", this.f12302h);
            jSONObject.put(CampaignEx.JSON_KEY_PLCT, this.f12305k);
            jSONObject.put("awct", this.f12306l);
            jSONObject.put("rurl", this.f12304j);
            jSONObject.put("ujds", this.f12308n);
            jSONObject.put(CampaignEx.JSON_KEY_PLCTB, this.f12311q);
            jSONObject.put("tcto", this.f12300f);
            jSONObject.put("mv_wildcard", this.t);
            jSONObject.put("is_startup_crashsystem", this.u);
            jSONObject.put("sfct", this.at);
            jSONObject.put("pcrn", this.f12312r);
            jSONObject.put("adct", this.au);
            jSONObject.put("atrqt", this.f12296b);
            jSONObject.put("omsdkjs_url", this.aJ);
            jSONObject.put("mcs", this.C);
            jSONObject.put("GDPR_area", this.aO);
            jSONObject.put("alrbs", this.aN);
            jSONObject.put(ApsMetricsDataMap.APSMETRICS_FIELD_CONNECTIONTYPE, this.aP);
            jSONObject.put("isDefault", this.aT);
            jSONObject.put("st_net", this.aY);
            jSONObject.put("vtag", this.aZ);
            return jSONObject.toString();
        } catch (Throwable th) {
            aa.d("Setting", th.getMessage());
            return null;
        }
    }
}
