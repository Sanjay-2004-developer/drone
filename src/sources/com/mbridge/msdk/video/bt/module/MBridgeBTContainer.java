package com.mbridge.msdk.video.bt.module;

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
import com.ironsource.sdk.constants.a;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.db.f;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.m;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.ae;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.foundation.tools.o;
import com.mbridge.msdk.foundation.tools.t;
import com.mbridge.msdk.foundation.tools.w;
import com.mbridge.msdk.interstitial.view.MBInterstitialActivity;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.mbsignalcommon.windvane.g;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.video.bt.module.b.c;
import com.mbridge.msdk.video.bt.module.b.h;
import com.mbridge.msdk.video.dynview.e.d;
import com.mbridge.msdk.video.signal.a.c;
import com.mbridge.msdk.video.signal.a.j;
import com.mbridge.msdk.video.signal.container.AbstractJSContainer;
import com.mbridge.msdk.videocommon.a;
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
public class MBridgeBTContainer extends AbstractJSContainer implements com.mbridge.msdk.video.signal.b {

    /* renamed from: a, reason: collision with root package name */
    private static final String f15955a = "MBridgeBTContainer";
    private boolean A;
    private String B;
    private boolean C;
    private List<CampaignEx> D;
    private List<com.mbridge.msdk.videocommon.download.a> E;
    private com.mbridge.msdk.video.bt.module.a.a F;
    private h G;
    private h H;
    private com.mbridge.msdk.video.bt.module.a.b I;
    private String J;
    private String K;
    private String L;
    private String M;
    private boolean N;
    private int O;
    private d P;

    /* renamed from: b, reason: collision with root package name */
    private int f15956b;

    /* renamed from: c, reason: collision with root package name */
    private int f15957c;

    /* renamed from: d, reason: collision with root package name */
    private FrameLayout f15958d;

    /* renamed from: e, reason: collision with root package name */
    private MBridgeBTLayout f15959e;

    /* renamed from: f, reason: collision with root package name */
    private WindVaneWebView f15960f;

    /* renamed from: g, reason: collision with root package name */
    private LayoutInflater f15961g;

    /* renamed from: h, reason: collision with root package name */
    private Context f15962h;

    /* renamed from: i, reason: collision with root package name */
    private TextView f15963i;
    private ImageView y;
    private boolean z;

    @Override // com.mbridge.msdk.video.signal.d
    public void click(int i2, String str) {
    }

    @Override // com.mbridge.msdk.video.signal.d
    public void handlerH5Exception(int i2, String str) {
    }

    public MBridgeBTContainer(Context context) {
        super(context);
        this.f15956b = 0;
        this.f15957c = 1;
        this.z = false;
        this.A = true;
        this.C = false;
        init(context);
    }

