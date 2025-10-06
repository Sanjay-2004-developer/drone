package com.bytedance.sdk.openadsdk.component;

import android.app.Activity;
import android.util.Log;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.p164b.InterfaceC2151c;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.component.p229a.C2764b;
import com.bytedance.sdk.openadsdk.component.p236h.C2780a;
import com.bytedance.sdk.openadsdk.component.view.OpenScreenAdBackupView;
import com.bytedance.sdk.openadsdk.component.view.PAGAppOpenAdExpressView;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.nativeexpress.C2974f;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.p251a.C2968a;
import com.bytedance.sdk.openadsdk.core.p240b.C2857b;
import com.ironsource.sdk.constants.C7198a;

/* compiled from: AppOpenAdExpressManager.java */
/* renamed from: com.bytedance.sdk.openadsdk.component.b */
/* loaded from: classes2.dex */
public class C2765b extends C2767c {

    /* renamed from: j */
    private PAGAppOpenAdExpressView f9920j;

    /* renamed from: k */
    private boolean f9921k;

    public C2765b(Activity activity, AbstractC2944q abstractC2944q, FrameLayout frameLayout, C2762a c2762a, int i2, boolean z, C2780a c2780a) {
        super(activity, abstractC2944q, frameLayout, c2762a, i2, z, c2780a);
    }

    @Override // com.bytedance.sdk.openadsdk.component.C2767c
    /* renamed from: a */
    public void mo14574a(ViewGroup viewGroup) {
        AbstractC2944q.a mo16232I;
        Pair<Float, Float> m16608a = C2968a.m16608a(this.f9933a.getWindow(), this.f9939g);
        AdSlot build = new AdSlot.Builder().setCodeId(String.valueOf(this.f9934b.mo16300aZ())).setExpressViewAcceptedSize(((Float) m16608a.first).floatValue(), ((Float) m16608a.second).floatValue()).build();
        if (C2528l.m13488d() && (mo16232I = this.f9934b.mo16232I()) != null) {
            C2528l.m13473a("AppOpenAdExpressManager", "open_ad", "tryDynamicNative: id is " + mo16232I.m16442e());
        }
        PAGAppOpenAdExpressView pAGAppOpenAdExpressView = new PAGAppOpenAdExpressView(this.f9933a, this.f9934b, build, "open_ad");
        this.f9920j = pAGAppOpenAdExpressView;
        pAGAppOpenAdExpressView.setTopListener(this.f9937e);
        this.f9920j.setExpressVideoListenerProxy(this.f9937e);
        this.f9920j.setExpressInteractionListener(new PAGBannerAdWrapperListener() { // from class: com.bytedance.sdk.openadsdk.component.b.1
            @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener
            public void onAdClicked(View view, int i2) {
            }

            @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener
            public void onAdDismissed() {
            }

            @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener
            public void onAdShow(View view, int i2) {
            }

            @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener
            public void onRenderFail(View view, String str, int i2) {
                C2765b.this.f9937e.mo13738d();
            }

            @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener
            public void onRenderSuccess(View view, float f2, float f3) {
                if (C2765b.this.f9920j.m16604n()) {
                    C2765b.this.f9921k = true;
                    C2765b c2765b = C2765b.this;
                    C2765b.super.mo14574a((ViewGroup) c2765b.f9936d);
                    C2765b.super.mo14572a();
                    C2765b.super.mo14575b();
                    return;
                }
                if (C2765b.this.f9934b.mo16351br()) {
                    C2765b.this.f9937e.mo13737c();
                    return;
                }
                if (C2765b.this.f9935c) {
                    C2765b c2765b2 = C2765b.this;
                    if (c2765b2.m14594a(c2765b2.f9920j.getVideoFrameLayout())) {
                        C2765b.this.f9937e.mo13737c();
                        return;
                    } else {
                        C2765b.this.f9937e.mo13738d();
                        return;
                    }
                }
                C2765b.this.f9937e.mo13737c();
            }
        });
        this.f9934b.mo16377h(1);
        this.f9936d.addView(this.f9920j, new FrameLayout.LayoutParams(-1, -1));
    }

    @Override // com.bytedance.sdk.openadsdk.component.C2767c
    /* renamed from: a */
    public void mo14572a() {
        this.f9920j.setClickListener(C2764b.m14563a(this.f9934b, this.f9933a, this.f9941i, this.f9920j));
        C2974f m14566b = C2764b.m14566b(this.f9934b, this.f9933a, this.f9941i, this.f9920j);
        this.f9920j.setClickCreativeListener(m14566b);
        m14566b.m15483a(new C2857b.a() { // from class: com.bytedance.sdk.openadsdk.component.b.2
            @Override // com.bytedance.sdk.openadsdk.core.p240b.C2857b.a
            /* renamed from: a */
            public void mo14578a(View view, int i2) {
                C2765b.this.f9937e.mo13739e();
            }
        });
        this.f9920j.setBackupListener(new InterfaceC2151c() { // from class: com.bytedance.sdk.openadsdk.component.b.3
            @Override // com.bytedance.sdk.component.adexpress.p164b.InterfaceC2151c
            /* renamed from: a */
            public boolean mo11420a(ViewGroup viewGroup, int i2) {
                C2528l.m13473a("AppOpenAdExpressManager", "open_ad", "isUseBackup() called with: view = [" + viewGroup + "], errCode = [" + i2 + C7198a.i.f17669e);
                try {
                    ((NativeExpressView) viewGroup).m16603m();
                    new OpenScreenAdBackupView(C2765b.this.f9933a).m15397a((NativeExpressView) C2765b.this.f9920j);
                    return true;
                } catch (Exception e2) {
                    Log.e("AppOpenAdExpressManager", "", e2);
                    return false;
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.component.C2767c
    /* renamed from: b */
    public void mo14575b() {
        this.f9920j.m16600j();
    }

    @Override // com.bytedance.sdk.openadsdk.component.C2767c
    /* renamed from: a */
    public void mo14573a(int i2, int i3, boolean z) {
        if (this.f9921k) {
            super.mo14573a(i2, i3, z);
        } else {
            this.f9920j.mo12046a(String.valueOf(i2), i3, 0, z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.C2767c
    /* renamed from: c */
    public void mo14576c() {
        super.mo14576c();
        PAGAppOpenAdExpressView pAGAppOpenAdExpressView = this.f9920j;
        if (pAGAppOpenAdExpressView != null) {
            pAGAppOpenAdExpressView.m16602l();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.C2767c
    /* renamed from: d */
    public int mo14577d() {
        return this.f9920j.getDynamicShowType();
    }
}
