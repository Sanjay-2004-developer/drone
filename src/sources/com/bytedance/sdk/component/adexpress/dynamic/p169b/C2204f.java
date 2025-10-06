package com.bytedance.sdk.component.adexpress.dynamic.p169b;

import com.cooingdv.rcufo.tools.IConstants;
import com.ironsource.sdk.constants.C7198a;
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
/* renamed from: com.bytedance.sdk.component.adexpress.dynamic.b.f */
/* loaded from: classes2.dex */
public class C2204f {

    /* renamed from: A */
    private int f7221A;

    /* renamed from: B */
    private double f7222B;

    /* renamed from: C */
    private double f7223C;

    /* renamed from: D */
    private String f7224D;

    /* renamed from: E */
    private String f7225E;

    /* renamed from: F */
    private String f7226F;

    /* renamed from: G */
    private String f7227G;

    /* renamed from: H */
    private String f7228H;

    /* renamed from: I */
    private boolean f7229I;

    /* renamed from: J */
    private int f7230J;

    /* renamed from: K */
    private int f7231K;

    /* renamed from: L */
    private int f7232L;

    /* renamed from: M */
    private int f7233M;

    /* renamed from: N */
    private int f7234N;

    /* renamed from: O */
    private double f7235O;

    /* renamed from: P */
    private int f7236P;

    /* renamed from: Q */
    private boolean f7237Q;

    /* renamed from: R */
    private int f7238R;

    /* renamed from: S */
    private boolean f7239S;

    /* renamed from: T */
    private int f7240T;

    /* renamed from: U */
    private String f7241U;

    /* renamed from: V */
    private boolean f7242V;

    /* renamed from: W */
    private boolean f7243W;

    /* renamed from: X */
    private boolean f7244X;

    /* renamed from: Y */
    private boolean f7245Y;

    /* renamed from: Z */
    private String f7246Z;

    /* renamed from: a */
    private float f7247a;

    /* renamed from: aA */
    private JSONObject f7248aA;

    /* renamed from: aB */
    private int f7249aB;

    /* renamed from: aC */
    private String f7250aC;

    /* renamed from: aD */
    private boolean f7251aD;

    /* renamed from: aE */
    private JSONObject f7252aE;

    /* renamed from: aF */
    private int f7253aF;

    /* renamed from: aG */
    private int f7254aG;

    /* renamed from: aH */
    private int f7255aH;

    /* renamed from: aI */
    private int f7256aI;

    /* renamed from: aJ */
    private int f7257aJ;

    /* renamed from: aK */
    private String f7258aK;

    /* renamed from: aL */
    private String f7259aL;

    /* renamed from: aa */
    private int f7260aa;

    /* renamed from: ab */
    private boolean f7261ab;

    /* renamed from: ac */
    private int f7262ac;

    /* renamed from: ad */
    private int f7263ad;

    /* renamed from: ae */
    private int f7264ae;

    /* renamed from: af */
    private int f7265af;

    /* renamed from: ag */
    private int f7266ag;

    /* renamed from: ah */
    private int f7267ah;

    /* renamed from: ai */
    private String f7268ai;

    /* renamed from: aj */
    private String f7269aj;

    /* renamed from: ak */
    private boolean f7270ak;

    /* renamed from: al */
    private int f7271al;

    /* renamed from: am */
    private int f7272am;

    /* renamed from: an */
    private int f7273an;

    /* renamed from: ao */
    private List<C2199a> f7274ao;

    /* renamed from: ap */
    private int f7275ap;

    /* renamed from: aq */
    private int f7276aq;

    /* renamed from: ar */
    private int f7277ar;

    /* renamed from: as */
    private int f7278as;

    /* renamed from: at */
    private boolean f7279at;

    /* renamed from: au */
    private boolean f7280au;

    /* renamed from: av */
    private boolean f7281av;

    /* renamed from: aw */
    private int f7282aw;

    /* renamed from: ax */
    private boolean f7283ax;

    /* renamed from: ay */
    private double f7284ay;

    /* renamed from: az */
    private JSONObject f7285az;

    /* renamed from: b */
    private float f7286b;

    /* renamed from: c */
    private float f7287c;

    /* renamed from: d */
    private float f7288d;

    /* renamed from: e */
    private boolean f7289e;

    /* renamed from: f */
    private float f7290f;

    /* renamed from: g */
    private float f7291g;

    /* renamed from: h */
    private float f7292h;

    /* renamed from: i */
    private float f7293i;

    /* renamed from: j */
    private float f7294j;

    /* renamed from: k */
    private double f7295k;

    /* renamed from: l */
    private double f7296l;

    /* renamed from: m */
    private String f7297m;

    /* renamed from: n */
    private String f7298n;

    /* renamed from: o */
    private String f7299o;

    /* renamed from: p */
    private String f7300p;

