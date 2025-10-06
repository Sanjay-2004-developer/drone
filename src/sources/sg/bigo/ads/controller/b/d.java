package sg.bigo.ads.controller.b;

import android.content.Context;
import android.os.Parcel;
import android.text.TextUtils;
import com.ironsource.mediationsdk.impressionData.ImpressionData;
import com.ironsource.sdk.constants.a;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import sg.bigo.ads.api.a.l;
import sg.bigo.ads.api.core.j;
import sg.bigo.ads.api.core.k;
import sg.bigo.ads.api.core.p;
import sg.bigo.ads.api.core.q;
import sg.bigo.ads.common.i;
import sg.bigo.ads.common.utils.r;

/* loaded from: classes4.dex */
public abstract class d extends sg.bigo.ads.common.c implements sg.bigo.ads.api.a.e {
    protected String A;
    protected int B;
    protected boolean C;
    protected String D;
    protected String E;
    protected k F;
    protected sg.bigo.ads.api.a.d G;
    protected sg.bigo.ads.api.a.k H;
    protected l I;
    protected String J;
    protected Map<String, sg.bigo.ads.api.a.b> K;
    protected String L;
    protected String M;
    protected b N;
    protected int O;

    /* renamed from: a, reason: collision with root package name */
    private final Runnable f18930a;

    /* renamed from: j, reason: collision with root package name */
    protected sg.bigo.ads.common.a f18931j;

    /* renamed from: k, reason: collision with root package name */
    protected sg.bigo.ads.common.a f18932k;

    /* renamed from: l, reason: collision with root package name */
    protected sg.bigo.ads.common.j.b f18933l;

    /* renamed from: m, reason: collision with root package name */
    protected long f18934m;

    /* renamed from: n, reason: collision with root package name */
    protected boolean f18935n;

    /* renamed from: o, reason: collision with root package name */
    protected long f18936o;

    /* renamed from: p, reason: collision with root package name */
    protected int f18937p;

    /* renamed from: q, reason: collision with root package name */
    protected String f18938q;

    /* renamed from: r, reason: collision with root package name */
    protected String f18939r;

    /* renamed from: s, reason: collision with root package name */
    protected int f18940s;
    protected String t;
    protected String u;
    protected String v;
    protected String w;
    protected String x;
    protected String y;
    protected String z;

    public d(Context context) {
        super(context);
        this.f18940s = 1;
        this.F = new k();
        this.G = new j();
        this.H = new p();
        this.I = new q();
        this.K = new HashMap();
        this.N = new b();
        this.f18930a = new Runnable() { // from class: sg.bigo.ads.controller.b.d.3
            @Override // java.lang.Runnable
            public final void run() {
                d dVar = d.this;
                dVar.f18933l = sg.bigo.ads.common.j.a.a(dVar.f18355b);
                d.this.a(0L);
            }
        };
    }

    public static long u() {
        return TimeUnit.SECONDS.toMillis(30L);
    }

    public final sg.bigo.ads.common.a A() {
        if (this.f18931j == null) {
            this.f18931j = sg.bigo.ads.common.a.f18323a;
        }
        if (this.f18931j.a()) {
            sg.bigo.ads.common.f.c.a(0, new Runnable() { // from class: sg.bigo.ads.controller.b.d.1
                @Override // java.lang.Runnable
                public final void run() {
                    d dVar = d.this;
                    dVar.f18931j = sg.bigo.ads.common.g.c.a(dVar.f18355b);
                    d.this.a(0L);
                }
            });
        }
        return this.f18931j;
    }

