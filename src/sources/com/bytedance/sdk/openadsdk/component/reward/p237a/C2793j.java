package com.bytedance.sdk.openadsdk.component.reward.p237a;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.component.adexpress.dynamic.InterfaceC2219d;
import com.bytedance.sdk.openadsdk.component.reward.top.InterfaceC2826b;
import com.bytedance.sdk.openadsdk.component.reward.top.TopProxyLayout;
import com.bytedance.sdk.openadsdk.utils.C3165ad;
import com.bytedance.sdk.openadsdk.utils.C3174i;

/* compiled from: RewardFullTopProxyManager.java */
/* renamed from: com.bytedance.sdk.openadsdk.component.reward.a.j */
/* loaded from: classes2.dex */
public class C2793j {

    /* renamed from: a */
    TopProxyLayout f10200a;

    /* renamed from: b */
    InterfaceC2219d f10201b;

    /* renamed from: c */
    private final Activity f10202c;

    /* renamed from: d */
    private final C2784a f10203d;

    /* renamed from: e */
    private boolean f10204e = false;

    public C2793j(C2784a c2784a) {
        this.f10202c = c2784a.f10090V;
        this.f10203d = c2784a;
    }

    /* renamed from: a */
    public void m14837a() {
        if (this.f10204e) {
            return;
        }
        this.f10204e = true;
        TopProxyLayout topProxyLayout = (TopProxyLayout) this.f10202c.findViewById(C3174i.f13174bj);
        this.f10200a = topProxyLayout;
        if (topProxyLayout != null) {
            topProxyLayout.m15266a(this.f10203d.f10099f, this.f10203d.f10094a);
            if (this.f10203d.f10094a.mo16320at()) {
                m14843a(false);
            } else {
                m14843a(this.f10203d.f10094a.mo16314an());
            }
        }
    }

    /* renamed from: a */
    public void m14843a(boolean z) {
        TopProxyLayout topProxyLayout = this.f10200a;
        if (topProxyLayout != null) {
            topProxyLayout.setShowDislike(z);
        }
    }

    /* renamed from: b */
    public void m14846b(boolean z) {
        TopProxyLayout topProxyLayout = this.f10200a;
        if (topProxyLayout != null) {
            topProxyLayout.setSoundMute(z);
        }
        InterfaceC2219d interfaceC2219d = this.f10201b;
        if (interfaceC2219d != null) {
            interfaceC2219d.setSoundMute(z);
        }
    }

    /* renamed from: c */
    public void m14848c(boolean z) {
        TopProxyLayout topProxyLayout = this.f10200a;
        if (topProxyLayout != null) {
            topProxyLayout.setShowSound(z);
        }
    }

    /* renamed from: d */
    public void m14850d(boolean z) {
        TopProxyLayout topProxyLayout = this.f10200a;
        if (topProxyLayout != null) {
            topProxyLayout.setShowSkip(z);
        }
    }

    /* renamed from: a */
    public void m14842a(String str, CharSequence charSequence) {
        TopProxyLayout topProxyLayout = this.f10200a;
        if (topProxyLayout != null) {
            topProxyLayout.mo15260a(String.valueOf(str), charSequence);
        }
    }

    /* renamed from: a */
    public void m14841a(CharSequence charSequence) {
        TopProxyLayout topProxyLayout = this.f10200a;
        if (topProxyLayout != null) {
            topProxyLayout.setSkipText(charSequence);
        }
    }

    /* renamed from: b */
    public void m14844b() {
        TopProxyLayout topProxyLayout = this.f10200a;
        if (topProxyLayout != null) {
            topProxyLayout.mo15263d();
        }
    }

    /* renamed from: e */
    public void m14852e(boolean z) {
        TopProxyLayout topProxyLayout = this.f10200a;
        if (topProxyLayout != null) {
            topProxyLayout.setSkipEnable(z);
        }
    }

    /* renamed from: c */
    public void m14847c() {
        TopProxyLayout topProxyLayout = this.f10200a;
        if (topProxyLayout != null) {
            topProxyLayout.mo15264e();
        }
    }

    /* renamed from: d */
    public void m14849d() {
        TopProxyLayout topProxyLayout = this.f10200a;
        if (topProxyLayout != null) {
            topProxyLayout.mo15259a();
        }
    }

    /* renamed from: e */
    public void m14851e() {
        TopProxyLayout topProxyLayout = this.f10200a;
        if (topProxyLayout != null) {
            topProxyLayout.mo15261b();
        }
    }

    /* renamed from: f */
    public void m14853f() {
        TopProxyLayout topProxyLayout = this.f10200a;
        if (topProxyLayout != null) {
            topProxyLayout.mo15262c();
        }
    }

    /* renamed from: a */
    public void m14840a(InterfaceC2826b interfaceC2826b) {
        TopProxyLayout topProxyLayout = this.f10200a;
        if (topProxyLayout != null) {
            topProxyLayout.setListener(interfaceC2826b);
        }
    }

    /* renamed from: a */
    public void m14839a(InterfaceC2219d interfaceC2219d) {
        this.f10201b = interfaceC2219d;
    }

    /* renamed from: a */
    public void m14838a(int i2) {
        TopProxyLayout topProxyLayout = this.f10200a;
        if (topProxyLayout == null || !(topProxyLayout.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        ((ViewGroup.MarginLayoutParams) this.f10200a.getLayoutParams()).topMargin = i2 - C3165ad.m18372b(this.f10202c, 20.0f);
    }

    /* renamed from: b */
    public void m14845b(int i2) {
        View findViewById;
        TopProxyLayout topProxyLayout = this.f10200a;
        if (topProxyLayout == null || topProxyLayout.getITopLayout() == null || i2 == 0 || (findViewById = this.f10200a.getITopLayout().findViewById(520093713)) == null || !(findViewById.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) || findViewById.getWidth() <= 0 || findViewById.getVisibility() != 0) {
            return;
        }
        int[] iArr = new int[2];
        findViewById.getLocationOnScreen(iArr);
        int width = i2 - (iArr[0] + findViewById.getWidth());
        if (width < C3165ad.m18372b(this.f10202c, 16.0f)) {
            ((ViewGroup.MarginLayoutParams) findViewById.getLayoutParams()).rightMargin += C3165ad.m18372b(this.f10202c, 16.0f) - width;
            findViewById.requestLayout();
        }
    }
}