    /* renamed from: q */
    private String f7301q;

    /* renamed from: r */
    private String f7302r;

    /* renamed from: s */
    private String f7303s;

    /* renamed from: t */
    private String f7304t;

    /* renamed from: u */
    private String f7305u;

    /* renamed from: v */
    private String f7306v;

    /* renamed from: w */
    private String f7307w;

    /* renamed from: x */
    private String f7308x;

    /* renamed from: y */
    private boolean f7309y;

    /* renamed from: z */
    private int f7310z;

    /* renamed from: a */
    public static C2204f m11703a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        C2204f c2204f = new C2204f();
        c2204f.m11781b(jSONObject.optString("adType", "embeded"));
        c2204f.m11847o(jSONObject.optString("clickArea", "creative"));
        c2204f.m11851p(jSONObject.optString("clickTigger", CampaignEx.JSON_NATIVE_VIDEO_CLICK));
        c2204f.m11788c(jSONObject.optString(TtmlNode.ATTR_TTS_FONT_FAMILY, "PingFangSC"));
        c2204f.m11795d(jSONObject.optString(TtmlNode.ATTR_TTS_TEXT_ALIGN, TtmlNode.LEFT));
        c2204f.m11802e(jSONObject.optString("color", "#999999"));
        c2204f.m11808f(jSONObject.optString("bgColor", C7198a.h.f17577T));
        c2204f.m11813g(jSONObject.optString("bgImgUrl", ""));
        c2204f.m11818h(jSONObject.optString("borderColor", "#000000"));
        c2204f.m11823i(jSONObject.optString("borderStyle", "solid"));
        c2204f.m11827j(jSONObject.optString("heightMode", DebugKt.DEBUG_PROPERTY_VALUE_AUTO));
        c2204f.m11831k(jSONObject.optString("widthMode", "fixed"));
        c2204f.m11835l(jSONObject.optString("interactText", ""));
        c2204f.m11790c(jSONObject.optBoolean("isShowBgControl", false));
        c2204f.m11838m(jSONObject.optString("interactBgColor", ""));
        JSONObject optJSONObject = jSONObject.optJSONObject("interactPosition");
        if (optJSONObject != null) {
            c2204f.m11812g(optJSONObject.optInt("translateY", 0));
            c2204f.m11817h(optJSONObject.optInt("translateX", 0));
            c2204f.m11792d(optJSONObject.optDouble("scaleX", 0.0d));
            c2204f.m11799e(optJSONObject.optDouble("scaleY", 0.0d));
        }
        c2204f.m11843n(jSONObject.optString("interactType", ""));
        c2204f.m11801e(jSONObject.optInt("interactSlideDirection", -1));
        c2204f.m11854q(jSONObject.optString("justifyHorizontal", "space-around"));
        c2204f.m11857r(jSONObject.optString("justifyVertical", "flex-start"));
        c2204f.m11778b(jSONObject.optDouble("timingStart"));
        c2204f.m11785c(jSONObject.optDouble("timingEnd"));
        c2204f.m11793d((float) jSONObject.optDouble("width", 0.0d));
        c2204f.m11786c((float) jSONObject.optDouble("height", 0.0d));
        c2204f.m11737a((float) jSONObject.optDouble("borderRadius", 0.0d));
        c2204f.m11779b((float) jSONObject.optDouble("borderSize", 0.0d));
        c2204f.m11783b(jSONObject.optBoolean("interactValidate", false));
        c2204f.m11821i((float) jSONObject.optDouble(TtmlNode.ATTR_TTS_FONT_SIZE, 0.0d));
        c2204f.m11800e((float) jSONObject.optDouble("paddingBottom", 0.0d));
        c2204f.m11806f((float) jSONObject.optDouble("paddingLeft", 0.0d));
        c2204f.m11811g((float) jSONObject.optDouble("paddingRight", 0.0d));
        c2204f.m11816h((float) jSONObject.optDouble("paddingTop", 0.0d));
        c2204f.m11797d(jSONObject.optBoolean("lineFeed", false));
        c2204f.m11822i(jSONObject.optInt("lineCount", 0));
        c2204f.m11805f(jSONObject.optDouble("lineHeight", 1.2d));
        c2204f.m11842n(jSONObject.optInt("letterSpacing", 0));
        c2204f.m11803e(jSONObject.optBoolean("isDataFixed", false));
        c2204f.m11846o(jSONObject.optInt(TtmlNode.ATTR_TTS_FONT_WEIGHT));
        c2204f.m11809f(jSONObject.optBoolean("lineLimit"));
        c2204f.m11850p(jSONObject.optInt(C7198a.h.f17569L));
        c2204f.m11860s(jSONObject.optString("align"));
        c2204f.m11814g(jSONObject.optBoolean("useLeft"));
        c2204f.m11819h(jSONObject.optBoolean("useRight"));
        c2204f.m11824i(jSONObject.optBoolean("useTop"));
        c2204f.m11828j(jSONObject.optBoolean("useBottom"));
        c2204f.m11863t(jSONObject.optString("data"));
        c2204f.m11834l(jSONObject.optInt("marginLeft"));
        c2204f.m11837m(jSONObject.optInt("marginRight"));
        c2204f.m11826j(jSONObject.optInt("marginTop"));
        c2204f.m11830k(jSONObject.optInt("marginBottom"));
        c2204f.m11853q(jSONObject.optInt("tagMaxCount"));
        c2204f.m11832k(jSONObject.optBoolean("allowTextFlow"));
        c2204f.m11856r(jSONObject.optInt("textFlowType"));
        c2204f.m11859s(jSONObject.optInt("textFlowDuration"));
        c2204f.m11862t(jSONObject.optInt(TtmlNode.LEFT));
        c2204f.m11865u(jSONObject.optInt(TtmlNode.RIGHT));
        c2204f.m11868v(jSONObject.optInt("top"));
        c2204f.m11871w(jSONObject.optInt("bottom"));
        c2204f.m11866u(jSONObject.optString("alignItems", "flex-start"));
        c2204f.m11869v(jSONObject.optString("direction", ""));
        c2204f.m11741a(jSONObject.optBoolean("loop", false));
        c2204f.m11874x(jSONObject.optInt("zIndex"));
        c2204f.m11878z(jSONObject.optInt("interactVisibleTime"));
        c2204f.m11876y(jSONObject.optInt("interactHiddenTime"));
        c2204f.m11739a(jSONObject.optString("bgGradient"));
        c2204f.m11706A(jSONObject.optInt("areaType"));
        c2204f.m11708B(jSONObject.optInt("interactSlideThreshold", 0));
        c2204f.m11714E(jSONObject.optInt("interactBottomDistance", 0));
        c2204f.m11848o(jSONObject.optBoolean("openPlayableLandingPage", false));
        c2204f.m11782b(jSONObject.optJSONObject("video"));
        c2204f.m11789c(jSONObject.optJSONObject(IConstants.IMAGE));
        c2204f.m11710C(jSONObject.optInt("borderShadowExtent"));
        c2204f.m11836l(jSONObject.optBoolean("bgGauseBlur"));
        c2204f.m11711D(jSONObject.optInt("bgGauseBlurRadius"));
        c2204f.m11839m(jSONObject.optBoolean("showTimeProgress", false));
        c2204f.m11844n(jSONObject.optBoolean("showPlayButton", false));
        c2204f.m11736a(jSONObject.optDouble("bgColorCg", 0.0d));
        c2204f.m11807f(jSONObject.optInt("bgMaterialCenterCalcColor", 0));
        c2204f.m11780b(jSONObject.optInt("borderTopLeftRadius", 0));
        c2204f.m11738a(jSONObject.optInt("borderTopRightRadius", 0));
        c2204f.m11794d(jSONObject.optInt("borderBottomLeftRadius", 0));
        c2204f.m11787c(jSONObject.optInt("borderBottomRightRadius", 0));
        c2204f.m11796d(jSONObject.optJSONObject("interactI18n"));
        c2204f.m11872w(jSONObject.optString("imageObjectFit"));
        try {
            JSONArray optJSONArray = jSONObject.optJSONArray("animations");
            if (optJSONArray != null) {
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                    JSONObject jSONObject2 = optJSONArray.getJSONObject(i2);
                    C2199a c2199a = new C2199a();
                    c2199a.m11664d(jSONObject2.optString("animationType"));
                    c2199a.m11649a(jSONObject2.optDouble("animationDuration"));
                    c2199a.m11654b(jSONObject2.optDouble("animationScaleX"));
                    c2199a.m11658c(jSONObject2.optDouble("animationScaleY"));
                    c2199a.m11668e(jSONObject2.optString("animationTimeFunction"));
                    c2199a.m11662d(jSONObject2.optDouble("animationDelay"));
                    c2199a.m11670f(jSONObject2.optInt("animationIterationCount"));
                    c2199a.m11671f(jSONObject2.optString("animationDirection"));
                    c2199a.m11666e(jSONObject2.optDouble("animationInterval"));
                    c2199a.m11650a(jSONObject2.optInt("animationBorderWidth"));
                    c2199a.m11651a(jSONObject2.optLong(C7198a.h.f17580W));
                    c2199a.m11655b(jSONObject2.optInt("animationEffectWidth"));
                    c2199a.m11659c(jSONObject2.optInt("animationSwing", 1));
                    c2199a.m11663d(jSONObject2.optInt("animationTranslateX"));
                    c2199a.m11667e(jSONObject2.optInt("animationTranslateY"));
                    c2199a.m11660c(jSONObject2.optString("animationRippleBackgroundColor"));
                    c2199a.m11656b(jSONObject2.optString("animationScaleDirection"));
                    c2199a.m11673g(jSONObject2.optInt("animationFadeStart"));
                    c2199a.m11675h(jSONObject2.optInt("animationFadeEnd"));
                    c2199a.m11652a(jSONObject2.optString("animationRubInDirection"));
                    if (c2204f.m11858s() > 0.0d) {
                        c2199a.m11662d(c2199a.m11681n() + c2204f.m11858s());
                    }
                    arrayList.add(c2199a);
                }
                c2204f.m11740a(arrayList);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return c2204f;
    }

