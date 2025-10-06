package com.bytedance.sdk.openadsdk.core.model;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.applovin.sdk.AppLovinErrorCodes;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.utils.ab;
import com.cooingdv.rcufo.tools.IConstants;
import com.ironsource.sdk.constants.a;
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
/* loaded from: classes2.dex */
public class u extends q {
    private String A;
    private long F;
    private int G;
    private int H;
    private com.bykv.vk.openvk.component.video.api.c.b I;
    private com.bykv.vk.openvk.component.video.api.c.b J;
    private com.bykv.vk.openvk.component.video.api.c.b K;
    private boolean L;
    private boolean M;
    private boolean N;
    private int O;
    private boolean P;
    private int Q;
    private Map<String, Object> R;
    private q.a S;
    private String T;
    private JSONObject U;
    private com.bytedance.sdk.openadsdk.core.g.a aA;
    private String aB;
    private JSONObject aC;
    private int aD;
    private volatile boolean aE;
    private String aH;
    private int aI;
    private int aJ;
    private String[] aL;
    private l aM;
    private String aN;
    private String aO;
    private d aP;
    private boolean aQ;
    private String aR;
    private int aT;
    private String aU;
    private String aV;
    private boolean aW;
    private AdSlot aa;
    private int ab;
    private String ad;
    private JSONObject ah;
    private int aj;
    private String ak;
    private String al;
    private k am;
    private String ap;
    private int aq;
    private int ar;
    private int as;
    private int at;
    private int ax;
    private p ay;
    private t az;

    /* renamed from: b, reason: collision with root package name */
    public long f6442b;

    /* renamed from: g, reason: collision with root package name */
    private int f6447g;

    /* renamed from: h, reason: collision with root package name */
    private int f6448h;

    /* renamed from: i, reason: collision with root package name */
    private int f6449i;

    /* renamed from: j, reason: collision with root package name */
    private n f6450j;

    /* renamed from: k, reason: collision with root package name */
    private n f6451k;

    /* renamed from: l, reason: collision with root package name */
    private String f6452l;

    /* renamed from: m, reason: collision with root package name */
    private String f6453m;

    /* renamed from: p, reason: collision with root package name */
    private String f6456p;

    /* renamed from: q, reason: collision with root package name */
    private String f6457q;

    /* renamed from: r, reason: collision with root package name */
    private String f6458r;

    /* renamed from: s, reason: collision with root package name */
    private String f6459s;
    private int t;
    private c v;
    private j w;
    private int x;
    private String y;
    private String z;

    /* renamed from: c, reason: collision with root package name */
    private final List<n> f6443c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    private final List<String> f6444d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    private final List<FilterWord> f6445e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    private final ab f6446f = ab.b();

    /* renamed from: a, reason: collision with root package name */
    public boolean f6441a = false;

    /* renamed from: n, reason: collision with root package name */
    private List<String> f6454n = new ArrayList();

    /* renamed from: o, reason: collision with root package name */
    private List<String> f6455o = new ArrayList();
    private String u = "0";
    private String B = "";
    private int C = 0;
    private int D = 2;
    private int E = 0;
    private int V = 0;
    private int W = 1;
    private h X = new h();
    private int Y = AppLovinErrorCodes.UNABLE_TO_PRECACHE_RESOURCES;
    private int Z = 0;
    private int ac = 1;
    private int ae = 0;
    private int af = 0;
    private int ag = 0;
    private int ai = 1;
    private int an = 1;
    private float ao = 100.0f;
    private int au = 2;
    private int av = 1;
    private int aw = 0;
    private int aF = -1;
    private long aG = -1;
    private int aK = 0;
    private int aS = 0;

