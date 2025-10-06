package com.mbridge.msdk.advanced.p305a;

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
import com.mbridge.msdk.advanced.common.C7326b;
import com.mbridge.msdk.advanced.common.C7327c;
import com.mbridge.msdk.advanced.p306b.C7322c;
import com.mbridge.msdk.advanced.p306b.C7323d;
import com.mbridge.msdk.advanced.p306b.InterfaceC7320a;
import com.mbridge.msdk.advanced.p309js.C7336a;
import com.mbridge.msdk.advanced.p309js.C7337b;
import com.mbridge.msdk.advanced.view.MBNativeAdvancedView;
import com.mbridge.msdk.advanced.view.MBNativeAdvancedWebview;
import com.mbridge.msdk.click.C7357a;
import com.mbridge.msdk.click.C7361b;
import com.mbridge.msdk.click.p315a.C7358a;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.C7601n;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p335c.C7532b;
import com.mbridge.msdk.foundation.p335c.InterfaceC7530a;
import com.mbridge.msdk.foundation.p337db.C7546h;
import com.mbridge.msdk.foundation.p337db.C7549k;
import com.mbridge.msdk.foundation.same.C7609b;
import com.mbridge.msdk.foundation.same.p339a.C7608d;
import com.mbridge.msdk.foundation.same.report.C7695k;
import com.mbridge.msdk.foundation.same.report.C7698n;
import com.mbridge.msdk.foundation.same.report.C7700p;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7716ae;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.foundation.tools.C7725an;
import com.mbridge.msdk.foundation.tools.C7748w;
import com.mbridge.msdk.mbsignalcommon.windvane.C7883g;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.out.NativeListener;
import com.mbridge.msdk.p304a.C7312b;
import com.mbridge.msdk.widget.FeedBackButton;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* compiled from: NativeAdvancedShowManager.java */
/* renamed from: com.mbridge.msdk.advanced.a.b */
/* loaded from: classes3.dex */
public final class C7318b {

    /* renamed from: c */
    private CampaignEx f18735c;

    /* renamed from: d */
    private MBNativeAdvancedView f18736d;

    /* renamed from: e */
    private C7323d f18737e;

    /* renamed from: f */
    private C7357a f18738f;

    /* renamed from: g */
    private C7322c f18739g;

    /* renamed from: h */
    private boolean f18740h;

    /* renamed from: j */
    private ImageView f18742j;

    /* renamed from: k */
    private String f18743k;

    /* renamed from: l */
    private String f18744l;

    /* renamed from: m */
    private MBridgeIds f18745m;

    /* renamed from: n */
    private boolean f18746n;

    /* renamed from: b */
    private String f18734b = "NativeAdvancedShowManager";

    /* renamed from: i */
    private int f18741i = -1;

