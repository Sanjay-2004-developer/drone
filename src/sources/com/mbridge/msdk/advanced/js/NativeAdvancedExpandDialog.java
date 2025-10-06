package com.mbridge.msdk.advanced.js;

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
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.foundation.tools.w;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.widget.MBAdChoice;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import java.util.HashMap;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class NativeAdvancedExpandDialog extends Dialog {

    /* renamed from: a, reason: collision with root package name */
    private final String f12199a;

    /* renamed from: b, reason: collision with root package name */
    private String f12200b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f12201c;

    /* renamed from: d, reason: collision with root package name */
    private FrameLayout f12202d;

    /* renamed from: e, reason: collision with root package name */
    private WindVaneWebView f12203e;

    /* renamed from: f, reason: collision with root package name */
    private TextView f12204f;

    /* renamed from: g, reason: collision with root package name */
    private String f12205g;

    /* renamed from: h, reason: collision with root package name */
    private List<CampaignEx> f12206h;

    /* renamed from: i, reason: collision with root package name */
    private com.mbridge.msdk.advanced.b.a f12207i;

    /* renamed from: j, reason: collision with root package name */
    private com.mbridge.msdk.mbsignalcommon.mraid.b f12208j;

    public NativeAdvancedExpandDialog(Context context, Bundle bundle, com.mbridge.msdk.advanced.b.a aVar) {
        super(context);
        this.f12199a = "NativeAdvancedExpandDialog";
        this.f12208j = new com.mbridge.msdk.mbsignalcommon.mraid.b() { // from class: com.mbridge.msdk.advanced.js.NativeAdvancedExpandDialog.5
            @Override // com.mbridge.msdk.mbsignalcommon.mraid.b
            public final void expand(String str, boolean z) {
            }

            @Override // com.mbridge.msdk.mbsignalcommon.mraid.b
            public final CampaignEx getMraidCampaign() {
                return null;
            }

            @Override // com.mbridge.msdk.mbsignalcommon.mraid.b
            public final void open(String str) {
                try {
                    if (NativeAdvancedExpandDialog.this.f12203e == null || System.currentTimeMillis() - NativeAdvancedExpandDialog.this.f12203e.lastTouchTime <= com.mbridge.msdk.click.b.a.f12431c || !com.mbridge.msdk.click.b.a.a((CampaignEx) NativeAdvancedExpandDialog.this.f12206h.get(0), NativeAdvancedExpandDialog.this.f12203e.getUrl(), com.mbridge.msdk.click.b.a.f12429a)) {
                        aa.d("NativeAdvancedExpandDialog", str);
                        if (NativeAdvancedExpandDialog.this.f12206h.size() > 1) {
                            com.mbridge.msdk.foundation.controller.b.d().g().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                            str = null;
                        }
                        if (NativeAdvancedExpandDialog.this.f12207i != null) {
                            NativeAdvancedExpandDialog.this.f12207i.a(true, str);
                        }
                    }
                } catch (Throwable th) {
                    aa.b("NativeAdvancedExpandDialog", MRAIDPresenter.OPEN, th);
                }
            }

            @Override // com.mbridge.msdk.mbsignalcommon.mraid.b
            public final void close() {
                NativeAdvancedExpandDialog.this.dismiss();
            }

            @Override // com.mbridge.msdk.mbsignalcommon.mraid.b
            public final void unload() {
                close();
            }

            @Override // com.mbridge.msdk.mbsignalcommon.mraid.b
            public final void useCustomClose(boolean z) {
                try {
                    NativeAdvancedExpandDialog.this.f12204f.setVisibility(z ? 4 : 0);
                } catch (Throwable th) {
                    aa.b("NativeAdvancedExpandDialog", "useCustomClose", th);
                }
            }
        };
        if (bundle != null) {
            this.f12200b = bundle.getString("url");
            this.f12201c = bundle.getBoolean("shouldUseCustomClose");
        }
        this.f12207i = aVar;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        CampaignEx campaignEx;
        super.onCreate(bundle);
        requestWindowFeature(1);
        setCanceledOnTouchOutside(false);
        setCancelable(true);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.f12202d = frameLayout;
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        WindVaneWebView windVaneWebView = new WindVaneWebView(getContext().getApplicationContext());
        this.f12203e = windVaneWebView;
        windVaneWebView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.f12202d.addView(this.f12203e);
        TextView textView = new TextView(getContext());
        this.f12204f = textView;
        textView.setBackgroundColor(0);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(96, 96);
        layoutParams.gravity = BadgeDrawable.TOP_END;
        layoutParams.setMargins(30, 30, 30, 30);
        this.f12204f.setLayoutParams(layoutParams);
        this.f12204f.setVisibility(this.f12201c ? 4 : 0);
        this.f12204f.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.advanced.js.NativeAdvancedExpandDialog.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NativeAdvancedExpandDialog.this.dismiss();
            }
        });
        this.f12202d.addView(this.f12204f);
        setContentView(this.f12202d);
        a();
        this.f12203e.setWebViewListener(new com.mbridge.msdk.mbsignalcommon.b.b() { // from class: com.mbridge.msdk.advanced.js.NativeAdvancedExpandDialog.2
            @Override // com.mbridge.msdk.mbsignalcommon.b.b, com.mbridge.msdk.mbsignalcommon.windvane.d
            public final void a(WebView webView, String str) {
                super.a(webView, str);
                webView.evaluateJavascript("javascript:" + com.mbridge.msdk.c.b.a.a().b(), new ValueCallback<String>() { // from class: com.mbridge.msdk.advanced.js.NativeAdvancedExpandDialog.2.1
                    @Override // android.webkit.ValueCallback
                    public final /* bridge */ /* synthetic */ void onReceiveValue(String str2) {
                    }
                });
                NativeAdvancedExpandDialog.a(NativeAdvancedExpandDialog.this);
            }
        });
        this.f12203e.setObject(this.f12208j);
        this.f12203e.loadUrl(this.f12200b);
        List<CampaignEx> list = this.f12206h;
        if (list != null && list.size() > 0 && (campaignEx = this.f12206h.get(0)) != null && campaignEx.getPrivacyButtonTemplateVisibility() != 0) {
            MBAdChoice mBAdChoice = new MBAdChoice(com.mbridge.msdk.foundation.controller.b.d().g());
            mBAdChoice.setCampaign(campaignEx);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(af.b(com.mbridge.msdk.foundation.controller.b.d().g(), 12.0f), af.b(com.mbridge.msdk.foundation.controller.b.d().g(), 12.0f));
            layoutParams2.gravity = 85;
            layoutParams2.bottomMargin = layoutParams.topMargin;
            layoutParams2.rightMargin = layoutParams.rightMargin;
            mBAdChoice.setFeedbackDialogEventListener(new com.mbridge.msdk.foundation.c.a() { // from class: com.mbridge.msdk.advanced.js.NativeAdvancedExpandDialog.3
                @Override // com.mbridge.msdk.foundation.c.a
                public final void a() {
                }

                @Override // com.mbridge.msdk.foundation.c.a
                public final void b() {
                    NativeAdvancedExpandDialog.this.a();
                }

                @Override // com.mbridge.msdk.foundation.c.a
                public final void a(String str) {
                    NativeAdvancedExpandDialog.this.a();
                }
            });
            this.f12202d.addView(mBAdChoice, layoutParams2);
        }
        BitmapDrawable a2 = com.mbridge.msdk.foundation.controller.b.d().a(this.f12205g, 296);
        if (a2 != null) {
            ImageView imageView = new ImageView(com.mbridge.msdk.foundation.controller.b.d().g());
            af.a(imageView, a2, this.f12202d.getResources().getDisplayMetrics());
            this.f12202d.addView(imageView, new ViewGroup.LayoutParams(-1, -1));
        }
        setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.mbridge.msdk.advanced.js.NativeAdvancedExpandDialog.4
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                if (NativeAdvancedExpandDialog.this.f12207i != null) {
                    NativeAdvancedExpandDialog.this.f12207i.a(false);
                }
                NativeAdvancedExpandDialog.this.f12203e.loadDataWithBaseURL(null, "", "text/html", com.ironsource.sdk.constants.b.L, null);
                NativeAdvancedExpandDialog.this.f12202d.removeView(NativeAdvancedExpandDialog.this.f12203e);
                NativeAdvancedExpandDialog.this.f12203e.release();
                NativeAdvancedExpandDialog.this.f12203e = null;
                NativeAdvancedExpandDialog.this.f12207i = null;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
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
        this.f12205g = str;
        this.f12206h = list;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
    }

    static /* synthetic */ void a(NativeAdvancedExpandDialog nativeAdvancedExpandDialog) {
        try {
            int i2 = com.mbridge.msdk.foundation.controller.b.d().g().getResources().getConfiguration().orientation;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("orientation", i2 == 2 ? "landscape" : i2 == 1 ? "portrait" : AdError.UNDEFINED_DOMAIN);
            jSONObject.put("locked", com.ironsource.mediationsdk.metadata.a.f10009e);
            float l2 = w.l(com.mbridge.msdk.foundation.controller.b.d().g());
            float m2 = w.m(com.mbridge.msdk.foundation.controller.b.d().g());
            HashMap n2 = w.n(com.mbridge.msdk.foundation.controller.b.d().g());
            int intValue = ((Integer) n2.get("width")).intValue();
            int intValue2 = ((Integer) n2.get("height")).intValue();
            HashMap hashMap = new HashMap();
            hashMap.put("placementType", "inline");
            hashMap.put("state", "expanded");
            hashMap.put("viewable", com.ironsource.mediationsdk.metadata.a.f10009e);
            hashMap.put("currentAppOrientation", jSONObject);
            nativeAdvancedExpandDialog.f12203e.getLocationInWindow(new int[2]);
            com.mbridge.msdk.mbsignalcommon.mraid.a.a().a(nativeAdvancedExpandDialog.f12203e, r1[0], r1[1], r11.getWidth(), nativeAdvancedExpandDialog.f12203e.getHeight());
            com.mbridge.msdk.mbsignalcommon.mraid.a.a().b(nativeAdvancedExpandDialog.f12203e, r1[0], r1[1], r5.getWidth(), nativeAdvancedExpandDialog.f12203e.getHeight());
            com.mbridge.msdk.mbsignalcommon.mraid.a.a().b(nativeAdvancedExpandDialog.f12203e, l2, m2);
            com.mbridge.msdk.mbsignalcommon.mraid.a.a().c(nativeAdvancedExpandDialog.f12203e, intValue, intValue2);
            com.mbridge.msdk.mbsignalcommon.mraid.a.a().a(nativeAdvancedExpandDialog.f12203e, hashMap);
            com.mbridge.msdk.mbsignalcommon.mraid.a.a().a(nativeAdvancedExpandDialog.f12203e);
        } catch (Throwable th) {
            aa.b("NativeAdvancedExpandDialog", "notifyMraid", th);
        }
    }
}
