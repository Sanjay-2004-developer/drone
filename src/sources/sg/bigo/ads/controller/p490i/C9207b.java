package sg.bigo.ads.controller.p490i;

import android.text.TextUtils;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import sg.bigo.ads.api.AbstractC9003b;
import sg.bigo.ads.api.core.C9006b;
import sg.bigo.ads.api.core.InterfaceC9007c;
import sg.bigo.ads.api.p454a.InterfaceC8995e;
import sg.bigo.ads.api.p454a.InterfaceC8999i;
import sg.bigo.ads.common.InterfaceC9053e;
import sg.bigo.ads.common.p456b.C9027c;
import sg.bigo.ads.common.p471l.p472a.RunnableC9086e;
import sg.bigo.ads.common.utils.C9132q;
import sg.bigo.ads.controller.InterfaceC9185d;
import sg.bigo.ads.controller.p481a.C9148b;
import sg.bigo.ads.controller.p481a.C9151e;
import sg.bigo.ads.controller.p484c.C9168b;
import sg.bigo.ads.controller.p487f.C9200h;
import sg.bigo.ads.controller.p490i.AbstractC9206a;

/* renamed from: sg.bigo.ads.controller.i.b */
/* loaded from: classes4.dex */
public final class C9207b extends AbstractC9206a<C9151e> implements InterfaceC9214i {

    /* renamed from: h */
    private final InterfaceC8995e f27111h;

    /* renamed from: i */
    private final AbstractC9003b f27112i;

    /* renamed from: j */
    private final InterfaceC8999i f27113j;

    /* renamed from: k */
    private final InterfaceC9185d<InterfaceC9007c, InterfaceC8999i> f27114k;

    public C9207b(InterfaceC8995e interfaceC8995e, InterfaceC9053e interfaceC9053e, C9148b c9148b, AbstractC9003b abstractC9003b, InterfaceC8999i interfaceC8999i, InterfaceC9185d<InterfaceC9007c, InterfaceC8999i> interfaceC9185d) {
        super(interfaceC9053e, c9148b, interfaceC8999i.mo30007c() * 1000);
        this.f27111h = interfaceC8995e;
        this.f27112i = abstractC9003b;
        this.f27113j = interfaceC8999i;
        this.f27114k = interfaceC9185d;
        abstractC9003b.m30039a(this.f27097e, this.f27098f, this.f27099g);
    }

    @Override // sg.bigo.ads.controller.p490i.AbstractC9206a
    /* renamed from: a */
    protected final StringBuilder mo30970a(long j2, String str) {
        StringBuilder mo30970a = super.mo30970a(j2, str);
        mo30970a.append(",");
        mo30970a.append(C9132q.m30784a(this.f27113j.mo30015k()));
        mo30970a.append(",");
        mo30970a.append(C9132q.m30784a(this.f27113j.mo30017m()));
        return mo30970a;
    }

    @Override // sg.bigo.ads.controller.p490i.AbstractC9206a
    /* renamed from: a */
    protected final void mo30971a(int i2, int i3, String str) {
        InterfaceC9185d<InterfaceC9007c, InterfaceC8999i> interfaceC9185d = this.f27114k;
        if (interfaceC9185d != null) {
            interfaceC9185d.mo29674a(m30969a(), i2, i3, str, this.f27113j);
        }
    }

    @Override // sg.bigo.ads.controller.p490i.AbstractC9206a
    /* renamed from: a */
    protected final void mo30974a(String str, Map<String, Object> map) {
        if (this.f27114k != null) {
            Object obj = map.get("logid");
            C9168b m30896a = C9168b.m30896a(obj instanceof Long ? ((Long) obj).longValue() : 0L, this.f27112i.f26033g, this.f27113j, str);
            if (m30896a != null) {
                this.f27114k.mo29675a(m30969a(), m30896a);
            } else {
                mo30971a(1005, 0, "Invalid ad data.");
            }
        }
    }

