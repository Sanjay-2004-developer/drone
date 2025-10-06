package com.adcolony.sdk;

import android.content.Context;
import android.graphics.Rect;
import android.net.Uri;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.adcolony.sdk.C0666e0;
import com.iab.omid.library.adcolony.adsession.FriendlyObstructionPurpose;
import java.io.File;

/* loaded from: classes.dex */
public class AdColonyAdView extends FrameLayout {

    /* renamed from: a */
    private C0659c f119a;

    /* renamed from: b */
    private AdColonyAdViewListener f120b;

    /* renamed from: c */
    private AdColonyAdSize f121c;

    /* renamed from: d */
    private String f122d;

    /* renamed from: e */
    private String f123e;

    /* renamed from: f */
    private String f124f;

    /* renamed from: g */
    private String f125g;

    /* renamed from: h */
    private ImageView f126h;

    /* renamed from: i */
    private C0691p0 f127i;

    /* renamed from: j */
    private C0675h0 f128j;

    /* renamed from: k */
    private boolean f129k;

    /* renamed from: l */
    private boolean f130l;

    /* renamed from: m */
    private boolean f131m;

    /* renamed from: n */
    private boolean f132n;

    /* renamed from: o */
    private boolean f133o;

    /* renamed from: p */
    private boolean f134p;

    /* renamed from: q */
    private int f135q;

    /* renamed from: r */
    private int f136r;

    /* renamed from: s */
    private int f137s;

    /* renamed from: t */
    private int f138t;

    /* renamed from: u */
    private int f139u;

    /* renamed from: v */
    private InterfaceC0644c f140v;

