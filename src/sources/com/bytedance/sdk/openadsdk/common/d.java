package com.bytedance.sdk.openadsdk.common;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.utils.s;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGProgressBar;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.model.n;
import com.bytedance.sdk.openadsdk.core.model.p;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.widget.TTRoundRectImageView;
import com.bytedance.sdk.openadsdk.utils.ad;
import java.util.Locale;

/* compiled from: LandingPageLoadingFirstStyle.java */
/* loaded from: classes2.dex */
public class d extends e {

    /* renamed from: a, reason: collision with root package name */
    AnimatorSet f5002a;

    /* renamed from: h, reason: collision with root package name */
    private TextView f5003h;

    /* renamed from: i, reason: collision with root package name */
    private TextView f5004i;

    /* renamed from: j, reason: collision with root package name */
    private PAGProgressBar f5005j;

    /* renamed from: k, reason: collision with root package name */
    private TextView f5006k;

    /* renamed from: l, reason: collision with root package name */
    private FrameLayout f5007l;

    /* renamed from: m, reason: collision with root package name */
    private int f5008m;

    public d(Context context, String str, String[] strArr, n nVar, p pVar) {
        super(context, str, strArr, nVar, pVar);
        this.f5008m = 0;
    }

    @Override // com.bytedance.sdk.openadsdk.common.e
    protected void a() {
        if (this.f5016f == null) {
            return;
        }
        this.f5015e = f();
        if (this.f5014d != null && this.f5014d.length > 0) {
            TextView textView = this.f5004i;
            if (textView != null) {
                textView.setText(this.f5014d[0]);
                return;
            }
            return;
        }
        FrameLayout frameLayout = this.f5007l;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
    }

