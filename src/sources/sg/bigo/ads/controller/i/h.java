package sg.bigo.ads.controller.i;

import java.util.Map;
import java.util.concurrent.ExecutorService;
import sg.bigo.ads.controller.i.a;

/* loaded from: classes4.dex */
public final class h extends a<sg.bigo.ads.controller.a.e> {

    /* renamed from: h, reason: collision with root package name */
    private final sg.bigo.ads.controller.d<String, Object> f19259h;

    public h(sg.bigo.ads.common.e eVar, sg.bigo.ads.controller.a.b bVar, long j2, sg.bigo.ads.controller.d<String, Object> dVar) {
        super(eVar, bVar, j2);
        this.f19259h = dVar;
    }

    @Override // sg.bigo.ads.controller.i.a
    protected final void a(int i2, int i3, String str) {
        this.f19259h.a(a(), i2, i3, str, null);
    }

    @Override // sg.bigo.ads.controller.i.a
    protected final void a(String str, Map<String, Object> map) {
        this.f19259h.a(a(), str);
    }

    @Override // sg.bigo.ads.controller.i.a
    protected final void a(a.b bVar) {
        bVar.a("req_status", Integer.valueOf(sg.bigo.ads.common.b.c.b()));
    }

    @Override // sg.bigo.ads.controller.i.a
    protected final ExecutorService c() {
        return sg.bigo.ads.common.l.a.e.d();
    }

    @Override // sg.bigo.ads.controller.i.a
    protected final long e() {
        return this.f19231c != null ? this.f19231c.f18841a.f18778l.f18839d : super.e();
    }

    @Override // sg.bigo.ads.controller.i.a
    protected final /* synthetic */ sg.bigo.ads.controller.a.e f() {
        return this.f19231c.a("/Ad/GetUniConfig");
    }
}
