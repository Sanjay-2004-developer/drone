package com.bytedance.sdk.openadsdk.apiImpl.feed.feedexpress;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.component.adexpress.b.c;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView;
import com.bytedance.sdk.openadsdk.apiImpl.feed.h;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressVideoView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;
import com.bytedance.sdk.openadsdk.utils.ad;

/* compiled from: PAGFeedExpressView.java */
/* loaded from: classes2.dex */
public class b extends h {

    /* renamed from: h, reason: collision with root package name */
    protected final Context f4555h;

    /* renamed from: i, reason: collision with root package name */
    protected AdSlot f4556i;

    /* renamed from: j, reason: collision with root package name */
    protected NativeExpressView f4557j;

    /* renamed from: k, reason: collision with root package name */
    protected String f4558k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f4559l;

    public b(Context context, q qVar, AdSlot adSlot) {
        super(context, qVar, 5, true);
        this.f4558k = "embeded_ad";
        this.f4559l = false;
        this.f4568b.h(1);
        this.f4570d.a(this);
        this.f4555h = context;
        this.f4556i = adSlot;
        a();
        b();
    }

    protected void a() {
        this.f4557j = new NativeExpressView(this.f4555h, this.f4568b, this.f4556i, this.f4558k);
        c();
    }

    private void b() {
        NativeExpressView nativeExpressView = this.f4557j;
        if (nativeExpressView != null) {
            nativeExpressView.setBackupListener(new c() { // from class: com.bytedance.sdk.openadsdk.apiImpl.feed.feedexpress.b.1
                @Override // com.bytedance.sdk.component.adexpress.b.c
                public boolean a(ViewGroup viewGroup, int i2) {
                    PAGFeedExpressBackupView pAGFeedExpressBackupView = new PAGFeedExpressBackupView(b.this.f4557j.getContext());
                    pAGFeedExpressBackupView.setExtraFuncationHelper(b.this.f4570d);
                    pAGFeedExpressBackupView.a(b.this.f4557j);
                    return true;
                }
            });
        }
    }

    protected void c() {
        NativeExpressView nativeExpressView = this.f4557j;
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
                    if (!b.this.f4557j.n()) {
                        b.this.a(f2, f3);
                        if (b.this.f4559l) {
                            b.this.f4557j.i();
                            return;
                        }
                        return;
                    }
                    com.bytedance.sdk.openadsdk.apiImpl.feed.b bVar = new com.bytedance.sdk.openadsdk.apiImpl.feed.b(b.this.f4555h, b.this.f4568b, 5, b.this.f4556i, b.this.f4570d, b.this.f4567a);
                    b bVar2 = b.this;
                    if (bVar2 instanceof a) {
                        bVar.a(((NativeExpressVideoView) bVar2.d()).getVideoAdListener());
                    }
                    b.this.f4570d.a((com.bytedance.sdk.openadsdk.core.b.a) b.this.f4557j.getClickCreativeListener());
                    PAGMediaView i2 = b.this.f4570d.i();
                    if (i2 == null) {
                        i2 = new PAGMediaView(b.this.f4555h);
                    }
                    b.this.f4557j.addView(i2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(float f2, float f3) {
        int b2 = ad.b(this.f4555h, f2);
        int b3 = ad.b(this.f4555h, f3);
        ViewGroup.LayoutParams layoutParams = this.f4557j.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(b2, b3);
        }
        layoutParams.width = b2;
        layoutParams.height = b3;
        this.f4557j.setLayoutParams(layoutParams);
    }

    public NativeExpressView d() {
        return this.f4557j;
    }

    public void a(boolean z) {
        this.f4559l = z;
    }

    public void e() {
        NativeExpressView nativeExpressView = this.f4557j;
        if (nativeExpressView != null) {
            nativeExpressView.j();
        }
    }
}
