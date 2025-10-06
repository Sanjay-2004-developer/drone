package sg.bigo.ads.controller.p490i;

import android.os.SystemClock;
import android.text.TextUtils;
import com.ironsource.environment.globaldata.C6894a;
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
import sg.bigo.ads.common.InterfaceC9053e;
import sg.bigo.ads.common.p456b.C9027c;
import sg.bigo.ads.common.p465f.C9060c;
import sg.bigo.ads.common.p471l.AbstractC9087b;
import sg.bigo.ads.common.p471l.C9099f;
import sg.bigo.ads.common.p471l.C9100g;
import sg.bigo.ads.common.p471l.C9101h;
import sg.bigo.ads.common.p471l.InterfaceC9081a;
import sg.bigo.ads.common.p471l.p473b.C9089b;
import sg.bigo.ads.common.p471l.p474c.C9093a;
import sg.bigo.ads.common.p471l.p474c.C9096d;
import sg.bigo.ads.common.p477o.C9108a;
import sg.bigo.ads.common.p478p.C9111a;
import sg.bigo.ads.common.utils.C9127l;
import sg.bigo.ads.common.utils.C9128m;
import sg.bigo.ads.common.utils.C9132q;
import sg.bigo.ads.controller.p481a.C9148b;
import sg.bigo.ads.controller.p481a.C9151e;
import sg.bigo.ads.controller.p481a.C9155i;
import sg.bigo.ads.controller.p491j.C9219a;
import sg.bigo.ads.core.p498d.C9252a;

/* renamed from: sg.bigo.ads.controller.i.a */
/* loaded from: classes4.dex */
public abstract class AbstractC9206a<T extends InterfaceC9081a> {

    /* renamed from: a */
    protected final int f27093a;

    /* renamed from: b */
    protected final InterfaceC9053e f27094b;

    /* renamed from: c */
    protected final C9148b f27095c;

    /* renamed from: d */
    protected final long f27096d;

    /* renamed from: e */
    protected final String f27097e;

    /* renamed from: f */
    protected final String f27098f;

    /* renamed from: g */
    protected final String f27099g;

    /* renamed from: h */
    private final AbstractC9087b<C9089b, C9096d> f27100h;

    /* renamed from: sg.bigo.ads.controller.i.a$a */
    static class a extends C9089b<C9151e> {

        /* renamed from: k */
        private final long f27110k;

        public a(int i2, C9151e c9151e, long j2) {
            super(i2, c9151e);
            this.f27110k = j2;
        }

        @Override // sg.bigo.ads.common.p471l.p473b.AbstractC9090c
        /* renamed from: g */
        public final void mo30583g() {
            super.mo30583g();
            C9151e c9151e = (C9151e) this.f26402f;
            HashMap hashMap = new HashMap();
            hashMap.put("pre_host", c9151e.mo30540e());
            hashMap.put("host_cfg_clear", Integer.valueOf(c9151e.f26654b ? 1 : 0));
            hashMap.put("host_src", c9151e.f26655c);
            C9155i c9155i = c9151e.f26653a;
            if (c9155i != null) {
                hashMap.put("host_type", Integer.valueOf(c9155i.m30868b()));
            }
            m30574a(hashMap);
            long j2 = this.f27110k;
            if (j2 <= 0 || !c9151e.f26657e.compareAndSet(false, true)) {
                return;
            }
            C9060c.m30440a(3, c9151e.f26658f, j2);
        }
    }

    /* renamed from: sg.bigo.ads.controller.i.a$b */
    public interface b {
        /* renamed from: a */
        void mo30983a(String str, Object obj);
    }

    public AbstractC9206a(InterfaceC9053e interfaceC9053e, C9148b c9148b) {
        this(interfaceC9053e, c9148b, MBInterstitialActivity.WEB_LOAD_TIME);
    }

