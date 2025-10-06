package com.mbridge.msdk.mbbanner.common.bridge;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.gms.ads.AdError;
import com.google.android.material.badge.BadgeDrawable;
import com.ironsource.mediationsdk.metadata.C7069a;
import com.ironsource.sdk.constants.C7199b;
import com.mbridge.msdk.click.p316b.C7362a;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p335c.InterfaceC7530a;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.foundation.tools.C7748w;
import com.mbridge.msdk.mbbanner.common.p364b.InterfaceC7792a;
import com.mbridge.msdk.mbsignalcommon.mraid.C7870a;
import com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC7871b;
import com.mbridge.msdk.mbsignalcommon.p379b.C7858b;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.p312c.p314b.C7349a;
import com.mbridge.msdk.widget.MBAdChoice;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import java.util.HashMap;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class BannerExpandDialog extends Dialog {

    /* renamed from: a */
    private final String f21460a;

    /* renamed from: b */
    private String f21461b;

    /* renamed from: c */
    private boolean f21462c;

    /* renamed from: d */
    private FrameLayout f21463d;

    /* renamed from: e */
    private WindVaneWebView f21464e;

    /* renamed from: f */
    private TextView f21465f;

    /* renamed from: g */
    private String f21466g;

    /* renamed from: h */
    private List<CampaignEx> f21467h;

    /* renamed from: i */
    private InterfaceC7792a f21468i;

    /* renamed from: j */
    private InterfaceC7871b f21469j;

    public BannerExpandDialog(Context context, Bundle bundle, InterfaceC7792a interfaceC7792a) {
        super(context);
        this.f21460a = "BannerExpandDialog";
        this.f21469j = new InterfaceC7871b() { // from class: com.mbridge.msdk.mbbanner.common.bridge.BannerExpandDialog.5
            @Override // com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC7871b
            public final void expand(String str, boolean z) {
            }

            @Override // com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC7871b
            public final CampaignEx getMraidCampaign() {
                return null;
            }

            @Override // com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC7871b
            public final void open(String str) {
                try {
                    if (BannerExpandDialog.this.f21464e == null || System.currentTimeMillis() - BannerExpandDialog.this.f21464e.lastTouchTime <= C7362a.f19188c || !C7362a.m24538a((CampaignEx) BannerExpandDialog.this.f21467h.get(0), BannerExpandDialog.this.f21464e.getUrl(), C7362a.f19186a)) {
                        C7712aa.m26198d("BannerExpandDialog", str);
                        if (BannerExpandDialog.this.f21467h.size() > 1) {
                            C7535b.m25216d().m25238g().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                            str = null;
                        }
                        if (BannerExpandDialog.this.f21468i != null) {
                            BannerExpandDialog.this.f21468i.mo26699a(true, str);
                        }
                    }
                } catch (Throwable th) {
                    C7712aa.m26196b("BannerExpandDialog", MRAIDPresenter.OPEN, th);
                }
            }

            @Override // com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC7871b
            public final void close() {
                BannerExpandDialog.this.dismiss();
            }

            @Override // com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC7871b
            public final void unload() {
                close();
            }

            @Override // com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC7871b
            public final void useCustomClose(boolean z) {
                try {
                    BannerExpandDialog.this.f21465f.setVisibility(z ? 4 : 0);
                } catch (Throwable th) {
                    C7712aa.m26196b("BannerExpandDialog", "useCustomClose", th);
                }
            }
        };
        if (bundle != null) {
            this.f21461b = bundle.getString("url");
            this.f21462c = bundle.getBoolean("shouldUseCustomClose");
        }
        this.f21468i = interfaceC7792a;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        CampaignEx campaignEx;
        super.onCreate(bundle);
        requestWindowFeature(1);
        setCanceledOnTouchOutside(false);
        setCancelable(true);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.f21463d = frameLayout;
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        WindVaneWebView windVaneWebView = new WindVaneWebView(getContext().getApplicationContext());
        this.f21464e = windVaneWebView;
        windVaneWebView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.f21463d.addView(this.f21464e);
        TextView textView = new TextView(getContext());
        this.f21465f = textView;
        textView.setBackgroundColor(0);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(96, 96);
        layoutParams.gravity = BadgeDrawable.TOP_END;
        layoutParams.setMargins(30, 30, 30, 30);
        this.f21465f.setLayoutParams(layoutParams);
        this.f21465f.setVisibility(this.f21462c ? 4 : 0);
        this.f21465f.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.mbbanner.common.bridge.BannerExpandDialog.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BannerExpandDialog.this.dismiss();
            }
        });
        BitmapDrawable m25217a = C7535b.m25216d().m25217a(this.f21466g, 296);
        if (m25217a != null) {
            ImageView imageView = new ImageView(C7535b.m25216d().m25238g());
            C7717af.m26247a(imageView, m25217a, this.f21463d.getResources().getDisplayMetrics());
            this.f21463d.addView(imageView, new ViewGroup.LayoutParams(-1, -1));
        }
        this.f21463d.addView(this.f21465f);
        setContentView(this.f21463d);
        m26704a();
        this.f21464e.setWebViewListener(new C7858b() { // from class: com.mbridge.msdk.mbbanner.common.bridge.BannerExpandDialog.2
            @Override // com.mbridge.msdk.mbsignalcommon.p379b.C7858b, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d
            /* renamed from: a */
            public final void mo24038a(WebView webView, String str) {
                super.mo24038a(webView, str);
                webView.evaluateJavascript("javascript:" + C7349a.m24210a().m24215b(), new ValueCallback<String>() { // from class: com.mbridge.msdk.mbbanner.common.bridge.BannerExpandDialog.2.1
                    @Override // android.webkit.ValueCallback
                    public final /* bridge */ /* synthetic */ void onReceiveValue(String str2) {
                    }
                });
                BannerExpandDialog.m26705a(BannerExpandDialog.this);
            }
        });
        this.f21464e.setObject(this.f21469j);
        this.f21464e.loadUrl(this.f21461b);
        List<CampaignEx> list = this.f21467h;
        if (list != null && list.size() > 0 && (campaignEx = this.f21467h.get(0)) != null && campaignEx.getPrivacyButtonTemplateVisibility() != 0) {
            MBAdChoice mBAdChoice = new MBAdChoice(C7535b.m25216d().m25238g());
            mBAdChoice.setCampaign(campaignEx);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(C7717af.m26267b(C7535b.m25216d().m25238g(), 12.0f), C7717af.m26267b(C7535b.m25216d().m25238g(), 12.0f));
            layoutParams2.gravity = 85;
            layoutParams2.bottomMargin = layoutParams.topMargin;
            layoutParams2.rightMargin = layoutParams.rightMargin;
            mBAdChoice.setFeedbackDialogEventListener(new InterfaceC7530a() { // from class: com.mbridge.msdk.mbbanner.common.bridge.BannerExpandDialog.3
                @Override // com.mbridge.msdk.foundation.p335c.InterfaceC7530a
                /* renamed from: a */
                public final void mo24072a() {
                }

                @Override // com.mbridge.msdk.foundation.p335c.InterfaceC7530a
                /* renamed from: b */
                public final void mo24074b() {
                    BannerExpandDialog.this.m26704a();
                }

                @Override // com.mbridge.msdk.foundation.p335c.InterfaceC7530a
                /* renamed from: a */
                public final void mo24073a(String str) {
                    BannerExpandDialog.this.m26704a();
                }
            });
            this.f21463d.addView(mBAdChoice, layoutParams2);
        }
        setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.mbridge.msdk.mbbanner.common.bridge.BannerExpandDialog.4
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                if (BannerExpandDialog.this.f21468i != null) {
                    BannerExpandDialog.this.f21468i.mo26698a(false);
                }
                BannerExpandDialog.this.f21464e.loadDataWithBaseURL(null, "", "text/html", C7199b.f17716L, null);
                BannerExpandDialog.this.f21463d.removeView(BannerExpandDialog.this.f21464e);
                BannerExpandDialog.this.f21464e.release();
                BannerExpandDialog.this.f21464e = null;
                BannerExpandDialog.this.f21468i = null;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m26704a() {
        if (getWindow() != null) {
            getWindow().setBackgroundDrawable(new ColorDrawable(0));
            getWindow().getDecorView().setPadding(0, 0, 0, 0);
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            attributes.width = -1;
            attributes.height = -1;
            getWindow().setAttributes(attributes);
            getWindow().getDecorView().setSystemUiVisibility(4615);
        }
    }

    public void setCampaignList(String str, List<CampaignEx> list) {
        this.f21466g = str;
        this.f21467h = list;
    }

    /* renamed from: a */
    static /* synthetic */ void m26705a(BannerExpandDialog bannerExpandDialog) {
        try {
            int i2 = C7535b.m25216d().m25238g().getResources().getConfiguration().orientation;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("orientation", i2 == 2 ? "landscape" : i2 == 1 ? "portrait" : AdError.UNDEFINED_DOMAIN);
            jSONObject.put("locked", C7069a.f16126e);
            float m26444l = C7748w.m26444l(C7535b.m25216d().m25238g());
            float m26446m = C7748w.m26446m(C7535b.m25216d().m25238g());
            HashMap m26449n = C7748w.m26449n(C7535b.m25216d().m25238g());
            int intValue = ((Integer) m26449n.get("width")).intValue();
            int intValue2 = ((Integer) m26449n.get("height")).intValue();
            HashMap hashMap = new HashMap();
            hashMap.put("placementType", "Interstitial");
            hashMap.put("state", "expanded");
            hashMap.put("viewable", C7069a.f16126e);
            hashMap.put("currentAppOrientation", jSONObject);
            bannerExpandDialog.f21464e.getLocationInWindow(new int[2]);
            C7870a.m27039a().m27044a(bannerExpandDialog.f21464e, r1[0], r1[1], r11.getWidth(), bannerExpandDialog.f21464e.getHeight());
            C7870a.m27039a().m27049b(bannerExpandDialog.f21464e, r1[0], r1[1], r5.getWidth(), bannerExpandDialog.f21464e.getHeight());
            C7870a.m27039a().m27048b(bannerExpandDialog.f21464e, m26444l, m26446m);
            C7870a.m27039a().m27051c(bannerExpandDialog.f21464e, intValue, intValue2);
            C7870a.m27039a().m27047a(bannerExpandDialog.f21464e, hashMap);
            C7870a.m27039a().m27041a(bannerExpandDialog.f21464e);
        } catch (Throwable th) {
            C7712aa.m26196b("BannerExpandDialog", "notifyMraid", th);
        }
    }
}