    /* renamed from: a */
    public boolean m11742a() {
        return this.f7270ak;
    }

    /* renamed from: a */
    public void m11741a(boolean z) {
        this.f7270ak = z;
    }

    /* renamed from: b */
    public int m11777b() {
        return this.f7254aG;
    }

    /* renamed from: a */
    public void m11738a(int i2) {
        this.f7254aG = i2;
    }

    /* renamed from: c */
    public int m11784c() {
        return this.f7255aH;
    }

    /* renamed from: b */
    public void m11780b(int i2) {
        this.f7255aH = i2;
    }

    /* renamed from: d */
    public int m11791d() {
        return this.f7256aI;
    }

    /* renamed from: c */
    public void m11787c(int i2) {
        this.f7256aI = i2;
    }

    /* renamed from: e */
    public int m11798e() {
        return this.f7257aJ;
    }

    /* renamed from: d */
    public void m11794d(int i2) {
        this.f7257aJ = i2;
    }

    /* renamed from: f */
    public JSONObject m11804f() {
        return this.f7252aE;
    }

    /* renamed from: g */
    public int m11810g() {
        return this.f7249aB;
    }

    /* renamed from: e */
    public void m11801e(int i2) {
        this.f7249aB = i2;
    }

    /* renamed from: h */
    public double m11815h() {
        return this.f7284ay;
    }

