package sg.bigo.ads.controller.d;

import java.util.Map;
import sg.bigo.ads.common.f;
import sg.bigo.ads.controller.i.j;

/* loaded from: classes4.dex */
public final class d extends a {

    /* renamed from: c, reason: collision with root package name */
    protected final sg.bigo.ads.api.a.e f19054c;

    public d(sg.bigo.ads.common.e eVar, sg.bigo.ads.api.a.e eVar2) {
        super(eVar, null);
        this.f19054c = eVar2;
    }

    @Override // sg.bigo.ads.common.f
    public final void a(Map<String, Object> map, final f.a aVar) {
        new j(this.f19054c.l(), map, this.f19048a, this.f19049b, new sg.bigo.ads.controller.c() { // from class: sg.bigo.ads.controller.d.d.1
            @Override // sg.bigo.ads.controller.d
            public final void a(int i2, int i3, int i4, String str, Object obj) {
                aVar.a(i3, i4, str);
            }

            @Override // sg.bigo.ads.controller.d
            public final /* bridge */ /* synthetic */ void a(int i2, String str) {
                aVar.a(str);
            }
        }).b();
    }
}
