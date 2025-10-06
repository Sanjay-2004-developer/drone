package com.mbridge.msdk.p312c;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.applovin.sdk.AppLovinEventTypes;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.C7588a;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.net.p351g.C7658d;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7740o;
import com.mbridge.msdk.foundation.tools.C7745t;
import com.mbridge.msdk.foundation.tools.C7748w;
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
/* renamed from: com.mbridge.msdk.c.e */
/* loaded from: classes3.dex */
public final class C7353e {

    /* renamed from: a */
    public static int f18946a = 1500;

    /* renamed from: M */
    private String f18959M;

    /* renamed from: X */
    private String f18970X;

    /* renamed from: aF */
    private Map<String, a> f18978aF;

    /* renamed from: aH */
    private b f18980aH;

    /* renamed from: aL */
    private String f18984aL;

    /* renamed from: aM */
    private String f18985aM;

    /* renamed from: aQ */
    private ArrayList<Integer> f18989aQ;

    /* renamed from: aR */
    private HashMap<String, String> f18990aR;

    /* renamed from: aX */
    private String f18996aX;

    /* renamed from: am */
    private C7344a f19011am;

    /* renamed from: an */
    private C7348b f19012an;

    /* renamed from: ap */
    private JSONObject f19014ap;

    /* renamed from: aq */
    private JSONArray f19015aq;

    /* renamed from: at */
    private long f19018at;

    /* renamed from: au */
    private int f19019au;

    /* renamed from: c */
    private String f19026c;

    /* renamed from: d */
    private int f19027d;

    /* renamed from: f */
    private long f19029f;

    /* renamed from: g */
    private Map<String, String> f19030g;

    /* renamed from: h */
    private boolean f19031h;

    /* renamed from: i */
    private long f19032i;

    /* renamed from: j */
    private boolean f19033j;

    /* renamed from: k */
    private long f19034k;

    /* renamed from: l */
    private long f19035l;

    /* renamed from: m */
    private long f19036m;

    /* renamed from: n */
    private boolean f19037n;

    /* renamed from: o */
    private int f19038o;

    /* renamed from: p */
    private int f19039p;

    /* renamed from: q */
    private long f19040q;

    /* renamed from: r */
    private int f19041r;

    /* renamed from: s */
    private int f19042s;

    /* renamed from: t */
    private String f19043t;

    /* renamed from: u */
    private int f19044u;

    /* renamed from: v */
    private List<C7588a> f19045v;

    /* renamed from: z */
    private int f19049z;

    /* renamed from: b */
    private int f19025b = 0;

    /* renamed from: e */
    private long f19028e = 86400;

    /* renamed from: w */
    private boolean f19046w = false;

    /* renamed from: x */
    private int f19047x = 3;

    /* renamed from: y */
    private boolean f19048y = true;

    /* renamed from: A */
    private String f18947A = C7658d.m25828a().f20764e;

    /* renamed from: B */
    private String f18948B = C7658d.m25828a().f20765f;

    /* renamed from: C */
    private int f18949C = 120;

    /* renamed from: D */
    private String f18950D = "";

    /* renamed from: E */
    private String f18951E = "";

    /* renamed from: F */
    private String f18952F = "1.0";

    /* renamed from: G */
    private int f18953G = 1;

    /* renamed from: H */
    private int f18954H = 1;

    /* renamed from: I */
    private int f18955I = 1;

    /* renamed from: J */
    private int f18956J = 0;

    /* renamed from: K */
    private int f18957K = 1;

    /* renamed from: L */
    private int f18958L = 0;

    /* renamed from: N */
    private int f18960N = 30;

    /* renamed from: O */
    private int f18961O = 5;

    /* renamed from: P */
    private int f18962P = 0;

    /* renamed from: Q */
    private int f18963Q = 0;

    /* renamed from: R */
    private int f18964R = 9377;

    /* renamed from: S */
    private int f18965S = 0;

    /* renamed from: T */
    private int f18966T = 0;

    /* renamed from: U */
    private int f18967U = 0;

    /* renamed from: V */
    private int f18968V = 2;

    /* renamed from: W */
    private int f18969W = 10;

    /* renamed from: Y */
    private boolean f18971Y = false;