    /* renamed from: com.adcolony.sdk.AdColonyAdView$a */
    class RunnableC0642a implements Runnable {
        RunnableC0642a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Context m152a = C0653a.m152a();
            if (m152a instanceof AdColonyAdViewActivity) {
                ((AdColonyAdViewActivity) m152a).m80b();
            }
            C0662d m647c = C0653a.m159b().m647c();
            m647c.m396a(AdColonyAdView.this.f122d);
            m647c.m400a(AdColonyAdView.this.f119a);
            C0670f1 m323b = C0660c0.m323b();
            C0660c0.m320a(m323b, "id", AdColonyAdView.this.f122d);
            new C0675h0("AdSession.on_ad_view_destroyed", 1, m323b).m541c();
            if (AdColonyAdView.this.f140v != null) {
                AdColonyAdView.this.f140v.mo79a();
            }
        }
    }

    /* renamed from: com.adcolony.sdk.AdColonyAdView$b */
    class ViewOnClickListenerC0643b implements View.OnClickListener {

        /* renamed from: a */
        final /* synthetic */ Context f142a;

        ViewOnClickListenerC0643b(AdColonyAdView adColonyAdView, Context context) {
            this.f142a = context;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Context context = this.f142a;
            if (context instanceof AdColonyAdViewActivity) {
                ((AdColonyAdViewActivity) context).m80b();
            }
        }
    }

    /* renamed from: com.adcolony.sdk.AdColonyAdView$c */
    interface InterfaceC0644c {
        /* renamed from: a */
        void mo79a();
    }

    AdColonyAdView(Context context, C0675h0 c0675h0, AdColonyAdViewListener adColonyAdViewListener) throws RuntimeException {
        super(context);
        this.f134p = true;
        this.f120b = adColonyAdViewListener;
        this.f123e = adColonyAdViewListener.m87c();
        C0670f1 m537a = c0675h0.m537a();
        this.f122d = C0660c0.m337h(m537a, "id");
        this.f124f = C0660c0.m337h(m537a, "close_button_filepath");
        this.f129k = C0660c0.m326b(m537a, "trusted_demand_source");
        this.f133o = C0660c0.m326b(m537a, "close_button_snap_to_webview");
        this.f138t = C0660c0.m333d(m537a, "close_button_width");
        this.f139u = C0660c0.m333d(m537a, "close_button_height");
        C0659c c0659c = C0653a.m159b().m647c().m407c().get(this.f122d);
        this.f119a = c0659c;
        if (c0659c == null) {
            throw new RuntimeException("AdColonyAdView container cannot be null");
        }
        this.f121c = adColonyAdViewListener.m82a();
        setLayoutParams(new FrameLayout.LayoutParams(this.f119a.m284d(), this.f119a.m278b()));
        setBackgroundColor(0);
        addView(this.f119a);
    }

    /* renamed from: d */
    boolean m77d() {
        return this.f130l;
    }

    public boolean destroy() {
        if (this.f130l) {
            new C0666e0.a().m427a("Ignoring duplicate call to destroy().").m428a(C0666e0.f461f);
            return false;
        }
        this.f130l = true;
        C0691p0 c0691p0 = this.f127i;
        if (c0691p0 != null && c0691p0.m793c() != null) {
            this.f127i.m792b();
        }
        C0711z0.m1071b(new RunnableC0642a());
        return true;
    }

    /* renamed from: e */
    void m78e() {
        C0658b1 webView = getWebView();
        if (this.f127i == null || webView == null) {
            return;
        }
        webView.m254f();
    }

    public AdColonyAdSize getAdSize() {
        return this.f121c;
    }

    String getClickOverride() {
        return this.f125g;
    }

    C0659c getContainer() {
        return this.f119a;
    }

    public AdColonyAdViewListener getListener() {
        return this.f120b;
    }

    C0691p0 getOmidManager() {
        return this.f127i;
    }

    int getOrientation() {
        return this.f135q;
    }

    boolean getTrustedDemandSource() {
        return this.f129k;
    }

    C0658b1 getWebView() {
        C0659c c0659c = this.f119a;
        if (c0659c == null) {
            return null;
        }
        return c0659c.m303n().get(2);
    }

    public String getZoneId() {
        return this.f123e;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!this.f134p || this.f130l) {
            return;
        }
        this.f134p = false;
        AdColonyAdViewListener adColonyAdViewListener = this.f120b;
        if (adColonyAdViewListener != null) {
            adColonyAdViewListener.onShow(this);
        }
    }

    void setClickOverride(String str) {
        this.f125g = str;
    }

    void setExpandMessage(C0675h0 c0675h0) {
        this.f128j = c0675h0;
    }

    void setExpandedHeight(int i2) {
        this.f137s = (int) (i2 * C0653a.m159b().m663n().m846s());
    }

    void setExpandedWidth(int i2) {
        this.f136r = (int) (i2 * C0653a.m159b().m663n().m846s());
    }

    public void setListener(AdColonyAdViewListener adColonyAdViewListener) {
        this.f120b = adColonyAdViewListener;
    }

    void setNoCloseButton(boolean z) {
        this.f131m = this.f129k && z;
    }

    void setOmidManager(C0691p0 c0691p0) {
        this.f127i = c0691p0;
    }

    void setOnDestroyListenerOrCall(InterfaceC0644c interfaceC0644c) {
        if (this.f130l) {
            interfaceC0644c.mo79a();
        } else {
            this.f140v = interfaceC0644c;
        }
    }

    void setOrientation(int i2) {
        this.f135q = i2;
    }

    void setUserInteraction(boolean z) {
        this.f132n = z;
    }

    /* renamed from: a */
    void m74a() {
        if (this.f129k || this.f132n) {
            float m846s = C0653a.m159b().m663n().m846s();
            this.f119a.setLayoutParams(new FrameLayout.LayoutParams((int) (this.f121c.getWidth() * m846s), (int) (this.f121c.getHeight() * m846s)));
            C0658b1 webView = getWebView();
            if (webView != null) {
                C0675h0 c0675h0 = new C0675h0("WebView.set_bounds", 0);
                C0670f1 m323b = C0660c0.m323b();
                C0660c0.m327b(m323b, "x", webView.getInitialX());
                C0660c0.m327b(m323b, "y", webView.getInitialY());
                C0660c0.m327b(m323b, "width", webView.getInitialWidth());
                C0660c0.m327b(m323b, "height", webView.getInitialHeight());
                c0675h0.m540b(m323b);
                webView.m248a(c0675h0);
                C0670f1 m323b2 = C0660c0.m323b();
                C0660c0.m320a(m323b2, "ad_session_id", this.f122d);
                new C0675h0("MRAID.on_close", this.f119a.m300k(), m323b2).m541c();
            }
            ImageView imageView = this.f126h;
            if (imageView != null) {
                this.f119a.removeView(imageView);
                this.f119a.m274a(this.f126h);
            }
            addView(this.f119a);
            AdColonyAdViewListener adColonyAdViewListener = this.f120b;
            if (adColonyAdViewListener != null) {
                adColonyAdViewListener.onClosed(this);
            }
        }
    }

    /* renamed from: b */
    boolean m75b() {
        if (!this.f129k && !this.f132n) {
            if (this.f128j != null) {
                C0670f1 m323b = C0660c0.m323b();
                C0660c0.m329b(m323b, "success", false);
                this.f128j.m538a(m323b).m541c();
                this.f128j = null;
            }
            return false;
        }
        C0692q m663n = C0653a.m159b().m663n();
        Rect m850w = m663n.m850w();
        int i2 = this.f136r;
        if (i2 <= 0) {
            i2 = m850w.width();
        }
        int i3 = this.f137s;
        if (i3 <= 0) {
            i3 = m850w.height();
        }
        int width = (m850w.width() - i2) / 2;
        int height = (m850w.height() - i3) / 2;
        this.f119a.setLayoutParams(new FrameLayout.LayoutParams(m850w.width(), m850w.height()));
        C0658b1 webView = getWebView();
        if (webView != null) {
            C0675h0 c0675h0 = new C0675h0("WebView.set_bounds", 0);
            C0670f1 m323b2 = C0660c0.m323b();
            C0660c0.m327b(m323b2, "x", width);
            C0660c0.m327b(m323b2, "y", height);
            C0660c0.m327b(m323b2, "width", i2);
            C0660c0.m327b(m323b2, "height", i3);
            c0675h0.m540b(m323b2);
            webView.m248a(c0675h0);
            float m846s = m663n.m846s();
            C0670f1 m323b3 = C0660c0.m323b();
            C0660c0.m327b(m323b3, "app_orientation", C0711z0.m1078d(C0711z0.m1085f()));
            C0660c0.m327b(m323b3, "width", (int) (i2 / m846s));
            C0660c0.m327b(m323b3, "height", (int) (i3 / m846s));
            C0660c0.m327b(m323b3, "x", C0711z0.m1042a(webView));
            C0660c0.m327b(m323b3, "y", C0711z0.m1061b(webView));
            C0660c0.m320a(m323b3, "ad_session_id", this.f122d);
            new C0675h0("MRAID.on_size_change", this.f119a.m300k(), m323b3).m541c();
        }
        ImageView imageView = this.f126h;
        if (imageView != null) {
            this.f119a.removeView(imageView);
        }
        Context m152a = C0653a.m152a();
        if (m152a != null && !this.f131m && webView != null) {
            float m846s2 = C0653a.m159b().m663n().m846s();
            int i4 = (int) (this.f138t * m846s2);
            int i5 = (int) (this.f139u * m846s2);
            int currentX = this.f133o ? webView.getCurrentX() + webView.getCurrentWidth() : m850w.width();
            int currentY = this.f133o ? webView.getCurrentY() : 0;
            ImageView imageView2 = new ImageView(m152a.getApplicationContext());
            this.f126h = imageView2;
            imageView2.setImageURI(Uri.fromFile(new File(this.f124f)));
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i4, i5);
            layoutParams.setMargins(currentX - i4, currentY, 0, 0);
            this.f126h.setOnClickListener(new ViewOnClickListenerC0643b(this, m152a));
            this.f119a.addView(this.f126h, layoutParams);
            this.f119a.m275a(this.f126h, FriendlyObstructionPurpose.CLOSE_AD);
        }
        if (this.f128j != null) {
            C0670f1 m323b4 = C0660c0.m323b();
            C0660c0.m329b(m323b4, "success", true);
            this.f128j.m538a(m323b4).m541c();
            this.f128j = null;
        }
        return true;
    }

    /* renamed from: c */
    boolean m76c() {
        return this.f132n;
    }
}
