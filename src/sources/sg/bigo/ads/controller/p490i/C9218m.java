package sg.bigo.ads.controller.p490i;

import java.util.Map;
import java.util.concurrent.ExecutorService;
import sg.bigo.ads.common.InterfaceC9053e;
import sg.bigo.ads.common.p456b.C9027c;
import sg.bigo.ads.common.p471l.InterfaceC9081a;
import sg.bigo.ads.common.p471l.p472a.RunnableC9086e;
import sg.bigo.ads.controller.InterfaceC9166c;
import sg.bigo.ads.controller.p481a.C9148b;
import sg.bigo.ads.controller.p481a.C9151e;
import sg.bigo.ads.controller.p490i.AbstractC9206a;

/* renamed from: sg.bigo.ads.controller.i.m */
/* loaded from: classes4.dex */
public final class C9218m extends AbstractC9211f<C9151e> {
    public C9218m(Map<String, Object> map, InterfaceC9053e interfaceC9053e, C9148b c9148b, InterfaceC9166c interfaceC9166c) {
        super(map, interfaceC9053e, c9148b, interfaceC9166c);
    }

    @Override // sg.bigo.ads.controller.p490i.AbstractC9211f, sg.bigo.ads.controller.p490i.AbstractC9206a
    /* renamed from: a */
    protected final void mo30975a(AbstractC9206a.b bVar) {
        super.mo30975a(bVar);
        bVar.mo30983a("token", this.f27094b.mo30393R());
        bVar.mo30983a("req_status", Integer.valueOf(C9027c.m30254b()));
    }

    @Override // sg.bigo.ads.controller.p490i.AbstractC9206a
    /* renamed from: c */
    protected final ExecutorService mo30977c() {
        return RunnableC9086e.m30562c();
    }

    @Override // sg.bigo.ads.controller.p490i.AbstractC9206a
    /* renamed from: e */
    protected final long mo30979e() {
        return this.f27095c != null ? this.f27095c.f26613a.f26550l.f26612e : super.mo30979e();
    }

    @Override // sg.bigo.ads.controller.p490i.AbstractC9206a
    /* renamed from: f */
    protected final /* synthetic */ InterfaceC9081a mo30980f() {
        return this.f27095c.m30853a("/Ad/ReportUniBaina");
    }

    @Override // sg.bigo.ads.controller.p490i.AbstractC9206a
    /* renamed from: g */
    protected final boolean mo30981g() {
        return false;
    }
}
