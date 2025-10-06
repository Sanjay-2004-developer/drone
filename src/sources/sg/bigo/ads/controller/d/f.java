package sg.bigo.ads.controller.d;

import java.util.Map;
import sg.bigo.ads.common.f;
import sg.bigo.ads.controller.i.m;

/* loaded from: classes4.dex */
public final class f extends a {
    public f(sg.bigo.ads.common.e eVar, sg.bigo.ads.controller.a.b bVar) {
        super(eVar, bVar);
    }

    @Override // sg.bigo.ads.common.f
    public final void a(Map<String, Object> map, final f.a aVar) {
        new m(map, this.f19048a, this.f19049b, new sg.bigo.ads.controller.c() { // from class: sg.bigo.ads.controller.d.f.1
            @Override // sg.bigo.ads.controller.d
            public final void a(int i2, int i3, int i4, String str, Object obj) {
                aVar.a(i3, i4, str);
            }

            @Override // sg.bigo.ads.controller.d
            public final /* bridge */ /* synthetic */ void a(int i2, String str) {
                aVar.a(null);
            }
        }).b();
    }
}
