package com.bytedance.sdk.openadsdk.core.bannerexpress;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.C2922h;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;
import com.bytedance.sdk.openadsdk.utils.C3165ad;
import com.bytedance.sdk.openadsdk.utils.C3168c;

/* loaded from: classes2.dex */
public class BannerExpressView extends PAGFrameLayout {

    /* renamed from: a */
    protected final Context f10867a;

    /* renamed from: b */
    protected NativeExpressView f10868b;

    /* renamed from: c */
    protected NativeExpressView f10869c;

    /* renamed from: d */
    protected AbstractC2944q f10870d;

    /* renamed from: e */
    protected AdSlot f10871e;

    /* renamed from: f */
    protected PAGBannerAdWrapperListener f10872f;

    /* renamed from: g */
    protected int f10873g;

    /* renamed from: h */
    protected boolean f10874h;

    /* renamed from: i */
    protected String f10875i;

    public BannerExpressView(Context context, AbstractC2944q abstractC2944q, AdSlot adSlot) {
        super(context);
        this.f10875i = "banner_ad";
        this.f10867a = context;
        this.f10870d = abstractC2944q;
        this.f10871e = adSlot;
        mo15524a();
        AdSlot adSlot2 = this.f10871e;
        if (adSlot2 != null) {
            m15530a(adSlot2.getExpressViewAcceptedWidth(), this.f10871e.getExpressViewAcceptedHeight());
        }
    }

    /* renamed from: a */
    protected void mo15524a() {
        NativeExpressView nativeExpressView = new NativeExpressView(this.f10867a, this.f10870d, this.f10871e, this.f10875i);
        this.f10868b = nativeExpressView;
        addView(nativeExpressView, new ViewGroup.LayoutParams(-1, -1));
        PAGBannerAdWrapperListener pAGBannerAdWrapperListener = this.f10872f;
        if (pAGBannerAdWrapperListener != null) {
            setExpressInteractionListener(pAGBannerAdWrapperListener);
        }
    }

