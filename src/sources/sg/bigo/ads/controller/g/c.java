package sg.bigo.ads.controller.g;

import android.app.Activity;
import android.content.Intent;
import android.os.SystemClock;
import android.text.TextUtils;
import android.webkit.WebBackForwardList;
import android.webkit.WebHistoryItem;
import android.webkit.WebView;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.Map;
import sg.bigo.ads.common.l.g;
import sg.bigo.ads.common.utils.q;
import sg.bigo.ads.common.utils.u;
import sg.bigo.ads.core.h.e;
import sg.bigo.ads.core.landing.WebViewActivityImpl;

/* loaded from: classes4.dex */
class c extends WebViewActivityImpl {

    /* renamed from: f, reason: collision with root package name */
    private String f19209f;

    /* renamed from: g, reason: collision with root package name */
    private long f19210g;

    /* renamed from: h, reason: collision with root package name */
    private int f19211h;

    /* renamed from: i, reason: collision with root package name */
    private int f19212i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f19213j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f19214k;

    /* renamed from: l, reason: collision with root package name */
    private int f19215l;

    /* renamed from: m, reason: collision with root package name */
    private sg.bigo.ads.ad.b<?> f19216m;

    /* renamed from: n, reason: collision with root package name */
    private sg.bigo.ads.api.core.c f19217n;

    /* renamed from: o, reason: collision with root package name */
    private int f19218o;

    /* renamed from: p, reason: collision with root package name */
    private a f19219p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f19220q;

    /* renamed from: r, reason: collision with root package name */
    private int f19221r;

    /* renamed from: s, reason: collision with root package name */
    private WebHistoryItem f19222s;

    c(Activity activity) {
        super(activity);
        this.f19210g = -1L;
        this.f19211h = 0;
        this.f19214k = false;
    }

    private void c(int i2) {
        if (this.f19213j || this.f19217n == null) {
            return;
        }
        this.f19213j = true;
        this.f19215l = i2;
        sg.bigo.ads.core.d.a.a(this.f19217n, this.f19720d, this.f19215l, this.f19718b != null ? this.f19718b.getProgress() : 0, this.f19721e > 0 ? SystemClock.elapsedRealtime() - this.f19721e : 0L, g(), this.f19218o, this.f19221r, (Map<String, String>) null);
    }

    private boolean g() {
        a aVar = this.f19219p;
        return aVar != null && aVar.f19177d;
    }

    @Override // sg.bigo.ads.core.landing.WebViewActivityImpl, sg.bigo.ads.api.core.BaseAdActivityImpl
    public final void A() {
        this.f19210g = SystemClock.elapsedRealtime();
        super.A();
    }

    @Override // sg.bigo.ads.core.landing.WebViewActivityImpl
    public final WebView a() {
        a aVar = this.f19219p;
        e eVar = null;
        if (aVar != null && aVar.b() && aVar.f19179f != null) {
            u.a(aVar.f19179f);
            e eVar2 = aVar.f19179f;
            aVar.f19179f = null;
            eVar = eVar2;
        }
        if (eVar == null) {
            return super.a();
        }
        this.f19220q = true;
        return eVar;
    }

    @Override // sg.bigo.ads.core.landing.WebViewActivityImpl
    public final void a(int i2) {
        int i3;
        boolean z = false;
        if (!this.f19214k && (i3 = this.f19212i) > 0 && i3 <= 10000) {
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.f19210g;
            if (elapsedRealtime > 0 && elapsedRealtime < i3) {
                z = true;
            }
        }
        if (z) {
            return;
        }
        super.a(i2);
    }

    @Override // sg.bigo.ads.core.landing.WebViewActivityImpl
    public final void a(int i2, String str, String str2) {
        super.a(i2, str, str2);
        c(0);
    }

    @Override // sg.bigo.ads.core.landing.WebViewActivityImpl
    public final void a(Intent intent) {
        super.a(intent);
        int intExtra = intent.getIntExtra("ad_identifier", -1);
        this.f19221r = intent.getIntExtra("land_way", -1);
        sg.bigo.ads.ad.b<?> b2 = d.b(intExtra);
        this.f19216m = b2;
        if (b2 != null) {
            this.f19217n = b2.o();
            this.f19218o = this.f19216m.f17611k;
            this.f19219p = this.f19216m.f17610j;
            this.f19209f = this.f19217n.K().d();
            this.f19212i = this.f19217n.b().e();
        }
    }

    @Override // sg.bigo.ads.core.landing.WebViewActivityImpl
    public final void a(String str) {
        super.a(str);
        this.f19214k = true;
        c(1);
    }

    @Override // sg.bigo.ads.core.landing.WebViewActivityImpl
    public final void a(String str, boolean z) {
        sg.bigo.ads.api.core.c cVar;
        super.a(str, z);
        if (z && (cVar = this.f19217n) != null) {
            sg.bigo.ads.core.d.a.a(cVar, 1, SystemClock.elapsedRealtime() - this.f19210g, g(), this.f19218o, this.f19221r, (Map<String, String>) null);
        }
        if (this.f19211h == 0) {
            this.f19720d = str;
        }
        this.f19211h++;
    }