    /* renamed from: a */
    public void m11736a(double d2) {
        this.f7284ay = d2;
    }

    /* renamed from: i */
    public int m11820i() {
        return this.f7253aF;
    }

    /* renamed from: f */
    public void m11807f(int i2) {
        this.f7253aF = i2;
    }

    /* renamed from: j */
    public String m11825j() {
        return this.f7259aL;
    }

    /* renamed from: a */
    public void m11739a(String str) {
        this.f7259aL = str;
    }

    /* renamed from: k */
    public float m11829k() {
        return this.f7247a;
    }

    /* renamed from: a */
    public void m11737a(float f2) {
        this.f7247a = f2;
    }

    /* renamed from: l */
    public float m11833l() {
        return this.f7286b;
    }

    /* renamed from: b */
    public void m11779b(float f2) {
        this.f7286b = f2;
    }

    /* renamed from: c */
    public void m11786c(float f2) {
        this.f7287c = f2;
    }

    /* renamed from: d */
    public void m11793d(float f2) {
        this.f7288d = f2;
    }

    /* renamed from: m */
    public boolean m11840m() {
        return this.f7289e;
    }

    /* renamed from: b */
    public void m11783b(boolean z) {
        this.f7289e = z;
    }

    /* renamed from: n */
    public float m11841n() {
        return this.f7290f;
    }

    /* renamed from: e */
    public void m11800e(float f2) {
        this.f7290f = f2;
    }

    /* renamed from: o */
    public float m11845o() {
        return this.f7291g;
    }

    /* renamed from: f */
    public void m11806f(float f2) {
        this.f7291g = f2;
    }

    /* renamed from: p */
    public float m11849p() {
        return this.f7292h;
    }

    /* renamed from: g */
    public void m11811g(float f2) {
        this.f7292h = f2;
    }

    /* renamed from: q */
    public float m11852q() {
        return this.f7293i;
    }

    /* renamed from: h */
    public void m11816h(float f2) {
        this.f7293i = f2;
    }

    /* renamed from: r */
    public float m11855r() {
        return this.f7294j;
    }

    /* renamed from: i */
    public void m11821i(float f2) {
        this.f7294j = f2;
    }

    /* renamed from: s */
    public double m11858s() {
        return this.f7295k;
    }

    /* renamed from: b */
    public void m11778b(double d2) {
        this.f7295k = d2;
    }

    /* renamed from: t */
    public double m11861t() {
        return this.f7296l;
    }

    /* renamed from: c */
    public void m11785c(double d2) {
        this.f7296l = d2;
    }

    /* renamed from: b */
    public void m11781b(String str) {
        this.f7297m = str;
    }

    /* renamed from: c */
    public void m11788c(String str) {
        this.f7298n = str;
    }

    /* renamed from: u */
    public String m11864u() {
        return this.f7299o;
    }

