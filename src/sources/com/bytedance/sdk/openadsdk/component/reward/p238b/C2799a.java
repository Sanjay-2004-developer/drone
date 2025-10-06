package com.bytedance.sdk.openadsdk.component.reward.p238b;

import android.widget.FrameLayout;
import com.bytedance.sdk.component.utils.HandlerC2540x;
import com.bytedance.sdk.openadsdk.component.reward.p237a.C2784a;
import com.bytedance.sdk.openadsdk.component.reward.p237a.C2793j;
import com.bytedance.sdk.openadsdk.component.reward.p237a.C2795l;
import com.bytedance.sdk.openadsdk.component.reward.p237a.C2796m;
import com.bytedance.sdk.openadsdk.component.reward.view.C2842e;
import com.bytedance.sdk.openadsdk.component.reward.view.FullRewardExpressView;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.model.C2942o;
import com.bytedance.sdk.openadsdk.core.model.C2947t;
import com.bytedance.sdk.openadsdk.core.video.p254c.InterfaceC3015b;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;

/* compiled from: BaseRewardFullAdType.java */
/* renamed from: com.bytedance.sdk.openadsdk.component.reward.b.a */
/* loaded from: classes2.dex */
public class C2799a {

    /* renamed from: a */
    protected C2784a f10343a;

    /* renamed from: b */
    protected AbstractC2944q f10344b;

    /* renamed from: c */
    protected int f10345c;

    /* renamed from: d */
    protected int f10346d;

    /* renamed from: e */
    protected final C2795l f10347e;

    /* renamed from: f */
    protected final C2842e f10348f;

    /* renamed from: g */
    protected final C2796m f10349g;

    /* renamed from: h */
    protected final C2793j f10350h;

    /* renamed from: i */
    protected InterfaceC3015b f10351i;

    /* renamed from: j */
    protected HandlerC2540x f10352j;

    public C2799a(C2784a c2784a) {
        this.f10343a = c2784a;
        this.f10344b = c2784a.f10094a;
        this.f10345c = c2784a.f10105l;
        this.f10346d = c2784a.f10106m;
        this.f10347e = c2784a.f10075G;
        this.f10348f = c2784a.f10088T;
        this.f10349g = c2784a.f10085Q;
        this.f10350h = c2784a.f10086R;
    }

    /* renamed from: a */
    public void mo15052a(InterfaceC3015b interfaceC3015b, HandlerC2540x handlerC2540x) {
        this.f10351i = interfaceC3015b;
        this.f10352j = handlerC2540x;
    }

    /* renamed from: a */
    public boolean m15054a() {
        return this.f10343a.f10094a.mo16320at() || this.f10343a.f10094a.mo16304ad() == 15 || this.f10343a.f10094a.mo16304ad() == 5 || this.f10343a.f10094a.mo16304ad() == 50;
    }

    /* renamed from: a */
    public void m15053a(boolean z) {
        if (this.f10343a.f10114u.get()) {
            return;
        }
        AbstractC2944q abstractC2944q = this.f10344b;
        if (abstractC2944q != null && abstractC2944q.mo16337bd()) {
            this.f10350h.m14848c(false);
            this.f10350h.m14843a(true);
            this.f10343a.f10088T.m15371c(8);
            this.f10343a.f10088T.m15373d(8);
            return;
        }
        if (!z) {
            this.f10350h.m14848c(false);
            this.f10350h.m14843a(false);
            this.f10350h.m14850d(false);
            this.f10343a.f10088T.m15377f(8);
        } else {
            this.f10350h.m14843a(this.f10343a.f10094a.mo16314an());
            if (C2947t.m16469k(this.f10343a.f10094a) || m15054a()) {
                this.f10350h.m14848c(true);
            }
            if (m15054a() || ((this instanceof C2805g) && this.f10343a.f10090V.mo13769p())) {
                this.f10350h.m14850d(true);
            } else {
                this.f10350h.m14853f();
                this.f10343a.f10088T.m15377f(0);
            }
        }
        if (!z) {
            this.f10343a.f10088T.m15371c(4);
            this.f10343a.f10088T.m15373d(8);
        } else if (this.f10343a.f10104k != FullRewardExpressView.f10608a || !m15054a()) {
            this.f10343a.f10088T.m15371c(8);
            this.f10343a.f10088T.m15373d(8);
        } else {
            this.f10343a.f10088T.m15371c(0);
            this.f10343a.f10088T.m15373d(0);
        }
    }

    /* renamed from: b */
    public boolean mo15055b() {
        if (!C2942o.m16150b(this.f10343a.f10094a) || !this.f10343a.f10072D.get()) {
            return (this.f10343a.f10114u.get() || this.f10343a.f10115v.get() || C2947t.m16469k(this.f10343a.f10094a)) ? false : true;
        }
        FrameLayout m15376f = this.f10343a.f10088T.m15376f();
        m15376f.setVisibility(4);
        m15376f.setVisibility(0);
        return false;
    }

    /* renamed from: c */
    protected void m15056c() {
        if (C2947t.m16460b(this.f10343a.f10094a) && DeviceUtils.m18211f() == 0) {
            this.f10343a.f10097d = true;
        }
        this.f10343a.f10086R.m14846b(this.f10343a.f10097d);
    }
}
