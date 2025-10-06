package sg.bigo.ads.controller.p488g;

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import sg.bigo.ads.api.core.InterfaceC9007c;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.core.p498d.C9252a;
import sg.bigo.ads.p445a.C8924a;

/* renamed from: sg.bigo.ads.controller.g.b */
/* loaded from: classes4.dex */
public final class C9202b implements C8924a.c {

    /* renamed from: a */
    String f27059a;

    /* renamed from: b */
    String f27060b;

    /* renamed from: c */
    String f27061c;

    /* renamed from: f */
    private final String f27064f;

    /* renamed from: g */
    private final InterfaceC9007c f27065g;

    /* renamed from: h */
    private final C9201a f27066h;

    /* renamed from: k */
    private boolean f27069k;

    /* renamed from: n */
    private int f27072n;

    /* renamed from: e */
    private final String f27063e = "ChromeTabStatSession";

    /* renamed from: i */
    private long f27067i = -1;

    /* renamed from: j */
    private int f27068j = 0;

    /* renamed from: l */
    private boolean f27070l = false;

    /* renamed from: m */
    private boolean f27071m = false;

    /* renamed from: d */
    protected long f27062d = -1;

    public C9202b(String str, InterfaceC9007c interfaceC9007c, C9201a c9201a) {
        this.f27064f = str;
        this.f27065g = interfaceC9007c;
        this.f27066h = c9201a;
    }

    /* renamed from: a */
    private void m30940a(int i2) {
        if (this.f27069k || this.f27065g == null) {
            return;
        }
        this.f27069k = true;
        this.f27072n = i2;
        C9252a.m31146a(this.f27065g, this.f27064f, this.f27072n, i2 == 1 ? 100 : 0, this.f27062d > 0 ? SystemClock.elapsedRealtime() - this.f27062d : 0L, m30941g(), -1, 2, m30942h());
    }

    /* renamed from: g */
    private boolean m30941g() {
        C9201a c9201a = this.f27066h;
        return c9201a != null && c9201a.f27041d;
    }

    /* renamed from: h */
    private Map<String, String> m30942h() {
        if (!this.f27071m && TextUtils.isEmpty(this.f27059a) && TextUtils.isEmpty(this.f27061c) && TextUtils.isEmpty(this.f27060b)) {
            return null;
        }
        HashMap hashMap = new HashMap();
        if (this.f27071m) {
            hashMap.put("tab_aborted", "1");
        }
        if (!TextUtils.isEmpty(this.f27059a)) {
            hashMap.put("chrome_pkg", this.f27059a);
        }
        if (!TextUtils.isEmpty(this.f27061c)) {
            hashMap.put("is_chrome_def", TextUtils.equals(this.f27059a, this.f27061c) ? "1" : "0");
        }
        if (!TextUtils.isEmpty(this.f27060b)) {
            hashMap.put("chrome_ver", this.f27060b);
        }
        return hashMap;
    }

    @Override // sg.bigo.ads.p445a.C8924a.c
    /* renamed from: a */
    public final void mo29454a() {
        C9080a.m30531a(0, 3, "ChromeTabStatSession", "Chrome tabs shown: " + this.f27064f);
        InterfaceC9007c interfaceC9007c = this.f27065g;
        if (interfaceC9007c != null) {
            C9252a.m31139a(interfaceC9007c, 0, 0L, m30941g(), -1, 2, m30942h());
        }
        this.f27067i = SystemClock.elapsedRealtime();
    }

    @Override // sg.bigo.ads.p445a.C8924a.c
    /* renamed from: b */
    public final void mo29455b() {
        InterfaceC9007c interfaceC9007c;
        C9080a.m30531a(0, 3, "ChromeTabStatSession", "Chrome tabs page started: " + this.f27064f);
        this.f27062d = SystemClock.elapsedRealtime();
        this.f27068j = this.f27068j + 1;
        if (this.f27070l || (interfaceC9007c = this.f27065g) == null) {
            return;
        }
        this.f27070l = true;
        C9252a.m31139a(interfaceC9007c, 1, SystemClock.elapsedRealtime() - this.f27067i, m30941g(), -1, 2, m30942h());
    }

    @Override // sg.bigo.ads.p445a.C8924a.c
    /* renamed from: c */
    public final void mo29456c() {
        this.f27071m = true;
        C9080a.m30531a(0, 3, "ChromeTabStatSession", "Chrome tabs page aborted: " + this.f27064f);
    }

    @Override // sg.bigo.ads.p445a.C8924a.c
    /* renamed from: d */
    public final void mo29457d() {
        C9080a.m30531a(0, 3, "ChromeTabStatSession", "Chrome tabs page failed: " + this.f27064f);
        m30940a(0);
    }

    @Override // sg.bigo.ads.p445a.C8924a.c
    /* renamed from: e */
    public final void mo29458e() {
        C9080a.m30531a(0, 3, "ChromeTabStatSession", "Chrome tabs page finished: " + this.f27064f);
        m30940a(1);
    }

    @Override // sg.bigo.ads.p445a.C8924a.c
    /* renamed from: f */
    public final void mo29459f() {
        C9080a.m30531a(0, 3, "ChromeTabStatSession", "Chrome tabs hidden: " + this.f27064f);
        m30940a(this.f27062d < 0 ? 2 : 3);
        InterfaceC9007c interfaceC9007c = this.f27065g;
        if (interfaceC9007c != null) {
            C9252a.m31137a(interfaceC9007c, this.f27072n, SystemClock.elapsedRealtime() - this.f27067i, this.f27068j, 0, m30941g(), -1, 2, m30942h());
        }
    }
}
