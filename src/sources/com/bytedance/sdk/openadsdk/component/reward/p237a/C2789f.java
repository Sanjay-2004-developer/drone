package com.bytedance.sdk.openadsdk.component.reward.p237a;

import android.util.SparseArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.component.reward.p238b.AbstractC2800b;
import com.bytedance.sdk.openadsdk.component.reward.p238b.C2803e;
import com.bytedance.sdk.openadsdk.core.model.C2947t;
import com.bytedance.sdk.openadsdk.core.nativeexpress.C2974f;
import com.bytedance.sdk.openadsdk.core.nativeexpress.C2975g;
import com.bytedance.sdk.openadsdk.core.nativeexpress.InterfaceC2980l;
import com.bytedance.sdk.openadsdk.core.p240b.AbstractViewOnClickListenerC2858c;
import com.bytedance.sdk.openadsdk.core.video.p254c.InterfaceC3015b;
import com.bytedance.sdk.openadsdk.utils.C3164ac;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.sdk.constants.C7198a;
import java.util.Arrays;
import java.util.HashMap;

/* compiled from: RewardFullExpressManager.java */
/* renamed from: com.bytedance.sdk.openadsdk.component.reward.a.f */
/* loaded from: classes2.dex */
public class C2789f {

    /* renamed from: a */
    private final C2784a f10133a;

    public C2789f(C2784a c2784a) {
        this.f10133a = c2784a;
    }

