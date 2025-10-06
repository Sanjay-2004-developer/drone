package com.bytedance.sdk.openadsdk.api.nativeAd;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.openadsdk.apiImpl.feed.C2676a;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.p240b.C2856a;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView;
import com.bytedance.sdk.openadsdk.utils.C3168c;

/* loaded from: classes2.dex */
public class PAGVideoMediaView extends PAGMediaView implements C2856a.a {

    /* renamed from: b */
    private NativeVideoTsView f9298b;

    /* renamed from: c */
    private final C2676a f9299c;

    /* renamed from: d */
    private AbstractC2944q f9300d;

    public PAGVideoMediaView(Context context, View view, C2676a c2676a) {
        super(context);
        m14013a(view);
        this.f9299c = c2676a;
    }

    /* renamed from: a */
    private void m14013a(View view) {
        if (view instanceof NativeVideoTsView) {
            NativeVideoTsView nativeVideoTsView = (NativeVideoTsView) view;
            this.f9298b = nativeVideoTsView;
            addView(nativeVideoTsView, -1, -1);
        }
    }

    /* renamed from: a */
    private void m14012a() {
        NativeVideoTsView nativeVideoTsView = this.f9298b;
        if (nativeVideoTsView != null) {
            nativeVideoTsView.m17229n();
        }
    }

    /* renamed from: b */
    private boolean m14014b() {
        NativeVideoTsView nativeVideoTsView = this.f9298b;
        if (nativeVideoTsView != null) {
            return nativeVideoTsView.m17227l();
        }
        return false;
    }

    public void handleInterruptVideo() {
        if (m14014b()) {
            return;
        }
        m14012a();
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView
    public void setVideoAdListener(final PAGVideoAdListener pAGVideoAdListener) {
        C2676a c2676a = this.f9299c;
        if (c2676a == null) {
            return;
        }
        c2676a.m14044a(new PAGVideoAdListener() { // from class: com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoMediaView.1
            @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoAdListener
            public void onVideoAdPlay() {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoAdPlay();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoAdListener
            public void onVideoAdPaused() {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoAdPaused();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoAdListener
            public void onVideoAdComplete() {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoAdComplete();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoAdListener
            public void onVideoError() {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoError();
                }
            }
        });
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        super.setOnClickListener(onClickListener);
        if (onClickListener instanceof C2856a) {
            ((C2856a) onClickListener).m15467a((C2856a.a) this);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView
    public void close() {
        NativeVideoTsView nativeVideoTsView = this.f9298b;
        if (nativeVideoTsView != null) {
            nativeVideoTsView.m17230o();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.p240b.C2856a.a
    public long getVideoProgress() {
        NativeVideoTsView nativeVideoTsView = this.f9298b;
        if (nativeVideoTsView == null || nativeVideoTsView.getNativeVideoController() == null) {
            return 0L;
        }
        return this.f9298b.getNativeVideoController().mo10653e();
    }

    public void setMaterialMeta(AbstractC2944q abstractC2944q) {
        this.f9300d = abstractC2944q;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        C3168c.m18411a(this, this.f9300d);
    }
}
