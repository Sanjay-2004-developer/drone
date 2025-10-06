package com.bytedance.sdk.openadsdk.component.reward.view;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.bytedance.sdk.component.utils.C2535s;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.component.reward.p237a.C2784a;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.p240b.AbstractC2860e;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.TTRatingBar2;
import com.bytedance.sdk.openadsdk.core.widget.TTRoundRectImageView;
import com.bytedance.sdk.openadsdk.p268k.C3105c;
import com.bytedance.sdk.openadsdk.utils.C3165ad;
import com.bytedance.sdk.openadsdk.utils.C3174i;
import com.google.android.material.badge.BadgeDrawable;

/* loaded from: classes2.dex */
public class RFEndCardBackUpLayout extends PAGFrameLayout {

    /* renamed from: a */
    private boolean f10643a;

    /* renamed from: b */
    private C2784a f10644b;

    /* renamed from: c */
    private TTRoundRectImageView f10645c;

    /* renamed from: d */
    private TextView f10646d;

    /* renamed from: e */
    private TTRatingBar2 f10647e;

    /* renamed from: f */
    private TextView f10648f;

    /* renamed from: g */
    private TextView f10649g;

    /* renamed from: h */
    private PAGLogoView f10650h;

    public RFEndCardBackUpLayout(Context context) {
        super(context);
        setVisibility(8);
        setId(C3174i.f13153ap);
    }

    /* renamed from: a */
    public void m15323a(C2784a c2784a) {
        this.f10644b = c2784a;
        if (c2784a.f10094a.mo16320at()) {
            m15320a();
        }
    }

    @Override // android.view.View
    public void setVisibility(int i2) {
        super.setVisibility(i2);
        if (i2 == 0) {
            m15320a();
        }
    }