    /* renamed from: a */
    public void mo15525a(AbstractC2944q abstractC2944q, AdSlot adSlot) {
        NativeExpressView nativeExpressView = new NativeExpressView(this.f10867a, abstractC2944q, adSlot, this.f10875i);
        this.f10869c = nativeExpressView;
        nativeExpressView.setExpressInteractionListener(new PAGBannerAdWrapperListener() { // from class: com.bytedance.sdk.openadsdk.core.bannerexpress.BannerExpressView.1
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
                if (BannerExpressView.this.f10872f != null) {
                    BannerExpressView.this.f10872f.onAdClicked(BannerExpressView.this, i2);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener
            public void onRenderSuccess(View view, float f2, float f3) {
                BannerExpressView.this.m15530a(f2, f3);
                if (BannerExpressView.this.f10869c != null) {
                    BannerExpressView.this.f10869c.setSoundMute(true);
                }
                BannerExpressView.this.m15534e();
            }
        });
        C3165ad.m18358a((View) this.f10869c, 8);
        addView(this.f10869c, new ViewGroup.LayoutParams(-1, -1));
    }

    public void setExpressInteractionListener(PAGBannerAdWrapperListener pAGBannerAdWrapperListener) {
        this.f10872f = pAGBannerAdWrapperListener;
        NativeExpressView nativeExpressView = this.f10868b;
        if (nativeExpressView != null) {
            nativeExpressView.setExpressInteractionListener(new PAGBannerAdWrapperListener() { // from class: com.bytedance.sdk.openadsdk.core.bannerexpress.BannerExpressView.2
                @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener
                public void onAdDismissed() {
                }

                @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener
                public void onAdShow(View view, int i2) {
                }

                @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener
                public void onAdClicked(View view, int i2) {
                    if (BannerExpressView.this.f10872f != null) {
                        BannerExpressView.this.f10872f.onAdClicked(BannerExpressView.this, i2);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener
                public void onRenderFail(View view, String str, int i2) {
                    if (BannerExpressView.this.f10872f != null) {
                        BannerExpressView.this.f10872f.onRenderFail(BannerExpressView.this, str, i2);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener
                public void onRenderSuccess(View view, float f2, float f3) {
                    if (BannerExpressView.this.f10868b != null) {
                        BannerExpressView.this.f10868b.setSoundMute(true);
                    }
                    BannerExpressView.this.m15530a(f2, f3);
                    if (BannerExpressView.this.f10872f != null) {
                        BannerExpressView.this.f10872f.onRenderSuccess(BannerExpressView.this, f2, f3);
                    }
                }
            });
        }
    }

    /* renamed from: a */
    protected void m15530a(float f2, float f3) {
        int m18372b = C3165ad.m18372b(this.f10867a, f2);
        int m18372b2 = C3165ad.m18372b(this.f10867a, f3);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(m18372b, m18372b2);
        }
        layoutParams.width = m18372b;
        layoutParams.height = m18372b2;
        setLayoutParams(layoutParams);
    }

    /* renamed from: b */
    public void m15531b() {
        NativeExpressView nativeExpressView = this.f10868b;
        if (nativeExpressView != null) {
            nativeExpressView.m16600j();
        }
    }

    /* renamed from: c */
    public void m15532c() {
        if (this.f10868b != null) {
            C2922h.m15900b().m15925d(this.f10868b.getClosedListenerKey());
            removeView(this.f10868b);
            this.f10868b.m16602l();
            this.f10868b = null;
        }
        if (this.f10869c != null) {
            C2922h.m15900b().m15925d(this.f10869c.getClosedListenerKey());
            removeView(this.f10869c);
            this.f10869c.m16602l();
            this.f10869c = null;
        }
        C2922h.m15900b().m15945u();
    }

    public NativeExpressView getCurView() {
        return this.f10868b;
    }

    public NativeExpressView getNextView() {
        return this.f10869c;
    }

    public void setDuration(int i2) {
        this.f10873g = i2;
    }

    /* renamed from: a */
    private ObjectAnimator m15526a(NativeExpressView nativeExpressView) {
        return ObjectAnimator.ofFloat(nativeExpressView, "translationX", 0.0f, -getWidth());
    }

    /* renamed from: b */
    private ObjectAnimator m15528b(NativeExpressView nativeExpressView) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(nativeExpressView, "translationX", getWidth(), 0.0f);
        ofFloat.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.openadsdk.core.bannerexpress.BannerExpressView.3
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                BannerExpressView.this.f10874h = false;
                BannerExpressView.this.m15529g();
            }
        });
        return ofFloat;
    }

    /* renamed from: d */
    public void m15533d() {
        NativeExpressView nativeExpressView = this.f10869c;
        if (nativeExpressView != null) {
            nativeExpressView.m16600j();
        }
    }

    /* renamed from: e */
    protected void m15534e() {
        try {
            if (this.f10874h || this.f10869c == null) {
                return;
            }
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.play(m15526a(this.f10868b)).with(m15528b(this.f10869c));
            animatorSet.setDuration(this.f10873g).start();
            C3165ad.m18358a((View) this.f10869c, 0);
            this.f10874h = true;
        } catch (Throwable th) {
            C2528l.m13490e("BannerExpressView", th.getMessage());
        }
    }

    /* renamed from: f */
    public boolean m15535f() {
        return this.f10869c != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m15529g() {
        NativeExpressView nativeExpressView = this.f10868b;
        this.f10868b = this.f10869c;
        this.f10869c = nativeExpressView;
        if (nativeExpressView != null) {
            removeView(nativeExpressView);
            this.f10869c.m16602l();
            this.f10869c = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f10868b == null) {
            mo15524a();
        }
        C3168c.m18411a(this, this.f10870d);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }
}