    @Override // sg.bigo.ads.controller.p490i.AbstractC9206a
    /* renamed from: a */
    protected final void mo30975a(AbstractC9206a.b bVar) {
        bVar.mo30983a("slot", C9132q.m30784a(this.f27113j.mo30015k()));
        bVar.mo30983a(FacebookMediationAdapter.RTB_PLACEMENT_PARAMETER, C9132q.m30784a(this.f27113j.mo30017m()));
        bVar.mo30983a("strategy_id", this.f27113j.mo30005a());
        bVar.mo30983a("support_adx_types", C9006b.m30065a(this.f27112i.mo29969c()));
        bVar.mo30983a("lat_enable", Integer.valueOf(this.f27094b.mo30377B() ? 1 : 0));
        bVar.mo30983a("hw_lat_enable", Integer.valueOf(this.f27094b.mo30383H() ? 1 : 0));
        bVar.mo30983a("token", this.f27111h.mo29993g());
        bVar.mo30983a("slot_abflags", this.f27113j.mo30018n());
        bVar.mo30983a("global_abflags", this.f27111h.mo29990d());
        bVar.mo30983a("support_playable_ad", Integer.valueOf(this.f27113j.mo30021q()));
        bVar.mo30983a("session_id", this.f27112i.f26033g.f26035b);
        int m30254b = C9027c.m30254b();
        bVar.mo30983a("req_status", Integer.valueOf(m30254b));
        this.f27112i.m30040b(m30254b);
        this.f27112i.m30041b(this.f27094b.mo30401Z());
        if (C9200h.m30930a().f27025a) {
            C9200h m30930a = C9200h.m30930a();
            bVar.mo30983a("algo_info", m30930a.f27029e.m30933a(C9132q.m30784a(this.f27113j.mo30015k())));
        }
        bVar.mo30983a("auc_mode", Integer.valueOf(this.f27113j.mo30025u()));
        if (C9006b.m30068d(this.f27113j.mo30006b())) {
            bVar.mo30983a("orientation", Integer.valueOf(this.f27113j.mo30020p().mo30028a("splash_orientation")));
        }
        Map<String, Object> mo29970d = this.f27112i.mo29970d();
        if (mo29970d != null) {
            for (Map.Entry<String, Object> entry : mo29970d.entrySet()) {
                bVar.mo30983a(entry.getKey(), entry.getValue());
            }
        }
        String str = this.f27112i.f26033g.f26034a;
        if (!C9132q.m30789a((CharSequence) str)) {
            bVar.mo30983a("load_ext", str);
        }
        String m30989a = C9209d.m30989a(this.f27112i, this.f27094b);
        if (TextUtils.isEmpty(m30989a)) {
            return;
        }
        bVar.mo30983a("ad_info", m30989a);
    }

    @Override // sg.bigo.ads.controller.p490i.AbstractC9206a
    /* renamed from: c */
    protected final ExecutorService mo30977c() {
        return RunnableC9086e.m30563d();
    }

    @Override // sg.bigo.ads.controller.p490i.AbstractC9206a
    /* renamed from: e */
    protected final long mo30979e() {
        return this.f27095c != null ? this.f27095c.f26613a.f26550l.f26609b : super.mo30979e();
    }

    @Override // sg.bigo.ads.controller.p490i.AbstractC9206a
    /* renamed from: f */
    protected final /* synthetic */ C9151e mo30980f() {
        return this.f27095c.m30853a("/Ad/GetUniAd");
    }

    @Override // sg.bigo.ads.controller.p490i.InterfaceC9214i
    /* renamed from: i */
    public final AbstractC9003b mo30984i() {
        return this.f27112i;
    }

    @Override // sg.bigo.ads.controller.p490i.InterfaceC9214i
    /* renamed from: j */
    public final InterfaceC8999i mo30985j() {
        return this.f27113j;
    }
}
