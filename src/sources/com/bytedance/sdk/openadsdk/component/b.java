package com.bytedance.sdk.openadsdk.component;

import android.app.Activity;
import android.util.Log;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.component.view.OpenScreenAdBackupView;
import com.bytedance.sdk.openadsdk.component.view.PAGAppOpenAdExpressView;
import com.bytedance.sdk.openadsdk.core.b.b;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;
import com.ironsource.sdk.constants.a;

/* compiled from: AppOpenAdExpressManager.java */
/* loaded from: classes2.dex */
public class b extends c {

    /* renamed from: j, reason: collision with root package name */
    private PAGAppOpenAdExpressView f5074j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f5075k;

    public b(Activity activity, q qVar, FrameLayout frameLayout, a aVar, int i2, boolean z, com.bytedance.sdk.openadsdk.component.h.a aVar2) {
        super(activity, qVar, frameLayout, aVar, i2, z, aVar2);
    }

    @Override // com.bytedance.sdk.openadsdk.component.c
    public void a(ViewGroup viewGroup) {
        q.a I;
        Pair<Float, Float> a2 = com.bytedance.sdk.openadsdk.core.nativeexpress.a.a.a(this.f5086a.getWindow(), this.f5092g);
        AdSlot build = new AdSlot.Builder().setCodeId(String.valueOf(this.f5087b.aZ())).setExpressViewAcceptedSize(((Float) a2.first).floatValue(), ((Float) a2.second).floatValue()).build();
        if (l.d() && (I = this.f5087b.I()) != null) {
            l.a("AppOpenAdExpressManager", "open_ad", "tryDynamicNative: id is " + I.e());
        }
        PAGAppOpenAdExpressView pAGAppOpenAdExpressView = new PAGAppOpenAdExpressView(this.f5086a, this.f5087b, build, "open_ad");
        this.f5074j = pAGAppOpenAdExpressView;
        pAGAppOpenAdExpressView.setTopListener(this.f5090e);
        this.f5074j.setExpressVideoListenerProxy(this.f5090e);
        this.f5074j.setExpressInteractionListener(new PAGBannerAdWrapperListener() { // from class: com.bytedance.sdk.openadsdk.component.b.1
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
                b.this.f5090e.d();
            }

            @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener
            public void onRenderSuccess(View view, float f2, float f3) {
                if (b.this.f5074j.n()) {
                    b.this.f5075k = true;
                    b bVar = b.this;
                    b.super.a((ViewGroup) bVar.f5089d);
                    b.super.a();
                    b.super.b();
                    return;
                }
                if (b.this.f5087b.br()) {
                    b.this.f5090e.c();
                    return;
                }
                if (b.this.f5088c) {
                    b bVar2 = b.this;
                    if (bVar2.a(bVar2.f5074j.getVideoFrameLayout())) {
                        b.this.f5090e.c();
                        return;
                    } else {
                        b.this.f5090e.d();
                        return;
                    }
                }
                b.this.f5090e.c();
            }
        });
        this.f5087b.h(1);
        this.f5089d.addView(this.f5074j, new FrameLayout.LayoutParams(-1, -1));
    }

    @Override // com.bytedance.sdk.openadsdk.component.c
    public void a() {
        this.f5074j.setClickListener(com.bytedance.sdk.openadsdk.component.a.b.a(this.f5087b, this.f5086a, this.f5094i, this.f5074j));
        com.bytedance.sdk.openadsdk.core.nativeexpress.f b2 = com.bytedance.sdk.openadsdk.component.a.b.b(this.f5087b, this.f5086a, this.f5094i, this.f5074j);
        this.f5074j.setClickCreativeListener(b2);
        b2.a(new b.a() { // from class: com.bytedance.sdk.openadsdk.component.b.2
            @Override // com.bytedance.sdk.openadsdk.core.b.b.a
            public void a(View view, int i2) {
                b.this.f5090e.e();
            }
        });
        this.f5074j.setBackupListener(new com.bytedance.sdk.component.adexpress.b.c() { // from class: com.bytedance.sdk.openadsdk.component.b.3
            @Override // com.bytedance.sdk.component.adexpress.b.c
            public boolean a(ViewGroup viewGroup, int i2) {
                l.a("AppOpenAdExpressManager", "open_ad", "isUseBackup() called with: view = [" + viewGroup + "], errCode = [" + i2 + a.i.f11176e);
                try {
                    ((NativeExpressView) viewGroup).m();
                    new OpenScreenAdBackupView(b.this.f5086a).a((NativeExpressView) b.this.f5074j);
                    return true;
                } catch (Exception e2) {
                    Log.e("AppOpenAdExpressManager", "", e2);
                    return false;
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.component.c
    public void b() {
        this.f5074j.j();
    }

    @Override // com.bytedance.sdk.openadsdk.component.c
    public void a(int i2, int i3, boolean z) {
        if (this.f5075k) {
            super.a(i2, i3, z);
        } else {
            this.f5074j.a(String.valueOf(i2), i3, 0, z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.c
    public void c() {
        super.c();
        PAGAppOpenAdExpressView pAGAppOpenAdExpressView = this.f5074j;
        if (pAGAppOpenAdExpressView != null) {
            pAGAppOpenAdExpressView.l();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.c
    public int d() {
        return this.f5074j.getDynamicShowType();
    }
}