    /* renamed from: Z */
    private JSONArray f18972Z = new JSONArray();

    /* renamed from: aa */
    private JSONArray f18999aa = new JSONArray();

    /* renamed from: ab */
    private int f19000ab = 0;

    /* renamed from: ac */
    private int f19001ac = 0;

    /* renamed from: ad */
    private int f19002ad = 0;

    /* renamed from: ae */
    private int f19003ae = 3;

    /* renamed from: af */
    private int f19004af = 600;

    /* renamed from: ag */
    private int f19005ag = 10;

    /* renamed from: ah */
    private int f19006ah = 8000;

    /* renamed from: ai */
    private int f19007ai = 8000;

    /* renamed from: aj */
    private int f19008aj = IronSourceConstants.RV_AUCTION_REQUEST;

    /* renamed from: ak */
    private int f19009ak = f18946a;

    /* renamed from: al */
    private int f19010al = 1;

    /* renamed from: ao */
    private String f19013ao = "";

    /* renamed from: ar */
    private boolean f19016ar = false;

    /* renamed from: as */
    private List<Integer> f19017as = new ArrayList();

    /* renamed from: av */
    private String f19020av = "";

    /* renamed from: aw */
    private String f19021aw = "";

    /* renamed from: ax */
    private String f19022ax = "";

    /* renamed from: ay */
    private String f19023ay = "";

    /* renamed from: az */
    private String f19024az = "";

    /* renamed from: aA */
    private String f18973aA = "";

    /* renamed from: aB */
    private String f18974aB = "";

    /* renamed from: aC */
    private String f18975aC = "";

    /* renamed from: aD */
    private String f18976aD = "";

    /* renamed from: aE */
    private String f18977aE = "";

    /* renamed from: aG */
    private int f18979aG = 0;

    /* renamed from: aI */
    private int f18981aI = 0;

    /* renamed from: aJ */
    private String f18982aJ = "";

    /* renamed from: aK */
    private String f18983aK = "";

    /* renamed from: aN */
    private int f18986aN = 0;

    /* renamed from: aO */
    private boolean f18987aO = false;

    /* renamed from: aP */
    private int f18988aP = 120;

    /* renamed from: aS */
    private int f18991aS = 0;

    /* renamed from: aT */
    private int f18992aT = 0;

    /* renamed from: aU */
    private int f18993aU = 0;

    /* renamed from: aV */
    private int f18994aV = 0;

    /* renamed from: aW */
    private int f18995aW = 0;

    /* renamed from: aY */
    private int f18997aY = 1;

    /* renamed from: aZ */
    private String f18998aZ = "";

    /* renamed from: a */
    public final void m24268a(int i2) {
        this.f19049z = i2;
    }

    /* renamed from: a */
    public final int m24267a() {
        return this.f19049z;
    }

    /* renamed from: b */
    public final List<C7588a> m24311b() {
        return this.f19045v;
    }

    /* renamed from: c */
    public final String m24316c() {
        return this.f18950D;
    }

    /* renamed from: d */
    public final int m24320d() {
        return this.f18949C;
    }

    /* renamed from: b */
    public final void m24312b(int i2) {
        this.f18949C = i2;
    }

    /* renamed from: e */
    public final int m24325e() {
        return this.f19025b;
    }

    /* renamed from: c */
    public final void m24317c(int i2) {
        this.f19025b = i2;
    }

    /* renamed from: a */
    public final void m24271a(boolean z) {
        this.f18971Y = z;
    }

    /* renamed from: f */
    public final boolean m24332f() {
        return this.f18971Y;
    }

    /* renamed from: g */
    public final C7348b m24333g() {
        return this.f19012an;
    }

    /* renamed from: h */
    public final C7344a m24335h() {
        return this.f19011am;
    }

    /* renamed from: i */
    public final JSONArray m24337i() {
        return this.f19015aq;
    }

    /* renamed from: j */
    public final JSONObject m24339j() {
        return this.f19014ap;
    }

    /* renamed from: k */
    public final String m24341k() {
        return this.f18951E;
    }

    /* renamed from: l */
    public final String m24343l() {
        return this.f18952F;
    }

    /* renamed from: m */
    public final int m24345m() {
        return this.f19008aj;
    }

