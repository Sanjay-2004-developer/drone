package com.mbridge.msdk.advanced.a;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.iab.omid.library.mmadbridge.adsession.AdEvents;
import com.iab.omid.library.mmadbridge.adsession.AdSession;
import com.mbridge.msdk.advanced.b.d;
import com.mbridge.msdk.advanced.view.MBNativeAdvancedView;
import com.mbridge.msdk.advanced.view.MBNativeAdvancedWebview;
import com.mbridge.msdk.foundation.db.h;
import com.mbridge.msdk.foundation.db.k;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.n;
import com.mbridge.msdk.foundation.same.report.p;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.ae;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.foundation.tools.an;
import com.mbridge.msdk.foundation.tools.w;
import com.mbridge.msdk.mbsignalcommon.windvane.g;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.out.NativeListener;
import com.mbridge.msdk.widget.FeedBackButton;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* compiled from: NativeAdvancedShowManager.java */
/* loaded from: classes3.dex */
public final class b {

    /* renamed from: c, reason: collision with root package name */
    private CampaignEx f12098c;

    /* renamed from: d, reason: collision with root package name */
    private MBNativeAdvancedView f12099d;

    /* renamed from: e, reason: collision with root package name */
    private d f12100e;

    /* renamed from: f, reason: collision with root package name */
    private com.mbridge.msdk.click.a f12101f;

    /* renamed from: g, reason: collision with root package name */
    private com.mbridge.msdk.advanced.b.c f12102g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f12103h;

    /* renamed from: j, reason: collision with root package name */
    private ImageView f12105j;

    /* renamed from: k, reason: collision with root package name */
    private String f12106k;

    /* renamed from: l, reason: collision with root package name */
    private String f12107l;

    /* renamed from: m, reason: collision with root package name */
    private MBridgeIds f12108m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f12109n;

    /* renamed from: b, reason: collision with root package name */
    private String f12097b = "NativeAdvancedShowManager";

    /* renamed from: i, reason: collision with root package name */
    private int f12104i = -1;

