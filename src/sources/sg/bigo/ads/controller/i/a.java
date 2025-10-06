package sg.bigo.ads.controller.i;

import android.os.SystemClock;
import android.text.TextUtils;
import com.ironsource.mediationsdk.impressionData.ImpressionData;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.interstitial.view.MBInterstitialActivity;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import org.json.JSONException;
import org.json.JSONObject;
import sg.bigo.ads.BigoAdSdk;
import sg.bigo.ads.common.l.a;
import sg.bigo.ads.common.utils.q;

/* loaded from: classes4.dex */
public abstract class a<T extends sg.bigo.ads.common.l.a> {

    /* renamed from: a, reason: collision with root package name */
    protected final int f19229a;

    /* renamed from: b, reason: collision with root package name */
    protected final sg.bigo.ads.common.e f19230b;

    /* renamed from: c, reason: collision with root package name */
    protected final sg.bigo.ads.controller.a.b f19231c;

    /* renamed from: d, reason: collision with root package name */
    protected final long f19232d;

    /* renamed from: e, reason: collision with root package name */
    protected final String f19233e;

    /* renamed from: f, reason: collision with root package name */
    protected final String f19234f;

    /* renamed from: g, reason: collision with root package name */
    protected final String f19235g;

    /* renamed from: h, reason: collision with root package name */
    private final sg.bigo.ads.common.l.b<sg.bigo.ads.common.l.b.b, sg.bigo.ads.common.l.c.d> f19236h;

    /* renamed from: sg.bigo.ads.controller.i.a$a, reason: collision with other inner class name */
    static class C0359a extends sg.bigo.ads.common.l.b.b<sg.bigo.ads.controller.a.e> {

        /* renamed from: k, reason: collision with root package name */
        private final long f19246k;

        public C0359a(int i2, sg.bigo.ads.controller.a.e eVar, long j2) {
            super(i2, eVar);
            this.f19246k = j2;
        }

        @Override // sg.bigo.ads.common.l.b.c
        public final void g() {
            super.g();
            sg.bigo.ads.controller.a.e eVar = (sg.bigo.ads.controller.a.e) this.f18630f;
            HashMap hashMap = new HashMap();
            hashMap.put("pre_host", eVar.e());
            hashMap.put("host_cfg_clear", Integer.valueOf(eVar.f18882b ? 1 : 0));
            hashMap.put("host_src", eVar.f18883c);
            sg.bigo.ads.controller.a.i iVar = eVar.f18881a;
            if (iVar != null) {
                hashMap.put("host_type", Integer.valueOf(iVar.b()));
            }
            a(hashMap);
            long j2 = this.f19246k;
            if (j2 <= 0 || !eVar.f18885e.compareAndSet(false, true)) {
                return;
            }
            sg.bigo.ads.common.f.c.a(3, eVar.f18886f, j2);
        }
    }

    public interface b {
        void a(String str, Object obj);
    }

    public a(sg.bigo.ads.common.e eVar, sg.bigo.ads.controller.a.b bVar) {
        this(eVar, bVar, MBInterstitialActivity.WEB_LOAD_TIME);
    }

