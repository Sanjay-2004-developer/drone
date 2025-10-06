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
import com.bytedance.sdk.component.utils.C2535s;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGProgressBar;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.model.C2941n;
import com.bytedance.sdk.openadsdk.core.model.C2943p;
import com.bytedance.sdk.openadsdk.core.widget.TTRoundRectImageView;
import com.bytedance.sdk.openadsdk.p268k.C3105c;
import com.bytedance.sdk.openadsdk.utils.C3165ad;
import java.util.Locale;

/* compiled from: LandingPageLoadingFirstStyle.java */
/* renamed from: com.bytedance.sdk.openadsdk.common.d */
/* loaded from: classes2.dex */
public class C2756d extends AbstractC2757e {

    /* renamed from: a */
    AnimatorSet f9848a;

    /* renamed from: h */
    private TextView f9849h;

    /* renamed from: i */
    private TextView f9850i;

    /* renamed from: j */
    private PAGProgressBar f9851j;

    /* renamed from: k */
    private TextView f9852k;

    /* renamed from: l */
    private FrameLayout f9853l;

    /* renamed from: m */
    private int f9854m;

    public C2756d(Context context, String str, String[] strArr, C2941n c2941n, C2943p c2943p) {
        super(context, str, strArr, c2941n, c2943p);
        this.f9854m = 0;
    }

    @Override // com.bytedance.sdk.openadsdk.common.AbstractC2757e
    /* renamed from: a */
    protected void mo14508a() {
        if (this.f9862f == null) {
            return;
        }
        this.f9861e = m14523f();
        if (this.f9860d != null && this.f9860d.length > 0) {
            TextView textView = this.f9850i;
            if (textView != null) {
                textView.setText(this.f9860d[0]);
                return;
            }
            return;
        }
        FrameLayout frameLayout = this.f9853l;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
    }

