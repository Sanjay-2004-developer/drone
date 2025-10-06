package sg.bigo.ads.controller.p488g;

import android.app.Activity;
import android.content.Intent;
import android.os.SystemClock;
import android.text.TextUtils;
import android.webkit.WebBackForwardList;
import android.webkit.WebHistoryItem;
import android.webkit.WebView;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.util.Map;
import sg.bigo.ads.api.core.C9009e;
import sg.bigo.ads.api.core.InterfaceC9007c;
import sg.bigo.ads.common.p471l.C9100g;
import sg.bigo.ads.common.p471l.p472a.RunnableC9086e;
import sg.bigo.ads.common.p471l.p473b.C9088a;
import sg.bigo.ads.common.p471l.p473b.C9091d;
import sg.bigo.ads.common.p478p.C9111a;
import sg.bigo.ads.common.utils.C9132q;
import sg.bigo.ads.common.utils.C9136u;
import sg.bigo.ads.core.landing.C9309a;
import sg.bigo.ads.core.landing.WebViewActivityImpl;
import sg.bigo.ads.core.p498d.C9252a;
import sg.bigo.ads.core.p509h.C9306e;
import sg.bigo.ads.p447ad.AbstractC8940b;

/* renamed from: sg.bigo.ads.controller.g.c */
/* loaded from: classes4.dex */
class C9203c extends WebViewActivityImpl {

    /* renamed from: f */
    private String f27073f;

    /* renamed from: g */
    private long f27074g;

    /* renamed from: h */
    private int f27075h;

    /* renamed from: i */
    private int f27076i;

    /* renamed from: j */
    private boolean f27077j;

    /* renamed from: k */
    private boolean f27078k;

    /* renamed from: l */
    private int f27079l;

    /* renamed from: m */
    private AbstractC8940b<?> f27080m;

    /* renamed from: n */
    private InterfaceC9007c f27081n;

    /* renamed from: o */
    private int f27082o;

    /* renamed from: p */
    private C9201a f27083p;

    /* renamed from: q */
    private boolean f27084q;

    /* renamed from: r */
    private int f27085r;

    /* renamed from: s */
    private WebHistoryItem f27086s;

    C9203c(Activity activity) {
        super(activity);
        this.f27074g = -1L;
        this.f27075h = 0;
        this.f27078k = false;
    }

    /* renamed from: c */
    private void m30943c(int i2) {
        if (this.f27077j || this.f27081n == null) {
            return;
        }
        this.f27077j = true;
        this.f27079l = i2;
        C9252a.m31146a(this.f27081n, this.f27596d, this.f27079l, this.f27594b != null ? this.f27594b.getProgress() : 0, this.f27597e > 0 ? SystemClock.elapsedRealtime() - this.f27597e : 0L, m30944g(), this.f27082o, this.f27085r, (Map<String, String>) null);
    }

    /* renamed from: g */
    private boolean m30944g() {
        C9201a c9201a = this.f27083p;
        return c9201a != null && c9201a.f27041d;
    }

    @Override // sg.bigo.ads.core.landing.WebViewActivityImpl, sg.bigo.ads.api.core.BaseAdActivityImpl
    /* renamed from: A */
    public final void mo29587A() {
        this.f27074g = SystemClock.elapsedRealtime();
        super.mo29587A();
    }

    @Override // sg.bigo.ads.core.landing.WebViewActivityImpl
    /* renamed from: a */
    public final WebView mo30945a() {
        C9201a c9201a = this.f27083p;
        C9306e c9306e = null;
        if (c9201a != null && c9201a.m30937b() && c9201a.f27043f != null) {
            C9136u.m30809a(c9201a.f27043f);
            C9306e c9306e2 = c9201a.f27043f;
            c9201a.f27043f = null;
            c9306e = c9306e2;
        }
        if (c9306e == null) {
            return super.mo30945a();
        }
        this.f27084q = true;
        return c9306e;
    }

    @Override // sg.bigo.ads.core.landing.WebViewActivityImpl
    /* renamed from: a */
    public final void mo30946a(int i2) {
        int i3;
        boolean z = false;
        if (!this.f27078k && (i3 = this.f27076i) > 0 && i3 <= 10000) {
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.f27074g;
            if (elapsedRealtime > 0 && elapsedRealtime < i3) {
                z = true;
            }
        }
        if (z) {
            return;
        }
        super.mo30946a(i2);
    }

    @Override // sg.bigo.ads.core.landing.WebViewActivityImpl
    /* renamed from: a */
    public final void mo30947a(int i2, String str, String str2) {
        super.mo30947a(i2, str, str2);
        m30943c(0);
    }

    @Override // sg.bigo.ads.core.landing.WebViewActivityImpl
    /* renamed from: a */
    public final void mo30948a(Intent intent) {
        super.mo30948a(intent);
        int intExtra = intent.getIntExtra("ad_identifier", -1);
        this.f27085r = intent.getIntExtra("land_way", -1);
        AbstractC8940b<?> m30963b = C9204d.m30963b(intExtra);
        this.f27080m = m30963b;
        if (m30963b != null) {
            this.f27081n = m30963b.mo29513o();
            this.f27082o = this.f27080m.f25317k;
            this.f27083p = this.f27080m.f25316j;
            this.f27073f = this.f27081n.mo30080K().mo30135d();
            this.f27076i = this.f27081n.mo30102b().mo30009e();
        }
    }

    @Override // sg.bigo.ads.core.landing.WebViewActivityImpl
    /* renamed from: a */
    public final void mo30949a(String str) {
        super.mo30949a(str);
        this.f27078k = true;
        m30943c(1);
    }