    /* renamed from: n */
    public final int m24347n() {
        return this.f19006ah;
    }

    /* renamed from: o */
    public final int m24349o() {
        return this.f19007ai;
    }

    /* renamed from: b */
    public final void m24315b(boolean z) {
        this.f19016ar = z;
    }

    /* renamed from: p */
    public final boolean m24352p() {
        return this.f19016ar;
    }

    /* renamed from: q */
    public final int m24353q() {
        return this.f19001ac;
    }

    /* renamed from: r */
    public final int m24355r() {
        return this.f19002ad;
    }

    /* renamed from: s */
    public final int m24357s() {
        return this.f19003ae;
    }

    /* renamed from: t */
    public final int m24359t() {
        return this.f19004af;
    }

    /* renamed from: u */
    public final int m24361u() {
        return this.f19005ag;
    }

    /* renamed from: v */
    public final int m24363v() {
        return this.f19000ab;
    }

    /* renamed from: w */
    public final JSONArray m24365w() {
        return this.f18972Z;
    }

    /* renamed from: x */
    public final JSONArray m24367x() {
        return this.f18999aa;
    }

    /* renamed from: y */
    public final String m24369y() {
        return this.f18970X;
    }

    /* renamed from: a */
    public final void m24270a(String str) {
        this.f18970X = str;
    }

    /* renamed from: d */
    public final void m24321d(int i2) {
        if (i2 > 0) {
            this.f18969W = i2;
        }
    }

    /* renamed from: z */
    public final int m24371z() {
        return this.f18969W;
    }

    /* renamed from: e */
    public final void m24326e(int i2) {
        this.f18965S = i2;
    }

    /* renamed from: A */
    public final int m24241A() {
        return this.f18965S;
    }

    /* renamed from: f */
    public final void m24330f(int i2) {
        this.f18966T = i2;
    }

    /* renamed from: B */
    public final int m24242B() {
        return this.f18966T;
    }

    /* renamed from: g */
    public final void m24334g(int i2) {
        this.f18967U = i2;
    }

    /* renamed from: C */
    public final int m24243C() {
        return this.f18967U;
    }

    /* renamed from: h */
    public final void m24336h(int i2) {
        this.f18968V = i2;
    }

    /* renamed from: D */
    public final int m24244D() {
        return this.f18968V;
    }

    /* renamed from: E */
    public final String m24245E() {
        return this.f18947A;
    }

    /* renamed from: F */
    public final String m24246F() {
        return this.f18948B;
    }

    /* renamed from: i */
    public final boolean m24338i(int i2) {
        return this.f19017as.contains(Integer.valueOf(i2));
    }

    /* renamed from: G */
    public final int m24247G() {
        return this.f18953G;
    }

    /* renamed from: j */
    public final void m24340j(int i2) {
        this.f18953G = i2;
    }

    /* renamed from: H */
    public final int m24248H() {
        return this.f18954H;
    }

    /* renamed from: k */
    public final void m24342k(int i2) {
        this.f18954H = i2;
    }

    /* renamed from: I */
    public final int m24249I() {
        return this.f18955I;
    }

    /* renamed from: l */
    public final void m24344l(int i2) {
        this.f18955I = i2;
    }

    /* renamed from: J */
    public final int m24250J() {
        return this.f18956J;
    }

    /* renamed from: m */
    public final void m24346m(int i2) {
        this.f18956J = i2;
    }

    /* renamed from: K */
    public final int m24251K() {
        return this.f18957K;
    }

    /* renamed from: n */
    public final void m24348n(int i2) {
        this.f18957K = i2;
    }

    /* renamed from: L */
    public final int m24252L() {
        return this.f18958L;
    }

    /* renamed from: o */
    public final void m24350o(int i2) {
        this.f18958L = i2;
    }

    /* renamed from: M */
    public final int m24253M() {
        return this.f19044u;
    }

    /* renamed from: p */
    public final void m24351p(int i2) {
        this.f19044u = i2;
    }

    /* renamed from: N */
    public final String m24254N() {
        return this.f19043t;
    }

    /* renamed from: b */
    public final void m24314b(String str) {
        this.f19043t = str;
    }

    /* renamed from: O */
    public final int m24255O() {
        return this.f19042s;
    }

