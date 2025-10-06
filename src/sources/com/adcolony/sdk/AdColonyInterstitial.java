package com.adcolony.sdk;

import android.content.Context;
import android.content.Intent;
import androidx.browser.customtabs.CustomTabsCallback;
import com.adcolony.sdk.C0666e0;
import com.adcolony.sdk.C0711z0;
import com.google.ads.mediation.adcolony.AdColonyAdapterUtils;
import com.ironsource.network.C7167b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;

/* loaded from: classes.dex */
public class AdColonyInterstitial {
    public static final int ADCOLONY_IAP_ENGAGEMENT_END_CARD = 0;
    public static final int ADCOLONY_IAP_ENGAGEMENT_OVERLAY = 1;

    /* renamed from: a */
    private AdColonyInterstitialListener f154a;

    /* renamed from: b */
    private InterfaceC0651f f155b;

    /* renamed from: c */
    private C0659c f156c;

    /* renamed from: d */
    private AdColonyAdOptions f157d;

    /* renamed from: e */
    private C0691p0 f158e;

    /* renamed from: f */
    private int f159f;

    /* renamed from: g */
    private String f160g;

    /* renamed from: h */
    private String f161h;

    /* renamed from: i */
    private final String f162i;

    /* renamed from: j */
    private String f163j;

    /* renamed from: k */
    private String f164k;

    /* renamed from: m */
    private boolean f166m;

    /* renamed from: n */
    private String f167n;

    /* renamed from: o */
    final C0711z0.b f168o = new C0646a();

    /* renamed from: l */
    private EnumC0652g f165l = EnumC0652g.REQUESTED;

    /* renamed from: com.adcolony.sdk.AdColonyInterstitial$a */
    class C0646a implements C0711z0.b {

        /* renamed from: a */
        private boolean f169a;

        C0646a() {
        }