    /* renamed from: a */
    private void m15320a() {
        if (this.f10643a) {
            return;
        }
        this.f10643a = true;
        AbstractC2944q abstractC2944q = this.f10644b.f10094a;
        if (abstractC2944q.mo16320at()) {
            m15321b();
            return;
        }
        m15322c();
        Context context = getContext();
        AbstractC2860e m14821e = this.f10644b.f10080L.m14821e();
        this.f10649g.setOnClickListener(m14821e);
        this.f10649g.setOnTouchListener(m14821e);
        String mo16249X = abstractC2944q.mo16249X();
        if (!TextUtils.isEmpty(mo16249X)) {
            this.f10649g.setText(mo16249X);
        }
        TTRoundRectImageView tTRoundRectImageView = this.f10645c;
        if (tTRoundRectImageView != null) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) tTRoundRectImageView.getLayoutParams();
            layoutParams.setMargins(0, C3165ad.m18372b(context, 50.0f), 0, 0);
            this.f10645c.setLayoutParams(layoutParams);
        }
        if (this.f10645c != null && abstractC2944q.mo16239N() != null && !TextUtils.isEmpty(abstractC2944q.mo16239N().m16133a())) {
            C3105c.m17819a().m17822a(abstractC2944q.mo16239N(), this.f10645c, abstractC2944q);
        }
        TTRatingBar2 tTRatingBar2 = this.f10647e;
        if (tTRatingBar2 != null) {
            C3165ad.m18366a((TextView) null, tTRatingBar2, abstractC2944q);
        }
        if (this.f10646d != null) {
            if (abstractC2944q.mo16301aa() != null && !TextUtils.isEmpty(abstractC2944q.mo16301aa().m16016b())) {
                this.f10646d.setText(abstractC2944q.mo16301aa().m16016b());
            } else {
                this.f10646d.setText(abstractC2944q.mo16247V());
            }
        }
        TextView textView = this.f10648f;
        if (textView != null) {
            C3165ad.m18364a(textView, abstractC2944q, getContext(), "tt_comment_num_backup");
        }
        this.f10650h.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.RFEndCardBackUpLayout.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                try {
                    TTWebsiteActivity.m13959a(RFEndCardBackUpLayout.this.f10644b.f10090V, RFEndCardBackUpLayout.this.f10644b.f10094a, RFEndCardBackUpLayout.this.f10644b.f10100g);
                } catch (Throwable unused) {
                }
            }
        });
    }

    /* renamed from: b */
    private void m15321b() {
        Context context = getContext();
        setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        PAGImageView pAGImageView = new PAGImageView(context);
        pAGImageView.setId(C3174i.f13196h);
        pAGImageView.setVisibility(8);
        addView(pAGImageView, new FrameLayout.LayoutParams(-1, -1));
        SSWebView sSWebView = new SSWebView(context, true);
        sSWebView.setVisibility(8);
        sSWebView.setId(C3174i.f13197i);
        addView(sSWebView, new FrameLayout.LayoutParams(-1, -1));
    }

    /* renamed from: c */
    private void m15322c() {
        Context context = getContext();
        setBackgroundColor(-1);
        PAGLinearLayout pAGLinearLayout = new PAGLinearLayout(context);
        pAGLinearLayout.setGravity(1);
        pAGLinearLayout.setOrientation(1);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 17;
        addView(pAGLinearLayout, layoutParams);
        TTRoundRectImageView tTRoundRectImageView = new TTRoundRectImageView(context);
        this.f10645c = tTRoundRectImageView;
        tTRoundRectImageView.setBackgroundColor(0);
        pAGLinearLayout.addView(this.f10645c, new LinearLayout.LayoutParams(C3165ad.m18372b(context, 100.0f), C3165ad.m18372b(context, 100.0f)));
        PAGTextView pAGTextView = new PAGTextView(context);
        this.f10646d = pAGTextView;
        pAGTextView.setEllipsize(TextUtils.TruncateAt.END);
        this.f10646d.setSingleLine(true);
        this.f10646d.setMaxWidth(C3165ad.m18372b(context, 180.0f));
        this.f10646d.setTextColor(Color.parseColor("#ff333333"));
        this.f10646d.setTextSize(2, 20.0f);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, C3165ad.m18372b(context, 28.0f));
        layoutParams2.topMargin = C3165ad.m18372b(context, 16.0f);
        pAGLinearLayout.addView(this.f10646d, layoutParams2);
        this.f10647e = new TTRatingBar2(context);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, C3165ad.m18372b(context, 16.0f));
        layoutParams3.topMargin = C3165ad.m18372b(context, 12.0f);
        pAGLinearLayout.addView(this.f10647e, layoutParams3);
        PAGTextView pAGTextView2 = new PAGTextView(context);
        this.f10648f = pAGTextView2;
        pAGTextView2.setEllipsize(TextUtils.TruncateAt.END);
        this.f10648f.setSingleLine(true);
        this.f10648f.setTextColor(Color.parseColor("#ff93959a"));
        this.f10648f.setTextSize(2, 14.0f);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, C3165ad.m18372b(context, 20.0f));
        layoutParams4.topMargin = C3165ad.m18372b(context, 8.0f);
        pAGLinearLayout.addView(this.f10648f, layoutParams4);
        PAGTextView pAGTextView3 = new PAGTextView(context);
        this.f10649g = pAGTextView3;
        pAGTextView3.setId(520093707);
        this.f10649g.setGravity(17);
        this.f10649g.setText(C2535s.m13526b(context, "tt_video_download_apk"));
        this.f10649g.setTextColor(-1);
        this.f10649g.setTextSize(2, 16.0f);
        this.f10649g.setBackgroundResource(C2535s.m13529d(context, "tt_reward_full_video_backup_btn_bg"));
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, C3165ad.m18372b(context, 46.0f));
        int m18372b = C3165ad.m18372b(context, 20.0f);
        layoutParams5.bottomMargin = m18372b;
        layoutParams5.rightMargin = m18372b;
        layoutParams5.topMargin = m18372b;
        layoutParams5.leftMargin = m18372b;
        pAGLinearLayout.addView(this.f10649g, layoutParams5);
        this.f10650h = new PAGLogoView(context);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-2, C3165ad.m18372b(context, 14.0f));
        layoutParams6.gravity = BadgeDrawable.BOTTOM_START;
        layoutParams6.bottomMargin = C3165ad.m18372b(context, 16.0f);
        layoutParams6.leftMargin = C3165ad.m18372b(context, 20.0f);
        pAGLinearLayout.addView(this.f10650h, layoutParams6);
    }
}
