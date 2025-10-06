package com.bytedance.sdk.openadsdk.common;

import android.R;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.utils.C2535s;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeDialog;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.customview.PAGProgressBar;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.utils.C3165ad;
import com.bytedance.sdk.openadsdk.utils.C3174i;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: TTTitleNewStyleManager.java */
/* renamed from: com.bytedance.sdk.openadsdk.common.i */
/* loaded from: classes2.dex */
public class C2761i {

    /* renamed from: a */
    TTAdDislikeDialog f9897a;

    /* renamed from: b */
    TTAdDislikeToast f9898b;

    /* renamed from: e */
    private final RelativeLayout f9901e;

    /* renamed from: f */
    private final AbstractC2944q f9902f;

    /* renamed from: g */
    private final Context f9903g;

    /* renamed from: h */
    private ImageView f9904h;

    /* renamed from: i */
    private TextView f9905i;

    /* renamed from: j */
    private PAGProgressBar f9906j;

    /* renamed from: l */
    private boolean f9908l;

    /* renamed from: c */
    final AtomicBoolean f9899c = new AtomicBoolean(false);

    /* renamed from: d */
    final AtomicBoolean f9900d = new AtomicBoolean(false);

    /* renamed from: k */
    private final int f9907k = C3165ad.m18372b(C2985o.m16723a(), 44.0f);

    public C2761i(Context context, RelativeLayout relativeLayout, AbstractC2944q abstractC2944q) {
        this.f9903g = context;
        this.f9901e = relativeLayout;
        this.f9902f = abstractC2944q;
        m14554e();
    }

    /* renamed from: e */
    private void m14554e() {
        this.f9904h = (ImageView) this.f9901e.findViewById(C3174i.f13141ad);
        this.f9905i = (TextView) this.f9901e.findViewById(C3174i.f13142ae);
        ImageView imageView = (ImageView) this.f9901e.findViewById(C3174i.f13143af);
        this.f9906j = (PAGProgressBar) this.f9901e.findViewById(C3174i.f13144ag);
        AbstractC2944q abstractC2944q = this.f9902f;
        if (abstractC2944q != null) {
            this.f9905i.setText(TextUtils.isEmpty(abstractC2944q.mo16247V()) ? C2535s.m13523a(this.f9903g, "tt_web_title_default") : this.f9902f.mo16247V());
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.i.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C2761i.this.m14561d();
            }
        });
    }

    /* renamed from: a */
    public void m14558a(int i2) {
        if (i2 == 100) {
            this.f9906j.setVisibility(8);
        } else {
            this.f9906j.setVisibility(0);
            this.f9906j.setProgress(i2);
        }
    }

    /* renamed from: a */
    public void m14557a() {
        try {
            final ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f9901e.getLayoutParams();
            if (this.f9908l) {
                return;
            }
            int i2 = marginLayoutParams.topMargin;
            int i3 = this.f9907k;
            if (i2 == (-i3)) {
                ValueAnimator ofInt = ValueAnimator.ofInt(-i3, 0);
                ofInt.setDuration(300L);
                ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.common.i.2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        marginLayoutParams.topMargin = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                        C2761i.this.f9901e.setLayoutParams(marginLayoutParams);
                    }
                });
                ofInt.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.openadsdk.common.i.3
                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationCancel(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationRepeat(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator) {
                        C2761i.this.f9908l = true;
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        C2761i.this.f9908l = false;
                    }
                });
                ofInt.start();
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    public void m14559b() {
        try {
            final ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f9901e.getLayoutParams();
            if (this.f9908l || marginLayoutParams.topMargin != 0) {
                return;
            }
            ValueAnimator ofInt = ValueAnimator.ofInt(0, -this.f9907k);
            ofInt.setDuration(300L);
            ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.common.i.4
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    marginLayoutParams.topMargin = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                    C2761i.this.f9901e.setLayoutParams(marginLayoutParams);
                }
            });
            ofInt.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.openadsdk.common.i.5
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    C2761i.this.f9908l = true;
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    C2761i.this.f9908l = false;
                }
            });
            ofInt.start();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: c */
    public ImageView m14560c() {
        return this.f9904h;
    }

    /* renamed from: d */
    protected void m14561d() {
        if (this.f9900d.get()) {
            m14556g();
            return;
        }
        if (this.f9897a == null) {
            m14555f();
        }
        this.f9897a.m14484a();
    }

    /* renamed from: f */
    private void m14555f() {
        try {
            if (this.f9897a == null) {
                TTAdDislikeDialog tTAdDislikeDialog = new TTAdDislikeDialog(this.f9903g, this.f9902f);
                this.f9897a = tTAdDislikeDialog;
                tTAdDislikeDialog.setCallback(new TTAdDislikeDialog.InterfaceC2750a() { // from class: com.bytedance.sdk.openadsdk.common.i.6
                    @Override // com.bytedance.sdk.openadsdk.common.TTAdDislikeDialog.InterfaceC2750a
                    /* renamed from: c */
                    public void mo13744c(View view) {
                    }

                    @Override // com.bytedance.sdk.openadsdk.common.TTAdDislikeDialog.InterfaceC2750a
                    /* renamed from: a */
                    public void mo13742a(View view) {
                        C2761i.this.f9899c.set(true);
                    }

                    @Override // com.bytedance.sdk.openadsdk.common.TTAdDislikeDialog.InterfaceC2750a
                    /* renamed from: b */
                    public void mo13743b(View view) {
                        C2761i.this.f9899c.set(false);
                    }

                    @Override // com.bytedance.sdk.openadsdk.common.TTAdDislikeDialog.InterfaceC2750a
                    /* renamed from: a */
                    public void mo13741a(int i2, FilterWord filterWord) {
                        if (C2761i.this.f9900d.get() || filterWord == null || filterWord.hasSecondOptions()) {
                            return;
                        }
                        C2761i.this.f9900d.set(true);
                    }
                });
            }
            FrameLayout frameLayout = (FrameLayout) this.f9901e.getRootView().findViewById(R.id.content);
            frameLayout.addView(this.f9897a);
            if (this.f9898b == null) {
                TTAdDislikeToast tTAdDislikeToast = new TTAdDislikeToast(this.f9903g);
                this.f9898b = tTAdDislikeToast;
                frameLayout.addView(tTAdDislikeToast);
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: g */
    private void m14556g() {
        this.f9898b.m14495a(TTAdDislikeToast.getDislikeTip());
    }
}
