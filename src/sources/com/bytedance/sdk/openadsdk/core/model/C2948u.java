package com.bytedance.sdk.openadsdk.core.model;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.applovin.sdk.AppLovinErrorCodes;
import com.bykv.p106vk.openvk.component.video.api.p123c.C1926b;
import com.bytedance.sdk.component.adexpress.p160a.p162b.C2139a;
import com.bytedance.sdk.component.adexpress.p160a.p163c.C2147c;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.component.utils.C2535s;
import com.bytedance.sdk.component.widget.p215b.C2549a;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.p246g.C2898a;
import com.bytedance.sdk.openadsdk.utils.C3163ab;
import com.cooingdv.rcufo.tools.IConstants;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: SingleMaterialMeta.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.model.u */
/* loaded from: classes2.dex */
public class C2948u extends AbstractC2944q {

    /* renamed from: A */
    private String f11427A;

    /* renamed from: F */
    private long f11432F;

    /* renamed from: G */
    private int f11433G;

    /* renamed from: H */
    private int f11434H;

    /* renamed from: I */
    private C1926b f11435I;

    /* renamed from: J */
    private C1926b f11436J;

    /* renamed from: K */
    private C1926b f11437K;

    /* renamed from: L */
    private boolean f11438L;

    /* renamed from: M */
    private boolean f11439M;

    /* renamed from: N */
    private boolean f11440N;

    /* renamed from: O */
    private int f11441O;

    /* renamed from: P */
    private boolean f11442P;

    /* renamed from: Q */
    private int f11443Q;

    /* renamed from: R */
    private Map<String, Object> f11444R;

    /* renamed from: S */
    private AbstractC2944q.a f11445S;

    /* renamed from: T */
    private String f11446T;

    /* renamed from: U */
    private JSONObject f11447U;

    /* renamed from: aA */
    private C2898a f11454aA;

    /* renamed from: aB */
    private String f11455aB;

    /* renamed from: aC */
    private JSONObject f11456aC;

    /* renamed from: aD */
    private int f11457aD;

    /* renamed from: aE */
    private volatile boolean f11458aE;

    /* renamed from: aH */
    private String f11461aH;

    /* renamed from: aI */
    private int f11462aI;

    /* renamed from: aJ */
    private int f11463aJ;

    /* renamed from: aL */
    private String[] f11465aL;

    /* renamed from: aM */
    private C2939l f11466aM;

    /* renamed from: aN */
    private String f11467aN;

    /* renamed from: aO */
    private String f11468aO;

    /* renamed from: aP */
    private C2931d f11469aP;

    /* renamed from: aQ */
    private boolean f11470aQ;

    /* renamed from: aR */
    private String f11471aR;

    /* renamed from: aT */
    private int f11473aT;

    /* renamed from: aU */
    private String f11474aU;

    /* renamed from: aV */
    private String f11475aV;

    /* renamed from: aW */
    private boolean f11476aW;

    /* renamed from: aa */
    private AdSlot f11477aa;

    /* renamed from: ab */
    private int f11478ab;

    /* renamed from: ad */
    private String f11480ad;

    /* renamed from: ah */
    private JSONObject f11484ah;

    /* renamed from: aj */
    private int f11486aj;

    /* renamed from: ak */
    private String f11487ak;

    /* renamed from: al */
    private String f11488al;

    /* renamed from: am */
    private C2938k f11489am;

    /* renamed from: ap */
    private String f11492ap;

    /* renamed from: aq */
    private int f11493aq;

    /* renamed from: ar */
    private int f11494ar;

    /* renamed from: as */
    private int f11495as;

    /* renamed from: at */
    private int f11496at;

    /* renamed from: ax */
    private int f11500ax;

    /* renamed from: ay */
    private C2943p f11501ay;

    /* renamed from: az */
    private C2947t f11502az;

    /* renamed from: b */
    public long f11503b;

    /* renamed from: g */
    private int f11508g;

    /* renamed from: h */
    private int f11509h;

    /* renamed from: i */
    private int f11510i;

    /* renamed from: j */
    private C2941n f11511j;

    /* renamed from: k */
    private C2941n f11512k;

    /* renamed from: l */
    private String f11513l;

    /* renamed from: m */
    private String f11514m;

    /* renamed from: p */
    private String f11517p;

    /* renamed from: q */
    private String f11518q;

    /* renamed from: r */
    private String f11519r;

    /* renamed from: s */
    private String f11520s;

    /* renamed from: t */
    private int f11521t;

    /* renamed from: v */
    private C2930c f11523v;

    /* renamed from: w */
    private C2937j f11524w;

    /* renamed from: x */
    private int f11525x;

    /* renamed from: y */
    private String f11526y;

    /* renamed from: z */
    private String f11527z;

    /* renamed from: c */
    private final List<C2941n> f11504c = new ArrayList();

    /* renamed from: d */
    private final List<String> f11505d = new ArrayList();

    /* renamed from: e */
    private final List<FilterWord> f11506e = new ArrayList();

    /* renamed from: f */
    private final C3163ab f11507f = C3163ab.m18266b();

    /* renamed from: a */
    public boolean f11453a = false;

    /* renamed from: n */
    private List<String> f11515n = new ArrayList();

    /* renamed from: o */
    private List<String> f11516o = new ArrayList();

    /* renamed from: u */
    private String f11522u = "0";

    /* renamed from: B */
    private String f11428B = "";

    /* renamed from: C */
    private int f11429C = 0;

    /* renamed from: D */
    private int f11430D = 2;

    /* renamed from: E */
    private int f11431E = 0;

    /* renamed from: V */
    private int f11448V = 0;

    /* renamed from: W */
    private int f11449W = 1;

    /* renamed from: X */
    private C2935h f11450X = new C2935h();