    /* renamed from: o, reason: collision with root package name */
    private View.OnClickListener f12110o = new View.OnClickListener() { // from class: com.mbridge.msdk.advanced.a.b.1
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (b.this.f12103h) {
                b.a(b.this, 1);
            }
        }
    };

    /* renamed from: a, reason: collision with root package name */
    public Handler f12096a = new Handler(Looper.getMainLooper()) { // from class: com.mbridge.msdk.advanced.a.b.2
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            MBNativeAdvancedWebview advancedNativeWebview;
            super.handleMessage(message);
            if (message.what != 2 || b.this.f12098c == null || !b.this.f12098c.isActiveOm() || b.this.f12099d == null || (advancedNativeWebview = b.this.f12099d.getAdvancedNativeWebview()) == null) {
                return;
            }
            try {
                AdSession adSession = advancedNativeWebview.getAdSession();
                if (adSession != null) {
                    AdEvents.createAdEvents(adSession).impressionOccurred();
                    aa.a("OMSDK", "adSession.impressionOccurred()");
                }
            } catch (Throwable th) {
                aa.a("OMSDK", th.getMessage());
                if (b.this.f12098c != null) {
                    String requestId = b.this.f12098c.getRequestId();
                    String requestIdNotice = b.this.f12098c.getRequestIdNotice();
                    String id = b.this.f12098c.getId();
                    new p(advancedNativeWebview.getContext()).a(requestId, requestIdNotice, id, b.this.f12106k, "fetch OM failed, exception" + th.getMessage());
                }
            }
        }
    };

    /* renamed from: p, reason: collision with root package name */
    private com.mbridge.msdk.advanced.b.a f12111p = new com.mbridge.msdk.advanced.b.a() { // from class: com.mbridge.msdk.advanced.a.b.3
        @Override // com.mbridge.msdk.advanced.b.a
        public final void a(int i2) {
            b.this.f12104i = i2;
            if (b.this.f12099d != null) {
                b.this.f12099d.changeCloseBtnState(i2);
            }
        }

        @Override // com.mbridge.msdk.advanced.b.a
        public final void a(Object obj, String str) {
            if (b.this.f12099d != null) {
                b.this.f12099d.setVisibility(8);
            }
            b.a(b.this, 1);
        }

        @Override // com.mbridge.msdk.advanced.b.a
        public final void a(CampaignEx campaignEx) {
            b.this.a(campaignEx);
        }

        @Override // com.mbridge.msdk.advanced.b.a
        public final void b(int i2) {
            aa.d(b.this.f12097b, "resetCountdown" + i2);
        }

        @Override // com.mbridge.msdk.advanced.b.a
        public final void a() {
            b.a(b.this, 1);
        }

        @Override // com.mbridge.msdk.advanced.b.a
        public final void a(boolean z) {
            if (b.this.f12100e != null) {
                b.this.f12109n = z;
                if (z) {
                    b.this.f12100e.e(b.this.f12108m);
                } else {
                    b.this.f12100e.f(b.this.f12108m);
                }
            }
        }

        @Override // com.mbridge.msdk.advanced.b.a
        public final void a(boolean z, String str) {
            try {
                if (b.this.f12100e != null) {
                    if (TextUtils.isEmpty(str)) {
                        b.this.f12100e.b(b.this.f12108m);
                        b.this.f12100e.d(b.this.f12108m);
                        return;
                    }
                    CampaignEx parseCampaignWithBackData = CampaignEx.parseCampaignWithBackData(CampaignEx.campaignToJsonObject(b.this.f12098c));
                    parseCampaignWithBackData.setClickURL(str);
                    if (z) {
                        String str2 = b.this.f12106k;
                        if (parseCampaignWithBackData != null) {
                            try {
                                if (!TextUtils.isEmpty(str) && parseCampaignWithBackData.isMraid()) {
                                    new p(com.mbridge.msdk.foundation.controller.b.d().g()).b(parseCampaignWithBackData.getRequestId(), parseCampaignWithBackData.getRequestIdNotice(), parseCampaignWithBackData.getId(), str2, str, parseCampaignWithBackData.isBidCampaign());
                                }
                            } catch (Exception e2) {
                                e2.printStackTrace();
                            }
                        }
                    }
                    b.this.a(parseCampaignWithBackData);
                }
            } catch (Exception e3) {
                aa.d(b.this.f12097b, e3.getMessage());
            }
        }
    };

    public final String a() {
        CampaignEx campaignEx = this.f12098c;
        return (campaignEx == null || campaignEx.getRequestId() == null) ? "" : this.f12098c.getRequestId();
    }

    public final String b() {
        ArrayList arrayList = new ArrayList();
        CampaignEx campaignEx = this.f12098c;
        if (campaignEx != null) {
            arrayList.add(campaignEx);
        }
        return com.mbridge.msdk.foundation.same.b.a(arrayList);
    }

    public b(Context context, String str, String str2) {
        this.f12106k = str2;
        this.f12107l = str;
        this.f12108m = new MBridgeIds(str, str2);
        if (this.f12105j == null) {
            ImageView imageView = new ImageView(context);
            this.f12105j = imageView;
            imageView.setPadding(af.b(context, 2.0f), af.b(context, 2.0f), af.b(context, 2.0f), af.b(context, 2.0f));
            Context g2 = com.mbridge.msdk.foundation.controller.b.d().g();
            this.f12105j.setScaleType(ImageView.ScaleType.FIT_XY);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f12105j.getLayoutParams();
            this.f12105j.setLayoutParams(layoutParams == null ? new RelativeLayout.LayoutParams(af.b(g2, 29.0f), af.b(g2, 16.0f)) : layoutParams);
            this.f12105j.setImageResource(g2.getResources().getIdentifier("mbridge_native_advanced_close_icon", "drawable", com.mbridge.msdk.foundation.controller.b.d().b()));
        }
    }

    public final void a(com.mbridge.msdk.advanced.b.c cVar) {
        this.f12102g = cVar;
    }

    public final void a(d dVar) {
        this.f12100e = dVar;
    }

    public final com.mbridge.msdk.advanced.b.a c() {
        return this.f12111p;
    }

    public final void a(final CampaignEx campaignEx, final MBNativeAdvancedView mBNativeAdvancedView, boolean z) {
        MBNativeAdvancedWebview advancedNativeWebview;
        FeedBackButton b2;
        RelativeLayout.LayoutParams layoutParams;
        if (mBNativeAdvancedView == null) {
            return;
        }
        com.mbridge.msdk.foundation.c.b.a().a(this.f12106k, new com.mbridge.msdk.foundation.c.a() { // from class: com.mbridge.msdk.advanced.a.b.4
            @Override // com.mbridge.msdk.foundation.c.a
            public final void a() {
                String str;
                b.this.f();
                try {
                    JSONObject jSONObject = new JSONObject();
                    if (com.mbridge.msdk.foundation.controller.b.d().g() != null) {
                        jSONObject.put("status", 1);
                    }
                    str = jSONObject.toString();
                } catch (Throwable th) {
                    aa.b(b.this.f12097b, th.getMessage(), th);
                    str = "";
                }
                g.a().a((WebView) mBNativeAdvancedView.getAdvancedNativeWebview(), "onFeedbackAlertStatusNotify", Base64.encodeToString(str.getBytes(), 2));
            }

            @Override // com.mbridge.msdk.foundation.c.a
            public final void b() {
                String str;
                b.this.e();
                try {
                    JSONObject jSONObject = new JSONObject();
                    if (com.mbridge.msdk.foundation.controller.b.d().g() != null) {
                        jSONObject.put("status", 2);
                    }
                    str = jSONObject.toString();
                } catch (Throwable th) {
                    aa.b(b.this.f12097b, th.getMessage(), th);
                    str = "";
                }
                g.a().a((WebView) mBNativeAdvancedView.getAdvancedNativeWebview(), "onFeedbackAlertStatusNotify", Base64.encodeToString(str.getBytes(), 2));
            }

            @Override // com.mbridge.msdk.foundation.c.a
            public final void a(String str) {
                String str2;
                b.this.e();
                try {
                    JSONObject jSONObject = new JSONObject();
                    if (com.mbridge.msdk.foundation.controller.b.d().g() != null) {
                        jSONObject.put("status", 2);
                    }
                    str2 = jSONObject.toString();
                } catch (Throwable th) {
                    aa.b(b.this.f12097b, th.getMessage(), th);
                    str2 = "";
                }
                g.a().a((WebView) mBNativeAdvancedView.getAdvancedNativeWebview(), "onFeedbackAlertStatusNotify", Base64.encodeToString(str2.getBytes(), 2));
            }
        });
        if (campaignEx.isMraid() && com.mbridge.msdk.foundation.c.b.a().b() && (b2 = com.mbridge.msdk.foundation.c.b.a().b(this.f12106k)) != null) {
            try {
                layoutParams = (RelativeLayout.LayoutParams) b2.getLayoutParams();
            } catch (Exception e2) {
                e2.printStackTrace();
                layoutParams = null;
            }
            if (layoutParams == null) {
                layoutParams = new RelativeLayout.LayoutParams(com.mbridge.msdk.foundation.c.b.f13338a, com.mbridge.msdk.foundation.c.b.f13339b);
            }
            layoutParams.addRule(12);
            ViewGroup viewGroup = (ViewGroup) b2.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(b2);
            }
            mBNativeAdvancedView.addView(b2, layoutParams);
        }
        this.f12103h = this.f12103h;
        this.f12098c = campaignEx;
        this.f12099d = mBNativeAdvancedView;
        com.mbridge.msdk.advanced.js.b advancedNativeSignalCommunicationImpl = mBNativeAdvancedView.getAdvancedNativeSignalCommunicationImpl();
        if (advancedNativeSignalCommunicationImpl == null) {
            advancedNativeSignalCommunicationImpl = new com.mbridge.msdk.advanced.js.b(mBNativeAdvancedView.getContext(), this.f12107l, this.f12106k);
            List<CampaignEx> arrayList = new ArrayList<>();
            arrayList.add(campaignEx);
            advancedNativeSignalCommunicationImpl.a(arrayList);
        }
        advancedNativeSignalCommunicationImpl.a(this.f12103h ? 1 : 0);
        advancedNativeSignalCommunicationImpl.a(this.f12111p);
        mBNativeAdvancedView.setAdvancedNativeSignalCommunicationImpl(advancedNativeSignalCommunicationImpl);
        if (campaignEx.isHasMBTplMark() || !this.f12103h) {
            this.f12105j.setVisibility(8);
        }
        ImageView imageView = this.f12105j;
        if (imageView != null) {
            imageView.setOnClickListener(this.f12110o);
        }
        mBNativeAdvancedView.setCloseView(this.f12105j);
        boolean z2 = false;
        if (mBNativeAdvancedView.getVisibility() != 0) {
            mBNativeAdvancedView.setVisibility(0);
        }
        boolean a2 = an.a(mBNativeAdvancedView.getAdvancedNativeWebview(), 0);
        com.mbridge.msdk.advanced.b.c cVar = this.f12102g;
        if (cVar == null || a2 || cVar.b() == null || this.f12102g.b().getAlpha() < 0.5f || this.f12102g.b().getVisibility() != 0 || this.f12109n) {
            if (z) {
                mBNativeAdvancedView.postDelayed(new Runnable() { // from class: com.mbridge.msdk.advanced.a.b.5
                    @Override // java.lang.Runnable
                    public final void run() {
                        b.this.a(campaignEx, mBNativeAdvancedView, false);
                    }
                }, 200L);
                return;
            }
            return;
        }
        mBNativeAdvancedView.show();
        com.mbridge.msdk.foundation.controller.b.d().a(mBNativeAdvancedView.getContext());
        this.f12098c.setCampaignUnitId(this.f12106k);
        com.mbridge.msdk.foundation.c.b.a().a(this.f12106k, campaignEx);
        CampaignEx campaignEx2 = this.f12098c;
        if (campaignEx2 != null && campaignEx2.isActiveOm() && mBNativeAdvancedView != null && (advancedNativeWebview = mBNativeAdvancedView.getAdvancedNativeWebview()) != null) {
            try {
                AdSession a3 = com.mbridge.msdk.a.b.a(com.mbridge.msdk.foundation.controller.b.d().g(), advancedNativeWebview, advancedNativeWebview.getUrl(), this.f12098c);
                advancedNativeWebview.setAdSession(a3);
                if (a3 != null) {
                    a3.registerAdView(advancedNativeWebview);
                    a3.start();
                }
                aa.a("OMSDK", "adSession.start()");
            } catch (Throwable th) {
                aa.a("OMSDK", th.getMessage());
                CampaignEx campaignEx3 = this.f12098c;
                if (campaignEx3 != null) {
                    String requestId = campaignEx3.getRequestId();
                    String requestIdNotice = this.f12098c.getRequestIdNotice();
                    String id = this.f12098c.getId();
                    new p(com.mbridge.msdk.foundation.controller.b.d().g()).a(requestId, requestIdNotice, id, this.f12106k, "fetch OM failed, exception" + th.getMessage());
                }
            }
        }
        if (!this.f12098c.isReport()) {
            final CampaignEx campaignEx4 = this.f12098c;
            if (!campaignEx4.isHasMBTplMark()) {
                final Context g2 = com.mbridge.msdk.foundation.controller.b.d().g();
                String str = this.f12106k;
                com.mbridge.msdk.foundation.controller.b.d().a(g2);
                if (!TextUtils.isEmpty(campaignEx4.getImpressionURL())) {
                    new Thread(new Runnable() { // from class: com.mbridge.msdk.advanced.a.b.7
                        @Override // java.lang.Runnable
                        public final void run() {
                            try {
                                k.a(h.a(g2)).b(campaignEx4.getId());
                            } catch (Exception unused) {
                                aa.d(b.this.f12097b, "campain can't insert db");
                            }
                        }
                    }).start();
                    com.mbridge.msdk.click.a.a(g2, campaignEx4, str, campaignEx4.getImpressionURL(), false, true, com.mbridge.msdk.click.a.a.f12395g);
                }
                if (!TextUtils.isEmpty(str) && campaignEx4.getNativeVideoTracking() != null && campaignEx4.getNativeVideoTracking().p() != null) {
                    com.mbridge.msdk.click.a.a(g2, campaignEx4, str, campaignEx4.getNativeVideoTracking().p(), false, false);
                }
                z2 = true;
                campaignEx4.setReport(true);
                com.mbridge.msdk.foundation.same.a.d.a(this.f12106k, campaignEx4, "h5_native");
            }
            if (z2) {
                Context g3 = com.mbridge.msdk.foundation.controller.b.d().g();
                String str2 = this.f12106k;
                if (campaignEx4 != null) {
                    try {
                        if (!TextUtils.isEmpty(campaignEx4.getOnlyImpressionURL())) {
                            com.mbridge.msdk.click.a.a(g3, campaignEx4, str2, campaignEx4.getOnlyImpressionURL(), false, true, com.mbridge.msdk.click.a.a.f12396h);
                        }
                    } catch (Throwable th2) {
                        aa.d(this.f12097b, th2.getMessage());
                    }
                }
                a(campaignEx4, com.mbridge.msdk.foundation.controller.b.d().g(), this.f12106k);
            }
            Context g4 = com.mbridge.msdk.foundation.controller.b.d().g();
            CampaignEx campaignEx5 = this.f12098c;
            String str3 = this.f12106k;
            if (campaignEx5 != null) {
                try {
                    if (campaignEx5.isMraid()) {
                        n nVar = new n();
                        nVar.n(campaignEx5.getRequestId());
                        nVar.p(campaignEx5.getRequestIdNotice());
                        nVar.r(campaignEx5.getId());
                        nVar.b(campaignEx5.isMraid() ? n.f13601a : n.f13602b);
                        com.mbridge.msdk.foundation.same.report.n.a(nVar, g4.getApplicationContext(), str3);
                    }
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            }
            d dVar = this.f12100e;
            if (dVar != null) {
                dVar.a(this.f12108m);
            }
        }
        int i2 = this.f12104i;
        if (i2 != -1) {
            mBNativeAdvancedView.changeCloseBtnState(i2);
        }
        c.a(this.f12106k);
        com.mbridge.msdk.advanced.common.b.b(this.f12107l + this.f12106k + campaignEx.getRequestId());
        this.f12096a.sendEmptyMessageDelayed(2, 1000L);
        com.mbridge.msdk.click.b.a(com.mbridge.msdk.foundation.controller.b.d().g(), this.f12098c.getMaitve(), this.f12098c.getMaitve_src());
    }

    public final void a(boolean z) {
        this.f12103h = z;
    }

    public final void a(final CampaignEx campaignEx) {
        if (this.f12101f == null) {
            this.f12101f = new com.mbridge.msdk.click.a(com.mbridge.msdk.foundation.controller.b.d().g(), this.f12106k);
        }
        this.f12101f.a(new NativeListener.TrackingExListener() { // from class: com.mbridge.msdk.advanced.a.b.6
            @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
            public final void onDismissLoading(Campaign campaign) {
            }

            @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
            public final void onDownloadFinish(Campaign campaign) {
            }

            @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
            public final void onDownloadProgress(int i2) {
            }

            @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
            public final void onDownloadStart(Campaign campaign) {
            }

            @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
            public final boolean onInterceptDefaultLoadingDialog() {
                return false;
            }

            @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
            public final void onShowLoading(Campaign campaign) {
            }

            @Override // com.mbridge.msdk.out.NativeListener.TrackingExListener
            public final void onLeaveApp() {
                if (b.this.f12100e != null) {
                    b.this.f12100e.d(b.this.f12108m);
                }
            }

            @Override // com.mbridge.msdk.out.BaseTrackingListener
            public final void onStartRedirection(Campaign campaign, String str) {
                ae.a(campaignEx, b.this.f12099d);
            }

            @Override // com.mbridge.msdk.out.BaseTrackingListener
            public final void onFinishRedirection(Campaign campaign, String str) {
                if (campaign == null) {
                    return;
                }
                ae.b(campaign, b.this.f12099d);
            }

            @Override // com.mbridge.msdk.out.BaseTrackingListener
            public final void onRedirectionFailed(Campaign campaign, String str) {
                if (campaign == null) {
                    return;
                }
                ae.b(campaign, b.this.f12099d);
            }
        });
        campaignEx.setCampaignUnitId(this.f12106k);
        this.f12101f.a(campaignEx);
        if (!this.f12098c.isReportClick()) {
            this.f12098c.setReportClick(true);
            Context g2 = com.mbridge.msdk.foundation.controller.b.d().g();
            if (campaignEx != null && campaignEx.getNativeVideoTracking() != null && campaignEx.getNativeVideoTracking().l() != null) {
                com.mbridge.msdk.click.a.a(g2, campaignEx, campaignEx.getCampaignUnitId(), campaignEx.getNativeVideoTracking().l(), false, false);
            }
        }
        d dVar = this.f12100e;
        if (dVar != null) {
            dVar.b(this.f12108m);
        }
    }

    private void a(CampaignEx campaignEx, Context context, String str) {
        if (campaignEx != null) {
            try {
                List<String> pv_urls = campaignEx.getPv_urls();
                if (pv_urls == null || pv_urls.size() <= 0) {
                    return;
                }
                Iterator<String> it = pv_urls.iterator();
                while (it.hasNext()) {
                    com.mbridge.msdk.click.a.a(context, campaignEx, str, it.next(), false, true);
                }
            } catch (Throwable th) {
                aa.d(this.f12097b, th.getMessage());
            }
        }
    }

    public final void d() {
        if (this.f12100e != null) {
            this.f12100e = null;
        }
        if (this.f12111p != null) {
            this.f12111p = null;
        }
        if (this.f12110o != null) {
            this.f12110o = null;
        }
        MBNativeAdvancedView mBNativeAdvancedView = this.f12099d;
        if (mBNativeAdvancedView != null) {
            mBNativeAdvancedView.destroy();
        }
        if (this.f12102g != null) {
            this.f12102g = null;
        }
        com.mbridge.msdk.foundation.c.b.a().c(this.f12106k);
    }

    public final void e() {
        MBNativeAdvancedWebview advancedNativeWebview;
        if (this.f12099d == null || com.mbridge.msdk.foundation.c.b.f13340c || (advancedNativeWebview = this.f12099d.getAdvancedNativeWebview()) == null || advancedNativeWebview.isDestoryed()) {
            return;
        }
        com.mbridge.msdk.advanced.js.a.a(advancedNativeWebview, "onViewAppeared", "");
    }

    public final void f() {
        MBNativeAdvancedWebview advancedNativeWebview;
        MBNativeAdvancedView mBNativeAdvancedView = this.f12099d;
        if (mBNativeAdvancedView == null || (advancedNativeWebview = mBNativeAdvancedView.getAdvancedNativeWebview()) == null || advancedNativeWebview.isDestoryed()) {
            return;
        }
        g.a().a((WebView) advancedNativeWebview, "onViewDisappeared", "");
    }

    static /* synthetic */ void a(b bVar, int i2) {
        com.mbridge.msdk.advanced.common.c cVar;
        d dVar = bVar.f12100e;
        if (dVar != null) {
            dVar.c(bVar.f12108m);
            bVar.f12100e = null;
            String str = bVar.f12106k;
            CampaignEx campaignEx = bVar.f12098c;
            if (campaignEx != null && campaignEx.isMraid()) {
                n nVar = new n("2000061", campaignEx.getId(), campaignEx.getRequestId(), campaignEx.getRequestIdNotice(), str, w.r(com.mbridge.msdk.foundation.controller.b.d().g()));
                nVar.b(n.f13601a);
                com.mbridge.msdk.foundation.same.report.n.b(nVar, com.mbridge.msdk.foundation.controller.b.d().g(), str);
            }
        }
        if (bVar.f12098c != null) {
            cVar = com.mbridge.msdk.advanced.common.c.a().b(bVar.f12106k).d(bVar.f12098c.getRequestId()).g(bVar.f12098c.getRequestIdNotice()).c(bVar.f12098c.getId()).e(bVar.f12098c.getCreativeId() + "").a(bVar.f12098c.isBidCampaign());
        } else {
            cVar = null;
        }
        String str2 = bVar.f12106k;
        if (cVar != null) {
            cVar.a("2000069");
            cVar.a(i2);
            if (com.mbridge.msdk.foundation.same.report.k.a().c()) {
                com.mbridge.msdk.foundation.same.report.k.a().a(cVar.b());
            } else {
                com.mbridge.msdk.foundation.same.report.n.a(cVar.b(), com.mbridge.msdk.foundation.controller.b.d().g(), str2);
            }
        }
        MBNativeAdvancedView mBNativeAdvancedView = bVar.f12099d;
        if (mBNativeAdvancedView != null) {
            mBNativeAdvancedView.setVisibility(8);
            bVar.f();
            MBNativeAdvancedWebview advancedNativeWebview = bVar.f12099d.getAdvancedNativeWebview();
            if (advancedNativeWebview != null) {
                advancedNativeWebview.finishAdSession();
            }
        }
        Handler handler = bVar.f12096a;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }
}
