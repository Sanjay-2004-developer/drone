package sg.bigo.ads.core.p509h;

import android.text.TextUtils;
import sg.bigo.ads.api.p454a.C8996f;
import sg.bigo.ads.common.C9077j;
import sg.bigo.ads.common.p461d.AbstractC9052c;
import sg.bigo.ads.common.p465f.C9060c;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.p477o.C9108a;

/* renamed from: sg.bigo.ads.core.h.a */
/* loaded from: classes4.dex */
public final class C9302a extends AbstractC9052c {

    /* renamed from: e */
    private static final C9302a f27570e = new C9302a();

    /* renamed from: f */
    private final String f27571f;

    private C9302a() {
        boolean mo30001a = C8996f.f26026a.mo29995i().mo30001a(0);
        this.f27571f = C8996f.f26026a.mo29996j();
        if (mo30001a) {
            C9060c.m30439a(1, new Runnable() { // from class: sg.bigo.ads.core.h.a.1
                @Override // java.lang.Runnable
                public final void run() {
                    C9302a.m31344a(C9302a.this);
                }
            });
        }
    }

    /* renamed from: a */
    static /* synthetic */ void m31344a(C9302a c9302a) {
        if (c9302a.m30372j()) {
            c9302a.f26237a = c9302a.m30371i();
            if (!TextUtils.isEmpty(c9302a.f26237a)) {
                C9080a.m30533a("BannerJsManager", "Fetch banner js from file successfully.");
                c9302a.f26238b = true;
            }
        }
        c9302a.m30369g();
    }

    /* renamed from: k */
    public static C9302a m31345k() {
        return f27570e;
    }

    @Override // sg.bigo.ads.common.p461d.AbstractC9052c
    /* renamed from: a */
    public final String mo30358a() {
        return "BannerJsManager";
    }

    @Override // sg.bigo.ads.common.p461d.AbstractC9052c
    /* renamed from: a */
    public final void mo30359a(String str) {
        C9108a.m30633c(str);
    }

    @Override // sg.bigo.ads.common.p461d.AbstractC9052c
    /* renamed from: a */
    public final boolean mo30360a(String str, String str2) {
        return (TextUtils.isEmpty(str) || TextUtils.equals(str, str2)) ? false : true;
    }

    @Override // sg.bigo.ads.common.p461d.AbstractC9052c
    /* renamed from: b */
    public final String mo30361b() {
        return C9077j.m30521f();
    }

    @Override // sg.bigo.ads.common.p461d.AbstractC9052c
    /* renamed from: b */
    public final boolean mo30363b(String str) {
        return true;
    }

    @Override // sg.bigo.ads.common.p461d.AbstractC9052c
    /* renamed from: c */
    public final String mo30364c() {
        return "banner_insert_js.js";
    }

    @Override // sg.bigo.ads.common.p461d.AbstractC9052c
    /* renamed from: d */
    public final String mo30366d() {
        return null;
    }

    @Override // sg.bigo.ads.common.p461d.AbstractC9052c
    /* renamed from: e */
    public final String mo30367e() {
        return this.f27571f;
    }

    @Override // sg.bigo.ads.common.p461d.AbstractC9052c
    /* renamed from: f */
    public final String mo30368f() {
        return C9108a.m30644h();
    }
}
