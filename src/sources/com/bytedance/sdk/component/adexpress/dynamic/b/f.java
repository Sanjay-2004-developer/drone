package com.bytedance.sdk.component.adexpress.dynamic.b;

import com.cooingdv.rcufo.tools.IConstants;
import com.ironsource.sdk.constants.a;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.text.Typography;
import kotlinx.coroutines.DebugKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONArray;
import org.json.JSONObject;
import org.objectweb.asm.signature.SignatureVisitor;

/* compiled from: DynamicLayoutBrickValue.java */
/* loaded from: classes2.dex */
public class f {
    private int A;
    private double B;
    private double C;
    private String D;
    private String E;
    private String F;
    private String G;
    private String H;
    private boolean I;
    private int J;
    private int K;
    private int L;
    private int M;
    private int N;
    private double O;
    private int P;
    private boolean Q;
    private int R;
    private boolean S;
    private int T;
    private String U;
    private boolean V;
    private boolean W;
    private boolean X;
    private boolean Y;
    private String Z;

    /* renamed from: a, reason: collision with root package name */
    private float f2670a;
    private JSONObject aA;
    private int aB;
    private String aC;
    private boolean aD;
    private JSONObject aE;
    private int aF;
    private int aG;
    private int aH;
    private int aI;
    private int aJ;
    private String aK;
    private String aL;
    private int aa;
    private boolean ab;
    private int ac;
    private int ad;
    private int ae;
    private int af;
    private int ag;
    private int ah;
    private String ai;
    private String aj;
    private boolean ak;
    private int al;
    private int am;
    private int an;
    private List<a> ao;
    private int ap;
    private int aq;
    private int ar;
    private int as;
    private boolean at;
    private boolean au;
    private boolean av;
    private int aw;
    private boolean ax;
    private double ay;
    private JSONObject az;

    /* renamed from: b, reason: collision with root package name */
    private float f2671b;

    /* renamed from: c, reason: collision with root package name */
    private float f2672c;

    /* renamed from: d, reason: collision with root package name */
    private float f2673d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f2674e;

    /* renamed from: f, reason: collision with root package name */
    private float f2675f;

    /* renamed from: g, reason: collision with root package name */
    private float f2676g;

    /* renamed from: h, reason: collision with root package name */
    private float f2677h;

    /* renamed from: i, reason: collision with root package name */
    private float f2678i;

    /* renamed from: j, reason: collision with root package name */
    private float f2679j;

    /* renamed from: k, reason: collision with root package name */
    private double f2680k;

    /* renamed from: l, reason: collision with root package name */
    private double f2681l;

    /* renamed from: m, reason: collision with root package name */
    private String f2682m;

    /* renamed from: n, reason: collision with root package name */
    private String f2683n;

    /* renamed from: o, reason: collision with root package name */
    private String f2684o;

    /* renamed from: p, reason: collision with root package name */
    private String f2685p;

    /* renamed from: q, reason: collision with root package name */
    private String f2686q;

    /* renamed from: r, reason: collision with root package name */
    private String f2687r;

    /* renamed from: s, reason: collision with root package name */
    private String f2688s;
    private String t;
    private String u;
    private String v;
    private String w;
    private String x;
    private boolean y;
    private int z;

