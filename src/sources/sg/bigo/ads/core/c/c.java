package sg.bigo.ads.core.c;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import com.iab.omid.library.bigosg.Omid;
import com.iab.omid.library.bigosg.b.e;
import com.iab.omid.library.bigosg.b.f;
import com.iab.omid.library.bigosg.b.h;
import com.iab.omid.library.bigosg.b.i;
import com.iab.omid.library.bigosg.b.j;
import com.iab.omid.library.bigosg.b.k;
import com.iab.omid.library.bigosg.b.l;
import com.iab.omid.library.bigosg.e.d;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public final class c extends sg.bigo.ads.common.d.c {

    /* renamed from: e, reason: collision with root package name */
    protected String f19464e;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private static final c f19466a = new c(0);
    }

    private c() {
        this.f19464e = "";
    }

    /* synthetic */ c(byte b2) {
        this();
    }

    @Override // sg.bigo.ads.common.d.c
    public final String a() {
        return "OMSDK";
    }

    public final b a(WebView webView, View... viewArr) {
        com.iab.omid.library.bigosg.b.b bVar;
        if (!this.f18466b) {
            return null;
        }
        try {
            com.iab.omid.library.bigosg.b.c a2 = com.iab.omid.library.bigosg.b.c.a(f.HTML_DISPLAY, h.BEGIN_TO_RENDER, i.NATIVE, i.NONE);
            j a3 = j.a("Bigosg", "4.1.2");
            d.a(a3, "Partner is null");
            d.a(webView, "WebView is null");
            bVar = com.iab.omid.library.bigosg.b.b.a(a2, new com.iab.omid.library.bigosg.b.d(a3, webView, null, null, null, e.HTML));
        } catch (Exception e2) {
            e = e2;
            bVar = null;
        }
        try {
            bVar.a(webView);
            for (View view : viewArr) {
                if (view != null) {
                    bVar.b(view);
                }
            }
            bVar.a();
            sg.bigo.ads.common.k.a.a(0, 3, "OMSDK", "createHtmlOmsdkEvent success, AdSession Id: " + bVar.c());
            return new b(bVar, null);
        } catch (Exception e3) {
            e = e3;
            sg.bigo.ads.common.k.a.b("OMSDK", "createHtmlOmsdkEvent error: " + e.getMessage());
            if (bVar != null) {
                bVar.b();
            }
            return null;
        }
    }

    public final b a(List<sg.bigo.ads.core.c.a> list, boolean z, View view, View... viewArr) {
        com.iab.omid.library.bigosg.b.b bVar;
        com.iab.omid.library.bigosg.b.a.b bVar2;
        String str;
        if (!this.f18466b) {
            str = "Fail to create native OM AdSession: OMSDK is not ready";
        } else if (list == null) {
            str = "Fail to create native OM AdSession: OM configs is null";
        } else {
            try {
                j a2 = j.a("Bigosg", "4.1.2");
                ArrayList arrayList = new ArrayList();
                for (sg.bigo.ads.core.c.a aVar : list) {
                    if (!TextUtils.isEmpty(aVar.f19444a)) {
                        String str2 = aVar.f19445b;
                        URL url = new URL(aVar.f19444a);
                        String str3 = aVar.f19446c;
                        d.a(str2, "VendorKey is null or empty");
                        d.a(url, "ResourceURL is null");
                        d.a(str3, "VerificationParameters is null or empty");
                        arrayList.add(new k(str2, url, str3));
                        sg.bigo.ads.common.k.a.a(0, 3, "OMSDK", "Create verificationScriptResource: " + aVar.f19445b + " " + aVar.f19444a + " " + aVar.f19446c);
                    }
                }
                if (arrayList.size() == 0) {
                    sg.bigo.ads.common.k.a.b("OMSDK", "Fail to create native OM AdSession: no verification script resources");
                    return null;
                }
                String str4 = this.f18465a;
                d.a(a2, "Partner is null");
                d.a((Object) str4, "OM SDK JS script content is null");
                d.a(arrayList, "VerificationScriptResources is null");
                bVar = com.iab.omid.library.bigosg.b.b.a(com.iab.omid.library.bigosg.b.c.a(z ? f.VIDEO : f.NATIVE_DISPLAY, h.BEGIN_TO_RENDER, i.NATIVE, z ? i.NATIVE : i.NONE), new com.iab.omid.library.bigosg.b.d(a2, null, str4, arrayList, "", e.NATIVE));
                try {
                    bVar.a(view);
                    if (viewArr != null) {
                        for (View view2 : viewArr) {
                            if (view2 != null) {
                                bVar.b(view2);
                            }
                        }
                    }
                    if (z) {
                        l lVar = (l) bVar;
                        d.a(bVar, "AdSession is null");
                        if (!(i.NATIVE == lVar.f8241a.f8191b)) {
                            throw new IllegalStateException("Cannot create MediaEvents for JavaScript AdSession");
                        }
                        if (lVar.f8244d) {
                            throw new IllegalStateException("AdSession is started");
                        }
                        d.a(lVar);
                        if (lVar.f8243c.f8295c != null) {
                            throw new IllegalStateException("MediaEvents already exists for AdSession");
                        }
                        bVar2 = new com.iab.omid.library.bigosg.b.a.b(lVar);
                        lVar.f8243c.f8295c = bVar2;
                    } else {
                        bVar2 = null;
                    }
                    bVar.a();
                    sg.bigo.ads.common.k.a.a(0, 3, "OMSDK", "Create native OM AdSession success, AdSession Id: " + bVar.c());
                    return new b(bVar, bVar2);
                } catch (Exception e2) {
                    e = e2;
                    sg.bigo.ads.common.k.a.b("OMSDK", "Fail to create native OM Session: : " + e.getMessage());
                    if (bVar != null) {
                        bVar.b();
                    }
                    return null;
                }
            } catch (Exception e3) {
                e = e3;
                bVar = null;
            }
        }
        sg.bigo.ads.common.k.a.b("OMSDK", str);
        return null;
    }

    public final void a(Context context, String str) {
        try {
            Omid.a(context);
            sg.bigo.ads.common.k.a.a("OMSDK", "OM SDK initialized successfully.");
            this.f19464e = str;
            sg.bigo.ads.common.f.c.a(1, new Runnable() { // from class: sg.bigo.ads.core.c.c.1
                @Override // java.lang.Runnable
                public final void run() {
                    c cVar = c.this;
                    if (!cVar.j()) {
                        cVar.c("https://gdl.news-cdn.site/as/bigo-ad-creatives/7h5/M09/FD/6B/qvsbAF5g1KaIOSQ7AACyEETvrcoABLLjgDvdTQAALIo1432.js");
                        return;
                    }
                    cVar.f18465a = cVar.i();
                    if (TextUtils.isEmpty(cVar.f18465a)) {
                        cVar.c("https://gdl.news-cdn.site/as/bigo-ad-creatives/7h5/M09/FD/6B/qvsbAF5g1KaIOSQ7AACyEETvrcoABLLjgDvdTQAALIo1432.js");
                        return;
                    }
                    sg.bigo.ads.common.k.a.a("OMSDK", "Fetch omsdk-v1.js from file successfully.");
                    cVar.f18466b = true;
                    cVar.g();
                }
            });
        } catch (Throwable th) {
            sg.bigo.ads.common.k.a.a(1, 5, "OMSDK", "Failed to initialize OM SDK initialize: " + th.getMessage());
        }
    }

    @Override // sg.bigo.ads.common.d.c
    public final void a(String str) {
        sg.bigo.ads.common.o.a.b(str);
    }

    @Override // sg.bigo.ads.common.d.c
    public final boolean a(String str, String str2) {
        return (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || str.equals(str2)) ? false : true;
    }

    @Override // sg.bigo.ads.common.d.c
    public final String b() {
        return sg.bigo.ads.common.j.e();
    }

    @Override // sg.bigo.ads.common.d.c
    public final boolean b(String str) {
        return str.contains("omidGlobal");
    }

    @Override // sg.bigo.ads.common.d.c
    public final String c() {
        return "omsdk-v1.js";
    }

    @Override // sg.bigo.ads.common.d.c
    public final String d() {
        return "https://gdl.news-cdn.site/as/bigo-ad-creatives/7h5/M09/FD/6B/qvsbAF5g1KaIOSQ7AACyEETvrcoABLLjgDvdTQAALIo1432.js";
    }

    public final String d(String str) {
        try {
            return com.iab.omid.library.bigosg.c.a(this.f18465a, str);
        } catch (Exception unused) {
            return str;
        }
    }

    @Override // sg.bigo.ads.common.d.c
    public final String e() {
        return this.f19464e;
    }

    @Override // sg.bigo.ads.common.d.c
    public final String f() {
        return sg.bigo.ads.common.o.a.g();
    }
}
