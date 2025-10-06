package sg.bigo.ads.controller.i;

import java.util.Map;
import java.util.concurrent.ExecutorService;

/* loaded from: classes4.dex */
public final class j extends f<sg.bigo.ads.common.l.b.d> {

    /* renamed from: h, reason: collision with root package name */
    private final sg.bigo.ads.common.l.b.d f19260h;

    public j(String str, Map<String, Object> map, sg.bigo.ads.common.e eVar, sg.bigo.ads.controller.a.b bVar, sg.bigo.ads.controller.c cVar) {
        super(map, eVar, bVar, cVar);
        this.f19260h = new sg.bigo.ads.common.l.b.d(str);
    }

    @Override // sg.bigo.ads.controller.i.a
    protected final ExecutorService c() {
        return sg.bigo.ads.common.l.a.e.f();
    }

    @Override // sg.bigo.ads.controller.i.a
    protected final /* bridge */ /* synthetic */ sg.bigo.ads.common.l.a f() {
        return this.f19260h;
    }
}
