package sg.bigo.ads.p445a;

import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.browser.customtabs.CustomTabsClient;
import androidx.browser.customtabs.CustomTabsSession;
import androidx.work.PeriodicWorkRequest;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import sg.bigo.ads.common.p465f.C9060c;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.core.p498d.C9252a;
import sg.bigo.ads.p445a.p446a.C8925a;
import sg.bigo.ads.p445a.p446a.C8926b;
import sg.bigo.ads.p445a.p446a.C8927c;

/* renamed from: sg.bigo.ads.a.b */
/* loaded from: classes4.dex */
final class C8929b implements C8925a.a {

    /* renamed from: c */
    private static final C8929b f25182c = new C8929b();

    /* renamed from: a */
    final C8925a f25183a = new C8925a();

    /* renamed from: d */
    private final int f25185d = 300000;

    /* renamed from: e */
    private final int f25186e = 200;

    /* renamed from: b */
    final Set<String> f25184b = new LinkedHashSet();

    /* renamed from: f */
    private final HashMap<String, Long> f25187f = new HashMap<>();

    /* renamed from: g */
    private int f25188g = 0;

    /* renamed from: h */
    private boolean f25189h = false;

    /* renamed from: i */
    private boolean f25190i = false;

    /* renamed from: j */
    private boolean f25191j = true;

    /* renamed from: k */
    private boolean f25192k = false;

    C8929b() {
    }

    /* renamed from: a */
    static /* synthetic */ String m29460a(int i2) {
        switch (i2) {
            case 1:
                return "Navigation Started";
            case 2:
                return "Navigation Finished";
            case 3:
                return "Navigation Failed";
            case 4:
                return "Navigation Aborted";
            case 5:
                return "Tab Shown";
            case 6:
                return "Tab Hidden";
            default:
                return "Unknown Event";
        }
    }

    /* renamed from: a */
    public static C8929b m29462a() {
        return f25182c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m29465e() {
        final String str;
        Iterator<String> it;
        if (!this.f25190i) {
            this.f25192k = false;
            return;
        }
        if (!this.f25192k) {
            C9080a.m30531a(0, 3, "ChromeTabsStatic", "The task of preload start.");
        }
        try {
            it = this.f25184b.iterator();
        } catch (Exception unused) {
            str = null;
        }
        if (!it.hasNext()) {
            C9080a.m30531a(0, 3, "ChromeTabsStatic", "The task of preload stop.");
            this.f25192k = false;
            return;
        }
        this.f25192k = true;
        str = it.next();
        try {
            this.f25184b.remove(str);
        } catch (Exception unused2) {
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C9060c.m30439a(1, new Runnable() { // from class: sg.bigo.ads.a.b.3
            @Override // java.lang.Runnable
            public final void run() {
                CustomTabsSession m29444a;
                Long l2 = (Long) C8929b.this.f25187f.get(str);
                if (l2 == null || SystemClock.elapsedRealtime() - l2.longValue() > PeriodicWorkRequest.MIN_PERIODIC_FLEX_MILLIS) {
                    Uri parse = Uri.parse(str);
                    C8925a c8925a = C8929b.this.f25183a;
                    boolean mayLaunchUrl = (c8925a.f25168a == null || (m29444a = c8925a.m29444a()) == null) ? false : m29444a.mayLaunchUrl(parse, null, null);
                    C9080a.m30531a(0, 3, "ChromeTabsStatic", "Preload url state: " + mayLaunchUrl + ", url: " + str);
                    if (!mayLaunchUrl) {
                        C9252a.m31116a(3002, 10115, String.valueOf(str));
                    }
                    C8929b.this.f25187f.put(str, Long.valueOf(SystemClock.elapsedRealtime()));
                } else {
                    C9080a.m30531a(0, 3, "ChromeTabsStatic", "The url that wait for preload has been preloaded before: " + str);
                }
                C9060c.m30440a(2, new Runnable() { // from class: sg.bigo.ads.a.b.3.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        C8929b.this.m29465e();
                    }
                }, 200L);
            }
        });
    }

    /* renamed from: a */
    final boolean m29466a(Context context) {
        String str;
        if (!this.f25191j) {
            C9080a.m30531a(0, 3, "ChromeTabsStatic", "Chrome service is unavailable.");
            return false;
        }
        boolean z = true;
        if (this.f25190i) {
            str = "Chrome service connected";
        } else {
            if (!this.f25189h) {
                this.f25189h = true;
                this.f25183a.f25170c = this;
                C8925a c8925a = this.f25183a;
                if (c8925a.f25168a == null) {
                    C8926b.a m29453a = C8926b.m29453a(context);
                    if (m29453a == null || !m29453a.f25176a) {
                        z = false;
                    } else {
                        c8925a.f25169b = new C8927c(c8925a);
                        z = CustomTabsClient.bindCustomTabsService(context, m29453a.f25180e, c8925a.f25169b);
                    }
                }
                if (!z) {
                    this.f25189h = false;
                    int i2 = this.f25188g;
                    this.f25188g = i2 + 1;
                    if (i2 < 3) {
                        this.f25191j = false;
                    }
                }
                return z;
            }
            str = "Chrome service connect trying.";
        }
        C9080a.m30531a(0, 3, "ChromeTabsStatic", str);
        return true;
    }

    /* renamed from: b */
    final void m29467b() {
        if (this.f25192k) {
            return;
        }
        m29465e();
    }

    @Override // sg.bigo.ads.p445a.p446a.C8925a.a
    /* renamed from: c */
    public final void mo29447c() {
        C9080a.m30531a(0, 3, "ChromeTabsStatic", "Chrome tabs service connected.");
        this.f25190i = true;
        this.f25189h = false;
        m29467b();
    }

    @Override // sg.bigo.ads.p445a.p446a.C8925a.a
    /* renamed from: d */
    public final void mo29448d() {
        C9080a.m30531a(0, 3, "ChromeTabsStatic", "Chrome tabs service disconnected.");
        this.f25190i = false;
        this.f25189h = false;
    }
}