    public MBridgeBTContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f15956b = 0;
        this.f15957c = 1;
        this.z = false;
        this.A = true;
        this.C = false;
        init(context);
    }

    public void init(Context context) {
        this.f15962h = context;
        this.f15961g = LayoutInflater.from(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate() {
        String str;
        WindVaneWebView windVaneWebView;
        CampaignEx campaignEx;
        try {
            int findLayout = findLayout("mbridge_bt_container");
            if (findLayout < 0) {
                a("mbridge_bt_container layout null");
                return;
            }
            FrameLayout frameLayout = (FrameLayout) this.f15961g.inflate(findLayout, this);
            this.f15958d = frameLayout;
            if (frameLayout == null) {
                a("ViewIds null");
                return;
            }
            this.K = "";
            List<CampaignEx> list = this.D;
            if (list == null || list.size() <= 0) {
                str = "";
            } else {
                CampaignEx campaignEx2 = this.D.get(0);
                str = campaignEx2.getCMPTEntryUrl();
                this.K = campaignEx2.getRequestId();
                this.L = campaignEx2.getCurrentLRid();
            }
            a.C0306a a2 = com.mbridge.msdk.videocommon.a.a(this.f16797k + "_" + this.K + "_" + str);
            RelativeLayout.LayoutParams layoutParams = null;
            Object[] objArr = 0;
            if (a2 != null) {
                this.B = a2.b();
                aa.a(f15955a, "get BT wraper.getTag = " + this.B);
                a2.a("");
                windVaneWebView = a2.a();
            } else {
                windVaneWebView = null;
            }
            this.f15960f = windVaneWebView;
            com.mbridge.msdk.videocommon.a.b(this.f16797k + "_" + this.K + "_" + str);
            if (this.f15960f != null) {
                com.mbridge.msdk.video.signal.factory.b bVar = new com.mbridge.msdk.video.signal.factory.b(this.f16796j, this, this.f15960f);
                registerJsFactory(bVar);
                this.f15960f.setApiManagerJSFactory(bVar);
                if (this.f15960f.getParent() != null) {
                    a("preload template webview is null or load error");
                    return;
                }
                if (this.f15960f.getObject() instanceof j) {
                    bVar.a((j) this.f15960f.getObject());
                    if (this.f15960f != null) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put(com.mbridge.msdk.foundation.same.a.f13631k, af.e(getContext()));
                        try {
                            try {
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("name", this.f16801o.a());
                                jSONObject2.put("amount", this.f16801o.b());
                                jSONObject2.put("id", this.f16802p);
                                jSONObject.put("userId", this.f16800n);
                                jSONObject.put("reward", jSONObject2);
                                jSONObject.put("playVideoMute", this.f16803q);
                                jSONObject.put("extra", this.M);
                            } catch (JSONException e2) {
                                aa.a(f15955a, e2.getMessage());
                            }
                        } catch (Exception e3) {
                            aa.a(f15955a, e3.getMessage());
                        }
                        this.H = new c(c(), "");
                        String jSONObject3 = jSONObject.toString();
                        try {
                            HashMap hashMap = new HashMap();
                            hashMap.put("type", "1");
                            m.a().b("2000133", this.L, hashMap);
                        } catch (Exception unused) {
                        }
                        getJSNotifyProxy().a(jSONObject3);
                        getJSCommon().b(true);
                        getJSCommon().a(new b());
                    }
                    ((com.mbridge.msdk.video.signal.a.c) getJSCommon()).f16490l.a();
                }
                this.f15960f.setBackgroundColor(0);
                LinkedHashMap<String, View> b2 = com.mbridge.msdk.video.bt.a.c.a().b(this.f16797k, this.K);
                if (b2 != null && b2.containsKey(this.B)) {
                    View view = b2.get(this.B);
                    if (view instanceof MBridgeBTLayout) {
                        this.f15959e = (MBridgeBTLayout) view;
                        com.mbridge.msdk.foundation.c.b.a().a(this.f16797k + "_1", new com.mbridge.msdk.foundation.c.a() { // from class: com.mbridge.msdk.video.bt.module.MBridgeBTContainer.1
                            @Override // com.mbridge.msdk.foundation.c.a
                            public final void a() {
                                String str2;
                                try {
                                    JSONObject jSONObject4 = new JSONObject();
                                    if (com.mbridge.msdk.foundation.controller.b.d().g() != null) {
                                        jSONObject4.put("status", 1);
                                    }
                                    str2 = jSONObject4.toString();
                                } catch (Throwable th) {
                                    aa.b(MBridgeBTContainer.f15955a, th.getMessage(), th);
                                    str2 = "";
                                }
                                g.a().a((WebView) MBridgeBTContainer.this.f15960f, "onFeedbackAlertStatusNotify", Base64.encodeToString(str2.getBytes(), 2));
                            }

                            @Override // com.mbridge.msdk.foundation.c.a
                            public final void b() {
                                String str2;
                                try {
                                    JSONObject jSONObject4 = new JSONObject();
                                    if (com.mbridge.msdk.foundation.controller.b.d().g() != null) {
                                        jSONObject4.put("status", 2);
                                    }
                                    str2 = jSONObject4.toString();
                                } catch (Throwable th) {
                                    aa.b(MBridgeBTContainer.f15955a, th.getMessage(), th);
                                    str2 = "";
                                }
                                g.a().a((WebView) MBridgeBTContainer.this.f15960f, "onFeedbackAlertStatusNotify", Base64.encodeToString(str2.getBytes(), 2));
                            }

                            @Override // com.mbridge.msdk.foundation.c.a
                            public final void a(String str2) {
                                String str3;
                                try {
                                    JSONObject jSONObject4 = new JSONObject();
                                    if (com.mbridge.msdk.foundation.controller.b.d().g() != null) {
                                        jSONObject4.put("status", 2);
                                    }
                                    str3 = jSONObject4.toString();
                                } catch (Throwable th) {
                                    aa.b(MBridgeBTContainer.f15955a, th.getMessage(), th);
                                    str3 = "";
                                }
                                g.a().a((WebView) MBridgeBTContainer.this.f15960f, "onFeedbackAlertStatusNotify", Base64.encodeToString(str3.getBytes(), 2));
                            }
                        });
                        this.f15959e.addView(this.f15960f, 0, new FrameLayout.LayoutParams(-1, -1));
                        com.mbridge.msdk.foundation.c.b.a().c(this.f16797k + "_2");
                        FeedBackButton b3 = com.mbridge.msdk.foundation.c.b.a().b(this.f16797k + "_1");
                        if (com.mbridge.msdk.foundation.c.b.a().b() && b3 != null) {
                            try {
                                layoutParams = (RelativeLayout.LayoutParams) b3.getLayoutParams();
                            } catch (Exception e4) {
                                e4.printStackTrace();
                            }
                            if (layoutParams == null) {
                                layoutParams = new RelativeLayout.LayoutParams(com.mbridge.msdk.foundation.c.b.f13338a, com.mbridge.msdk.foundation.c.b.f13339b);
                            }
                            layoutParams.topMargin = af.b(com.mbridge.msdk.foundation.controller.b.d().g(), 10.0f);
                            layoutParams.leftMargin = af.b(com.mbridge.msdk.foundation.controller.b.d().g(), 10.0f);
                            b3.setLayoutParams(layoutParams);
                            ViewGroup viewGroup = (ViewGroup) b3.getParent();
                            if (viewGroup != null) {
                                viewGroup.removeView(b3);
                            }
                            this.f15959e.addView(b3);
                        }
                        this.f15959e.setTag(this.B);
                        b2.put(this.B, this.f15959e);
                        Iterator<View> it = b2.values().iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            View next = it.next();
                            if (next instanceof MBridgeBTRootLayout) {
                                MBridgeBTRootLayout mBridgeBTRootLayout = (MBridgeBTRootLayout) next;
                                this.J = mBridgeBTRootLayout.getInstanceId();
                                this.f15958d.addView(mBridgeBTRootLayout, new FrameLayout.LayoutParams(-1, -1));
                                break;
                            }
                        }
                        b2.remove(this.J);
                        b2.put(this.J, this);
                    }
                    com.mbridge.msdk.video.bt.a.c.a().a(this.f16797k, this.f16803q);
                    com.mbridge.msdk.video.bt.a.c.a().a(this.B, this.K);
                    com.mbridge.msdk.video.bt.a.c.a().a(this.J, this.K);
                    com.mbridge.msdk.video.bt.a.c.a().a(this.f16797k + "_" + this.K, this.f16796j);
                    try {
                        com.mbridge.msdk.foundation.same.f.b.a().execute(new a(this.D, getContext().getApplicationContext(), this.f16797k, this.f16798l));
                    } catch (Throwable unused2) {
                        aa.a(f15955a, "remove campaign failed");
                    }
                    List<CampaignEx> list2 = this.D;
                    if (list2 == null || list2.size() <= 0) {
                        return;
                    }
                    a(this.f16799m, this.D.get(0));
                    return;
                }
                a("big template webviewLayout is null");
                return;
            }
            List<CampaignEx> list3 = this.D;
            if (list3 != null && list3.size() > 0 && (campaignEx = this.D.get(0)) != null && campaignEx.isDynamicView()) {
                Context context = this.f15962h;
                if (this.P == null) {
                    a("ChoiceOneCallback is null");
                    return;
                }
                HashMap hashMap2 = new HashMap();
                hashMap2.put("choice_one_callback", this.P);
                com.mbridge.msdk.video.dynview.b.a();
                new com.mbridge.msdk.video.dynview.h.a(context, this.D, new com.mbridge.msdk.video.dynview.e.g() { // from class: com.mbridge.msdk.video.bt.module.MBridgeBTContainer.2
                    @Override // com.mbridge.msdk.video.dynview.e.g
                    public final void a(com.mbridge.msdk.video.dynview.a aVar) {
                        CampaignEx campaignEx3;
                        String str2;
                        if (aVar != null) {
                            if (MBridgeBTContainer.this.f15958d != null && aVar.a() != null) {
                                MBridgeBTContainer.this.f15958d.removeAllViews();
                                MBridgeBTContainer.this.f15958d.addView(aVar.a());
                                MBridgeBTContainer mBridgeBTContainer = MBridgeBTContainer.this;
                                mBridgeBTContainer.f15963i = (TextView) mBridgeBTContainer.findViewById(mBridgeBTContainer.findID("mbridge_choice_one_countdown_tv"));
                                MBridgeBTContainer mBridgeBTContainer2 = MBridgeBTContainer.this;
                                mBridgeBTContainer2.y = (ImageView) mBridgeBTContainer2.findViewById(mBridgeBTContainer2.findID("mbridge_iv_link"));
                                if (MBridgeBTContainer.this.F != null) {
                                    MBridgeBTContainer.this.F.a();
                                    MBridgeBTContainer.this.F.a(2, MBridgeBTContainer.this.f16798l, MBridgeBTContainer.this.f16797k);
                                }
                                if (MBridgeBTContainer.this.D == null || MBridgeBTContainer.this.D.size() <= 0 || (campaignEx3 = (CampaignEx) MBridgeBTContainer.this.D.get(0)) == null) {
                                    return;
                                }
                                if (campaignEx3.isBidCampaign()) {
                                    MBridgeBTContainer.a(MBridgeBTContainer.this, campaignEx3);
                                }
                                String onlyImpressionURL = campaignEx3.getOnlyImpressionURL();
                                com.mbridge.msdk.videocommon.d.c a3 = com.mbridge.msdk.videocommon.d.b.a().a(com.mbridge.msdk.foundation.controller.b.d().h(), MBridgeBTContainer.this.f16797k);
                                int z = a3 != null ? a3.z() : 1;
                                if (campaignEx3.getSpareOfferFlag() == 1) {
                                    str2 = onlyImpressionURL + "&to=1&cbt=" + campaignEx3.getCbt() + "&tmorl=" + z;
                                } else {
                                    str2 = onlyImpressionURL + "&to=0&cbt=" + campaignEx3.getCbt() + "&tmorl=" + z;
                                }
                                com.mbridge.msdk.click.a.a(com.mbridge.msdk.foundation.controller.b.d().g(), campaignEx3, MBridgeBTContainer.this.f16797k, str2, false, true, com.mbridge.msdk.click.a.a.f12396h);
                                com.mbridge.msdk.foundation.same.a.d.f13646a.put(campaignEx3.getOnlyImpressionURL(), Long.valueOf(System.currentTimeMillis()));
                                MBridgeBTContainer.this.a(campaignEx3);
                                try {
                                    HashMap hashMap3 = new HashMap();
                                    hashMap3.put("type", "choseFromTwoShow");
                                    com.mbridge.msdk.video.module.b.a.a("2000103", campaignEx3, hashMap3);
                                    return;
                                } catch (Exception e5) {
                                    if (MBridgeConstans.DEBUG) {
                                        e5.printStackTrace();
                                        return;
                                    }
                                    return;
                                }
                            }
                            MBridgeBTContainer.this.a("nativeview is null");
                        }
                    }

                    @Override // com.mbridge.msdk.video.dynview.e.g
                    public final void a(com.mbridge.msdk.video.dynview.c.a aVar) {
                        String str2;
                        if (aVar != null) {
                            str2 = "errorCode:" + aVar.a() + "Msg:" + aVar.b();
                        } else {
                            str2 = "";
                        }
                        MBridgeBTContainer.this.a("nativeview is null" + str2);
                    }
                }, hashMap2);
                return;
            }
            a("big template webview is null");
        } catch (Throwable th) {
            a("onCreate exception " + th);
        }
    }

    private static final class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        private List<CampaignEx> f15968a;

        /* renamed from: b, reason: collision with root package name */
        private Context f15969b;

        /* renamed from: c, reason: collision with root package name */
        private String f15970c;

        /* renamed from: d, reason: collision with root package name */
        private String f15971d;

        public a(List<CampaignEx> list, Context context, String str, String str2) {
            this.f15968a = list;
            this.f15969b = context;
            this.f15970c = str;
            this.f15971d = str2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            List<CampaignEx> list = this.f15968a;
            if (list == null || list.size() <= 0) {
                return;
            }
            try {
                f.a(com.mbridge.msdk.foundation.db.h.a(this.f15969b)).a(this.f15970c, this.f15968a);
                com.mbridge.msdk.videocommon.a.a.a().c(this.f15971d, this.f15968a.get(0).getAdType());
            } catch (Exception unused) {
                aa.a(MBridgeBTContainer.f15955a, "remove campaign failed");
            }
        }
    }

    @Override // com.mbridge.msdk.video.signal.container.AbstractJSContainer
    protected final void a(String str) {
        h hVar = this.G;
        if (hVar != null) {
            hVar.a(str);
        }
        super.a(str);
    }

    protected final void a(CampaignEx campaignEx) {
        if (campaignEx != null) {
            try {
                List<String> pv_urls = campaignEx.getPv_urls();
                if (pv_urls == null || pv_urls.size() <= 0) {
                    return;
                }
                Iterator<String> it = pv_urls.iterator();
                while (it.hasNext()) {
                    com.mbridge.msdk.click.a.a(com.mbridge.msdk.foundation.controller.b.d().g(), campaignEx, this.f16797k, it.next(), false, true);
                }
            } catch (Throwable th) {
                aa.d(f15955a, th.getMessage());
            }
        }
    }

    @Override // com.mbridge.msdk.video.signal.container.AbstractJSContainer, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        try {
            LinkedHashMap<String, View> b2 = com.mbridge.msdk.video.bt.a.c.a().b(this.f16797k, this.K);
            if (b2 == null || b2.size() <= 0) {
                return;
            }
            for (View view : b2.values()) {
                if (view instanceof MBTempContainer) {
                    ((MBTempContainer) view).onConfigurationChanged(configuration);
                } else if (view instanceof MBridgeBTWebView) {
                    ((MBridgeBTWebView) view).onConfigurationChanged(configuration);
                } else if (view instanceof MBridgeBTLayout) {
                    ((MBridgeBTLayout) view).onConfigurationChanged(configuration);
                }
            }
        } catch (Throwable th) {
            aa.a(f15955a, th.getMessage());
        }
    }

    private com.mbridge.msdk.video.bt.module.a.b c() {
        if (this.I == null) {
            this.I = new com.mbridge.msdk.video.bt.module.a.b() { // from class: com.mbridge.msdk.video.bt.module.MBridgeBTContainer.3
                @Override // com.mbridge.msdk.video.bt.module.a.b
                public final void a(String str) {
                    if (MBridgeBTContainer.this.f15960f != null) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("id", str);
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put(MBridgeConstans.PLACEMENT_ID, MBridgeBTContainer.this.f16798l);
                            jSONObject2.put("unitId", MBridgeBTContainer.this.f16797k);
                            jSONObject.put("data", jSONObject2);
                            aa.a(MBridgeBTContainer.f15955a, " BT Call H5 onAdShow " + jSONObject.toString());
                        } catch (JSONException e2) {
                            aa.a(MBridgeBTContainer.f15955a, e2.getMessage());
                        }
                        g.a().a((WebView) MBridgeBTContainer.this.f15960f, "onSubPlayTemplateViewPlayStart", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                    }
                }

                @Override // com.mbridge.msdk.video.bt.module.a.b
                public final void a(String str, boolean z, com.mbridge.msdk.videocommon.b.c cVar) {
                    if (MBridgeBTContainer.this.f15960f != null) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("id", str);
                            JSONObject jSONObject2 = new JSONObject();
                            if (cVar != null) {
                                JSONObject jSONObject3 = new JSONObject();
                                jSONObject3.put("name", cVar.a());
                                jSONObject3.put("amount", cVar.b());
                                jSONObject2.put("reward", jSONObject3);
                            }
                            jSONObject2.put("isComplete", z);
                            jSONObject2.put("convert", z ? 1 : 2);
                            jSONObject.put("data", jSONObject2);
                            aa.a(MBridgeBTContainer.f15955a, " BT Call H5 onAdClose " + jSONObject.toString());
                        } catch (JSONException e2) {
                            aa.a(MBridgeBTContainer.f15955a, e2.getMessage());
                        }
                        g.a().a((WebView) MBridgeBTContainer.this.f15960f, "onSubPlayTemplateViewCloseBtnClicked", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                        g.a().a((WebView) MBridgeBTContainer.this.f15960f, "onSubPlayTemplateViewDismissed", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                    }
                }

                @Override // com.mbridge.msdk.video.bt.module.a.b
                public final void a(boolean z, int i2) {
                    MBridgeBTContainer.this.N = z;
                    MBridgeBTContainer.this.O = i2;
                }

                @Override // com.mbridge.msdk.video.bt.module.a.b
                public final void a(String str, String str2) {
                    if (MBridgeBTContainer.this.f15960f != null) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("id", str);
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put(MBridgeConstans.PLACEMENT_ID, MBridgeBTContainer.this.f16798l);
                            jSONObject2.put("unitId", MBridgeBTContainer.this.f16797k);
                            jSONObject2.put("error", str2);
                            jSONObject.put("data", jSONObject2);
                            aa.a(MBridgeBTContainer.f15955a, " BT Call H5 onShowFail " + jSONObject.toString());
                        } catch (JSONException e2) {
                            aa.a(MBridgeBTContainer.f15955a, e2.getMessage());
                        }
                        g.a().a((WebView) MBridgeBTContainer.this.f15960f, "onSubPlayTemplateViewPlayFailed", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                    }
                }

                @Override // com.mbridge.msdk.video.bt.module.a.b
                public final void a(String str, String str2, String str3) {
                    if (MBridgeBTContainer.this.f15960f != null) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("id", str);
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put(MBridgeConstans.PLACEMENT_ID, str2);
                            jSONObject2.put("unitId", str3);
                            jSONObject.put("data", jSONObject2);
                            aa.a(MBridgeBTContainer.f15955a, " BT Call H5 onVideoAdClicked " + jSONObject.toString());
                        } catch (JSONException e2) {
                            aa.a(MBridgeBTContainer.f15955a, e2.getMessage());
                        }
                        g.a().a((WebView) MBridgeBTContainer.this.f15960f, "onSubPlayTemplateViewClicked", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                    }
                }

                @Override // com.mbridge.msdk.video.bt.module.a.b
                public final void b(String str, String str2, String str3) {
                    if (MBridgeBTContainer.this.f15960f != null) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("id", str);
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("convert", true);
                            jSONObject2.put(MBridgeConstans.PLACEMENT_ID, str2);
                            jSONObject2.put("unitId", str3);
                            jSONObject.put("data", jSONObject2);
                            aa.a(MBridgeBTContainer.f15955a, " BT Call H5 onVideoComplete " + jSONObject.toString());
                        } catch (JSONException e2) {
                            aa.a(MBridgeBTContainer.f15955a, e2.getMessage());
                        }
                        g.a().a((WebView) MBridgeBTContainer.this.f15960f, "onSubPlayTemplateViewPlayCompleted", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                    }
                }

                @Override // com.mbridge.msdk.video.bt.module.a.b
                public final void c(String str, String str2, String str3) {
                    if (MBridgeBTContainer.this.f15960f != null) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("id", str);
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put(MBridgeConstans.PLACEMENT_ID, str2);
                            jSONObject2.put("unitId", str3);
                            jSONObject.put("data", jSONObject2);
                            aa.a(MBridgeBTContainer.f15955a, " BT Call H5 onEndcardShow " + jSONObject.toString());
                        } catch (JSONException e2) {
                            aa.a(MBridgeBTContainer.f15955a, e2.getMessage());
                        }
                        g.a().a((WebView) MBridgeBTContainer.this.f15960f, "onSubPlayTemplateViewEndcardShowSuccess", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                    }
                }

                @Override // com.mbridge.msdk.video.bt.module.a.b
                public final void a(String str, int i2, String str2, String str3) {
                    if (MBridgeBTContainer.this.G != null) {
                        MBridgeBTContainer.this.G.a(i2, str2, str3);
                    }
                }
            };
        }
        return this.I;
    }

    @Override // com.mbridge.msdk.video.signal.container.AbstractJSContainer
    public void onResume() {
        CampaignEx campaignEx;
        super.onResume();
        List<CampaignEx> list = this.D;
        if (list != null && list.size() > 0 && (campaignEx = this.D.get(0)) != null && campaignEx.isDynamicView()) {
            com.mbridge.msdk.video.dynview.b.a a2 = com.mbridge.msdk.video.dynview.b.a.a();
            if (a2.f16044a != null) {
                a2.f16044a.a();
            }
        }
        if (com.mbridge.msdk.foundation.c.b.f13340c) {
            return;
        }
        try {
            LinkedHashMap<String, View> b2 = com.mbridge.msdk.video.bt.a.c.a().b(this.f16797k, this.K);
            if (b2 == null || b2.size() <= 0) {
                return;
            }
            for (View view : b2.values()) {
                if (view instanceof MBridgeBTVideoView) {
                    ((MBridgeBTVideoView) view).onResume();
                }
            }
        } catch (Throwable th) {
            aa.a(f15955a, th.getMessage());
        }
    }

    @Override // com.mbridge.msdk.video.signal.container.AbstractJSContainer
    public void onStop() {
        CampaignEx campaignEx;
        super.onStop();
        List<CampaignEx> list = this.D;
        if (list != null && list.size() > 0 && (campaignEx = this.D.get(0)) != null && campaignEx.isDynamicView()) {
            com.mbridge.msdk.video.dynview.b.a.a().b();
        }
        try {
            LinkedHashMap<String, View> b2 = com.mbridge.msdk.video.bt.a.c.a().b(this.f16797k, this.K);
            if (b2 == null || b2.size() <= 0) {
                return;
            }
            for (View view : b2.values()) {
                if (view instanceof MBridgeBTVideoView) {
                    ((MBridgeBTVideoView) view).onStop();
                }
            }
        } catch (Throwable th) {
            aa.a(f15955a, th.getMessage());
        }
    }

    public void onBackPressed() {
        try {
            LinkedHashMap<String, View> b2 = com.mbridge.msdk.video.bt.a.c.a().b(this.f16797k, this.K);
            if (b2 == null || b2.size() <= 0) {
                return;
            }
            for (View view : b2.values()) {
                if (view instanceof MBTempContainer) {
                    ((MBTempContainer) view).onBackPressed();
                } else if (view instanceof MBridgeBTWebView) {
                    ((MBridgeBTWebView) view).onBackPressed();
                } else if (view instanceof MBridgeBTLayout) {
                    ((MBridgeBTLayout) view).onBackPressed();
                }
            }
        } catch (Throwable th) {
            aa.a(f15955a, th.getMessage());
        }
    }

    @Override // com.mbridge.msdk.video.signal.container.AbstractJSContainer
    public void onPause() {
        CampaignEx campaignEx;
        super.onPause();
        List<CampaignEx> list = this.D;
        if (list != null && list.size() > 0 && (campaignEx = this.D.get(0)) != null && campaignEx.isDynamicView()) {
            com.mbridge.msdk.video.dynview.b.a a2 = com.mbridge.msdk.video.dynview.b.a.a();
            if (a2.f16044a != null) {
                a2.f16044a.b();
            }
        }
        try {
            LinkedHashMap<String, View> b2 = com.mbridge.msdk.video.bt.a.c.a().b(this.f16797k, this.K);
            if (b2 == null || b2.size() <= 0) {
                return;
            }
            for (View view : b2.values()) {
                if (view instanceof MBridgeBTVideoView) {
                    ((MBridgeBTVideoView) view).onPause();
                }
            }
        } catch (Throwable th) {
            aa.a(f15955a, th.getMessage());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public void onAdClose() {
        if (this.f16796j != null) {
            this.f16796j.finish();
        }
    }

    @Override // com.mbridge.msdk.video.signal.container.AbstractJSContainer
    public void onDestroy() {
        if (this.C) {
            return;
        }
        this.C = true;
        super.onDestroy();
        com.mbridge.msdk.video.bt.a.c.a().d(this.f16797k + "_" + this.K);
        try {
            WindVaneWebView windVaneWebView = this.f15960f;
            if (windVaneWebView != null) {
                ViewGroup viewGroup = (ViewGroup) windVaneWebView.getParent();
                if (viewGroup != null) {
                    viewGroup.removeAllViews();
                }
                this.f15960f.clearWebView();
                this.f15960f.release();
            }
            if (this.I != null) {
                this.I = null;
            }
            if (this.F != null) {
                this.F = null;
            }
            if (this.f15962h != null) {
                this.f15962h = null;
            }
            List<CampaignEx> list = this.D;
            if (list != null && list.size() > 0) {
                for (CampaignEx campaignEx : this.D) {
                    if (campaignEx != null && campaignEx.getRewardTemplateMode() != null) {
                        com.mbridge.msdk.videocommon.a.b(this.f16797k + "_" + campaignEx.getRequestId() + "_" + campaignEx.getRewardTemplateMode().e());
                    }
                }
                com.mbridge.msdk.video.dynview.b.a.a().b();
            }
            com.mbridge.msdk.video.bt.a.c.a().f(this.B);
            com.mbridge.msdk.video.bt.a.c.a().g(this.f16797k);
            com.mbridge.msdk.video.bt.a.c.a().b(this.f16797k, this.K).remove(this.B);
            com.mbridge.msdk.video.bt.a.c.a().b(this.f16797k, this.K).remove(this.J);
            com.mbridge.msdk.video.bt.a.c.a().b(this.f16797k, this.K).clear();
        } catch (Throwable th) {
            aa.a(f15955a, th.getMessage());
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.mbridge.msdk.video.signal.b
    public void reactDeveloper(Object obj, String str) {
        if (this.F != null && !TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                int optInt = jSONObject.optInt("type");
                String optString = jSONObject.optString("unitId", getUnitId());
                String optString2 = jSONObject.optString(MBridgeConstans.PLACEMENT_ID, getPlacementId());
                JSONObject optJSONObject = jSONObject.optJSONObject("data");
                CampaignEx campaignEx = this.D.get(0);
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
                        this.F.a();
                        this.F.a(2, optString2, optString);
                        a(obj);
                        break;
                    case 2:
                        r9 = optJSONObject != null ? optJSONObject.optJSONObject("error") : null;
                        this.F.a(r9 != null ? r9.optString(NotificationCompat.CATEGORY_MESSAGE) : "");
                        this.F.a(4, optString2, optString);
                        a(obj);
                        break;
                    case 3:
                        this.F.a(optString2, optString);
                        this.F.a(5, optString2, optString);
                        a(obj);
                        break;
                    case 4:
                        try {
                            HashMap hashMap = new HashMap();
                            hashMap.put("type", "2");
                            hashMap.put("update", "1");
                            m.a().b("2000147", this.L, hashMap);
                        } catch (Throwable th) {
                            aa.d(f15955a, th.getMessage());
                        }
                        this.F.b(optString2, optString);
                        this.F.a(6, optString2, optString);
                        a(obj);
                        break;
                    case 5:
                        this.F.a(jSONObject.optBoolean("isAutoClick"), optString2, optString);
                        a(obj);
                        break;
                    case 6:
                        if (optJSONObject != null) {
                            if (optJSONObject.optInt("convert") != 1) {
                                z = false;
                            }
                            r9 = optJSONObject.optJSONObject("reward");
                            String optString3 = optJSONObject.optString("extra");
                            if (!TextUtils.isEmpty(optString3)) {
                                this.M = optString3;
                            }
                        } else {
                            z = false;
                        }
                        CampaignEx parseCampaignWithBackData = CampaignEx.parseCampaignWithBackData(optJSONObject.optJSONObject(MBInterstitialActivity.INTENT_CAMAPIGN));
                        com.mbridge.msdk.videocommon.b.c a2 = com.mbridge.msdk.videocommon.b.c.a(r9);
                        if (a2 == null) {
                            a2 = this.f16801o;
                        }
                        this.F.a(7, optString2, optString);
                        try {
                            HashMap hashMap2 = new HashMap();
                            hashMap2.put("type", "2");
                            m.a().c(parseCampaignWithBackData.getCurrentLRid(), "2000152", hashMap2);
                        } catch (Exception e2) {
                            if (MBridgeConstans.DEBUG) {
                                e2.printStackTrace();
                            }
                        }
                        if (this.f16804r && (this.t == com.mbridge.msdk.foundation.same.a.f13635o || this.t == com.mbridge.msdk.foundation.same.a.f13636p)) {
                            this.F.a(this.N, this.O);
                        }
                        if (!z) {
                            a2.a(0);
                        }
                        this.F.a(z, a2);
                        aa.a(f15955a, "sendToServerRewardInfo");
                        if (!this.f16804r && z) {
                            if (parseCampaignWithBackData != null) {
                                com.mbridge.msdk.video.module.b.b.a(parseCampaignWithBackData, a2, optString, this.f16800n, this.M);
                            } else {
                                com.mbridge.msdk.video.module.b.b.a(campaignEx, a2, optString, this.f16800n, this.M);
                            }
                        }
                        try {
                            m.a().a("2000134", parseCampaignWithBackData, new HashMap());
                        } catch (Throwable th2) {
                            aa.a(f15955a, th2.getMessage());
                        }
                        a(obj);
                        break;
                    default:
                        a(obj);
                        break;
                }
            } catch (JSONException e3) {
                a(obj, e3.getMessage());
                aa.a(f15955a, e3.getMessage());
                return;
            }
        }
        a(obj, "listener is null");
    }

    @Override // com.mbridge.msdk.video.signal.b
    public void reportUrls(Object obj, String str) {
        aa.a(f15955a, "reportUrls:" + str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i2);
                int optInt = jSONObject.optInt("type");
                String a2 = af.a(jSONObject.optString("url"), "&tun=", w.y() + "");
                int optInt2 = jSONObject.optInt("report");
                if (optInt2 == 0) {
                    Context g2 = com.mbridge.msdk.foundation.controller.b.d().g();
                    List<CampaignEx> list = this.D;
                    com.mbridge.msdk.click.a.a(g2, list != null ? list.get(0) : null, "", a2, false, optInt != 0);
                } else {
                    Context g3 = com.mbridge.msdk.foundation.controller.b.d().g();
                    List<CampaignEx> list2 = this.D;
                    com.mbridge.msdk.click.a.a(g3, list2 != null ? list2.get(0) : null, "", a2, false, optInt != 0, optInt2);
                }
            }
            g.a().a(obj, Base64.encodeToString("".getBytes(), 2));
        } catch (Throwable th) {
            aa.b(f15955a, "reportUrls", th);
        }
    }

    public void appendSubView(MBridgeBTContainer mBridgeBTContainer, MBTempContainer mBTempContainer, JSONObject jSONObject) {
        try {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            if (jSONObject != null) {
                Context g2 = com.mbridge.msdk.foundation.controller.b.d().g();
                int optInt = jSONObject.optInt(TtmlNode.LEFT, -999);
                int optInt2 = jSONObject.optInt("top", -999);
                int optInt3 = jSONObject.optInt(TtmlNode.RIGHT, -999);
                int optInt4 = jSONObject.optInt("bottom", -999);
                if (optInt != -999 && g2 != null) {
                    layoutParams.leftMargin = af.b(g2, optInt);
                }
                if (optInt2 != -999 && g2 != null) {
                    layoutParams.topMargin = af.b(g2, optInt2);
                }
                if (optInt3 != -999 && g2 != null) {
                    layoutParams.rightMargin = af.b(g2, optInt3);
                }
                if (optInt4 != -999 && g2 != null) {
                    layoutParams.bottomMargin = af.b(g2, optInt4);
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
            mBTempContainer.setActivity(this.f16796j);
            mBTempContainer.setMute(this.f16803q);
            mBTempContainer.setBidCampaign(this.z);
            mBTempContainer.setIV(this.f16804r);
            mBTempContainer.setBigOffer(this.A);
            mBTempContainer.setIVRewardEnable(this.t, this.u, this.v);
            mBTempContainer.setShowRewardListener(this.H);
            mBTempContainer.setCampaignDownLoadTask(d(mBTempContainer.getCampaign()));
            mBTempContainer.setMBridgeTempCallback(c());
            mBTempContainer.setWebViewFront(getJSCommon().a());
            mBTempContainer.init(this.f15962h);
            mBTempContainer.onCreate();
        } catch (Throwable th) {
            aa.a(f15955a, th.getMessage());
        }
    }

    private com.mbridge.msdk.videocommon.download.a d(CampaignEx campaignEx) {
        List<com.mbridge.msdk.videocommon.download.a> list = this.E;
        if (list == null || campaignEx == null) {
            return null;
        }
        for (com.mbridge.msdk.videocommon.download.a aVar : list) {
            if (aVar.k().getId().equals(campaignEx.getId())) {
                aa.a(f15955a, "tempContainer task initSuccess");
                return aVar;
            }
        }
        return null;
    }

    public void broadcast(String str, JSONObject jSONObject) {
        if (this.f15960f != null) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("code", this.f15956b);
                jSONObject2.put("id", this.B);
                jSONObject2.put(a.h.k0, str);
                jSONObject2.put("data", jSONObject);
                g.a().a((WebView) this.f15960f, "broadcast", Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
            } catch (Exception unused) {
                com.mbridge.msdk.video.bt.a.c.a().a((WebView) this.f15960f, "broadcast", this.B);
            }
        }
    }

    public int findID(String str) {
        return t.a(getContext(), str, "id");
    }

    public int findLayout(String str) {
        return t.a(getContext(), str, TtmlNode.TAG_LAYOUT);
    }

    public void setBTContainerCallback(com.mbridge.msdk.video.bt.module.a.a aVar) {
        this.F = aVar;
    }

    public void setCampaigns(List<CampaignEx> list) {
        this.D = list;
    }

    public List<CampaignEx> getCampaigns() {
        return this.D;
    }

    public void setCampaignDownLoadTasks(List<com.mbridge.msdk.videocommon.download.a> list) {
        this.E = list;
    }

    public void setJSFactory(com.mbridge.msdk.video.signal.factory.b bVar) {
        this.x = bVar;
    }

    public void setShowRewardVideoListener(h hVar) {
        this.G = hVar;
    }

    public void setChoiceOneCallback(d dVar) {
        this.P = dVar;
    }

    public void setCBT(CampaignEx campaignEx) {
        if (campaignEx != null) {
            if (campaignEx.getSpareOfferFlag() == 1) {
                if (this.f16799m != null) {
                    if (this.f16799m.z() == 1) {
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
            String a2 = o.a(i2, i3, i4, i5, i6);
            aa.d(f15955a, a2);
            WindVaneWebView windVaneWebView = this.f15960f;
            if (windVaneWebView != null && (windVaneWebView.getObject() instanceof j) && !TextUtils.isEmpty(a2)) {
                ((j) this.f15960f.getObject()).b(a2);
                g.a().a((WebView) this.f15960f, "oncutoutfetched", Base64.encodeToString(a2.getBytes(), 0));
            }
            List<CampaignEx> list = this.D;
            if (list != null && list.size() > 0) {
                try {
                    if (this.D.get(0).isDynamicView() && (textView = this.f15963i) != null && (layoutParams = (FrameLayout.LayoutParams) textView.getLayoutParams()) != null) {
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
                        this.f15963i.setLayoutParams(layoutParams);
                        if (this.y != null) {
                            try {
                                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(this.y.getLayoutParams());
                                layoutParams2.leftMargin = layoutParams.rightMargin;
                                layoutParams2.topMargin = layoutParams.topMargin;
                                this.y.setLayoutParams(layoutParams2);
                            } catch (Exception e2) {
                                e2.printStackTrace();
                            }
                        }
                    }
                } catch (Exception e3) {
                    aa.d(f15955a, e3.getMessage());
                }
            }
            com.mbridge.msdk.video.bt.a.c.a().a(i2, i3, i4, i5, i6);
            LinkedHashMap<String, View> b2 = com.mbridge.msdk.video.bt.a.c.a().b(this.f16797k, this.K);
            if (b2 == null || b2.size() <= 0) {
                return;
            }
            for (View view : b2.values()) {
                if (view instanceof MBridgeBTVideoView) {
                    ((MBridgeBTVideoView) view).setNotchPadding(i3, i4, i5, i6);
                }
                if (view instanceof MBTempContainer) {
                    ((MBTempContainer) view).setNotchPadding(i2, i3, i4, i5, i6);
                }
                if ((view instanceof WindVaneWebView) && !TextUtils.isEmpty(a2)) {
                    g.a().a(view, "oncutoutfetched", Base64.encodeToString(a2.getBytes(), 0));
                }
            }
        } catch (Throwable th) {
            aa.a(f15955a, th.getMessage());
        }
    }

    public void setDeveloperExtraData(String str) {
        this.M = str;
    }

    private class b extends c.a {
        private b() {
        }

        @Override // com.mbridge.msdk.video.signal.a.c.a, com.mbridge.msdk.video.signal.c.a
        public final void a() {
            super.a();
        }

        @Override // com.mbridge.msdk.video.signal.a.c.a, com.mbridge.msdk.out.BaseTrackingListener
        public final void onStartRedirection(Campaign campaign, String str) {
            super.onStartRedirection(campaign, str);
            ae.a(campaign, MBridgeBTContainer.this.f15958d);
        }

        @Override // com.mbridge.msdk.video.signal.a.c.a, com.mbridge.msdk.out.BaseTrackingListener
        public final void onFinishRedirection(Campaign campaign, String str) {
            super.onFinishRedirection(campaign, str);
            ae.b(campaign, MBridgeBTContainer.this.f15958d);
            if (campaign == null || !(campaign instanceof CampaignEx)) {
                return;
            }
            try {
                CampaignEx campaignEx = (CampaignEx) campaign;
                String optString = new JSONObject(MBridgeBTContainer.this.getJSVideoModule().getCurrentProgress()).optString(NotificationCompat.CATEGORY_PROGRESS, "");
                if (campaignEx.getLinkType() == 3 && campaignEx.getEndcard_click_result() == 2 && optString.equals("1.0") && MBridgeBTContainer.this.f16796j != null) {
                    if (!MBridgeBTContainer.this.A) {
                        MBridgeBTContainer.this.f16796j.finish();
                    } else {
                        MBridgeBTContainer.this.onAdClose();
                    }
                }
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }

        @Override // com.mbridge.msdk.video.signal.a.c.a, com.mbridge.msdk.out.BaseTrackingListener
        public final void onRedirectionFailed(Campaign campaign, String str) {
            super.onRedirectionFailed(campaign, str);
            ae.b(campaign, MBridgeBTContainer.this.f15958d);
        }

        @Override // com.mbridge.msdk.video.signal.a.c.a, com.mbridge.msdk.video.signal.c.a
        public final void a(boolean z) {
            super.a(z);
            MBridgeBTContainer.this.H.a(z, MBridgeBTContainer.this.f16798l, MBridgeBTContainer.this.f16797k);
        }

        @Override // com.mbridge.msdk.video.signal.a.c.a, com.mbridge.msdk.video.signal.c.a
        public final void a(int i2, String str) {
            super.a(i2, str);
        }

        @Override // com.mbridge.msdk.video.signal.a.c.a, com.mbridge.msdk.video.signal.c.a
        public final void b() {
            super.b();
        }
    }

    public void addNativeCloseButtonWhenWebViewCrash() {
        try {
            ImageView imageView = new ImageView(com.mbridge.msdk.foundation.controller.b.d().g());
            int b2 = af.b(com.mbridge.msdk.foundation.controller.b.d().g(), 48.0f);
            int b3 = af.b(com.mbridge.msdk.foundation.controller.b.d().g(), 20.0f);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(b2, b2);
            layoutParams.setMargins(b3, b3, b3, b3);
            layoutParams.gravity = 5;
            imageView.setLayoutParams(layoutParams);
            imageView.setImageResource(t.a(com.mbridge.msdk.foundation.controller.b.d().g(), "mbridge_reward_close", "drawable"));
            imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.video.bt.module.MBridgeBTContainer.4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MBridgeBTContainer.this.onAdClose();
                }
            });
            addView(imageView);
        } catch (Throwable th) {
            aa.d(f15955a, th.getMessage());
        }
    }

    static /* synthetic */ void a(MBridgeBTContainer mBridgeBTContainer, CampaignEx campaignEx) {
        if (campaignEx != null) {
            try {
                HashMap hashMap = new HashMap();
                List<com.mbridge.msdk.foundation.entity.c> b2 = com.mbridge.msdk.foundation.db.b.a(com.mbridge.msdk.foundation.controller.b.d().g()).b(campaignEx.getCampaignUnitId(), campaignEx.getRequestId());
                if (b2 == null || b2.size() <= 0 || b2.get(0) == null) {
                    return;
                }
                int d2 = b2.get(0).d();
                String b3 = b2.get(0).b();
                if (d2 == 1) {
                    hashMap.put("encrypt_p=", "encrypt_p=" + b3);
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