    /* renamed from: P */
    public final int m24256P() {
        return this.f19041r;
    }

    /* renamed from: Q */
    public final long m24257Q() {
        if (this.f19040q <= 0) {
            this.f19040q = 7200L;
        }
        return this.f19040q;
    }

    /* renamed from: a */
    public final void m24269a(long j2) {
        this.f19040q = j2;
    }

    /* renamed from: R */
    public final int m24258R() {
        return this.f19019au;
    }

    /* renamed from: q */
    public final void m24354q(int i2) {
        this.f19019au = i2;
    }

    /* renamed from: S */
    public final long m24259S() {
        return this.f19018at;
    }

    /* renamed from: b */
    public final void m24313b(long j2) {
        this.f19018at = j2;
    }

    /* renamed from: T */
    public final boolean m24260T() {
        return this.f19037n;
    }

    /* renamed from: c */
    public final void m24319c(boolean z) {
        this.f19037n = z;
    }

    /* renamed from: U */
    public final long m24261U() {
        return this.f19036m;
    }

    /* renamed from: V */
    public final boolean m24262V() {
        return this.f19033j;
    }

    /* renamed from: d */
    public final void m24324d(boolean z) {
        this.f19033j = z;
    }

    /* renamed from: W */
    public final long m24263W() {
        return this.f19034k;
    }

    /* renamed from: c */
    public final void m24318c(long j2) {
        this.f19034k = j2;
    }

    /* renamed from: d */
    public final void m24322d(long j2) {
        this.f19035l = j2;
    }

    public final String toString() {
        return " cfc=" + this.f19027d + " getpf=" + this.f19028e + " rurl=" + this.f19033j;
    }

    /* renamed from: X */
    public final int m24264X() {
        return this.f19027d;
    }

    /* renamed from: r */
    public final void m24356r(int i2) {
        this.f19027d = i2;
    }

    /* renamed from: Y */
    public final long m24265Y() {
        return this.f19028e;
    }

