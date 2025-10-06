package sg.bigo.ads.controller.p490i;

import java.util.Map;
import java.util.concurrent.ExecutorService;
import sg.bigo.ads.common.InterfaceC9053e;
import sg.bigo.ads.common.p471l.InterfaceC9081a;
import sg.bigo.ads.common.p471l.p472a.RunnableC9086e;
import sg.bigo.ads.controller.InterfaceC9166c;
import sg.bigo.ads.controller.p481a.C9148b;
import sg.bigo.ads.controller.p481a.C9151e;

/* renamed from: sg.bigo.ads.controller.i.k */
/* loaded from: classes4.dex */
public final class C9216k extends AbstractC9211f<C9151e> {
    public C9216k(Map<String, Object> map, InterfaceC9053e interfaceC9053e, C9148b c9148b, InterfaceC9166c interfaceC9166c) {
        super(map, interfaceC9053e, c9148b, interfaceC9166c);
    }

    @Override // sg.bigo.ads.controller.p490i.AbstractC9206a
    /* renamed from: c */
    protected final ExecutorService mo30977c() {
        return RunnableC9086e.m30565f();
    }

    @Override // sg.bigo.ads.controller.p490i.AbstractC9206a
    /* renamed from: f */
    protected final /* synthetic */ InterfaceC9081a mo30980f() {
        return this.f27095c.m30853a("/Ad/ReportUniData");
    }
}
