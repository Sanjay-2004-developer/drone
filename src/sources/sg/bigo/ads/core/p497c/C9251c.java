package sg.bigo.ads.core.p497c;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import com.iab.omid.library.bigosg.C6616c;
import com.iab.omid.library.bigosg.Omid;
import com.iab.omid.library.bigosg.p294b.AbstractC6605b;
import com.iab.omid.library.bigosg.p294b.C6606c;
import com.iab.omid.library.bigosg.p294b.C6607d;
import com.iab.omid.library.bigosg.p294b.C6613j;
import com.iab.omid.library.bigosg.p294b.C6614k;
import com.iab.omid.library.bigosg.p294b.C6615l;
import com.iab.omid.library.bigosg.p294b.EnumC6608e;
import com.iab.omid.library.bigosg.p294b.EnumC6609f;
import com.iab.omid.library.bigosg.p294b.EnumC6611h;
import com.iab.omid.library.bigosg.p294b.EnumC6612i;
import com.iab.omid.library.bigosg.p294b.p295a.C6602b;
import com.iab.omid.library.bigosg.p298e.C6630d;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import sg.bigo.ads.common.C9077j;
import sg.bigo.ads.common.p461d.AbstractC9052c;
import sg.bigo.ads.common.p465f.C9060c;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.p477o.C9108a;

/* renamed from: sg.bigo.ads.core.c.c */
/* loaded from: classes4.dex */
public final class C9251c extends AbstractC9052c {

    /* renamed from: e */
    protected String f27328e;

    /* renamed from: sg.bigo.ads.core.c.c$a */
    public static class a {

        /* renamed from: a */
        private static final C9251c f27330a = new C9251c(0);
    }

    private C9251c() {
        this.f27328e = "";
    }

    /* synthetic */ C9251c(byte b2) {
        this();
    }

    @Override // sg.bigo.ads.common.p461d.AbstractC9052c
    /* renamed from: a */
    public final String mo30358a() {
        return "OMSDK";
    }

    /* renamed from: a */
    public final C9250b m31107a(WebView webView, View... viewArr) {
        AbstractC6605b abstractC6605b;
        if (!this.f26238b) {
            return null;
        }
        try {
            C6606c m19470a = C6606c.m19470a(EnumC6609f.HTML_DISPLAY, EnumC6611h.BEGIN_TO_RENDER, EnumC6612i.NATIVE, EnumC6612i.NONE);
            C6613j m19471a = C6613j.m19471a("Bigosg", "4.1.2");
            C6630d.m19521a(m19471a, "Partner is null");
            C6630d.m19521a(webView, "WebView is null");
            abstractC6605b = AbstractC6605b.m19464a(m19470a, new C6607d(m19471a, webView, null, null, null, EnumC6608e.HTML));
        } catch (Exception e2) {
            e = e2;
            abstractC6605b = null;
        }
        try {
            abstractC6605b.mo19466a(webView);
            for (View view : viewArr) {
                if (view != null) {
                    abstractC6605b.mo19468b(view);
                }
            }
            abstractC6605b.mo19465a();
            C9080a.m30531a(0, 3, "OMSDK", "createHtmlOmsdkEvent success, AdSession Id: " + abstractC6605b.mo19469c());
            return new C9250b(abstractC6605b, null);
        } catch (Exception e3) {
            e = e3;
            C9080a.m30535b("OMSDK", "createHtmlOmsdkEvent error: " + e.getMessage());
            if (abstractC6605b != null) {
                abstractC6605b.mo19467b();
            }
            return null;
        }
    }