    /* renamed from: o */
    private View.OnClickListener f18747o = new View.OnClickListener() { // from class: com.mbridge.msdk.advanced.a.b.1
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (C7318b.this.f18740h) {
                C7318b.m24043a(C7318b.this, 1);
            }
        }
    };

    /* renamed from: a */
    public Handler f18733a = new Handler(Looper.getMainLooper()) { // from class: com.mbridge.msdk.advanced.a.b.2
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            MBNativeAdvancedWebview advancedNativeWebview;
            super.handleMessage(message);
            if (message.what != 2 || C7318b.this.f18735c == null || !C7318b.this.f18735c.isActiveOm() || C7318b.this.f18736d == null || (advancedNativeWebview = C7318b.this.f18736d.getAdvancedNativeWebview()) == null) {
                return;
            }
            try {
                AdSession adSession = advancedNativeWebview.getAdSession();
                if (adSession != null) {
                    AdEvents.createAdEvents(adSession).impressionOccurred();
                    C7712aa.m26192a("OMSDK", "adSession.impressionOccurred()");
                }
            } catch (Throwable th) {
                C7712aa.m26192a("OMSDK", th.getMessage());
                if (C7318b.this.f18735c != null) {
                    String requestId = C7318b.this.f18735c.getRequestId();
                    String requestIdNotice = C7318b.this.f18735c.getRequestIdNotice();
                    String id = C7318b.this.f18735c.getId();
                    new C7700p(advancedNativeWebview.getContext()).m26120a(requestId, requestIdNotice, id, C7318b.this.f18743k, "fetch OM failed, exception" + th.getMessage());
                }
            }
        }
    };

    /* renamed from: p */
    private InterfaceC7320a f18748p = new InterfaceC7320a() { // from class: com.mbridge.msdk.advanced.a.b.3
        @Override // com.mbridge.msdk.advanced.p306b.InterfaceC7320a
        /* renamed from: a */
        public final void mo24066a(int i2) {
            C7318b.this.f18741i = i2;
            if (C7318b.this.f18736d != null) {
                C7318b.this.f18736d.changeCloseBtnState(i2);
            }
        }

        @Override // com.mbridge.msdk.advanced.p306b.InterfaceC7320a
        /* renamed from: a */
        public final void mo24068a(Object obj, String str) {
            if (C7318b.this.f18736d != null) {
                C7318b.this.f18736d.setVisibility(8);
            }
            C7318b.m24043a(C7318b.this, 1);
        }

        @Override // com.mbridge.msdk.advanced.p306b.InterfaceC7320a
        /* renamed from: a */
        public final void mo24067a(CampaignEx campaignEx) {
            C7318b.this.m24057a(campaignEx);
        }

        @Override // com.mbridge.msdk.advanced.p306b.InterfaceC7320a
        /* renamed from: b */
        public final void mo24071b(int i2) {
            C7712aa.m26198d(C7318b.this.f18734b, "resetCountdown" + i2);
        }

        @Override // com.mbridge.msdk.advanced.p306b.InterfaceC7320a
        /* renamed from: a */
        public final void mo24065a() {
            C7318b.m24043a(C7318b.this, 1);
        }

        @Override // com.mbridge.msdk.advanced.p306b.InterfaceC7320a
        /* renamed from: a */
        public final void mo24069a(boolean z) {
            if (C7318b.this.f18737e != null) {
                C7318b.this.f18746n = z;
                if (z) {
                    C7318b.this.f18737e.m24127e(C7318b.this.f18745m);
                } else {
                    C7318b.this.f18737e.m24128f(C7318b.this.f18745m);
                }
            }
        }

        @Override // com.mbridge.msdk.advanced.p306b.InterfaceC7320a
        /* renamed from: a */
        public final void mo24070a(boolean z, String str) {
            try {
                if (C7318b.this.f18737e != null) {
                    if (TextUtils.isEmpty(str)) {
                        C7318b.this.f18737e.m24124b(C7318b.this.f18745m);
                        C7318b.this.f18737e.m24126d(C7318b.this.f18745m);
                        return;
                    }
                    CampaignEx parseCampaignWithBackData = CampaignEx.parseCampaignWithBackData(CampaignEx.campaignToJsonObject(C7318b.this.f18735c));
                    parseCampaignWithBackData.setClickURL(str);
                    if (z) {
                        String str2 = C7318b.this.f18743k;
                        if (parseCampaignWithBackData != null) {
                            try {
                                if (!TextUtils.isEmpty(str) && parseCampaignWithBackData.isMraid()) {
                                    new C7700p(C7535b.m25216d().m25238g()).m26122b(parseCampaignWithBackData.getRequestId(), parseCampaignWithBackData.getRequestIdNotice(), parseCampaignWithBackData.getId(), str2, str, parseCampaignWithBackData.isBidCampaign());
                                }
                            } catch (Exception e2) {
                                e2.printStackTrace();
                            }
                        }
                    }
                    C7318b.this.m24057a(parseCampaignWithBackData);
                }
            } catch (Exception e3) {
                C7712aa.m26198d(C7318b.this.f18734b, e3.getMessage());
            }
        }
    };

    /* renamed from: a */
    public final String m24054a() {
        CampaignEx campaignEx = this.f18735c;
        return (campaignEx == null || campaignEx.getRequestId() == null) ? "" : this.f18735c.getRequestId();
    }

    /* renamed from: b */
    public final String m24060b() {
        ArrayList arrayList = new ArrayList();
        CampaignEx campaignEx = this.f18735c;
        if (campaignEx != null) {
            arrayList.add(campaignEx);
        }
        return C7609b.m25670a(arrayList);
    }

    public C7318b(Context context, String str, String str2) {
        this.f18743k = str2;
        this.f18744l = str;
        this.f18745m = new MBridgeIds(str, str2);
        if (this.f18742j == null) {
            ImageView imageView = new ImageView(context);
            this.f18742j = imageView;
            imageView.setPadding(C7717af.m26267b(context, 2.0f), C7717af.m26267b(context, 2.0f), C7717af.m26267b(context, 2.0f), C7717af.m26267b(context, 2.0f));
            Context m25238g = C7535b.m25216d().m25238g();
            this.f18742j.setScaleType(ImageView.ScaleType.FIT_XY);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f18742j.getLayoutParams();
            this.f18742j.setLayoutParams(layoutParams == null ? new RelativeLayout.LayoutParams(C7717af.m26267b(m25238g, 29.0f), C7717af.m26267b(m25238g, 16.0f)) : layoutParams);
            this.f18742j.setImageResource(m25238g.getResources().getIdentifier("mbridge_native_advanced_close_icon", "drawable", C7535b.m25216d().m25227b()));
        }
    }

    /* renamed from: a */
    public final void m24055a(C7322c c7322c) {
        this.f18739g = c7322c;
    }

    /* renamed from: a */
    public final void m24056a(C7323d c7323d) {
        this.f18737e = c7323d;
    }

    /* renamed from: c */
    public final InterfaceC7320a m24061c() {
        return this.f18748p;
    }

    /* renamed from: a */
    public final void m24058a(final CampaignEx campaignEx, final MBNativeAdvancedView mBNativeAdvancedView, boolean z) {
        MBNativeAdvancedWebview advancedNativeWebview;
        FeedBackButton m25177b;
        RelativeLayout.LayoutParams layoutParams;
        if (mBNativeAdvancedView == null) {
            return;
        }
        C7532b.m25161a().m25172a(this.f18743k, new InterfaceC7530a() { // from class: com.mbridge.msdk.advanced.a.b.4
            @Override // com.mbridge.msdk.foundation.p335c.InterfaceC7530a
            /* renamed from: a */
            public final void mo24072a() {
                String str;
                C7318b.this.m24064f();
                try {
                    JSONObject jSONObject = new JSONObject();
                    if (C7535b.m25216d().m25238g() != null) {
                        jSONObject.put("status", 1);
                    }
                    str = jSONObject.toString();
                } catch (Throwable th) {
                    C7712aa.m26196b(C7318b.this.f18734b, th.getMessage(), th);
                    str = "";
                }
                C7883g.m27078a().m27080a((WebView) mBNativeAdvancedView.getAdvancedNativeWebview(), "onFeedbackAlertStatusNotify", Base64.encodeToString(str.getBytes(), 2));
            }

            @Override // com.mbridge.msdk.foundation.p335c.InterfaceC7530a
            /* renamed from: b */
            public final void mo24074b() {
                String str;
                C7318b.this.m24063e();
                try {
                    JSONObject jSONObject = new JSONObject();
                    if (C7535b.m25216d().m25238g() != null) {
                        jSONObject.put("status", 2);
                    }
                    str = jSONObject.toString();
                } catch (Throwable th) {
                    C7712aa.m26196b(C7318b.this.f18734b, th.getMessage(), th);
                    str = "";
                }
                C7883g.m27078a().m27080a((WebView) mBNativeAdvancedView.getAdvancedNativeWebview(), "onFeedbackAlertStatusNotify", Base64.encodeToString(str.getBytes(), 2));
            }

            @Override // com.mbridge.msdk.foundation.p335c.InterfaceC7530a
            /* renamed from: a */
            public final void mo24073a(String str) {
                String str2;
                C7318b.this.m24063e();
                try {
                    JSONObject jSONObject = new JSONObject();
                    if (C7535b.m25216d().m25238g() != null) {
                        jSONObject.put("status", 2);
                    }
                    str2 = jSONObject.toString();
                } catch (Throwable th) {
                    C7712aa.m26196b(C7318b.this.f18734b, th.getMessage(), th);
                    str2 = "";
                }
                C7883g.m27078a().m27080a((WebView) mBNativeAdvancedView.getAdvancedNativeWebview(), "onFeedbackAlertStatusNotify", Base64.encodeToString(str2.getBytes(), 2));
            }
        });
        if (campaignEx.isMraid() && C7532b.m25161a().m25179b() && (m25177b = C7532b.m25161a().m25177b(this.f18743k)) != null) {
            try {
                layoutParams = (RelativeLayout.LayoutParams) m25177b.getLayoutParams();
            } catch (Exception e2) {
                e2.printStackTrace();
                layoutParams = null;
            }
            if (layoutParams == null) {
                layoutParams = new RelativeLayout.LayoutParams(C7532b.f20156a, C7532b.f20157b);
            }
            layoutParams.addRule(12);
            ViewGroup viewGroup = (ViewGroup) m25177b.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(m25177b);
            }
            mBNativeAdvancedView.addView(m25177b, layoutParams);
        }
        this.f18740h = this.f18740h;
        this.f18735c = campaignEx;
        this.f18736d = mBNativeAdvancedView;
        C7337b advancedNativeSignalCommunicationImpl = mBNativeAdvancedView.getAdvancedNativeSignalCommunicationImpl();
        if (advancedNativeSignalCommunicationImpl == null) {
            advancedNativeSignalCommunicationImpl = new C7337b(mBNativeAdvancedView.getContext(), this.f18744l, this.f18743k);
            List<CampaignEx> arrayList = new ArrayList<>();
            arrayList.add(campaignEx);
            advancedNativeSignalCommunicationImpl.m24175a(arrayList);
        }
        advancedNativeSignalCommunicationImpl.m24172a(this.f18740h ? 1 : 0);
        advancedNativeSignalCommunicationImpl.m24173a(this.f18748p);
        mBNativeAdvancedView.setAdvancedNativeSignalCommunicationImpl(advancedNativeSignalCommunicationImpl);
        if (campaignEx.isHasMBTplMark() || !this.f18740h) {
            this.f18742j.setVisibility(8);
        }
        ImageView imageView = this.f18742j;
        if (imageView != null) {
            imageView.setOnClickListener(this.f18747o);
        }
        mBNativeAdvancedView.setCloseView(this.f18742j);
        boolean z2 = false;
        if (mBNativeAdvancedView.getVisibility() != 0) {
            mBNativeAdvancedView.setVisibility(0);
        }
        boolean m26334a = C7725an.m26334a(mBNativeAdvancedView.getAdvancedNativeWebview(), 0);
        C7322c c7322c = this.f18739g;
        if (c7322c == null || m26334a || c7322c.m24110b() == null || this.f18739g.m24110b().getAlpha() < 0.5f || this.f18739g.m24110b().getVisibility() != 0 || this.f18746n) {
            if (z) {
                mBNativeAdvancedView.postDelayed(new Runnable() { // from class: com.mbridge.msdk.advanced.a.b.5
                    @Override // java.lang.Runnable
                    public final void run() {
                        C7318b.this.m24058a(campaignEx, mBNativeAdvancedView, false);
                    }
                }, 200L);
                return;
            }
            return;
        }
        mBNativeAdvancedView.show();
        C7535b.m25216d().m25221a(mBNativeAdvancedView.getContext());
        this.f18735c.setCampaignUnitId(this.f18743k);
        C7532b.m25161a().m25173a(this.f18743k, campaignEx);
        CampaignEx campaignEx2 = this.f18735c;
        if (campaignEx2 != null && campaignEx2.isActiveOm() && mBNativeAdvancedView != null && (advancedNativeWebview = mBNativeAdvancedView.getAdvancedNativeWebview()) != null) {
            try {
                AdSession m23961a = C7312b.m23961a(C7535b.m25216d().m25238g(), advancedNativeWebview, advancedNativeWebview.getUrl(), this.f18735c);
                advancedNativeWebview.setAdSession(m23961a);
                if (m23961a != null) {
                    m23961a.registerAdView(advancedNativeWebview);
                    m23961a.start();
                }
                C7712aa.m26192a("OMSDK", "adSession.start()");
            } catch (Throwable th) {
                C7712aa.m26192a("OMSDK", th.getMessage());
                CampaignEx campaignEx3 = this.f18735c;
                if (campaignEx3 != null) {
                    String requestId = campaignEx3.getRequestId();
                    String requestIdNotice = this.f18735c.getRequestIdNotice();
                    String id = this.f18735c.getId();
                    new C7700p(C7535b.m25216d().m25238g()).m26120a(requestId, requestIdNotice, id, this.f18743k, "fetch OM failed, exception" + th.getMessage());
                }
            }
        }
        if (!this.f18735c.isReport()) {
            final CampaignEx campaignEx4 = this.f18735c;
            if (!campaignEx4.isHasMBTplMark()) {
                final Context m25238g = C7535b.m25216d().m25238g();
                String str = this.f18743k;
                C7535b.m25216d().m25221a(m25238g);
                if (!TextUtils.isEmpty(campaignEx4.getImpressionURL())) {
                    new Thread(new Runnable() { // from class: com.mbridge.msdk.advanced.a.b.7
                        @Override // java.lang.Runnable
                        public final void run() {
                            try {
                                C7549k.m25353a(C7546h.m25341a(m25238g)).m25359b(campaignEx4.getId());
                            } catch (Exception unused) {
                                C7712aa.m26198d(C7318b.this.f18734b, "campain can't insert db");
                            }
                        }
                    }).start();
                    C7357a.m24458a(m25238g, campaignEx4, str, campaignEx4.getImpressionURL(), false, true, C7358a.f19152g);
                }
                if (!TextUtils.isEmpty(str) && campaignEx4.getNativeVideoTracking() != null && campaignEx4.getNativeVideoTracking().m25544p() != null) {
                    C7357a.m24459a(m25238g, campaignEx4, str, campaignEx4.getNativeVideoTracking().m25544p(), false, false);
                }
                z2 = true;
                campaignEx4.setReport(true);
                C7608d.m25660a(this.f18743k, campaignEx4, "h5_native");
            }
            if (z2) {
                Context m25238g2 = C7535b.m25216d().m25238g();
                String str2 = this.f18743k;
                if (campaignEx4 != null) {
                    try {
                        if (!TextUtils.isEmpty(campaignEx4.getOnlyImpressionURL())) {
                            C7357a.m24458a(m25238g2, campaignEx4, str2, campaignEx4.getOnlyImpressionURL(), false, true, C7358a.f19153h);
                        }
                    } catch (Throwable th2) {
                        C7712aa.m26198d(this.f18734b, th2.getMessage());
                    }
                }
                m24044a(campaignEx4, C7535b.m25216d().m25238g(), this.f18743k);
            }
            Context m25238g3 = C7535b.m25216d().m25238g();
            CampaignEx campaignEx5 = this.f18735c;
            String str3 = this.f18743k;
            if (campaignEx5 != null) {
                try {
                    if (campaignEx5.isMraid()) {
                        C7601n c7601n = new C7601n();
                        c7601n.m25634n(campaignEx5.getRequestId());
                        c7601n.m25638p(campaignEx5.getRequestIdNotice());
                        c7601n.m25642r(campaignEx5.getId());
                        c7601n.m25606b(campaignEx5.isMraid() ? C7601n.f20431a : C7601n.f20432b);
                        C7698n.m26102a(c7601n, m25238g3.getApplicationContext(), str3);
                    }
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            }
            C7323d c7323d = this.f18737e;
            if (c7323d != null) {
                c7323d.m24122a(this.f18745m);
            }
        }
        int i2 = this.f18741i;
        if (i2 != -1) {
            mBNativeAdvancedView.changeCloseBtnState(i2);
        }
        C7319c.m24079a(this.f18743k);
        C7326b.m24138b(this.f18744l + this.f18743k + campaignEx.getRequestId());
        this.f18733a.sendEmptyMessageDelayed(2, 1000L);
        C7361b.m24531a(C7535b.m25216d().m25238g(), this.f18735c.getMaitve(), this.f18735c.getMaitve_src());
    }

    /* renamed from: a */
    public final void m24059a(boolean z) {
        this.f18740h = z;
    }

    /* renamed from: a */
    public final void m24057a(final CampaignEx campaignEx) {
        if (this.f18738f == null) {
            this.f18738f = new C7357a(C7535b.m25216d().m25238g(), this.f18743k);
        }
        this.f18738f.m24486a(new NativeListener.TrackingExListener() { // from class: com.mbridge.msdk.advanced.a.b.6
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
                if (C7318b.this.f18737e != null) {
                    C7318b.this.f18737e.m24126d(C7318b.this.f18745m);
                }
            }

            @Override // com.mbridge.msdk.out.BaseTrackingListener
            public final void onStartRedirection(Campaign campaign, String str) {
                C7716ae.m26233a(campaignEx, C7318b.this.f18736d);
            }

            @Override // com.mbridge.msdk.out.BaseTrackingListener
            public final void onFinishRedirection(Campaign campaign, String str) {
                if (campaign == null) {
                    return;
                }
                C7716ae.m26235b(campaign, C7318b.this.f18736d);
            }

            @Override // com.mbridge.msdk.out.BaseTrackingListener
            public final void onRedirectionFailed(Campaign campaign, String str) {
                if (campaign == null) {
                    return;
                }
                C7716ae.m26235b(campaign, C7318b.this.f18736d);
            }
        });
        campaignEx.setCampaignUnitId(this.f18743k);
        this.f18738f.m24483a(campaignEx);
        if (!this.f18735c.isReportClick()) {
            this.f18735c.setReportClick(true);
            Context m25238g = C7535b.m25216d().m25238g();
            if (campaignEx != null && campaignEx.getNativeVideoTracking() != null && campaignEx.getNativeVideoTracking().m25536l() != null) {
                C7357a.m24459a(m25238g, campaignEx, campaignEx.getCampaignUnitId(), campaignEx.getNativeVideoTracking().m25536l(), false, false);
            }
        }
        C7323d c7323d = this.f18737e;
        if (c7323d != null) {
            c7323d.m24124b(this.f18745m);
        }
    }

    /* renamed from: a */
    private void m24044a(CampaignEx campaignEx, Context context, String str) {
        if (campaignEx != null) {
            try {
                List<String> pv_urls = campaignEx.getPv_urls();
                if (pv_urls == null || pv_urls.size() <= 0) {
                    return;
                }
                Iterator<String> it = pv_urls.iterator();
                while (it.hasNext()) {
                    C7357a.m24457a(context, campaignEx, str, it.next(), false, true);
                }
            } catch (Throwable th) {
                C7712aa.m26198d(this.f18734b, th.getMessage());
            }
        }
    }

    /* renamed from: d */
    public final void m24062d() {
        if (this.f18737e != null) {
            this.f18737e = null;
        }
        if (this.f18748p != null) {
            this.f18748p = null;
        }
        if (this.f18747o != null) {
            this.f18747o = null;
        }
        MBNativeAdvancedView mBNativeAdvancedView = this.f18736d;
        if (mBNativeAdvancedView != null) {
            mBNativeAdvancedView.destroy();
        }
        if (this.f18739g != null) {
            this.f18739g = null;
        }
        C7532b.m25161a().m25180c(this.f18743k);
    }

    /* renamed from: e */
    public final void m24063e() {
        MBNativeAdvancedWebview advancedNativeWebview;
        if (this.f18736d == null || C7532b.f20158c || (advancedNativeWebview = this.f18736d.getAdvancedNativeWebview()) == null || advancedNativeWebview.isDestoryed()) {
            return;
        }
        C7336a.m24166a(advancedNativeWebview, "onViewAppeared", "");
    }

    /* renamed from: f */
    public final void m24064f() {
        MBNativeAdvancedWebview advancedNativeWebview;
        MBNativeAdvancedView mBNativeAdvancedView = this.f18736d;
        if (mBNativeAdvancedView == null || (advancedNativeWebview = mBNativeAdvancedView.getAdvancedNativeWebview()) == null || advancedNativeWebview.isDestoryed()) {
            return;
        }
        C7883g.m27078a().m27080a((WebView) advancedNativeWebview, "onViewDisappeared", "");
    }

    /* renamed from: a */
    static /* synthetic */ void m24043a(C7318b c7318b, int i2) {
        C7327c c7327c;
        C7323d c7323d = c7318b.f18737e;
        if (c7323d != null) {
            c7323d.m24125c(c7318b.f18745m);
            c7318b.f18737e = null;
            String str = c7318b.f18743k;
            CampaignEx campaignEx = c7318b.f18735c;
            if (campaignEx != null && campaignEx.isMraid()) {
                C7601n c7601n = new C7601n("2000061", campaignEx.getId(), campaignEx.getRequestId(), campaignEx.getRequestIdNotice(), str, C7748w.m26456r(C7535b.m25216d().m25238g()));
                c7601n.m25606b(C7601n.f20431a);
                C7698n.m26106b(c7601n, C7535b.m25216d().m25238g(), str);
            }
        }
        if (c7318b.f18735c != null) {
            c7327c = C7327c.m24139a().m24144b(c7318b.f18743k).m24147d(c7318b.f18735c.getRequestId()).m24150g(c7318b.f18735c.getRequestIdNotice()).m24146c(c7318b.f18735c.getId()).m24148e(c7318b.f18735c.getCreativeId() + "").m24141a(c7318b.f18735c.isBidCampaign());
        } else {
            c7327c = null;
        }
        String str2 = c7318b.f18743k;
        if (c7327c != null) {
            c7327c.m24140a("2000069");
            c7327c.m24142a(i2);
            if (C7695k.m26035a().m26047c()) {
                C7695k.m26035a().m26045a(c7327c.m24145b());
            } else {
                C7698n.m26105a(c7327c.m24145b(), C7535b.m25216d().m25238g(), str2);
            }
        }
        MBNativeAdvancedView mBNativeAdvancedView = c7318b.f18736d;
        if (mBNativeAdvancedView != null) {
            mBNativeAdvancedView.setVisibility(8);
            c7318b.m24064f();
            MBNativeAdvancedWebview advancedNativeWebview = c7318b.f18736d.getAdvancedNativeWebview();
            if (advancedNativeWebview != null) {
                advancedNativeWebview.finishAdSession();
            }
        }
        Handler handler = c7318b.f18733a;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }
}