    public static f a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        f fVar = new f();
        fVar.b(jSONObject.optString("adType", "embeded"));
        fVar.o(jSONObject.optString("clickArea", "creative"));
        fVar.p(jSONObject.optString("clickTigger", CampaignEx.JSON_NATIVE_VIDEO_CLICK));
        fVar.c(jSONObject.optString(TtmlNode.ATTR_TTS_FONT_FAMILY, "PingFangSC"));
        fVar.d(jSONObject.optString(TtmlNode.ATTR_TTS_TEXT_ALIGN, TtmlNode.LEFT));
        fVar.e(jSONObject.optString("color", "#999999"));
        fVar.f(jSONObject.optString("bgColor", a.h.T));
        fVar.g(jSONObject.optString("bgImgUrl", ""));
        fVar.h(jSONObject.optString("borderColor", "#000000"));
        fVar.i(jSONObject.optString("borderStyle", "solid"));
        fVar.j(jSONObject.optString("heightMode", DebugKt.DEBUG_PROPERTY_VALUE_AUTO));
        fVar.k(jSONObject.optString("widthMode", "fixed"));
        fVar.l(jSONObject.optString("interactText", ""));
        fVar.c(jSONObject.optBoolean("isShowBgControl", false));
        fVar.m(jSONObject.optString("interactBgColor", ""));
        JSONObject optJSONObject = jSONObject.optJSONObject("interactPosition");
        if (optJSONObject != null) {
            fVar.g(optJSONObject.optInt("translateY", 0));
            fVar.h(optJSONObject.optInt("translateX", 0));
            fVar.d(optJSONObject.optDouble("scaleX", 0.0d));
            fVar.e(optJSONObject.optDouble("scaleY", 0.0d));
        }
        fVar.n(jSONObject.optString("interactType", ""));
        fVar.e(jSONObject.optInt("interactSlideDirection", -1));
        fVar.q(jSONObject.optString("justifyHorizontal", "space-around"));
        fVar.r(jSONObject.optString("justifyVertical", "flex-start"));
        fVar.b(jSONObject.optDouble("timingStart"));
        fVar.c(jSONObject.optDouble("timingEnd"));
        fVar.d((float) jSONObject.optDouble("width", 0.0d));
        fVar.c((float) jSONObject.optDouble("height", 0.0d));
        fVar.a((float) jSONObject.optDouble("borderRadius", 0.0d));
        fVar.b((float) jSONObject.optDouble("borderSize", 0.0d));
        fVar.b(jSONObject.optBoolean("interactValidate", false));
        fVar.i((float) jSONObject.optDouble(TtmlNode.ATTR_TTS_FONT_SIZE, 0.0d));
        fVar.e((float) jSONObject.optDouble("paddingBottom", 0.0d));
        fVar.f((float) jSONObject.optDouble("paddingLeft", 0.0d));
        fVar.g((float) jSONObject.optDouble("paddingRight", 0.0d));
        fVar.h((float) jSONObject.optDouble("paddingTop", 0.0d));
        fVar.d(jSONObject.optBoolean("lineFeed", false));
        fVar.i(jSONObject.optInt("lineCount", 0));
        fVar.f(jSONObject.optDouble("lineHeight", 1.2d));
        fVar.n(jSONObject.optInt("letterSpacing", 0));
        fVar.e(jSONObject.optBoolean("isDataFixed", false));
        fVar.o(jSONObject.optInt(TtmlNode.ATTR_TTS_FONT_WEIGHT));
        fVar.f(jSONObject.optBoolean("lineLimit"));
        fVar.p(jSONObject.optInt(a.h.L));
        fVar.s(jSONObject.optString("align"));
        fVar.g(jSONObject.optBoolean("useLeft"));
        fVar.h(jSONObject.optBoolean("useRight"));
        fVar.i(jSONObject.optBoolean("useTop"));
        fVar.j(jSONObject.optBoolean("useBottom"));
        fVar.t(jSONObject.optString("data"));
        fVar.l(jSONObject.optInt("marginLeft"));
        fVar.m(jSONObject.optInt("marginRight"));
        fVar.j(jSONObject.optInt("marginTop"));
        fVar.k(jSONObject.optInt("marginBottom"));
        fVar.q(jSONObject.optInt("tagMaxCount"));
        fVar.k(jSONObject.optBoolean("allowTextFlow"));
        fVar.r(jSONObject.optInt("textFlowType"));
        fVar.s(jSONObject.optInt("textFlowDuration"));
        fVar.t(jSONObject.optInt(TtmlNode.LEFT));
        fVar.u(jSONObject.optInt(TtmlNode.RIGHT));
        fVar.v(jSONObject.optInt("top"));
        fVar.w(jSONObject.optInt("bottom"));
        fVar.u(jSONObject.optString("alignItems", "flex-start"));
        fVar.v(jSONObject.optString("direction", ""));
        fVar.a(jSONObject.optBoolean("loop", false));
        fVar.x(jSONObject.optInt("zIndex"));
        fVar.z(jSONObject.optInt("interactVisibleTime"));
        fVar.y(jSONObject.optInt("interactHiddenTime"));
        fVar.a(jSONObject.optString("bgGradient"));
        fVar.A(jSONObject.optInt("areaType"));
        fVar.B(jSONObject.optInt("interactSlideThreshold", 0));
        fVar.E(jSONObject.optInt("interactBottomDistance", 0));
        fVar.o(jSONObject.optBoolean("openPlayableLandingPage", false));
        fVar.b(jSONObject.optJSONObject("video"));
        fVar.c(jSONObject.optJSONObject(IConstants.IMAGE));
        fVar.C(jSONObject.optInt("borderShadowExtent"));
        fVar.l(jSONObject.optBoolean("bgGauseBlur"));
        fVar.D(jSONObject.optInt("bgGauseBlurRadius"));
        fVar.m(jSONObject.optBoolean("showTimeProgress", false));
        fVar.n(jSONObject.optBoolean("showPlayButton", false));
        fVar.a(jSONObject.optDouble("bgColorCg", 0.0d));
        fVar.f(jSONObject.optInt("bgMaterialCenterCalcColor", 0));
        fVar.b(jSONObject.optInt("borderTopLeftRadius", 0));
        fVar.a(jSONObject.optInt("borderTopRightRadius", 0));
        fVar.d(jSONObject.optInt("borderBottomLeftRadius", 0));
        fVar.c(jSONObject.optInt("borderBottomRightRadius", 0));
        fVar.d(jSONObject.optJSONObject("interactI18n"));
        fVar.w(jSONObject.optString("imageObjectFit"));
        try {
            JSONArray optJSONArray = jSONObject.optJSONArray("animations");
            if (optJSONArray != null) {
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                    JSONObject jSONObject2 = optJSONArray.getJSONObject(i2);
                    a aVar = new a();
                    aVar.d(jSONObject2.optString("animationType"));
                    aVar.a(jSONObject2.optDouble("animationDuration"));
                    aVar.b(jSONObject2.optDouble("animationScaleX"));
                    aVar.c(jSONObject2.optDouble("animationScaleY"));
                    aVar.e(jSONObject2.optString("animationTimeFunction"));
                    aVar.d(jSONObject2.optDouble("animationDelay"));
                    aVar.f(jSONObject2.optInt("animationIterationCount"));
                    aVar.f(jSONObject2.optString("animationDirection"));
                    aVar.e(jSONObject2.optDouble("animationInterval"));
                    aVar.a(jSONObject2.optInt("animationBorderWidth"));
                    aVar.a(jSONObject2.optLong(a.h.W));
                    aVar.b(jSONObject2.optInt("animationEffectWidth"));
                    aVar.c(jSONObject2.optInt("animationSwing", 1));
                    aVar.d(jSONObject2.optInt("animationTranslateX"));
                    aVar.e(jSONObject2.optInt("animationTranslateY"));
                    aVar.c(jSONObject2.optString("animationRippleBackgroundColor"));
                    aVar.b(jSONObject2.optString("animationScaleDirection"));
                    aVar.g(jSONObject2.optInt("animationFadeStart"));
                    aVar.h(jSONObject2.optInt("animationFadeEnd"));
                    aVar.a(jSONObject2.optString("animationRubInDirection"));
                    if (fVar.s() > 0.0d) {
                        aVar.d(aVar.n() + fVar.s());
                    }
                    arrayList.add(aVar);
                }
                fVar.a(arrayList);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return fVar;
    }