    public a(sg.bigo.ads.common.e eVar, sg.bigo.ads.controller.a.b bVar, long j2) {
        this.f19236h = new sg.bigo.ads.common.l.b<sg.bigo.ads.common.l.b.b, sg.bigo.ads.common.l.c.d>() { // from class: sg.bigo.ads.controller.i.a.1

            /* renamed from: b, reason: collision with root package name */
            private long f19238b = -1;

            /* renamed from: d, reason: collision with root package name */
            private boolean f19239d = false;

            @Override // sg.bigo.ads.common.l.b
            public final /* synthetic */ sg.bigo.ads.common.l.c.d a(sg.bigo.ads.common.l.c.a aVar) {
                return new sg.bigo.ads.common.l.c.d(aVar);
            }

            @Override // sg.bigo.ads.common.l.b
            public final /* synthetic */ void a(sg.bigo.ads.common.l.b.b bVar2) {
                super.a((AnonymousClass1) bVar2);
                this.f19238b = SystemClock.elapsedRealtime();
                this.f19239d = sg.bigo.ads.common.b.c.c();
            }

            @Override // sg.bigo.ads.common.l.b
            public final /* synthetic */ void a(sg.bigo.ads.common.l.b.b bVar2, sg.bigo.ads.common.l.c.d dVar) {
                sg.bigo.ads.common.l.b.b bVar3 = bVar2;
                sg.bigo.ads.common.l.c.d dVar2 = dVar;
                if (a.this.g()) {
                    sg.bigo.ads.core.d.a.a(bVar3.f(), true, this.f19238b > 0 ? SystemClock.elapsedRealtime() - this.f19238b : 0L, dVar2.f18646a.f18638a, "", this.f19239d, bVar3.e(), a.this.f19233e, a.this.f19234f, a.this.f19235g, a.this.f19230b == null ? null : a.this.f19230b.Z());
                }
                sg.bigo.ads.controller.j.a aVar = new sg.bigo.ads.controller.j.a(dVar2.a());
                if (aVar.a()) {
                    a.this.a(bVar3.f(), aVar.f19264c, aVar.f19265d);
                } else {
                    a.this.a(bVar3.f(), 1005, aVar.f19262a, aVar.f19263b, aVar.f19265d);
                }
                a.a(a.this, sg.bigo.ads.common.utils.l.a(aVar.f19265d, "host_cfg"), bVar3.f(), this.f19238b);
            }

            @Override // sg.bigo.ads.common.l.b
            public final /* synthetic */ void a(sg.bigo.ads.common.l.b.b bVar2, sg.bigo.ads.common.l.h hVar) {
                String str;
                sg.bigo.ads.common.l.b.b bVar3 = bVar2;
                if (a.this.g()) {
                    long elapsedRealtime = this.f19238b > 0 ? SystemClock.elapsedRealtime() - this.f19238b : 0L;
                    String f2 = bVar3.f();
                    if (hVar.f18655a == 900) {
                        f2 = "https://invalid.url";
                    }
                    sg.bigo.ads.core.d.a.a(f2, false, elapsedRealtime, hVar.f18655a, hVar.getMessage(), this.f19239d, bVar3.e(), a.this.f19233e, a.this.f19234f, a.this.f19235g, a.this.f19230b == null ? null : a.this.f19230b.Z());
                }
                if (hVar.f18655a == 701 || hVar.f18655a == 702) {
                    str = "Request timeout.";
                } else {
                    str = "(" + hVar.f18655a + ") " + hVar.getMessage();
                }
                a.this.a(bVar3.f(), 1003, hVar.f18655a, str, null);
                a.this.a(bVar3.f());
            }
        };
        this.f19229a = sg.bigo.ads.common.p.a.a();
        this.f19230b = eVar;
        this.f19231c = bVar;
        this.f19232d = j2;
        this.f19233e = eVar.S();
        this.f19234f = eVar.T();
        this.f19235g = eVar.U();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        if (this.f19231c == null || !h()) {
            return;
        }
        this.f19231c.a(100L, str);
    }