    /* renamed from: d */
    public void m11795d(String str) {
        this.f7299o = str;
    }

    /* renamed from: v */
    public String m11867v() {
        return this.f7300p;
    }

    /* renamed from: e */
    public void m11802e(String str) {
        this.f7300p = str;
    }

    /* renamed from: w */
    public String m11870w() {
        return this.f7301q;
    }

    /* renamed from: f */
    public void m11808f(String str) {
        this.f7301q = str;
    }

    /* renamed from: g */
    public void m11813g(String str) {
        this.f7302r = str;
    }

    /* renamed from: x */
    public String m11873x() {
        return this.f7302r;
    }

    /* renamed from: y */
    public String m11875y() {
        return this.f7303s;
    }

    /* renamed from: h */
    public void m11818h(String str) {
        this.f7303s = str;
    }

    /* renamed from: i */
    public void m11823i(String str) {
        this.f7304t = str;
    }

    /* renamed from: z */
    public String m11877z() {
        return this.f7305u;
    }

    /* renamed from: j */
    public void m11827j(String str) {
        this.f7305u = str;
    }

    /* renamed from: A */
    public String m11705A() {
        return this.f7306v;
    }

    /* renamed from: k */
    public void m11831k(String str) {
        this.f7306v = str;
    }

    /* renamed from: B */
    public String m11707B() {
        return this.f7307w;
    }

    /* renamed from: l */
    public void m11835l(String str) {
        this.f7307w = str;
    }

    /* renamed from: C */
    public String m11709C() {
        return this.f7308x;
    }

    /* renamed from: m */
    public void m11838m(String str) {
        this.f7308x = str;
    }

    /* renamed from: D */
    public boolean m11712D() {
        return this.f7309y;
    }

    /* renamed from: c */
    public void m11790c(boolean z) {
        this.f7309y = z;
    }

    /* renamed from: E */
    public int m11713E() {
        return this.f7310z;
    }

    /* renamed from: g */
    public void m11812g(int i2) {
        this.f7310z = i2;
    }

    /* renamed from: F */
    public int m11715F() {
        return this.f7221A;
    }

    /* renamed from: h */
    public void m11817h(int i2) {
        this.f7221A = i2;
    }

    /* renamed from: G */
    public double m11716G() {
        return this.f7222B;
    }

    /* renamed from: d */
    public void m11792d(double d2) {
        this.f7222B = d2;
    }

    /* renamed from: H */
    public double m11717H() {
        return this.f7223C;
    }

    /* renamed from: e */
    public void m11799e(double d2) {
        this.f7223C = d2;
    }

    /* renamed from: I */
    public String m11718I() {
        return this.f7224D;
    }

    /* renamed from: n */
    public void m11843n(String str) {
        this.f7224D = str;
    }

    /* renamed from: J */
    public String m11719J() {
        return this.f7225E;
    }

    /* renamed from: o */
    public void m11847o(String str) {
        this.f7225E = str;
    }

    /* renamed from: K */
    public String m11720K() {
        return this.f7226F;
    }

    /* renamed from: p */
    public void m11851p(String str) {
        this.f7226F = str;
    }

    /* renamed from: L */
    public String m11721L() {
        return this.f7227G;
    }

    /* renamed from: q */
    public void m11854q(String str) {
        this.f7227G = str;
    }

    /* renamed from: M */
    public String m11722M() {
        return this.f7228H;
    }

    /* renamed from: r */
    public void m11857r(String str) {
        this.f7228H = str;
    }

    /* renamed from: N */
    public boolean m11723N() {
        return this.f7229I;
    }

    /* renamed from: d */
    public void m11797d(boolean z) {
        this.f7229I = z;
    }

    /* renamed from: i */
    public void m11822i(int i2) {
        this.f7230J = i2;
    }

    /* renamed from: O */
    public int m11724O() {
        return this.f7230J;
    }

    /* renamed from: P */
    public int m11725P() {
        return this.f7231K;
    }

    /* renamed from: j */
    public void m11826j(int i2) {
        this.f7231K = i2;
    }

    /* renamed from: Q */
    public int m11726Q() {
        return this.f7232L;
    }

    /* renamed from: k */
    public void m11830k(int i2) {
        this.f7232L = i2;
    }

    /* renamed from: R */
    public int m11727R() {
        return this.f7233M;
    }

    /* renamed from: l */
    public void m11834l(int i2) {
        this.f7233M = i2;
    }

    /* renamed from: S */
    public int m11728S() {
        return this.f7234N;
    }

    /* renamed from: m */
    public void m11837m(int i2) {
        this.f7234N = i2;
    }

    /* renamed from: T */
    public double m11729T() {
        return this.f7235O;
    }

    /* renamed from: f */
    public void m11805f(double d2) {
        this.f7235O = d2;
    }