    private View f() {
        PAGLinearLayout pAGLinearLayout = new PAGLinearLayout(this.f5016f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        pAGLinearLayout.setGravity(17);
        pAGLinearLayout.setOrientation(1);
        pAGLinearLayout.setLayoutParams(layoutParams);
        int b2 = ad.b(this.f5016f, 68.0f);
        TTRoundRectImageView tTRoundRectImageView = new TTRoundRectImageView(this.f5016f);
        pAGLinearLayout.addView(tTRoundRectImageView, new LinearLayout.LayoutParams(b2, b2));
        PAGTextView pAGTextView = new PAGTextView(this.f5016f);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(ad.b(this.f5016f, 170.0f), -2);
        layoutParams2.topMargin = ad.b(this.f5016f, 8.0f);
        pAGTextView.setEllipsize(TextUtils.TruncateAt.END);
        pAGTextView.setGravity(17);
        pAGTextView.setMaxWidth(ad.b(this.f5016f, 150.0f));
        pAGTextView.setMaxLines(2);
        pAGTextView.setTextColor(Color.parseColor("#222222"));
        pAGTextView.setTextSize(18.0f);
        pAGLinearLayout.addView(pAGTextView, layoutParams2);
        this.f5007l = new PAGFrameLayout(this.f5016f);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.width = ad.b(this.f5016f, 244.0f);
        layoutParams3.height = ad.b(this.f5016f, 24.0f);
        layoutParams3.topMargin = ad.b(this.f5016f, 16.0f);
        pAGLinearLayout.addView(this.f5007l, layoutParams3);
        this.f5003h = new PAGTextView(this.f5016f);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -1);
        this.f5003h.setEllipsize(TextUtils.TruncateAt.END);
        this.f5003h.setVisibility(4);
        layoutParams4.gravity = 17;
        int d2 = s.d(this.f5016f, "tt_landingpage_loading_text_rect");
        this.f5003h.setBackgroundResource(d2);
        this.f5003h.setGravity(17);
        this.f5003h.setMaxLines(1);
        int b3 = ad.b(this.f5016f, 12.0f);
        int b4 = ad.b(this.f5016f, 4.0f);
        this.f5003h.setPadding(b3, b4, b3, b4);
        int parseColor = Color.parseColor("#1A73E8");
        this.f5003h.setTextColor(parseColor);
        this.f5003h.setTextSize(12.0f);
        this.f5007l.addView(this.f5003h, layoutParams4);
        this.f5004i = new PAGTextView(this.f5016f);
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-2, -1);
        this.f5004i.setEllipsize(TextUtils.TruncateAt.END);
        layoutParams5.gravity = 17;
        this.f5004i.setBackgroundResource(d2);
        this.f5004i.setGravity(17);
        this.f5004i.setMaxLines(1);
        this.f5004i.setPadding(b3, b4, b3, b4);
        this.f5004i.setTextColor(parseColor);
        this.f5004i.setTextSize(12.0f);
        this.f5007l.addView(this.f5004i, layoutParams5);
        PAGLinearLayout pAGLinearLayout2 = new PAGLinearLayout(this.f5016f);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-2, -2);
        int b5 = ad.b(this.f5016f, 21.0f);
        int b6 = ad.b(this.f5016f, 43.0f);
        layoutParams6.topMargin = b5;
        pAGLinearLayout2.setOrientation(0);
        pAGLinearLayout2.setPadding(b6, 0, 0, 0);
        pAGLinearLayout.addView(pAGLinearLayout2, layoutParams6);
        this.f5005j = new PAGProgressBar(this.f5016f, null, R.style.Widget.ProgressBar.Horizontal);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(ad.b(this.f5016f, 160.0f), b3);
        layoutParams7.gravity = 16;
        this.f5005j.setMax(100);
        this.f5005j.setProgress(1);
        this.f5005j.setProgressDrawable(s.c(this.f5016f, "tt_full_reward_loading_progress_style"));
        pAGLinearLayout2.addView(this.f5005j, layoutParams7);
        this.f5006k = new PAGTextView(this.f5016f);
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(ad.b(this.f5016f, 35.0f), -2);
        this.f5006k.setMaxLines(1);
        layoutParams8.leftMargin = ad.b(this.f5016f, 8.0f);
        this.f5006k.setTextColor(Color.parseColor("#161823"));
        this.f5006k.setTextSize(14.0f);
        pAGLinearLayout2.addView(this.f5006k, layoutParams8);
        if (!TextUtils.isEmpty(this.f5013c)) {
            pAGTextView.setText(this.f5013c);
        } else {
            pAGTextView.setVisibility(8);
        }
        if (this.f5012b != null && !TextUtils.isEmpty(this.f5012b.a())) {
            com.bytedance.sdk.openadsdk.k.c.a().a(this.f5012b, tTRoundRectImageView, (q) null);
        } else {
            tTRoundRectImageView.setVisibility(8);
        }
        return pAGLinearLayout;
    }

    @Override // com.bytedance.sdk.openadsdk.common.e
    public void b() {
        b(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i2) {
        FrameLayout frameLayout = this.f5007l;
        if (frameLayout == null || frameLayout.getVisibility() != 0) {
            return;
        }
        this.f5007l.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.d.1
            @Override // java.lang.Runnable
            public void run() {
                if (d.this.f5002a == null) {
                    d.this.f5002a = new AnimatorSet();
                    AnimatorSet animatorSet = d.this.f5002a;
                    d dVar = d.this;
                    AnimatorSet.Builder play = animatorSet.play(dVar.a(dVar.f5003h));
                    d dVar2 = d.this;
                    play.with(dVar2.b(dVar2.f5004i));
                    d.this.f5002a.setDuration(500L);
                }
                d.this.f5002a.start();
            }
        }, i2);
    }

    @Override // com.bytedance.sdk.openadsdk.common.e
    public void c() {
        AnimatorSet animatorSet = this.f5002a;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ObjectAnimator a(TextView textView) {
        return ObjectAnimator.ofFloat(textView, "translationY", 0.0f, -this.f5007l.getHeight());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ObjectAnimator b(final TextView textView) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView, "translationY", this.f5007l.getHeight() + ad.b(this.f5016f, 10.0f), 0.0f);
        ofFloat.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.sdk.openadsdk.common.d.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                TextView textView2 = textView;
                if (textView2 != null) {
                    textView2.setVisibility(0);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                if (d.this.f5014d == null || d.this.f5014d.length < 2 || d.this.f5007l == null) {
                    return;
                }
                d.this.b(2000);
                d.this.g();
            }
        });
        return ofFloat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        if (this.f5014d == null) {
            return;
        }
        if (this.f5008m >= this.f5014d.length) {
            this.f5008m = 0;
        }
        TextView textView = this.f5003h;
        if (textView != null) {
            if (textView.getVisibility() != 0) {
                this.f5003h.setVisibility(0);
            }
            this.f5003h.setText(this.f5014d[this.f5008m]);
            this.f5003h.setY(0.0f);
        }
        if (this.f5004i != null) {
            int i2 = this.f5008m + 1;
            this.f5004i.setText(this.f5014d[i2 < this.f5014d.length ? i2 : 0]);
            this.f5004i.setVisibility(4);
        }
        this.f5008m++;
    }

    @Override // com.bytedance.sdk.openadsdk.common.e
    public void a(int i2) {
        PAGProgressBar pAGProgressBar = this.f5005j;
        if (pAGProgressBar != null) {
            pAGProgressBar.setProgress(i2);
        }
        TextView textView = this.f5006k;
        if (textView != null) {
            textView.setText(String.format(Locale.getDefault(), "%d%%", Integer.valueOf(i2)));
        }
    }

    @Override // com.bytedance.sdk.openadsdk.common.e
    public void d() {
        super.d();
    }
}
