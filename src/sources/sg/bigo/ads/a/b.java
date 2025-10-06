package sg.bigo.ads.a;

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
import sg.bigo.ads.a.a.a;
import sg.bigo.ads.a.a.b;

/* loaded from: classes4.dex */
final class b implements a.InterfaceC0321a {

    /* renamed from: c, reason: collision with root package name */
    private static final b f17482c = new b();

    /* renamed from: a, reason: collision with root package name */
    final sg.bigo.ads.a.a.a f17483a = new sg.bigo.ads.a.a.a();

    /* renamed from: d, reason: collision with root package name */
    private final int f17485d = 300000;

    /* renamed from: e, reason: collision with root package name */
    private final int f17486e = 200;

    /* renamed from: b, reason: collision with root package name */
    final Set<String> f17484b = new LinkedHashSet();

    /* renamed from: f, reason: collision with root package name */
    private final HashMap<String, Long> f17487f = new HashMap<>();

    /* renamed from: g, reason: collision with root package name */
    private int f17488g = 0;

    /* renamed from: h, reason: collision with root package name */
    private boolean f17489h = false;

    /* renamed from: i, reason: collision with root package name */
    private boolean f17490i = false;

    /* renamed from: j, reason: collision with root package name */
    private boolean f17491j = true;

    /* renamed from: k, reason: collision with root package name */
    private boolean f17492k = false;

    b() {
    }

    static /* synthetic */ String a(int i2) {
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

    public static b a() {
        return f17482c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        final String str;
        Iterator<String> it;
        if (!this.f17490i) {
            this.f17492k = false;
            return;
        }
        if (!this.f17492k) {
            sg.bigo.ads.common.k.a.a(0, 3, "ChromeTabsStatic", "The task of preload start.");
        }
        try {
            it = this.f17484b.iterator();
        } catch (Exception unused) {
            str = null;
        }
        if (!it.hasNext()) {
            sg.bigo.ads.common.k.a.a(0, 3, "ChromeTabsStatic", "The task of preload stop.");
            this.f17492k = false;
            return;
        }
        this.f17492k = true;
        str = it.next();
        try {
            this.f17484b.remove(str);
        } catch (Exception unused2) {
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        sg.bigo.ads.common.f.c.a(1, new Runnable() { // from class: sg.bigo.ads.a.b.3
            @Override // java.lang.Runnable
            public final void run() {
                CustomTabsSession a2;
                Long l2 = (Long) b.this.f17487f.get(str);
                if (l2 == null || SystemClock.elapsedRealtime() - l2.longValue() > PeriodicWorkRequest.MIN_PERIODIC_FLEX_MILLIS) {
                    Uri parse = Uri.parse(str);
                    sg.bigo.ads.a.a.a aVar = b.this.f17483a;
                    boolean mayLaunchUrl = (aVar.f17468a == null || (a2 = aVar.a()) == null) ? false : a2.mayLaunchUrl(parse, null, null);
                    sg.bigo.ads.common.k.a.a(0, 3, "ChromeTabsStatic", "Preload url state: " + mayLaunchUrl + ", url: " + str);
                    if (!mayLaunchUrl) {
                        sg.bigo.ads.core.d.a.a(3002, 10115, String.valueOf(str));
                    }
                    b.this.f17487f.put(str, Long.valueOf(SystemClock.elapsedRealtime()));
                } else {
                    sg.bigo.ads.common.k.a.a(0, 3, "ChromeTabsStatic", "The url that wait for preload has been preloaded before: " + str);
                }
                sg.bigo.ads.common.f.c.a(2, new Runnable() { // from class: sg.bigo.ads.a.b.3.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        b.this.e();
                    }
                }, 200L);
            }
        });
    }

    final boolean a(Context context) {
        String str;
        if (!this.f17491j) {
            sg.bigo.ads.common.k.a.a(0, 3, "ChromeTabsStatic", "Chrome service is unavailable.");
            return false;
        }
        boolean z = true;
        if (this.f17490i) {
            str = "Chrome service connected";
        } else {
            if (!this.f17489h) {
                this.f17489h = true;
                this.f17483a.f17470c = this;
                sg.bigo.ads.a.a.a aVar = this.f17483a;
                if (aVar.f17468a == null) {
                    b.a a2 = sg.bigo.ads.a.a.b.a(context);
                    if (a2 == null || !a2.f17476a) {
                        z = false;
                    } else {
                        aVar.f17469b = new sg.bigo.ads.a.a.c(aVar);
                        z = CustomTabsClient.bindCustomTabsService(context, a2.f17480e, aVar.f17469b);
                    }
                }
                if (!z) {
                    this.f17489h = false;
                    int i2 = this.f17488g;
                    this.f17488g = i2 + 1;
                    if (i2 < 3) {
                        this.f17491j = false;
                    }
                }
                return z;
            }
            str = "Chrome service connect trying.";
        }
        sg.bigo.ads.common.k.a.a(0, 3, "ChromeTabsStatic", str);
        return true;
    }

    final void b() {
        if (this.f17492k) {
            return;
        }
        e();
    }

    @Override // sg.bigo.ads.a.a.a.InterfaceC0321a
    public final void c() {
        sg.bigo.ads.common.k.a.a(0, 3, "ChromeTabsStatic", "Chrome tabs service connected.");
        this.f17490i = true;
        this.f17489h = false;
        b();
    }

    @Override // sg.bigo.ads.a.a.a.InterfaceC0321a
    public final void d() {
        sg.bigo.ads.common.k.a.a(0, 3, "ChromeTabsStatic", "Chrome tabs service disconnected.");
        this.f17490i = false;
        this.f17489h = false;
    }
}