    public boolean a() {
        return this.ak;
    }

    public void a(boolean z) {
        this.ak = z;
    }

    public int b() {
        return this.aG;
    }

    public void a(int i2) {
        this.aG = i2;
    }

    public int c() {
        return this.aH;
    }

    public void b(int i2) {
        this.aH = i2;
    }

    public int d() {
        return this.aI;
    }

    public void c(int i2) {
        this.aI = i2;
    }

    public int e() {
        return this.aJ;
    }

    public void d(int i2) {
        this.aJ = i2;
    }

    public JSONObject f() {
        return this.aE;
    }

    public int g() {
        return this.aB;
    }

    public void e(int i2) {
        this.aB = i2;
    }

    public double h() {
        return this.ay;
    }

    public void a(double d2) {
        this.ay = d2;
    }

    public int i() {
        return this.aF;
    }

    public void f(int i2) {
        this.aF = i2;
    }

    public String j() {
        return this.aL;
    }

    public void a(String str) {
        this.aL = str;
    }

    public float k() {
        return this.f2670a;
    }

    public void a(float f2) {
        this.f2670a = f2;
    }

    public float l() {
        return this.f2671b;
    }

    public void b(float f2) {
        this.f2671b = f2;
    }

    public void c(float f2) {
        this.f2672c = f2;
    }

    public void d(float f2) {
        this.f2673d = f2;
    }

    public boolean m() {
        return this.f2674e;
    }

    public void b(boolean z) {
        this.f2674e = z;
    }

    public float n() {
        return this.f2675f;
    }

    public void e(float f2) {
        this.f2675f = f2;
    }

    public float o() {
        return this.f2676g;
    }

