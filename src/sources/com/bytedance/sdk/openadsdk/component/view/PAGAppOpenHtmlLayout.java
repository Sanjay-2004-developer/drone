package com.bytedance.sdk.openadsdk.component.view;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.nativeexpress.C2971c;
import com.bytedance.sdk.openadsdk.core.nativeexpress.DspHtmlWebView;
import com.bytedance.sdk.openadsdk.core.widget.DSPAdChoice;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.utils.C3165ad;

/* loaded from: classes2.dex */
public class PAGAppOpenHtmlLayout extends PAGAppOpenBaseLayout {

    /* renamed from: n */
    InterfaceC2846a f10724n;

    /* renamed from: com.bytedance.sdk.openadsdk.component.view.PAGAppOpenHtmlLayout$a */
    public interface InterfaceC2846a {
        /* renamed from: a */
        void mo14596a();

        /* renamed from: a */
        void mo14597a(View view, int i2);

        /* renamed from: b */
        void mo14598b();
    }

    public PAGAppOpenHtmlLayout(Context context, AbstractC2944q abstractC2944q) {
        super(context);
        m15403a(context, abstractC2944q);
    }

    /* renamed from: a */
    private void m15403a(Context context, AbstractC2944q abstractC2944q) {
        DspHtmlWebView dspHtmlWebView = new DspHtmlWebView(context);
        C2971c.m16645a().m16650c(dspHtmlWebView);
        dspHtmlWebView.m16552a(abstractC2944q, new DspHtmlWebView.InterfaceC2958b() { // from class: com.bytedance.sdk.openadsdk.component.view.PAGAppOpenHtmlLayout.1
            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.DspHtmlWebView.InterfaceC2958b
            /* renamed from: a */
            public View mo15404a() {
                if (PAGAppOpenHtmlLayout.this.f10719i != null) {
                    return PAGAppOpenHtmlLayout.this.f10719i.getTopDislike();
                }
                return null;
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.DspHtmlWebView.InterfaceC2958b
            /* renamed from: b */
            public View mo15407b() {
                return PAGAppOpenHtmlLayout.this;
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.DspHtmlWebView.InterfaceC2958b
            /* renamed from: a */
            public void mo15406a(View view, int i2) {
                if (PAGAppOpenHtmlLayout.this.f10724n != null) {
                    PAGAppOpenHtmlLayout.this.f10724n.mo14597a(view, i2);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.DspHtmlWebView.InterfaceC2958b
            /* renamed from: b_ */
            public void mo15408b_() {
                if (PAGAppOpenHtmlLayout.this.f10724n != null) {
                    PAGAppOpenHtmlLayout.this.f10724n.mo14596a();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.DspHtmlWebView.InterfaceC2958b
            /* renamed from: a */
            public void mo15405a(int i2, int i3) {
                if (PAGAppOpenHtmlLayout.this.f10724n != null) {
                    PAGAppOpenHtmlLayout.this.f10724n.mo14598b();
                }
            }
        }, "open_ad");
        addView(dspHtmlWebView, new ViewGroup.LayoutParams(-1, -1));
        dspHtmlWebView.m16556p();
        int m18372b = C3165ad.m18372b(context, 9.0f);
        int m18372b2 = C3165ad.m18372b(context, 10.0f);
        this.f10714d = new PAGLogoView(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, C3165ad.m18372b(context, 14.0f));
        layoutParams.leftMargin = m18372b2;
        layoutParams.bottomMargin = m18372b2;
        layoutParams.addRule(12);
        layoutParams.addRule(9);
        addView(this.f10714d, layoutParams);
        this.f10723m = new DSPAdChoice(context);
        this.f10723m.setPadding(m18372b, 0, m18372b, 0);
        this.f10723m.setScaleType(ImageView.ScaleType.FIT_CENTER);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(C3165ad.m18372b(context, 32.0f), C3165ad.m18372b(context, 14.0f));
        layoutParams2.addRule(12);
        layoutParams2.addRule(11);
        layoutParams2.setMargins(0, 0, m18372b2, m18372b2);
        addView(this.f10723m, layoutParams2);
        if (this.f10719i != null) {
            addView(this.f10719i);
        }
    }

    public void setRenderListener(InterfaceC2846a interfaceC2846a) {
        this.f10724n = interfaceC2846a;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f10724n = null;
    }
}
