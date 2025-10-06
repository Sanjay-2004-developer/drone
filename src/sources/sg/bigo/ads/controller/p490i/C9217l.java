package sg.bigo.ads.controller.p490i;

import com.ironsource.sdk.constants.C7199b;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import sg.bigo.ads.common.InterfaceC9053e;
import sg.bigo.ads.common.p471l.C9099f;
import sg.bigo.ads.common.p471l.p472a.RunnableC9086e;
import sg.bigo.ads.controller.p481a.C9148b;
import sg.bigo.ads.controller.p481a.C9151e;
import sg.bigo.ads.controller.p490i.AbstractC9206a;

/* renamed from: sg.bigo.ads.controller.i.l */
/* loaded from: classes4.dex */
public final class C9217l extends AbstractC9206a<C9151e> {

    /* renamed from: h */
    private a f27125h;

    /* renamed from: sg.bigo.ads.controller.i.l$a */
    public interface a {
        /* renamed from: a */
        void mo30861a(String str, int i2, int i3, int i4, String str2, Map<String, Object> map);

        /* renamed from: a */
        void mo30862a(String str, int i2, String str2, Map<String, Object> map);
    }

    public C9217l(InterfaceC9053e interfaceC9053e, C9148b c9148b, a aVar) {
        super(interfaceC9053e, c9148b);
        this.f27125h = aVar;
    }

    @Override // sg.bigo.ads.controller.p490i.AbstractC9206a
    /* renamed from: a */
    protected final void mo30971a(int i2, int i3, String str) {
    }

    @Override // sg.bigo.ads.controller.p490i.AbstractC9206a
    /* renamed from: a */
    protected final void mo30972a(String str, int i2, int i3, String str2, Map<String, Object> map) {
        super.mo30972a(str, i2, i3, str2, map);
        a aVar = this.f27125h;
        if (aVar != null) {
            aVar.mo30861a(str, m30969a(), i2, i3, str2, map);
        }
    }

    @Override // sg.bigo.ads.controller.p490i.AbstractC9206a
    /* renamed from: a */
    protected final void mo30973a(String str, String str2, Map<String, Object> map) {
        super.mo30973a(str, str2, map);
        a aVar = this.f27125h;
        if (aVar != null) {
            aVar.mo30862a(str, m30969a(), str2, map);
        }
    }

    @Override // sg.bigo.ads.controller.p490i.AbstractC9206a
    /* renamed from: a */
    protected final void mo30974a(String str, Map<String, Object> map) {
    }

    @Override // sg.bigo.ads.controller.p490i.AbstractC9206a
    /* renamed from: a */
    protected final void mo30975a(AbstractC9206a.b bVar) {
    }

    @Override // sg.bigo.ads.controller.p490i.AbstractC9206a
    /* renamed from: c */
    protected final ExecutorService mo30977c() {
        return RunnableC9086e.m30561b();
    }

    @Override // sg.bigo.ads.controller.p490i.AbstractC9206a
    /* renamed from: d */
    protected final C9099f mo30978d() {
        return C9099f.m30588a(C7199b.f17714J);
    }

    @Override // sg.bigo.ads.controller.p490i.AbstractC9206a
    /* renamed from: e */
    protected final long mo30979e() {
        return this.f27095c != null ? this.f27095c.f26613a.f26550l.f26608a : super.mo30979e();
    }

    @Override // sg.bigo.ads.controller.p490i.AbstractC9206a
    /* renamed from: f */
    protected final /* synthetic */ C9151e mo30980f() {
        return this.f27095c.m30853a("/Ad/GetSDKConfig");
    }

    @Override // sg.bigo.ads.controller.p490i.AbstractC9206a
    /* renamed from: h */
    protected final boolean mo30982h() {
        return false;
    }
}
