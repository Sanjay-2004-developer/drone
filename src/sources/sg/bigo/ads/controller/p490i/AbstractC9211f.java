package sg.bigo.ads.controller.p490i;

import java.util.Map;
import sg.bigo.ads.common.InterfaceC9053e;
import sg.bigo.ads.common.p471l.InterfaceC9081a;
import sg.bigo.ads.controller.InterfaceC9166c;
import sg.bigo.ads.controller.p481a.C9148b;
import sg.bigo.ads.controller.p490i.AbstractC9206a;

/* renamed from: sg.bigo.ads.controller.i.f */
/* loaded from: classes4.dex */
public abstract class AbstractC9211f<T extends InterfaceC9081a> extends AbstractC9206a<T> {

    /* renamed from: h */
    private final InterfaceC9166c f27121h;

    /* renamed from: i */
    private final Map<String, Object> f27122i;

    public AbstractC9211f(Map<String, Object> map, InterfaceC9053e interfaceC9053e, C9148b c9148b, InterfaceC9166c interfaceC9166c) {
        super(interfaceC9053e, c9148b);
        this.f27121h = interfaceC9166c;
        this.f27122i = map;
    }

    @Override // sg.bigo.ads.controller.p490i.AbstractC9206a
    /* renamed from: a */
    protected final void mo30971a(int i2, int i3, String str) {
        this.f27121h.mo29674a(m30969a(), i2, i3, str, null);
    }

    @Override // sg.bigo.ads.controller.p490i.AbstractC9206a
    /* renamed from: a */
    protected final void mo30974a(String str, Map<String, Object> map) {
        this.f27121h.mo29675a(m30969a(), str);
    }

    @Override // sg.bigo.ads.controller.p490i.AbstractC9206a
    /* renamed from: a */
    protected void mo30975a(AbstractC9206a.b bVar) {
        for (String str : this.f27122i.keySet()) {
            bVar.mo30983a(str, this.f27122i.get(str));
        }
    }
}