    /* renamed from: a */
    public void m14748a(float[] fArr, final InterfaceC3015b interfaceC3015b, final AbstractC2800b abstractC2800b) {
        FrameLayout.LayoutParams layoutParams;
        C2528l.m13477b("TTAD.RFExpressM", "initExpressView() called with: size = [" + Arrays.toString(fArr) + C7198a.i.f17669e);
        this.f10133a.f10078J.m15337a(new AdSlot.Builder().setCodeId(String.valueOf(this.f10133a.f10094a.mo16300aZ())).setExpressViewAcceptedSize(fArr[0], fArr[1]).build());
        if (this.f10133a.f10086R != null && this.f10133a.f10078J != null) {
            this.f10133a.f10086R.m14839a(this.f10133a.f10078J.m15336a());
        }
        this.f10133a.f10078J.m15340a(new InterfaceC2980l() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.f.1
            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.InterfaceC2980l
            /* renamed from: a */
            public void mo14751a(boolean z) {
                if (C2789f.this.f10133a.f10097d != z) {
                    C2789f.this.f10133a.f10086R.m14851e();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.InterfaceC2980l
            /* renamed from: a */
            public void mo14749a() {
                C2789f.this.f10133a.f10086R.m14849d();
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.InterfaceC2980l
            /* renamed from: b */
            public void mo14752b() {
                if (C2789f.this.f10133a.f10088T == null || C2789f.this.f10133a.f10088T.m15381j() == null) {
                    return;
                }
                C2789f.this.f10133a.f10088T.m15381j().performClick();
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.InterfaceC2980l
            /* renamed from: a */
            public void mo14750a(int i2) {
                if (i2 != 1) {
                    if (i2 == 2) {
                        C2789f.this.f10133a.f10075G.m14919y();
                        return;
                    }
                    if (i2 == 3) {
                        C2789f.this.f10133a.f10075G.m14884a(interfaceC3015b);
                        return;
                    } else if (i2 == 4) {
                        C2789f.this.f10133a.f10075G.m14906l();
                        return;
                    } else if (i2 != 5) {
                        return;
                    }
                }
                if (C2789f.this.f10133a.f10075G.m14893b() || C2789f.this.f10133a.f10075G.m14897d()) {
                    return;
                }
                interfaceC3015b.mo13783a(0L, false);
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.InterfaceC2980l
            /* renamed from: c */
            public long mo14754c() {
                return C2789f.this.f10133a.f10075G.m14902h();
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.InterfaceC2980l
            /* renamed from: d */
            public int mo14755d() {
                if (C2789f.this.f10133a.f10078J.m15344c()) {
                    return 4;
                }
                if (C2789f.this.f10133a.f10078J.m15345d()) {
                    return 5;
                }
                if (C2789f.this.f10133a.f10075G.m14899e()) {
                    return 1;
                }
                if (C2789f.this.f10133a.f10075G.m14893b()) {
                    return 2;
                }
                C2789f.this.f10133a.f10075G.m14897d();
                return 3;
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.InterfaceC2980l
            /* renamed from: e */
            public void mo14756e() {
                C2789f.this.f10133a.f10082N.m14728a(abstractC2800b);
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.InterfaceC2980l
            /* renamed from: b */
            public void mo14753b(int i2) {
                C2789f.this.f10133a.f10101h = i2;
            }
        });
        this.f10133a.f10078J.m15338a(new PAGBannerAdWrapperListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.f.2
            @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener
            public void onAdDismissed() {
            }

            @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener
            public void onAdShow(View view, int i2) {
            }

            @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener
            public void onAdClicked(View view, int i2) {
                if (C2789f.this.f10133a == null || C2789f.this.f10133a.f10094a == null || !C2789f.this.f10133a.f10094a.mo16322av()) {
                    return;
                }
                interfaceC3015b.onRewardBarClick(view);
            }

            @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener
            public void onRenderFail(View view, String str, int i2) {
                if (!C2789f.this.f10133a.f10094a.mo16337bd()) {
                    C2789f.this.f10133a.f10085Q.m14990a(true);
                    C2789f.this.f10133a.f10085Q.m15001e();
                }
                C2528l.m13477b("TTAD.RFExpressM", "onRenderFail、、、code:" + i2);
                C2789f.this.f10133a.f10078J.m15346e().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.f.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        abstractC2800b.m15069a(false, false, false, 90);
                    }
                });
                C2789f.this.f10133a.f10088T.m15384m();
            }

            @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener
            public void onRenderSuccess(View view, float f2, float f3) {
                if (C2947t.m16469k(C2789f.this.f10133a.f10094a)) {
                    return;
                }
                if (!C2789f.this.f10133a.f10094a.mo16337bd()) {
                    if (!C2789f.this.f10133a.f10078J.m15349h()) {
                        C2789f.this.f10133a.f10075G.m14898e(true);
                    } else {
                        abstractC2800b.m15053a(true);
                        C2789f.this.f10133a.f10075G.m14898e(false);
                    }
                    C2789f.this.f10133a.f10088T.m15368b(8);
                    C2789f.this.f10133a.f10085Q.m14990a(true);
                    C2789f.this.f10133a.f10085Q.m15001e();
                    if (C2789f.this.f10133a.f10078J.m15349h()) {
                        C2789f.this.f10133a.f10078J.m15342b().setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
                        abstractC2800b.mo15066a(C2789f.this.f10133a.f10088T.m15376f());
                    } else if (C2789f.this.f10133a.f10094a.mo16236K() != null && abstractC2800b.m15054a()) {
                        C2789f.this.f10133a.f10102i = true;
                    }
                }
                abstractC2800b.mo15092z();
                if (abstractC2800b instanceof C2803e) {
                    C2803e.m15101a(C2789f.this.f10133a.f10094a, C2789f.this.f10133a.f10078J.m15349h(), C2789f.this.f10133a.f10100g);
                    if (!C2789f.this.f10133a.f10078J.m15349h()) {
                        C2789f.this.f10133a.f10090V.mo13760g();
                    }
                }
                C2789f.this.f10133a.f10088T.m15384m();
            }
        });
        C2975g c2975g = new C2975g(this.f10133a.f10090V, this.f10133a.f10094a, this.f10133a.f10100g, C3164ac.m18271a(this.f10133a.f10100g)) { // from class: com.bytedance.sdk.openadsdk.component.reward.a.f.3
            @Override // com.bytedance.sdk.openadsdk.core.p240b.C2857b, com.bytedance.sdk.openadsdk.core.p240b.AbstractViewOnClickListenerC2858c
            /* renamed from: a */
            public void mo13882a(View view, float f2, float f3, float f4, float f5, SparseArray<AbstractViewOnClickListenerC2858c.a> sparseArray, boolean z) {
                super.mo13882a(view, f2, f3, f4, f5, sparseArray, z);
                interfaceC3015b.onRewardBarClick(view);
            }
        };
        HashMap hashMap = new HashMap();
        if (C2947t.m16469k(this.f10133a.f10094a)) {
            hashMap.put("click_scence", 3);
        } else {
            hashMap.put("click_scence", 1);
        }
        c2975g.m15487a(hashMap);
        C2974f c2974f = new C2974f(this.f10133a.f10090V, this.f10133a.f10094a, this.f10133a.f10100g, C3164ac.m18271a(this.f10133a.f10100g)) { // from class: com.bytedance.sdk.openadsdk.component.reward.a.f.4
            @Override // com.bytedance.sdk.openadsdk.core.p240b.C2856a, com.bytedance.sdk.openadsdk.core.p240b.C2857b, com.bytedance.sdk.openadsdk.core.p240b.AbstractViewOnClickListenerC2858c
            /* renamed from: a */
            public void mo13882a(View view, float f2, float f3, float f4, float f5, SparseArray<AbstractViewOnClickListenerC2858c.a> sparseArray, boolean z) {
                HashMap hashMap2 = new HashMap();
                hashMap2.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(C2789f.this.f10133a.f10075G.m14901g()));
                m15487a(hashMap2);
                super.mo13882a(view, f2, f3, f4, f5, sparseArray, z);
                if (m15489a(view, z)) {
                    interfaceC3015b.onRewardBarClick(view);
                }
            }
        };
        HashMap hashMap2 = new HashMap();
        if (C2947t.m16469k(this.f10133a.f10094a)) {
            hashMap2.put("click_scence", 3);
        } else {
            hashMap2.put("click_scence", 1);
        }
        c2974f.m15487a(hashMap2);
        this.f10133a.f10078J.m15339a(c2975g, c2974f);
        if (this.f10133a.f10094a.mo16337bd()) {
            layoutParams = new FrameLayout.LayoutParams(-1, -1);
        } else {
            layoutParams = new FrameLayout.LayoutParams(-2, -2);
        }
        layoutParams.gravity = 17;
        this.f10133a.f10088T.m15376f().addView(this.f10133a.f10078J.m15336a(), layoutParams);
        if (!this.f10133a.f10078J.m15349h()) {
            abstractC2800b.m15053a(false);
        }
        this.f10133a.f10078J.m15352k();
    }
}
