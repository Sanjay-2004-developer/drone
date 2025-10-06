package sg.bigo.ads.controller.i;

import java.util.Map;
import sg.bigo.ads.common.l.a;
import sg.bigo.ads.controller.i.a;

/* loaded from: classes4.dex */
public abstract class f<T extends sg.bigo.ads.common.l.a> extends a<T> {

    /* renamed from: h, reason: collision with root package name */
    private final sg.bigo.ads.controller.c f19257h;

    /* renamed from: i, reason: collision with root package name */
    private final Map<String, Object> f19258i;

    public f(Map<String, Object> map, sg.bigo.ads.common.e eVar, sg.bigo.ads.controller.a.b bVar, sg.bigo.ads.controller.c cVar) {
        super(eVar, bVar);
        this.f19257h = cVar;
        this.f19258i = map;
    }

    @Override // sg.bigo.ads.controller.i.a
    protected final void a(int i2, int i3, String str) {
        this.f19257h.a(a(), i2, i3, str, null);
    }

    @Override // sg.bigo.ads.controller.i.a
    protected final void a(String str, Map<String, Object> map) {
        this.f19257h.a(a(), str);
    }

    @Override // sg.bigo.ads.controller.i.a
    protected void a(a.b bVar) {
        for (String str : this.f19258i.keySet()) {
            bVar.a(str, this.f19258i.get(str));
        }
    }
}