    /* renamed from: U */
    public int m11730U() {
        return this.f7236P;
    }

    /* renamed from: n */
    public void m11842n(int i2) {
        this.f7236P = i2;
    }

    /* renamed from: V */
    public boolean m11731V() {
        return this.f7237Q;
    }

    /* renamed from: e */
    public void m11803e(boolean z) {
        this.f7237Q = z;
    }

    /* renamed from: W */
    public int m11732W() {
        return this.f7238R;
    }

    /* renamed from: o */
    public void m11846o(int i2) {
        this.f7238R = i2;
    }

    /* renamed from: X */
    public boolean m11733X() {
        return this.f7239S;
    }

    /* renamed from: f */
    public void m11809f(boolean z) {
        this.f7239S = z;
    }

    /* renamed from: Y */
    public int m11734Y() {
        return this.f7240T;
    }

    /* renamed from: p */
    public void m11850p(int i2) {
        this.f7240T = i2;
    }

    /* renamed from: Z */
    public String m11735Z() {
        return this.f7241U;
    }

    /* renamed from: s */
    public void m11860s(String str) {
        this.f7241U = str;
    }

    /* renamed from: aa */
    public boolean m11751aa() {
        return this.f7242V;
    }

    /* renamed from: g */
    public void m11814g(boolean z) {
        this.f7242V = z;
    }

    /* renamed from: ab */
    public boolean m11752ab() {
        return this.f7243W;
    }

    /* renamed from: h */
    public void m11819h(boolean z) {
        this.f7243W = z;
    }

    /* renamed from: ac */
    public boolean m11753ac() {
        return this.f7244X;
    }

    /* renamed from: i */
    public void m11824i(boolean z) {
        this.f7244X = z;
    }

    /* renamed from: ad */
    public boolean m11754ad() {
        return this.f7245Y;
    }

    /* renamed from: j */
    public void m11828j(boolean z) {
        this.f7245Y = z;
    }

    /* renamed from: ae */
    public String m11755ae() {
        return this.f7246Z;
    }

    /* renamed from: t */
    public void m11863t(String str) {
        this.f7246Z = str;
    }

    /* renamed from: af */
    public int m11756af() {
        return this.f7260aa;
    }

    /* renamed from: q */
    public void m11853q(int i2) {
        this.f7260aa = i2;
    }

    /* renamed from: ag */
    public boolean m11757ag() {
        return this.f7261ab;
    }

    /* renamed from: k */
    public void m11832k(boolean z) {
        this.f7261ab = z;
    }

    /* renamed from: ah */
    public int m11758ah() {
        return this.f7262ac;
    }

    /* renamed from: r */
    public void m11856r(int i2) {
        this.f7262ac = i2;
    }

    /* renamed from: ai */
    public int m11759ai() {
        return this.f7263ad;
    }

    /* renamed from: s */
    public void m11859s(int i2) {
        this.f7263ad = i2;
    }

    /* renamed from: aj */
    public int m11760aj() {
        return this.f7264ae;
    }

    /* renamed from: t */
    public void m11862t(int i2) {
        this.f7264ae = i2;
    }

    /* renamed from: ak */
    public int m11761ak() {
        return this.f7265af;
    }

    /* renamed from: u */
    public void m11865u(int i2) {
        this.f7265af = i2;
    }

    /* renamed from: al */
    public int m11762al() {
        return this.f7266ag;
    }

    /* renamed from: v */
    public void m11868v(int i2) {
        this.f7266ag = i2;
    }

    /* renamed from: am */
    public int m11763am() {
        return this.f7267ah;
    }

    /* renamed from: w */
    public void m11871w(int i2) {
        this.f7267ah = i2;
    }

    /* renamed from: an */
    public String m11764an() {
        return this.f7268ai;
    }

    /* renamed from: u */
    public void m11866u(String str) {
        this.f7268ai = str;
    }

    /* renamed from: ao */
    public String m11765ao() {
        return this.f7269aj;
    }

    /* renamed from: v */
    public void m11869v(String str) {
        this.f7269aj = str;
    }

    /* renamed from: ap */
    public int m11766ap() {
        return this.f7271al;
    }

    /* renamed from: x */
    public void m11874x(int i2) {
        this.f7271al = i2;
    }

    /* renamed from: aq */
    public int m11767aq() {
        return this.f7272am;
    }

    /* renamed from: y */
    public void m11876y(int i2) {
        this.f7272am = i2;
    }

    /* renamed from: ar */
    public int m11768ar() {
        return this.f7273an;
    }

    /* renamed from: z */
    public void m11878z(int i2) {
        this.f7273an = i2;
    }

    /* renamed from: as */
    public boolean m11769as() {
        return this.f7251aD;
    }

    /* renamed from: w */
    public void m11872w(String str) {
        this.f7258aK = str;
    }

