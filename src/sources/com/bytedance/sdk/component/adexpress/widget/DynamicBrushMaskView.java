package com.bytedance.sdk.component.adexpress.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.layout.TTDynamicSplashLayoutBrushMaskView;
import com.bytedance.sdk.component.adexpress.p165c.C2170e;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.component.utils.C2535s;

/* loaded from: classes2.dex */
public class DynamicBrushMaskView extends FrameLayout {

    /* renamed from: a */
    private RelativeLayout f7717a;

    /* renamed from: b */
    private BrushMaskView f7718b;

    /* renamed from: c */
    private TextView f7719c;

    /* renamed from: d */
    private Context f7720d;

    /* renamed from: e */
    private ObjectAnimator f7721e;

    /* renamed from: f */
    private ImageView f7722f;

    /* renamed from: g */
    private ImageView f7723g;

    /* renamed from: h */
    private FrameLayout f7724h;

    /* renamed from: i */
    private volatile boolean f7725i;

    /* renamed from: j */
    private volatile boolean f7726j;

    /* renamed from: a */
    public void m12197a() {
    }

    public DynamicBrushMaskView(Context context) {
        super(context);
        this.f7726j = false;
        this.f7720d = context;
        TTDynamicSplashLayoutBrushMaskView tTDynamicSplashLayoutBrushMaskView = new TTDynamicSplashLayoutBrushMaskView(context);
        addView(tTDynamicSplashLayoutBrushMaskView);
        m12190a(tTDynamicSplashLayoutBrushMaskView);
    }

