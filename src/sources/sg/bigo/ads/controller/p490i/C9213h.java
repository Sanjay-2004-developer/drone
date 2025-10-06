package sg.bigo.ads.controller.p490i;

import java.util.Map;
import java.util.concurrent.ExecutorService;
import sg.bigo.ads.common.InterfaceC9053e;
import sg.bigo.ads.common.p456b.C9027c;
import sg.bigo.ads.common.p471l.p472a.RunnableC9086e;
import sg.bigo.ads.controller.InterfaceC9185d;
import sg.bigo.ads.controller.p481a.C9148b;
import sg.bigo.ads.controller.p481a.C9151e;
import sg.bigo.ads.controller.p490i.AbstractC9206a;

/* renamed from: sg.bigo.ads.controller.i.h */
/* loaded from: classes4.dex */
public final class C9213h extends AbstractC9206a<C9151e> {

    /* renamed from: h */
    private final InterfaceC9185d<String, Object> f27123h;

    public C9213h(InterfaceC9053e interfaceC9053e, C9148b c9148b, long j2, InterfaceC9185d<String, Object> interfaceC9185d) {
        super(interfaceC9053e, c9148b, j2);
        this.f27123h = interfaceC9185d;
    }

    @Override // sg.bigo.ads.controller.p490i.AbstractC9206a
    /* renamed from: a */
    protected final void mo30971a(int i2, int i3, String str) {
        this.f27123h.mo29674a(m30969a(), i2, i3, str, null);
    }

    @Override // sg.bigo.ads.controller.p490i.AbstractC9206a
    /* renamed from: a */
    protected final void mo30974a(String str, Map<String, Object> map) {
        this.f27123h.mo29675a(m30969a(), str);
    }

    @Override // sg.bigo.ads.controller.p490i.AbstractC9206a
    /* renamed from: a */
    protected final void mo30975a(AbstractC9206a.b bVar) {
        bVar.mo30983a("req_status", Integer.valueOf(C9027c.m30254b()));
    }

    @Override // sg.bigo.ads.controller.p490i.AbstractC9206a
    /* renamed from: c */
    protected final ExecutorService mo30977c() {
        return RunnableC9086e.m30563d();
    }

    @Override // sg.bigo.ads.controller.p490i.AbstractC9206a
    /* renamed from: e */
    protected final long mo30979e() {
        return this.f27095c != null ? this.f27095c.f26613a.f26550l.f26611d : super.mo30979e();
    }

    @Override // sg.bigo.ads.controller.p490i.AbstractC9206a
    /* renamed from: f */
    protected final /* synthetic */ C9151e mo30980f() {
        return this.f27095c.m30853a("/Ad/GetUniConfig");
    }
}
