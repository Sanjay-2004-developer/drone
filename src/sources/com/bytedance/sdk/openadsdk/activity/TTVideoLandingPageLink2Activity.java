package com.bytedance.sdk.openadsdk.activity;

import android.R;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.work.WorkRequest;
import com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c;
import com.bytedance.sdk.component.utils.C2535s;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.common.C2759g;
import com.bytedance.sdk.openadsdk.common.LandingPageBrowserDownloadButton;
import com.bytedance.sdk.openadsdk.common.LandingPageBrowserNewBottomBar;
import com.bytedance.sdk.openadsdk.common.LandingPageLoadingLayout;
import com.bytedance.sdk.openadsdk.common.PangleViewStub;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeDialog;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.core.C2926l;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGRelativeLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.C3029c;
import com.bytedance.sdk.openadsdk.core.widget.CornerIV;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.ShadowImageView;
import com.bytedance.sdk.openadsdk.core.widget.ShadowTextView;
import com.bytedance.sdk.openadsdk.core.widget.TTRoundRectImageView;
import com.bytedance.sdk.openadsdk.core.widget.p256a.C3040d;
import com.bytedance.sdk.openadsdk.core.widget.p256a.C3041e;
import com.bytedance.sdk.openadsdk.p221b.C2703c;
import com.bytedance.sdk.openadsdk.p260g.InterfaceC3072d;
import com.bytedance.sdk.openadsdk.p268k.C3105c;
import com.bytedance.sdk.openadsdk.utils.C3165ad;
import com.bytedance.sdk.openadsdk.utils.C3174i;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class TTVideoLandingPageLink2Activity extends TTVideoLandingPageActivity implements InterfaceC3072d {

    /* renamed from: P */
    TTAdDislikeDialog f9171P;

    /* renamed from: Q */
    TTAdDislikeToast f9172Q;

    /* renamed from: T */
    private LandingPageLoadingLayout f9175T;

    /* renamed from: U */
    private View f9176U;

    /* renamed from: V */
    private View f9177V;

    /* renamed from: W */
    private boolean f9178W;

    /* renamed from: X */
    private TextView f9179X;

    /* renamed from: Y */
    private TextView f9180Y;

    /* renamed from: Z */
    private long f9181Z;

    /* renamed from: ab */
    private boolean f9183ab;

    /* renamed from: ac */
    private C2759g f9184ac;

    /* renamed from: ad */
    private LinearLayout f9185ad;

    /* renamed from: aa */
    private boolean f9182aa = false;

    /* renamed from: R */
    final AtomicBoolean f9173R = new AtomicBoolean(false);

    /* renamed from: S */
    final AtomicBoolean f9174S = new AtomicBoolean(false);

    @Override // com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!C2926l.m15963e() || this.f9142o == null || this.f9128a == null) {
            finish();
            return;
        }
        this.f9183ab = C2985o.m16727d().mo16919v();
        this.f9128a.setWebViewClient(new C3041e(this.f9132e, this.f9136i, this.f9134g, this.f9115K, true) { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.1
            @Override // com.bytedance.sdk.openadsdk.core.widget.p256a.C3041e, android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
                try {
                    if (TTVideoLandingPageLink2Activity.this.f9176U != null && !TTVideoLandingPageLink2Activity.this.f9178W) {
                        TTVideoLandingPageLink2Activity.this.f9176U.setVisibility(8);
                    }
                    if (TTVideoLandingPageLink2Activity.this.f9185ad != null) {
                        TTVideoLandingPageLink2Activity.this.f9185ad.setVisibility(0);
                    }
                    TTVideoLandingPageLink2Activity.this.f9182aa = true;
                    TTVideoLandingPageLink2Activity.this.m13952n();
                    C2703c.m14217a(TTVideoLandingPageLink2Activity.this.f9142o, TTVideoLandingPageLink2Activity.this.f9108D, System.currentTimeMillis() - TTVideoLandingPageLink2Activity.this.f9181Z, true);
                } catch (Throwable unused) {
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.p256a.C3041e, android.webkit.WebViewClient
            public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                super.onPageStarted(webView, str, bitmap);
                TTVideoLandingPageLink2Activity.this.f9181Z = System.currentTimeMillis();
            }
        });
        this.f9128a.setWebChromeClient(new C3040d(this.f9136i, this.f9115K) { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.6
            @Override // com.bytedance.sdk.openadsdk.core.widget.p256a.C3040d, android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i2) {
                super.onProgressChanged(webView, i2);
                if (TTVideoLandingPageLink2Activity.this.f9183ab && TTVideoLandingPageLink2Activity.this.f9184ac != null && i2 == 100) {
                    TTVideoLandingPageLink2Activity.this.f9184ac.m14542a(webView);
                }
                if (TTVideoLandingPageLink2Activity.this.f9175T != null) {
                    TTVideoLandingPageLink2Activity.this.f9175T.m14467a(i2);
                }
            }
        });
        TextView textView = (TextView) findViewById(C3174i.f13184bt);
        if (textView != null && this.f9142o.mo16380i() != null) {
            textView.setText(this.f9142o.mo16380i().m16202c());
        }
        C2926l.m15961c().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.7
            @Override // java.lang.Runnable
            public void run() {
                try {
                    TTVideoLandingPageLink2Activity.this.f9178W = true;
                    if (TTVideoLandingPageLink2Activity.this.f9175T != null) {
                        TTVideoLandingPageLink2Activity.this.f9175T.m14470b();
                    }
                    TTVideoLandingPageLink2Activity.this.f9177V.setVisibility(0);
                    if (TTVideoLandingPageLink2Activity.this.f9182aa) {
                        return;
                    }
                    C2703c.m14217a(TTVideoLandingPageLink2Activity.this.f9142o, TTVideoLandingPageLink2Activity.this.f9108D, System.currentTimeMillis() - TTVideoLandingPageLink2Activity.this.f9181Z, false);
                } catch (Exception unused) {
                }
            }
        }, (this.f9142o == null || this.f9142o.mo16380i() == null) ? WorkRequest.MIN_BACKOFF_MILLIS : this.f9142o.mo16380i().m16197a() * 1000);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity
    /* renamed from: a */
    protected View mo13920a() {
        PAGLinearLayout pAGLinearLayout = new PAGLinearLayout(this);
        pAGLinearLayout.setOrientation(1);
        pAGLinearLayout.setBackgroundColor(-1);
        PAGFrameLayout pAGFrameLayout = new PAGFrameLayout(this);
        pAGLinearLayout.addView(pAGFrameLayout, new LinearLayout.LayoutParams(-1, C3165ad.m18372b(this, 220.0f)));
        PAGFrameLayout pAGFrameLayout2 = new PAGFrameLayout(this);
        pAGFrameLayout2.setId(C3174i.f13092H);
        pAGFrameLayout.addView(pAGFrameLayout2, new FrameLayout.LayoutParams(-1, -1));
        PAGLinearLayout pAGLinearLayout2 = new PAGLinearLayout(this);
        pAGLinearLayout2.setOrientation(0);
        pAGLinearLayout2.setPadding(0, C3165ad.m18372b(this, 20.0f), 0, 0);
        pAGFrameLayout.addView(pAGLinearLayout2, new FrameLayout.LayoutParams(-1, -2));
        View view = new View(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, 0);
        layoutParams.weight = 1.0f;
        pAGLinearLayout2.addView(view, layoutParams);
        ShadowTextView shadowTextView = new ShadowTextView(this);
        shadowTextView.setId(520093713);
        shadowTextView.setGravity(17);
        shadowTextView.setText(C2535s.m13526b(this, "tt_reward_feedback"));
        shadowTextView.setTextColor(-1);
        shadowTextView.setTextSize(2, 14.0f);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, C3165ad.m18372b(this, 28.0f));
        int m18372b = C3165ad.m18372b(this, 16.0f);
        layoutParams2.rightMargin = m18372b;
        layoutParams2.leftMargin = m18372b;
        pAGLinearLayout2.addView(shadowTextView, layoutParams2);
        ShadowImageView shadowImageView = new ShadowImageView(this);
        shadowImageView.setId(C3174i.f13093I);
        shadowImageView.setPadding(C3165ad.m18372b(this, 7.0f), C3165ad.m18372b(this, 7.0f), C3165ad.m18372b(this, 7.0f), C3165ad.m18372b(this, 7.0f));
        shadowImageView.setImageResource(C2535s.m13529d(this, "tt_video_close_drawable"));
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(C3165ad.m18372b(this, 28.0f), C3165ad.m18372b(this, 28.0f));
        layoutParams3.rightMargin = C3165ad.m18372b(this, 12.0f);
        pAGLinearLayout2.addView(shadowImageView, layoutParams3);
        PAGRelativeLayout pAGRelativeLayout = new PAGRelativeLayout(this);
        pAGRelativeLayout.setVisibility(8);
        pAGRelativeLayout.setId(C3174i.f13094J);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams4.topMargin = C3165ad.m18372b(this, 10.0f);
        pAGLinearLayout.addView(pAGRelativeLayout, layoutParams4);
        CornerIV cornerIV = new CornerIV(this);
        cornerIV.setId(C3174i.f13095K);
        cornerIV.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        cornerIV.setVisibility(8);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(C3165ad.m18372b(this, 44.0f), C3165ad.m18372b(this, 44.0f));
        layoutParams5.addRule(9);
        layoutParams5.leftMargin = C3165ad.m18372b(this, 5.0f);
        pAGRelativeLayout.addView(cornerIV, layoutParams5);
        PAGTextView pAGTextView = new PAGTextView(this);
        pAGTextView.setId(C3174i.f13096L);
        pAGTextView.setBackgroundResource(C2535s.m13529d(this, "tt_circle_solid_mian"));
        pAGTextView.setGravity(17);
        pAGTextView.setTextColor(-1);
        pAGTextView.setTextSize(2, 19.0f);
        pAGTextView.setTypeface(Typeface.DEFAULT_BOLD);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(C3165ad.m18372b(this, 44.0f), C3165ad.m18372b(this, 44.0f));
        layoutParams6.addRule(9);
        layoutParams6.leftMargin = C3165ad.m18372b(this, 5.0f);
        pAGRelativeLayout.addView(pAGTextView, layoutParams6);
        PAGTextView pAGTextView2 = new PAGTextView(this);
        pAGTextView2.setId(C3174i.f13097M);
        pAGTextView2.setMaxLines(1);
        pAGTextView2.setEllipsize(TextUtils.TruncateAt.END);
        pAGTextView2.setTextColor(Color.parseColor("#e5000000"));
        pAGTextView2.setTextSize(2, 12.0f);
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams7.addRule(15);
        layoutParams7.leftMargin = C3165ad.m18372b(this, 5.0f);
        layoutParams7.rightMargin = C3165ad.m18372b(this, 80.0f);
        layoutParams7.addRule(1, C3174i.f13096L);
        pAGRelativeLayout.addView(pAGTextView2, layoutParams7);
        PAGTextView pAGTextView3 = new PAGTextView(this);
        pAGTextView3.setId(C3174i.f13098N);
        pAGTextView3.setClickable(true);
        pAGTextView3.setMaxLines(1);
        pAGTextView3.setEllipsize(TextUtils.TruncateAt.END);
        pAGTextView3.setFocusable(true);
        pAGTextView3.setGravity(17);
        pAGTextView3.setText(C2535s.m13526b(this, "tt_video_mobile_go_detail"));
        pAGTextView3.setTextColor(-1);
        pAGTextView3.setTextSize(2, 14.0f);
        pAGTextView3.setPadding(C3165ad.m18372b(this, 2.0f), C3165ad.m18372b(this, 2.0f), C3165ad.m18372b(this, 2.0f), C3165ad.m18372b(this, 2.0f));
        pAGTextView3.setBackgroundResource(C2535s.m13529d(this, "tt_ad_cover_btn_begin_bg"));
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(C3165ad.m18372b(this, 90.0f), C3165ad.m18372b(this, 36.0f));
        layoutParams8.addRule(11);
        layoutParams8.addRule(15);
        layoutParams8.rightMargin = C3165ad.m18372b(this, 5.0f);
        pAGRelativeLayout.addView(pAGTextView3, layoutParams8);
        PAGFrameLayout pAGFrameLayout3 = new PAGFrameLayout(this);
        pAGLinearLayout.addView(pAGFrameLayout3, new LinearLayout.LayoutParams(-1, -1));
        SSWebView sSWebView = new SSWebView(this);
        sSWebView.setId(C3174i.f13099O);
        FrameLayout.LayoutParams layoutParams9 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams9.topMargin = C3165ad.m18372b(this, 2.0f);
        pAGFrameLayout3.addView(sSWebView, layoutParams9);
        PAGRelativeLayout pAGRelativeLayout2 = new PAGRelativeLayout(this);
        pAGRelativeLayout2.setId(C3174i.f13100P);
        pAGRelativeLayout2.setBackgroundColor(Color.parseColor("#F8F8F8"));
        pAGFrameLayout3.addView(pAGRelativeLayout2, new FrameLayout.LayoutParams(-1, -1));
        LandingPageLoadingLayout landingPageLoadingLayout = new LandingPageLoadingLayout(this);
        landingPageLoadingLayout.setId(C3174i.f13101Q);
        pAGRelativeLayout2.addView(landingPageLoadingLayout, new RelativeLayout.LayoutParams(-1, -1));
        PAGLinearLayout pAGLinearLayout3 = new PAGLinearLayout(this);
        pAGLinearLayout3.setId(C3174i.f13091G);
        pAGLinearLayout3.setOrientation(1);
        pAGLinearLayout3.setVisibility(8);
        RelativeLayout.LayoutParams layoutParams10 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams10.addRule(13);
        pAGRelativeLayout2.addView(pAGLinearLayout3, layoutParams10);
        TTRoundRectImageView tTRoundRectImageView = new TTRoundRectImageView(this);
        tTRoundRectImageView.setId(C3174i.f13102R);
        LinearLayout.LayoutParams layoutParams11 = new LinearLayout.LayoutParams(C3165ad.m18372b(this, 80.0f), C3165ad.m18372b(this, 80.0f));
        layoutParams11.gravity = 17;
        pAGLinearLayout3.addView(tTRoundRectImageView, layoutParams11);
        PAGTextView pAGTextView4 = new PAGTextView(this);
        pAGTextView4.setId(C3174i.f13103S);
        pAGTextView4.setTextColor(Color.parseColor("#161823"));
        pAGTextView4.setTextSize(0, C3165ad.m18372b(this, 24.0f));
        LinearLayout.LayoutParams layoutParams12 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams12.gravity = 17;
        layoutParams12.topMargin = C3165ad.m18372b(this, 12.0f);
        pAGLinearLayout3.addView(pAGTextView4, layoutParams12);
        PAGTextView pAGTextView5 = new PAGTextView(this);
        pAGTextView5.setId(C3174i.f13104T);
        pAGTextView5.setTextColor(Color.parseColor("#80161823"));
        pAGTextView5.setTextSize(0, C3165ad.m18372b(this, 16.0f));
        pAGTextView5.setTextAlignment(4);
        LinearLayout.LayoutParams layoutParams13 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams13.gravity = 17;
        int m18372b2 = C3165ad.m18372b(this, 60.0f);
        layoutParams13.rightMargin = m18372b2;
        layoutParams13.leftMargin = m18372b2;
        layoutParams13.topMargin = C3165ad.m18372b(this, 8.0f);
        pAGLinearLayout3.addView(pAGTextView5, layoutParams13);
        PAGTextView pAGTextView6 = new PAGTextView(this);
        pAGTextView6.setId(C3174i.f13105U);
        pAGTextView6.setGravity(17);
        pAGTextView6.setTextColor(-1);
        pAGTextView6.setText(C2535s.m13526b(this, "tt_video_mobile_go_detail"));
        pAGTextView6.setBackgroundResource(C2535s.m13529d(this, "tt_reward_video_download_btn_bg"));
        LinearLayout.LayoutParams layoutParams14 = new LinearLayout.LayoutParams(C3165ad.m18372b(this, 255.0f), C3165ad.m18372b(this, 44.0f));
        layoutParams14.gravity = 17;
        layoutParams14.topMargin = C3165ad.m18372b(this, 32.0f);
        pAGLinearLayout3.addView(pAGTextView6, layoutParams14);
        PAGLogoView pAGLogoView = new PAGLogoView(this);
        pAGLogoView.setId(C3174i.f13106V);
        RelativeLayout.LayoutParams layoutParams15 = new RelativeLayout.LayoutParams(-2, C3165ad.m18372b(this, 14.0f));
        layoutParams15.addRule(12);
        layoutParams15.leftMargin = C3165ad.m18372b(this, 16.0f);
        layoutParams15.bottomMargin = C3165ad.m18372b(this, 20.0f);
        pAGRelativeLayout2.addView(pAGLogoView, layoutParams15);
        PangleViewStub pangleViewStub = new PangleViewStub(this, new PangleViewStub.InterfaceC2743a() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.8
            @Override // com.bytedance.sdk.openadsdk.common.PangleViewStub.InterfaceC2743a
            /* renamed from: a */
            public View mo13829a(Context context) {
                return new LandingPageBrowserDownloadButton(context);
            }
        });
        pangleViewStub.setId(C3174i.f13107W);
        FrameLayout.LayoutParams layoutParams16 = new FrameLayout.LayoutParams(-1, C3165ad.m18372b(this, 48.0f));
        layoutParams16.gravity = 81;
        pAGFrameLayout3.addView(pangleViewStub, layoutParams16);
        PangleViewStub pangleViewStub2 = new PangleViewStub(this, new PangleViewStub.InterfaceC2743a() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.9
            @Override // com.bytedance.sdk.openadsdk.common.PangleViewStub.InterfaceC2743a
            /* renamed from: a */
            public View mo13829a(Context context) {
                return new LandingPageBrowserNewBottomBar(context);
            }
        });
        pangleViewStub2.setId(C3174i.f13108X);
        FrameLayout.LayoutParams layoutParams17 = new FrameLayout.LayoutParams(-1, C3165ad.m18372b(this, 44.0f));
        layoutParams17.gravity = 80;
        pAGFrameLayout3.addView(pangleViewStub2, layoutParams17);
        return pAGLinearLayout;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity
    /* renamed from: c */
    protected void mo13922c() {
        super.mo13922c();
        TextView textView = (TextView) findViewById(520093713);
        if (textView != null) {
            textView.setText(C2535s.m13523a(C2985o.m16723a(), "tt_reward_feedback"));
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.10
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TTVideoLandingPageLink2Activity.this.m13956l();
                }
            });
        }
        this.f9179X = (TextView) findViewById(520093714);
        this.f9175T = (LandingPageLoadingLayout) findViewById(C3174i.f13101Q);
        this.f9176U = findViewById(C3174i.f13100P);
        this.f9177V = findViewById(C3174i.f13091G);
        TextView textView2 = (TextView) findViewById(C3174i.f13103S);
        TextView textView3 = (TextView) findViewById(C3174i.f13104T);
        TTRoundRectImageView tTRoundRectImageView = (TTRoundRectImageView) findViewById(C3174i.f13102R);
        this.f9180Y = (TextView) findViewById(C3174i.f13105U);
        if (this.f9142o.mo16239N() != null && !TextUtils.isEmpty(this.f9142o.mo16239N().m16133a())) {
            C3105c.m17819a().m17822a(this.f9142o.mo16239N(), tTRoundRectImageView, this.f9142o);
        }
        textView2.setText(this.f9142o.mo16237L());
        textView3.setText(this.f9142o.mo16248W());
        findViewById(C3174i.f13106V).setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.11
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                TTWebsiteActivity.m13959a(TTVideoLandingPageLink2Activity.this.f9132e, TTVideoLandingPageLink2Activity.this.f9142o, TTVideoLandingPageLink2Activity.this.f9108D);
            }
        });
        boolean mo16919v = C2985o.m16727d().mo16919v();
        this.f9183ab = mo16919v;
        if (mo16919v) {
            ((PangleViewStub) findViewById(C3174i.f13108X)).setVisibility(0);
            LinearLayout linearLayout = (LinearLayout) findViewById(C3174i.f13145ah);
            this.f9185ad = linearLayout;
            linearLayout.setVisibility(8);
            this.f9184ac = new C2759g(this, this.f9185ad, this.f9128a, this.f9142o, "landingpage_split_screen");
            if (this.f9128a.getWebView() != null) {
                this.f9128a.getWebView().setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.12

                    /* renamed from: a */
                    float f9189a = 0.0f;

                    @Override // android.view.View.OnTouchListener
                    public boolean onTouch(View view, MotionEvent motionEvent) {
                        if (motionEvent.getAction() == 0) {
                            this.f9189a = motionEvent.getY();
                        }
                        if (TTVideoLandingPageLink2Activity.this.f9115K != null) {
                            TTVideoLandingPageLink2Activity.this.f9115K.m14398a(motionEvent.getActionMasked());
                        }
                        if (motionEvent.getAction() == 2) {
                            float y = motionEvent.getY();
                            float f2 = this.f9189a;
                            if (y - f2 > 8.0f) {
                                if (TTVideoLandingPageLink2Activity.this.f9184ac != null) {
                                    TTVideoLandingPageLink2Activity.this.f9184ac.m14541a();
                                }
                                return false;
                            }
                            if (y - f2 < -8.0f && TTVideoLandingPageLink2Activity.this.f9184ac != null) {
                                TTVideoLandingPageLink2Activity.this.f9184ac.m14543b();
                            }
                        }
                        return false;
                    }
                });
            }
        } else if (this.f9128a.getWebView() != null) {
            this.f9128a.getWebView().setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.13
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    if (TTVideoLandingPageLink2Activity.this.f9115K == null) {
                        return false;
                    }
                    TTVideoLandingPageLink2Activity.this.f9115K.m14398a(motionEvent.getActionMasked());
                    return false;
                }
            });
        }
        LandingPageLoadingLayout landingPageLoadingLayout = this.f9175T;
        if (landingPageLoadingLayout != null) {
            landingPageLoadingLayout.m14468a(this.f9142o, this.f9108D);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m */
    public void m13950m() {
        C2703c.m14224a(this.f9142o, "landingpage_split_screen", "click_video", (JSONObject) null);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        LandingPageLoadingLayout landingPageLoadingLayout = this.f9175T;
        if (landingPageLoadingLayout != null) {
            landingPageLoadingLayout.m14466a();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity
    /* renamed from: d */
    protected void mo13923d() {
        if (mo13924e()) {
            super.mo13923d();
            if (this.f9140m != null) {
                if (this.f9140m.getNativeVideoController() != null) {
                    this.f9140m.getNativeVideoController().mo10641a(false);
                    ((C3029c) this.f9140m.getNativeVideoController()).m17350g(false);
                    this.f9138k.setClickable(true);
                    this.f9138k.setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.2
                        @Override // android.view.View.OnTouchListener
                        public boolean onTouch(View view, MotionEvent motionEvent) {
                            if (motionEvent.getAction() != 0) {
                                return false;
                            }
                            TTVideoLandingPageLink2Activity.this.m13950m();
                            return false;
                        }
                    });
                }
                this.f9140m.getNativeVideoController().mo10637a(new InterfaceC1930c.a() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.3
                    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c.a
                    /* renamed from: a */
                    public void mo10667a() {
                    }

                    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c.a
                    /* renamed from: a */
                    public void mo10668a(long j2, int i2) {
                    }

                    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c.a
                    /* renamed from: b */
                    public void mo10670b(long j2, int i2) {
                    }

                    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c.a
                    /* renamed from: a */
                    public void mo10669a(long j2, long j3) {
                        if (TTVideoLandingPageLink2Activity.this.f9179X != null) {
                            int max = (int) Math.max(0L, (j3 - j2) / 1000);
                            TTVideoLandingPageLink2Activity.this.f9179X.setText(String.valueOf(max));
                            if (max <= 0) {
                                TTVideoLandingPageLink2Activity.this.f9179X.setVisibility(8);
                            }
                        }
                    }
                });
                return;
            }
            return;
        }
        try {
            ImageView imageView = new ImageView(this);
            imageView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            C3105c.m17819a().m17822a(this.f9142o.mo16242Q().get(0), imageView, this.f9142o);
            this.f9138k.setVisibility(0);
            this.f9138k.removeAllViews();
            this.f9138k.addView(imageView);
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    C2703c.m14235b(TTVideoLandingPageLink2Activity.this.f9142o, "landingpage_split_screen");
                }
            });
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity
    /* renamed from: e */
    protected boolean mo13924e() {
        return this.f9139l == 5 || this.f9139l == 15 || this.f9139l == 50;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity
    /* renamed from: i */
    public void mo13928i() {
        super.mo13928i();
        if (this.f9142o != null) {
            this.f9142o.mo16368e(true);
        }
        TextView textView = this.f9180Y;
        if (textView != null) {
            textView.setText(m13921b());
            this.f9180Y.setClickable(true);
            this.f9180Y.setOnClickListener(this.f9119O);
            this.f9180Y.setOnTouchListener(this.f9119O);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public void m13952n() {
        LandingPageLoadingLayout landingPageLoadingLayout = this.f9175T;
        if (landingPageLoadingLayout != null) {
            landingPageLoadingLayout.m14470b();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity, android.app.Activity
    protected void onDestroy() {
        m13952n();
        if (!this.f9178W && this.f9115K != null && this.f9128a != null && this.f9175T.getVisibility() == 8) {
            this.f9115K.m14405a(this.f9128a);
        }
        super.onDestroy();
    }

    /* renamed from: o */
    private void m13953o() {
        TTAdDislikeToast tTAdDislikeToast = this.f9172Q;
        if (tTAdDislikeToast == null) {
            return;
        }
        tTAdDislikeToast.m14495a(TTAdDislikeToast.getDislikeTip());
    }

    /* renamed from: l */
    protected void m13956l() {
        if (isFinishing()) {
            return;
        }
        if (this.f9174S.get()) {
            m13953o();
            return;
        }
        if (this.f9171P == null) {
            m13954p();
        }
        this.f9171P.m14484a();
    }

    /* renamed from: p */
    private void m13954p() {
        try {
            if (this.f9171P == null) {
                TTAdDislikeDialog tTAdDislikeDialog = new TTAdDislikeDialog(this.f9132e, this.f9142o);
                this.f9171P = tTAdDislikeDialog;
                tTAdDislikeDialog.setCallback(new TTAdDislikeDialog.InterfaceC2750a() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.5
                    @Override // com.bytedance.sdk.openadsdk.common.TTAdDislikeDialog.InterfaceC2750a
                    /* renamed from: c */
                    public void mo13744c(View view) {
                    }

                    @Override // com.bytedance.sdk.openadsdk.common.TTAdDislikeDialog.InterfaceC2750a
                    /* renamed from: a */
                    public void mo13742a(View view) {
                        TTVideoLandingPageLink2Activity.this.f9173R.set(true);
                    }

                    @Override // com.bytedance.sdk.openadsdk.common.TTAdDislikeDialog.InterfaceC2750a
                    /* renamed from: b */
                    public void mo13743b(View view) {
                        TTVideoLandingPageLink2Activity.this.f9173R.set(false);
                    }

                    @Override // com.bytedance.sdk.openadsdk.common.TTAdDislikeDialog.InterfaceC2750a
                    /* renamed from: a */
                    public void mo13741a(int i2, FilterWord filterWord) {
                        if (TTVideoLandingPageLink2Activity.this.f9174S.get() || filterWord == null || filterWord.hasSecondOptions()) {
                            return;
                        }
                        TTVideoLandingPageLink2Activity.this.f9174S.set(true);
                        TTVideoLandingPageLink2Activity.this.m13955q();
                    }
                });
            }
            FrameLayout frameLayout = (FrameLayout) findViewById(R.id.content);
            frameLayout.addView(this.f9171P);
            if (this.f9172Q == null) {
                TTAdDislikeToast tTAdDislikeToast = new TTAdDislikeToast(this.f9132e);
                this.f9172Q = tTAdDislikeToast;
                frameLayout.addView(tTAdDislikeToast);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public void m13955q() {
        TTAdDislikeToast tTAdDislikeToast;
        if (isFinishing() || (tTAdDislikeToast = this.f9172Q) == null) {
            return;
        }
        tTAdDislikeToast.m14495a(TTAdDislikeToast.getDislikeSendTip());
    }
}
