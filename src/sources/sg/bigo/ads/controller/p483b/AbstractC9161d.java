package sg.bigo.ads.controller.p483b;

import android.content.Context;
import android.os.Parcel;
import android.text.TextUtils;
import com.ironsource.mediationsdk.impressionData.ImpressionData;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import sg.bigo.ads.api.core.C9014j;
import sg.bigo.ads.api.core.C9015k;
import sg.bigo.ads.api.core.C9020p;
import sg.bigo.ads.api.core.C9021q;
import sg.bigo.ads.api.p454a.C8992b;
import sg.bigo.ads.api.p454a.InterfaceC8993c;
import sg.bigo.ads.api.p454a.InterfaceC8994d;
import sg.bigo.ads.api.p454a.InterfaceC8995e;
import sg.bigo.ads.api.p454a.InterfaceC8997g;
import sg.bigo.ads.api.p454a.InterfaceC9001k;
import sg.bigo.ads.api.p454a.InterfaceC9002l;
import sg.bigo.ads.common.AbstractC9028c;
import sg.bigo.ads.common.C9022a;
import sg.bigo.ads.common.C9075i;
import sg.bigo.ads.common.p464e.C9055b;
import sg.bigo.ads.common.p465f.C9060c;
import sg.bigo.ads.common.p466g.C9064c;
import sg.bigo.ads.common.p469j.C9078a;
import sg.bigo.ads.common.p469j.C9079b;
import sg.bigo.ads.common.utils.C9132q;
import sg.bigo.ads.common.utils.C9133r;

/* renamed from: sg.bigo.ads.controller.b.d */
/* loaded from: classes4.dex */
public abstract class AbstractC9161d extends AbstractC9028c implements InterfaceC8995e {

    /* renamed from: A */
    protected String f26702A;

    /* renamed from: B */
    protected int f26703B;

    /* renamed from: C */
    protected boolean f26704C;

    /* renamed from: D */
    protected String f26705D;

    /* renamed from: E */
    protected String f26706E;

    /* renamed from: F */
    protected C9015k f26707F;

    /* renamed from: G */
    protected InterfaceC8994d f26708G;

    /* renamed from: H */
    protected InterfaceC9001k f26709H;

    /* renamed from: I */
    protected InterfaceC9002l f26710I;

    /* renamed from: J */
    protected String f26711J;

    /* renamed from: K */
    protected Map<String, C8992b> f26712K;

    /* renamed from: L */
    protected String f26713L;

    /* renamed from: M */
    protected String f26714M;

    /* renamed from: N */
    protected C9159b f26715N;

    /* renamed from: O */
    protected int f26716O;

    /* renamed from: a */
    private final Runnable f26717a;

    /* renamed from: j */
    protected C9022a f26718j;

    /* renamed from: k */
    protected C9022a f26719k;

    /* renamed from: l */
    protected C9079b f26720l;

    /* renamed from: m */
    protected long f26721m;

    /* renamed from: n */
    protected boolean f26722n;

    /* renamed from: o */
    protected long f26723o;

    /* renamed from: p */
    protected int f26724p;

    /* renamed from: q */
    protected String f26725q;

    /* renamed from: r */
    protected String f26726r;

    /* renamed from: s */
    protected int f26727s;

    /* renamed from: t */
    protected String f26728t;

    /* renamed from: u */
    protected String f26729u;

    /* renamed from: v */
    protected String f26730v;

    /* renamed from: w */
    protected String f26731w;

    /* renamed from: x */
    protected String f26732x;

    /* renamed from: y */
    protected String f26733y;

    /* renamed from: z */
    protected String f26734z;

