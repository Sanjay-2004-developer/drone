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
import com.bytedance.sdk.component.utils.s;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeDialog;
import com.bytedance.sdk.openadsdk.core.customview.PAGProgressBar;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.utils.ad;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: TTTitleNewStyleManager.java */
/* loaded from: classes2.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    TTAdDislikeDialog f5051a;

    /* renamed from: b, reason: collision with root package name */
    TTAdDislikeToast f5052b;

    /* renamed from: e, reason: collision with root package name */
    private final RelativeLayout f5055e;

    /* renamed from: f, reason: collision with root package name */
    private final q f5056f;

    /* renamed from: g, reason: collision with root package name */
    private final Context f5057g;

    /* renamed from: h, reason: collision with root package name */
    private ImageView f5058h;

    /* renamed from: i, reason: collision with root package name */
    private TextView f5059i;

    /* renamed from: j, reason: collision with root package name */
    private PAGProgressBar f5060j;

    /* renamed from: l, reason: collision with root package name */
    private boolean f5062l;

    /* renamed from: c, reason: collision with root package name */
    final AtomicBoolean f5053c = new AtomicBoolean(false);

    /* renamed from: d, reason: collision with root package name */
    final AtomicBoolean f5054d = new AtomicBoolean(false);

    /* renamed from: k, reason: collision with root package name */
    private final int f5061k = ad.b(o.a(), 44.0f);

    public i(Context context, RelativeLayout relativeLayout, q qVar) {
        this.f5057g = context;
        this.f5055e = relativeLayout;
        this.f5056f = qVar;
        e();
    }

    private void e() {
        this.f5058h = (ImageView) this.f5055e.findViewById(com.bytedance.sdk.openadsdk.utils.i.ad);
        this.f5059i = (TextView) this.f5055e.findViewById(com.bytedance.sdk.openadsdk.utils.i.ae);
        ImageView imageView = (ImageView) this.f5055e.findViewById(com.bytedance.sdk.openadsdk.utils.i.af);
        this.f5060j = (PAGProgressBar) this.f5055e.findViewById(com.bytedance.sdk.openadsdk.utils.i.ag);
        q qVar = this.f5056f;
        if (qVar != null) {
            this.f5059i.setText(TextUtils.isEmpty(qVar.V()) ? s.a(this.f5057g, "tt_web_title_default") : this.f5056f.V());
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.i.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                i.this.d();
            }
        });
    }

    public void a(int i2) {
        if (i2 == 100) {
            this.f5060j.setVisibility(8);
        } else {
            this.f5060j.setVisibility(0);
            this.f5060j.setProgress(i2);
        }
    }

    public void a() {
        try {
            final ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f5055e.getLayoutParams();
            if (this.f5062l) {
                return;
            }
            int i2 = marginLayoutParams.topMargin;
            int i3 = this.f5061k;
            if (i2 == (-i3)) {
                ValueAnimator ofInt = ValueAnimator.ofInt(-i3, 0);
                ofInt.setDuration(300L);
                ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.common.i.2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        marginLayoutParams.topMargin = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                        i.this.f5055e.setLayoutParams(marginLayoutParams);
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
                        i.this.f5062l = true;
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        i.this.f5062l = false;
                    }
                });
                ofInt.start();
            }
        } catch (Throwable unused) {
        }
    }

    public void b() {
        try {
            final ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f5055e.getLayoutParams();
            if (this.f5062l || marginLayoutParams.topMargin != 0) {
                return;
            }
            ValueAnimator ofInt = ValueAnimator.ofInt(0, -this.f5061k);
            ofInt.setDuration(300L);
            ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.common.i.4
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    marginLayoutParams.topMargin = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                    i.this.f5055e.setLayoutParams(marginLayoutParams);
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
                    i.this.f5062l = true;
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    i.this.f5062l = false;
                }
            });
            ofInt.start();
        } catch (Throwable unused) {
        }
    }

    public ImageView c() {
        return this.f5058h;
    }

    protected void d() {
        if (this.f5054d.get()) {
            g();
            return;
        }
        if (this.f5051a == null) {
            f();
        }
        this.f5051a.a();
    }

    private void f() {
        try {
            if (this.f5051a == null) {
                TTAdDislikeDialog tTAdDislikeDialog = new TTAdDislikeDialog(this.f5057g, this.f5056f);
                this.f5051a = tTAdDislikeDialog;
                tTAdDislikeDialog.setCallback(new TTAdDislikeDialog.a() { // from class: com.bytedance.sdk.openadsdk.common.i.6
                    @Override // com.bytedance.sdk.openadsdk.common.TTAdDislikeDialog.a
                    public void c(View view) {
                    }

                    @Override // com.bytedance.sdk.openadsdk.common.TTAdDislikeDialog.a
                    public void a(View view) {
                        i.this.f5053c.set(true);
                    }

                    @Override // com.bytedance.sdk.openadsdk.common.TTAdDislikeDialog.a
                    public void b(View view) {
                        i.this.f5053c.set(false);
                    }

                    @Override // com.bytedance.sdk.openadsdk.common.TTAdDislikeDialog.a
                    public void a(int i2, FilterWord filterWord) {
                        if (i.this.f5054d.get() || filterWord == null || filterWord.hasSecondOptions()) {
                            return;
                        }
                        i.this.f5054d.set(true);
                    }
                });
            }
            FrameLayout frameLayout = (FrameLayout) this.f5055e.getRootView().findViewById(R.id.content);
            frameLayout.addView(this.f5051a);
            if (this.f5052b == null) {
                TTAdDislikeToast tTAdDislikeToast = new TTAdDislikeToast(this.f5057g);
                this.f5052b = tTAdDislikeToast;
                frameLayout.addView(tTAdDislikeToast);
            }
        } catch (Throwable unused) {
        }
    }

    private void g() {
        this.f5052b.a(TTAdDislikeToast.getDislikeTip());
    }
}