    public AbstractC9206a(InterfaceC9053e interfaceC9053e, C9148b c9148b, long j2) {
        this.f27100h = new AbstractC9087b<C9089b, C9096d>() { // from class: sg.bigo.ads.controller.i.a.1

            /* renamed from: b */
            private long f27102b = -1;

            /* renamed from: d */
            private boolean f27103d = false;

            @Override // sg.bigo.ads.common.p471l.AbstractC9087b
            /* renamed from: a */
            public final /* synthetic */ C9096d mo30373a(C9093a c9093a) {
                return new C9096d(c9093a);
            }

            @Override // sg.bigo.ads.common.p471l.AbstractC9087b
            /* renamed from: a */
            public final /* synthetic */ void mo30570a(C9089b c9089b) {
                super.mo30570a((AnonymousClass1) c9089b);
                this.f27102b = SystemClock.elapsedRealtime();
                this.f27103d = C9027c.m30256c();
            }

            @Override // sg.bigo.ads.common.p471l.AbstractC9087b
            /* renamed from: a */
            public final /* synthetic */ void mo30374a(C9089b c9089b, C9096d c9096d) {
                C9089b c9089b2 = c9089b;
                C9096d c9096d2 = c9096d;
                if (AbstractC9206a.this.mo30981g()) {
                    C9252a.m31125a(c9089b2.m30582f(), true, this.f27102b > 0 ? SystemClock.elapsedRealtime() - this.f27102b : 0L, c9096d2.f26418a.f26410a, "", this.f27103d, c9089b2.mo30578e(), AbstractC9206a.this.f27097e, AbstractC9206a.this.f27098f, AbstractC9206a.this.f27099g, AbstractC9206a.this.f27094b == null ? null : AbstractC9206a.this.f27094b.mo30401Z());
                }
                C9219a c9219a = new C9219a(c9096d2.m30587a());
                if (c9219a.m30991a()) {
                    AbstractC9206a.this.mo30973a(c9089b2.m30582f(), c9219a.f27128c, c9219a.f27129d);
                } else {
                    AbstractC9206a.this.mo30972a(c9089b2.m30582f(), 1005, c9219a.f27126a, c9219a.f27127b, c9219a.f27129d);
                }
                AbstractC9206a.m30968a(AbstractC9206a.this, C9127l.m30753a(c9219a.f27129d, "host_cfg"), c9089b2.m30582f(), this.f27102b);
            }

            @Override // sg.bigo.ads.common.p471l.AbstractC9087b
            /* renamed from: a */
            public final /* synthetic */ void mo30375a(C9089b c9089b, C9101h c9101h) {
                String str;
                C9089b c9089b2 = c9089b;
                if (AbstractC9206a.this.mo30981g()) {
                    long elapsedRealtime = this.f27102b > 0 ? SystemClock.elapsedRealtime() - this.f27102b : 0L;
                    String f2 = c9089b2.m30582f();
                    if (c9101h.f26427a == 900) {
                        f2 = "https://invalid.url";
                    }
                    C9252a.m31125a(f2, false, elapsedRealtime, c9101h.f26427a, c9101h.getMessage(), this.f27103d, c9089b2.mo30578e(), AbstractC9206a.this.f27097e, AbstractC9206a.this.f27098f, AbstractC9206a.this.f27099g, AbstractC9206a.this.f27094b == null ? null : AbstractC9206a.this.f27094b.mo30401Z());
                }
                if (c9101h.f26427a == 701 || c9101h.f26427a == 702) {
                    str = "Request timeout.";
                } else {
                    str = "(" + c9101h.f26427a + ") " + c9101h.getMessage();
                }
                AbstractC9206a.this.mo30972a(c9089b2.m30582f(), 1003, c9101h.f26427a, str, null);
                AbstractC9206a.this.m30966a(c9089b2.m30582f());
            }
        };
        this.f27093a = C9111a.m30665a();
        this.f27094b = interfaceC9053e;
        this.f27095c = c9148b;
        this.f27096d = j2;
        this.f27097e = interfaceC9053e.mo30394S();
        this.f27098f = interfaceC9053e.mo30395T();
        this.f27099g = interfaceC9053e.mo30396U();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m30966a(String str) {
        if (this.f27095c == null || !mo30982h()) {
            return;
        }
        this.f27095c.m30855a(100L, str);
    }

    /* renamed from: a */
    static /* synthetic */ void m30968a(AbstractC9206a abstractC9206a, final String str, final String str2, final long j2) {
        if (abstractC9206a.f27095c != null) {
            if (TextUtils.isEmpty(str)) {
                abstractC9206a.m30966a(str2);
            } else {
                C9060c.m30439a(3, new Runnable() { // from class: sg.bigo.ads.controller.i.a.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (AbstractC9206a.this.f27095c == null || AbstractC9206a.this.f27095c.m30854a(str, str2, j2, AbstractC9206a.this.mo30981g()).f26673d == 0) {
                            return;
                        }
                        AbstractC9206a.this.m30966a(str2);
                    }
                });
            }
        }
    }

    /* renamed from: a */
    public final int m30969a() {
        return this.f27093a;
    }

    /* renamed from: a */
    protected StringBuilder mo30970a(long j2, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(C9132q.m30784a(this.f27094b.mo30402a()));
        sb.append(",");
        sb.append(C9132q.m30784a(this.f27094b.mo30406b()));
        sb.append(",");
        sb.append(C9132q.m30784a(this.f27094b.mo30407c()));
        sb.append(",");
        sb.append(this.f27094b.mo30408d());
        sb.append(",");
        sb.append(C9132q.m30784a(this.f27094b.mo30413i()));
        sb.append(",");
        sb.append(C9132q.m30784a(this.f27094b.mo30414j()));
        sb.append(",");
        sb.append(C9132q.m30784a(this.f27094b.mo30376A()));
        sb.append(",40102,");
        sb.append(j2);
        sb.append(",");
        sb.append(C9132q.m30784a(this.f27094b.mo30378C()));
        sb.append(",");
        sb.append(C9132q.m30784a(this.f27094b.mo30379D()));
        sb.append(",");
        sb.append(C9132q.m30784a(this.f27094b.mo30380E()));
        sb.append(",");
        sb.append(C9132q.m30784a(this.f27094b.mo30384I()));
        sb.append(",");
        sb.append(C9132q.m30784a(str));
        return sb;
    }

    /* renamed from: a */
    protected abstract void mo30971a(int i2, int i3, String str);

    /* renamed from: a */
    protected void mo30972a(String str, int i2, int i3, String str2, Map<String, Object> map) {
        mo30971a(i2, i3, str2);
    }

    /* renamed from: a */
    protected void mo30973a(String str, String str2, Map<String, Object> map) {
        mo30974a(str2, map);
    }

    /* renamed from: a */
    protected abstract void mo30974a(String str, Map<String, Object> map);

    /* renamed from: a */
    protected abstract void mo30975a(b bVar);

    /* renamed from: b */
    public final void m30976b() {
        final JSONObject jSONObject;
        T mo30980f = mo30980f();
        C9089b aVar = mo30980f instanceof C9151e ? new a(this.f27093a, (C9151e) mo30980f, mo30979e()) : new C9089b(this.f27093a, mo30980f);
        if (C9108a.m30652p()) {
            this.f27100h.mo30375a((AbstractC9087b<C9089b, C9096d>) aVar, new C9101h(800, "Missing user consent."));
            return;
        }
        try {
            jSONObject = new JSONObject();
            jSONObject.putOpt(MBridgeConstans.APP_KEY, C9132q.m30784a(this.f27094b.mo30402a()));
            jSONObject.putOpt("pkg_name", C9132q.m30784a(this.f27094b.mo30406b()));
            jSONObject.putOpt("pkg_ver", C9132q.m30784a(this.f27094b.mo30407c()));
            jSONObject.putOpt("pkg_vc", Integer.valueOf(this.f27094b.mo30408d()));
            jSONObject.putOpt("pkg_ch", this.f27094b.mo30409e());
            jSONObject.putOpt("os", C9132q.m30784a(this.f27094b.mo30413i()));
            jSONObject.putOpt("os_ver", C9132q.m30784a(this.f27094b.mo30414j()));
            jSONObject.putOpt("os_lang", this.f27094b.mo30415k());
            jSONObject.putOpt("vendor", this.f27094b.mo30416l());
            jSONObject.putOpt("model", this.f27094b.mo30417m());
            jSONObject.putOpt("isp", this.f27094b.mo30418n());
            jSONObject.putOpt("resolution", this.f27094b.mo30419o());
            jSONObject.putOpt("dpi", Integer.valueOf(this.f27094b.mo30420p()));
            jSONObject.putOpt("net", this.f27094b.mo30421q());
            jSONObject.putOpt("timezone", this.f27094b.mo30422r());
            if (this.f27094b.mo30423s()) {
                jSONObject.putOpt("ewd", String.valueOf(this.f27094b.mo30424t() ^ 3023727));
                jSONObject.putOpt("ejd", String.valueOf(this.f27094b.mo30425u() ^ 3023727));
            }
            jSONObject.putOpt(ImpressionData.IMPRESSION_DATA_KEY_COUNTRY, this.f27094b.mo30426v());
            jSONObject.putOpt("state", this.f27094b.mo30429y());
            jSONObject.putOpt("city", this.f27094b.mo30430z());
            jSONObject.putOpt("sdk_ver", C9132q.m30784a(this.f27094b.mo30376A()));
            jSONObject.putOpt("sdk_vc", 40102);
            jSONObject.putOpt(C6894a.f14692v0, C9132q.m30784a(this.f27094b.mo30378C()));
            jSONObject.putOpt("af_id", C9132q.m30784a(this.f27094b.mo30379D()));
            jSONObject.putOpt("uid", C9132q.m30784a(this.f27094b.mo30380E()));
            long mo30381F = this.f27094b.mo30381F();
            jSONObject.putOpt("timestamp", Long.valueOf(mo30381F));
            jSONObject.putOpt("abflags", this.f27094b.mo30382G());
            jSONObject.putOpt("hw_id", C9132q.m30784a(this.f27094b.mo30384I()));
            jSONObject.putOpt("gg_service_ver", this.f27094b.mo30385J());
            jSONObject.putOpt("webkit_ver", this.f27094b.mo30386K());
            jSONObject.putOpt("cpu_core_num", Integer.valueOf(this.f27094b.mo30387L()));
            jSONObject.putOpt("cpu_clock_speed", Long.valueOf(this.f27094b.mo30388M()));
            jSONObject.putOpt("total_memory", Long.valueOf(this.f27094b.mo30389N()));
            jSONObject.putOpt("free_memory", Long.valueOf(this.f27094b.mo30390O()));
            jSONObject.putOpt("rom_free_in", Long.valueOf(this.f27094b.mo30391P()));
            jSONObject.putOpt("rom_free_ext", Long.valueOf(this.f27094b.mo30392Q()));
            String uuid = UUID.randomUUID().toString();
            jSONObject.putOpt("request_id", C9132q.m30784a(uuid));
            jSONObject.putOpt("sdk_channel", this.f27094b.mo30405ac());
            jSONObject.putOpt("gps_country", this.f27097e);
            jSONObject.putOpt("sim_country", this.f27098f);
            jSONObject.putOpt("system_country", this.f27099g);
            jSONObject.putOpt("inst_src", this.f27094b.mo30397V());
            mo30975a(new b() { // from class: sg.bigo.ads.controller.i.a.3
                @Override // sg.bigo.ads.controller.p490i.AbstractC9206a.b
                /* renamed from: a */
                public final void mo30983a(String str, Object obj) {
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    try {
                        jSONObject.putOpt(str, obj);
                    } catch (JSONException unused) {
                    }
                }
            });
            jSONObject.putOpt("sign", C9128m.m30754a(mo30970a(mo30381F, uuid).toString()));
        } catch (JSONException unused) {
            jSONObject = null;
        }
        C9099f mo30978d = mo30978d();
        aVar.f26397b = jSONObject;
        aVar.f26398c = null;
        aVar.f26399d = mo30978d;
        aVar.f26404h = this.f27096d;
        aVar.m30581a("SDK-Version-Code", BigoAdSdk.getSDKVersion());
        aVar.f26403g = mo30977c();
        AbstractC9087b abstractC9087b = this.f27100h;
        if (abstractC9087b == null) {
            abstractC9087b = AbstractC9087b.f26392c;
        }
        C9100g.f26426a.mo30544a(aVar, abstractC9087b);
    }

    /* renamed from: c */
    protected abstract ExecutorService mo30977c();

    /* renamed from: d */
    protected C9099f mo30978d() {
        return C9089b.f26396a;
    }

    /* renamed from: e */
    protected long mo30979e() {
        return 0L;
    }

    /* renamed from: f */
    protected abstract T mo30980f();

    /* renamed from: g */
    protected boolean mo30981g() {
        return true;
    }

    /* renamed from: h */
    protected boolean mo30982h() {
        return true;
    }
}