        @Override // com.adcolony.sdk.C0711z0.b
        /* renamed from: a */
        public boolean mo70a() {
            return this.f169a;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this) {
                if (this.f169a) {
                    return;
                }
                this.f169a = true;
                if (C0653a.m162d()) {
                    C0680k m159b = C0653a.m159b();
                    if (m159b.m629I()) {
                        m159b.m635a();
                    }
                    new C0666e0.a().m427a("Ad show failed due to a native timeout (5000 ms). ").m427a("Interstitial with adSessionId(" + AdColonyInterstitial.this.f160g + "). ").m427a("Reloading controller.").m428a(C0666e0.f464i);
                }
            }
        }
    }

    /* renamed from: com.adcolony.sdk.AdColonyInterstitial$b */
    class RunnableC0647b implements Runnable {
        RunnableC0647b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if ((C0653a.m152a() instanceof AdColonyInterstitialActivity) || AdColonyInterstitial.this.f154a == null) {
                return;
            }
            AdColonyInterstitial.this.f154a.onOpened(AdColonyInterstitial.this);
        }
    }

    /* renamed from: com.adcolony.sdk.AdColonyInterstitial$c */
    class RunnableC0648c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ C0662d f172a;

        /* renamed from: b */
        final /* synthetic */ String f173b;

        RunnableC0648c(C0662d c0662d, String str) {
            this.f172a = c0662d;
            this.f173b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            Context m152a = C0653a.m152a();
            if (m152a instanceof ActivityC0656b) {
                this.f172a.m398a(m152a, C0660c0.m323b(), this.f173b);
            } else {
                if (AdColonyInterstitial.this.f154a != null) {
                    AdColonyInterstitial.this.f154a.onClosed(AdColonyInterstitial.this);
                    AdColonyInterstitial.this.setListener(null);
                }
                AdColonyInterstitial.this.m133o();
                AdColonyInterstitial.this.destroy();
                C0653a.m159b().m653e(false);
            }
            if (AdColonyInterstitial.this.f156c != null) {
                this.f172a.m400a(AdColonyInterstitial.this.f156c);
                AdColonyInterstitial.this.f156c = null;
            }
        }
    }

    /* renamed from: com.adcolony.sdk.AdColonyInterstitial$d */
    class RunnableC0649d implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AdColonyInterstitialListener f175a;

        RunnableC0649d(AdColonyInterstitialListener adColonyInterstitialListener) {
            this.f175a = adColonyInterstitialListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f175a.onRequestNotFilled(AdColony.m50a(AdColonyInterstitial.this.getZoneID()));
        }
    }

    /* renamed from: com.adcolony.sdk.AdColonyInterstitial$e */
    class RunnableC0650e implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AdColonyInterstitialListener f177a;

        RunnableC0650e(AdColonyInterstitialListener adColonyInterstitialListener) {
            this.f177a = adColonyInterstitialListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f177a.onExpiring(AdColonyInterstitial.this);
        }
    }

    /* renamed from: com.adcolony.sdk.AdColonyInterstitial$f */
    interface InterfaceC0651f {
        /* renamed from: a */
        void mo141a();
    }

    /* renamed from: com.adcolony.sdk.AdColonyInterstitial$g */
    enum EnumC0652g {
        REQUESTED,
        FILLED,
        NOT_FILLED,
        EXPIRED,
        SHOWN,
        CLOSED
    }

    AdColonyInterstitial(String str, AdColonyInterstitialListener adColonyInterstitialListener, String str2) {
        this.f154a = adColonyInterstitialListener;
        this.f162i = str2;
        this.f160g = str;
    }

    /* renamed from: k */
    private boolean m106k() {
        String m697e = C0653a.m159b().m668s().m697e();
        String viewNetworkPassFilter = getViewNetworkPassFilter();
        return viewNetworkPassFilter == null || viewNetworkPassFilter.length() == 0 || viewNetworkPassFilter.equals(m697e) || viewNetworkPassFilter.equals("all") || (viewNetworkPassFilter.equals(CustomTabsCallback.ONLINE_EXTRAS_KEY) && (m697e.equals(C7167b.f17126b) || m697e.equals("cell"))) || (viewNetworkPassFilter.equals("offline") && m697e.equals("none"));
    }

    /* renamed from: a */
    void m114a(boolean z) {
    }

    /* renamed from: c */
    void m120c(String str) {
    }

    public boolean cancel() {
        if (this.f156c == null) {
            return false;
        }
        Context m152a = C0653a.m152a();
        if (m152a != null && !(m152a instanceof AdColonyInterstitialActivity)) {
            return false;
        }
        C0670f1 m323b = C0660c0.m323b();
        C0660c0.m320a(m323b, "id", this.f156c.m272a());
        new C0675h0("AdSession.on_request_close", this.f156c.m300k(), m323b).m541c();
        return true;
    }

    /* renamed from: d */
    C0659c m121d() {
        return this.f156c;
    }

    public boolean destroy() {
        C0653a.m159b().m647c().m412f().remove(this.f160g);
        return true;
    }

    /* renamed from: e */
    void m124e(String str) {
        if (C0653a.m162d()) {
            C0680k m159b = C0653a.m159b();
            C0662d m647c = m159b.m647c();
            C0711z0.m1071b(new RunnableC0647b());
            AdColonyZone adColonyZone = m159b.m623C().get(this.f162i);
            if (adColonyZone != null && adColonyZone.isRewarded()) {
                C0670f1 c0670f1 = new C0670f1();
                C0660c0.m327b(c0670f1, CampaignEx.JSON_KEY_REWARD_AMOUNT, adColonyZone.getRewardAmount());
                C0660c0.m320a(c0670f1, CampaignEx.JSON_KEY_REWARD_NAME, adColonyZone.getRewardName());
                C0660c0.m329b(c0670f1, "success", true);
                C0660c0.m320a(c0670f1, AdColonyAdapterUtils.KEY_ZONE_ID, this.f162i);
                m159b.m654e(new C0675h0("AdColony.v4vc_reward", 0, c0670f1));
            }
            C0711z0.m1071b(new RunnableC0648c(m647c, str));
        }
    }

    /* renamed from: f */
    int m125f() {
        return this.f159f;
    }

    /* renamed from: g */
    String m126g() {
        return this.f164k;
    }

    public AdColonyInterstitialListener getListener() {
        return this.f154a;
    }

    public String getViewNetworkPassFilter() {
        return this.f167n;
    }

    public String getZoneID() {
        return this.f162i;
    }

    /* renamed from: h */
    boolean m127h() {
        return this.f166m;
    }

    /* renamed from: i */
    boolean m128i() {
        return this.f158e != null;
    }

    public boolean isExpired() {
        EnumC0652g enumC0652g = this.f165l;
        return enumC0652g == EnumC0652g.EXPIRED || enumC0652g == EnumC0652g.SHOWN || enumC0652g == EnumC0652g.CLOSED;
    }

    /* renamed from: j */
    boolean m129j() {
        return this.f165l == EnumC0652g.FILLED;
    }

    /* renamed from: l */
    boolean m130l() {
        return this.f165l == EnumC0652g.REQUESTED;
    }

    /* renamed from: m */
    boolean m131m() {
        return this.f165l == EnumC0652g.SHOWN;
    }

    /* renamed from: n */
    boolean m132n() {
        C0711z0.m1075c(this.f168o);
        Context m152a = C0653a.m152a();
        if (m152a == null || !C0653a.m162d() || this.f168o.mo70a()) {
            return false;
        }
        C0653a.m159b().m642a(this.f156c);
        C0653a.m159b().m640a(this);
        C0711z0.m1052a(new Intent(m152a, (Class<?>) AdColonyInterstitialActivity.class));
        return true;
    }

    /* renamed from: o */
    void m133o() {
        InterfaceC0651f interfaceC0651f;
        synchronized (this) {
            m136r();
            interfaceC0651f = this.f155b;
            if (interfaceC0651f != null) {
                this.f155b = null;
            } else {
                interfaceC0651f = null;
            }
        }
        if (interfaceC0651f != null) {
            interfaceC0651f.mo141a();
        }
    }

    /* renamed from: p */
    boolean m134p() {
        m137s();
        AdColonyInterstitialListener adColonyInterstitialListener = this.f154a;
        if (adColonyInterstitialListener == null) {
            return false;
        }
        C0711z0.m1071b(new RunnableC0650e(adColonyInterstitialListener));
        return true;
    }

    /* renamed from: q */
    boolean m135q() {
        m139u();
        AdColonyInterstitialListener adColonyInterstitialListener = this.f154a;
        if (adColonyInterstitialListener == null) {
            return false;
        }
        C0711z0.m1071b(new RunnableC0649d(adColonyInterstitialListener));
        return true;
    }

    /* renamed from: r */
    void m136r() {
        this.f165l = EnumC0652g.CLOSED;
    }

    /* renamed from: s */
    void m137s() {
        this.f165l = EnumC0652g.EXPIRED;
    }

    public void setListener(AdColonyInterstitialListener adColonyInterstitialListener) {
        this.f154a = adColonyInterstitialListener;
    }

    public void setViewNetworkPassFilter(String str) {
        this.f167n = str;
    }

    public boolean show() {
        boolean z = false;
        if (!C0653a.m162d()) {
            return false;
        }
        C0680k m159b = C0653a.m159b();
        C0670f1 m323b = C0660c0.m323b();
        C0660c0.m320a(m323b, AdColonyAdapterUtils.KEY_ZONE_ID, this.f162i);
        C0660c0.m327b(m323b, "type", 0);
        C0660c0.m320a(m323b, "id", this.f160g);
        if (m131m()) {
            C0660c0.m327b(m323b, "request_fail_reason", 24);
            new C0666e0.a().m427a("This ad object has already been shown. Please request a new ad ").m427a("via AdColony.requestInterstitial.").m428a(C0666e0.f461f);
        } else if (this.f165l == EnumC0652g.EXPIRED) {
            C0660c0.m327b(m323b, "request_fail_reason", 17);
            new C0666e0.a().m427a("This ad object has expired. Please request a new ad via AdColony").m427a(".requestInterstitial.").m428a(C0666e0.f461f);
        } else if (m159b.m630J()) {
            C0660c0.m327b(m323b, "request_fail_reason", 23);
            new C0666e0.a().m427a("Can not show ad while an interstitial is already active.").m428a(C0666e0.f461f);
        } else if (m115a(m159b.m623C().get(this.f162i))) {
            C0660c0.m327b(m323b, "request_fail_reason", 11);
        } else if (m106k()) {
            m140v();
            C0653a.m159b().m653e(true);
            C0711z0.m1056a(this.f168o, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
            z = true;
        } else {
            C0660c0.m327b(m323b, "request_fail_reason", 9);
            new C0666e0.a().m427a("Tried to show interstitial ad during unacceptable network conditions.").m428a(C0666e0.f461f);
        }
        AdColonyAdOptions adColonyAdOptions = this.f157d;
        if (adColonyAdOptions != null) {
            C0660c0.m329b(m323b, "pre_popup", adColonyAdOptions.f113a);
            C0660c0.m329b(m323b, "post_popup", this.f157d.f114b);
        }
        AdColonyZone adColonyZone = m159b.m623C().get(this.f162i);
        if (adColonyZone != null && adColonyZone.isRewarded() && m159b.m672w() == null) {
            new C0666e0.a().m427a("Rewarded ad: show() called with no reward listener set.").m428a(C0666e0.f461f);
        }
        new C0675h0("AdSession.launch_ad_unit", 1, m323b).m541c();
        return z;
    }

    /* renamed from: t */
    void m138t() {
        this.f165l = EnumC0652g.FILLED;
    }

    /* renamed from: u */
    void m139u() {
        this.f165l = EnumC0652g.NOT_FILLED;
    }

    /* renamed from: v */
    void m140v() {
        this.f165l = EnumC0652g.SHOWN;
    }

    /* renamed from: b */
    String m116b() {
        return this.f160g;
    }

    /* renamed from: c */
    String m119c() {
        return this.f163j;
    }

    /* renamed from: d */
    void m122d(String str) {
        this.f164k = str;
    }

    /* renamed from: a */
    boolean m115a(AdColonyZone adColonyZone) {
        if (adColonyZone != null) {
            if (adColonyZone.getPlayFrequency() <= 1) {
                return false;
            }
            if (adColonyZone.m148a() == 0) {
                adColonyZone.m150b(adColonyZone.getPlayFrequency() - 1);
                return false;
            }
            adColonyZone.m150b(adColonyZone.m148a() - 1);
        }
        return true;
    }

    /* renamed from: b */
    void m117b(String str) {
        this.f163j = str;
    }

    /* renamed from: b */
    void m118b(boolean z) {
        this.f166m = z;
    }

    /* renamed from: a */
    void m110a(InterfaceC0651f interfaceC0651f) {
        boolean z;
        synchronized (this) {
            if (this.f165l == EnumC0652g.CLOSED) {
                z = true;
            } else {
                this.f155b = interfaceC0651f;
                z = false;
            }
        }
        if (z) {
            interfaceC0651f.mo141a();
        }
    }

    /* renamed from: a */
    void m112a(C0670f1 c0670f1) {
        if (c0670f1.m475b()) {
            return;
        }
        this.f158e = new C0691p0(c0670f1, this.f160g);
    }

    /* renamed from: a */
    void m111a(C0659c c0659c) {
        this.f156c = c0659c;
    }

    /* renamed from: a */
    void m109a(AdColonyAdOptions adColonyAdOptions) {
        this.f157d = adColonyAdOptions;
    }

    /* renamed from: a */
    void m108a(int i2) {
        this.f159f = i2;
    }

    /* renamed from: a */
    String m107a() {
        String str = this.f161h;
        return str == null ? "" : str;
    }

    /* renamed from: e */
    C0691p0 m123e() {
        return this.f158e;
    }

    /* renamed from: a */
    void m113a(String str) {
        this.f161h = str;
    }
}
