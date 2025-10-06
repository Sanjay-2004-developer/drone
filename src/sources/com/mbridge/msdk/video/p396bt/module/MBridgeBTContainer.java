package com.mbridge.msdk.video.p396bt.module;

import android.content.Context;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.click.C7357a;
import com.mbridge.msdk.click.p315a.C7358a;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.C7590c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p335c.C7532b;
import com.mbridge.msdk.foundation.p335c.InterfaceC7530a;
import com.mbridge.msdk.foundation.p337db.C7540b;
import com.mbridge.msdk.foundation.p337db.C7544f;
import com.mbridge.msdk.foundation.p337db.C7546h;
import com.mbridge.msdk.foundation.same.C7604a;
import com.mbridge.msdk.foundation.same.p339a.C7608d;
import com.mbridge.msdk.foundation.same.p344f.C7630b;
import com.mbridge.msdk.foundation.same.report.C7697m;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7716ae;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.foundation.tools.C7740o;
import com.mbridge.msdk.foundation.tools.C7745t;
import com.mbridge.msdk.foundation.tools.C7748w;
import com.mbridge.msdk.interstitial.view.MBInterstitialActivity;
import com.mbridge.msdk.mbsignalcommon.windvane.C7883g;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.video.dynview.C8266a;
import com.mbridge.msdk.video.dynview.C8268b;
import com.mbridge.msdk.video.dynview.p401b.C8269a;
import com.mbridge.msdk.video.dynview.p402c.EnumC8272a;
import com.mbridge.msdk.video.dynview.p404e.InterfaceC8277d;
import com.mbridge.msdk.video.dynview.p404e.InterfaceC8280g;
import com.mbridge.msdk.video.dynview.p408h.C8285a;
import com.mbridge.msdk.video.module.p417b.C8391a;
import com.mbridge.msdk.video.module.p417b.C8392b;
import com.mbridge.msdk.video.p396bt.module.p398a.InterfaceC8256a;
import com.mbridge.msdk.video.p396bt.module.p398a.InterfaceC8257b;
import com.mbridge.msdk.video.p396bt.module.p399b.C8260c;
import com.mbridge.msdk.video.p396bt.module.p399b.InterfaceC8265h;
import com.mbridge.msdk.video.p396bt.p397a.C8221c;
import com.mbridge.msdk.video.signal.InterfaceC8409b;
import com.mbridge.msdk.video.signal.container.AbstractJSContainer;
import com.mbridge.msdk.video.signal.factory.C8506b;
import com.mbridge.msdk.video.signal.p419a.C8397c;
import com.mbridge.msdk.video.signal.p419a.C8404j;
import com.mbridge.msdk.videocommon.C8511a;
import com.mbridge.msdk.videocommon.download.C8522a;
import com.mbridge.msdk.videocommon.p420a.C8512a;
import com.mbridge.msdk.videocommon.p421b.C8515c;
import com.mbridge.msdk.videocommon.p423d.C8520b;
import com.mbridge.msdk.videocommon.p423d.C8521c;
import com.mbridge.msdk.widget.FeedBackButton;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class MBridgeBTContainer extends AbstractJSContainer implements InterfaceC8409b {

    /* renamed from: a */
    private static final String f23210a = "MBridgeBTContainer";

    /* renamed from: A */
    private boolean f23211A;

    /* renamed from: B */
    private String f23212B;

    /* renamed from: C */
    private boolean f23213C;

    /* renamed from: D */
    private List<CampaignEx> f23214D;

    /* renamed from: E */
    private List<C8522a> f23215E;

    /* renamed from: F */
    private InterfaceC8256a f23216F;

    /* renamed from: G */
    private InterfaceC8265h f23217G;

    /* renamed from: H */
    private InterfaceC8265h f23218H;

    /* renamed from: I */
    private InterfaceC8257b f23219I;

    /* renamed from: J */
    private String f23220J;

    /* renamed from: K */
    private String f23221K;

    /* renamed from: L */
    private String f23222L;

    /* renamed from: M */
    private String f23223M;

    /* renamed from: N */
    private boolean f23224N;

    /* renamed from: O */
    private int f23225O;

    /* renamed from: P */
    private InterfaceC8277d f23226P;

    /* renamed from: b */
    private int f23227b;

    /* renamed from: c */
    private int f23228c;

    /* renamed from: d */
    private FrameLayout f23229d;

    /* renamed from: e */
    private MBridgeBTLayout f23230e;

    /* renamed from: f */
    private WindVaneWebView f23231f;

    /* renamed from: g */
    private LayoutInflater f23232g;

    /* renamed from: h */
    private Context f23233h;

    /* renamed from: i */
    private TextView f23234i;

    /* renamed from: y */
    private ImageView f23235y;

    /* renamed from: z */
    private boolean f23236z;

    @Override // com.mbridge.msdk.video.signal.InterfaceC8502d
    public void click(int i2, String str) {
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8502d
    public void handlerH5Exception(int i2, String str) {
    }

    public MBridgeBTContainer(Context context) {
        super(context);
        this.f23227b = 0;
        this.f23228c = 1;
        this.f23236z = false;
        this.f23211A = true;
        this.f23213C = false;
        init(context);
    }

    public MBridgeBTContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f23227b = 0;
        this.f23228c = 1;
        this.f23236z = false;
        this.f23211A = true;
        this.f23213C = false;
        init(context);
    }

    public void init(Context context) {
        this.f23233h = context;
        this.f23232g = LayoutInflater.from(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate() {
        String str;
        WindVaneWebView windVaneWebView;
        CampaignEx campaignEx;
        try {
            int findLayout = findLayout("mbridge_bt_container");
            if (findLayout < 0) {
                mo28039a("mbridge_bt_container layout null");
                return;
            }
            FrameLayout frameLayout = (FrameLayout) this.f23232g.inflate(findLayout, this);
            this.f23229d = frameLayout;
            if (frameLayout == null) {
                mo28039a("ViewIds null");
                return;
            }
            this.f23221K = "";
            List<CampaignEx> list = this.f23214D;
            if (list == null || list.size() <= 0) {
                str = "";
            } else {
                CampaignEx campaignEx2 = this.f23214D.get(0);
                str = campaignEx2.getCMPTEntryUrl();
                this.f23221K = campaignEx2.getRequestId();
                this.f23222L = campaignEx2.getCurrentLRid();
            }
            C8511a.a m28680a = C8511a.m28680a(this.f24298k + "_" + this.f23221K + "_" + str);
            RelativeLayout.LayoutParams layoutParams = null;
            Object[] objArr = 0;
            if (m28680a != null) {
                this.f23212B = m28680a.m28694b();
                C7712aa.m26192a(f23210a, "get BT wraper.getTag = " + this.f23212B);
                m28680a.m28692a("");
                windVaneWebView = m28680a.m28690a();
            } else {
                windVaneWebView = null;
            }
            this.f23231f = windVaneWebView;
            C8511a.m28686b(this.f24298k + "_" + this.f23221K + "_" + str);
            if (this.f23231f != null) {
                C8506b c8506b = new C8506b(this.f24297j, this, this.f23231f);
                registerJsFactory(c8506b);
                this.f23231f.setApiManagerJSFactory(c8506b);
                if (this.f23231f.getParent() != null) {
                    mo28039a("preload template webview is null or load error");
                    return;
                }
                if (this.f23231f.getObject() instanceof C8404j) {
                    c8506b.m28677a((C8404j) this.f23231f.getObject());
                    if (this.f23231f != null) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put(C7604a.f20487k, C7717af.m26287e(getContext()));
                        try {
                            try {
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("name", this.f24302o.m28727a());
                                jSONObject2.put("amount", this.f24302o.m28730b());
                                jSONObject2.put("id", this.f24303p);
                                jSONObject.put("userId", this.f24301n);
                                jSONObject.put("reward", jSONObject2);
                                jSONObject.put("playVideoMute", this.f24304q);
                                jSONObject.put("extra", this.f23223M);
                            } catch (JSONException e2) {
                                C7712aa.m26192a(f23210a, e2.getMessage());
                            }
                        } catch (Exception e3) {
                            C7712aa.m26192a(f23210a, e3.getMessage());
                        }
                        this.f23218H = new C8260c(m28056c(), "");
                        String jSONObject3 = jSONObject.toString();
                        try {
                            HashMap hashMap = new HashMap();
                            hashMap.put("type", "1");
                            C7697m.m26065a().m26096b("2000133", this.f23222L, hashMap);
                        } catch (Exception unused) {
                        }
                        getJSNotifyProxy().mo28540a(jSONObject3);
                        getJSCommon().mo28517b(true);
                        getJSCommon().mo28511a(new C8241b());
                    }
                    ((C8397c) getJSCommon()).f23987l.mo28043a();
                }
                this.f23231f.setBackgroundColor(0);
                LinkedHashMap<String, View> m27945b = C8221c.m27912a().m27945b(this.f24298k, this.f23221K);
                if (m27945b != null && m27945b.containsKey(this.f23212B)) {
                    View view = m27945b.get(this.f23212B);
                    if (view instanceof MBridgeBTLayout) {
                        this.f23230e = (MBridgeBTLayout) view;
                        C7532b.m25161a().m25172a(this.f24298k + "_1", new InterfaceC7530a() { // from class: com.mbridge.msdk.video.bt.module.MBridgeBTContainer.1
                            @Override // com.mbridge.msdk.foundation.p335c.InterfaceC7530a
                            /* renamed from: a */
                            public final void mo24072a() {
                                String str2;
                                try {
                                    JSONObject jSONObject4 = new JSONObject();
                                    if (C7535b.m25216d().m25238g() != null) {
                                        jSONObject4.put("status", 1);
                                    }
                                    str2 = jSONObject4.toString();
                                } catch (Throwable th) {
                                    C7712aa.m26196b(MBridgeBTContainer.f23210a, th.getMessage(), th);
                                    str2 = "";
                                }
                                C7883g.m27078a().m27080a((WebView) MBridgeBTContainer.this.f23231f, "onFeedbackAlertStatusNotify", Base64.encodeToString(str2.getBytes(), 2));
                            }

                            @Override // com.mbridge.msdk.foundation.p335c.InterfaceC7530a
                            /* renamed from: b */
                            public final void mo24074b() {
                                String str2;
                                try {
                                    JSONObject jSONObject4 = new JSONObject();
                                    if (C7535b.m25216d().m25238g() != null) {
                                        jSONObject4.put("status", 2);
                                    }
                                    str2 = jSONObject4.toString();
                                } catch (Throwable th) {
                                    C7712aa.m26196b(MBridgeBTContainer.f23210a, th.getMessage(), th);
                                    str2 = "";
                                }
                                C7883g.m27078a().m27080a((WebView) MBridgeBTContainer.this.f23231f, "onFeedbackAlertStatusNotify", Base64.encodeToString(str2.getBytes(), 2));
                            }

                            @Override // com.mbridge.msdk.foundation.p335c.InterfaceC7530a
                            /* renamed from: a */
                            public final void mo24073a(String str2) {
                                String str3;
                                try {
                                    JSONObject jSONObject4 = new JSONObject();
                                    if (C7535b.m25216d().m25238g() != null) {
                                        jSONObject4.put("status", 2);
                                    }
                                    str3 = jSONObject4.toString();
                                } catch (Throwable th) {
                                    C7712aa.m26196b(MBridgeBTContainer.f23210a, th.getMessage(), th);
                                    str3 = "";
                                }
                                C7883g.m27078a().m27080a((WebView) MBridgeBTContainer.this.f23231f, "onFeedbackAlertStatusNotify", Base64.encodeToString(str3.getBytes(), 2));
                            }
                        });
                        this.f23230e.addView(this.f23231f, 0, new FrameLayout.LayoutParams(-1, -1));
                        C7532b.m25161a().m25180c(this.f24298k + "_2");
                        FeedBackButton m25177b = C7532b.m25161a().m25177b(this.f24298k + "_1");
                        if (C7532b.m25161a().m25179b() && m25177b != null) {
                            try {
                                layoutParams = (RelativeLayout.LayoutParams) m25177b.getLayoutParams();
                            } catch (Exception e4) {
                                e4.printStackTrace();
                            }
                            if (layoutParams == null) {
                                layoutParams = new RelativeLayout.LayoutParams(C7532b.f20156a, C7532b.f20157b);
                            }
                            layoutParams.topMargin = C7717af.m26267b(C7535b.m25216d().m25238g(), 10.0f);
                            layoutParams.leftMargin = C7717af.m26267b(C7535b.m25216d().m25238g(), 10.0f);
                            m25177b.setLayoutParams(layoutParams);
                            ViewGroup viewGroup = (ViewGroup) m25177b.getParent();
                            if (viewGroup != null) {
                                viewGroup.removeView(m25177b);
                            }
                            this.f23230e.addView(m25177b);
                        }
                        this.f23230e.setTag(this.f23212B);
                        m27945b.put(this.f23212B, this.f23230e);
                        Iterator<View> it = m27945b.values().iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            View next = it.next();
                            if (next instanceof MBridgeBTRootLayout) {
                                MBridgeBTRootLayout mBridgeBTRootLayout = (MBridgeBTRootLayout) next;
                                this.f23220J = mBridgeBTRootLayout.getInstanceId();
                                this.f23229d.addView(mBridgeBTRootLayout, new FrameLayout.LayoutParams(-1, -1));
                                break;
                            }
                        }
                        m27945b.remove(this.f23220J);
                        m27945b.put(this.f23220J, this);
                    }
                    C8221c.m27912a().m27940a(this.f24298k, this.f24304q);
                    C8221c.m27912a().m27942a(this.f23212B, this.f23221K);
                    C8221c.m27912a().m27942a(this.f23220J, this.f23221K);
                    C8221c.m27912a().m27941a(this.f24298k + "_" + this.f23221K, this.f24297j);
                    try {
                        C7630b.m25751a().execute(new RunnableC8240a(this.f23214D, getContext().getApplicationContext(), this.f24298k, this.f24299l));
                    } catch (Throwable unused2) {
                        C7712aa.m26192a(f23210a, "remove campaign failed");
                    }
                    List<CampaignEx> list2 = this.f23214D;
                    if (list2 == null || list2.size() <= 0) {
                        return;
                    }
                    m28671a(this.f24300m, this.f23214D.get(0));
                    return;
                }
                mo28039a("big template webviewLayout is null");
                return;
            }
            List<CampaignEx> list3 = this.f23214D;
            if (list3 != null && list3.size() > 0 && (campaignEx = this.f23214D.get(0)) != null && campaignEx.isDynamicView()) {
                Context context = this.f23233h;
                if (this.f23226P == null) {
                    mo28039a("ChoiceOneCallback is null");
                    return;
                }
                HashMap hashMap2 = new HashMap();
                hashMap2.put("choice_one_callback", this.f23226P);
                C8268b.m28128a();
                new C8285a(context, this.f23214D, new InterfaceC8280g() { // from class: com.mbridge.msdk.video.bt.module.MBridgeBTContainer.2
                    @Override // com.mbridge.msdk.video.dynview.p404e.InterfaceC8280g
                    /* renamed from: a */
                    public final void mo28075a(C8266a c8266a) {
                        CampaignEx campaignEx3;
                        String str2;
                        if (c8266a != null) {
                            if (MBridgeBTContainer.this.f23229d != null && c8266a.m28122a() != null) {
                                MBridgeBTContainer.this.f23229d.removeAllViews();
                                MBridgeBTContainer.this.f23229d.addView(c8266a.m28122a());
                                MBridgeBTContainer mBridgeBTContainer = MBridgeBTContainer.this;
                                mBridgeBTContainer.f23234i = (TextView) mBridgeBTContainer.findViewById(mBridgeBTContainer.findID("mbridge_choice_one_countdown_tv"));
                                MBridgeBTContainer mBridgeBTContainer2 = MBridgeBTContainer.this;
                                mBridgeBTContainer2.f23235y = (ImageView) mBridgeBTContainer2.findViewById(mBridgeBTContainer2.findID("mbridge_iv_link"));
                                if (MBridgeBTContainer.this.f23216F != null) {
                                    MBridgeBTContainer.this.f23216F.mo27545a();
                                    MBridgeBTContainer.this.f23216F.mo27546a(2, MBridgeBTContainer.this.f24299l, MBridgeBTContainer.this.f24298k);
                                }
                                if (MBridgeBTContainer.this.f23214D == null || MBridgeBTContainer.this.f23214D.size() <= 0 || (campaignEx3 = (CampaignEx) MBridgeBTContainer.this.f23214D.get(0)) == null) {
                                    return;
                                }
                                if (campaignEx3.isBidCampaign()) {
                                    MBridgeBTContainer.m28052a(MBridgeBTContainer.this, campaignEx3);
                                }
                                String onlyImpressionURL = campaignEx3.getOnlyImpressionURL();
                                C8521c m28762a = C8520b.m28756a().m28762a(C7535b.m25216d().m25239h(), MBridgeBTContainer.this.f24298k);
                                int m28839z = m28762a != null ? m28762a.m28839z() : 1;
                                if (campaignEx3.getSpareOfferFlag() == 1) {
                                    str2 = onlyImpressionURL + "&to=1&cbt=" + campaignEx3.getCbt() + "&tmorl=" + m28839z;
                                } else {
                                    str2 = onlyImpressionURL + "&to=0&cbt=" + campaignEx3.getCbt() + "&tmorl=" + m28839z;
                                }
                                C7357a.m24458a(C7535b.m25216d().m25238g(), campaignEx3, MBridgeBTContainer.this.f24298k, str2, false, true, C7358a.f19153h);
                                C7608d.f20509a.put(campaignEx3.getOnlyImpressionURL(), Long.valueOf(System.currentTimeMillis()));
                                MBridgeBTContainer.this.m28074a(campaignEx3);
                                try {
                                    HashMap hashMap3 = new HashMap();
                                    hashMap3.put("type", "choseFromTwoShow");
                                    C8391a.m28483a("2000103", campaignEx3, hashMap3);
                                    return;
                                } catch (Exception e5) {
                                    if (MBridgeConstans.DEBUG) {
                                        e5.printStackTrace();
                                        return;
                                    }
                                    return;
                                }
                            }
                            MBridgeBTContainer.this.mo28039a("nativeview is null");
                        }
                    }

                    @Override // com.mbridge.msdk.video.dynview.p404e.InterfaceC8280g
                    /* renamed from: a */
                    public final void mo28076a(EnumC8272a enumC8272a) {
                        String str2;
                        if (enumC8272a != null) {
                            str2 = "errorCode:" + enumC8272a.m28176a() + "Msg:" + enumC8272a.m28177b();
                        } else {
                            str2 = "";
                        }
                        MBridgeBTContainer.this.mo28039a("nativeview is null" + str2);
                    }
                }, hashMap2);
                return;
            }
            mo28039a("big template webview is null");
        } catch (Throwable th) {
            mo28039a("onCreate exception " + th);
        }
    }

    /* renamed from: com.mbridge.msdk.video.bt.module.MBridgeBTContainer$a */
    private static final class RunnableC8240a implements Runnable {

        /* renamed from: a */
        private List<CampaignEx> f23241a;

        /* renamed from: b */
        private Context f23242b;

        /* renamed from: c */
        private String f23243c;

        /* renamed from: d */
        private String f23244d;

        public RunnableC8240a(List<CampaignEx> list, Context context, String str, String str2) {
            this.f23241a = list;
            this.f23242b = context;
            this.f23243c = str;
            this.f23244d = str2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            List<CampaignEx> list = this.f23241a;
            if (list == null || list.size() <= 0) {
                return;
            }
            try {
                C7544f.m25294a(C7546h.m25341a(this.f23242b)).m25311a(this.f23243c, this.f23241a);
                C8512a.m28696a().m28717c(this.f23244d, this.f23241a.get(0).getAdType());
            } catch (Exception unused) {
                C7712aa.m26192a(MBridgeBTContainer.f23210a, "remove campaign failed");
            }
        }
    }

    @Override // com.mbridge.msdk.video.signal.container.AbstractJSContainer
    /* renamed from: a */
    protected final void mo28039a(String str) {
        InterfaceC8265h interfaceC8265h = this.f23217G;
        if (interfaceC8265h != null) {
            interfaceC8265h.mo27490a(str);
        }
        super.mo28039a(str);
    }

    /* renamed from: a */
    protected final void m28074a(CampaignEx campaignEx) {
        if (campaignEx != null) {
            try {
                List<String> pv_urls = campaignEx.getPv_urls();
                if (pv_urls == null || pv_urls.size() <= 0) {
                    return;
                }
                Iterator<String> it = pv_urls.iterator();
                while (it.hasNext()) {
                    C7357a.m24457a(C7535b.m25216d().m25238g(), campaignEx, this.f24298k, it.next(), false, true);
                }
            } catch (Throwable th) {
                C7712aa.m26198d(f23210a, th.getMessage());
            }
        }
    }

    @Override // com.mbridge.msdk.video.signal.container.AbstractJSContainer, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        try {
            LinkedHashMap<String, View> m27945b = C8221c.m27912a().m27945b(this.f24298k, this.f23221K);
            if (m27945b == null || m27945b.size() <= 0) {
                return;
            }
            for (View view : m27945b.values()) {
                if (view instanceof MBTempContainer) {
                    ((MBTempContainer) view).onConfigurationChanged(configuration);
                } else if (view instanceof MBridgeBTWebView) {
                    ((MBridgeBTWebView) view).onConfigurationChanged(configuration);
                } else if (view instanceof MBridgeBTLayout) {
                    ((MBridgeBTLayout) view).onConfigurationChanged(configuration);
                }
            }
        } catch (Throwable th) {
            C7712aa.m26192a(f23210a, th.getMessage());
        }
    }

    /* renamed from: c */
    private InterfaceC8257b m28056c() {
        if (this.f23219I == null) {
            this.f23219I = new InterfaceC8257b() { // from class: com.mbridge.msdk.video.bt.module.MBridgeBTContainer.3
                @Override // com.mbridge.msdk.video.p396bt.module.p398a.InterfaceC8257b
                /* renamed from: a */
                public final void mo28077a(String str) {
                    if (MBridgeBTContainer.this.f23231f != null) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("id", str);
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put(MBridgeConstans.PLACEMENT_ID, MBridgeBTContainer.this.f24299l);
                            jSONObject2.put("unitId", MBridgeBTContainer.this.f24298k);
                            jSONObject.put("data", jSONObject2);
                            C7712aa.m26192a(MBridgeBTContainer.f23210a, " BT Call H5 onAdShow " + jSONObject.toString());
                        } catch (JSONException e2) {
                            C7712aa.m26192a(MBridgeBTContainer.f23210a, e2.getMessage());
                        }
                        C7883g.m27078a().m27080a((WebView) MBridgeBTContainer.this.f23231f, "onSubPlayTemplateViewPlayStart", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                    }
                }

                @Override // com.mbridge.msdk.video.p396bt.module.p398a.InterfaceC8257b
                /* renamed from: a */
                public final void mo28081a(String str, boolean z, C8515c c8515c) {
                    if (MBridgeBTContainer.this.f23231f != null) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("id", str);
                            JSONObject jSONObject2 = new JSONObject();
                            if (c8515c != null) {
                                JSONObject jSONObject3 = new JSONObject();
                                jSONObject3.put("name", c8515c.m28727a());
                                jSONObject3.put("amount", c8515c.m28730b());
                                jSONObject2.put("reward", jSONObject3);
                            }
                            jSONObject2.put("isComplete", z);
                            jSONObject2.put("convert", z ? 1 : 2);
                            jSONObject.put("data", jSONObject2);
                            C7712aa.m26192a(MBridgeBTContainer.f23210a, " BT Call H5 onAdClose " + jSONObject.toString());
                        } catch (JSONException e2) {
                            C7712aa.m26192a(MBridgeBTContainer.f23210a, e2.getMessage());
                        }
                        C7883g.m27078a().m27080a((WebView) MBridgeBTContainer.this.f23231f, "onSubPlayTemplateViewCloseBtnClicked", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                        C7883g.m27078a().m27080a((WebView) MBridgeBTContainer.this.f23231f, "onSubPlayTemplateViewDismissed", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                    }
                }

                @Override // com.mbridge.msdk.video.p396bt.module.p398a.InterfaceC8257b
                /* renamed from: a */
                public final void mo28082a(boolean z, int i2) {
                    MBridgeBTContainer.this.f23224N = z;
                    MBridgeBTContainer.this.f23225O = i2;
                }

                @Override // com.mbridge.msdk.video.p396bt.module.p398a.InterfaceC8257b
                /* renamed from: a */
                public final void mo28079a(String str, String str2) {
                    if (MBridgeBTContainer.this.f23231f != null) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("id", str);
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put(MBridgeConstans.PLACEMENT_ID, MBridgeBTContainer.this.f24299l);
                            jSONObject2.put("unitId", MBridgeBTContainer.this.f24298k);
                            jSONObject2.put("error", str2);
                            jSONObject.put("data", jSONObject2);
                            C7712aa.m26192a(MBridgeBTContainer.f23210a, " BT Call H5 onShowFail " + jSONObject.toString());
                        } catch (JSONException e2) {
                            C7712aa.m26192a(MBridgeBTContainer.f23210a, e2.getMessage());
                        }
                        C7883g.m27078a().m27080a((WebView) MBridgeBTContainer.this.f23231f, "onSubPlayTemplateViewPlayFailed", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                    }
                }

                @Override // com.mbridge.msdk.video.p396bt.module.p398a.InterfaceC8257b
                /* renamed from: a */
                public final void mo28080a(String str, String str2, String str3) {
                    if (MBridgeBTContainer.this.f23231f != null) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("id", str);
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put(MBridgeConstans.PLACEMENT_ID, str2);
                            jSONObject2.put("unitId", str3);
                            jSONObject.put("data", jSONObject2);
                            C7712aa.m26192a(MBridgeBTContainer.f23210a, " BT Call H5 onVideoAdClicked " + jSONObject.toString());
                        } catch (JSONException e2) {
                            C7712aa.m26192a(MBridgeBTContainer.f23210a, e2.getMessage());
                        }
                        C7883g.m27078a().m27080a((WebView) MBridgeBTContainer.this.f23231f, "onSubPlayTemplateViewClicked", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                    }
                }

                @Override // com.mbridge.msdk.video.p396bt.module.p398a.InterfaceC8257b
                /* renamed from: b */
                public final void mo28083b(String str, String str2, String str3) {
                    if (MBridgeBTContainer.this.f23231f != null) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("id", str);
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("convert", true);
                            jSONObject2.put(MBridgeConstans.PLACEMENT_ID, str2);
                            jSONObject2.put("unitId", str3);
                            jSONObject.put("data", jSONObject2);
                            C7712aa.m26192a(MBridgeBTContainer.f23210a, " BT Call H5 onVideoComplete " + jSONObject.toString());
                        } catch (JSONException e2) {
                            C7712aa.m26192a(MBridgeBTContainer.f23210a, e2.getMessage());
                        }
                        C7883g.m27078a().m27080a((WebView) MBridgeBTContainer.this.f23231f, "onSubPlayTemplateViewPlayCompleted", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                    }
                }

                @Override // com.mbridge.msdk.video.p396bt.module.p398a.InterfaceC8257b
                /* renamed from: c */
                public final void mo28084c(String str, String str2, String str3) {
                    if (MBridgeBTContainer.this.f23231f != null) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("id", str);
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put(MBridgeConstans.PLACEMENT_ID, str2);
                            jSONObject2.put("unitId", str3);
                            jSONObject.put("data", jSONObject2);
                            C7712aa.m26192a(MBridgeBTContainer.f23210a, " BT Call H5 onEndcardShow " + jSONObject.toString());
                        } catch (JSONException e2) {
                            C7712aa.m26192a(MBridgeBTContainer.f23210a, e2.getMessage());
                        }
                        C7883g.m27078a().m27080a((WebView) MBridgeBTContainer.this.f23231f, "onSubPlayTemplateViewEndcardShowSuccess", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                    }
                }

                @Override // com.mbridge.msdk.video.p396bt.module.p398a.InterfaceC8257b
                /* renamed from: a */
                public final void mo28078a(String str, int i2, String str2, String str3) {
                    if (MBridgeBTContainer.this.f23217G != null) {
                        MBridgeBTContainer.this.f23217G.mo27489a(i2, str2, str3);
                    }
                }
            };
        }
        return this.f23219I;
    }

    @Override // com.mbridge.msdk.video.signal.container.AbstractJSContainer
    public void onResume() {
        CampaignEx campaignEx;
        super.onResume();
        List<CampaignEx> list = this.f23214D;
        if (list != null && list.size() > 0 && (campaignEx = this.f23214D.get(0)) != null && campaignEx.isDynamicView()) {
            C8269a m28130a = C8269a.m28130a();
            if (m28130a.f23366a != null) {
                m28130a.f23366a.mo28178a();
            }
        }
        if (C7532b.f20158c) {
            return;
        }
        try {
            LinkedHashMap<String, View> m27945b = C8221c.m27912a().m27945b(this.f24298k, this.f23221K);
            if (m27945b == null || m27945b.size() <= 0) {
                return;
            }
            for (View view : m27945b.values()) {
                if (view instanceof MBridgeBTVideoView) {
                    ((MBridgeBTVideoView) view).onResume();
                }
            }
        } catch (Throwable th) {
            C7712aa.m26192a(f23210a, th.getMessage());
        }
    }

    @Override // com.mbridge.msdk.video.signal.container.AbstractJSContainer
    public void onStop() {
        CampaignEx campaignEx;
        super.onStop();
        List<CampaignEx> list = this.f23214D;
        if (list != null && list.size() > 0 && (campaignEx = this.f23214D.get(0)) != null && campaignEx.isDynamicView()) {
            C8269a.m28130a().m28132b();
        }
        try {
            LinkedHashMap<String, View> m27945b = C8221c.m27912a().m27945b(this.f24298k, this.f23221K);
            if (m27945b == null || m27945b.size() <= 0) {
                return;
            }
            for (View view : m27945b.values()) {
                if (view instanceof MBridgeBTVideoView) {
                    ((MBridgeBTVideoView) view).onStop();
                }
            }
        } catch (Throwable th) {
            C7712aa.m26192a(f23210a, th.getMessage());
        }
    }

    public void onBackPressed() {
        try {
            LinkedHashMap<String, View> m27945b = C8221c.m27912a().m27945b(this.f24298k, this.f23221K);
            if (m27945b == null || m27945b.size() <= 0) {
                return;
            }
            for (View view : m27945b.values()) {
                if (view instanceof MBTempContainer) {
                    ((MBTempContainer) view).onBackPressed();
                } else if (view instanceof MBridgeBTWebView) {
                    ((MBridgeBTWebView) view).onBackPressed();
                } else if (view instanceof MBridgeBTLayout) {
                    ((MBridgeBTLayout) view).onBackPressed();
                }
            }
        } catch (Throwable th) {
            C7712aa.m26192a(f23210a, th.getMessage());
        }
    }

    @Override // com.mbridge.msdk.video.signal.container.AbstractJSContainer
    public void onPause() {
        CampaignEx campaignEx;
        super.onPause();
        List<CampaignEx> list = this.f23214D;
        if (list != null && list.size() > 0 && (campaignEx = this.f23214D.get(0)) != null && campaignEx.isDynamicView()) {
            C8269a m28130a = C8269a.m28130a();
            if (m28130a.f23366a != null) {
                m28130a.f23366a.mo28179b();
            }
        }
        try {
            LinkedHashMap<String, View> m27945b = C8221c.m27912a().m27945b(this.f24298k, this.f23221K);
            if (m27945b == null || m27945b.size() <= 0) {
                return;
            }
            for (View view : m27945b.values()) {
                if (view instanceof MBridgeBTVideoView) {
                    ((MBridgeBTVideoView) view).onPause();
                }
            }
        } catch (Throwable th) {
            C7712aa.m26192a(f23210a, th.getMessage());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public void onAdClose() {
        if (this.f24297j != null) {
            this.f24297j.finish();
        }
    }

    @Override // com.mbridge.msdk.video.signal.container.AbstractJSContainer
    public void onDestroy() {
        if (this.f23213C) {
            return;
        }
        this.f23213C = true;
        super.onDestroy();
        C8221c.m27912a().m27952d(this.f24298k + "_" + this.f23221K);
        try {
            WindVaneWebView windVaneWebView = this.f23231f;
            if (windVaneWebView != null) {
                ViewGroup viewGroup = (ViewGroup) windVaneWebView.getParent();
                if (viewGroup != null) {
                    viewGroup.removeAllViews();
                }
                this.f23231f.clearWebView();
                this.f23231f.release();
            }
            if (this.f23219I != null) {
                this.f23219I = null;
            }
            if (this.f23216F != null) {
                this.f23216F = null;
            }
            if (this.f23233h != null) {
                this.f23233h = null;
            }
            List<CampaignEx> list = this.f23214D;
            if (list != null && list.size() > 0) {
                for (CampaignEx campaignEx : this.f23214D) {
                    if (campaignEx != null && campaignEx.getRewardTemplateMode() != null) {
                        C8511a.m28686b(this.f24298k + "_" + campaignEx.getRequestId() + "_" + campaignEx.getRewardTemplateMode().m25412e());
                    }
                }
                C8269a.m28130a().m28132b();
            }
            C8221c.m27912a().m27956f(this.f23212B);
            C8221c.m27912a().m27958g(this.f24298k);
            C8221c.m27912a().m27945b(this.f24298k, this.f23221K).remove(this.f23212B);
            C8221c.m27912a().m27945b(this.f24298k, this.f23221K).remove(this.f23220J);
            C8221c.m27912a().m27945b(this.f24298k, this.f23221K).clear();
        } catch (Throwable th) {
            C7712aa.m26192a(f23210a, th.getMessage());
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.mbridge.msdk.video.signal.InterfaceC8409b
    public void reactDeveloper(Object obj, String str) {
        if (this.f23216F != null && !TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                int optInt = jSONObject.optInt("type");
                String optString = jSONObject.optString("unitId", getUnitId());
                String optString2 = jSONObject.optString(MBridgeConstans.PLACEMENT_ID, getPlacementId());
                JSONObject optJSONObject = jSONObject.optJSONObject("data");
                CampaignEx campaignEx = this.f23214D.get(0);
                boolean z = true;
                if (optInt == 1 && optJSONObject != null) {
                    boolean optBoolean = optJSONObject.optBoolean("expired");
                    if (campaignEx != null) {
                        if (optBoolean) {
                            campaignEx.setSpareOfferFlag(1);
                        } else {
                            campaignEx.setSpareOfferFlag(0);
                        }
                    }
                }
                setCBT(campaignEx);
                switch (optInt) {
                    case 1:
                        this.f23216F.mo27545a();
                        this.f23216F.mo27546a(2, optString2, optString);
                        m28672a(obj);
                        break;
                    case 2:
                        r9 = optJSONObject != null ? optJSONObject.optJSONObject("error") : null;
                        this.f23216F.mo27547a(r9 != null ? r9.optString(NotificationCompat.CATEGORY_MESSAGE) : "");
                        this.f23216F.mo27546a(4, optString2, optString);
                        m28672a(obj);
                        break;
                    case 3:
                        this.f23216F.mo27548a(optString2, optString);
                        this.f23216F.mo27546a(5, optString2, optString);
                        m28672a(obj);
                        break;
                    case 4:
                        try {
                            HashMap hashMap = new HashMap();
                            hashMap.put("type", "2");
                            hashMap.put("update", "1");
                            C7697m.m26065a().m26096b("2000147", this.f23222L, hashMap);
                        } catch (Throwable th) {
                            C7712aa.m26198d(f23210a, th.getMessage());
                        }
                        this.f23216F.mo27552b(optString2, optString);
                        this.f23216F.mo27546a(6, optString2, optString);
                        m28672a(obj);
                        break;
                    case 5:
                        this.f23216F.mo27551a(jSONObject.optBoolean("isAutoClick"), optString2, optString);
                        m28672a(obj);
                        break;
                    case 6:
                        if (optJSONObject != null) {
                            if (optJSONObject.optInt("convert") != 1) {
                                z = false;
                            }
                            r9 = optJSONObject.optJSONObject("reward");
                            String optString3 = optJSONObject.optString("extra");
                            if (!TextUtils.isEmpty(optString3)) {
                                this.f23223M = optString3;
                            }
                        } else {
                            z = false;
                        }
                        CampaignEx parseCampaignWithBackData = CampaignEx.parseCampaignWithBackData(optJSONObject.optJSONObject(MBInterstitialActivity.INTENT_CAMAPIGN));
                        C8515c m28723a = C8515c.m28723a(r9);
                        if (m28723a == null) {
                            m28723a = this.f24302o;
                        }
                        this.f23216F.mo27546a(7, optString2, optString);
                        try {
                            HashMap hashMap2 = new HashMap();
                            hashMap2.put("type", "2");
                            C7697m.m26065a().m26099c(parseCampaignWithBackData.getCurrentLRid(), "2000152", hashMap2);
                        } catch (Exception e2) {
                            if (MBridgeConstans.DEBUG) {
                                e2.printStackTrace();
                            }
                        }
                        if (this.f24305r && (this.f24307t == C7604a.f20491o || this.f24307t == C7604a.f20492p)) {
                            this.f23216F.mo27549a(this.f23224N, this.f23225O);
                        }
                        if (!z) {
                            m28723a.m28728a(0);
                        }
                        this.f23216F.mo27550a(z, m28723a);
                        C7712aa.m26192a(f23210a, "sendToServerRewardInfo");
                        if (!this.f24305r && z) {
                            if (parseCampaignWithBackData != null) {
                                C8392b.m28487a(parseCampaignWithBackData, m28723a, optString, this.f24301n, this.f23223M);
                            } else {
                                C8392b.m28487a(campaignEx, m28723a, optString, this.f24301n, this.f23223M);
                            }
                        }
                        try {
                            C7697m.m26065a().m26083a("2000134", parseCampaignWithBackData, new HashMap());
                        } catch (Throwable th2) {
                            C7712aa.m26192a(f23210a, th2.getMessage());
                        }
                        m28672a(obj);
                        break;
                    default:
                        m28672a(obj);
                        break;
                }
            } catch (JSONException e3) {
                m28673a(obj, e3.getMessage());
                C7712aa.m26192a(f23210a, e3.getMessage());
                return;
            }
        }
        m28673a(obj, "listener is null");
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8409b
    public void reportUrls(Object obj, String str) {
        C7712aa.m26192a(f23210a, "reportUrls:" + str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i2);
                int optInt = jSONObject.optInt("type");
                String m26251a = C7717af.m26251a(jSONObject.optString("url"), "&tun=", C7748w.m26470y() + "");
                int optInt2 = jSONObject.optInt("report");
                if (optInt2 == 0) {
                    Context m25238g = C7535b.m25216d().m25238g();
                    List<CampaignEx> list = this.f23214D;
                    C7357a.m24457a(m25238g, list != null ? list.get(0) : null, "", m26251a, false, optInt != 0);
                } else {
                    Context m25238g2 = C7535b.m25216d().m25238g();
                    List<CampaignEx> list2 = this.f23214D;
                    C7357a.m24458a(m25238g2, list2 != null ? list2.get(0) : null, "", m26251a, false, optInt != 0, optInt2);
                }
            }
            C7883g.m27078a().m27081a(obj, Base64.encodeToString("".getBytes(), 2));
        } catch (Throwable th) {
            C7712aa.m26196b(f23210a, "reportUrls", th);
        }
    }

    public void appendSubView(MBridgeBTContainer mBridgeBTContainer, MBTempContainer mBTempContainer, JSONObject jSONObject) {
        try {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            if (jSONObject != null) {
                Context m25238g = C7535b.m25216d().m25238g();
                int optInt = jSONObject.optInt(TtmlNode.LEFT, -999);
                int optInt2 = jSONObject.optInt("top", -999);
                int optInt3 = jSONObject.optInt(TtmlNode.RIGHT, -999);
                int optInt4 = jSONObject.optInt("bottom", -999);
                if (optInt != -999 && m25238g != null) {
                    layoutParams.leftMargin = C7717af.m26267b(m25238g, optInt);
                }
                if (optInt2 != -999 && m25238g != null) {
                    layoutParams.topMargin = C7717af.m26267b(m25238g, optInt2);
                }
                if (optInt3 != -999 && m25238g != null) {
                    layoutParams.rightMargin = C7717af.m26267b(m25238g, optInt3);
                }
                if (optInt4 != -999 && m25238g != null) {
                    layoutParams.bottomMargin = C7717af.m26267b(m25238g, optInt4);
                }
                int optInt5 = jSONObject.optInt("width");
                int optInt6 = jSONObject.optInt("height");
                if (optInt5 > 0) {
                    layoutParams.width = optInt5;
                }
                if (optInt6 > 0) {
                    layoutParams.height = optInt6;
                }
            }
            mBridgeBTContainer.addView(mBTempContainer, layoutParams);
            mBTempContainer.setActivity(this.f24297j);
            mBTempContainer.setMute(this.f24304q);
            mBTempContainer.setBidCampaign(this.f23236z);
            mBTempContainer.setIV(this.f24305r);
            mBTempContainer.setBigOffer(this.f23211A);
            mBTempContainer.setIVRewardEnable(this.f24307t, this.f24308u, this.f24309v);
            mBTempContainer.setShowRewardListener(this.f23218H);
            mBTempContainer.setCampaignDownLoadTask(m28057d(mBTempContainer.getCampaign()));
            mBTempContainer.setMBridgeTempCallback(m28056c());
            mBTempContainer.setWebViewFront(getJSCommon().mo28507a());
            mBTempContainer.init(this.f23233h);
            mBTempContainer.onCreate();
        } catch (Throwable th) {
            C7712aa.m26192a(f23210a, th.getMessage());
        }
    }

    /* renamed from: d */
    private C8522a m28057d(CampaignEx campaignEx) {
        List<C8522a> list = this.f23215E;
        if (list == null || campaignEx == null) {
            return null;
        }
        for (C8522a c8522a : list) {
            if (c8522a.m28906k().getId().equals(campaignEx.getId())) {
                C7712aa.m26192a(f23210a, "tempContainer task initSuccess");
                return c8522a;
            }
        }
        return null;
    }

    public void broadcast(String str, JSONObject jSONObject) {
        if (this.f23231f != null) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("code", this.f23227b);
                jSONObject2.put("id", this.f23212B);
                jSONObject2.put(C7198a.h.f17604k0, str);
                jSONObject2.put("data", jSONObject);
                C7883g.m27078a().m27080a((WebView) this.f23231f, "broadcast", Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
            } catch (Exception unused) {
                C8221c.m27912a().m27936a((WebView) this.f23231f, "broadcast", this.f23212B);
            }
        }
    }

    public int findID(String str) {
        return C7745t.m26412a(getContext(), str, "id");
    }

    public int findLayout(String str) {
        return C7745t.m26412a(getContext(), str, TtmlNode.TAG_LAYOUT);
    }

    public void setBTContainerCallback(InterfaceC8256a interfaceC8256a) {
        this.f23216F = interfaceC8256a;
    }

    public void setCampaigns(List<CampaignEx> list) {
        this.f23214D = list;
    }

    public List<CampaignEx> getCampaigns() {
        return this.f23214D;
    }

    public void setCampaignDownLoadTasks(List<C8522a> list) {
        this.f23215E = list;
    }

    public void setJSFactory(C8506b c8506b) {
        this.f24311x = c8506b;
    }

    public void setShowRewardVideoListener(InterfaceC8265h interfaceC8265h) {
        this.f23217G = interfaceC8265h;
    }

    public void setChoiceOneCallback(InterfaceC8277d interfaceC8277d) {
        this.f23226P = interfaceC8277d;
    }

    public void setCBT(CampaignEx campaignEx) {
        if (campaignEx != null) {
            if (campaignEx.getSpareOfferFlag() == 1) {
                if (this.f24300m != null) {
                    if (this.f24300m.m28839z() == 1) {
                        campaignEx.setCbt(1);
                        return;
                    } else {
                        campaignEx.setCbt(0);
                        return;
                    }
                }
                return;
            }
            campaignEx.setCbt(0);
        }
    }

    public void setNotchPadding(int i2, int i3, int i4, int i5, int i6) {
        TextView textView;
        FrameLayout.LayoutParams layoutParams;
        try {
            String m26386a = C7740o.m26386a(i2, i3, i4, i5, i6);
            C7712aa.m26198d(f23210a, m26386a);
            WindVaneWebView windVaneWebView = this.f23231f;
            if (windVaneWebView != null && (windVaneWebView.getObject() instanceof C8404j) && !TextUtils.isEmpty(m26386a)) {
                ((C8404j) this.f23231f.getObject()).mo28516b(m26386a);
                C7883g.m27078a().m27080a((WebView) this.f23231f, "oncutoutfetched", Base64.encodeToString(m26386a.getBytes(), 0));
            }
            List<CampaignEx> list = this.f23214D;
            if (list != null && list.size() > 0) {
                try {
                    if (this.f23214D.get(0).isDynamicView() && (textView = this.f23234i) != null && (layoutParams = (FrameLayout.LayoutParams) textView.getLayoutParams()) != null) {
                        if (i3 > 0) {
                            layoutParams.leftMargin = i3;
                        }
                        if (i4 > 0) {
                            layoutParams.rightMargin = i4;
                        }
                        if (i5 > 0) {
                            layoutParams.topMargin = i5;
                        }
                        if (i6 > 0) {
                            layoutParams.bottomMargin = i6;
                        }
                        this.f23234i.setLayoutParams(layoutParams);
                        if (this.f23235y != null) {
                            try {
                                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(this.f23235y.getLayoutParams());
                                layoutParams2.leftMargin = layoutParams.rightMargin;
                                layoutParams2.topMargin = layoutParams.topMargin;
                                this.f23235y.setLayoutParams(layoutParams2);
                            } catch (Exception e2) {
                                e2.printStackTrace();
                            }
                        }
                    }
                } catch (Exception e3) {
                    C7712aa.m26198d(f23210a, e3.getMessage());
                }
            }
            C8221c.m27912a().m27934a(i2, i3, i4, i5, i6);
            LinkedHashMap<String, View> m27945b = C8221c.m27912a().m27945b(this.f24298k, this.f23221K);
            if (m27945b == null || m27945b.size() <= 0) {
                return;
            }
            for (View view : m27945b.values()) {
                if (view instanceof MBridgeBTVideoView) {
                    ((MBridgeBTVideoView) view).setNotchPadding(i3, i4, i5, i6);
                }
                if (view instanceof MBTempContainer) {
                    ((MBTempContainer) view).setNotchPadding(i2, i3, i4, i5, i6);
                }
                if ((view instanceof WindVaneWebView) && !TextUtils.isEmpty(m26386a)) {
                    C7883g.m27078a().m27082a(view, "oncutoutfetched", Base64.encodeToString(m26386a.getBytes(), 0));
                }
            }
        } catch (Throwable th) {
            C7712aa.m26192a(f23210a, th.getMessage());
        }
    }

    public void setDeveloperExtraData(String str) {
        this.f23223M = str;
    }

    /* renamed from: com.mbridge.msdk.video.bt.module.MBridgeBTContainer$b */
    private class C8241b extends C8397c.a {
        private C8241b() {
        }

        @Override // com.mbridge.msdk.video.signal.p419a.C8397c.a, com.mbridge.msdk.video.signal.InterfaceC8410c.a
        /* renamed from: a */
        public final void mo28043a() {
            super.mo28043a();
        }

        @Override // com.mbridge.msdk.video.signal.p419a.C8397c.a, com.mbridge.msdk.out.BaseTrackingListener
        public final void onStartRedirection(Campaign campaign, String str) {
            super.onStartRedirection(campaign, str);
            C7716ae.m26233a(campaign, MBridgeBTContainer.this.f23229d);
        }

        @Override // com.mbridge.msdk.video.signal.p419a.C8397c.a, com.mbridge.msdk.out.BaseTrackingListener
        public final void onFinishRedirection(Campaign campaign, String str) {
            super.onFinishRedirection(campaign, str);
            C7716ae.m26235b(campaign, MBridgeBTContainer.this.f23229d);
            if (campaign == null || !(campaign instanceof CampaignEx)) {
                return;
            }
            try {
                CampaignEx campaignEx = (CampaignEx) campaign;
                String optString = new JSONObject(MBridgeBTContainer.this.getJSVideoModule().getCurrentProgress()).optString(NotificationCompat.CATEGORY_PROGRESS, "");
                if (campaignEx.getLinkType() == 3 && campaignEx.getEndcard_click_result() == 2 && optString.equals("1.0") && MBridgeBTContainer.this.f24297j != null) {
                    if (!MBridgeBTContainer.this.f23211A) {
                        MBridgeBTContainer.this.f24297j.finish();
                    } else {
                        MBridgeBTContainer.this.onAdClose();
                    }
                }
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }

        @Override // com.mbridge.msdk.video.signal.p419a.C8397c.a, com.mbridge.msdk.out.BaseTrackingListener
        public final void onRedirectionFailed(Campaign campaign, String str) {
            super.onRedirectionFailed(campaign, str);
            C7716ae.m26235b(campaign, MBridgeBTContainer.this.f23229d);
        }

        @Override // com.mbridge.msdk.video.signal.p419a.C8397c.a, com.mbridge.msdk.video.signal.InterfaceC8410c.a
        /* renamed from: a */
        public final void mo28045a(boolean z) {
            super.mo28045a(z);
            MBridgeBTContainer.this.f23218H.mo27494a(z, MBridgeBTContainer.this.f24299l, MBridgeBTContainer.this.f24298k);
        }

        @Override // com.mbridge.msdk.video.signal.p419a.C8397c.a, com.mbridge.msdk.video.signal.InterfaceC8410c.a
        /* renamed from: a */
        public final void mo28044a(int i2, String str) {
            super.mo28044a(i2, str);
        }

        @Override // com.mbridge.msdk.video.signal.p419a.C8397c.a, com.mbridge.msdk.video.signal.InterfaceC8410c.a
        /* renamed from: b */
        public final void mo28046b() {
            super.mo28046b();
        }
    }

    public void addNativeCloseButtonWhenWebViewCrash() {
        try {
            ImageView imageView = new ImageView(C7535b.m25216d().m25238g());
            int m26267b = C7717af.m26267b(C7535b.m25216d().m25238g(), 48.0f);
            int m26267b2 = C7717af.m26267b(C7535b.m25216d().m25238g(), 20.0f);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(m26267b, m26267b);
            layoutParams.setMargins(m26267b2, m26267b2, m26267b2, m26267b2);
            layoutParams.gravity = 5;
            imageView.setLayoutParams(layoutParams);
            imageView.setImageResource(C7745t.m26412a(C7535b.m25216d().m25238g(), "mbridge_reward_close", "drawable"));
            imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.video.bt.module.MBridgeBTContainer.4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MBridgeBTContainer.this.onAdClose();
                }
            });
            addView(imageView);
        } catch (Throwable th) {
            C7712aa.m26198d(f23210a, th.getMessage());
        }
    }

    /* renamed from: a */
    static /* synthetic */ void m28052a(MBridgeBTContainer mBridgeBTContainer, CampaignEx campaignEx) {
        if (campaignEx != null) {
            try {
                HashMap hashMap = new HashMap();
                List<C7590c> m25275b = C7540b.m25269a(C7535b.m25216d().m25238g()).m25275b(campaignEx.getCampaignUnitId(), campaignEx.getRequestId());
                if (m25275b == null || m25275b.size() <= 0 || m25275b.get(0) == null) {
                    return;
                }
                int m25440d = m25275b.get(0).m25440d();
                String m25435b = m25275b.get(0).m25435b();
                if (m25440d == 1) {
                    hashMap.put("encrypt_p=", "encrypt_p=" + m25435b);
                    hashMap.put("irlfa=", "irlfa=1");
                    for (Map.Entry entry : hashMap.entrySet()) {
                        campaignEx.setOnlyImpressionURL(campaignEx.getOnlyImpressionURL().replaceAll((String) entry.getKey(), (String) entry.getValue()));
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
