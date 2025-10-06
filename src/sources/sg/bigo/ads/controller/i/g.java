package sg.bigo.ads.controller.i;

import java.util.Map;
import java.util.concurrent.ExecutorService;
import sg.bigo.ads.controller.i.a;

/* loaded from: classes4.dex */
public final class g extends f<sg.bigo.ads.controller.a.e> {
    public g(Map<String, Object> map, sg.bigo.ads.common.e eVar, sg.bigo.ads.controller.a.b bVar, sg.bigo.ads.controller.c cVar) {
        super(map, eVar, bVar, cVar);
    }

    @Override // sg.bigo.ads.controller.i.f, sg.bigo.ads.controller.i.a
    protected final void a(a.b bVar) {
        super.a(bVar);
        bVar.a("token", this.f19230b.R());
        bVar.a("req_status", Integer.valueOf(sg.bigo.ads.common.b.c.b()));
        bVar.a("uuid", this.f19230b.Z());
    }

    @Override // sg.bigo.ads.controller.i.a
    protected final ExecutorService c() {
        return sg.bigo.ads.common.l.a.e.e();
    }

    @Override // sg.bigo.ads.controller.i.a
    protected final long e() {
        return this.f19231c != null ? this.f19231c.f18841a.f18778l.f18838c : super.e();
    }

    @Override // sg.bigo.ads.controller.i.a
    protected final /* synthetic */ sg.bigo.ads.common.l.a f() {
        return this.f19231c.a("/Ad/UniCallback");
    }
}
