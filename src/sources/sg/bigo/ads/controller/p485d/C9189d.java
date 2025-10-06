package sg.bigo.ads.controller.p485d;

import java.util.Map;
import sg.bigo.ads.api.p454a.InterfaceC8995e;
import sg.bigo.ads.common.InterfaceC9053e;
import sg.bigo.ads.common.InterfaceC9057f;
import sg.bigo.ads.controller.InterfaceC9166c;
import sg.bigo.ads.controller.p490i.C9215j;

/* renamed from: sg.bigo.ads.controller.d.d */
/* loaded from: classes4.dex */
public final class C9189d extends AbstractC9186a {

    /* renamed from: c */
    protected final InterfaceC8995e f26916c;

    public C9189d(InterfaceC9053e interfaceC9053e, InterfaceC8995e interfaceC8995e) {
        super(interfaceC9053e, null);
        this.f26916c = interfaceC8995e;
    }

    @Override // sg.bigo.ads.common.InterfaceC9057f
    /* renamed from: a */
    public final void mo30436a(Map<String, Object> map, final InterfaceC9057f.a aVar) {
        new C9215j(this.f26916c.mo29998l(), map, this.f26910a, this.f26911b, new InterfaceC9166c() { // from class: sg.bigo.ads.controller.d.d.1
            @Override // sg.bigo.ads.controller.InterfaceC9185d
            /* renamed from: a */
            public final void mo29674a(int i2, int i3, int i4, String str, Object obj) {
                aVar.mo30437a(i3, i4, str);
            }

            @Override // sg.bigo.ads.controller.InterfaceC9185d
            /* renamed from: a */
            public final /* bridge */ /* synthetic */ void mo29675a(int i2, String str) {
                aVar.mo30438a(str);
            }
        }).m30976b();
    }
}
