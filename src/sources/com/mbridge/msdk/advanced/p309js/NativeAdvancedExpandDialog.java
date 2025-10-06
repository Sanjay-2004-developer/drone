package com.mbridge.msdk.advanced.p309js;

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
import com.mbridge.msdk.advanced.p306b.InterfaceC7320a;
import com.mbridge.msdk.click.p316b.C7362a;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p335c.InterfaceC7530a;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.foundation.tools.C7748w;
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
public class NativeAdvancedExpandDialog extends Dialog {

    /* renamed from: a */
    private final String f18850a;

    /* renamed from: b */
    private String f18851b;

    /* renamed from: c */
    private boolean f18852c;

    /* renamed from: d */
    private FrameLayout f18853d;

    /* renamed from: e */
    private WindVaneWebView f18854e;

    /* renamed from: f */
    private TextView f18855f;

    /* renamed from: g */
    private String f18856g;

    /* renamed from: h */
    private List<CampaignEx> f18857h;

    /* renamed from: i */
    private InterfaceC7320a f18858i;

    /* renamed from: j */
    private InterfaceC7871b f18859j;

    public NativeAdvancedExpandDialog(Context context, Bundle bundle, InterfaceC7320a interfaceC7320a) {
        super(context);
        this.f18850a = "NativeAdvancedExpandDialog";
        this.f18859j = new InterfaceC7871b() { // from class: com.mbridge.msdk.advanced.js.NativeAdvancedExpandDialog.5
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
                    if (NativeAdvancedExpandDialog.this.f18854e == null || System.currentTimeMillis() - NativeAdvancedExpandDialog.this.f18854e.lastTouchTime <= C7362a.f19188c || !C7362a.m24538a((CampaignEx) NativeAdvancedExpandDialog.this.f18857h.get(0), NativeAdvancedExpandDialog.this.f18854e.getUrl(), C7362a.f19186a)) {
                        C7712aa.m26198d("NativeAdvancedExpandDialog", str);
                        if (NativeAdvancedExpandDialog.this.f18857h.size() > 1) {
                            C7535b.m25216d().m25238g().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                            str = null;
                        }
                        if (NativeAdvancedExpandDialog.this.f18858i != null) {
                            NativeAdvancedExpandDialog.this.f18858i.mo24070a(true, str);
                        }
                    }
                } catch (Throwable th) {
                    C7712aa.m26196b("NativeAdvancedExpandDialog", MRAIDPresenter.OPEN, th);
                }
            }

            @Override // com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC7871b
            public final void close() {
                NativeAdvancedExpandDialog.this.dismiss();
            }

            @Override // com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC7871b
            public final void unload() {
                close();
            }