    /* renamed from: f */
    private View m14523f() {
        PAGLinearLayout pAGLinearLayout = new PAGLinearLayout(this.f9862f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        pAGLinearLayout.setGravity(17);
        pAGLinearLayout.setOrientation(1);
        pAGLinearLayout.setLayoutParams(layoutParams);
        int m18372b = C3165ad.m18372b(this.f9862f, 68.0f);
        TTRoundRectImageView tTRoundRectImageView = new TTRoundRectImageView(this.f9862f);
        pAGLinearLayout.addView(tTRoundRectImageView, new LinearLayout.LayoutParams(m18372b, m18372b));
        PAGTextView pAGTextView = new PAGTextView(this.f9862f);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(C3165ad.m18372b(this.f9862f, 170.0f), -2);
        layoutParams2.topMargin = C3165ad.m18372b(this.f9862f, 8.0f);
        pAGTextView.setEllipsize(TextUtils.TruncateAt.END);
        pAGTextView.setGravity(17);
        pAGTextView.setMaxWidth(C3165ad.m18372b(this.f9862f, 150.0f));
        pAGTextView.setMaxLines(2);
        pAGTextView.setTextColor(Color.parseColor("#222222"));
        pAGTextView.setTextSize(18.0f);
        pAGLinearLayout.addView(pAGTextView, layoutParams2);
        this.f9853l = new PAGFrameLayout(this.f9862f);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.width = C3165ad.m18372b(this.f9862f, 244.0f);
        layoutParams3.height = C3165ad.m18372b(this.f9862f, 24.0f);
        layoutParams3.topMargin = C3165ad.m18372b(this.f9862f, 16.0f);
        pAGLinearLayout.addView(this.f9853l, layoutParams3);
        this.f9849h = new PAGTextView(this.f9862f);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -1);
        this.f9849h.setEllipsize(TextUtils.TruncateAt.END);
        this.f9849h.setVisibility(4);
        layoutParams4.gravity = 17;
        int m13529d = C2535s.m13529d(this.f9862f, "tt_landingpage_loading_text_rect");
        this.f9849h.setBackgroundResource(m13529d);
        this.f9849h.setGravity(17);
        this.f9849h.setMaxLines(1);
        int m18372b2 = C3165ad.m18372b(this.f9862f, 12.0f);
        int m18372b3 = C3165ad.m18372b(this.f9862f, 4.0f);
        this.f9849h.setPadding(m18372b2, m18372b3, m18372b2, m18372b3);
        int parseColor = Color.parseColor("#1A73E8");
        this.f9849h.setTextColor(parseColor);
        this.f9849h.setTextSize(12.0f);
        this.f9853l.addView(this.f9849h, layoutParams4);
        this.f9850i = new PAGTextView(this.f9862f);
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-2, -1);
        this.f9850i.setEllipsize(TextUtils.TruncateAt.END);
        layoutParams5.gravity = 17;
        this.f9850i.setBackgroundResource(m13529d);
        this.f9850i.setGravity(17);
        this.f9850i.setMaxLines(1);
        this.f9850i.setPadding(m18372b2, m18372b3, m18372b2, m18372b3);
        this.f9850i.setTextColor(parseColor);
        this.f9850i.setTextSize(12.0f);
        this.f9853l.addView(this.f9850i, layoutParams5);
        PAGLinearLayout pAGLinearLayout2 = new PAGLinearLayout(this.f9862f);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-2, -2);
        int m18372b4 = C3165ad.m18372b(this.f9862f, 21.0f);
        int m18372b5 = C3165ad.m18372b(this.f9862f, 43.0f);
        layoutParams6.topMargin = m18372b4;
        pAGLinearLayout2.setOrientation(0);
        pAGLinearLayout2.setPadding(m18372b5, 0, 0, 0);
        pAGLinearLayout.addView(pAGLinearLayout2, layoutParams6);
        this.f9851j = new PAGProgressBar(this.f9862f, null, R.style.Widget.ProgressBar.Horizontal);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(C3165ad.m18372b(this.f9862f, 160.0f), m18372b2);
        layoutParams7.gravity = 16;
        this.f9851j.setMax(100);
        this.f9851j.setProgress(1);
        this.f9851j.setProgressDrawable(C2535s.m13528c(this.f9862f, "tt_full_reward_loading_progress_style"));
        pAGLinearLayout2.addView(this.f9851j, layoutParams7);
        this.f9852k = new PAGTextView(this.f9862f);
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(C3165ad.m18372b(this.f9862f, 35.0f), -2);
        this.f9852k.setMaxLines(1);
        layoutParams8.leftMargin = C3165ad.m18372b(this.f9862f, 8.0f);
        this.f9852k.setTextColor(Color.parseColor("#161823"));
        this.f9852k.setTextSize(14.0f);
        pAGLinearLayout2.addView(this.f9852k, layoutParams8);
        if (!TextUtils.isEmpty(this.f9859c)) {
            pAGTextView.setText(this.f9859c);
        } else {
            pAGTextView.setVisibility(8);
        }
        if (this.f9858b != null && !TextUtils.isEmpty(this.f9858b.m16133a())) {
            C3105c.m17819a().m17822a(this.f9858b, tTRoundRectImageView, (AbstractC2944q) null);
        } else {
            tTRoundRectImageView.setVisibility(8);
        }
        return pAGLinearLayout;
    }

    @Override // com.bytedance.sdk.openadsdk.common.AbstractC2757e
    /* renamed from: b */
    public void mo14510b() {
        m14520b(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m14520b(int i2) {
        FrameLayout frameLayout = this.f9853l;
        if (frameLayout == null || frameLayout.getVisibility() != 0) {
            return;
        }
        this.f9853l.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.d.1
            @Override // java.lang.Runnable
            public void run() {
                if (C2756d.this.f9848a == null) {
                    C2756d.this.f9848a = new AnimatorSet();
                    AnimatorSet animatorSet = C2756d.this.f9848a;
                    C2756d c2756d = C2756d.this;
                    AnimatorSet.Builder play = animatorSet.play(c2756d.m14513a(c2756d.f9849h));
                    C2756d c2756d2 = C2756d.this;
                    play.with(c2756d2.m14517b(c2756d2.f9850i));
                    C2756d.this.f9848a.setDuration(500L);
                }
                C2756d.this.f9848a.start();
            }
        }, i2);
    }

    @Override // com.bytedance.sdk.openadsdk.common.AbstractC2757e
    /* renamed from: c */
    public void mo14511c() {
        AnimatorSet animatorSet = this.f9848a;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public ObjectAnimator m14513a(TextView textView) {
        return ObjectAnimator.ofFloat(textView, "translationY", 0.0f, -this.f9853l.getHeight());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public ObjectAnimator m14517b(final TextView textView) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView, "translationY", this.f9853l.getHeight() + C3165ad.m18372b(this.f9862f, 10.0f), 0.0f);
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
                if (C2756d.this.f9860d == null || C2756d.this.f9860d.length < 2 || C2756d.this.f9853l == null) {
                    return;
                }
                C2756d.this.m14520b(2000);
                C2756d.this.m14524g();
            }
        });
        return ofFloat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m14524g() {
        if (this.f9860d == null) {
            return;
        }
        if (this.f9854m >= this.f9860d.length) {
            this.f9854m = 0;
        }
        TextView textView = this.f9849h;
        if (textView != null) {
            if (textView.getVisibility() != 0) {
                this.f9849h.setVisibility(0);
            }
            this.f9849h.setText(this.f9860d[this.f9854m]);
            this.f9849h.setY(0.0f);
        }
        if (this.f9850i != null) {
            int i2 = this.f9854m + 1;
            this.f9850i.setText(this.f9860d[i2 < this.f9860d.length ? i2 : 0]);
            this.f9850i.setVisibility(4);
        }
        this.f9854m++;
    }

    @Override // com.bytedance.sdk.openadsdk.common.AbstractC2757e
    /* renamed from: a */
    public void mo14509a(int i2) {
        PAGProgressBar pAGProgressBar = this.f9851j;
        if (pAGProgressBar != null) {
            pAGProgressBar.setProgress(i2);
        }
        TextView textView = this.f9852k;
        if (textView != null) {
            textView.setText(String.format(Locale.getDefault(), "%d%%", Integer.valueOf(i2)));
        }
    }

    @Override // com.bytedance.sdk.openadsdk.common.AbstractC2757e
    /* renamed from: d */
    public void mo14512d() {
        super.mo14512d();
    }
}
