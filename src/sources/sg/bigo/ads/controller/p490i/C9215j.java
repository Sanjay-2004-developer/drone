package sg.bigo.ads.controller.p490i;

import java.util.Map;
import java.util.concurrent.ExecutorService;
import sg.bigo.ads.common.InterfaceC9053e;
import sg.bigo.ads.common.p471l.InterfaceC9081a;
import sg.bigo.ads.common.p471l.p472a.RunnableC9086e;
import sg.bigo.ads.common.p471l.p473b.C9091d;
import sg.bigo.ads.controller.InterfaceC9166c;
import sg.bigo.ads.controller.p481a.C9148b;

/* renamed from: sg.bigo.ads.controller.i.j */
/* loaded from: classes4.dex */
public final class C9215j extends AbstractC9211f<C9091d> {

    /* renamed from: h */
    private final C9091d f27124h;

    public C9215j(String str, Map<String, Object> map, InterfaceC9053e interfaceC9053e, C9148b c9148b, InterfaceC9166c interfaceC9166c) {
        super(map, interfaceC9053e, c9148b, interfaceC9166c);
        this.f27124h = new C9091d(str);
    }

    @Override // sg.bigo.ads.controller.p490i.AbstractC9206a
    /* renamed from: c */
    protected final ExecutorService mo30977c() {
        return RunnableC9086e.m30565f();
    }

    @Override // sg.bigo.ads.controller.p490i.AbstractC9206a
    /* renamed from: f */
    protected final /* bridge */ /* synthetic */ InterfaceC9081a mo30980f() {
        return this.f27124h;
    }
}