    public AbstractC9161d(Context context) {
        super(context);
        this.f26727s = 1;
        this.f26707F = new C9015k();
        this.f26708G = new C9014j();
        this.f26709H = new C9020p();
        this.f26710I = new C9021q();
        this.f26712K = new HashMap();
        this.f26715N = new C9159b();
        this.f26717a = new Runnable() { // from class: sg.bigo.ads.controller.b.d.3
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC9161d abstractC9161d = AbstractC9161d.this;
                abstractC9161d.f26720l = C9078a.m30523a(abstractC9161d.f26127b);
                AbstractC9161d.this.m30260a(0L);
            }
        };
    }

    /* renamed from: u */
    public static long m30875u() {
        return TimeUnit.SECONDS.toMillis(30L);
    }

    /* renamed from: A */
    public final C9022a m30876A() {
        if (this.f26718j == null) {
            this.f26718j = C9022a.f26095a;
        }
        if (this.f26718j.m30243a()) {
            C9060c.m30439a(0, new Runnable() { // from class: sg.bigo.ads.controller.b.d.1
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC9161d abstractC9161d = AbstractC9161d.this;
                    abstractC9161d.f26718j = C9064c.m30464a(abstractC9161d.f26127b);
                    AbstractC9161d.this.m30260a(0L);
                }
            });
        }
        return this.f26718j;
    }

    /* renamed from: B */
    public final C9022a m30877B() {
        if (this.f26719k == null) {
            this.f26719k = C9022a.f26095a;
        }
        if (this.f26719k.m30243a()) {
            C9060c.m30439a(0, new Runnable() { // from class: sg.bigo.ads.controller.b.d.2
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC9161d abstractC9161d = AbstractC9161d.this;
                    abstractC9161d.f26719k = C9055b.m30432a(abstractC9161d.f26127b);
                    AbstractC9161d.this.m30260a(0L);
                }
            });
        }
        return this.f26719k;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
    
        if ((java.lang.System.currentTimeMillis() - r5.f26720l.f26357h > sg.bigo.ads.common.p469j.C9079b.f26350a) != false) goto L12;
     */
    /* renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized sg.bigo.ads.common.p469j.C9079b m30878C() {
        /*
            r5 = this;
            monitor-enter(r5)
            sg.bigo.ads.common.j.b r0 = r5.f26720l     // Catch: java.lang.Throwable -> L2c
            if (r0 == 0) goto L1d
            boolean r0 = r0.f26351b     // Catch: java.lang.Throwable -> L2c
            if (r0 != 0) goto L28
            sg.bigo.ads.common.j.b r0 = r5.f26720l     // Catch: java.lang.Throwable -> L2c
            long r1 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L2c
            long r3 = r0.f26357h     // Catch: java.lang.Throwable -> L2c
            long r1 = r1 - r3
            long r3 = sg.bigo.ads.common.p469j.C9079b.f26350a     // Catch: java.lang.Throwable -> L2c
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 <= 0) goto L1a
            r0 = 1
            goto L1b
        L1a:
            r0 = 0
        L1b:
            if (r0 == 0) goto L28
        L1d:
            java.lang.Runnable r0 = r5.f26717a     // Catch: java.lang.Throwable -> L2c
            sg.bigo.ads.common.p465f.C9060c.m30441a(r0)     // Catch: java.lang.Throwable -> L2c
            java.lang.Runnable r0 = r5.f26717a     // Catch: java.lang.Throwable -> L2c
            r1 = 3
            sg.bigo.ads.common.p465f.C9060c.m30439a(r1, r0)     // Catch: java.lang.Throwable -> L2c
        L28:
            sg.bigo.ads.common.j.b r0 = r5.f26720l     // Catch: java.lang.Throwable -> L2c
            monitor-exit(r5)
            return r0
        L2c:
            r0 = move-exception
            monitor-exit(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.controller.p483b.AbstractC9161d.m30878C():sg.bigo.ads.common.j.b");
    }

    /* renamed from: D */
    public final boolean m30879D() {
        return this.f26721m != 0;
    }

    @Override // sg.bigo.ads.common.AbstractC9028c
    /* renamed from: a */
    public final String mo29439a() {
        return "bigoad_config.dat";
    }

    @Override // sg.bigo.ads.api.p454a.InterfaceC8995e
    /* renamed from: a */
    public final C8992b mo29988a(String str) {
        if (this.f26712K == null || C9132q.m30789a((CharSequence) str)) {
            return C8992b.f26023a;
        }
        C8992b c8992b = this.f26712K.get(str);
        return c8992b != null ? c8992b : C8992b.f26023a;
    }

    @Override // sg.bigo.ads.common.InterfaceC9038d
    /* renamed from: a */
    public final void mo29440a(Parcel parcel) {
        if (this.f26718j == null) {
            this.f26718j = C9022a.f26095a;
        }
        this.f26718j.mo29440a(parcel);
        if (this.f26719k == null) {
            this.f26719k = C9022a.f26095a;
        }
        this.f26719k.mo29440a(parcel);
        if (this.f26720l == null) {
            this.f26720l = new C9079b(this.f26127b);
        }
        this.f26720l.mo29440a(parcel);
        parcel.writeInt(this.f26722n ? 1 : 0);
        parcel.writeLong(this.f26723o);
        parcel.writeInt(this.f26724p);
        parcel.writeString(this.f26725q);
        parcel.writeString(this.f26726r);
        parcel.writeInt(this.f26727s);
        parcel.writeString(this.f26728t);
        parcel.writeString(this.f26729u);
        parcel.writeString(this.f26730v);
        parcel.writeString(this.f26731w);
        parcel.writeString(this.f26732x);
        parcel.writeString(this.f26733y);
        parcel.writeString(this.f26734z);
        parcel.writeString(this.f26702A);
        parcel.writeInt(this.f26703B);
        parcel.writeInt(this.f26704C ? 1 : 0);
        parcel.writeString(this.f26705D);
        parcel.writeLong(this.f26721m);
        this.f26707F.mo29440a(parcel);
        parcel.writeString(this.f26706E);
        this.f26708G.mo29440a(parcel);
        parcel.writeString(this.f26711J);
        Map<String, C8992b> map = this.f26712K;
        int size = map == null ? 0 : map.size();
        parcel.writeInt(size);
        if (size != 0) {
            for (Map.Entry<String, C8992b> entry : map.entrySet()) {
                String key = entry.getKey();
                C8992b value = entry.getValue();
                if (key == null || value == null) {
                    parcel.writeInt(0);
                } else {
                    C9075i.m30506a(parcel, value);
                    parcel.writeString(key);
                }
            }
        }
        parcel.writeString(this.f26713L);
        this.f26709H.mo29440a(parcel);
        this.f26710I.mo29440a(parcel);
        parcel.writeString(this.f26714M);
        C9075i.m30506a(parcel, this.f26715N);
        parcel.writeInt(this.f26716O);
    }

    /* renamed from: a */
    protected abstract void mo30869a(JSONObject jSONObject);

    @Override // sg.bigo.ads.common.InterfaceC9038d
    /* renamed from: b */
    public final void mo29442b(Parcel parcel) {
        this.f26718j = new C9022a(parcel);
        this.f26719k = new C9022a(parcel);
        this.f26720l = new C9079b(this.f26127b, parcel);
        this.f26722n = parcel.readInt() != 0;
        this.f26723o = parcel.readLong();
        this.f26724p = parcel.readInt();
        this.f26725q = parcel.readString();
        this.f26726r = parcel.readString();
        this.f26727s = parcel.readInt();
        this.f26728t = parcel.readString();
        this.f26729u = parcel.readString();
        this.f26730v = parcel.readString();
        this.f26731w = parcel.readString();
        this.f26732x = parcel.readString();
        this.f26733y = parcel.readString();
        this.f26734z = parcel.readString();
        this.f26702A = parcel.readString();
        this.f26703B = parcel.readInt();
        this.f26704C = parcel.readInt() != 0;
        this.f26705D = parcel.readString();
        this.f26721m = parcel.readLong();
        if (parcel.dataAvail() > 0) {
            this.f26707F.mo29442b(parcel);
        }
        if (parcel.dataAvail() > 0) {
            this.f26706E = parcel.readString();
        }
        if (parcel.dataAvail() > 0) {
            this.f26708G.mo29442b(parcel);
        }
        this.f26711J = C9075i.m30500a(parcel, "");
        this.f26712K = C9075i.m30502a(parcel, C8992b.f26024b, new HashMap());
        this.f26713L = C9075i.m30500a(parcel, "");
        if (parcel.dataAvail() > 0) {
            this.f26709H.mo29442b(parcel);
        }
        if (parcel.dataAvail() > 0) {
            this.f26710I.mo29442b(parcel);
        }
        this.f26714M = C9075i.m30500a(parcel, "");
        C9075i.m30511b(parcel, this.f26715N);
        this.f26716O = C9075i.m30498a(parcel, 0);
    }

    /* renamed from: b */
    protected abstract void mo30870b(JSONObject jSONObject);

    @Override // sg.bigo.ads.api.p454a.InterfaceC8995e
    /* renamed from: c */
    public final long mo29989c() {
        return this.f26723o;
    }

    /* renamed from: c */
    protected abstract void mo30871c(JSONObject jSONObject);

    @Override // sg.bigo.ads.api.p454a.InterfaceC8995e
    /* renamed from: d */
    public final String mo29990d() {
        return this.f26728t;
    }

    /* renamed from: d */
    protected abstract void mo30872d(JSONObject jSONObject);

    @Override // sg.bigo.ads.api.p454a.InterfaceC8995e
    /* renamed from: e */
    public final String mo29991e() {
        return this.f26729u;
    }

    /* renamed from: e */
    protected abstract void mo30873e(JSONObject jSONObject);

    /* renamed from: f */
    protected abstract void mo30874f(JSONObject jSONObject);

    @Override // sg.bigo.ads.api.p454a.InterfaceC8995e
    /* renamed from: f */
    public final boolean mo29992f() {
        return this.f26722n;
    }

    @Override // sg.bigo.ads.api.p454a.InterfaceC8995e
    /* renamed from: g */
    public final String mo29993g() {
        return this.f26725q;
    }

    /* renamed from: g */
    public final void m30880g(JSONObject jSONObject) {
        this.f26722n = jSONObject.optInt("state", 1) == 1;
        this.f26723o = jSONObject.optLong("config_id", 0L);
        this.f26724p = jSONObject.optInt("conf_interval", 3600);
        this.f26725q = jSONObject.optString("token", "");
        this.f26726r = jSONObject.optString("anti_ban", "");
        this.f26727s = jSONObject.optInt("config_strategy", 1);
        this.f26728t = jSONObject.optString("abflags", "");
        this.f26729u = jSONObject.optString(ImpressionData.IMPRESSION_DATA_KEY_COUNTRY, "");
        this.f26714M = jSONObject.optString("req_country", "");
        this.f26716O = jSONObject.optInt("app_flag", 0);
        JSONObject optJSONObject = jSONObject.optJSONObject("creatives");
        if (optJSONObject != null) {
            this.f26730v = optJSONObject.toString();
        } else {
            this.f26730v = "";
        }
        JSONObject optJSONObject2 = jSONObject.optJSONObject("track");
        if (optJSONObject2 != null) {
            this.f26731w = optJSONObject2.toString();
        } else {
            this.f26731w = "";
        }
        JSONObject optJSONObject3 = jSONObject.optJSONObject("cb");
        if (optJSONObject3 != null) {
            this.f26732x = optJSONObject3.toString();
        } else {
            this.f26732x = "";
        }
        JSONObject optJSONObject4 = jSONObject.optJSONObject("report");
        if (optJSONObject4 != null) {
            this.f26733y = optJSONObject4.toString();
        } else {
            this.f26733y = "";
        }
        JSONObject optJSONObject5 = jSONObject.optJSONObject("app_chk");
        if (optJSONObject5 != null) {
            this.f26734z = optJSONObject5.toString();
        } else {
            this.f26734z = "";
        }
        JSONObject optJSONObject6 = jSONObject.optJSONObject("u_running_lock");
        if (optJSONObject6 != null) {
            this.f26713L = optJSONObject6.toString();
        } else {
            this.f26713L = "";
        }
        String optString = jSONObject.optString("uid", "");
        if (!TextUtils.isEmpty(optString)) {
            this.f26702A = optString;
        }
        int optInt = jSONObject.optInt("concurrent_req_num", 3);
        this.f26703B = optInt;
        if (optInt <= 0) {
            this.f26703B = Integer.MAX_VALUE;
        }
        this.f26704C = jSONObject.optInt("neg_feedback", 1) == 1;
        this.f26705D = jSONObject.optString("om_js_url", "");
        this.f26706E = jSONObject.optString("banner_js_url", "");
        this.f26708G.mo29984a(jSONObject.optJSONObject("free_material"));
        this.f26709H.mo30031a(jSONObject.optJSONObject("u_running_conf"));
        this.f26710I.mo30035a(jSONObject.optJSONObject("u_running_inf"));
        this.f26707F.f26081a = jSONObject.optLong("global_switch", 0L);
        this.f26711J = jSONObject.optString("sdk_report_url");
        C9159b c9159b = this.f26715N;
        String optString2 = jSONObject.optString("ad_fill_strategy");
        if (!TextUtils.isEmpty(optString2)) {
            try {
                JSONObject jSONObject2 = new JSONObject(optString2);
                c9159b.f26689a = jSONObject2.optInt(CampaignEx.JSON_KEY_VIDEO_RESOLUTION, 0);
                c9159b.f26690b = jSONObject2.optString("white_dsp", "");
                c9159b.f26691c = jSONObject2.optString("black_dsp", "");
                c9159b.f26692d = jSONObject2.optInt("int_time", 0);
                c9159b.f26693e = jSONObject2.optInt("rew_time", 0);
                c9159b.f26694f = jSONObject2.optInt("spl_time", 0);
                c9159b.f26695g = jSONObject2.optInt("nat_time", 0);
            } catch (JSONException unused) {
            }
        }
        String optString3 = jSONObject.optString("global_conf");
        JSONArray jSONArray = null;
        try {
            if (!C9132q.m30789a((CharSequence) optString3)) {
                jSONArray = new JSONArray(optString3);
            }
        } catch (JSONException unused2) {
        }
        HashMap hashMap = new HashMap();
        for (int i2 = 0; jSONArray != null && i2 < jSONArray.length(); i2++) {
            JSONObject optJSONObject7 = jSONArray.optJSONObject(i2);
            if (optJSONObject7 != null) {
                String optString4 = optJSONObject7.optString(C7198a.h.f17580W);
                if (!C9132q.m30789a((CharSequence) optString4)) {
                    hashMap.put(optString4, new C8992b(optJSONObject7.optString("value", "")));
                }
            }
        }
        this.f26712K = hashMap;
        mo30869a(optJSONObject2);
        mo30870b(optJSONObject);
        mo30871c(optJSONObject4);
        mo30872d(optJSONObject3);
        mo30873e(optJSONObject5);
        mo30874f(optJSONObject6);
        this.f26721m = C9133r.m30800b() / 1000;
    }

    @Override // sg.bigo.ads.api.p454a.InterfaceC8995e
    /* renamed from: i */
    public final InterfaceC8997g mo29995i() {
        return this.f26707F;
    }

    @Override // sg.bigo.ads.api.p454a.InterfaceC8995e
    /* renamed from: j */
    public final String mo29996j() {
        return this.f26706E;
    }

    @Override // sg.bigo.ads.api.p454a.InterfaceC8995e
    /* renamed from: k */
    public final InterfaceC8994d mo29997k() {
        return this.f26708G;
    }

    @Override // sg.bigo.ads.api.p454a.InterfaceC8995e
    /* renamed from: l */
    public final String mo29998l() {
        return this.f26711J;
    }

    @Override // sg.bigo.ads.api.p454a.InterfaceC8995e
    /* renamed from: m */
    public final InterfaceC8993c mo29999m() {
        return this.f26715N;
    }

    @Override // sg.bigo.ads.api.p454a.InterfaceC8995e
    /* renamed from: n */
    public final int mo30000n() {
        return this.f26716O;
    }

    /* renamed from: r */
    public final void m30881r() {
        m30877B();
        m30876A();
        m30878C();
    }

    /* renamed from: s */
    public final int m30882s() {
        boolean z = Math.abs((C9133r.m30800b() / 1000) - this.f26721m) > ((long) this.f26724p);
        return this.f26727s == 0 ? z ? 4 : 5 : z ? 3 : 2;
    }

    /* renamed from: t */
    public final int m30883t() {
        return this.f26703B;
    }

    /* renamed from: v */
    public final String m30884v() {
        return this.f26702A;
    }

    /* renamed from: w */
    public final String m30885w() {
        return this.f26714M;
    }

    /* renamed from: x */
    public final String m30886x() {
        return this.f26705D;
    }

    /* renamed from: y */
    public final InterfaceC9001k m30887y() {
        return this.f26709H;
    }

    /* renamed from: z */
    public final InterfaceC9002l m30888z() {
        return this.f26710I;
    }
}