    /* renamed from: Y */
    private int f11451Y = AppLovinErrorCodes.UNABLE_TO_PRECACHE_RESOURCES;

    /* renamed from: Z */
    private int f11452Z = 0;

    /* renamed from: ac */
    private int f11479ac = 1;

    /* renamed from: ae */
    private int f11481ae = 0;

    /* renamed from: af */
    private int f11482af = 0;

    /* renamed from: ag */
    private int f11483ag = 0;

    /* renamed from: ai */
    private int f11485ai = 1;

    /* renamed from: an */
    private int f11490an = 1;

    /* renamed from: ao */
    private float f11491ao = 100.0f;

    /* renamed from: au */
    private int f11497au = 2;

    /* renamed from: av */
    private int f11498av = 1;

    /* renamed from: aw */
    private int f11499aw = 0;

    /* renamed from: aF */
    private int f11459aF = -1;

    /* renamed from: aG */
    private long f11460aG = -1;

    /* renamed from: aK */
    private int f11464aK = 0;

    /* renamed from: aS */
    private int f11472aS = 0;

    /* renamed from: e */
    private static double m16475e(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optDouble("pack_time", 0.0d);
        }
        return 0.0d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AbstractC2944q abstractC2944q = (AbstractC2944q) obj;
        return this.f11522u.equals(abstractC2944q.mo16250Y()) && this.f11427A.equals(abstractC2944q.mo16303ac());
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: c */
    public boolean mo16361c() {
        return this.f11438L;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: a */
    public void mo16273a(boolean z) {
        this.f11438L = z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: d */
    public boolean mo16365d() {
        return this.f11439M;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: b */
    public void mo16333b(boolean z) {
        this.f11439M = z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: e */
    public boolean mo16369e() {
        return this.f11440N;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: c */
    public void mo16360c(boolean z) {
        this.f11440N = z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: f */
    public String mo16370f() {
        return this.f11467aN;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: e */
    public void mo16367e(String str) {
        this.f11467aN = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: g */
    public String mo16374g() {
        return this.f11468aO;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: f */
    public void mo16372f(String str) {
        this.f11468aO = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: h */
    public boolean mo16379h() {
        return (TextUtils.isEmpty(mo16370f()) || TextUtils.isEmpty(mo16374g())) ? false : true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: i */
    public C2943p mo16380i() {
        return this.f11501ay;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: a */
    public void mo16269a(C2943p c2943p) {
        this.f11501ay = c2943p;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: bo */
    public boolean mo16348bo() {
        return this.f11470aQ;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: f */
    public void mo16373f(boolean z) {
        this.f11470aQ = z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: y */
    public void mo16430y(String str) {
        this.f11471aR = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: bp */
    public String mo16349bp() {
        return this.f11471aR;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: J */
    public void mo16235J(int i2) {
        this.f11473aT = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: z */
    public void mo16433z(String str) {
        this.f11474aU = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: bq */
    public String mo16350bq() {
        return this.f11474aU;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: br */
    public boolean mo16351br() {
        List<Integer> m16438c;
        return (mo16232I() == null || (m16438c = mo16232I().m16438c()) == null || !m16438c.contains(57)) ? false : true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: bs */
    public String mo16352bs() {
        return this.f11475aV;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: bu */
    public boolean mo16354bu() {
        return this.f11476aW;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: bt */
    public void mo16353bt() {
        C1926b c1926b = this.f11435I;
        if (c1926b == null || TextUtils.isEmpty(c1926b.m10566l())) {
            return;
        }
        try {
            if (this.f11435I.m10566l().contains("style_id")) {
                this.f11476aW = true;
                this.f11475aV = Uri.parse(this.f11435I.m10566l()).getQueryParameters("style_id").get(0);
            } else {
                this.f11476aW = false;
            }
        } catch (Throwable th) {
            C2528l.m13485d(th.getMessage());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: j */
    public C2931d mo16383j() {
        return this.f11469aP;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: a */
    public void mo16263a(C2931d c2931d) {
        this.f11469aP = c2931d;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: k */
    public int mo16386k() {
        C2931d c2931d = this.f11469aP;
        if (c2931d == null) {
            return 2;
        }
        return c2931d.m16025a();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: l */
    public int mo16389l() {
        if (mo16320at()) {
            return 2;
        }
        if (mo16322av()) {
            return 4;
        }
        C2931d c2931d = this.f11469aP;
        if (c2931d == null) {
            return 1;
        }
        return c2931d.m16028b();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: m */
    public long mo16392m() {
        C2931d c2931d = this.f11469aP;
        if (c2931d == null) {
            return 0L;
        }
        return c2931d.m16030c();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: n */
    public C2947t mo16395n() {
        return this.f11502az;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: a */
    public void mo16271a(C2947t c2947t) {
        this.f11502az = c2947t;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: o */
    public int mo16398o() {
        return this.f11509h;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: a */
    public void mo16255a(int i2) {
        mo16256a(i2, -1);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: p */
    public int mo16401p() {
        return this.f11510i;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: b */
    public void mo16328b(int i2) {
        this.f11509h = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: a */
    public void mo16256a(int i2, int i3) {
        this.f11510i = i2;
        this.f11509h = i2;
        if (this.f11477aa == null) {
            this.f11509h = 0;
            return;
        }
        if (i3 <= 0) {
            i3 = mo16293aS();
        }
        if (this.f11477aa.getNativeAdType() == 3 || this.f11477aa.getDurationSlotType() == 3 || i3 == 3) {
            this.f11509h = 14;
            return;
        }
        if (this.f11477aa.getNativeAdType() == 7 || this.f11477aa.getNativeAdType() == 8 || this.f11477aa.getDurationSlotType() == 7 || this.f11477aa.getDurationSlotType() == 8 || i3 == 7 || i3 == 8) {
            if (C2947t.m16469k(this)) {
                this.f11509h = 12;
                return;
            }
            if (C2947t.m16460b(this)) {
                this.f11509h = 9;
                return;
            }
            if (this.f11510i == 5 && !C2942o.m16152c(this)) {
                this.f11509h = 7;
            }
            if (this.f11510i == 6 && !C2942o.m16150b(this)) {
                this.f11509h = 7;
            }
            if (this.f11510i == 8 && m16478bB() != 100) {
                this.f11509h = 7;
            }
            if (this.f11510i == 19 && TextUtils.isEmpty(this.f11513l)) {
                this.f11509h = 7;
            }
            if (this.f11510i == 20 && TextUtils.isEmpty(this.f11513l)) {
                this.f11509h = 7;
            }
            if (i2 < 5) {
                this.f11509h = 7;
                return;
            }
            return;
        }
        if (C2947t.m16460b(this)) {
            this.f11509h = 4;
            return;
        }
        if (this.f11510i == 4 && !C2947t.m16460b(this)) {
            this.f11509h = 0;
        }
        if (i2 >= 5) {
            this.f11509h = 0;
            return;
        }
        if (this.f11510i == 2 && mo16238M() != 3) {
            this.f11509h = 0;
        } else if (i2 == 0 || (i2 == 1 && mo16238M() != 3)) {
            this.f11509h = 0;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: q */
    public int mo16404q() {
        return this.f11498av;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: a */
    public void mo16253a(double d2) {
        if (d2 != 2.0d && d2 != 1.0d) {
            this.f11498av = 1;
        } else {
            this.f11498av = (int) d2;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: r */
    public int mo16407r() {
        return this.f11497au;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: b */
    public void mo16327b(double d2) {
        if (d2 != 2.0d && d2 != 1.0d) {
            this.f11497au = 2;
        } else {
            this.f11497au = (int) d2;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: s */
    public String mo16410s() {
        return this.f11428B;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: g */
    public void mo16376g(String str) {
        this.f11428B = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: t */
    public int mo16413t() {
        return this.f11429C;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: c */
    public void mo16355c(int i2) {
        this.f11429C = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: u */
    public int mo16416u() {
        int i2 = this.f11509h;
        if (i2 == 5 || i2 == 6) {
            return 1;
        }
        if (mo16337bd()) {
            return 2;
        }
        return this.f11430D;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: d */
    public void mo16362d(int i2) {
        this.f11430D = i2;
    }

    /* renamed from: bv */
    public int m16483bv() {
        return this.f11481ae;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: e */
    public void mo16366e(int i2) {
        this.f11481ae = i2;
    }

    /* renamed from: bw */
    public String m16484bw() {
        return this.f11492ap;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: h */
    public void mo16378h(String str) {
        this.f11492ap = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: v */
    public boolean mo16421v() {
        return this.f11481ae == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: w */
    public int mo16422w() {
        return this.f11483ag;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: f */
    public void mo16371f(int i2) {
        this.f11483ag = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: x */
    public int mo16425x() {
        return this.f11448V;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: g */
    public void mo16375g(int i2) {
        this.f11448V = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: y */
    public int mo16428y() {
        return this.f11449W;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: h */
    public void mo16377h(int i2) {
        this.f11449W = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: z */
    public String mo16431z() {
        return this.f11487ak;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: i */
    public void mo16382i(String str) {
        this.f11487ak = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: A */
    public int mo16216A() {
        return this.f11482af;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: i */
    public void mo16381i(int i2) {
        this.f11482af = i2;
    }

    /* renamed from: bx */
    public int m16485bx() {
        return this.f11479ac;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: j */
    public void mo16384j(int i2) {
        this.f11479ac = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: B */
    public int mo16218B() {
        if (mo16320at()) {
            return 5;
        }
        if (mo16312al() != 100.0f || mo16416u() == 2) {
            return 0;
        }
        return this.f11452Z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: k */
    public void mo16387k(int i2) {
        this.f11452Z = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: C */
    public C2935h mo16220C() {
        return this.f11450X;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: a */
    public void mo16264a(C2935h c2935h) {
        this.f11450X = c2935h;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: D */
    public AdSlot mo16222D() {
        return this.f11477aa;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: a */
    public void mo16259a(AdSlot adSlot) {
        this.f11477aa = adSlot;
    }

    /* renamed from: by */
    public int m16486by() {
        return this.f11478ab;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: l */
    public void mo16390l(int i2) {
        this.f11478ab = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: E */
    public int mo16224E() {
        return this.f11451Y;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: m */
    public void mo16393m(int i2) {
        this.f11451Y = i2;
    }

    /* renamed from: bz */
    public int m16487bz() {
        return this.f11485ai;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: n */
    public void mo16396n(int i2) {
        this.f11485ai = i2;
    }

    /* renamed from: bA */
    public int m16477bA() {
        return this.f11486aj;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: o */
    public void mo16399o(int i2) {
        this.f11486aj = i2;
    }

    /* renamed from: bB */
    public int m16478bB() {
        return this.f11434H;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: p */
    public void mo16402p(int i2) {
        this.f11434H = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: F */
    public String mo16226F() {
        return this.f11446T;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: j */
    public void mo16385j(String str) {
        this.f11446T = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: G */
    public boolean mo16229G() {
        return m16478bB() == 100 || this.f11509h == 20;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: H */
    public int mo16230H() {
        return this.f11443Q;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: q */
    public void mo16405q(int i2) {
        this.f11443Q = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: I */
    public AbstractC2944q.a mo16232I() {
        return this.f11445S;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: a */
    public void mo16270a(AbstractC2944q.a aVar) {
        this.f11445S = aVar;
        C2147c m16479bC = m16479bC();
        if (m16479bC != null) {
            C2139a.m11236a(m16479bC);
        }
    }

    /* renamed from: bC */
    public C2147c m16479bC() {
        AbstractC2944q.a mo16232I = mo16232I();
        if (mo16232I == null) {
            return null;
        }
        return AbstractC2944q.a.m16434a(mo16232I, String.valueOf(mo16300aZ()));
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: J */
    public int mo16234J() {
        C2938k c2938k = this.f11489am;
        if (c2938k == null) {
            return 0;
        }
        return c2938k.m16093a();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: K */
    public C1926b mo16236K() {
        return this.f11435I;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: a */
    public void mo16258a(C1926b c1926b) {
        this.f11435I = c1926b;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: a */
    public void mo16266a(C2938k c2938k) {
        this.f11489am = c2938k;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: L */
    public String mo16237L() {
        return this.f11526y;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: k */
    public void mo16388k(String str) {
        this.f11526y = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: M */
    public int mo16238M() {
        return this.f11508g;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: r */
    public void mo16408r(int i2) {
        this.f11508g = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: N */
    public C2941n mo16239N() {
        return this.f11511j;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: a */
    public void mo16268a(C2941n c2941n) {
        this.f11511j = c2941n;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: O */
    public C2941n mo16240O() {
        return this.f11512k;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: b */
    public void mo16331b(C2941n c2941n) {
        this.f11512k = c2941n;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: P */
    public String mo16241P() {
        return this.f11513l;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: l */
    public void mo16391l(String str) {
        this.f11513l = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: Q */
    public List<C2941n> mo16242Q() {
        return this.f11504c;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: c */
    public void mo16358c(C2941n c2941n) {
        this.f11504c.add(c2941n);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: R */
    public String mo16243R() {
        return this.f11514m;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: m */
    public void mo16394m(String str) {
        this.f11514m = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: S */
    public List<String> mo16244S() {
        return this.f11515n;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: T */
    public List<String> mo16245T() {
        return this.f11516o;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: U */
    public List<String> mo16246U() {
        return this.f11505d;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: V */
    public String mo16247V() {
        return this.f11517p;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: n */
    public void mo16397n(String str) {
        this.f11517p = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: W */
    public String mo16248W() {
        return this.f11518q;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: o */
    public void mo16400o(String str) {
        this.f11518q = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: X */
    public String mo16249X() {
        if (!TextUtils.isEmpty(this.f11519r)) {
            return this.f11519r;
        }
        Context m16723a = C2985o.m16723a();
        int mo16238M = mo16238M();
        if (mo16238M == 2 || mo16238M == 3) {
            if (m16723a != null) {
                return C2535s.m13523a(m16723a, "tt_video_mobile_go_detail");
            }
            return this.f11519r;
        }
        if (mo16238M != 4) {
            return this.f11519r;
        }
        if (m16723a != null) {
            return C2535s.m13523a(m16723a, "tt_video_download_apk");
        }
        return this.f11519r;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: p */
    public void mo16403p(String str) {
        this.f11519r = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: Y */
    public String mo16250Y() {
        return this.f11522u;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: q */
    public void mo16406q(String str) {
        this.f11522u = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: Z */
    public String mo16251Z() {
        return this.f11527z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: r */
    public void mo16409r(String str) {
        this.f11527z = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: aa */
    public C2930c mo16301aa() {
        return this.f11523v;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: a */
    public void mo16262a(C2930c c2930c) {
        this.f11523v = c2930c;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: ab */
    public C2937j mo16302ab() {
        return this.f11524w;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: a */
    public void mo16265a(C2937j c2937j) {
        this.f11524w = c2937j;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: ac */
    public String mo16303ac() {
        return this.f11427A;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: s */
    public void mo16412s(String str) {
        this.f11427A = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: ad */
    public int mo16304ad() {
        return this.f11525x;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: s */
    public void mo16411s(int i2) {
        this.f11525x = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: ae */
    public List<FilterWord> mo16305ae() {
        return this.f11506e;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: a */
    public void mo16260a(FilterWord filterWord) {
        this.f11506e.add(filterWord);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: af */
    public String mo16306af() {
        return this.f11488al;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: t */
    public void mo16415t(String str) {
        this.f11488al = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: ag */
    public long mo16307ag() {
        return this.f11432F;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: b */
    public void mo16329b(long j2) {
        this.f11432F = j2;
    }

    /* renamed from: bD */
    public int m16480bD() {
        return this.f11433G;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: t */
    public void mo16414t(int i2) {
        this.f11433G = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: ah */
    public boolean mo16308ah() {
        return this.f11442P;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: d */
    public void mo16364d(boolean z) {
        this.f11442P = z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: ai */
    public Map<String, Object> mo16309ai() {
        return this.f11444R;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: a */
    public void mo16272a(Map<String, Object> map) {
        this.f11444R = map;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: aj */
    public JSONObject mo16310aj() {
        return this.f11484ah;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: b */
    public void mo16332b(JSONObject jSONObject) {
        this.f11484ah = jSONObject;
    }

    /* renamed from: bE */
    public String m16481bE() {
        return this.f11480ad;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: u */
    public void mo16418u(String str) {
        this.f11480ad = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: ak */
    public int mo16311ak() {
        if (this.f11490an != 2) {
            this.f11490an = 1;
        }
        return this.f11490an;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: u */
    public void mo16417u(int i2) {
        this.f11490an = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: al */
    public float mo16312al() {
        if (this.f11491ao <= 0.0f) {
            this.f11491ao = 100.0f;
        }
        return (this.f11491ao * 1000.0f) / 1000.0f;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: a */
    public void mo16254a(float f2) {
        this.f11491ao = f2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: am */
    public boolean mo16313am() {
        if (this.f11504c.isEmpty()) {
            return false;
        }
        if (this.f11525x == 4 && this.f11504c.size() < 3) {
            return false;
        }
        Iterator<C2941n> it = this.f11504c.iterator();
        while (it.hasNext()) {
            if (!it.next().m16142e()) {
                return false;
            }
        }
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: an */
    public boolean mo16314an() {
        return !mo16320at() && m16482bF() == 1;
    }

    /* renamed from: bF */
    public int m16482bF() {
        return this.f11431E;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: v */
    public void mo16419v(int i2) {
        this.f11431E = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: c */
    public void mo16359c(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.f11508g = 4;
        this.f11522u = jSONObject.optString("id");
        this.f11526y = jSONObject.optString("source");
        C2930c c2930c = new C2930c();
        this.f11523v = c2930c;
        c2930c.m16020c(jSONObject.optString("pkg_name"));
        this.f11523v.m16018b(jSONObject.optString("name"));
        this.f11523v.m16015a(jSONObject.optString(DownloadModel.DOWNLOAD_URL));
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: ao */
    public JSONObject mo16315ao() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("interaction_type", mo16238M());
            jSONObject.put("interaction_method", mo16401p());
            jSONObject.put("target_url", mo16241P());
            jSONObject.put("app_log_url", mo16251Z());
            jSONObject.put("gecko_id", mo16306af());
            jSONObject.put("extension", mo16325ay());
            jSONObject.put("ad_id", mo16250Y());
            jSONObject.put("source", mo16237L());
            jSONObject.put("screenshot", mo16308ah());
            jSONObject.put("dislike_control", m16482bF());
            jSONObject.put("play_bar_show_time", mo16224E());
            jSONObject.put("play_bar_style", mo16218B());
            jSONObject.put("if_block_lp", m16483bv());
            jSONObject.put("cache_sort", m16487bz());
            jSONObject.put("if_sp_cache", m16477bA());
            jSONObject.put("render_control", mo16416u());
            jSONObject.put("mrc_report", this.f11457aD);
            jSONObject.put("isMrcReportFinish", this.f11458aE);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(C7198a.h.f17560G0, mo16407r());
            jSONObject2.put("other", mo16404q());
            jSONObject.put("set_click_type", jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put(CampaignEx.JSON_KEY_REWARD_NAME, mo16410s());
            jSONObject3.put(CampaignEx.JSON_KEY_REWARD_AMOUNT, mo16413t());
            jSONObject.put("reward_data", jSONObject3);
            if (!TextUtils.isEmpty(mo16370f()) && !TextUtils.isEmpty(mo16374g())) {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("adchoices_icon", mo16370f());
                jSONObject4.put("adchoices_url", mo16374g());
                jSONObject.put("dsp_adchoices", jSONObject4);
            }
            C2941n mo16239N = mo16239N();
            if (mo16239N != null && !TextUtils.isEmpty(mo16239N.m16133a())) {
                JSONObject jSONObject5 = new JSONObject();
                jSONObject5.put("url", mo16239N.m16133a());
                jSONObject5.put("height", mo16239N.m16140c());
                jSONObject5.put("width", mo16239N.m16137b());
                jSONObject.put("icon", jSONObject5);
            }
            C2941n mo16240O = mo16240O();
            if (mo16240O != null && !TextUtils.isEmpty(mo16240O.m16133a())) {
                JSONObject jSONObject6 = new JSONObject();
                jSONObject6.put("url", mo16240O.m16133a());
                jSONObject6.put("height", mo16240O.m16140c());
                jSONObject6.put("width", mo16240O.m16137b());
                jSONObject.put("cover_image", jSONObject6);
            }
            Object mo16310aj = mo16310aj();
            if (mo16310aj != null) {
                jSONObject.put("session_params", mo16310aj);
            }
            C2935h mo16220C = mo16220C();
            if (mo16220C != null) {
                JSONObject jSONObject7 = new JSONObject();
                jSONObject7.put("click_upper_content_area", mo16220C.f11244a);
                jSONObject7.put("click_upper_non_content_area", mo16220C.f11245b);
                jSONObject7.put("click_lower_content_area", mo16220C.f11246c);
                jSONObject7.put("click_lower_non_content_area", mo16220C.f11247d);
                jSONObject7.put("click_button_area", mo16220C.f11248e);
                jSONObject7.put("click_video_area", mo16220C.f11249f);
                jSONObject.put("click_area", jSONObject7);
            }
            AdSlot mo16222D = mo16222D();
            if (mo16222D != null) {
                jSONObject.put("adslot", mo16222D.toJsonObj());
            }
            List<C2941n> mo16242Q = mo16242Q();
            if (mo16242Q != null) {
                JSONArray jSONArray = new JSONArray();
                for (C2941n c2941n : mo16242Q) {
                    JSONObject jSONObject8 = new JSONObject();
                    jSONObject8.put("url", c2941n.m16133a());
                    jSONObject8.put("height", c2941n.m16140c());
                    jSONObject8.put("width", c2941n.m16137b());
                    jSONObject8.put("image_preview", c2941n.m16143f());
                    jSONObject8.put("image_key", c2941n.m16144g());
                    jSONArray.put(jSONObject8);
                }
                jSONObject.put(IConstants.IMAGE, jSONArray);
            }
            List<String> mo16244S = mo16244S();
            if (mo16244S != null) {
                JSONArray jSONArray2 = new JSONArray();
                Iterator<String> it = mo16244S.iterator();
                while (it.hasNext()) {
                    jSONArray2.put(it.next());
                }
                jSONObject.put("show_url", jSONArray2);
            }
            List<String> mo16245T = mo16245T();
            if (mo16245T != null) {
                JSONArray jSONArray3 = new JSONArray();
                Iterator<String> it2 = mo16245T.iterator();
                while (it2.hasNext()) {
                    jSONArray3.put(it2.next());
                }
                jSONObject.put(CampaignEx.JSON_KEY_CLICK_URL, jSONArray3);
            }
            List<String> mo16246U = mo16246U();
            if (mo16246U != null) {
                JSONArray jSONArray4 = new JSONArray();
                Iterator<String> it3 = mo16246U.iterator();
                while (it3.hasNext()) {
                    jSONArray4.put(it3.next());
                }
                jSONObject.put("play_start", jSONArray4);
            }
            jSONObject.put("phone_num", mo16243R());
            jSONObject.put("title", mo16247V());
            jSONObject.put("description", mo16248W());
            jSONObject.put(ApsMetricsDataMap.APSMETRICS_FIELD_EXTRAATTRS, mo16303ac());
            jSONObject.put("image_mode", mo16304ad());
            jSONObject.put("cover_click_area", m16478bB());
            jSONObject.put("intercept_flag", m16486by());
            jSONObject.put("button_text", mo16249X());
            jSONObject.put("ad_logo", m16485bx());
            jSONObject.put("video_adaptation", mo16216A());
            jSONObject.put("feed_video_opentype", mo16422w());
            jSONObject.put("orientation", mo16311ak());
            jSONObject.put("aspect_ratio", mo16312al());
            C2930c mo16301aa = mo16301aa();
            if (mo16301aa != null) {
                JSONObject jSONObject9 = new JSONObject();
                jSONObject9.put("app_name", mo16301aa.m16016b());
                jSONObject9.put("package_name", mo16301aa.m16019c());
                jSONObject9.put(DownloadModel.DOWNLOAD_URL, mo16301aa.m16012a());
                jSONObject9.put("score", mo16301aa.m16021d());
                jSONObject9.put("comment_num", mo16301aa.m16022e());
                jSONObject9.put(CampaignEx.JSON_KEY_APP_SIZE, mo16301aa.m16023f());
                jSONObject.put(MBridgeConstans.DYNAMIC_VIEW_WX_APP, jSONObject9);
            }
            C2937j mo16302ab = mo16302ab();
            if (mo16302ab != null) {
                JSONObject jSONObject10 = new JSONObject();
                jSONObject10.put("deeplink_url", mo16302ab.m16086a());
                jSONObject10.put("fallback_url", mo16302ab.m16089b());
                jSONObject10.put("fallback_type", mo16302ab.m16091c());
                jSONObject.put(CampaignEx.JSON_KEY_DEEP_LINK_URL, jSONObject10);
            }
            List<FilterWord> mo16305ae = mo16305ae();
            if (mo16305ae != null) {
                JSONArray jSONArray5 = new JSONArray();
                Iterator<FilterWord> it4 = mo16305ae.iterator();
                while (it4.hasNext()) {
                    JSONObject m16474b = m16474b(it4.next());
                    if (m16474b != null) {
                        jSONArray5.put(m16474b);
                    }
                }
                jSONObject.put("filter_words", jSONArray5);
            }
            mo16395n().m16473a(jSONObject);
            jSONObject.put("count_down", m16480bD());
            jSONObject.put("expiration_time", mo16307ag());
            C1926b mo16287aM = mo16287aM();
            if (mo16287aM != null) {
                jSONObject.put("video", mo16287aM.m10572r());
            }
            C1926b mo16288aN = mo16288aN();
            if (mo16288aN != null) {
                jSONObject.put("h265_video", mo16288aN.m10572r());
            }
            jSONObject.put("video_encode_type", mo16286aL());
            JSONObject jSONObject11 = new JSONObject();
            jSONObject11.put("if_send_click", mo16234J());
            jSONObject.put("download_conf", jSONObject11);
            if (mo16309ai() != null) {
                JSONObject jSONObject12 = new JSONObject();
                Set<Map.Entry<String, Object>> entrySet = mo16309ai().entrySet();
                if (!entrySet.isEmpty()) {
                    for (Map.Entry<String, Object> entry : entrySet) {
                        jSONObject12.put(entry.getKey(), entry.getValue());
                    }
                }
                jSONObject.put("media_ext", jSONObject12);
            }
            AbstractC2944q.a mo16232I = mo16232I();
            if (mo16232I != null) {
                JSONObject jSONObject13 = new JSONObject();
                jSONObject13.put("id", mo16232I.m16442e());
                jSONObject13.put("md5", mo16232I.m16444f());
                jSONObject13.put("url", mo16232I.m16446g());
                jSONObject13.put("data", mo16232I.m16448h());
                jSONObject13.put("diff_data", mo16232I.m16450i());
                jSONObject13.put("version", mo16232I.m16440d());
                jSONObject13.put("dynamic_creative", mo16232I.m16451j());
                jSONObject.put("tpl_info", jSONObject13);
            }
            jSONObject.put("creative_extra", mo16226F());
            jSONObject.put("market_url", m16481bE());
            jSONObject.put("auction_price", mo16431z());
            jSONObject.put("ad_info", m16484bw());
            jSONObject.put("is_package_open", mo16316ap());
            jSONObject.put("playable_duration_time", mo16317aq());
            jSONObject.put("playable_endcard_close_time", mo16318ar());
            jSONObject.put("endcard_close_time", mo16319as());
            JSONObject jSONObject14 = new JSONObject();
            jSONObject14.put("render_sequence", mo16425x());
            jSONObject14.put("backup_render_control", mo16428y());
            jSONObject14.put("reserve_time", mo16277aC());
            jSONObject14.put("render_thread", mo16278aD());
            jSONObject.put("render", jSONObject14);
            if (this.f11501ay == null) {
                C2943p c2943p = new C2943p();
                this.f11501ay = c2943p;
                c2943p.m16199a("");
                this.f11501ay.m16198a(10L);
                this.f11501ay.m16201b(20L);
            }
            JSONObject jSONObject15 = new JSONObject();
            jSONObject15.put("onlylp_loading_maxtime", this.f11501ay.m16197a());
            jSONObject15.put("straight_lp_showtime", this.f11501ay.m16200b());
            jSONObject15.put("loading_text", this.f11501ay.m16202c());
            jSONObject.put("interaction_method_params", jSONObject15);
            JSONObject jSONObject16 = new JSONObject();
            jSONObject16.put("splash_clickarea", mo16386k());
            jSONObject16.put("splash_layout_id", mo16389l());
            jSONObject16.put("load_wait_time", mo16392m());
            jSONObject.put("splash_control", jSONObject16);
            if (mo16322av()) {
                jSONObject.put("dsp_html", this.f11455aB);
            }
            if (mo16320at()) {
                jSONObject.put("vast_json", this.f11454aA.m15703j());
            }
            jSONObject.put("dsp_material_type", mo16338be());
            JSONObject jSONObject17 = new JSONObject();
            jSONObject17.put("loading_landingpage_type", mo16279aE());
            String[] strArr = this.f11465aL;
            if (strArr != null && strArr.length > 0) {
                JSONArray jSONArray6 = new JSONArray();
                for (String str : this.f11465aL) {
                    jSONArray6.put(str);
                }
                jSONObject17.put("landingpage_text", jSONArray6);
            }
            jSONObject.put("loading_page", jSONObject17);
            jSONObject.put("deep_link_appname", this.f11520s);
            jSONObject.put("landing_page_download_clicktype", this.f11521t);
            C2939l c2939l = this.f11466aM;
            if (c2939l != null) {
                jSONObject.put("dsp_style", c2939l.m16100e());
            }
            jSONObject.put("jump_probability", this.f11473aT);
            jSONObject.put("identificationOverlayContent", this.f11474aU);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    /* renamed from: b */
    private JSONObject m16474b(FilterWord filterWord) {
        if (filterWord == null) {
            return null;
        }
        try {
            if (filterWord.isValid()) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", filterWord.getId());
                jSONObject.put("name", filterWord.getName());
                jSONObject.put("is_selected", filterWord.getIsSelected());
                if (filterWord.hasSecondOptions()) {
                    JSONArray jSONArray = new JSONArray();
                    Iterator<FilterWord> it = filterWord.getOptions().iterator();
                    while (it.hasNext()) {
                        jSONArray.put(m16474b(it.next()));
                    }
                    if (jSONArray.length() > 0) {
                        jSONObject.put("options", jSONArray);
                    }
                }
                return jSONObject;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: ap */
    public int mo16316ap() {
        return this.f11493aq;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: w */
    public void mo16423w(int i2) {
        this.f11493aq = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: aq */
    public int mo16317aq() {
        int i2 = this.f11494ar;
        if (i2 > 0) {
            return i2;
        }
        return 20;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: x */
    public void mo16427x(int i2) {
        this.f11494ar = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: ar */
    public int mo16318ar() {
        return this.f11495as;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: y */
    public void mo16429y(int i2) {
        this.f11495as = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: as */
    public int mo16319as() {
        return this.f11496at;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: z */
    public void mo16432z(int i2) {
        this.f11496at = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: at */
    public boolean mo16320at() {
        int i2 = this.f11472aS;
        return (i2 == 1 || i2 == 3) && mo16321au() != null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: au */
    public C2898a mo16321au() {
        return this.f11454aA;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: a */
    public void mo16261a(C2898a c2898a) {
        this.f11454aA = c2898a;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: av */
    public boolean mo16322av() {
        return this.f11472aS == 2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: aw */
    public String mo16323aw() {
        return this.f11455aB;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: v */
    public void mo16420v(String str) {
        this.f11455aB = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: ax */
    public int mo16324ax() {
        JSONObject jSONObject = this.f11456aC;
        if (jSONObject != null) {
            return jSONObject.optInt("easy_playable_skip_duration", 0);
        }
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: ay */
    public JSONObject mo16325ay() {
        return this.f11456aC;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: d */
    public void mo16363d(JSONObject jSONObject) {
        this.f11456aC = jSONObject;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: az */
    public boolean mo16326az() {
        return this.f11457aD == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: A */
    public void mo16217A(int i2) {
        this.f11457aD = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: aA */
    public void mo16275aA() {
        this.f11458aE = true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: aB */
    public boolean mo16276aB() {
        return this.f11458aE;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: aC */
    public int mo16277aC() {
        return this.f11462aI;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: B */
    public void mo16219B(int i2) {
        this.f11462aI = Math.max(0, i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: aD */
    public int mo16278aD() {
        return this.f11463aJ;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: C */
    public void mo16221C(int i2) {
        this.f11463aJ = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: aE */
    public int mo16279aE() {
        return this.f11464aK;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: D */
    public void mo16223D(int i2) {
        this.f11464aK = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: aF */
    public String mo16280aF() {
        String mo16247V = mo16247V();
        return (mo16301aa() == null || TextUtils.isEmpty(mo16301aa().m16016b())) ? mo16247V : mo16301aa().m16016b();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: aG */
    public String[] mo16281aG() {
        String[] strArr = this.f11465aL;
        return ((strArr == null || strArr.length <= 0) && !TextUtils.isEmpty(mo16247V())) ? new String[]{mo16247V()} : this.f11465aL;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: a */
    public void mo16274a(String[] strArr) {
        this.f11465aL = strArr;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: a */
    public void mo16267a(C2939l c2939l) {
        this.f11466aM = c2939l;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: aH */
    public C2939l mo16282aH() {
        return this.f11466aM;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: E */
    public void mo16225E(int i2) {
        this.f11441O = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: aI */
    public int mo16283aI() {
        return this.f11441O;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: aJ */
    public C2549a mo16284aJ() {
        C2549a c2549a = new C2549a();
        c2549a.m13611a(this.f11443Q);
        c2549a.m13614b(this.f11522u);
        c2549a.m13612a(mo16303ac());
        return c2549a;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: aK */
    public int mo16285aK() {
        return this.f11499aw;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: F */
    public void mo16227F(int i2) {
        this.f11499aw = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: aL */
    public int mo16286aL() {
        return this.f11500ax;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: G */
    public void mo16228G(int i2) {
        this.f11500ax = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: aM */
    public C1926b mo16287aM() {
        return this.f11437K;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: b */
    public void mo16330b(C1926b c1926b) {
        this.f11437K = c1926b;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: aN */
    public C1926b mo16288aN() {
        return this.f11436J;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: c */
    public void mo16357c(C1926b c1926b) {
        this.f11436J = c1926b;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: aO */
    public String mo16289aO() {
        return this.f11520s;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: w */
    public void mo16424w(String str) {
        this.f11520s = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: aP */
    public int mo16290aP() {
        return this.f11521t;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: H */
    public void mo16231H(int i2) {
        this.f11521t = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: aQ */
    public boolean mo16291aQ() {
        C1926b c1926b = this.f11435I;
        return c1926b == null || c1926b.m10573s() != 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: aR */
    public JSONObject mo16292aR() {
        if (this.f11447U == null) {
            try {
                if (!TextUtils.isEmpty(this.f11427A)) {
                    this.f11447U = new JSONObject(this.f11427A);
                }
            } catch (JSONException e2) {
                C2528l.m13490e("MaterialMeta", e2.getMessage());
            }
        }
        return this.f11447U;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: aS */
    public int mo16293aS() {
        if (this.f11459aF < 0) {
            JSONObject mo16292aR = mo16292aR();
            if (mo16292aR != null) {
                this.f11459aF = mo16292aR.optInt("ad_slot_type", 0);
            } else {
                this.f11459aF = 0;
            }
        }
        return this.f11459aF;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: aT */
    public int mo16294aT() {
        return this.f11459aF;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: aU */
    public long mo16295aU() {
        if (this.f11460aG < 0) {
            JSONObject mo16292aR = mo16292aR();
            if (mo16292aR != null) {
                this.f11460aG = mo16292aR.optLong("ad_id", 0L);
            } else {
                this.f11460aG = 0L;
            }
        }
        return this.f11460aG;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: aV */
    public boolean mo16296aV() {
        return mo16293aS() == 3 || mo16293aS() == 4;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: aW */
    public boolean mo16297aW() {
        return mo16293aS() == 7;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: aX */
    public boolean mo16298aX() {
        return mo16293aS() == 8;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: aY */
    public boolean mo16299aY() {
        return mo16293aS() == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: aZ */
    public int mo16300aZ() {
        JSONObject mo16292aR = mo16292aR();
        if (mo16292aR != null) {
            return mo16292aR.optInt("rit", 0);
        }
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: ba */
    public double mo16334ba() {
        return m16475e(mo16292aR());
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: x */
    public String mo16426x(String str) {
        JSONObject mo16292aR = mo16292aR();
        return mo16292aR != null ? mo16292aR.optString("rit", str) : str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: bb */
    public String mo16335bb() {
        C2930c mo16301aa = mo16301aa();
        if (mo16301aa == null || TextUtils.isEmpty(mo16301aa.m16012a())) {
            return null;
        }
        return mo16301aa.m16012a();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: bc */
    public String mo16336bc() {
        JSONObject mo16292aR;
        String str = this.f11461aH;
        if (TextUtils.isEmpty(str) && (mo16292aR = mo16292aR()) != null) {
            str = mo16292aR.optString("req_id", "");
            m16476A(str);
        }
        return str == null ? "" : str;
    }

    /* renamed from: A */
    public void m16476A(String str) {
        this.f11461aH = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: bd */
    public boolean mo16337bd() {
        return mo16222D() != null && mo16222D().getDurationSlotType() == 8 && mo16322av();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: be */
    public int mo16338be() {
        return this.f11472aS;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: I */
    public void mo16233I(int i2) {
        this.f11472aS = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: bf */
    public boolean mo16339bf() {
        int i2 = this.f11509h;
        return (i2 == 2 || i2 == 1) && 3 == this.f11508g;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: bg */
    public boolean mo16340bg() {
        C2939l c2939l;
        return mo16320at() && !mo16343bj() && (c2939l = this.f11466aM) != null && c2939l.m16096a() == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: bh */
    public boolean mo16341bh() {
        int i2;
        if (mo16343bj()) {
            return false;
        }
        int nextInt = new Random().nextInt(100);
        if (mo16320at()) {
            C2939l c2939l = this.f11466aM;
            if (c2939l != null) {
                i2 = c2939l.m16097b();
            }
            i2 = 0;
        } else {
            if (!C2947t.m16460b(this)) {
                i2 = this.f11473aT;
            }
            i2 = 0;
        }
        return nextInt < i2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: bi */
    public boolean mo16342bi() {
        if (!mo16320at() || mo16343bj()) {
            return false;
        }
        int nextInt = new Random().nextInt(100);
        C2939l c2939l = this.f11466aM;
        return c2939l != null && nextInt < c2939l.m16098c();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: bj */
    public boolean mo16343bj() {
        return this.f11507f.f13032a > 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: bk */
    public C3163ab mo16344bk() {
        return this.f11507f;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: bl */
    public void mo16345bl() {
        this.f11507f.m18269d();
        mo16373f(false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: bm */
    public long mo16346bm() {
        return this.f11503b;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: c */
    public void mo16356c(long j2) {
        this.f11503b = j2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: bn */
    public boolean mo16347bn() {
        return this.f11453a;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: e */
    public void mo16368e(boolean z) {
        this.f11453a = z;
    }
}
