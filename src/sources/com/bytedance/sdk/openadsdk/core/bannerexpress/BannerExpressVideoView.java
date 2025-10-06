package com.bytedance.sdk.openadsdk.core.bannerexpress;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressVideoView;
import com.bytedance.sdk.openadsdk.multipro.p275b.C3137a;
import com.bytedance.sdk.openadsdk.utils.C3165ad;

/* loaded from: classes2.dex */
public class BannerExpressVideoView extends BannerExpressView {
    public BannerExpressVideoView(Context context, AbstractC2944q abstractC2944q, AdSlot adSlot) {
        super(context, abstractC2944q, adSlot);
    }

    @Override // com.bytedance.sdk.openadsdk.core.bannerexpress.BannerExpressView
    /* renamed from: a */
    protected void mo15524a() {
        this.f10868b = new NativeExpressVideoView(this.f10867a, this.f10870d, this.f10871e, this.f10875i);
        addView(this.f10868b, new ViewGroup.LayoutParams(-1, -1));
        if (this.f10872f != null) {
            setExpressInteractionListener(this.f10872f);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.bannerexpress.BannerExpressView
    /* renamed from: a */
    public void mo15525a(AbstractC2944q abstractC2944q, AdSlot adSlot) {
        this.f10869c = new NativeExpressVideoView(this.f10867a, abstractC2944q, adSlot, this.f10875i);
        this.f10869c.setExpressInteractionListener(new PAGBannerAdWrapperListener() { // from class: com.bytedance.sdk.openadsdk.core.bannerexpress.BannerExpressVideoView.1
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
            public void onAdClicked(View view, int i2) {
                if (BannerExpressVideoView.this.f10872f != null) {
                    BannerExpressVideoView.this.f10872f.onAdClicked(BannerExpressVideoView.this, i2);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener
            public void onRenderSuccess(View view, float f2, float f3) {
                BannerExpressVideoView.this.m15530a(f2, f3);
                BannerExpressVideoView.this.m15534e();
            }
        });
        C3165ad.m18358a((View) this.f10869c, 8);
        addView(this.f10869c, new ViewGroup.LayoutParams(-1, -1));
    }

    public C3137a getVideoModel() {
        if (this.f10868b != null) {
            return ((NativeExpressVideoView) this.f10868b).getVideoModel();
        }
        return null;
    }
}
