package com.bytedance.sdk.openadsdk.apiImpl.feed.feedexpress;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.component.adexpress.p164b.InterfaceC2151c;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView;
import com.bytedance.sdk.openadsdk.apiImpl.feed.C2677b;
import com.bytedance.sdk.openadsdk.apiImpl.feed.C2685h;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressVideoView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;
import com.bytedance.sdk.openadsdk.core.p240b.C2856a;
import com.bytedance.sdk.openadsdk.utils.C3165ad;

/* compiled from: PAGFeedExpressView.java */
/* renamed from: com.bytedance.sdk.openadsdk.apiImpl.feed.feedexpress.b */
/* loaded from: classes2.dex */
public class C2683b extends C2685h {

    /* renamed from: h */
    protected final Context f9376h;

    /* renamed from: i */
    protected AdSlot f9377i;

    /* renamed from: j */
    protected NativeExpressView f9378j;

    /* renamed from: k */
    protected String f9379k;

    /* renamed from: l */
    private boolean f9380l;

    public C2683b(Context context, AbstractC2944q abstractC2944q, AdSlot adSlot) {
        super(context, abstractC2944q, 5, true);
        this.f9379k = "embeded_ad";
        this.f9380l = false;
        this.f9389b.mo16377h(1);
        this.f9391d.m14046a(this);
        this.f9376h = context;
        this.f9377i = adSlot;
        mo14089a();
        m14095b();
    }

    /* renamed from: a */
    protected void mo14089a() {
        this.f9378j = new NativeExpressView(this.f9376h, this.f9389b, this.f9377i, this.f9379k);
        m14102c();
    }

    /* renamed from: b */
    private void m14095b() {
        NativeExpressView nativeExpressView = this.f9378j;
        if (nativeExpressView != null) {
            nativeExpressView.setBackupListener(new InterfaceC2151c() { // from class: com.bytedance.sdk.openadsdk.apiImpl.feed.feedexpress.b.1
                @Override // com.bytedance.sdk.component.adexpress.p164b.InterfaceC2151c
                /* renamed from: a */
                public boolean mo11420a(ViewGroup viewGroup, int i2) {
                    PAGFeedExpressBackupView pAGFeedExpressBackupView = new PAGFeedExpressBackupView(C2683b.this.f9378j.getContext());
                    pAGFeedExpressBackupView.setExtraFuncationHelper(C2683b.this.f9391d);
                    pAGFeedExpressBackupView.m14088a(C2683b.this.f9378j);
                    return true;
                }
            });
        }
    }

    /* renamed from: c */
    protected void m14102c() {
        NativeExpressView nativeExpressView = this.f9378j;
        if (nativeExpressView != null) {
            nativeExpressView.setExpressInteractionListener(new PAGBannerAdWrapperListener() { // from class: com.bytedance.sdk.openadsdk.apiImpl.feed.feedexpress.b.2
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
                }

                @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener
                public void onRenderSuccess(View view, float f2, float f3) {
                    if (!C2683b.this.f9378j.m16604n()) {
                        C2683b.this.m14092a(f2, f3);
                        if (C2683b.this.f9380l) {
                            C2683b.this.f9378j.m16599i();
                            return;
                        }
                        return;
                    }
                    C2677b c2677b = new C2677b(C2683b.this.f9376h, C2683b.this.f9389b, 5, C2683b.this.f9377i, C2683b.this.f9391d, C2683b.this.f9388a);
                    C2683b c2683b = C2683b.this;
                    if (c2683b instanceof C2682a) {
                        c2677b.m14074a(((NativeExpressVideoView) c2683b.m14103d()).getVideoAdListener());
                    }
                    C2683b.this.f9391d.m14047a((C2856a) C2683b.this.f9378j.getClickCreativeListener());
                    PAGMediaView m14059i = C2683b.this.f9391d.m14059i();
                    if (m14059i == null) {
                        m14059i = new PAGMediaView(C2683b.this.f9376h);
                    }
                    C2683b.this.f9378j.addView(m14059i);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m14092a(float f2, float f3) {
        int m18372b = C3165ad.m18372b(this.f9376h, f2);
        int m18372b2 = C3165ad.m18372b(this.f9376h, f3);
        ViewGroup.LayoutParams layoutParams = this.f9378j.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(m18372b, m18372b2);
        }
        layoutParams.width = m18372b;
        layoutParams.height = m18372b2;
        this.f9378j.setLayoutParams(layoutParams);
    }

    /* renamed from: d */
    public NativeExpressView m14103d() {
        return this.f9378j;
    }

    /* renamed from: a */
    public void m14101a(boolean z) {
        this.f9380l = z;
    }

    /* renamed from: e */
    public void m14104e() {
        NativeExpressView nativeExpressView = this.f9378j;
        if (nativeExpressView != null) {
            nativeExpressView.m16600j();
        }
    }
}