    /* renamed from: a */
    public final C9250b m31108a(List<C9249a> list, boolean z, View view, View... viewArr) {
        AbstractC6605b abstractC6605b;
        C6602b c6602b;
        String str;
        if (!this.f26238b) {
            str = "Fail to create native OM AdSession: OMSDK is not ready";
        } else if (list == null) {
            str = "Fail to create native OM AdSession: OM configs is null";
        } else {
            try {
                C6613j m19471a = C6613j.m19471a("Bigosg", "4.1.2");
                ArrayList arrayList = new ArrayList();
                for (C9249a c9249a : list) {
                    if (!TextUtils.isEmpty(c9249a.f27308a)) {
                        String str2 = c9249a.f27309b;
                        URL url = new URL(c9249a.f27308a);
                        String str3 = c9249a.f27310c;
                        C6630d.m19522a(str2, "VendorKey is null or empty");
                        C6630d.m19521a(url, "ResourceURL is null");
                        C6630d.m19522a(str3, "VerificationParameters is null or empty");
                        arrayList.add(new C6614k(str2, url, str3));
                        C9080a.m30531a(0, 3, "OMSDK", "Create verificationScriptResource: " + c9249a.f27309b + " " + c9249a.f27308a + " " + c9249a.f27310c);
                    }
                }
                if (arrayList.size() == 0) {
                    C9080a.m30535b("OMSDK", "Fail to create native OM AdSession: no verification script resources");
                    return null;
                }
                String str4 = this.f26237a;
                C6630d.m19521a(m19471a, "Partner is null");
                C6630d.m19521a((Object) str4, "OM SDK JS script content is null");
                C6630d.m19521a(arrayList, "VerificationScriptResources is null");
                abstractC6605b = AbstractC6605b.m19464a(C6606c.m19470a(z ? EnumC6609f.VIDEO : EnumC6609f.NATIVE_DISPLAY, EnumC6611h.BEGIN_TO_RENDER, EnumC6612i.NATIVE, z ? EnumC6612i.NATIVE : EnumC6612i.NONE), new C6607d(m19471a, null, str4, arrayList, "", EnumC6608e.NATIVE));
                try {
                    abstractC6605b.mo19466a(view);
                    if (viewArr != null) {
                        for (View view2 : viewArr) {
                            if (view2 != null) {
                                abstractC6605b.mo19468b(view2);
                            }
                        }
                    }
                    if (z) {
                        C6615l c6615l = (C6615l) abstractC6605b;
                        C6630d.m19521a(abstractC6605b, "AdSession is null");
                        if (!(EnumC6612i.NATIVE == c6615l.f13933a.f13883b)) {
                            throw new IllegalStateException("Cannot create MediaEvents for JavaScript AdSession");
                        }
                        if (c6615l.f13936d) {
                            throw new IllegalStateException("AdSession is started");
                        }
                        C6630d.m19520a(c6615l);
                        if (c6615l.f13935c.f13987c != null) {
                            throw new IllegalStateException("MediaEvents already exists for AdSession");
                        }
                        c6602b = new C6602b(c6615l);
                        c6615l.f13935c.f13987c = c6602b;
                    } else {
                        c6602b = null;
                    }
                    abstractC6605b.mo19465a();
                    C9080a.m30531a(0, 3, "OMSDK", "Create native OM AdSession success, AdSession Id: " + abstractC6605b.mo19469c());
                    return new C9250b(abstractC6605b, c6602b);
                } catch (Exception e2) {
                    e = e2;
                    C9080a.m30535b("OMSDK", "Fail to create native OM Session: : " + e.getMessage());
                    if (abstractC6605b != null) {
                        abstractC6605b.mo19467b();
                    }
                    return null;
                }
            } catch (Exception e3) {
                e = e3;
                abstractC6605b = null;
            }
        }
        C9080a.m30535b("OMSDK", str);
        return null;
    }

    /* renamed from: a */
    public final void m31109a(Context context, String str) {
        try {
            Omid.m19445a(context);
            C9080a.m30533a("OMSDK", "OM SDK initialized successfully.");
            this.f27328e = str;
            C9060c.m30439a(1, new Runnable() { // from class: sg.bigo.ads.core.c.c.1
                @Override // java.lang.Runnable
                public final void run() {
                    C9251c c9251c = C9251c.this;
                    if (!c9251c.m30372j()) {
                        c9251c.m30365c("https://gdl.news-cdn.site/as/bigo-ad-creatives/7h5/M09/FD/6B/qvsbAF5g1KaIOSQ7AACyEETvrcoABLLjgDvdTQAALIo1432.js");
                        return;
                    }
                    c9251c.f26237a = c9251c.m30371i();
                    if (TextUtils.isEmpty(c9251c.f26237a)) {
                        c9251c.m30365c("https://gdl.news-cdn.site/as/bigo-ad-creatives/7h5/M09/FD/6B/qvsbAF5g1KaIOSQ7AACyEETvrcoABLLjgDvdTQAALIo1432.js");
                        return;
                    }
                    C9080a.m30533a("OMSDK", "Fetch omsdk-v1.js from file successfully.");
                    c9251c.f26238b = true;
                    c9251c.m30369g();
                }
            });
        } catch (Throwable th) {
            C9080a.m30531a(1, 5, "OMSDK", "Failed to initialize OM SDK initialize: " + th.getMessage());
        }
    }

    @Override // sg.bigo.ads.common.p461d.AbstractC9052c
    /* renamed from: a */
    public final void mo30359a(String str) {
        C9108a.m30629b(str);
    }

    @Override // sg.bigo.ads.common.p461d.AbstractC9052c
    /* renamed from: a */
    public final boolean mo30360a(String str, String str2) {
        return (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || str.equals(str2)) ? false : true;
    }

    @Override // sg.bigo.ads.common.p461d.AbstractC9052c
    /* renamed from: b */
    public final String mo30361b() {
        return C9077j.m30520e();
    }

    @Override // sg.bigo.ads.common.p461d.AbstractC9052c
    /* renamed from: b */
    public final boolean mo30363b(String str) {
        return str.contains("omidGlobal");
    }

    @Override // sg.bigo.ads.common.p461d.AbstractC9052c
    /* renamed from: c */
    public final String mo30364c() {
        return "omsdk-v1.js";
    }

    @Override // sg.bigo.ads.common.p461d.AbstractC9052c
    /* renamed from: d */
    public final String mo30366d() {
        return "https://gdl.news-cdn.site/as/bigo-ad-creatives/7h5/M09/FD/6B/qvsbAF5g1KaIOSQ7AACyEETvrcoABLLjgDvdTQAALIo1432.js";
    }

    /* renamed from: d */
    public final String m31110d(String str) {
        try {
            return C6616c.m19478a(this.f26237a, str);
        } catch (Exception unused) {
            return str;
        }
    }

    @Override // sg.bigo.ads.common.p461d.AbstractC9052c
    /* renamed from: e */
    public final String mo30367e() {
        return this.f27328e;
    }

    @Override // sg.bigo.ads.common.p461d.AbstractC9052c
    /* renamed from: f */
    public final String mo30368f() {
        return C9108a.m30643g();
    }
}