    private static double e(JSONObject jSONObject) {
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
        q qVar = (q) obj;
        return this.u.equals(qVar.Y()) && this.A.equals(qVar.ac());
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public boolean c() {
        return this.L;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void a(boolean z) {
        this.L = z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public boolean d() {
        return this.M;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void b(boolean z) {
        this.M = z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public boolean e() {
        return this.N;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void c(boolean z) {
        this.N = z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public String f() {
        return this.aN;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void e(String str) {
        this.aN = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public String g() {
        return this.aO;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void f(String str) {
        this.aO = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public boolean h() {
        return (TextUtils.isEmpty(f()) || TextUtils.isEmpty(g())) ? false : true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public p i() {
        return this.ay;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void a(p pVar) {
        this.ay = pVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public boolean bo() {
        return this.aQ;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void f(boolean z) {
        this.aQ = z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void y(String str) {
        this.aR = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public String bp() {
        return this.aR;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void J(int i2) {
        this.aT = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void z(String str) {
        this.aU = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public String bq() {
        return this.aU;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public boolean br() {
        List<Integer> c2;
        return (I() == null || (c2 = I().c()) == null || !c2.contains(57)) ? false : true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public String bs() {
        return this.aV;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public boolean bu() {
        return this.aW;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void bt() {
        com.bykv.vk.openvk.component.video.api.c.b bVar = this.I;
        if (bVar == null || TextUtils.isEmpty(bVar.l())) {
            return;
        }
        try {
            if (this.I.l().contains("style_id")) {
                this.aW = true;
                this.aV = Uri.parse(this.I.l()).getQueryParameters("style_id").get(0);
            } else {
                this.aW = false;
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.l.d(th.getMessage());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public d j() {
        return this.aP;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void a(d dVar) {
        this.aP = dVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public int k() {
        d dVar = this.aP;
        if (dVar == null) {
            return 2;
        }
        return dVar.a();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public int l() {
        if (at()) {
            return 2;
        }
        if (av()) {
            return 4;
        }
        d dVar = this.aP;
        if (dVar == null) {
            return 1;
        }
        return dVar.b();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public long m() {
        d dVar = this.aP;
        if (dVar == null) {
            return 0L;
        }
        return dVar.c();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public t n() {
        return this.az;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void a(t tVar) {
        this.az = tVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public int o() {
        return this.f6448h;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void a(int i2) {
        a(i2, -1);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public int p() {
        return this.f6449i;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void b(int i2) {
        this.f6448h = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void a(int i2, int i3) {
        this.f6449i = i2;
        this.f6448h = i2;
        if (this.aa == null) {
            this.f6448h = 0;
            return;
        }
        if (i3 <= 0) {
            i3 = aS();
        }
        if (this.aa.getNativeAdType() == 3 || this.aa.getDurationSlotType() == 3 || i3 == 3) {
            this.f6448h = 14;
            return;
        }
        if (this.aa.getNativeAdType() == 7 || this.aa.getNativeAdType() == 8 || this.aa.getDurationSlotType() == 7 || this.aa.getDurationSlotType() == 8 || i3 == 7 || i3 == 8) {
            if (t.k(this)) {
                this.f6448h = 12;
                return;
            }
            if (t.b(this)) {
                this.f6448h = 9;
                return;
            }
            if (this.f6449i == 5 && !o.c(this)) {
                this.f6448h = 7;
            }
            if (this.f6449i == 6 && !o.b(this)) {
                this.f6448h = 7;
            }
            if (this.f6449i == 8 && bB() != 100) {
                this.f6448h = 7;
            }
            if (this.f6449i == 19 && TextUtils.isEmpty(this.f6452l)) {
                this.f6448h = 7;
            }
            if (this.f6449i == 20 && TextUtils.isEmpty(this.f6452l)) {
                this.f6448h = 7;
            }
            if (i2 < 5) {
                this.f6448h = 7;
                return;
            }
            return;
        }
        if (t.b(this)) {
            this.f6448h = 4;
            return;
        }
        if (this.f6449i == 4 && !t.b(this)) {
            this.f6448h = 0;
        }
        if (i2 >= 5) {
            this.f6448h = 0;
            return;
        }
        if (this.f6449i == 2 && M() != 3) {
            this.f6448h = 0;
        } else if (i2 == 0 || (i2 == 1 && M() != 3)) {
            this.f6448h = 0;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public int q() {
        return this.av;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void a(double d2) {
        if (d2 != 2.0d && d2 != 1.0d) {
            this.av = 1;
        } else {
            this.av = (int) d2;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public int r() {
        return this.au;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void b(double d2) {
        if (d2 != 2.0d && d2 != 1.0d) {
            this.au = 2;
        } else {
            this.au = (int) d2;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public String s() {
        return this.B;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void g(String str) {
        this.B = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public int t() {
        return this.C;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void c(int i2) {
        this.C = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public int u() {
        int i2 = this.f6448h;
        if (i2 == 5 || i2 == 6) {
            return 1;
        }
        if (bd()) {
            return 2;
        }
        return this.D;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void d(int i2) {
        this.D = i2;
    }

    public int bv() {
        return this.ae;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void e(int i2) {
        this.ae = i2;
    }

    public String bw() {
        return this.ap;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void h(String str) {
        this.ap = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public boolean v() {
        return this.ae == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public int w() {
        return this.ag;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void f(int i2) {
        this.ag = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public int x() {
        return this.V;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void g(int i2) {
        this.V = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public int y() {
        return this.W;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void h(int i2) {
        this.W = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public String z() {
        return this.ak;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void i(String str) {
        this.ak = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public int A() {
        return this.af;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void i(int i2) {
        this.af = i2;
    }

    public int bx() {
        return this.ac;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void j(int i2) {
        this.ac = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public int B() {
        if (at()) {
            return 5;
        }
        if (al() != 100.0f || u() == 2) {
            return 0;
        }
        return this.Z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void k(int i2) {
        this.Z = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public h C() {
        return this.X;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void a(h hVar) {
        this.X = hVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public AdSlot D() {
        return this.aa;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void a(AdSlot adSlot) {
        this.aa = adSlot;
    }

    public int by() {
        return this.ab;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void l(int i2) {
        this.ab = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public int E() {
        return this.Y;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void m(int i2) {
        this.Y = i2;
    }

    public int bz() {
        return this.ai;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void n(int i2) {
        this.ai = i2;
    }

    public int bA() {
        return this.aj;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void o(int i2) {
        this.aj = i2;
    }

    public int bB() {
        return this.H;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void p(int i2) {
        this.H = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public String F() {
        return this.T;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void j(String str) {
        this.T = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public boolean G() {
        return bB() == 100 || this.f6448h == 20;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public int H() {
        return this.Q;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void q(int i2) {
        this.Q = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public q.a I() {
        return this.S;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void a(q.a aVar) {
        this.S = aVar;
        com.bytedance.sdk.component.adexpress.a.c.c bC = bC();
        if (bC != null) {
            com.bytedance.sdk.component.adexpress.a.b.a.a(bC);
        }
    }

    public com.bytedance.sdk.component.adexpress.a.c.c bC() {
        q.a I = I();
        if (I == null) {
            return null;
        }
        return q.a.a(I, String.valueOf(aZ()));
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public int J() {
        k kVar = this.am;
        if (kVar == null) {
            return 0;
        }
        return kVar.a();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public com.bykv.vk.openvk.component.video.api.c.b K() {
        return this.I;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void a(com.bykv.vk.openvk.component.video.api.c.b bVar) {
        this.I = bVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void a(k kVar) {
        this.am = kVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public String L() {
        return this.y;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void k(String str) {
        this.y = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public int M() {
        return this.f6447g;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void r(int i2) {
        this.f6447g = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public n N() {
        return this.f6450j;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void a(n nVar) {
        this.f6450j = nVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public n O() {
        return this.f6451k;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void b(n nVar) {
        this.f6451k = nVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public String P() {
        return this.f6452l;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void l(String str) {
        this.f6452l = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public List<n> Q() {
        return this.f6443c;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void c(n nVar) {
        this.f6443c.add(nVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public String R() {
        return this.f6453m;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void m(String str) {
        this.f6453m = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public List<String> S() {
        return this.f6454n;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public List<String> T() {
        return this.f6455o;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public List<String> U() {
        return this.f6444d;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public String V() {
        return this.f6456p;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void n(String str) {
        this.f6456p = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public String W() {
        return this.f6457q;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void o(String str) {
        this.f6457q = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public String X() {
        if (!TextUtils.isEmpty(this.f6458r)) {
            return this.f6458r;
        }
        Context a2 = com.bytedance.sdk.openadsdk.core.o.a();
        int M = M();
        if (M == 2 || M == 3) {
            if (a2 != null) {
                return com.bytedance.sdk.component.utils.s.a(a2, "tt_video_mobile_go_detail");
            }
            return this.f6458r;
        }
        if (M != 4) {
            return this.f6458r;
        }
        if (a2 != null) {
            return com.bytedance.sdk.component.utils.s.a(a2, "tt_video_download_apk");
        }
        return this.f6458r;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void p(String str) {
        this.f6458r = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public String Y() {
        return this.u;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void q(String str) {
        this.u = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public String Z() {
        return this.z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void r(String str) {
        this.z = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public c aa() {
        return this.v;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void a(c cVar) {
        this.v = cVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public j ab() {
        return this.w;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void a(j jVar) {
        this.w = jVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public String ac() {
        return this.A;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void s(String str) {
        this.A = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public int ad() {
        return this.x;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void s(int i2) {
        this.x = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public List<FilterWord> ae() {
        return this.f6445e;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void a(FilterWord filterWord) {
        this.f6445e.add(filterWord);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public String af() {
        return this.al;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void t(String str) {
        this.al = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public long ag() {
        return this.F;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void b(long j2) {
        this.F = j2;
    }

    public int bD() {
        return this.G;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void t(int i2) {
        this.G = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public boolean ah() {
        return this.P;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void d(boolean z) {
        this.P = z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public Map<String, Object> ai() {
        return this.R;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void a(Map<String, Object> map) {
        this.R = map;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public JSONObject aj() {
        return this.ah;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void b(JSONObject jSONObject) {
        this.ah = jSONObject;
    }

    public String bE() {
        return this.ad;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void u(String str) {
        this.ad = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public int ak() {
        if (this.an != 2) {
            this.an = 1;
        }
        return this.an;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void u(int i2) {
        this.an = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public float al() {
        if (this.ao <= 0.0f) {
            this.ao = 100.0f;
        }
        return (this.ao * 1000.0f) / 1000.0f;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void a(float f2) {
        this.ao = f2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public boolean am() {
        if (this.f6443c.isEmpty()) {
            return false;
        }
        if (this.x == 4 && this.f6443c.size() < 3) {
            return false;
        }
        Iterator<n> it = this.f6443c.iterator();
        while (it.hasNext()) {
            if (!it.next().e()) {
                return false;
            }
        }
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public boolean an() {
        return !at() && bF() == 1;
    }

    public int bF() {
        return this.E;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void v(int i2) {
        this.E = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void c(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.f6447g = 4;
        this.u = jSONObject.optString("id");
        this.y = jSONObject.optString("source");
        c cVar = new c();
        this.v = cVar;
        cVar.c(jSONObject.optString("pkg_name"));
        this.v.b(jSONObject.optString("name"));
        this.v.a(jSONObject.optString(DownloadModel.DOWNLOAD_URL));
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public JSONObject ao() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("interaction_type", M());
            jSONObject.put("interaction_method", p());
            jSONObject.put("target_url", P());
            jSONObject.put("app_log_url", Z());
            jSONObject.put("gecko_id", af());
            jSONObject.put("extension", ay());
            jSONObject.put("ad_id", Y());
            jSONObject.put("source", L());
            jSONObject.put("screenshot", ah());
            jSONObject.put("dislike_control", bF());
            jSONObject.put("play_bar_show_time", E());
            jSONObject.put("play_bar_style", B());
            jSONObject.put("if_block_lp", bv());
            jSONObject.put("cache_sort", bz());
            jSONObject.put("if_sp_cache", bA());
            jSONObject.put("render_control", u());
            jSONObject.put("mrc_report", this.aD);
            jSONObject.put("isMrcReportFinish", this.aE);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(a.h.G0, r());
            jSONObject2.put("other", q());
            jSONObject.put("set_click_type", jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put(CampaignEx.JSON_KEY_REWARD_NAME, s());
            jSONObject3.put(CampaignEx.JSON_KEY_REWARD_AMOUNT, t());
            jSONObject.put("reward_data", jSONObject3);
            if (!TextUtils.isEmpty(f()) && !TextUtils.isEmpty(g())) {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("adchoices_icon", f());
                jSONObject4.put("adchoices_url", g());
                jSONObject.put("dsp_adchoices", jSONObject4);
            }
            n N = N();
            if (N != null && !TextUtils.isEmpty(N.a())) {
                JSONObject jSONObject5 = new JSONObject();
                jSONObject5.put("url", N.a());
                jSONObject5.put("height", N.c());
                jSONObject5.put("width", N.b());
                jSONObject.put("icon", jSONObject5);
            }
            n O = O();
            if (O != null && !TextUtils.isEmpty(O.a())) {
                JSONObject jSONObject6 = new JSONObject();
                jSONObject6.put("url", O.a());
                jSONObject6.put("height", O.c());
                jSONObject6.put("width", O.b());
                jSONObject.put("cover_image", jSONObject6);
            }
            Object aj = aj();
            if (aj != null) {
                jSONObject.put("session_params", aj);
            }
            h C = C();
            if (C != null) {
                JSONObject jSONObject7 = new JSONObject();
                jSONObject7.put("click_upper_content_area", C.f6285a);
                jSONObject7.put("click_upper_non_content_area", C.f6286b);
                jSONObject7.put("click_lower_content_area", C.f6287c);
                jSONObject7.put("click_lower_non_content_area", C.f6288d);
                jSONObject7.put("click_button_area", C.f6289e);
                jSONObject7.put("click_video_area", C.f6290f);
                jSONObject.put("click_area", jSONObject7);
            }
            AdSlot D = D();
            if (D != null) {
                jSONObject.put("adslot", D.toJsonObj());
            }
            List<n> Q = Q();
            if (Q != null) {
                JSONArray jSONArray = new JSONArray();
                for (n nVar : Q) {
                    JSONObject jSONObject8 = new JSONObject();
                    jSONObject8.put("url", nVar.a());
                    jSONObject8.put("height", nVar.c());
                    jSONObject8.put("width", nVar.b());
                    jSONObject8.put("image_preview", nVar.f());
                    jSONObject8.put("image_key", nVar.g());
                    jSONArray.put(jSONObject8);
                }
                jSONObject.put(IConstants.IMAGE, jSONArray);
            }
            List<String> S = S();
            if (S != null) {
                JSONArray jSONArray2 = new JSONArray();
                Iterator<String> it = S.iterator();
                while (it.hasNext()) {
                    jSONArray2.put(it.next());
                }
                jSONObject.put("show_url", jSONArray2);
            }
            List<String> T = T();
            if (T != null) {
                JSONArray jSONArray3 = new JSONArray();
                Iterator<String> it2 = T.iterator();
                while (it2.hasNext()) {
                    jSONArray3.put(it2.next());
                }
                jSONObject.put(CampaignEx.JSON_KEY_CLICK_URL, jSONArray3);
            }
            List<String> U = U();
            if (U != null) {
                JSONArray jSONArray4 = new JSONArray();
                Iterator<String> it3 = U.iterator();
                while (it3.hasNext()) {
                    jSONArray4.put(it3.next());
                }
                jSONObject.put("play_start", jSONArray4);
            }
            jSONObject.put("phone_num", R());
            jSONObject.put("title", V());
            jSONObject.put("description", W());
            jSONObject.put(ApsMetricsDataMap.APSMETRICS_FIELD_EXTRAATTRS, ac());
            jSONObject.put("image_mode", ad());
            jSONObject.put("cover_click_area", bB());
            jSONObject.put("intercept_flag", by());
            jSONObject.put("button_text", X());
            jSONObject.put("ad_logo", bx());
            jSONObject.put("video_adaptation", A());
            jSONObject.put("feed_video_opentype", w());
            jSONObject.put("orientation", ak());
            jSONObject.put("aspect_ratio", al());
            c aa = aa();
            if (aa != null) {
                JSONObject jSONObject9 = new JSONObject();
                jSONObject9.put("app_name", aa.b());
                jSONObject9.put("package_name", aa.c());
                jSONObject9.put(DownloadModel.DOWNLOAD_URL, aa.a());
                jSONObject9.put("score", aa.d());
                jSONObject9.put("comment_num", aa.e());
                jSONObject9.put(CampaignEx.JSON_KEY_APP_SIZE, aa.f());
                jSONObject.put(MBridgeConstans.DYNAMIC_VIEW_WX_APP, jSONObject9);
            }
            j ab = ab();
            if (ab != null) {
                JSONObject jSONObject10 = new JSONObject();
                jSONObject10.put("deeplink_url", ab.a());
                jSONObject10.put("fallback_url", ab.b());
                jSONObject10.put("fallback_type", ab.c());
                jSONObject.put(CampaignEx.JSON_KEY_DEEP_LINK_URL, jSONObject10);
            }
            List<FilterWord> ae = ae();
            if (ae != null) {
                JSONArray jSONArray5 = new JSONArray();
                Iterator<FilterWord> it4 = ae.iterator();
                while (it4.hasNext()) {
                    JSONObject b2 = b(it4.next());
                    if (b2 != null) {
                        jSONArray5.put(b2);
                    }
                }
                jSONObject.put("filter_words", jSONArray5);
            }
            n().a(jSONObject);
            jSONObject.put("count_down", bD());
            jSONObject.put("expiration_time", ag());
            com.bykv.vk.openvk.component.video.api.c.b aM = aM();
            if (aM != null) {
                jSONObject.put("video", aM.r());
            }
            com.bykv.vk.openvk.component.video.api.c.b aN = aN();
            if (aN != null) {
                jSONObject.put("h265_video", aN.r());
            }
            jSONObject.put("video_encode_type", aL());
            JSONObject jSONObject11 = new JSONObject();
            jSONObject11.put("if_send_click", J());
            jSONObject.put("download_conf", jSONObject11);
            if (ai() != null) {
                JSONObject jSONObject12 = new JSONObject();
                Set<Map.Entry<String, Object>> entrySet = ai().entrySet();
                if (!entrySet.isEmpty()) {
                    for (Map.Entry<String, Object> entry : entrySet) {
                        jSONObject12.put(entry.getKey(), entry.getValue());
                    }
                }
                jSONObject.put("media_ext", jSONObject12);
            }
            q.a I = I();
            if (I != null) {
                JSONObject jSONObject13 = new JSONObject();
                jSONObject13.put("id", I.e());
                jSONObject13.put("md5", I.f());
                jSONObject13.put("url", I.g());
                jSONObject13.put("data", I.h());
                jSONObject13.put("diff_data", I.i());
                jSONObject13.put("version", I.d());
                jSONObject13.put("dynamic_creative", I.j());
                jSONObject.put("tpl_info", jSONObject13);
            }
            jSONObject.put("creative_extra", F());
            jSONObject.put("market_url", bE());
            jSONObject.put("auction_price", z());
            jSONObject.put("ad_info", bw());
            jSONObject.put("is_package_open", ap());
            jSONObject.put("playable_duration_time", aq());
            jSONObject.put("playable_endcard_close_time", ar());
            jSONObject.put("endcard_close_time", as());
            JSONObject jSONObject14 = new JSONObject();
            jSONObject14.put("render_sequence", x());
            jSONObject14.put("backup_render_control", y());
            jSONObject14.put("reserve_time", aC());
            jSONObject14.put("render_thread", aD());
            jSONObject.put("render", jSONObject14);
            if (this.ay == null) {
                p pVar = new p();
                this.ay = pVar;
                pVar.a("");
                this.ay.a(10L);
                this.ay.b(20L);
            }
            JSONObject jSONObject15 = new JSONObject();
            jSONObject15.put("onlylp_loading_maxtime", this.ay.a());
            jSONObject15.put("straight_lp_showtime", this.ay.b());
            jSONObject15.put("loading_text", this.ay.c());
            jSONObject.put("interaction_method_params", jSONObject15);
            JSONObject jSONObject16 = new JSONObject();
            jSONObject16.put("splash_clickarea", k());
            jSONObject16.put("splash_layout_id", l());
            jSONObject16.put("load_wait_time", m());
            jSONObject.put("splash_control", jSONObject16);
            if (av()) {
                jSONObject.put("dsp_html", this.aB);
            }
            if (at()) {
                jSONObject.put("vast_json", this.aA.j());
            }
            jSONObject.put("dsp_material_type", be());
            JSONObject jSONObject17 = new JSONObject();
            jSONObject17.put("loading_landingpage_type", aE());
            String[] strArr = this.aL;
            if (strArr != null && strArr.length > 0) {
                JSONArray jSONArray6 = new JSONArray();
                for (String str : this.aL) {
                    jSONArray6.put(str);
                }
                jSONObject17.put("landingpage_text", jSONArray6);
            }
            jSONObject.put("loading_page", jSONObject17);
            jSONObject.put("deep_link_appname", this.f6459s);
            jSONObject.put("landing_page_download_clicktype", this.t);
            l lVar = this.aM;
            if (lVar != null) {
                jSONObject.put("dsp_style", lVar.e());
            }
            jSONObject.put("jump_probability", this.aT);
            jSONObject.put("identificationOverlayContent", this.aU);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private JSONObject b(FilterWord filterWord) {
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
                        jSONArray.put(b(it.next()));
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

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public int ap() {
        return this.aq;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void w(int i2) {
        this.aq = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public int aq() {
        int i2 = this.ar;
        if (i2 > 0) {
            return i2;
        }
        return 20;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void x(int i2) {
        this.ar = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public int ar() {
        return this.as;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void y(int i2) {
        this.as = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public int as() {
        return this.at;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void z(int i2) {
        this.at = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public boolean at() {
        int i2 = this.aS;
        return (i2 == 1 || i2 == 3) && au() != null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public com.bytedance.sdk.openadsdk.core.g.a au() {
        return this.aA;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void a(com.bytedance.sdk.openadsdk.core.g.a aVar) {
        this.aA = aVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public boolean av() {
        return this.aS == 2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public String aw() {
        return this.aB;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void v(String str) {
        this.aB = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public int ax() {
        JSONObject jSONObject = this.aC;
        if (jSONObject != null) {
            return jSONObject.optInt("easy_playable_skip_duration", 0);
        }
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public JSONObject ay() {
        return this.aC;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void d(JSONObject jSONObject) {
        this.aC = jSONObject;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public boolean az() {
        return this.aD == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void A(int i2) {
        this.aD = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void aA() {
        this.aE = true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public boolean aB() {
        return this.aE;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public int aC() {
        return this.aI;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void B(int i2) {
        this.aI = Math.max(0, i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public int aD() {
        return this.aJ;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void C(int i2) {
        this.aJ = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public int aE() {
        return this.aK;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void D(int i2) {
        this.aK = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public String aF() {
        String V = V();
        return (aa() == null || TextUtils.isEmpty(aa().b())) ? V : aa().b();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public String[] aG() {
        String[] strArr = this.aL;
        return ((strArr == null || strArr.length <= 0) && !TextUtils.isEmpty(V())) ? new String[]{V()} : this.aL;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void a(String[] strArr) {
        this.aL = strArr;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void a(l lVar) {
        this.aM = lVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public l aH() {
        return this.aM;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void E(int i2) {
        this.O = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public int aI() {
        return this.O;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public com.bytedance.sdk.component.widget.b.a aJ() {
        com.bytedance.sdk.component.widget.b.a aVar = new com.bytedance.sdk.component.widget.b.a();
        aVar.a(this.Q);
        aVar.b(this.u);
        aVar.a(ac());
        return aVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public int aK() {
        return this.aw;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void F(int i2) {
        this.aw = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public int aL() {
        return this.ax;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void G(int i2) {
        this.ax = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public com.bykv.vk.openvk.component.video.api.c.b aM() {
        return this.K;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void b(com.bykv.vk.openvk.component.video.api.c.b bVar) {
        this.K = bVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public com.bykv.vk.openvk.component.video.api.c.b aN() {
        return this.J;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void c(com.bykv.vk.openvk.component.video.api.c.b bVar) {
        this.J = bVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public String aO() {
        return this.f6459s;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void w(String str) {
        this.f6459s = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public int aP() {
        return this.t;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void H(int i2) {
        this.t = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public boolean aQ() {
        com.bykv.vk.openvk.component.video.api.c.b bVar = this.I;
        return bVar == null || bVar.s() != 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public JSONObject aR() {
        if (this.U == null) {
            try {
                if (!TextUtils.isEmpty(this.A)) {
                    this.U = new JSONObject(this.A);
                }
            } catch (JSONException e2) {
                com.bytedance.sdk.component.utils.l.e("MaterialMeta", e2.getMessage());
            }
        }
        return this.U;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public int aS() {
        if (this.aF < 0) {
            JSONObject aR = aR();
            if (aR != null) {
                this.aF = aR.optInt("ad_slot_type", 0);
            } else {
                this.aF = 0;
            }
        }
        return this.aF;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public int aT() {
        return this.aF;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public long aU() {
        if (this.aG < 0) {
            JSONObject aR = aR();
            if (aR != null) {
                this.aG = aR.optLong("ad_id", 0L);
            } else {
                this.aG = 0L;
            }
        }
        return this.aG;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public boolean aV() {
        return aS() == 3 || aS() == 4;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public boolean aW() {
        return aS() == 7;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public boolean aX() {
        return aS() == 8;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public boolean aY() {
        return aS() == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public int aZ() {
        JSONObject aR = aR();
        if (aR != null) {
            return aR.optInt("rit", 0);
        }
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public double ba() {
        return e(aR());
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public String x(String str) {
        JSONObject aR = aR();
        return aR != null ? aR.optString("rit", str) : str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public String bb() {
        c aa = aa();
        if (aa == null || TextUtils.isEmpty(aa.a())) {
            return null;
        }
        return aa.a();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public String bc() {
        JSONObject aR;
        String str = this.aH;
        if (TextUtils.isEmpty(str) && (aR = aR()) != null) {
            str = aR.optString("req_id", "");
            A(str);
        }
        return str == null ? "" : str;
    }

    public void A(String str) {
        this.aH = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public boolean bd() {
        return D() != null && D().getDurationSlotType() == 8 && av();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public int be() {
        return this.aS;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void I(int i2) {
        this.aS = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public boolean bf() {
        int i2 = this.f6448h;
        return (i2 == 2 || i2 == 1) && 3 == this.f6447g;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public boolean bg() {
        l lVar;
        return at() && !bj() && (lVar = this.aM) != null && lVar.a() == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public boolean bh() {
        int i2;
        if (bj()) {
            return false;
        }
        int nextInt = new Random().nextInt(100);
        if (at()) {
            l lVar = this.aM;
            if (lVar != null) {
                i2 = lVar.b();
            }
            i2 = 0;
        } else {
            if (!t.b(this)) {
                i2 = this.aT;
            }
            i2 = 0;
        }
        return nextInt < i2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public boolean bi() {
        if (!at() || bj()) {
            return false;
        }
        int nextInt = new Random().nextInt(100);
        l lVar = this.aM;
        return lVar != null && nextInt < lVar.c();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public boolean bj() {
        return this.f6446f.f7664a > 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public ab bk() {
        return this.f6446f;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void bl() {
        this.f6446f.d();
        f(false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public long bm() {
        return this.f6442b;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void c(long j2) {
        this.f6442b = j2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public boolean bn() {
        return this.f6441a;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void e(boolean z) {
        this.f6441a = z;
    }
}
