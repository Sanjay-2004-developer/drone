package sg.bigo.ads.controller.i;

import java.util.Map;
import java.util.concurrent.ExecutorService;
import sg.bigo.ads.controller.i.a;

/* loaded from: classes4.dex */
public final class l extends sg.bigo.ads.controller.i.a<sg.bigo.ads.controller.a.e> {

    /* renamed from: h, reason: collision with root package name */
    private a f19261h;

    public interface a {
        void a(String str, int i2, int i3, int i4, String str2, Map<String, Object> map);

        void a(String str, int i2, String str2, Map<String, Object> map);
    }

    public l(sg.bigo.ads.common.e eVar, sg.bigo.ads.controller.a.b bVar, a aVar) {
        super(eVar, bVar);
        this.f19261h = aVar;
    }

    @Override // sg.bigo.ads.controller.i.a
    protected final void a(int i2, int i3, String str) {
    }

    @Override // sg.bigo.ads.controller.i.a
    protected final void a(String str, int i2, int i3, String str2, Map<String, Object> map) {
        super.a(str, i2, i3, str2, map);
        a aVar = this.f19261h;
        if (aVar != null) {
            aVar.a(str, a(), i2, i3, str2, map);
        }
    }

    @Override // sg.bigo.ads.controller.i.a
    protected final void a(String str, String str2, Map<String, Object> map) {
        super.a(str, str2, map);
        a aVar = this.f19261h;
        if (aVar != null) {
            aVar.a(str, a(), str2, map);
        }
    }

    @Override // sg.bigo.ads.controller.i.a
    protected final void a(String str, Map<String, Object> map) {
    }

    @Override // sg.bigo.ads.controller.i.a
    protected final void a(a.b bVar) {
    }

    @Override // sg.bigo.ads.controller.i.a
    protected final ExecutorService c() {
        return sg.bigo.ads.common.l.a.e.b();
    }

    @Override // sg.bigo.ads.controller.i.a
    protected final sg.bigo.ads.common.l.f d() {
        return sg.bigo.ads.common.l.f.a(com.ironsource.sdk.constants.b.J);
    }

    @Override // sg.bigo.ads.controller.i.a
    protected final long e() {
        return this.f19231c != null ? this.f19231c.f18841a.f18778l.f18836a : super.e();
    }

    @Override // sg.bigo.ads.controller.i.a
    protected final /* synthetic */ sg.bigo.ads.controller.a.e f() {
        return this.f19231c.a("/Ad/GetSDKConfig");
    }

    @Override // sg.bigo.ads.controller.i.a
    protected final boolean h() {
        return false;
    }
}