    public void f(float f2) {
        this.f2676g = f2;
    }

    public float p() {
        return this.f2677h;
    }

    public void g(float f2) {
        this.f2677h = f2;
    }

    public float q() {
        return this.f2678i;
    }

    public void h(float f2) {
        this.f2678i = f2;
    }

    public float r() {
        return this.f2679j;
    }

    public void i(float f2) {
        this.f2679j = f2;
    }

    public double s() {
        return this.f2680k;
    }

    public void b(double d2) {
        this.f2680k = d2;
    }

    public double t() {
        return this.f2681l;
    }

    public void c(double d2) {
        this.f2681l = d2;
    }

    public void b(String str) {
        this.f2682m = str;
    }

    public void c(String str) {
        this.f2683n = str;
    }

    public String u() {
        return this.f2684o;
    }

    public void d(String str) {
        this.f2684o = str;
    }

    public String v() {
        return this.f2685p;
    }

    public void e(String str) {
        this.f2685p = str;
    }

    public String w() {
        return this.f2686q;
    }

    public void f(String str) {
        this.f2686q = str;
    }

    public void g(String str) {
        this.f2687r = str;
    }

    public String x() {
        return this.f2687r;
    }

    public String y() {
        return this.f2688s;
    }

    public void h(String str) {
        this.f2688s = str;
    }

    public void i(String str) {
        this.t = str;
    }

    public String z() {
        return this.u;
    }

    public void j(String str) {
        this.u = str;
    }

    public String A() {
        return this.v;
    }

    public void k(String str) {
        this.v = str;
    }

    public String B() {
        return this.w;
    }

    public void l(String str) {
        this.w = str;
    }

    public String C() {
        return this.x;
    }

    public void m(String str) {
        this.x = str;
    }

    public boolean D() {
        return this.y;
    }

    public void c(boolean z) {
        this.y = z;
    }

    public int E() {
        return this.z;
    }

    public void g(int i2) {
        this.z = i2;
    }

    public int F() {
        return this.A;
    }

    public void h(int i2) {
        this.A = i2;
    }

    public double G() {
        return this.B;
    }

    public void d(double d2) {
        this.B = d2;
    }

    public double H() {
        return this.C;
    }

    public void e(double d2) {
        this.C = d2;
    }

    public String I() {
        return this.D;
    }

    public void n(String str) {
        this.D = str;
    }

    public String J() {
        return this.E;
    }

    public void o(String str) {
        this.E = str;
    }

    public String K() {
        return this.F;
    }

    public void p(String str) {
        this.F = str;
    }

    public String L() {
        return this.G;
    }

    public void q(String str) {
        this.G = str;
    }

    public String M() {
        return this.H;
    }

    public void r(String str) {
        this.H = str;
    }

    public boolean N() {
        return this.I;
    }

    public void d(boolean z) {
        this.I = z;
    }

    public void i(int i2) {
        this.J = i2;
    }

    public int O() {
        return this.J;
    }

    public int P() {
        return this.K;
    }

    public void j(int i2) {
        this.K = i2;
    }

    public int Q() {
        return this.L;
    }

    public void k(int i2) {
        this.L = i2;
    }

    public int R() {
        return this.M;
    }

    public void l(int i2) {
        this.M = i2;
    }

    public int S() {
        return this.N;
    }

    public void m(int i2) {
        this.N = i2;
    }

    public double T() {
        return this.O;
    }

    public void f(double d2) {
        this.O = d2;
    }

    public int U() {
        return this.P;
    }

    public void n(int i2) {
        this.P = i2;
    }

    public boolean V() {
        return this.Q;
    }

    public void e(boolean z) {
        this.Q = z;
    }

    public int W() {
        return this.R;
    }

    public void o(int i2) {
        this.R = i2;
    }

    public boolean X() {
        return this.S;
    }

    public void f(boolean z) {
        this.S = z;
    }

    public int Y() {
        return this.T;
    }

    public void p(int i2) {
        this.T = i2;
    }

    public String Z() {
        return this.U;
    }

    public void s(String str) {
        this.U = str;
    }

    public boolean aa() {
        return this.V;
    }

    public void g(boolean z) {
        this.V = z;
    }

    public boolean ab() {
        return this.W;
    }

    public void h(boolean z) {
        this.W = z;
    }

    public boolean ac() {
        return this.X;
    }

    public void i(boolean z) {
        this.X = z;
    }

    public boolean ad() {
        return this.Y;
    }

