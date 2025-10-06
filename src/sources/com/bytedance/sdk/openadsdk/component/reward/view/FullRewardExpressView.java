package com.bytedance.sdk.openadsdk.component.reward.view;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.InterfaceC2165c;
import com.bytedance.sdk.component.adexpress.p164b.C2162n;
import com.bytedance.sdk.component.adexpress.p164b.InterfaceC2151c;
import com.bytedance.sdk.component.adexpress.p164b.InterfaceC2152d;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.component.reward.p237a.C2784a;
import com.bytedance.sdk.openadsdk.core.model.C2945r;
import com.bytedance.sdk.openadsdk.core.nativeexpress.C2984p;
import com.bytedance.sdk.openadsdk.core.nativeexpress.FullRewardExpressBackupView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.InterfaceC2980l;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;
import com.bytedance.sdk.openadsdk.utils.C3162aa;
import com.bytedance.sdk.openadsdk.utils.C3165ad;

/* loaded from: classes2.dex */
public class FullRewardExpressView extends NativeExpressView {

    /* renamed from: a */
    public static float f10608a = 100.0f;

    /* renamed from: b */
    InterfaceC2980l f10609b;

    /* renamed from: c */
    FullRewardExpressBackupView f10610c;

    public FullRewardExpressView(C2784a c2784a, AdSlot adSlot, String str) {
        super(c2784a.f10090V, c2784a.f10094a, adSlot, str, c2784a.f10097d);
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView
    /* renamed from: g */
    protected void mo15298g() {
        this.f11661m = true;
        this.f11659k = new FrameLayout(this.f11655g);
        addView(this.f11659k, new FrameLayout.LayoutParams(-1, -1));
        super.mo15298g();
        SSWebView webView = getWebView();
        if (webView != null) {
            webView.setBackgroundColor(0);
        }
        m15295h();
    }

    /* renamed from: h */
    private void m15295h() {
        setBackupListener(new InterfaceC2151c() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.FullRewardExpressView.1
            @Override // com.bytedance.sdk.component.adexpress.p164b.InterfaceC2151c
            /* renamed from: a */
            public boolean mo11420a(ViewGroup viewGroup, int i2) {
                try {
                    ((NativeExpressView) viewGroup).m16603m();
                    FullRewardExpressView.this.f10610c = new FullRewardExpressBackupView(viewGroup.getContext());
                    FullRewardExpressView.this.f10610c.m16573a(FullRewardExpressView.this.f11658j, (NativeExpressView) viewGroup);
                    return true;
                } catch (Exception unused) {
                    return false;
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.component.adexpress.p164b.InterfaceC2163o
    /* renamed from: a */
    public void mo11545a(InterfaceC2152d<? extends View> interfaceC2152d, C2162n c2162n) {
        if (this.f11658j != null && this.f11658j.mo16337bd()) {
            super.mo11545a(interfaceC2152d, c2162n);
            return;
        }
        if (interfaceC2152d instanceof C2984p) {
            C2984p c2984p = (C2984p) interfaceC2152d;
            if (c2984p.m16722q() != null) {
                c2984p.m16722q().m17560a((InterfaceC2980l) this);
            }
        }
        if (c2162n != null && c2162n.m11529c()) {
            m15297b(c2162n);
        }
        super.mo11545a(interfaceC2152d, c2162n);
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView
    /* renamed from: a */
    protected boolean mo15296a(C2162n c2162n) {
        if ((this.f11658j instanceof C2945r) && ((C2945r) this.f11658j).m16455bw() && c2162n.m11529c() && c2162n.m11522b() == 1) {
            return false;
        }
        return super.mo15296a(c2162n);
    }

    public void setExpressVideoListenerProxy(InterfaceC2980l interfaceC2980l) {
        this.f10609b = interfaceC2980l;
    }

    /* renamed from: b */
    public void m15297b(final C2162n c2162n) {
        if (c2162n == null) {
            return;
        }
        C3162aa.m18253a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.FullRewardExpressView.2
            @Override // java.lang.Runnable
            public void run() {
                FullRewardExpressView.this.m15294c(c2162n);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m15294c(C2162n c2162n) {
        if (c2162n == null) {
            return;
        }
        double m11535f = c2162n.m11535f();
        double m11537g = c2162n.m11537g();
        double m11538h = c2162n.m11538h();
        double m11539i = c2162n.m11539i();
        int m18372b = C3165ad.m18372b(this.f11655g, (float) m11535f);
        int m18372b2 = C3165ad.m18372b(this.f11655g, (float) m11537g);
        int m18372b3 = C3165ad.m18372b(this.f11655g, (float) m11538h);
        int m18372b4 = C3165ad.m18372b(this.f11655g, (float) m11539i);
        C2528l.m13477b("ExpressView", "vW x vH =" + m11538h + "x" + m11539i);
        if (m11539i == 0.0d || m11538h == 0.0d) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f11659k.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new FrameLayout.LayoutParams(m18372b3, m18372b4);
        }
        layoutParams.width = m18372b3;
        layoutParams.height = m18372b4;
        layoutParams.topMargin = m18372b2;
        layoutParams.leftMargin = m18372b;
        layoutParams.setMarginStart(layoutParams.leftMargin);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        this.f11659k.setLayoutParams(layoutParams);
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.InterfaceC2980l
    /* renamed from: a */
    public void mo14751a(boolean z) {
        C2528l.m13477b("TTAD.FRExpressView", "onMuteVideo,mute:" + z);
        InterfaceC2980l interfaceC2980l = this.f10609b;
        if (interfaceC2980l != null) {
            interfaceC2980l.mo14751a(z);
        }
        setSoundMute(z);
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.InterfaceC2980l
    /* renamed from: a */
    public void mo14749a() {
        C2528l.m13477b("TTAD.FRExpressView", "onSkipVideo");
        InterfaceC2980l interfaceC2980l = this.f10609b;
        if (interfaceC2980l != null) {
            interfaceC2980l.mo14749a();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.InterfaceC2980l
    /* renamed from: b */
    public void mo14752b() {
        InterfaceC2980l interfaceC2980l = this.f10609b;
        if (interfaceC2980l != null) {
            interfaceC2980l.mo14752b();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.InterfaceC2980l
    /* renamed from: a */
    public void mo14750a(int i2) {
        C2528l.m13477b("TTAD.FRExpressView", "onChangeVideoState,stateType:" + i2);
        InterfaceC2980l interfaceC2980l = this.f10609b;
        if (interfaceC2980l != null) {
            interfaceC2980l.mo14750a(i2);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.InterfaceC2980l
    /* renamed from: c */
    public long mo14754c() {
        InterfaceC2980l interfaceC2980l = this.f10609b;
        if (interfaceC2980l != null) {
            return interfaceC2980l.mo14754c();
        }
        return 0L;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.InterfaceC2980l
    /* renamed from: d */
    public int mo14755d() {
        InterfaceC2980l interfaceC2980l = this.f10609b;
        if (interfaceC2980l != null) {
            return interfaceC2980l.mo14755d();
        }
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.InterfaceC2980l
    /* renamed from: e */
    public void mo14756e() {
        InterfaceC2980l interfaceC2980l = this.f10609b;
        if (interfaceC2980l != null) {
            interfaceC2980l.mo14756e();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.component.adexpress.p164b.InterfaceC2156h
    /* renamed from: a */
    public void mo11426a(View view, int i2, InterfaceC2165c interfaceC2165c) {
        if (i2 != -1 && interfaceC2165c != null && i2 == 3) {
            mo14756e();
        } else {
            super.mo11426a(view, i2, interfaceC2165c);
        }
    }

    public FrameLayout getVideoFrameLayout() {
        if (m16604n()) {
            return this.f10610c.getVideoContainer();
        }
        return this.f11659k;
    }

    public View getBackupContainerBackgroundView() {
        if (m16604n()) {
            return this.f10610c.getBackupContainerBackgroundView();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.InterfaceC2980l
    /* renamed from: b */
    public void mo14753b(int i2) {
        InterfaceC2980l interfaceC2980l = this.f10609b;
        if (interfaceC2980l != null) {
            interfaceC2980l.mo14753b(i2);
        }
    }
}
