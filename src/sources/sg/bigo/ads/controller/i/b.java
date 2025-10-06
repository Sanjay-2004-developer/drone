package sg.bigo.ads.controller.i;

import android.text.TextUtils;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import sg.bigo.ads.common.utils.q;
import sg.bigo.ads.controller.i.a;

/* loaded from: classes4.dex */
public final class b extends a<sg.bigo.ads.controller.a.e> implements i {

    /* renamed from: h, reason: collision with root package name */
    private final sg.bigo.ads.api.a.e f19247h;

    /* renamed from: i, reason: collision with root package name */
    private final sg.bigo.ads.api.b f19248i;

    /* renamed from: j, reason: collision with root package name */
    private final sg.bigo.ads.api.a.i f19249j;

    /* renamed from: k, reason: collision with root package name */
    private final sg.bigo.ads.controller.d<sg.bigo.ads.api.core.c, sg.bigo.ads.api.a.i> f19250k;

    public b(sg.bigo.ads.api.a.e eVar, sg.bigo.ads.common.e eVar2, sg.bigo.ads.controller.a.b bVar, sg.bigo.ads.api.b bVar2, sg.bigo.ads.api.a.i iVar, sg.bigo.ads.controller.d<sg.bigo.ads.api.core.c, sg.bigo.ads.api.a.i> dVar) {
        super(eVar2, bVar, iVar.c() * 1000);
        this.f19247h = eVar;
        this.f19248i = bVar2;
        this.f19249j = iVar;
        this.f19250k = dVar;
        bVar2.a(this.f19233e, this.f19234f, this.f19235g);
    }

    @Override // sg.bigo.ads.controller.i.a
    protected final StringBuilder a(long j2, String str) {
        StringBuilder a2 = super.a(j2, str);
        a2.append(",");
        a2.append(q.a(this.f19249j.k()));
        a2.append(",");
        a2.append(q.a(this.f19249j.m()));
        return a2;
    }

    @Override // sg.bigo.ads.controller.i.a
    protected final void a(int i2, int i3, String str) {
        sg.bigo.ads.controller.d<sg.bigo.ads.api.core.c, sg.bigo.ads.api.a.i> dVar = this.f19250k;
        if (dVar != null) {
            dVar.a(a(), i2, i3, str, this.f19249j);
        }
    }

    @Override // sg.bigo.ads.controller.i.a
    protected final void a(String str, Map<String, Object> map) {
        if (this.f19250k != null) {
            Object obj = map.get("logid");
            sg.bigo.ads.controller.c.b a2 = sg.bigo.ads.controller.c.b.a(obj instanceof Long ? ((Long) obj).longValue() : 0L, this.f19248i.f18262g, this.f19249j, str);
            if (a2 != null) {
                this.f19250k.a(a(), a2);
            } else {
                a(1005, 0, "Invalid ad data.");
            }
        }
    }

    @Override // sg.bigo.ads.controller.i.a
    protected final void a(a.b bVar) {
        bVar.a("slot", q.a(this.f19249j.k()));
        bVar.a(FacebookMediationAdapter.RTB_PLACEMENT_PARAMETER, q.a(this.f19249j.m()));
        bVar.a("strategy_id", this.f19249j.a());
        bVar.a("support_adx_types", sg.bigo.ads.api.core.b.a(this.f19248i.c()));
        bVar.a("lat_enable", Integer.valueOf(this.f19230b.B() ? 1 : 0));
        bVar.a("hw_lat_enable", Integer.valueOf(this.f19230b.H() ? 1 : 0));
        bVar.a("token", this.f19247h.g());
        bVar.a("slot_abflags", this.f19249j.n());
        bVar.a("global_abflags", this.f19247h.d());
        bVar.a("support_playable_ad", Integer.valueOf(this.f19249j.q()));
        bVar.a("session_id", this.f19248i.f18262g.f18264b);
        int b2 = sg.bigo.ads.common.b.c.b();
        bVar.a("req_status", Integer.valueOf(b2));
        this.f19248i.b(b2);
        this.f19248i.b(this.f19230b.Z());
        if (sg.bigo.ads.controller.f.h.a().f19161a) {
            sg.bigo.ads.controller.f.h a2 = sg.bigo.ads.controller.f.h.a();
            bVar.a("algo_info", a2.f19165e.a(q.a(this.f19249j.k())));
        }
        bVar.a("auc_mode", Integer.valueOf(this.f19249j.u()));
        if (sg.bigo.ads.api.core.b.d(this.f19249j.b())) {
            bVar.a("orientation", Integer.valueOf(this.f19249j.p().a("splash_orientation")));
        }
        Map<String, Object> d2 = this.f19248i.d();
        if (d2 != null) {
            for (Map.Entry<String, Object> entry : d2.entrySet()) {
                bVar.a(entry.getKey(), entry.getValue());
            }
        }
        String str = this.f19248i.f18262g.f18263a;
        if (!q.a((CharSequence) str)) {
            bVar.a("load_ext", str);
        }
        String a3 = d.a(this.f19248i, this.f19230b);
        if (TextUtils.isEmpty(a3)) {
            return;
        }
        bVar.a("ad_info", a3);
    }

    @Override // sg.bigo.ads.controller.i.a
    protected final ExecutorService c() {
        return sg.bigo.ads.common.l.a.e.d();
    }

    @Override // sg.bigo.ads.controller.i.a
    protected final long e() {
        return this.f19231c != null ? this.f19231c.f18841a.f18778l.f18837b : super.e();
    }

    @Override // sg.bigo.ads.controller.i.a
    protected final /* synthetic */ sg.bigo.ads.controller.a.e f() {
        return this.f19231c.a("/Ad/GetUniAd");
    }

    @Override // sg.bigo.ads.controller.i.i
    public final sg.bigo.ads.api.b i() {
        return this.f19248i;
    }

    @Override // sg.bigo.ads.controller.i.i
    public final sg.bigo.ads.api.a.i j() {
        return this.f19249j;
    }
}