    /* JADX WARN: Removed duplicated region for block: B:154:0x05b0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:178:0x069c A[Catch: Exception -> 0x06be, TryCatch #12 {Exception -> 0x06be, blocks: (B:7:0x0020, B:10:0x006d, B:13:0x00b5, B:32:0x0157, B:34:0x0239, B:35:0x0244, B:37:0x025a, B:38:0x0293, B:41:0x02af, B:43:0x02c9, B:45:0x02cf, B:46:0x02d5, B:48:0x02db, B:50:0x02e1, B:52:0x02e8, B:55:0x02eb, B:57:0x02f1, B:58:0x02fb, B:60:0x035e, B:62:0x0366, B:65:0x036d, B:67:0x0373, B:68:0x037b, B:70:0x0381, B:73:0x038d, B:76:0x0393, B:96:0x0451, B:105:0x0497, B:126:0x051f, B:132:0x0540, B:134:0x054e, B:136:0x055e, B:137:0x0567, B:176:0x0690, B:178:0x069c, B:179:0x06a6, B:181:0x06b2, B:211:0x068d, B:214:0x058b, B:220:0x057a, B:223:0x053e, B:231:0x048e, B:258:0x0355, B:260:0x025f, B:262:0x0269, B:264:0x026f, B:265:0x0275, B:267:0x027b, B:269:0x0291, B:272:0x0154, B:273:0x00b1, B:274:0x0069, B:98:0x0469, B:101:0x047b, B:104:0x0486, B:149:0x058d, B:187:0x0609, B:207:0x0688, B:155:0x05b0, B:157:0x05ba, B:159:0x05c4, B:161:0x05cc, B:166:0x05e0, B:168:0x05ea, B:170:0x05f2, B:189:0x060e, B:191:0x0618, B:193:0x0622, B:195:0x062a, B:197:0x063f, B:198:0x064f, B:200:0x0659, B:202:0x0661, B:204:0x0676, B:234:0x0307, B:235:0x0319, B:237:0x031f, B:240:0x032b, B:243:0x0335, B:246:0x0343, B:253:0x034b, B:255:0x0351, B:15:0x010b, B:17:0x0113, B:19:0x0119, B:20:0x011f, B:22:0x0125, B:24:0x012f, B:26:0x0148, B:30:0x0150, B:128:0x0530, B:131:0x053b), top: B:6:0x0020, inners: #1, #2, #6, #7, #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x06b2 A[Catch: Exception -> 0x06be, TRY_LEAVE, TryCatch #12 {Exception -> 0x06be, blocks: (B:7:0x0020, B:10:0x006d, B:13:0x00b5, B:32:0x0157, B:34:0x0239, B:35:0x0244, B:37:0x025a, B:38:0x0293, B:41:0x02af, B:43:0x02c9, B:45:0x02cf, B:46:0x02d5, B:48:0x02db, B:50:0x02e1, B:52:0x02e8, B:55:0x02eb, B:57:0x02f1, B:58:0x02fb, B:60:0x035e, B:62:0x0366, B:65:0x036d, B:67:0x0373, B:68:0x037b, B:70:0x0381, B:73:0x038d, B:76:0x0393, B:96:0x0451, B:105:0x0497, B:126:0x051f, B:132:0x0540, B:134:0x054e, B:136:0x055e, B:137:0x0567, B:176:0x0690, B:178:0x069c, B:179:0x06a6, B:181:0x06b2, B:211:0x068d, B:214:0x058b, B:220:0x057a, B:223:0x053e, B:231:0x048e, B:258:0x0355, B:260:0x025f, B:262:0x0269, B:264:0x026f, B:265:0x0275, B:267:0x027b, B:269:0x0291, B:272:0x0154, B:273:0x00b1, B:274:0x0069, B:98:0x0469, B:101:0x047b, B:104:0x0486, B:149:0x058d, B:187:0x0609, B:207:0x0688, B:155:0x05b0, B:157:0x05ba, B:159:0x05c4, B:161:0x05cc, B:166:0x05e0, B:168:0x05ea, B:170:0x05f2, B:189:0x060e, B:191:0x0618, B:193:0x0622, B:195:0x062a, B:197:0x063f, B:198:0x064f, B:200:0x0659, B:202:0x0661, B:204:0x0676, B:234:0x0307, B:235:0x0319, B:237:0x031f, B:240:0x032b, B:243:0x0335, B:246:0x0343, B:253:0x034b, B:255:0x0351, B:15:0x010b, B:17:0x0113, B:19:0x0119, B:20:0x011f, B:22:0x0125, B:24:0x012f, B:26:0x0148, B:30:0x0150, B:128:0x0530, B:131:0x053b), top: B:6:0x0020, inners: #1, #2, #6, #7, #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:188:0x060e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.mbridge.msdk.p312c.C7353e m24239c(java.lang.String r17) {
        /*
            Method dump skipped, instructions count: 1737
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.p312c.C7353e.m24239c(java.lang.String):com.mbridge.msdk.c.e");
    }

    /* renamed from: Z */
    public final long m24266Z() {
        return this.f19032i;
    }

    /* renamed from: aa */
    public final long m24285aa() {
        return this.f19029f * 1000;
    }

    /* renamed from: e */
    public final void m24327e(long j2) {
        this.f19029f = j2;
    }