            @Override // com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC7871b
            public final void useCustomClose(boolean z) {
                try {
                    NativeAdvancedExpandDialog.this.f18855f.setVisibility(z ? 4 : 0);
                } catch (Throwable th) {
                    C7712aa.m26196b("NativeAdvancedExpandDialog", "useCustomClose", th);
                }
            }
        };
        if (bundle != null) {
            this.f18851b = bundle.getString("url");
            this.f18852c = bundle.getBoolean("shouldUseCustomClose");
        }
        this.f18858i = interfaceC7320a;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        CampaignEx campaignEx;
        super.onCreate(bundle);
        requestWindowFeature(1);
        setCanceledOnTouchOutside(false);
        setCancelable(true);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.f18853d = frameLayout;
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        WindVaneWebView windVaneWebView = new WindVaneWebView(getContext().getApplicationContext());
        this.f18854e = windVaneWebView;
        windVaneWebView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.f18853d.addView(this.f18854e);
        TextView textView = new TextView(getContext());
        this.f18855f = textView;
        textView.setBackgroundColor(0);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(96, 96);
        layoutParams.gravity = BadgeDrawable.TOP_END;
        layoutParams.setMargins(30, 30, 30, 30);
        this.f18855f.setLayoutParams(layoutParams);
        this.f18855f.setVisibility(this.f18852c ? 4 : 0);
        this.f18855f.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.advanced.js.NativeAdvancedExpandDialog.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NativeAdvancedExpandDialog.this.dismiss();
            }
        });
        this.f18853d.addView(this.f18855f);
        setContentView(this.f18853d);
        m24157a();
        this.f18854e.setWebViewListener(new C7858b() { // from class: com.mbridge.msdk.advanced.js.NativeAdvancedExpandDialog.2
            @Override // com.mbridge.msdk.mbsignalcommon.p379b.C7858b, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d
            /* renamed from: a */
            public final void mo24038a(WebView webView, String str) {
                super.mo24038a(webView, str);
                webView.evaluateJavascript("javascript:" + C7349a.m24210a().m24215b(), new ValueCallback<String>() { // from class: com.mbridge.msdk.advanced.js.NativeAdvancedExpandDialog.2.1
                    @Override // android.webkit.ValueCallback
                    public final /* bridge */ /* synthetic */ void onReceiveValue(String str2) {
                    }
                });
                NativeAdvancedExpandDialog.m24158a(NativeAdvancedExpandDialog.this);
            }
        });
        this.f18854e.setObject(this.f18859j);
        this.f18854e.loadUrl(this.f18851b);
        List<CampaignEx> list = this.f18857h;
        if (list != null && list.size() > 0 && (campaignEx = this.f18857h.get(0)) != null && campaignEx.getPrivacyButtonTemplateVisibility() != 0) {
            MBAdChoice mBAdChoice = new MBAdChoice(C7535b.m25216d().m25238g());
            mBAdChoice.setCampaign(campaignEx);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(C7717af.m26267b(C7535b.m25216d().m25238g(), 12.0f), C7717af.m26267b(C7535b.m25216d().m25238g(), 12.0f));
            layoutParams2.gravity = 85;
            layoutParams2.bottomMargin = layoutParams.topMargin;
            layoutParams2.rightMargin = layoutParams.rightMargin;
            mBAdChoice.setFeedbackDialogEventListener(new InterfaceC7530a() { // from class: com.mbridge.msdk.advanced.js.NativeAdvancedExpandDialog.3
                @Override // com.mbridge.msdk.foundation.p335c.InterfaceC7530a
                /* renamed from: a */
                public final void mo24072a() {
                }

                @Override // com.mbridge.msdk.foundation.p335c.InterfaceC7530a
                /* renamed from: b */
                public final void mo24074b() {
                    NativeAdvancedExpandDialog.this.m24157a();
                }

                @Override // com.mbridge.msdk.foundation.p335c.InterfaceC7530a
                /* renamed from: a */
                public final void mo24073a(String str) {
                    NativeAdvancedExpandDialog.this.m24157a();
                }
            });
            this.f18853d.addView(mBAdChoice, layoutParams2);
        }
        BitmapDrawable m25217a = C7535b.m25216d().m25217a(this.f18856g, 296);
        if (m25217a != null) {
            ImageView imageView = new ImageView(C7535b.m25216d().m25238g());
            C7717af.m26247a(imageView, m25217a, this.f18853d.getResources().getDisplayMetrics());
            this.f18853d.addView(imageView, new ViewGroup.LayoutParams(-1, -1));
        }
        setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.mbridge.msdk.advanced.js.NativeAdvancedExpandDialog.4
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                if (NativeAdvancedExpandDialog.this.f18858i != null) {
                    NativeAdvancedExpandDialog.this.f18858i.mo24069a(false);
                }
                NativeAdvancedExpandDialog.this.f18854e.loadDataWithBaseURL(null, "", "text/html", C7199b.f17716L, null);
                NativeAdvancedExpandDialog.this.f18853d.removeView(NativeAdvancedExpandDialog.this.f18854e);
                NativeAdvancedExpandDialog.this.f18854e.release();
                NativeAdvancedExpandDialog.this.f18854e = null;
                NativeAdvancedExpandDialog.this.f18858i = null;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m24157a() {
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
        this.f18856g = str;
        this.f18857h = list;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
    }

    /* renamed from: a */
    static /* synthetic */ void m24158a(NativeAdvancedExpandDialog nativeAdvancedExpandDialog) {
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
            hashMap.put("placementType", "inline");
            hashMap.put("state", "expanded");
            hashMap.put("viewable", C7069a.f16126e);
            hashMap.put("currentAppOrientation", jSONObject);
            nativeAdvancedExpandDialog.f18854e.getLocationInWindow(new int[2]);
            C7870a.m27039a().m27044a(nativeAdvancedExpandDialog.f18854e, r1[0], r1[1], r11.getWidth(), nativeAdvancedExpandDialog.f18854e.getHeight());
            C7870a.m27039a().m27049b(nativeAdvancedExpandDialog.f18854e, r1[0], r1[1], r5.getWidth(), nativeAdvancedExpandDialog.f18854e.getHeight());
            C7870a.m27039a().m27048b(nativeAdvancedExpandDialog.f18854e, m26444l, m26446m);
            C7870a.m27039a().m27051c(nativeAdvancedExpandDialog.f18854e, intValue, intValue2);
            C7870a.m27039a().m27047a(nativeAdvancedExpandDialog.f18854e, hashMap);
            C7870a.m27039a().m27041a(nativeAdvancedExpandDialog.f18854e);
        } catch (Throwable th) {
            C7712aa.m26196b("NativeAdvancedExpandDialog", "notifyMraid", th);
        }
    }
}
