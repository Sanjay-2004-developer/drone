package sg.bigo.ads.controller.g;

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import sg.bigo.ads.a.a;

/* loaded from: classes4.dex */
public final class b implements a.c {

    /* renamed from: a, reason: collision with root package name */
    String f19195a;

    /* renamed from: b, reason: collision with root package name */
    String f19196b;

    /* renamed from: c, reason: collision with root package name */
    String f19197c;

    /* renamed from: f, reason: collision with root package name */
    private final String f19200f;

    /* renamed from: g, reason: collision with root package name */
    private final sg.bigo.ads.api.core.c f19201g;

    /* renamed from: h, reason: collision with root package name */
    private final a f19202h;

    /* renamed from: k, reason: collision with root package name */
    private boolean f19205k;

    /* renamed from: n, reason: collision with root package name */
    private int f19208n;

    /* renamed from: e, reason: collision with root package name */
    private final String f19199e = "ChromeTabStatSession";

    /* renamed from: i, reason: collision with root package name */
    private long f19203i = -1;

    /* renamed from: j, reason: collision with root package name */
    private int f19204j = 0;

    /* renamed from: l, reason: collision with root package name */
    private boolean f19206l = false;

    /* renamed from: m, reason: collision with root package name */
    private boolean f19207m = false;

    /* renamed from: d, reason: collision with root package name */
    protected long f19198d = -1;

    public b(String str, sg.bigo.ads.api.core.c cVar, a aVar) {
        this.f19200f = str;
        this.f19201g = cVar;
        this.f19202h = aVar;
    }

    private void a(int i2) {
        if (this.f19205k || this.f19201g == null) {
            return;
        }
        this.f19205k = true;
        this.f19208n = i2;
        sg.bigo.ads.core.d.a.a(this.f19201g, this.f19200f, this.f19208n, i2 == 1 ? 100 : 0, this.f19198d > 0 ? SystemClock.elapsedRealtime() - this.f19198d : 0L, g(), -1, 2, h());
    }

    private boolean g() {
        a aVar = this.f19202h;
        return aVar != null && aVar.f19177d;
    }

    private Map<String, String> h() {
        if (!this.f19207m && TextUtils.isEmpty(this.f19195a) && TextUtils.isEmpty(this.f19197c) && TextUtils.isEmpty(this.f19196b)) {
            return null;
        }
        HashMap hashMap = new HashMap();
        if (this.f19207m) {
            hashMap.put("tab_aborted", "1");
        }
        if (!TextUtils.isEmpty(this.f19195a)) {
            hashMap.put("chrome_pkg", this.f19195a);
        }
        if (!TextUtils.isEmpty(this.f19197c)) {
            hashMap.put("is_chrome_def", TextUtils.equals(this.f19195a, this.f19197c) ? "1" : "0");
        }
        if (!TextUtils.isEmpty(this.f19196b)) {
            hashMap.put("chrome_ver", this.f19196b);
        }
        return hashMap;
    }

    @Override // sg.bigo.ads.a.a.c
    public final void a() {
        sg.bigo.ads.common.k.a.a(0, 3, "ChromeTabStatSession", "Chrome tabs shown: " + this.f19200f);
        sg.bigo.ads.api.core.c cVar = this.f19201g;
        if (cVar != null) {
            sg.bigo.ads.core.d.a.a(cVar, 0, 0L, g(), -1, 2, h());
        }
        this.f19203i = SystemClock.elapsedRealtime();
    }

    @Override // sg.bigo.ads.a.a.c
    public final void b() {
        sg.bigo.ads.api.core.c cVar;
        sg.bigo.ads.common.k.a.a(0, 3, "ChromeTabStatSession", "Chrome tabs page started: " + this.f19200f);
        this.f19198d = SystemClock.elapsedRealtime();
        this.f19204j = this.f19204j + 1;
        if (this.f19206l || (cVar = this.f19201g) == null) {
            return;
        }
        this.f19206l = true;
        sg.bigo.ads.core.d.a.a(cVar, 1, SystemClock.elapsedRealtime() - this.f19203i, g(), -1, 2, h());
    }

    @Override // sg.bigo.ads.a.a.c
    public final void c() {
        this.f19207m = true;
        sg.bigo.ads.common.k.a.a(0, 3, "ChromeTabStatSession", "Chrome tabs page aborted: " + this.f19200f);
    }

    @Override // sg.bigo.ads.a.a.c
    public final void d() {
        sg.bigo.ads.common.k.a.a(0, 3, "ChromeTabStatSession", "Chrome tabs page failed: " + this.f19200f);
        a(0);
    }

    @Override // sg.bigo.ads.a.a.c
    public final void e() {
        sg.bigo.ads.common.k.a.a(0, 3, "ChromeTabStatSession", "Chrome tabs page finished: " + this.f19200f);
        a(1);
    }

    @Override // sg.bigo.ads.a.a.c
    public final void f() {
        sg.bigo.ads.common.k.a.a(0, 3, "ChromeTabStatSession", "Chrome tabs hidden: " + this.f19200f);
        a(this.f19198d < 0 ? 2 : 3);
        sg.bigo.ads.api.core.c cVar = this.f19201g;
        if (cVar != null) {
            sg.bigo.ads.core.d.a.a(cVar, this.f19208n, SystemClock.elapsedRealtime() - this.f19203i, this.f19204j, 0, g(), -1, 2, h());
        }
    }
}