    /* renamed from: at */
    public String m11770at() {
        return this.f7258aK;
    }

    /* renamed from: au */
    public List<C2199a> m11771au() {
        return this.f7274ao;
    }

    /* renamed from: av */
    public int m11772av() {
        List<C2199a> list = this.f7274ao;
        if (list == null) {
            return 0;
        }
        for (C2199a c2199a : list) {
            if ("translate".equals(c2199a.m11676i()) && c2199a.m11672g() < 0) {
                return -c2199a.m11672g();
            }
        }
        return 0;
    }

    /* renamed from: a */
    public void m11740a(List<C2199a> list) {
        this.f7274ao = list;
    }

    /* renamed from: aw */
    public int m11773aw() {
        return this.f7275ap;
    }

    /* renamed from: A */
    public void m11706A(int i2) {
        this.f7275ap = i2;
    }

    /* renamed from: ax */
    public int m11774ax() {
        return this.f7276aq;
    }

    /* renamed from: B */
    public void m11708B(int i2) {
        this.f7276aq = i2;
    }

    /* renamed from: ay */
    public int m11775ay() {
        return this.f7277ar;
    }

    /* renamed from: C */
    public void m11710C(int i2) {
        this.f7277ar = i2;
    }

    /* renamed from: az */
    public boolean m11776az() {
        return this.f7279at;
    }

    /* renamed from: l */
    public void m11836l(boolean z) {
        this.f7279at = z;
    }

    /* renamed from: aA */
    public int m11743aA() {
        return this.f7278as;
    }

    /* renamed from: D */
    public void m11711D(int i2) {
        this.f7278as = i2;
    }

    /* renamed from: aB */
    public boolean m11744aB() {
        return this.f7280au;
    }

    /* renamed from: m */
    public void m11839m(boolean z) {
        this.f7280au = z;
    }

    /* renamed from: aC */
    public boolean m11745aC() {
        return this.f7281av;
    }

    /* renamed from: n */
    public void m11844n(boolean z) {
        this.f7281av = z;
    }

    /* renamed from: aD */
    public int m11746aD() {
        return this.f7282aw;
    }

    /* renamed from: E */
    public void m11714E(int i2) {
        this.f7282aw = i2;
    }

    /* renamed from: aE */
    public String m11747aE() {
        return this.f7250aC;
    }

    /* renamed from: aF */
    public boolean m11748aF() {
        return this.f7283ax;
    }

    /* renamed from: o */
    public void m11848o(boolean z) {
        this.f7283ax = z;
    }

    /* renamed from: b */
    public void m11782b(JSONObject jSONObject) {
        this.f7285az = jSONObject;
    }

    /* renamed from: c */
    public void m11789c(JSONObject jSONObject) {
        this.f7248aA = jSONObject;
    }

    /* renamed from: d */
    public void m11796d(JSONObject jSONObject) {
        this.f7252aE = jSONObject;
    }

    /* renamed from: aG */
    public void m11749aG() {
        m11704a(this, this.f7285az);
    }

