package sg.bigo.ads.controller.i;

import java.util.Map;
import java.util.concurrent.ExecutorService;

/* loaded from: classes4.dex */
public final class k extends f<sg.bigo.ads.controller.a.e> {
    public k(Map<String, Object> map, sg.bigo.ads.common.e eVar, sg.bigo.ads.controller.a.b bVar, sg.bigo.ads.controller.c cVar) {
        super(map, eVar, bVar, cVar);
    }

    @Override // sg.bigo.ads.controller.i.a
    protected final ExecutorService c() {
        return sg.bigo.ads.common.l.a.e.f();
    }

    @Override // sg.bigo.ads.controller.i.a
    protected final /* synthetic */ sg.bigo.ads.common.l.a f() {
        return this.f19231c.a("/Ad/ReportUniData");
    }
}