    @Override // sg.bigo.ads.core.landing.WebViewActivityImpl
    /* renamed from: a */
    public final void mo30950a(String str, boolean z) {
        InterfaceC9007c interfaceC9007c;
        super.mo30950a(str, z);
        if (z && (interfaceC9007c = this.f27081n) != null) {
            C9252a.m31139a(interfaceC9007c, 1, SystemClock.elapsedRealtime() - this.f27074g, m30944g(), this.f27082o, this.f27085r, (Map<String, String>) null);
        }
        if (this.f27075h == 0) {
            this.f27596d = str;
        }
        this.f27075h++;
    }

    @Override // sg.bigo.ads.core.landing.WebViewActivityImpl
    /* renamed from: a */
    public final void mo30951a(C9009e c9009e) {
        InterfaceC9007c interfaceC9007c = this.f27081n;
        if (interfaceC9007c != null) {
            C9252a.m31144a(interfaceC9007c, 2, c9009e);
        }
    }

    @Override // sg.bigo.ads.core.landing.WebViewActivityImpl
    /* renamed from: b */
    public final String mo30952b(String str) {
        InterfaceC9007c interfaceC9007c = this.f27081n;
        return interfaceC9007c != null ? C9309a.m31376a(interfaceC9007c.mo30080K().mo30138g(), this.f27081n.mo30080K().mo30139h(), str) : super.mo30952b(str);
    }

    @Override // sg.bigo.ads.core.landing.WebViewActivityImpl
    /* renamed from: b */
    public final void mo30953b() {
        InterfaceC9007c interfaceC9007c = this.f27081n;
        if (interfaceC9007c != null) {
            C9252a.m31139a(interfaceC9007c, 0, 0L, m30944g(), this.f27082o, this.f27085r, (Map<String, String>) null);
        }
    }

    @Override // sg.bigo.ads.core.landing.WebViewActivityImpl
    /* renamed from: b */
    public final void mo30954b(int i2) {
        super.mo30954b(i2);
        String str = this.f27073f;
        if (!TextUtils.isEmpty(str)) {
            C9088a c9088a = new C9088a(C9111a.m30665a(), new C9091d(str));
            c9088a.f26403g = RunnableC9086e.m30558a();
            C9100g.m30590a(c9088a, null);
        }
        m30943c(this.f27597e < 0 ? 2 : 3);
        InterfaceC9007c interfaceC9007c = this.f27081n;
        if (interfaceC9007c != null) {
            C9252a.m31137a(interfaceC9007c, this.f27079l, SystemClock.elapsedRealtime() - this.f27074g, this.f27075h, i2, m30944g(), this.f27082o, this.f27085r, (Map<String, String>) null);
        }
    }

    @Override // sg.bigo.ads.core.landing.WebViewActivityImpl
    /* renamed from: c */
    public final void mo30955c() {
        if (this.f27595c == null) {
            return;
        }
        C9201a c9201a = this.f27083p;
        if (c9201a != null) {
            if (c9201a.f27040c == 2 && !C9132q.m30789a((CharSequence) this.f27083p.f27042e)) {
                this.f27595c.loadDataWithBaseURL(this.f27596d, this.f27083p.f27042e, "text/html", C7963C.UTF8_NAME, null);
                return;
            }
            if (this.f27083p.f27040c == 3 && this.f27084q) {
                this.f27597e = SystemClock.elapsedRealtime();
                m31371c(this.f27595c.getTitle());
                if (this.f27083p.f27041d) {
                    if (this.f27594b != null) {
                        this.f27594b.setAlpha(0.0f);
                    }
                    mo30949a(this.f27596d);
                    return;
                }
                return;
            }
            if (this.f27083p.f27040c == 4 && this.f27084q) {
                this.f27086s = this.f27595c.copyBackForwardList().getCurrentItem();
            }
        }
        InterfaceC9007c interfaceC9007c = this.f27081n;
        if (interfaceC9007c != null) {
            this.f27596d = C9309a.m31376a(interfaceC9007c.mo30080K().mo30138g(), this.f27081n.mo30080K().mo30139h(), this.f27596d);
        }
        super.mo30955c();
    }

    @Override // sg.bigo.ads.core.landing.WebViewActivityImpl
    /* renamed from: f */
    public final boolean mo30956f() {
        if (this.f27595c == null) {
            return false;
        }
        if (this.f27086s != null) {
            WebBackForwardList copyBackForwardList = this.f27595c.copyBackForwardList();
            int currentIndex = copyBackForwardList.getCurrentIndex();
            if (currentIndex <= 0) {
                return super.mo30956f();
            }
            WebHistoryItem itemAtIndex = copyBackForwardList.getItemAtIndex(currentIndex - 1);
            if (itemAtIndex != null) {
                return (TextUtils.equals(this.f27086s.getOriginalUrl(), itemAtIndex.getOriginalUrl()) || TextUtils.equals(this.f27086s.getUrl(), itemAtIndex.getUrl())) ? false : true;
            }
        }
        return super.mo30956f();
    }

    @Override // sg.bigo.ads.core.landing.WebViewActivityImpl, sg.bigo.ads.api.core.BaseAdActivityImpl
    /* renamed from: x */
    public final void mo29744x() {
        super.mo29744x();
        C9201a c9201a = this.f27083p;
        if (c9201a != null) {
            c9201a.f27041d = false;
            this.f27083p = null;
        }
        AbstractC8940b<?> abstractC8940b = this.f27080m;
        if (abstractC8940b != null) {
            C9204d.m30964c(abstractC8940b.hashCode());
            this.f27080m = null;
        }
    }
}