    static /* synthetic */ void a(a aVar, final String str, final String str2, final long j2) {
        if (aVar.f19231c != null) {
            if (TextUtils.isEmpty(str)) {
                aVar.a(str2);
            } else {
                sg.bigo.ads.common.f.c.a(3, new Runnable() { // from class: sg.bigo.ads.controller.i.a.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (a.this.f19231c == null || a.this.f19231c.a(str, str2, j2, a.this.g()).f18901d == 0) {
                            return;
                        }
                        a.this.a(str2);
                    }
                });
            }
        }
    }

    public final int a() {
        return this.f19229a;
    }

    protected StringBuilder a(long j2, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(q.a(this.f19230b.a()));
        sb.append(",");
        sb.append(q.a(this.f19230b.b()));
        sb.append(",");
        sb.append(q.a(this.f19230b.c()));
        sb.append(",");
        sb.append(this.f19230b.d());
        sb.append(",");
        sb.append(q.a(this.f19230b.i()));
        sb.append(",");
        sb.append(q.a(this.f19230b.j()));
        sb.append(",");
        sb.append(q.a(this.f19230b.A()));
        sb.append(",40102,");
        sb.append(j2);
        sb.append(",");
        sb.append(q.a(this.f19230b.C()));
        sb.append(",");
        sb.append(q.a(this.f19230b.D()));
        sb.append(",");
        sb.append(q.a(this.f19230b.E()));
        sb.append(",");
        sb.append(q.a(this.f19230b.I()));
        sb.append(",");
        sb.append(q.a(str));
        return sb;
    }

    protected abstract void a(int i2, int i3, String str);

    protected void a(String str, int i2, int i3, String str2, Map<String, Object> map) {
        a(i2, i3, str2);
    }

    protected void a(String str, String str2, Map<String, Object> map) {
        a(str2, map);
    }

    protected abstract void a(String str, Map<String, Object> map);

    protected abstract void a(b bVar);

    public final void b() {
        final JSONObject jSONObject;
        T f2 = f();
        sg.bigo.ads.common.l.b.b c0359a = f2 instanceof sg.bigo.ads.controller.a.e ? new C0359a(this.f19229a, (sg.bigo.ads.controller.a.e) f2, e()) : new sg.bigo.ads.common.l.b.b(this.f19229a, f2);
        if (sg.bigo.ads.common.o.a.p()) {
            this.f19236h.a((sg.bigo.ads.common.l.b<sg.bigo.ads.common.l.b.b, sg.bigo.ads.common.l.c.d>) c0359a, new sg.bigo.ads.common.l.h(800, "Missing user consent."));
            return;
        }
        try {
            jSONObject = new JSONObject();
            jSONObject.putOpt(MBridgeConstans.APP_KEY, q.a(this.f19230b.a()));
            jSONObject.putOpt("pkg_name", q.a(this.f19230b.b()));
            jSONObject.putOpt("pkg_ver", q.a(this.f19230b.c()));
            jSONObject.putOpt("pkg_vc", Integer.valueOf(this.f19230b.d()));
            jSONObject.putOpt("pkg_ch", this.f19230b.e());
            jSONObject.putOpt("os", q.a(this.f19230b.i()));
            jSONObject.putOpt("os_ver", q.a(this.f19230b.j()));
            jSONObject.putOpt("os_lang", this.f19230b.k());
            jSONObject.putOpt("vendor", this.f19230b.l());
            jSONObject.putOpt("model", this.f19230b.m());
            jSONObject.putOpt("isp", this.f19230b.n());
            jSONObject.putOpt("resolution", this.f19230b.o());
            jSONObject.putOpt("dpi", Integer.valueOf(this.f19230b.p()));
            jSONObject.putOpt("net", this.f19230b.q());
            jSONObject.putOpt("timezone", this.f19230b.r());
            if (this.f19230b.s()) {
                jSONObject.putOpt("ewd", String.valueOf(this.f19230b.t() ^ 3023727));
                jSONObject.putOpt("ejd", String.valueOf(this.f19230b.u() ^ 3023727));
            }
            jSONObject.putOpt(ImpressionData.IMPRESSION_DATA_KEY_COUNTRY, this.f19230b.v());
            jSONObject.putOpt("state", this.f19230b.y());
            jSONObject.putOpt("city", this.f19230b.z());
            jSONObject.putOpt("sdk_ver", q.a(this.f19230b.A()));
            jSONObject.putOpt("sdk_vc", 40102);
            jSONObject.putOpt(com.ironsource.environment.globaldata.a.v0, q.a(this.f19230b.C()));
            jSONObject.putOpt("af_id", q.a(this.f19230b.D()));
            jSONObject.putOpt("uid", q.a(this.f19230b.E()));
            long F = this.f19230b.F();
            jSONObject.putOpt("timestamp", Long.valueOf(F));
            jSONObject.putOpt("abflags", this.f19230b.G());
            jSONObject.putOpt("hw_id", q.a(this.f19230b.I()));
            jSONObject.putOpt("gg_service_ver", this.f19230b.J());
            jSONObject.putOpt("webkit_ver", this.f19230b.K());
            jSONObject.putOpt("cpu_core_num", Integer.valueOf(this.f19230b.L()));
            jSONObject.putOpt("cpu_clock_speed", Long.valueOf(this.f19230b.M()));
            jSONObject.putOpt("total_memory", Long.valueOf(this.f19230b.N()));
            jSONObject.putOpt("free_memory", Long.valueOf(this.f19230b.O()));
            jSONObject.putOpt("rom_free_in", Long.valueOf(this.f19230b.P()));
            jSONObject.putOpt("rom_free_ext", Long.valueOf(this.f19230b.Q()));
            String uuid = UUID.randomUUID().toString();
            jSONObject.putOpt("request_id", q.a(uuid));
            jSONObject.putOpt("sdk_channel", this.f19230b.ac());
            jSONObject.putOpt("gps_country", this.f19233e);
            jSONObject.putOpt("sim_country", this.f19234f);
            jSONObject.putOpt("system_country", this.f19235g);
            jSONObject.putOpt("inst_src", this.f19230b.V());
            a(new b() { // from class: sg.bigo.ads.controller.i.a.3
                @Override // sg.bigo.ads.controller.i.a.b
                public final void a(String str, Object obj) {
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    try {
                        jSONObject.putOpt(str, obj);
                    } catch (JSONException unused) {
                    }
                }
            });
            jSONObject.putOpt("sign", sg.bigo.ads.common.utils.m.a(a(F, uuid).toString()));
        } catch (JSONException unused) {
            jSONObject = null;
        }
        sg.bigo.ads.common.l.f d2 = d();
        c0359a.f18625b = jSONObject;
        c0359a.f18626c = null;
        c0359a.f18627d = d2;
        c0359a.f18632h = this.f19232d;
        c0359a.a("SDK-Version-Code", BigoAdSdk.getSDKVersion());
        c0359a.f18631g = c();
        sg.bigo.ads.common.l.b bVar = this.f19236h;
        if (bVar == null) {
            bVar = sg.bigo.ads.common.l.b.f18620c;
        }
        sg.bigo.ads.common.l.g.f18654a.a(c0359a, bVar);
    }

    protected abstract ExecutorService c();

    protected sg.bigo.ads.common.l.f d() {
        return sg.bigo.ads.common.l.b.b.f18624a;
    }

    protected long e() {
        return 0L;
    }

    protected abstract T f();

    protected boolean g() {
        return true;
    }

    protected boolean h() {
        return true;
    }
}