    /* renamed from: aH */
    public void m11750aH() {
        m11704a(this, this.f7248aA);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* renamed from: a */
    private void m11704a(C2204f c2204f, JSONObject jSONObject) {
        if (c2204f == null || jSONObject == null) {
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
                    if (next.equals(C7198a.h.f17569L)) {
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
                    c2204f.m11790c(jSONObject.optBoolean(next, false));
                    break;
                case 1:
                    c2204f.m11847o(jSONObject.optString(next));
                    break;
                case 2:
                    c2204f.m11813g(jSONObject.optString(next));
                    break;
                case 3:
                    c2204f.m11822i(jSONObject.optInt(next));
                    break;
                case 4:
                    c2204f.m11848o(jSONObject.optBoolean(next));
                    break;
                case 5:
                    c2204f.m11809f(jSONObject.optBoolean(next));
                    break;
                case 6:
                    c2204f.m11838m(jSONObject.optString(next));
                    break;
                case 7:
                    c2204f.m11806f((float) jSONObject.optDouble(next));
                    break;
                case '\b':
                    c2204f.m11781b(jSONObject.optString(next));
                    break;
                case '\t':
                    c2204f.m11871w(jSONObject.optInt(next));
                    break;
                case '\n':
                    c2204f.m11788c(jSONObject.optString(next));
                    break;
                case 11:
                    c2204f.m11786c((float) jSONObject.optDouble(next));
                    break;
                case '\f':
                    c2204f.m11795d(jSONObject.optString(next));
                    break;
                case '\r':
                    c2204f.m11866u(jSONObject.optString(next));
                    break;
                case 14:
                    c2204f.m11783b(jSONObject.optBoolean(next));
                    break;
                case 15:
                    c2204f.m11826j(jSONObject.optInt(next));
                    break;
                case 16:
                    c2204f.m11828j(jSONObject.optBoolean(next));
                    break;
                case 17:
                    c2204f.m11869v(jSONObject.optString(next));
                    break;
                case 18:
                    c2204f.m11853q(jSONObject.optInt(next));
                    break;
                case 19:
                    c2204f.m11876y(jSONObject.optInt(next));
                    break;
                case 20:
                    c2204f.m11824i(jSONObject.optBoolean(next));
                    break;
                case 21:
                    c2204f.m11846o(jSONObject.optInt(next));
                    break;
                case 22:
                    c2204f.m11874x(jSONObject.optInt(next));
                    break;
                case 23:
                    c2204f.m11778b(jSONObject.optDouble(next));
                    break;
                case 24:
                    c2204f.m11805f(jSONObject.optDouble(next));
                    break;
                case 25:
                    c2204f.m11859s(jSONObject.optInt(next));
                    break;
                case 26:
                    c2204f.m11819h(jSONObject.optBoolean(next));
                    break;
                case 27:
                    c2204f.m11830k(jSONObject.optInt(next));
                    break;
                case 28:
                    c2204f.m11808f(jSONObject.optString(next));
                    break;
                case 29:
                    c2204f.m11814g(jSONObject.optBoolean(next));
                    break;
                case 30:
                    c2204f.m11831k(jSONObject.optString(next));
                    break;
                case 31:
                    c2204f.m11868v(jSONObject.optInt(next));
                    break;
                case ' ':
                    c2204f.m11863t(jSONObject.optString(next));
                    break;
                case '!':
                    c2204f.m11862t(jSONObject.optInt(next));
                    break;
                case '\"':
                    c2204f.m11741a(jSONObject.optBoolean(next));
                    break;
                case '#':
                    c2204f.m11816h((float) jSONObject.optDouble(next));
                    break;
                case '$':
                    c2204f.m11860s(jSONObject.optString(next));
                    break;
                case '%':
                    c2204f.m11802e(jSONObject.optString(next));
                    break;
                case '&':
                    c2204f.m11865u(jSONObject.optInt(next));
                    break;
                case '\'':
                    c2204f.m11793d((float) jSONObject.optDouble(next));
                    break;
                case '(':
                    c2204f.m11785c(jSONObject.optDouble(next));
                    break;
                case ')':
                    c2204f.m11800e((float) jSONObject.optDouble(next));
                    break;
                case '*':
                    c2204f.m11832k(jSONObject.optBoolean(next));
                    break;
                case '+':
                    c2204f.m11821i((float) jSONObject.optDouble(next));
                    break;
                case ',':
                    c2204f.m11857r(jSONObject.optString(next));
                    break;
                case '-':
                    c2204f.m11878z(jSONObject.optInt(next));
                    break;
                case '.':
                    c2204f.m11811g((float) jSONObject.optDouble(next));
                    break;
                case '/':
                    c2204f.m11818h(jSONObject.optString(next));
                    break;
                case '0':
                    c2204f.m11823i(jSONObject.optString(next));
                    break;
                case '1':
                    c2204f.m11850p(jSONObject.optInt(next));
                    break;
                case '2':
                    c2204f.m11803e(jSONObject.optBoolean(next));
                    break;
                case '3':
                    c2204f.m11837m(jSONObject.optInt(next));
                    break;
                case '4':
                    c2204f.m11854q(jSONObject.optString(next));
                    break;
                case '5':
                    JSONObject optJSONObject = jSONObject.optJSONObject(next);
                    if (optJSONObject == null) {
                        break;
                    } else {
                        c2204f.m11812g(optJSONObject.optInt("translateY", 0));
                        c2204f.m11817h(optJSONObject.optInt("translateX", 0));
                        c2204f.m11792d(optJSONObject.optDouble("scaleX", 0.0d));
                        c2204f.m11799e(optJSONObject.optDouble("scaleY", 0.0d));
                        break;
                    }
                case '6':
                    c2204f.m11797d(jSONObject.optBoolean(next));
                    break;
                case '7':
                    c2204f.m11835l(jSONObject.optString(next));
                    break;
                case '8':
                    c2204f.m11843n(jSONObject.optString(next));
                    break;
                case '9':
                    c2204f.m11737a((float) jSONObject.optDouble(next));
                    break;
                case ':':
                    c2204f.m11851p(jSONObject.optString(next));
                    break;
                case ';':
                    c2204f.m11827j(jSONObject.optString(next));
                    break;
                case '<':
                    c2204f.m11856r(jSONObject.optInt(next));
                    break;
                case '=':
                    c2204f.m11779b((float) jSONObject.optDouble(next));
                    break;
                case '>':
                    c2204f.m11834l(jSONObject.optInt(next));
                    break;
                case '?':
                    c2204f.m11842n(jSONObject.optInt(next));
                    break;
            }
        }
    }
}