    public void j(boolean z) {
        this.Y = z;
    }

    public String ae() {
        return this.Z;
    }

    public void t(String str) {
        this.Z = str;
    }

    public int af() {
        return this.aa;
    }

    public void q(int i2) {
        this.aa = i2;
    }

    public boolean ag() {
        return this.ab;
    }

    public void k(boolean z) {
        this.ab = z;
    }

    public int ah() {
        return this.ac;
    }

    public void r(int i2) {
        this.ac = i2;
    }

    public int ai() {
        return this.ad;
    }

    public void s(int i2) {
        this.ad = i2;
    }

    public int aj() {
        return this.ae;
    }

    public void t(int i2) {
        this.ae = i2;
    }

    public int ak() {
        return this.af;
    }

    public void u(int i2) {
        this.af = i2;
    }

    public int al() {
        return this.ag;
    }

    public void v(int i2) {
        this.ag = i2;
    }

    public int am() {
        return this.ah;
    }

    public void w(int i2) {
        this.ah = i2;
    }

    public String an() {
        return this.ai;
    }

    public void u(String str) {
        this.ai = str;
    }

    public String ao() {
        return this.aj;
    }

    public void v(String str) {
        this.aj = str;
    }

    public int ap() {
        return this.al;
    }

    public void x(int i2) {
        this.al = i2;
    }

    public int aq() {
        return this.am;
    }

    public void y(int i2) {
        this.am = i2;
    }

    public int ar() {
        return this.an;
    }

    public void z(int i2) {
        this.an = i2;
    }

    public boolean as() {
        return this.aD;
    }

    public void w(String str) {
        this.aK = str;
    }

    public String at() {
        return this.aK;
    }

    public List<a> au() {
        return this.ao;
    }

    public int av() {
        List<a> list = this.ao;
        if (list == null) {
            return 0;
        }
        for (a aVar : list) {
            if ("translate".equals(aVar.i()) && aVar.g() < 0) {
                return -aVar.g();
            }
        }
        return 0;
    }

    public void a(List<a> list) {
        this.ao = list;
    }

    public int aw() {
        return this.ap;
    }

    public void A(int i2) {
        this.ap = i2;
    }

    public int ax() {
        return this.aq;
    }

    public void B(int i2) {
        this.aq = i2;
    }

    public int ay() {
        return this.ar;
    }

    public void C(int i2) {
        this.ar = i2;
    }

    public boolean az() {
        return this.at;
    }

    public void l(boolean z) {
        this.at = z;
    }

    public int aA() {
        return this.as;
    }

    public void D(int i2) {
        this.as = i2;
    }

    public boolean aB() {
        return this.au;
    }

    public void m(boolean z) {
        this.au = z;
    }

    public boolean aC() {
        return this.av;
    }

    public void n(boolean z) {
        this.av = z;
    }

    public int aD() {
        return this.aw;
    }

    public void E(int i2) {
        this.aw = i2;
    }

    public String aE() {
        return this.aC;
    }

    public boolean aF() {
        return this.ax;
    }

    public void o(boolean z) {
        this.ax = z;
    }

    public void b(JSONObject jSONObject) {
        this.az = jSONObject;
    }

    public void c(JSONObject jSONObject) {
        this.aA = jSONObject;
    }

    public void d(JSONObject jSONObject) {
        this.aE = jSONObject;
    }

    public void aG() {
        a(this, this.az);
    }