    public void setBrushText(String str) {
        if (this.f7719c == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.f7719c.setText(str);
    }

    /* renamed from: a */
    private void m12190a(TTDynamicSplashLayoutBrushMaskView tTDynamicSplashLayoutBrushMaskView) {
        this.f7718b = tTDynamicSplashLayoutBrushMaskView.getBrushMaskView();
        this.f7717a = tTDynamicSplashLayoutBrushMaskView.getBrushHandRelativeLayout();
        this.f7722f = tTDynamicSplashLayoutBrushMaskView.getFirstStepImage();
        this.f7724h = tTDynamicSplashLayoutBrushMaskView.getSplashBrushFl();
        this.f7723g = tTDynamicSplashLayoutBrushMaskView.getImageHand();
        this.f7724h.setClipChildren(false);
        this.f7719c = tTDynamicSplashLayoutBrushMaskView.getBrushView();
        if (this.f7718b != null) {
            this.f7718b.setWatermark(C2535s.m13529d(this.f7720d, "tt_splash_brush_bg"));
            this.f7718b.post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.widget.DynamicBrushMaskView.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (DynamicBrushMaskView.this.f7721e == null || !DynamicBrushMaskView.this.f7721e.isStarted()) {
                            DynamicBrushMaskView.this.m12195d();
                        }
                    } catch (Exception e2) {
                        C2528l.m13477b("DynamicBrushMaskView", e2.getMessage());
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m12195d() {
        if (this.f7718b != null) {
            this.f7725i = false;
            int m11560a = C2170e.m11560a(this.f7720d);
            int i2 = (m11560a * 336) / 375;
            int i3 = (i2 * 80) / 336;
            this.f7724h.setLayoutParams(new RelativeLayout.LayoutParams(i2, i3));
            float f2 = i2;
            final float f3 = f2 - (f2 / 3.0f);
            this.f7718b.setEraserSize((this.f7718b.getHeight() * 3) / 5.0f);
            float m11558a = C2170e.m11558a(getContext(), 15.0f);
            final FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) f3, i3 / 2);
            int i4 = i3 / 4;
            layoutParams.topMargin = i4;
            float f4 = f2 / 6.0f;
            layoutParams.leftMargin = (int) f4;
            layoutParams.setMarginStart(layoutParams.leftMargin);
            layoutParams.setMarginEnd(layoutParams.rightMargin);
            this.f7722f.setLayoutParams(layoutParams);
            int i5 = (m11560a * 58) / 375;
            this.f7723g.setLayoutParams(new RelativeLayout.LayoutParams(500, 500));
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(i5, (i5 * 76) / 58);
            layoutParams2.topMargin = (int) (i4 + m11558a);
            layoutParams2.leftMargin = (int) (f4 - (m11558a * 1.5f));
            layoutParams2.setMarginStart(layoutParams2.leftMargin);
            layoutParams2.setMarginEnd(layoutParams2.rightMargin);
            this.f7717a.setLayoutParams(layoutParams2);
            this.f7718b.m12168a(this.f7718b.getWidth() / 6.0f, this.f7718b.getHeight() / 2.0f);
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f7717a, "translationX", 0.0f, f3);
            this.f7721e = ofFloat;
            ofFloat.setDuration(1000L);
            this.f7721e.setRepeatMode(1);
            this.f7721e.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.component.adexpress.widget.DynamicBrushMaskView.2
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    float animatedFraction = valueAnimator.getAnimatedFraction();
                    if (DynamicBrushMaskView.this.f7722f != null) {
                        layoutParams.width = (int) (f3 * animatedFraction);
                        DynamicBrushMaskView.this.f7722f.setLayoutParams(layoutParams);
                    }
                }
            });
            this.f7721e.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.sdk.component.adexpress.widget.DynamicBrushMaskView.3
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    if (DynamicBrushMaskView.this.f7718b != null) {
                        if (DynamicBrushMaskView.this.f7722f != null) {
                            layoutParams.width = 0;
                            DynamicBrushMaskView.this.f7722f.setLayoutParams(layoutParams);
                        }
                        if (DynamicBrushMaskView.this.f7725i) {
                            return;
                        }
                        DynamicBrushMaskView.this.f7726j = true;
                        DynamicBrushMaskView.this.f7718b.postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.widget.DynamicBrushMaskView.3.1
                            @Override // java.lang.Runnable
                            public void run() {
                                DynamicBrushMaskView.this.f7726j = false;
                                if (DynamicBrushMaskView.this.f7725i) {
                                    return;
                                }
                                DynamicBrushMaskView.this.f7721e.start();
                            }
                        }, 100L);
                    }
                }
            });
            ObjectAnimator objectAnimator = this.f7721e;
            if (objectAnimator == null || objectAnimator.isStarted() || this.f7721e.isRunning() || this.f7726j) {
                return;
            }
            this.f7721e.start();
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            try {
                ObjectAnimator objectAnimator = this.f7721e;
                if (objectAnimator == null || !(objectAnimator.isStarted() || this.f7721e.isRunning() || this.f7726j)) {
                    BrushMaskView brushMaskView = this.f7718b;
                    if (brushMaskView != null) {
                        brushMaskView.m12167a();
                    }
                    RelativeLayout relativeLayout = this.f7717a;
                    if (relativeLayout != null) {
                        relativeLayout.setVisibility(0);
                    }
                    m12195d();
                }
            } catch (Exception e2) {
                C2528l.m13490e("DynamicBrushMaskView", e2.getMessage());
            }
        }
    }

    /* renamed from: b */
    public void m12198b() {
        if (this.f7725i) {
            return;
        }
        this.f7725i = true;
        ObjectAnimator objectAnimator = this.f7721e;
        if (objectAnimator != null) {
            objectAnimator.cancel();
            RelativeLayout relativeLayout = this.f7717a;
            if (relativeLayout != null) {
                relativeLayout.clearAnimation();
                this.f7717a.setVisibility(4);
            }
            this.f7718b.m12167a();
        }
        BrushMaskView brushMaskView = this.f7718b;
        if (brushMaskView != null) {
            brushMaskView.setEraserSize(brushMaskView.getHeight());
            this.f7718b.m12168a(0.0f, r0.getHeight() / 2.0f);
            this.f7718b.m12169b();
        }
    }

    /* renamed from: c */
    public void m12199c() {
        clearAnimation();
    }
}