    /* renamed from: a */
    public static String m24238a(Context context, String str) {
        try {
            C7353e m24393b = C7354f.m24384a().m24393b(C7535b.m25216d().m25239h());
            if (m24393b != null && m24393b.f19030g != null) {
                String host = Uri.parse(str).getHost();
                Iterator<Map.Entry<String, String>> it = m24393b.f19030g.entrySet().iterator();
                while (it.hasNext()) {
                    String key = it.next().getKey();
                    if (!TextUtils.isEmpty(host) && host.contains(key)) {
                        String str2 = m24393b.f19030g.get(key);
                        return TextUtils.isEmpty(str2) ? "" : str2.replace("{gaid}", C7748w.m26348a());
                    }
                }
                return "";
            }
            return "";
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: e */
    public final void m24329e(boolean z) {
        this.f19031h = z;
    }

    /* renamed from: ab */
    public final int m24286ab() {
        return this.f19038o;
    }

    /* renamed from: ac */
    public final int m24287ac() {
        return this.f19039p;
    }

    /* renamed from: ad */
    public final String m24288ad() {
        return this.f19020av;
    }

    /* renamed from: ae */
    public final String m24289ae() {
        return this.f19021aw;
    }

    /* renamed from: af */
    public final String m24290af() {
        return this.f19022ax;
    }

    /* renamed from: ag */
    public final String m24291ag() {
        return this.f19023ay;
    }

    /* renamed from: ah */
    public final String m24292ah() {
        return this.f19024az;
    }

    /* renamed from: ai */
    public final void m24293ai() {
        String language = Locale.getDefault().getLanguage();
        if (!((TextUtils.isEmpty(this.f19020av) || TextUtils.isEmpty(this.f19021aw) || TextUtils.isEmpty(this.f19022ax) || TextUtils.isEmpty(this.f19023ay)) ? false : true)) {
            if (!TextUtils.isEmpty(language) && language.equals("zh")) {
                this.f19020av = "确认关闭？";
                this.f19021aw = "关闭后您将不会获得任何奖励噢~ ";
                this.f19022ax = "确认关闭";
                this.f19023ay = "继续观看";
            } else {
                this.f19020av = "Confirm to close? ";
                this.f19021aw = "You will not be rewarded after closing the window";
                this.f19022ax = "Close it";
                this.f19023ay = "Continue";
            }
        }
        if ((TextUtils.isEmpty(this.f19020av) || TextUtils.isEmpty(this.f19021aw) || TextUtils.isEmpty(this.f19022ax) || TextUtils.isEmpty(this.f19024az)) ? false : true) {
            return;
        }
        if (!TextUtils.isEmpty(language) && language.equals("zh")) {
            this.f19020av = "确认关闭？";
            this.f19021aw = "关闭后您将不会获得任何奖励噢~ ";
            this.f19022ax = "确认关闭";
            this.f19024az = "继续试玩";
            return;
        }
        this.f19020av = "Confirm to close? ";
        this.f19021aw = "You will not be rewarded after closing the window";
        this.f19022ax = "Close it";
        this.f19024az = "Continue";
    }

    /* renamed from: aj */
    public final String m24294aj() {
        return this.f18973aA;
    }

    /* renamed from: ak */
    public final String m24295ak() {
        return this.f18974aB;
    }

    /* renamed from: al */
    public final String m24296al() {
        return this.f18975aC;
    }

    /* renamed from: am */
    public final Map<String, a> m24297am() {
        return this.f18978aF;
    }

    /* renamed from: f */
    private static Map<String, a> m24240f(String str) {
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
                    aVar.m24373a(optJSONObject);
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

    /* renamed from: an */
    public final int m24298an() {
        return this.f18960N;
    }

    /* renamed from: ao */
    public final int m24299ao() {
        return this.f18961O;
    }

    /* renamed from: ap */
    public final int m24300ap() {
        return this.f18962P;
    }

    /* renamed from: aq */
    public final int m24301aq() {
        return this.f18963Q;
    }

    /* renamed from: ar */
    public final boolean m24302ar() {
        return this.f19046w;
    }

    /* renamed from: as */
    public final int m24303as() {
        return this.f19047x;
    }

    /* renamed from: at */
    public final boolean m24304at() {
        return this.f19048y;
    }

    /* renamed from: au */
    public final b m24305au() {
        return this.f18980aH;
    }

    /* renamed from: av */
    public final int m24306av() {
        return this.f19010al;
    }

    /* renamed from: s */
    public final void m24358s(int i2) {
        this.f19010al = i2;
    }

    /* compiled from: Setting.java */
    /* renamed from: com.mbridge.msdk.c.e$b */
    public static class b {

        /* renamed from: a */
        private String f19054a;

        /* renamed from: b */
        private String f19055b;

        /* renamed from: c */
        private String f19056c;

        /* renamed from: d */
        private String f19057d;

        /* renamed from: e */
        private String f19058e;

        /* renamed from: f */
        private JSONArray f19059f;

        /* renamed from: a */
        public static b m24377a(JSONObject jSONObject) {
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            b bVar = new b();
            Context m25238g = C7535b.m25216d().m25238g();
            bVar.f19054a = jSONObject.optString("title", m25238g.getString(C7745t.m26412a(m25238g, "mbridge_cm_feedback_dialog_title", "string")));
            bVar.f19055b = jSONObject.optString("cancel", m25238g.getString(C7745t.m26412a(m25238g, "mbridge_cm_feedback_dialog_close_close", "string")));
            bVar.f19056c = jSONObject.optString("submit", m25238g.getString(C7745t.m26412a(m25238g, "mbridge_cm_feedback_dialog_close_submit", "string")));
            bVar.f19057d = jSONObject.optString("submit_notice", m25238g.getString(C7745t.m26412a(m25238g, "mbridge_cm_feedback_dialog_submit_notice", "string")));
            bVar.f19058e = jSONObject.optString("privacy", m25238g.getString(C7745t.m26412a(m25238g, "mbridge_cm_feedback_dialog_privacy_des", "string")));
            JSONArray optJSONArray = jSONObject.optJSONArray(AppLovinEventTypes.USER_VIEWED_CONTENT);
            bVar.f19059f = optJSONArray;
            if (optJSONArray == null) {
                JSONArray jSONArray = new JSONArray();
                bVar.f19059f = jSONArray;
                jSONArray.put(m25238g.getString(C7745t.m26412a(m25238g, "mbridge_cm_feedback_dialog_content_not_play", "string")));
                bVar.f19059f.put(m25238g.getString(C7745t.m26412a(m25238g, "mbridge_cm_feedback_dialog_content_sound_problems", "string")));
                bVar.f19059f.put(m25238g.getString(C7745t.m26412a(m25238g, "mbridge_cm_feedback_dialog_content_misleading", "string")));
                bVar.f19059f.put(m25238g.getString(C7745t.m26412a(m25238g, "mbridge_cm_feedback_dialog_content_fraud", "string")));
                bVar.f19059f.put(m25238g.getString(C7745t.m26412a(m25238g, "mbridge_cm_feedback_dialog_content_por_violence", "string")));
                bVar.f19059f.put(m25238g.getString(C7745t.m26412a(m25238g, "mbridge_cm_feedback_dialog_content_other", "string")));
            }
            return bVar;
        }

        /* renamed from: a */
        public final String m24378a() {
            return this.f19054a;
        }

        /* renamed from: b */
        public final String m24379b() {
            return this.f19055b;
        }

        /* renamed from: c */
        public final String m24380c() {
            return this.f19056c;
        }

        /* renamed from: d */
        public final String m24381d() {
            return this.f19057d;
        }

        /* renamed from: e */
        public final String m24382e() {
            return this.f19058e;
        }

        /* renamed from: f */
        public final JSONArray m24383f() {
            return this.f19059f;
        }
    }

    /* compiled from: Setting.java */
    /* renamed from: com.mbridge.msdk.c.e$a */
    public static class a {

        /* renamed from: a */
        private List<String> f19050a;

        /* renamed from: b */
        private List<String> f19051b;

        /* renamed from: c */
        private List<String> f19052c;

        /* renamed from: d */
        private List<String> f19053d;

        /* renamed from: a */
        public final List<String> m24372a() {
            return this.f19050a;
        }

        /* renamed from: b */
        public final List<String> m24374b() {
            return this.f19051b;
        }

        /* renamed from: c */
        public final List<String> m24375c() {
            return this.f19052c;
        }

        /* renamed from: d */
        public final List<String> m24376d() {
            return this.f19053d;
        }

        /* renamed from: a */
        public final void m24373a(JSONObject jSONObject) {
            try {
                JSONArray optJSONArray = jSONObject.optJSONArray("x");
                if (optJSONArray != null) {
                    this.f19050a = C7740o.m26387a(optJSONArray);
                }
                JSONArray optJSONArray2 = jSONObject.optJSONArray("y");
                if (optJSONArray2 != null) {
                    this.f19051b = C7740o.m26387a(optJSONArray2);
                }
                JSONArray optJSONArray3 = jSONObject.optJSONArray("width");
                if (optJSONArray3 != null) {
                    this.f19052c = C7740o.m26387a(optJSONArray3);
                }
                JSONArray optJSONArray4 = jSONObject.optJSONArray("height");
                if (optJSONArray4 != null) {
                    this.f19053d = C7740o.m26387a(optJSONArray4);
                }
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    e2.printStackTrace();
                }
            }
        }
    }

    /* renamed from: aw */
    public final String m24307aw() {
        return this.f18983aK;
    }

    /* renamed from: d */
    public final void m24323d(String str) {
        this.f18983aK = str;
    }

    /* renamed from: ax */
    public final String m24308ax() {
        return this.f18982aJ;
    }

    /* renamed from: e */
    public final void m24328e(String str) {
        this.f18982aJ = str;
    }

    /* renamed from: ay */
    public final String m24309ay() {
        return this.f18984aL;
    }

    /* renamed from: az */
    public final String m24310az() {
        return this.f18985aM;
    }

    /* renamed from: aA */
    public final int m24272aA() {
        return this.f18986aN;
    }

    /* renamed from: t */
    public final void m24360t(int i2) {
        this.f18986aN = i2;
    }

    /* renamed from: aB */
    public final boolean m24273aB() {
        return this.f18987aO;
    }

    /* renamed from: f */
    public final void m24331f(boolean z) {
        this.f18987aO = z;
    }

    /* renamed from: aC */
    public final int m24274aC() {
        return this.f18988aP;
    }

    /* renamed from: u */
    public final void m24362u(int i2) {
        this.f18988aP = i2;
    }

    /* renamed from: aD */
    public final ArrayList<Integer> m24275aD() {
        return this.f18989aQ;
    }

    /* renamed from: aE */
    public final HashMap<String, String> m24276aE() {
        return this.f18990aR;
    }

    /* renamed from: aF */
    public final int m24277aF() {
        return this.f18991aS;
    }

    /* renamed from: aG */
    public final int m24278aG() {
        return this.f18992aT;
    }

    /* renamed from: v */
    public final void m24364v(int i2) {
        this.f18992aT = i2;
    }

    /* renamed from: aH */
    public final String m24279aH() {
        return this.f19026c;
    }

    /* renamed from: aI */
    public final int m24280aI() {
        return this.f18993aU;
    }

    /* renamed from: w */
    public final void m24366w(int i2) {
        this.f18993aU = i2;
    }

    /* renamed from: aJ */
    public final int m24281aJ() {
        return this.f18994aV;
    }

    /* renamed from: x */
    public final void m24368x(int i2) {
        this.f18994aV = i2;
    }

    /* renamed from: aK */
    public final int m24282aK() {
        return this.f18997aY;
    }

    /* renamed from: y */
    public final void m24370y(int i2) {
        this.f18997aY = i2;
    }

    /* renamed from: aL */
    public final String m24283aL() {
        return this.f18998aZ;
    }

    /* renamed from: aM */
    public final String m24284aM() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("cc", this.f19026c);
            jSONObject.put("cfc", this.f19027d);
            jSONObject.put("cfb", this.f19031h);
            jSONObject.put(CampaignEx.JSON_KEY_PLCT, this.f19034k);
            jSONObject.put("awct", this.f19035l);
            jSONObject.put("rurl", this.f19033j);
            jSONObject.put("ujds", this.f19037n);
            jSONObject.put(CampaignEx.JSON_KEY_PLCTB, this.f19040q);
            jSONObject.put("tcto", this.f19029f);
            jSONObject.put("mv_wildcard", this.f19043t);
            jSONObject.put("is_startup_crashsystem", this.f19044u);
            jSONObject.put("sfct", this.f19018at);
            jSONObject.put("pcrn", this.f19041r);
            jSONObject.put("adct", this.f19019au);
            jSONObject.put("atrqt", this.f19025b);
            jSONObject.put("omsdkjs_url", this.f18982aJ);
            jSONObject.put("mcs", this.f18949C);
            jSONObject.put("GDPR_area", this.f18987aO);
            jSONObject.put("alrbs", this.f18986aN);
            jSONObject.put(ApsMetricsDataMap.APSMETRICS_FIELD_CONNECTIONTYPE, this.f18988aP);
            jSONObject.put("isDefault", this.f18992aT);
            jSONObject.put("st_net", this.f18997aY);
            jSONObject.put("vtag", this.f18998aZ);
            return jSONObject.toString();
        } catch (Throwable th) {
            C7712aa.m26198d("Setting", th.getMessage());
            return null;
        }
    }
}
