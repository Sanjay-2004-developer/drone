package com.bytedance.sdk.openadsdk.component.reward.p238b;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.p179d.EnumC2414u;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.component.utils.C2535s;
import com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.component.reward.p237a.C2784a;
import com.bytedance.sdk.openadsdk.component.reward.view.RatioImageView;
import com.bytedance.sdk.openadsdk.component.reward.view.RewardFullBaseLayout;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGRelativeLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.model.C2941n;
import com.bytedance.sdk.openadsdk.core.model.C2942o;
import com.bytedance.sdk.openadsdk.core.model.C2947t;
import com.bytedance.sdk.openadsdk.core.p240b.C2856a;
import com.bytedance.sdk.openadsdk.core.p240b.C2857b;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.TTRatingBar2;
import com.bytedance.sdk.openadsdk.core.widget.TTRoundRectImageView;
import com.bytedance.sdk.openadsdk.p259f.C3066c;
import com.bytedance.sdk.openadsdk.p259f.C3067d;
import com.bytedance.sdk.openadsdk.p268k.C3105c;
import com.bytedance.sdk.openadsdk.utils.C3164ac;
import com.bytedance.sdk.openadsdk.utils.C3165ad;
import com.bytedance.sdk.openadsdk.utils.C3174i;
import com.com.bytedance.overseas.sdk.p280a.C3193b;
import com.com.bytedance.overseas.sdk.p280a.InterfaceC3194c;
import java.util.HashMap;
import java.util.List;

/* compiled from: RewardFullTypeImage.java */
/* renamed from: com.bytedance.sdk.openadsdk.component.reward.b.g */
/* loaded from: classes2.dex */
public class C2805g extends AbstractC2800b {

    /* renamed from: A */
    private String f10363A;

    /* renamed from: o */
    private boolean f10364o;

    /* renamed from: p */
    private final int f10365p;

    /* renamed from: q */
    private View f10366q;

    /* renamed from: r */
    private RatioImageView f10367r;

    /* renamed from: s */
    private TTRoundRectImageView f10368s;

    /* renamed from: t */
    private PAGTextView f10369t;

    /* renamed from: u */
    private PAGTextView f10370u;

    /* renamed from: v */
    private PAGTextView f10371v;

    /* renamed from: w */
    private TTRatingBar2 f10372w;

    /* renamed from: x */
    private PAGTextView f10373x;

    /* renamed from: y */
    private PAGLogoView f10374y;

    /* renamed from: z */
    private PAGRelativeLayout f10375z;

    public C2805g(C2784a c2784a) {
        super(c2784a);
        this.f10363A = "fullscreen_interstitial_ad";
        this.f10365p = this.f10344b.mo16304ad();
        this.f10364o = this.f10343a.f10103j == 2;
    }

    /* renamed from: C */
    private void m15106C() {
        this.f10364o = this.f10343a.f10103j == 2;
        C2528l.m13477b("TTAD.RFTI", "initFullImageView: " + this.f10364o + ", " + this.f10365p);
        if (this.f10364o) {
            int i2 = this.f10365p;
            if (i2 == 3) {
                m15108E();
                return;
            } else if (i2 == 33) {
                m15110G();
                return;
            } else {
                m15112I();
                return;
            }
        }
        int i3 = this.f10365p;
        if (i3 == 3) {
            m15107D();
        } else if (i3 == 33) {
            m15109F();
        } else {
            m15111H();
        }
    }

    /* renamed from: D */
    private void m15107D() {
        this.f10366q = m15123c(this.f10343a.f10090V);
        m15113J();
    }