    public void aH() {
        a(this, this.aA);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private void a(f fVar, JSONObject jSONObject) {
        if (fVar == null || jSONObject == null) {
            return;
        }
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            next.hashCode();
            char c2 = 65535;
            switch (next.hashCode()) {
                case -2067713583:
                    if (next.equals("isShowBgControl")) {
                        c2 = 0;
                        break;
                    }
                    break;
                case -1965619659:
                    if (next.equals("clickArea")) {
                        c2 = 1;
                        break;
                    }
                    break;
                case -1885934767:
                    if (next.equals("bgImgUrl")) {
                        c2 = 2;
                        break;
                    }
                    break;
                case -1822062213:
                    if (next.equals("lineCount")) {
                        c2 = 3;
                        break;
                    }
                    break;
                case -1821293778:
                    if (next.equals("openPlayableLandingPage")) {
                        c2 = 4;
                        break;
                    }
                    break;
                case -1813937113:
                    if (next.equals("lineLimit")) {
                        c2 = 5;
                        break;
                    }
                    break;
                case -1578250488:
                    if (next.equals("interactBgColor")) {
                        c2 = 6;
                        break;
                    }
                    break;
                case -1501175880:
                    if (next.equals("paddingLeft")) {
                        c2 = 7;
                        break;
                    }
                    break;
                case -1422965251:
                    if (next.equals("adType")) {
                        c2 = '\b';
                        break;
                    }
                    break;
                case -1383228885:
                    if (next.equals("bottom")) {
                        c2 = '\t';
                        break;
                    }
                    break;
                case -1224696685:
                    if (next.equals(TtmlNode.ATTR_TTS_FONT_FAMILY)) {
                        c2 = '\n';
                        break;
                    }
                    break;
                case -1221029593:
                    if (next.equals("height")) {
                        c2 = 11;
                        break;
                    }
                    break;
                case -1065511464:
                    if (next.equals(TtmlNode.ATTR_TTS_TEXT_ALIGN)) {
                        c2 = '\f';
                        break;
                    }
                    break;
                case -1063257157:
                    if (next.equals("alignItems")) {
                        c2 = '\r';
                        break;
                    }
                    break;
                case -1046708884:
                    if (next.equals("interactValidate")) {
                        c2 = 14;
                        break;
                    }
                    break;
                case -1044792121:
                    if (next.equals("marginTop")) {
                        c2 = 15;
                        break;
                    }
                    break;
                case -1019884910:
                    if (next.equals("useBottom")) {
                        c2 = 16;
                        break;
                    }
                    break;
                case -962590849:
                    if (next.equals("direction")) {
                        c2 = 17;
                        break;
                    }
                    break;
                case -912366651:
                    if (next.equals("tagMaxCount")) {
                        c2 = 18;
                        break;
                    }
                    break;
                case -848877971:
                    if (next.equals("interactHiddenTime")) {
                        c2 = 19;
                        break;
                    }
                    break;
                case -836058546:
                    if (next.equals("useTop")) {
                        c2 = 20;
                        break;
                    }
                    break;
                case -734428249:
                    if (next.equals(TtmlNode.ATTR_TTS_FONT_WEIGHT)) {
                        c2 = 21;
                        break;
                    }
                    break;
                case -731417480:
                    if (next.equals("zIndex")) {
                        c2 = 22;
                        break;
                    }
                    break;
                case -709393864:
                    if (next.equals("timingStart")) {
                        c2 = 23;
                        break;
                    }
                    break;
                case -515807685:
                    if (next.equals("lineHeight")) {
                        c2 = 24;
                        break;
                    }
                    break;
                case -321658193:
                    if (next.equals("textFlowDuration")) {
                        c2 = 25;
                        break;
                    }
                    break;
                case -295409451:
                    if (next.equals("useRight")) {
                        c2 = 26;
                        break;
                    }
                    break;
                case -289173127:
                    if (next.equals("marginBottom")) {
                        c2 = 27;
                        break;
                    }
                    break;
                case -204859874:
                    if (next.equals("bgColor")) {
                        c2 = 28;
                        break;
                    }
                    break;
                case -148259282:
                    if (next.equals("useLeft")) {
                        c2 = 29;
                        break;
                    }
                    break;
                case -51738487:
                    if (next.equals("widthMode")) {
                        c2 = 30;
                        break;
                    }
                    break;
                case 115029:
                    if (next.equals("top")) {
                        c2 = 31;
                        break;
                    }
                    break;
                case 3076010:
                    if (next.equals("data")) {
                        c2 = ' ';
                        break;
                    }
                    break;
                case 3317767:
                    if (next.equals(TtmlNode.LEFT)) {
                        c2 = '!';
                        break;
                    }
                    break;
                case 3327652:
                    if (next.equals("loop")) {
                        c2 = '\"';
                        break;
                    }
                    break;
                case 90130308:
                    if (next.equals("paddingTop")) {
                        c2 = '#';
                        break;
                    }
                    break;
                case 92903173:
                    if (next.equals("align")) {
                        c2 = Typography.dollar;
                        break;
                    }
                    break;
                case 94842723:
                    if (next.equals("color")) {
                        c2 = '%';
                        break;
                    }
                    break;
                case 108511772:
                    if (next.equals(TtmlNode.RIGHT)) {
                        c2 = Typography.amp;
                        break;
                    }
                    break;
                case 113126854:
                    if (next.equals("width")) {
                        c2 = '\'';
                        break;
                    }
                    break;
                case 164611121:
                    if (next.equals("timingEnd")) {
                        c2 = '(';
                        break;
                    }
                    break;
                case 202355100:
                    if (next.equals("paddingBottom")) {
                        c2 = ')';
                        break;
                    }
                    break;
                case 247204452:
                    if (next.equals("allowTextFlow")) {
                        c2 = '*';
                        break;
                    }
                    break;
                case 365601008:
                    if (next.equals(TtmlNode.ATTR_TTS_FONT_SIZE)) {
                        c2 = SignatureVisitor.EXTENDS;
                        break;
                    }
                    break;
                case 428975654:
                    if (next.equals("justifyVertical")) {
                        c2 = AbstractJsonLexerKt.COMMA;
                        break;
                    }
                    break;
                case 439444041:
                    if (next.equals("interactVisibleTime")) {
                        c2 = SignatureVisitor.SUPER;
                        break;
                    }
                    break;
                case 713848971:
                    if (next.equals("paddingRight")) {
                        c2 = '.';
                        break;
                    }
                    break;
                case 722830999:
                    if (next.equals("borderColor")) {
                        c2 = '/';
                        break;
                    }
                    break;
                case 737768677:
                    if (next.equals("borderStyle")) {
                        c2 = '0';
                        break;
                    }
                    break;
                case 747804969:
                    if (next.equals(a.h.L)) {
                        c2 = '1';
                        break;
                    }
                    break;
                case 791643104:
                    if (next.equals("isDataFixed")) {
                        c2 = '2';
                        break;
                    }
                    break;
                case 975087886:
                    if (next.equals("marginRight")) {
                        c2 = '3';
                        break;
                    }
                    break;
                case 1110826708:
                    if (next.equals("justifyHorizontal")) {
                        c2 = '4';
                        break;
                    }
                    break;
                case 1122368895:
                    if (next.equals("interactPosition")) {
                        c2 = '5';
                        break;
                    }
                    break;
                case 1188229042:
                    if (next.equals("lineFeed")) {
                        c2 = '6';
                        break;
                    }
                    break;
                case 1332036739:
                    if (next.equals("interactText")) {
                        c2 = '7';
                        break;
                    }
                    break;
                case 1332055696:
                    if (next.equals("interactType")) {
                        c2 = '8';
                        break;
                    }
                    break;
                case 1349188574:
                    if (next.equals("borderRadius")) {
                        c2 = '9';
                        break;
                    }
                    break;
                case 1360828714:
                    if (next.equals("clickTigger")) {
                        c2 = AbstractJsonLexerKt.COLON;
                        break;
                    }
                    break;
                case 1490178922:
                    if (next.equals("heightMode")) {
                        c2 = ';';
                        break;
                    }
                    break;
                case 1761274325:
                    if (next.equals("textFlowType")) {
                        c2 = Typography.less;
                        break;
                    }
                    break;
                case 1824903757:
                    if (next.equals("borderSize")) {
                        c2 = '=';
                        break;
                    }
                    break;
                case 1970934485:
                    if (next.equals("marginLeft")) {
                        c2 = Typography.greater;
                        break;
                    }
                    break;
                case 2111078717:
                    if (next.equals("letterSpacing")) {
                        c2 = '?';
                        break;
                    }
                    break;
            }
            switch (c2) {
                case 0:
                    fVar.c(jSONObject.optBoolean(next, false));
                    break;
                case 1:
                    fVar.o(jSONObject.optString(next));
                    break;
                case 2:
                    fVar.g(jSONObject.optString(next));
                    break;
                case 3:
                    fVar.i(jSONObject.optInt(next));
                    break;
                case 4:
                    fVar.o(jSONObject.optBoolean(next));
                    break;
                case 5:
                    fVar.f(jSONObject.optBoolean(next));
                    break;
                case 6:
                    fVar.m(jSONObject.optString(next));
                    break;
                case 7:
                    fVar.f((float) jSONObject.optDouble(next));
                    break;
                case '\b':
                    fVar.b(jSONObject.optString(next));
                    break;
                case '\t':
                    fVar.w(jSONObject.optInt(next));
                    break;
                case '\n':
                    fVar.c(jSONObject.optString(next));
                    break;
                case 11:
                    fVar.c((float) jSONObject.optDouble(next));
                    break;
                case '\f':
                    fVar.d(jSONObject.optString(next));
                    break;
                case '\r':
                    fVar.u(jSONObject.optString(next));
                    break;
                case 14:
                    fVar.b(jSONObject.optBoolean(next));
                    break;
                case 15:
                    fVar.j(jSONObject.optInt(next));
                    break;
                case 16:
                    fVar.j(jSONObject.optBoolean(next));
                    break;
                case 17:
                    fVar.v(jSONObject.optString(next));
                    break;
                case 18:
                    fVar.q(jSONObject.optInt(next));
                    break;
                case 19:
                    fVar.y(jSONObject.optInt(next));
                    break;
                case 20:
                    fVar.i(jSONObject.optBoolean(next));
                    break;
                case 21:
                    fVar.o(jSONObject.optInt(next));
                    break;
                case 22:
                    fVar.x(jSONObject.optInt(next));
                    break;
                case 23:
                    fVar.b(jSONObject.optDouble(next));
                    break;
                case 24:
                    fVar.f(jSONObject.optDouble(next));
                    break;
                case 25:
                    fVar.s(jSONObject.optInt(next));
                    break;
                case 26:
                    fVar.h(jSONObject.optBoolean(next));
                    break;
                case 27:
                    fVar.k(jSONObject.optInt(next));
                    break;
                case 28:
                    fVar.f(jSONObject.optString(next));
                    break;
                case 29:
                    fVar.g(jSONObject.optBoolean(next));
                    break;
                case 30:
                    fVar.k(jSONObject.optString(next));
                    break;
                case 31:
                    fVar.v(jSONObject.optInt(next));
                    break;
                case ' ':
                    fVar.t(jSONObject.optString(next));
                    break;
                case '!':
                    fVar.t(jSONObject.optInt(next));
                    break;
                case '\"':
                    fVar.a(jSONObject.optBoolean(next));
                    break;
                case '#':
                    fVar.h((float) jSONObject.optDouble(next));
                    break;
                case '$':
                    fVar.s(jSONObject.optString(next));
                    break;
                case '%':
                    fVar.e(jSONObject.optString(next));
                    break;
                case '&':
                    fVar.u(jSONObject.optInt(next));
                    break;
                case '\'':
                    fVar.d((float) jSONObject.optDouble(next));
                    break;
                case '(':
                    fVar.c(jSONObject.optDouble(next));
                    break;
                case ')':
                    fVar.e((float) jSONObject.optDouble(next));
                    break;
                case '*':
                    fVar.k(jSONObject.optBoolean(next));
                    break;
                case '+':
                    fVar.i((float) jSONObject.optDouble(next));
                    break;
                case ',':
                    fVar.r(jSONObject.optString(next));
                    break;
                case '-':
                    fVar.z(jSONObject.optInt(next));
                    break;
                case '.':
                    fVar.g((float) jSONObject.optDouble(next));
                    break;
                case '/':
                    fVar.h(jSONObject.optString(next));
                    break;
                case '0':
                    fVar.i(jSONObject.optString(next));
                    break;
                case '1':
                    fVar.p(jSONObject.optInt(next));
                    break;
                case '2':
                    fVar.e(jSONObject.optBoolean(next));
                    break;
                case '3':
                    fVar.m(jSONObject.optInt(next));
                    break;
                case '4':
                    fVar.q(jSONObject.optString(next));
                    break;
                case '5':
                    JSONObject optJSONObject = jSONObject.optJSONObject(next);
                    if (optJSONObject == null) {
                        break;
                    } else {
                        fVar.g(optJSONObject.optInt("translateY", 0));
                        fVar.h(optJSONObject.optInt("translateX", 0));
                        fVar.d(optJSONObject.optDouble("scaleX", 0.0d));
                        fVar.e(optJSONObject.optDouble("scaleY", 0.0d));
                        break;
                    }
                case '6':
                    fVar.d(jSONObject.optBoolean(next));
                    break;
                case '7':
                    fVar.l(jSONObject.optString(next));
                    break;
                case '8':
                    fVar.n(jSONObject.optString(next));
                    break;
                case '9':
                    fVar.a((float) jSONObject.optDouble(next));
                    break;
                case ':':
                    fVar.p(jSONObject.optString(next));
                    break;
                case ';':
                    fVar.j(jSONObject.optString(next));
                    break;
                case '<':
                    fVar.r(jSONObject.optInt(next));
                    break;
                case '=':
                    fVar.b((float) jSONObject.optDouble(next));
                    break;
                case '>':
                    fVar.l(jSONObject.optInt(next));
                    break;
                case '?':
                    fVar.n(jSONObject.optInt(next));
                    break;
            }
        }
    }
}