    public final sg.bigo.ads.common.a B() {
        if (this.f18932k == null) {
            this.f18932k = sg.bigo.ads.common.a.f18323a;
        }
        if (this.f18932k.a()) {
            sg.bigo.ads.common.f.c.a(0, new Runnable() { // from class: sg.bigo.ads.controller.b.d.2
                @Override // java.lang.Runnable
                public final void run() {
                    d dVar = d.this;
                    dVar.f18932k = sg.bigo.ads.common.e.b.a(dVar.f18355b);
                    d.this.a(0L);
                }
            });
        }
        return this.f18932k;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
    
        if ((java.lang.System.currentTimeMillis() - r5.f18933l.f18585h > sg.bigo.ads.common.j.b.f18578a) != false) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized sg.bigo.ads.common.j.b C() {
        /*
            r5 = this;
            monitor-enter(r5)
            sg.bigo.ads.common.j.b r0 = r5.f18933l     // Catch: java.lang.Throwable -> L2c
            if (r0 == 0) goto L1d
            boolean r0 = r0.f18579b     // Catch: java.lang.Throwable -> L2c
            if (r0 != 0) goto L28
            sg.bigo.ads.common.j.b r0 = r5.f18933l     // Catch: java.lang.Throwable -> L2c
            long r1 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L2c
            long r3 = r0.f18585h     // Catch: java.lang.Throwable -> L2c
            long r1 = r1 - r3
            long r3 = sg.bigo.ads.common.j.b.f18578a     // Catch: java.lang.Throwable -> L2c
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 <= 0) goto L1a
            r0 = 1
            goto L1b
        L1a:
            r0 = 0
        L1b:
            if (r0 == 0) goto L28
        L1d:
            java.lang.Runnable r0 = r5.f18930a     // Catch: java.lang.Throwable -> L2c
            sg.bigo.ads.common.f.c.a(r0)     // Catch: java.lang.Throwable -> L2c
            java.lang.Runnable r0 = r5.f18930a     // Catch: java.lang.Throwable -> L2c
            r1 = 3
            sg.bigo.ads.common.f.c.a(r1, r0)     // Catch: java.lang.Throwable -> L2c
        L28:
            sg.bigo.ads.common.j.b r0 = r5.f18933l     // Catch: java.lang.Throwable -> L2c
            monitor-exit(r5)
            return r0
        L2c:
            r0 = move-exception
            monitor-exit(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.controller.b.d.C():sg.bigo.ads.common.j.b");
    }

    public final boolean D() {
        return this.f18934m != 0;
    }

    @Override // sg.bigo.ads.common.c
    public final String a() {
        return "bigoad_config.dat";
    }

    @Override // sg.bigo.ads.api.a.e
    public final sg.bigo.ads.api.a.b a(String str) {
        if (this.K == null || sg.bigo.ads.common.utils.q.a((CharSequence) str)) {
            return sg.bigo.ads.api.a.b.f18252a;
        }
        sg.bigo.ads.api.a.b bVar = this.K.get(str);
        return bVar != null ? bVar : sg.bigo.ads.api.a.b.f18252a;
    }

    @Override // sg.bigo.ads.common.d
    public final void a(Parcel parcel) {
        if (this.f18931j == null) {
            this.f18931j = sg.bigo.ads.common.a.f18323a;
        }
        this.f18931j.a(parcel);
        if (this.f18932k == null) {
            this.f18932k = sg.bigo.ads.common.a.f18323a;
        }
        this.f18932k.a(parcel);
        if (this.f18933l == null) {
            this.f18933l = new sg.bigo.ads.common.j.b(this.f18355b);
        }
        this.f18933l.a(parcel);
        parcel.writeInt(this.f18935n ? 1 : 0);
        parcel.writeLong(this.f18936o);
        parcel.writeInt(this.f18937p);
        parcel.writeString(this.f18938q);
        parcel.writeString(this.f18939r);
        parcel.writeInt(this.f18940s);
        parcel.writeString(this.t);
        parcel.writeString(this.u);
        parcel.writeString(this.v);
        parcel.writeString(this.w);
        parcel.writeString(this.x);
        parcel.writeString(this.y);
        parcel.writeString(this.z);
        parcel.writeString(this.A);
        parcel.writeInt(this.B);
        parcel.writeInt(this.C ? 1 : 0);
        parcel.writeString(this.D);
        parcel.writeLong(this.f18934m);
        this.F.a(parcel);
        parcel.writeString(this.E);
        this.G.a(parcel);
        parcel.writeString(this.J);
        Map<String, sg.bigo.ads.api.a.b> map = this.K;
        int size = map == null ? 0 : map.size();
        parcel.writeInt(size);
        if (size != 0) {
            for (Map.Entry<String, sg.bigo.ads.api.a.b> entry : map.entrySet()) {
                String key = entry.getKey();
                sg.bigo.ads.api.a.b value = entry.getValue();
                if (key == null || value == null) {
                    parcel.writeInt(0);
                } else {
                    i.a(parcel, value);
                    parcel.writeString(key);
                }
            }
        }
        parcel.writeString(this.L);
        this.H.a(parcel);
        this.I.a(parcel);
        parcel.writeString(this.M);
        i.a(parcel, this.N);
        parcel.writeInt(this.O);
    }

    protected abstract void a(JSONObject jSONObject);

    @Override // sg.bigo.ads.common.d
    public final void b(Parcel parcel) {
        this.f18931j = new sg.bigo.ads.common.a(parcel);
        this.f18932k = new sg.bigo.ads.common.a(parcel);
        this.f18933l = new sg.bigo.ads.common.j.b(this.f18355b, parcel);
        this.f18935n = parcel.readInt() != 0;
        this.f18936o = parcel.readLong();
        this.f18937p = parcel.readInt();
        this.f18938q = parcel.readString();
        this.f18939r = parcel.readString();
        this.f18940s = parcel.readInt();
        this.t = parcel.readString();
        this.u = parcel.readString();
        this.v = parcel.readString();
        this.w = parcel.readString();
        this.x = parcel.readString();
        this.y = parcel.readString();
        this.z = parcel.readString();
        this.A = parcel.readString();
        this.B = parcel.readInt();
        this.C = parcel.readInt() != 0;
        this.D = parcel.readString();
        this.f18934m = parcel.readLong();
        if (parcel.dataAvail() > 0) {
            this.F.b(parcel);
        }
        if (parcel.dataAvail() > 0) {
            this.E = parcel.readString();
        }
        if (parcel.dataAvail() > 0) {
            this.G.b(parcel);
        }
        this.J = i.a(parcel, "");
        this.K = i.a(parcel, sg.bigo.ads.api.a.b.f18253b, new HashMap());
        this.L = i.a(parcel, "");
        if (parcel.dataAvail() > 0) {
            this.H.b(parcel);
        }
        if (parcel.dataAvail() > 0) {
            this.I.b(parcel);
        }
        this.M = i.a(parcel, "");
        i.b(parcel, this.N);
        this.O = i.a(parcel, 0);
    }

    protected abstract void b(JSONObject jSONObject);

    @Override // sg.bigo.ads.api.a.e
    public final long c() {
        return this.f18936o;
    }

    protected abstract void c(JSONObject jSONObject);

    @Override // sg.bigo.ads.api.a.e
    public final String d() {
        return this.t;
    }

    protected abstract void d(JSONObject jSONObject);

    @Override // sg.bigo.ads.api.a.e
    public final String e() {
        return this.u;
    }

    protected abstract void e(JSONObject jSONObject);

    protected abstract void f(JSONObject jSONObject);

    @Override // sg.bigo.ads.api.a.e
    public final boolean f() {
        return this.f18935n;
    }

    @Override // sg.bigo.ads.api.a.e
    public final String g() {
        return this.f18938q;
    }

    public final void g(JSONObject jSONObject) {
        this.f18935n = jSONObject.optInt("state", 1) == 1;
        this.f18936o = jSONObject.optLong("config_id", 0L);
        this.f18937p = jSONObject.optInt("conf_interval", 3600);
        this.f18938q = jSONObject.optString("token", "");
        this.f18939r = jSONObject.optString("anti_ban", "");
        this.f18940s = jSONObject.optInt("config_strategy", 1);
        this.t = jSONObject.optString("abflags", "");
        this.u = jSONObject.optString(ImpressionData.IMPRESSION_DATA_KEY_COUNTRY, "");
        this.M = jSONObject.optString("req_country", "");
        this.O = jSONObject.optInt("app_flag", 0);
        JSONObject optJSONObject = jSONObject.optJSONObject("creatives");
        if (optJSONObject != null) {
            this.v = optJSONObject.toString();
        } else {
            this.v = "";
        }
        JSONObject optJSONObject2 = jSONObject.optJSONObject("track");
        if (optJSONObject2 != null) {
            this.w = optJSONObject2.toString();
        } else {
            this.w = "";
        }
        JSONObject optJSONObject3 = jSONObject.optJSONObject("cb");
        if (optJSONObject3 != null) {
            this.x = optJSONObject3.toString();
        } else {
            this.x = "";
        }
        JSONObject optJSONObject4 = jSONObject.optJSONObject("report");
        if (optJSONObject4 != null) {
            this.y = optJSONObject4.toString();
        } else {
            this.y = "";
        }
        JSONObject optJSONObject5 = jSONObject.optJSONObject("app_chk");
        if (optJSONObject5 != null) {
            this.z = optJSONObject5.toString();
        } else {
            this.z = "";
        }
        JSONObject optJSONObject6 = jSONObject.optJSONObject("u_running_lock");
        if (optJSONObject6 != null) {
            this.L = optJSONObject6.toString();
        } else {
            this.L = "";
        }
        String optString = jSONObject.optString("uid", "");
        if (!TextUtils.isEmpty(optString)) {
            this.A = optString;
        }
        int optInt = jSONObject.optInt("concurrent_req_num", 3);
        this.B = optInt;
        if (optInt <= 0) {
            this.B = Integer.MAX_VALUE;
        }
        this.C = jSONObject.optInt("neg_feedback", 1) == 1;
        this.D = jSONObject.optString("om_js_url", "");
        this.E = jSONObject.optString("banner_js_url", "");
        this.G.a(jSONObject.optJSONObject("free_material"));
        this.H.a(jSONObject.optJSONObject("u_running_conf"));
        this.I.a(jSONObject.optJSONObject("u_running_inf"));
        this.F.f18309a = jSONObject.optLong("global_switch", 0L);
        this.J = jSONObject.optString("sdk_report_url");
        b bVar = this.N;
        String optString2 = jSONObject.optString("ad_fill_strategy");
        if (!TextUtils.isEmpty(optString2)) {
            try {
                JSONObject jSONObject2 = new JSONObject(optString2);
                bVar.f18917a = jSONObject2.optInt(CampaignEx.JSON_KEY_VIDEO_RESOLUTION, 0);
                bVar.f18918b = jSONObject2.optString("white_dsp", "");
                bVar.f18919c = jSONObject2.optString("black_dsp", "");
                bVar.f18920d = jSONObject2.optInt("int_time", 0);
                bVar.f18921e = jSONObject2.optInt("rew_time", 0);
                bVar.f18922f = jSONObject2.optInt("spl_time", 0);
                bVar.f18923g = jSONObject2.optInt("nat_time", 0);
            } catch (JSONException unused) {
            }
        }
        String optString3 = jSONObject.optString("global_conf");
        JSONArray jSONArray = null;
        try {
            if (!sg.bigo.ads.common.utils.q.a((CharSequence) optString3)) {
                jSONArray = new JSONArray(optString3);
            }
        } catch (JSONException unused2) {
        }
        HashMap hashMap = new HashMap();
        for (int i2 = 0; jSONArray != null && i2 < jSONArray.length(); i2++) {
            JSONObject optJSONObject7 = jSONArray.optJSONObject(i2);
            if (optJSONObject7 != null) {
                String optString4 = optJSONObject7.optString(a.h.W);
                if (!sg.bigo.ads.common.utils.q.a((CharSequence) optString4)) {
                    hashMap.put(optString4, new sg.bigo.ads.api.a.b(optJSONObject7.optString("value", "")));
                }
            }
        }
        this.K = hashMap;
        a(optJSONObject2);
        b(optJSONObject);
        c(optJSONObject4);
        d(optJSONObject3);
        e(optJSONObject5);
        f(optJSONObject6);
        this.f18934m = r.b() / 1000;
    }

    @Override // sg.bigo.ads.api.a.e
    public final sg.bigo.ads.api.a.g i() {
        return this.F;
    }

    @Override // sg.bigo.ads.api.a.e
    public final String j() {
        return this.E;
    }

    @Override // sg.bigo.ads.api.a.e
    public final sg.bigo.ads.api.a.d k() {
        return this.G;
    }

    @Override // sg.bigo.ads.api.a.e
    public final String l() {
        return this.J;
    }

    @Override // sg.bigo.ads.api.a.e
    public final sg.bigo.ads.api.a.c m() {
        return this.N;
    }

    @Override // sg.bigo.ads.api.a.e
    public final int n() {
        return this.O;
    }

    public final void r() {
        B();
        A();
        C();
    }

    public final int s() {
        boolean z = Math.abs((r.b() / 1000) - this.f18934m) > ((long) this.f18937p);
        return this.f18940s == 0 ? z ? 4 : 5 : z ? 3 : 2;
    }

    public final int t() {
        return this.B;
    }

    public final String v() {
        return this.A;
    }

    public final String w() {
        return this.M;
    }

    public final String x() {
        return this.D;
    }

    public final sg.bigo.ads.api.a.k y() {
        return this.H;
    }

    public final l z() {
        return this.I;
    }
}