    @Override // sg.bigo.ads.core.landing.WebViewActivityImpl
    public final void a(sg.bigo.ads.api.core.e eVar) {
        sg.bigo.ads.api.core.c cVar = this.f19217n;
        if (cVar != null) {
            sg.bigo.ads.core.d.a.a(cVar, 2, eVar);
        }
    }

    @Override // sg.bigo.ads.core.landing.WebViewActivityImpl
    public final String b(String str) {
        sg.bigo.ads.api.core.c cVar = this.f19217n;
        return cVar != null ? sg.bigo.ads.core.landing.a.a(cVar.K().g(), this.f19217n.K().h(), str) : super.b(str);
    }

    @Override // sg.bigo.ads.core.landing.WebViewActivityImpl
    public final void b() {
        sg.bigo.ads.api.core.c cVar = this.f19217n;
        if (cVar != null) {
            sg.bigo.ads.core.d.a.a(cVar, 0, 0L, g(), this.f19218o, this.f19221r, (Map<String, String>) null);
        }
    }

    @Override // sg.bigo.ads.core.landing.WebViewActivityImpl
    public final void b(int i2) {
        super.b(i2);
        String str = this.f19209f;
        if (!TextUtils.isEmpty(str)) {
            sg.bigo.ads.common.l.b.a aVar = new sg.bigo.ads.common.l.b.a(sg.bigo.ads.common.p.a.a(), new sg.bigo.ads.common.l.b.d(str));
            aVar.f18631g = sg.bigo.ads.common.l.a.e.a();
            g.a(aVar, null);
        }
        c(this.f19721e < 0 ? 2 : 3);
        sg.bigo.ads.api.core.c cVar = this.f19217n;
        if (cVar != null) {
            sg.bigo.ads.core.d.a.a(cVar, this.f19215l, SystemClock.elapsedRealtime() - this.f19210g, this.f19211h, i2, g(), this.f19218o, this.f19221r, (Map<String, String>) null);
        }
    }

    @Override // sg.bigo.ads.core.landing.WebViewActivityImpl
    public final void c() {
        if (this.f19719c == null) {
            return;
        }
        a aVar = this.f19219p;
        if (aVar != null) {
            if (aVar.f19176c == 2 && !q.a((CharSequence) this.f19219p.f19178e)) {
                this.f19719c.loadDataWithBaseURL(this.f19720d, this.f19219p.f19178e, "text/html", C.UTF8_NAME, null);
                return;
            }
            if (this.f19219p.f19176c == 3 && this.f19220q) {
                this.f19721e = SystemClock.elapsedRealtime();
                c(this.f19719c.getTitle());
                if (this.f19219p.f19177d) {
                    if (this.f19718b != null) {
                        this.f19718b.setAlpha(0.0f);
                    }
                    a(this.f19720d);
                    return;
                }
                return;
            }
            if (this.f19219p.f19176c == 4 && this.f19220q) {
                this.f19222s = this.f19719c.copyBackForwardList().getCurrentItem();
            }
        }
        sg.bigo.ads.api.core.c cVar = this.f19217n;
        if (cVar != null) {
            this.f19720d = sg.bigo.ads.core.landing.a.a(cVar.K().g(), this.f19217n.K().h(), this.f19720d);
        }
        super.c();
    }

    @Override // sg.bigo.ads.core.landing.WebViewActivityImpl
    public final boolean f() {
        if (this.f19719c == null) {
            return false;
        }
        if (this.f19222s != null) {
            WebBackForwardList copyBackForwardList = this.f19719c.copyBackForwardList();
            int currentIndex = copyBackForwardList.getCurrentIndex();
            if (currentIndex <= 0) {
                return super.f();
            }
            WebHistoryItem itemAtIndex = copyBackForwardList.getItemAtIndex(currentIndex - 1);
            if (itemAtIndex != null) {
                return (TextUtils.equals(this.f19222s.getOriginalUrl(), itemAtIndex.getOriginalUrl()) || TextUtils.equals(this.f19222s.getUrl(), itemAtIndex.getUrl())) ? false : true;
            }
        }
        return super.f();
    }

    @Override // sg.bigo.ads.core.landing.WebViewActivityImpl, sg.bigo.ads.api.core.BaseAdActivityImpl
    public final void x() {
        super.x();
        a aVar = this.f19219p;
        if (aVar != null) {
            aVar.f19177d = false;
            this.f19219p = null;
        }
        sg.bigo.ads.ad.b<?> bVar = this.f19216m;
        if (bVar != null) {
            d.c(bVar.hashCode());
            this.f19216m = null;
        }
    }
}