    /* renamed from: E */
    private void m15108E() {
        final TTBaseVideoActivity tTBaseVideoActivity = this.f10343a.f10090V;
        this.f10366q = m15121b(tTBaseVideoActivity);
        m15131a(this.f10367r);
        m15131a(this.f10368s);
        m15131a(this.f10369t);
        m15131a(this.f10370u);
        m15131a(this.f10371v);
        m15131a(this.f10373x);
        this.f10374y.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.b.g.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                try {
                    TTWebsiteActivity.m13959a(tTBaseVideoActivity, C2805g.this.f10344b, C2805g.this.f10363A);
                } catch (Throwable th) {
                    C2528l.m13490e("TTAD.RFTI", th.getMessage());
                }
            }
        });
        this.f10373x.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.b.g.2
            @Override // java.lang.Runnable
            public void run() {
                int width = C2805g.this.f10375z.getWidth() / 2;
                if (width >= C3165ad.m18383c(C2985o.m16723a(), 90.0f)) {
                    ViewGroup.LayoutParams layoutParams = C2805g.this.f10373x.getLayoutParams();
                    if (layoutParams.width > 0) {
                        layoutParams.width = Math.min(width, layoutParams.width);
                        C2805g.this.f10373x.setLayoutParams(layoutParams);
                    }
                }
            }
        });
    }

    /* renamed from: F */
    private void m15109F() {
        this.f10366q = m15126d(this.f10343a.f10090V);
        m15113J();
    }

    /* renamed from: G */
    private void m15110G() {
        this.f10366q = m15118a(this.f10343a.f10090V, 0);
        m15113J();
    }

    /* renamed from: H */
    private void m15111H() {
        final TTBaseVideoActivity tTBaseVideoActivity = this.f10343a.f10090V;
        this.f10366q = m15128e(tTBaseVideoActivity);
        m15131a(this.f10367r);
        m15131a(this.f10368s);
        m15131a(this.f10369t);
        m15131a(this.f10370u);
        m15131a(this.f10373x);
        this.f10374y.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.b.g.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                try {
                    TTWebsiteActivity.m13959a(tTBaseVideoActivity, C2805g.this.f10344b, C2805g.this.f10363A);
                } catch (Throwable th) {
                    C2528l.m13490e("TTAD.RFTI", th.getMessage());
                }
            }
        });
    }

    /* renamed from: I */
    private void m15112I() {
        this.f10366q = m15118a(this.f10343a.f10090V, 2);
        m15113J();
    }

    /* renamed from: J */
    private void m15113J() {
        if (this.f10366q == null) {
            return;
        }
        final TTBaseVideoActivity tTBaseVideoActivity = this.f10343a.f10090V;
        m15131a((View) this.f10367r);
        m15131a((View) this.f10368s);
        m15131a(this.f10369t);
        m15131a(this.f10370u);
        m15131a(this.f10371v);
        m15131a((View) this.f10372w);
        m15131a(this.f10373x);
        this.f10374y.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.b.g.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                try {
                    TTWebsiteActivity.m13959a(tTBaseVideoActivity, C2805g.this.f10344b, C2805g.this.f10363A);
                } catch (Throwable th) {
                    C2528l.m13490e("TTAD.RFTI", th.getMessage());
                }
            }
        });
    }

    /* renamed from: d */
    private void m15127d(AbstractC2944q abstractC2944q) {
        if (abstractC2944q == null) {
            return;
        }
        RatioImageView ratioImageView = this.f10367r;
        if (ratioImageView != null) {
            int i2 = this.f10365p;
            if (i2 == 33) {
                ratioImageView.setRatio(1.0f);
            } else if (i2 == 3) {
                ratioImageView.setRatio(1.91f);
            } else {
                ratioImageView.setRatio(0.56f);
            }
            m15120a((ImageView) this.f10367r);
        }
        if (this.f10368s != null && this.f10344b.mo16239N() != null && !TextUtils.isEmpty(this.f10344b.mo16239N().m16133a())) {
            C3105c.m17819a().m17823a(this.f10344b.mo16239N().m16133a(), this.f10344b.mo16239N().m16137b(), this.f10344b.mo16239N().m16140c(), this.f10368s, this.f10344b);
        }
        PAGTextView pAGTextView = this.f10369t;
        if (pAGTextView != null) {
            pAGTextView.setText(m15130a(this.f10344b));
        }
        PAGTextView pAGTextView2 = this.f10370u;
        if (pAGTextView2 != null) {
            pAGTextView2.setText(m15132b(this.f10344b));
        }
        m15114K();
        m15115L();
    }

    /* renamed from: a */
    protected String m15130a(AbstractC2944q abstractC2944q) {
        if (abstractC2944q == null) {
            return "";
        }
        if (abstractC2944q.mo16301aa() != null && !TextUtils.isEmpty(abstractC2944q.mo16301aa().m16016b())) {
            return abstractC2944q.mo16301aa().m16016b();
        }
        if (TextUtils.isEmpty(abstractC2944q.mo16237L())) {
            return !TextUtils.isEmpty(abstractC2944q.mo16247V()) ? abstractC2944q.mo16247V() : "";
        }
        return abstractC2944q.mo16237L();
    }

    /* renamed from: b */
    protected String m15132b(AbstractC2944q abstractC2944q) {
        if (abstractC2944q == null) {
            return "";
        }
        if (TextUtils.isEmpty(abstractC2944q.mo16247V())) {
            return !TextUtils.isEmpty(abstractC2944q.mo16248W()) ? abstractC2944q.mo16248W() : "";
        }
        return abstractC2944q.mo16247V();
    }

    /* renamed from: a */
    private void m15120a(ImageView imageView) {
        List<C2941n> mo16242Q;
        C2941n c2941n;
        if (this.f10344b == null || (mo16242Q = this.f10344b.mo16242Q()) == null || mo16242Q.size() <= 0 || (c2941n = mo16242Q.get(0)) == null) {
            return;
        }
        C3067d.m17703a(mo16242Q.get(0)).mo12675a(EnumC2414u.BITMAP).mo12668a(C3066c.m17702a(this.f10344b, c2941n.m16133a(), imageView));
    }

    /* renamed from: K */
    private void m15114K() {
        TTRatingBar2 tTRatingBar2 = this.f10372w;
        if (tTRatingBar2 == null) {
            return;
        }
        C3165ad.m18366a((TextView) null, tTRatingBar2, this.f10344b);
    }

    /* renamed from: L */
    private void m15115L() {
        if (this.f10371v == null || this.f10344b == null) {
            return;
        }
        C3165ad.m18364a(this.f10371v, this.f10344b, this.f10343a.f10090V, "tt_comment_num_backup");
    }

    /* renamed from: a */
    protected void m15131a(View view) {
        C2857b c2857b;
        if (view == null || this.f10343a.f10090V == null || this.f10344b == null) {
            return;
        }
        if (this.f10354l == null) {
            TTBaseVideoActivity tTBaseVideoActivity = this.f10343a.f10090V;
            AbstractC2944q abstractC2944q = this.f10344b;
            String str = this.f10363A;
            c2857b = new C2856a(tTBaseVideoActivity, abstractC2944q, str, C3164ac.m18271a(str));
            c2857b.m15485a(m15129e(this.f10344b));
            HashMap hashMap = new HashMap();
            if (C2947t.m16469k(this.f10344b)) {
                hashMap.put("click_scence", 3);
            } else {
                hashMap.put("click_scence", 1);
            }
            c2857b.m15487a(hashMap);
        } else {
            c2857b = this.f10354l;
        }
        if (this.f10343a.f10090V != null) {
            c2857b.m15478a(this.f10343a.f10090V);
        }
        view.setOnTouchListener(c2857b);
        view.setOnClickListener(c2857b);
    }

    /* renamed from: e */
    private InterfaceC3194c m15129e(AbstractC2944q abstractC2944q) {
        if (abstractC2944q.mo16238M() == 4) {
            return new C3193b(C2985o.m16723a(), abstractC2944q, this.f10363A);
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.p238b.AbstractC2800b
    /* renamed from: a */
    public void mo15066a(FrameLayout frameLayout) {
        m15106C();
        m15127d(this.f10344b);
        frameLayout.addView(this.f10366q);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.p238b.AbstractC2800b
    /* renamed from: a */
    public void mo15067a(RewardFullBaseLayout rewardFullBaseLayout) {
        if (C2942o.m16150b(this.f10344b)) {
            C2801c.m15098c(rewardFullBaseLayout);
        } else if (C2942o.m16152c(this.f10344b)) {
            C2801c.m15100d(rewardFullBaseLayout);
        } else {
            super.mo15067a(rewardFullBaseLayout);
        }
    }

    /* renamed from: c */
    public static boolean m15125c(AbstractC2944q abstractC2944q) {
        return !AbstractC2944q.m16212c(abstractC2944q) && abstractC2944q.mo16312al() == 100.0f;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.p238b.AbstractC2800b
    /* renamed from: e */
    public boolean mo15071e() {
        return m15116M() || C2947t.m16460b(this.f10344b);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.p238b.AbstractC2800b
    /* renamed from: f */
    public boolean mo15072f() {
        return m15116M();
    }

    /* renamed from: M */
    private boolean m15116M() {
        return this.f10344b != null && this.f10344b.mo16416u() == 2;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.p238b.AbstractC2800b
    /* renamed from: g */
    public void mo15073g() {
        this.f10348f.m15373d(8);
        this.f10348f.m15371c(8);
        this.f10350h.m14848c(false);
        this.f10350h.m14850d(false);
        if (this.f10344b.mo16416u() == 2) {
            this.f10350h.m14843a(false);
            this.f10348f.m15377f(8);
        } else {
            this.f10350h.m14843a(this.f10344b.mo16314an());
            this.f10348f.m15377f(0);
            this.f10350h.m14853f();
        }
    }

    /* renamed from: b */
    private View m15121b(Context context) {
        PAGRelativeLayout pAGRelativeLayout = new PAGRelativeLayout(context);
        pAGRelativeLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.f10367r = new RatioImageView(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        this.f10367r.setScaleType(ImageView.ScaleType.FIT_XY);
        this.f10367r.setLayoutParams(layoutParams);
        pAGRelativeLayout.addView(this.f10367r);
        PAGLogoView pAGLogoView = new PAGLogoView(context);
        this.f10374y = pAGLogoView;
        pAGLogoView.setId(520093757);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, m15117a(14.0f));
        layoutParams2.addRule(2, C3174i.f13155ar);
        this.f10374y.setPadding(m15117a(2.0f), 0, 0, 0);
        this.f10374y.setLayoutParams(layoutParams2);
        pAGRelativeLayout.addView(this.f10374y);
        PAGRelativeLayout pAGRelativeLayout2 = new PAGRelativeLayout(context);
        this.f10375z = pAGRelativeLayout2;
        pAGRelativeLayout2.setId(C3174i.f13155ar);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, m15117a(90.0f));
        layoutParams3.addRule(12);
        this.f10375z.setBackgroundColor(Color.parseColor("#E4FFFFFF"));
        this.f10375z.setGravity(16);
        this.f10375z.setLayoutParams(layoutParams3);
        pAGRelativeLayout.addView(this.f10375z);
        TTRoundRectImageView tTRoundRectImageView = new TTRoundRectImageView(context);
        this.f10368s = tTRoundRectImageView;
        tTRoundRectImageView.setId(C3174i.f13156as);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(m15117a(69.0f), m15117a(69.0f));
        layoutParams4.addRule(9);
        layoutParams4.addRule(15);
        this.f10368s.setBackgroundColor(0);
        this.f10368s.setLayoutParams(layoutParams4);
        this.f10375z.addView(this.f10368s);
        PAGLinearLayout pAGLinearLayout = new PAGLinearLayout(context);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-2, -1);
        layoutParams5.addRule(1, C3174i.f13156as);
        layoutParams5.addRule(0, C3174i.f13157at);
        pAGLinearLayout.setGravity(16);
        pAGLinearLayout.setOrientation(1);
        pAGLinearLayout.setLayoutParams(layoutParams5);
        this.f10375z.addView(pAGLinearLayout);
        this.f10369t = new PAGTextView(context);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-2, m15117a(27.0f));
        layoutParams6.leftMargin = m15117a(14.0f);
        this.f10369t.setEllipsize(TextUtils.TruncateAt.END);
        this.f10369t.setGravity(16);
        this.f10369t.setMaxWidth(m15117a(153.0f));
        this.f10369t.setSingleLine(true);
        this.f10369t.setTextColor(Color.parseColor("#ff000000"));
        this.f10369t.setTextSize(17.0f);
        this.f10369t.setLayoutParams(layoutParams6);
        pAGLinearLayout.addView(this.f10369t);
        this.f10370u = new PAGTextView(context);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams7.leftMargin = m15117a(14.0f);
        layoutParams7.topMargin = m15117a(5.0f);
        this.f10370u.setEllipsize(TextUtils.TruncateAt.END);
        this.f10370u.setSingleLine(true);
        this.f10370u.setTextColor(Color.parseColor("#4A4A4A"));
        this.f10370u.setTextSize(15.0f);
        this.f10370u.setLayoutParams(layoutParams7);
        pAGLinearLayout.addView(this.f10370u);
        PAGTextView pAGTextView = new PAGTextView(context);
        this.f10373x = pAGTextView;
        pAGTextView.setId(C3174i.f13157at);
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-2, m15117a(36.0f));
        layoutParams8.addRule(11);
        layoutParams8.addRule(15);
        layoutParams8.rightMargin = m15117a(15.0f);
        this.f10373x.setMinWidth(m15117a(90.0f));
        this.f10373x.setBackground(C2535s.m13528c(context, "tt_download_corner_bg"));
        this.f10373x.setGravity(17);
        this.f10373x.setSingleLine(true);
        this.f10373x.setText(C2535s.m13523a(context, "tt_video_download_apk"));
        this.f10373x.setTextColor(Color.parseColor("#ffffff"));
        this.f10373x.setTextSize(17.0f);
        this.f10373x.setLayoutParams(layoutParams8);
        this.f10375z.addView(this.f10373x);
        return pAGRelativeLayout;
    }

    /* renamed from: c */
    private View m15123c(Context context) {
        LinearLayout linearLayout = new LinearLayout(context);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        linearLayout.setGravity(17);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(layoutParams);
        PAGRelativeLayout pAGRelativeLayout = new PAGRelativeLayout(context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, 0);
        layoutParams2.weight = 1.0f;
        pAGRelativeLayout.setLayoutParams(layoutParams2);
        RatioImageView ratioImageView = new RatioImageView(context);
        this.f10367r = ratioImageView;
        ratioImageView.setId(C3174i.f13158au);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -2);
        this.f10367r.setScaleType(ImageView.ScaleType.FIT_XY);
        this.f10367r.setLayoutParams(layoutParams3);
        PAGLogoView pAGLogoView = new PAGLogoView(context);
        this.f10374y = pAGLogoView;
        pAGLogoView.setId(520093757);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, m15117a(14.0f));
        layoutParams4.addRule(8, C3174i.f13158au);
        this.f10374y.setPadding(m15117a(2.0f), 0, 0, 0);
        this.f10374y.setLayoutParams(layoutParams4);
        PAGLinearLayout pAGLinearLayout = new PAGLinearLayout(context);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, 0);
        layoutParams5.weight = 2.0f;
        pAGLinearLayout.setGravity(17);
        pAGLinearLayout.setOrientation(1);
        pAGLinearLayout.setLayoutParams(layoutParams5);
        this.f10368s = new TTRoundRectImageView(context);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(m15117a(80.0f), m15117a(80.0f));
        this.f10368s.setBackgroundColor(0);
        this.f10368s.setLayoutParams(layoutParams6);
        pAGLinearLayout.addView(this.f10368s);
        this.f10369t = new PAGTextView(context);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-2, m15117a(28.0f));
        this.f10369t.setEllipsize(TextUtils.TruncateAt.END);
        this.f10369t.setMaxWidth(m15117a(180.0f));
        this.f10369t.setSingleLine(true);
        this.f10369t.setTextColor(Color.parseColor("#ffffff"));
        this.f10369t.setTextSize(20.0f);
        this.f10369t.setLayoutParams(layoutParams7);
        this.f10370u = new PAGTextView(context);
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams8.leftMargin = m15117a(40.0f);
        layoutParams8.topMargin = m15117a(20.0f);
        layoutParams8.rightMargin = m15117a(40.0f);
        this.f10370u.setGravity(17);
        this.f10370u.setTextColor(Color.parseColor("#ffffff"));
        this.f10370u.setTextSize(20.0f);
        this.f10370u.setLayoutParams(layoutParams8);
        this.f10371v = new PAGTextView(context);
        LinearLayout.LayoutParams layoutParams9 = new LinearLayout.LayoutParams(-2, m15117a(20.0f));
        layoutParams9.topMargin = m15117a(50.0f);
        this.f10371v.setEllipsize(TextUtils.TruncateAt.END);
        this.f10371v.setSingleLine(true);
        this.f10371v.setText(C2535s.m13523a(context, "tt_comment_num_backup"));
        this.f10371v.setTextColor(Color.parseColor("#ff93959a"));
        this.f10371v.setTextSize(14.0f);
        this.f10371v.setLayoutParams(layoutParams9);
        this.f10372w = new TTRatingBar2(context, null);
        LinearLayout.LayoutParams layoutParams10 = new LinearLayout.LayoutParams(-2, m15117a(16.0f));
        layoutParams10.gravity = 17;
        layoutParams10.topMargin = m15117a(12.0f);
        this.f10372w.setLayoutParams(layoutParams10);
        this.f10373x = new PAGTextView(context);
        LinearLayout.LayoutParams layoutParams11 = new LinearLayout.LayoutParams(-1, m15117a(40.0f));
        layoutParams11.leftMargin = m15117a(40.0f);
        layoutParams11.rightMargin = m15117a(40.0f);
        layoutParams11.topMargin = m15117a(30.0f);
        this.f10373x.setBackground(C2535s.m13528c(context, "tt_reward_video_download_btn_bg"));
        this.f10373x.setGravity(17);
        this.f10373x.setText(C2535s.m13523a(context, "tt_video_download_apk"));
        this.f10373x.setTextColor(Color.parseColor("#ffffff"));
        this.f10373x.setTextSize(15.0f);
        this.f10373x.setLayoutParams(layoutParams11);
        linearLayout.addView(pAGRelativeLayout);
        pAGRelativeLayout.addView(this.f10367r);
        pAGRelativeLayout.addView(this.f10374y);
        linearLayout.addView(pAGLinearLayout);
        pAGLinearLayout.addView(this.f10369t);
        pAGLinearLayout.addView(this.f10370u);
        pAGLinearLayout.addView(this.f10371v);
        pAGLinearLayout.addView(this.f10372w);
        pAGLinearLayout.addView(this.f10373x);
        return linearLayout;
    }

    /* renamed from: a */
    private View m15118a(Context context, int i2) {
        PAGRelativeLayout pAGRelativeLayout = new PAGRelativeLayout(context);
        pAGRelativeLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        RatioImageView ratioImageView = new RatioImageView(context);
        this.f10367r = ratioImageView;
        ratioImageView.setId(C3174i.f13158au);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -1);
        this.f10367r.setScaleType(ImageView.ScaleType.FIT_XY);
        this.f10367r.setLayoutParams(layoutParams);
        PAGRelativeLayout pAGRelativeLayout2 = new PAGRelativeLayout(context);
        pAGRelativeLayout2.setId(C3174i.f13159av);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, m15117a(70.0f));
        if (i2 == 0) {
            layoutParams2.leftMargin = m15117a(20.0f);
        } else if (i2 == 2) {
            layoutParams2 = new RelativeLayout.LayoutParams(-1, m15117a(100.0f));
            layoutParams2.leftMargin = m15117a(25.0f);
        }
        layoutParams2.topMargin = m15117a(60.0f);
        layoutParams2.addRule(1, C3174i.f13158au);
        pAGRelativeLayout2.setLayoutParams(layoutParams2);
        TTRoundRectImageView tTRoundRectImageView = new TTRoundRectImageView(context);
        this.f10368s = tTRoundRectImageView;
        tTRoundRectImageView.setId(C3174i.f13156as);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(m15117a(69.0f), m15117a(69.0f));
        if (i2 == 2) {
            layoutParams3 = new RelativeLayout.LayoutParams(m15117a(80.0f), m15117a(80.0f));
        }
        layoutParams3.addRule(9);
        layoutParams3.addRule(15);
        this.f10368s.setBackgroundColor(0);
        this.f10368s.setLayoutParams(layoutParams3);
        PAGLinearLayout pAGLinearLayout = new PAGLinearLayout(context);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -1);
        if (i2 == 2) {
            layoutParams4 = new RelativeLayout.LayoutParams(-1, -1);
        }
        layoutParams4.addRule(1, C3174i.f13156as);
        pAGLinearLayout.setOrientation(1);
        pAGLinearLayout.setGravity(16);
        pAGLinearLayout.setLayoutParams(layoutParams4);
        this.f10369t = new PAGTextView(context);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, m15117a(27.0f));
        if (i2 == 2) {
            layoutParams5 = new LinearLayout.LayoutParams(-2, m15117a(33.0f));
        }
        layoutParams5.leftMargin = m15117a(14.0f);
        this.f10369t.setEllipsize(TextUtils.TruncateAt.END);
        this.f10369t.setGravity(16);
        this.f10369t.setMaxWidth(m15117a(176.0f));
        this.f10369t.setSingleLine(true);
        this.f10369t.setTextColor(Color.parseColor("#ffffffff"));
        this.f10369t.setTextSize(17.0f);
        this.f10369t.setLayoutParams(layoutParams5);
        PAGLinearLayout pAGLinearLayout2 = new PAGLinearLayout(context);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams6.leftMargin = m15117a(14.0f);
        layoutParams6.topMargin = m15117a(10.0f);
        pAGLinearLayout2.setGravity(16);
        pAGLinearLayout2.setOrientation(0);
        pAGLinearLayout2.setLayoutParams(layoutParams6);
        this.f10372w = new TTRatingBar2(context, null);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-2, m15117a(14.0f));
        if (i2 == 2) {
            layoutParams7 = new LinearLayout.LayoutParams(-2, m15117a(20.0f));
        }
        layoutParams7.gravity = 17;
        this.f10372w.setLayoutParams(layoutParams7);
        if (i2 == 2) {
            this.f10371v = new PAGTextView(context);
            LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams8.leftMargin = m15117a(10.0f);
            this.f10371v.setEllipsize(TextUtils.TruncateAt.END);
            this.f10371v.setMaxWidth(m15117a(170.0f));
            this.f10371v.setSingleLine(true);
            this.f10371v.setText(C2535s.m13523a(context, "tt_comment_num"));
            this.f10371v.setTextColor(Color.parseColor("#ffffffff"));
            this.f10371v.setTextSize(15.0f);
            this.f10371v.setLayoutParams(layoutParams8);
        }
        PAGTextView pAGTextView = new PAGTextView(context);
        this.f10370u = pAGTextView;
        pAGTextView.setId(C3174i.f13160aw);
        RelativeLayout.LayoutParams layoutParams9 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams9.addRule(3, C3174i.f13159av);
        layoutParams9.topMargin = m15117a(30.0f);
        layoutParams9.addRule(1, C3174i.f13158au);
        if (i2 == 0) {
            layoutParams9.leftMargin = m15117a(20.0f);
            this.f10370u.setGravity(17);
        } else if (i2 == 2) {
            layoutParams9.leftMargin = m15117a(20.0f);
        }
        this.f10370u.setTextColor(Color.parseColor("#ffffff"));
        this.f10370u.setTextSize(17.0f);
        this.f10370u.setLayoutParams(layoutParams9);
        this.f10373x = new PAGTextView(context);
        RelativeLayout.LayoutParams layoutParams10 = new RelativeLayout.LayoutParams(-1, m15117a(40.0f));
        layoutParams10.addRule(3, C3174i.f13160aw);
        layoutParams10.addRule(14);
        layoutParams10.addRule(15);
        if (i2 == 0) {
            layoutParams10.leftMargin = m15117a(40.0f);
            layoutParams10.topMargin = m15117a(80.0f);
            layoutParams10.rightMargin = m15117a(40.0f);
        } else if (i2 == 2) {
            layoutParams10.leftMargin = m15117a(25.0f);
            layoutParams10.topMargin = m15117a(60.0f);
            layoutParams10.rightMargin = m15117a(25.0f);
        }
        layoutParams10.addRule(1, C3174i.f13158au);
        this.f10373x.setBackground(C2535s.m13528c(context, "tt_reward_video_download_btn_bg"));
        this.f10373x.setGravity(17);
        this.f10373x.setText(C2535s.m13523a(context, "tt_video_download_apk"));
        this.f10373x.setTextColor(Color.parseColor("#ffffff"));
        this.f10373x.setTextSize(15.0f);
        this.f10373x.setLayoutParams(layoutParams10);
        PAGLogoView pAGLogoView = new PAGLogoView(context);
        this.f10374y = pAGLogoView;
        pAGLogoView.setId(520093757);
        RelativeLayout.LayoutParams layoutParams11 = new RelativeLayout.LayoutParams(-2, m15117a(14.0f));
        layoutParams11.addRule(9);
        layoutParams11.addRule(12);
        layoutParams11.leftMargin = m15117a(16.0f);
        layoutParams11.bottomMargin = m15117a(20.0f);
        this.f10374y.setGravity(17);
        this.f10374y.setPadding(m15117a(2.0f), 0, 0, 0);
        this.f10374y.setLayoutParams(layoutParams11);
        pAGRelativeLayout.addView(this.f10367r);
        pAGRelativeLayout.addView(pAGRelativeLayout2);
        pAGRelativeLayout2.addView(this.f10368s);
        pAGRelativeLayout2.addView(pAGLinearLayout);
        pAGLinearLayout.addView(this.f10369t);
        pAGLinearLayout.addView(pAGLinearLayout2);
        pAGLinearLayout2.addView(this.f10372w);
        if (i2 == 2) {
            pAGLinearLayout2.addView(this.f10371v);
        }
        pAGRelativeLayout.addView(this.f10370u);
        pAGRelativeLayout.addView(this.f10373x);
        pAGRelativeLayout.addView(this.f10374y);
        return pAGRelativeLayout;
    }

    /* renamed from: d */
    private View m15126d(Context context) {
        PAGRelativeLayout pAGRelativeLayout = new PAGRelativeLayout(context);
        pAGRelativeLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        PAGRelativeLayout pAGRelativeLayout2 = new PAGRelativeLayout(context);
        pAGRelativeLayout2.setId(C3174i.f13159av);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, m15117a(70.0f));
        layoutParams.topMargin = m15117a(45.0f);
        layoutParams.leftMargin = m15117a(20.0f);
        layoutParams.rightMargin = m15117a(20.0f);
        pAGRelativeLayout2.setLayoutParams(layoutParams);
        TTRoundRectImageView tTRoundRectImageView = new TTRoundRectImageView(context);
        this.f10368s = tTRoundRectImageView;
        tTRoundRectImageView.setId(C3174i.f13156as);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(m15117a(65.0f), m15117a(65.0f));
        layoutParams2.addRule(9);
        layoutParams2.addRule(15);
        this.f10368s.setBackgroundColor(0);
        this.f10368s.setLayoutParams(layoutParams2);
        PAGLinearLayout pAGLinearLayout = new PAGLinearLayout(context);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -1);
        layoutParams3.addRule(1, C3174i.f13156as);
        pAGLinearLayout.setGravity(16);
        pAGLinearLayout.setOrientation(1);
        pAGLinearLayout.setLayoutParams(layoutParams3);
        this.f10369t = new PAGTextView(context);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, m15117a(27.0f));
        layoutParams4.leftMargin = m15117a(14.0f);
        this.f10369t.setEllipsize(TextUtils.TruncateAt.END);
        this.f10369t.setGravity(16);
        this.f10369t.setMaxWidth(m15117a(176.0f));
        this.f10369t.setSingleLine(true);
        this.f10369t.setTextColor(Color.parseColor("#ffffffff"));
        this.f10369t.setTextSize(17.0f);
        this.f10369t.setLayoutParams(layoutParams4);
        PAGLinearLayout pAGLinearLayout2 = new PAGLinearLayout(context);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams5.topMargin = m15117a(10.0f);
        pAGLinearLayout2.setGravity(16);
        pAGLinearLayout2.setOrientation(0);
        pAGLinearLayout2.setLayoutParams(layoutParams5);
        this.f10372w = new TTRatingBar2(context, null);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams6.leftMargin = m15117a(14.0f);
        layoutParams6.gravity = 17;
        this.f10372w.setLayoutParams(layoutParams6);
        this.f10371v = new PAGTextView(context);
        new LinearLayout.LayoutParams(-2, -2).leftMargin = m15117a(10.0f);
        this.f10371v.setEllipsize(TextUtils.TruncateAt.END);
        this.f10371v.setMaxWidth(m15117a(170.0f));
        this.f10371v.setSingleLine(true);
        this.f10371v.setText(C2535s.m13523a(context, "tt_comment_num"));
        this.f10371v.setTextColor(Color.parseColor("#ffffffff"));
        this.f10371v.setTextSize(13.0f);
        RatioImageView ratioImageView = new RatioImageView(context);
        this.f10367r = ratioImageView;
        ratioImageView.setId(C3174i.f13158au);
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams7.topMargin = m15117a(31.0f);
        layoutParams7.addRule(3, C3174i.f13159av);
        this.f10367r.setScaleType(ImageView.ScaleType.FIT_XY);
        this.f10367r.setLayoutParams(layoutParams7);
        PAGLogoView pAGLogoView = new PAGLogoView(context);
        this.f10374y = pAGLogoView;
        pAGLogoView.setId(520093757);
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-2, m15117a(14.0f));
        layoutParams8.addRule(8, C3174i.f13158au);
        layoutParams8.leftMargin = m15117a(5.0f);
        layoutParams8.bottomMargin = m15117a(5.0f);
        this.f10374y.setGravity(17);
        this.f10374y.setPadding(m15117a(2.0f), 0, 0, 0);
        this.f10374y.setLayoutParams(layoutParams8);
        PAGTextView pAGTextView = new PAGTextView(context);
        this.f10370u = pAGTextView;
        pAGTextView.setId(C3174i.f13160aw);
        RelativeLayout.LayoutParams layoutParams9 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams9.addRule(3, C3174i.f13158au);
        layoutParams9.leftMargin = m15117a(40.0f);
        layoutParams9.topMargin = m15117a(20.0f);
        layoutParams9.rightMargin = m15117a(40.0f);
        this.f10370u.setGravity(17);
        this.f10370u.setTextColor(Color.parseColor("#ffffff"));
        this.f10370u.setTextSize(17.0f);
        this.f10370u.setLayoutParams(layoutParams9);
        this.f10373x = new PAGTextView(context);
        RelativeLayout.LayoutParams layoutParams10 = new RelativeLayout.LayoutParams(-1, m15117a(40.0f));
        layoutParams10.addRule(3, C3174i.f13160aw);
        layoutParams10.addRule(13);
        layoutParams10.leftMargin = m15117a(40.0f);
        layoutParams10.topMargin = m15117a(35.0f);
        layoutParams10.rightMargin = m15117a(40.0f);
        this.f10373x.setBackground(C2535s.m13528c(context, "tt_reward_video_download_btn_bg"));
        this.f10373x.setGravity(17);
        this.f10373x.setText(C2535s.m13523a(context, "tt_video_download_apk"));
        this.f10373x.setTextColor(Color.parseColor("#ffffff"));
        this.f10373x.setTextSize(15.0f);
        this.f10373x.setLayoutParams(layoutParams10);
        pAGRelativeLayout.addView(pAGRelativeLayout2);
        pAGRelativeLayout2.addView(this.f10368s);
        pAGRelativeLayout2.addView(pAGLinearLayout);
        pAGLinearLayout.addView(this.f10369t);
        pAGLinearLayout.addView(pAGLinearLayout2);
        pAGLinearLayout2.addView(this.f10372w);
        pAGLinearLayout2.addView(this.f10371v);
        pAGRelativeLayout.addView(this.f10367r);
        pAGRelativeLayout.addView(this.f10374y);
        pAGRelativeLayout.addView(this.f10370u);
        pAGRelativeLayout.addView(this.f10373x);
        return pAGRelativeLayout;
    }

    /* renamed from: e */
    private View m15128e(Context context) {
        PAGRelativeLayout pAGRelativeLayout = new PAGRelativeLayout(context);
        pAGRelativeLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.f10367r = new RatioImageView(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        this.f10367r.setScaleType(ImageView.ScaleType.FIT_XY);
        this.f10367r.setLayoutParams(layoutParams);
        PAGRelativeLayout pAGRelativeLayout2 = new PAGRelativeLayout(context);
        this.f10375z = pAGRelativeLayout2;
        pAGRelativeLayout2.setId(C3174i.f13155ar);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, m15117a(100.0f));
        layoutParams2.addRule(12);
        layoutParams2.setMargins(m15117a(15.0f), m15117a(15.0f), m15117a(15.0f), m15117a(15.0f));
        this.f10375z.setBackgroundColor(Color.parseColor("#E4FFFFFF"));
        this.f10375z.setGravity(16);
        this.f10375z.setPadding(m15117a(15.0f), 0, 0, 0);
        this.f10375z.setLayoutParams(layoutParams2);
        TTRoundRectImageView tTRoundRectImageView = new TTRoundRectImageView(context);
        this.f10368s = tTRoundRectImageView;
        tTRoundRectImageView.setId(C3174i.f13156as);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(m15117a(69.0f), m15117a(69.0f));
        layoutParams3.addRule(9);
        layoutParams3.addRule(15);
        this.f10368s.setBackgroundColor(0);
        this.f10368s.setLayoutParams(layoutParams3);
        PAGLinearLayout pAGLinearLayout = new PAGLinearLayout(context);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -1);
        layoutParams4.addRule(1, C3174i.f13156as);
        pAGLinearLayout.setGravity(16);
        pAGLinearLayout.setOrientation(1);
        pAGLinearLayout.setLayoutParams(layoutParams4);
        this.f10369t = new PAGTextView(context);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, m15117a(27.0f));
        layoutParams5.leftMargin = m15117a(14.0f);
        this.f10369t.setEllipsize(TextUtils.TruncateAt.END);
        this.f10369t.setGravity(16);
        this.f10369t.setMaxWidth(m15117a(153.0f));
        this.f10369t.setSingleLine(true);
        this.f10369t.setTextColor(Color.parseColor("#ff000000"));
        this.f10369t.setTextSize(15.0f);
        this.f10369t.setLayoutParams(layoutParams5);
        this.f10370u = new PAGTextView(context);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams6.leftMargin = m15117a(14.0f);
        this.f10370u.setEllipsize(TextUtils.TruncateAt.END);
        this.f10370u.setGravity(16);
        this.f10370u.setMaxWidth(m15117a(153.0f));
        this.f10370u.setSingleLine(true);
        this.f10370u.setTextColor(Color.parseColor("#4A4A4A"));
        this.f10370u.setTextSize(14.0f);
        this.f10370u.setLayoutParams(layoutParams6);
        PAGTextView pAGTextView = new PAGTextView(context);
        this.f10373x = pAGTextView;
        pAGTextView.setId(C3174i.f13157at);
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(m15117a(80.0f), m15117a(36.0f));
        layoutParams7.addRule(11);
        layoutParams7.addRule(15);
        layoutParams7.rightMargin = m15117a(15.0f);
        this.f10373x.setBackground(C2535s.m13528c(context, "tt_download_corner_bg"));
        this.f10373x.setGravity(17);
        this.f10373x.setText(C2535s.m13523a(context, "tt_video_download_apk"));
        this.f10373x.setTextColor(Color.parseColor("#ffffff"));
        this.f10373x.setTextSize(15.0f);
        this.f10373x.setLayoutParams(layoutParams7);
        PAGLogoView pAGLogoView = new PAGLogoView(context);
        this.f10374y = pAGLogoView;
        pAGLogoView.setId(520093757);
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-2, m15117a(14.0f));
        layoutParams8.addRule(2, C3174i.f13155ar);
        layoutParams8.leftMargin = m15117a(16.0f);
        layoutParams8.bottomMargin = m15117a(10.0f);
        this.f10374y.setPadding(m15117a(2.0f), 0, 0, 0);
        this.f10374y.setLayoutParams(layoutParams8);
        pAGRelativeLayout.addView(this.f10367r);
        pAGRelativeLayout.addView(this.f10375z);
        this.f10375z.addView(this.f10368s);
        this.f10375z.addView(pAGLinearLayout);
        pAGLinearLayout.addView(this.f10369t);
        pAGLinearLayout.addView(this.f10370u);
        this.f10375z.addView(this.f10373x);
        pAGRelativeLayout.addView(this.f10374y);
        return pAGRelativeLayout;
    }

    /* renamed from: a */
    private int m15117a(float f2) {
        return C3165ad.m18372b(this.f10343a.f10090V, f2);
    }
}
