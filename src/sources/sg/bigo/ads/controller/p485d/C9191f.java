package sg.bigo.ads.controller.p485d;

import java.util.Map;
import sg.bigo.ads.common.InterfaceC9053e;
import sg.bigo.ads.common.InterfaceC9057f;
import sg.bigo.ads.controller.InterfaceC9166c;
import sg.bigo.ads.controller.p481a.C9148b;
import sg.bigo.ads.controller.p490i.C9218m;

/* renamed from: sg.bigo.ads.controller.d.f */
/* loaded from: classes4.dex */
public final class C9191f extends AbstractC9186a {
    public C9191f(InterfaceC9053e interfaceC9053e, C9148b c9148b) {
        super(interfaceC9053e, c9148b);
    }

    @Override // sg.bigo.ads.common.InterfaceC9057f
    /* renamed from: a */
    public final void mo30436a(Map<String, Object> map, final InterfaceC9057f.a aVar) {
        new C9218m(map, this.f26910a, this.f26911b, new InterfaceC9166c() { // from class: sg.bigo.ads.controller.d.f.1
            @Override // sg.bigo.ads.controller.InterfaceC9185d
            /* renamed from: a */
            public final void mo29674a(int i2, int i3, int i4, String str, Object obj) {
                aVar.mo30437a(i3, i4, str);
            }

            @Override // sg.bigo.ads.controller.InterfaceC9185d
            /* renamed from: a */
            public final /* bridge */ /* synthetic */ void mo29675a(int i2, String str) {
                aVar.mo30438a(null);
            }
        }).m30976b();
    }
}
