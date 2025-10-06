package com.bytedance.sdk.openadsdk.component.reward.view;

import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.bytedance.sdk.component.p179d.EnumC2414u;
import com.bytedance.sdk.component.p179d.InterfaceC2404k;
import com.bytedance.sdk.component.p179d.InterfaceC2408o;
import com.bytedance.sdk.component.p211g.AbstractRunnableC2513h;
import com.bytedance.sdk.component.utils.C2535s;
import com.bytedance.sdk.openadsdk.component.reward.p237a.C2784a;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGRelativeLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.p240b.AbstractC2860e;
import com.bytedance.sdk.openadsdk.core.p240b.AbstractC2862g;
import com.bytedance.sdk.openadsdk.core.widget.C3043c;
import com.bytedance.sdk.openadsdk.core.widget.TTRatingBar2;
import com.bytedance.sdk.openadsdk.core.widget.TTRoundRectImageView;
import com.bytedance.sdk.openadsdk.p221b.C2703c;
import com.bytedance.sdk.openadsdk.p259f.C3065b;
import com.bytedance.sdk.openadsdk.p259f.C3067d;
import com.bytedance.sdk.openadsdk.p268k.C3105c;
import com.bytedance.sdk.openadsdk.utils.C3164ac;
import com.bytedance.sdk.openadsdk.utils.C3165ad;
import com.bytedance.sdk.openadsdk.utils.C3174i;
import java.util.Locale;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class RFDownloadBarLayout extends PAGRelativeLayout {

    /* renamed from: a */
    private TTRatingBar2 f10622a;

    /* renamed from: b */
    private TextView f10623b;

    /* renamed from: c */
    private TextView f10624c;

    /* renamed from: d */
    private TTRoundRectImageView f10625d;

    /* renamed from: e */
    private TextView f10626e;

    /* renamed from: f */
    private boolean f10627f;

    /* renamed from: g */
    private C2784a f10628g;

    /* renamed from: h */
    private TextView f10629h;

    /* renamed from: d */
    private void m15311d() {
    }

    public RFDownloadBarLayout(Context context) {
        super(context);
        setVisibility(8);
    }

    /* renamed from: a */
    private static TTRoundRectImageView m15302a(Context context) {
        TTRoundRectImageView tTRoundRectImageView = new TTRoundRectImageView(context);
        tTRoundRectImageView.setBackgroundColor(0);
        tTRoundRectImageView.setId(C3174i.f13164b);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(C3165ad.m18372b(context, 69.0f), C3165ad.m18372b(context, 69.0f));
        layoutParams.addRule(20);
        layoutParams.addRule(9);
        layoutParams.addRule(15);
        tTRoundRectImageView.setLayoutParams(layoutParams);
        return tTRoundRectImageView;
    }

    /* renamed from: b */
    private static TextView m15305b(Context context) {
        PAGTextView pAGTextView = new PAGTextView(context);
        pAGTextView.setEllipsize(TextUtils.TruncateAt.END);
        pAGTextView.setGravity(16);
        pAGTextView.setSingleLine(true);
        pAGTextView.setTextColor(-1);
        pAGTextView.setTextSize(2, 17.0f);
        pAGTextView.setId(C3174i.f13191c);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, C3165ad.m18372b(context, 27.0f));
        layoutParams.leftMargin = C3165ad.m18372b(context, 14.0f);
        pAGTextView.setLayoutParams(layoutParams);
        return pAGTextView;
    }

    /* renamed from: a */
    private static TTRatingBar2 m15301a(Context context, int i2) {
        TTRatingBar2 tTRatingBar2 = new TTRatingBar2(context);
        tTRatingBar2.setId(C3174i.f13193e);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, C3165ad.m18372b(context, 14.0f));
        layoutParams.gravity = i2;
        tTRatingBar2.setLayoutParams(layoutParams);
        return tTRatingBar2;
    }

    /* renamed from: c */
    private static TextView m15307c(Context context) {
        PAGTextView pAGTextView = new PAGTextView(context);
        pAGTextView.setEllipsize(TextUtils.TruncateAt.END);
        pAGTextView.setSingleLine(true);
        pAGTextView.setTextColor(-1);
        pAGTextView.setTextSize(2, 13.0f);
        pAGTextView.setId(C3174i.f13192d);
        pAGTextView.setMaxWidth(C3165ad.m18372b(context, 72.0f));
        pAGTextView.setText(C2535s.m13526b(context, "tt_comment_num"));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = C3165ad.m18372b(context, 10.0f);
        pAGTextView.setLayoutParams(layoutParams);
        return pAGTextView;
    }

    /* renamed from: d */
    private static TextView m15310d(Context context) {
        PAGTextView pAGTextView = new PAGTextView(context);
        pAGTextView.setGravity(17);
        pAGTextView.setEllipsize(TextUtils.TruncateAt.END);
        pAGTextView.setLines(1);
        pAGTextView.setTextColor(-1);
        pAGTextView.setTextSize(2, 14.0f);
        pAGTextView.setBackgroundResource(C2535s.m13529d(context, "tt_reward_video_download_btn_bg"));
        pAGTextView.setId(520093705);
        pAGTextView.setPadding(C3165ad.m18372b(context, 10.0f), 0, C3165ad.m18372b(context, 10.0f), 0);
        pAGTextView.setText(C2535s.m13526b(context, "tt_video_mobile_go_detail"));
        return pAGTextView;
    }

    @Override // android.view.View
    public void setVisibility(int i2) {
        super.setVisibility(i2);
        if (i2 != 0 || this.f10627f) {
            return;
        }
        m15309c();
    }

    /* renamed from: c */
    private void m15309c() {
        TextView textView;
        this.f10627f = true;
        Context context = getContext();
        int mo16218B = this.f10628g.f10094a.mo16218B();
        if (mo16218B == 1) {
            m15312e();
        } else if (mo16218B == 3) {
            m15314g();
        } else if (mo16218B == 5) {
            m15313f();
        } else {
            m15315h();
        }
        m15311d();
        if (this.f10624c == null) {
            this.f10624c = (TextView) this.f10628g.f10090V.findViewById(520093705);
        }
        final AbstractC2944q abstractC2944q = this.f10628g.f10094a;
        TextView textView2 = this.f10624c;
        if (textView2 != null) {
            textView2.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.RFDownloadBarLayout.1
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                    int width = ((ViewGroup) RFDownloadBarLayout.this.f10624c.getParent()).getWidth();
                    if (width > 0) {
                        RFDownloadBarLayout.this.f10624c.setMaxWidth((int) (width * 0.45f));
                    }
                }
            });
            if (abstractC2944q.mo16320at()) {
                if (abstractC2944q.mo16321au() != null && TextUtils.isEmpty(abstractC2944q.mo16321au().m15697f())) {
                    C3165ad.m18358a((View) this.f10624c, 8);
                }
            } else {
                this.f10624c.setText(abstractC2944q.mo16218B() == 3 ? getButtonTextForNewStyleBar() : abstractC2944q.mo16249X());
            }
        }
        if (this.f10625d != null && abstractC2944q.mo16239N() != null && !TextUtils.isEmpty(abstractC2944q.mo16239N().m16133a())) {
            final String m16133a = abstractC2944q.mo16239N().m16133a();
            if (abstractC2944q.mo16320at()) {
                C3067d.m17703a(abstractC2944q.mo16239N()).mo12675a(EnumC2414u.BITMAP).mo12668a(new C3065b(abstractC2944q, abstractC2944q.mo16239N().m16133a(), new InterfaceC2408o<Bitmap>() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.RFDownloadBarLayout.2
                    @Override // com.bytedance.sdk.component.p179d.InterfaceC2408o
                    /* renamed from: a */
                    public void mo12076a(InterfaceC2404k<Bitmap> interfaceC2404k) {
                        if (interfaceC2404k == null || interfaceC2404k.mo12690b() == null) {
                            return;
                        }
                        if (RFDownloadBarLayout.this.f10625d != null) {
                            RFDownloadBarLayout.this.f10625d.setImageBitmap(interfaceC2404k.mo12690b());
                        }
                        C2703c.m14240b(abstractC2944q, RFDownloadBarLayout.this.f10628g.f10100g, "load_vast_icon_success", (JSONObject) null);
                    }

                    @Override // com.bytedance.sdk.component.p179d.InterfaceC2408o
                    /* renamed from: a */
                    public void mo12075a(int i2, String str, Throwable th) {
                        RFDownloadBarLayout.this.m15303a(i2, str, m16133a);
                    }
                }));
                if (abstractC2944q.mo16321au() != null && abstractC2944q.mo16321au().m15688b() != null) {
                    abstractC2944q.mo16321au().m15688b().m15778b(0L);
                }
            } else {
                C3105c.m17819a().m17822a(abstractC2944q.mo16239N(), this.f10625d, abstractC2944q);
            }
        }
        if (this.f10626e != null) {
            if (this.f10628g.f10103j == 1 && abstractC2944q.mo16301aa() != null && !TextUtils.isEmpty(abstractC2944q.mo16301aa().m16016b())) {
                this.f10626e.setText(abstractC2944q.mo16301aa().m16016b());
            } else {
                this.f10626e.setText(abstractC2944q.mo16247V());
            }
        }
        TextView textView3 = this.f10623b;
        if (textView3 != null) {
            C3165ad.m18364a(textView3, abstractC2944q, this.f10628g.f10091W, "tt_comment_num");
        }
        if (this.f10628g.f10103j == 1) {
            TextView textView4 = this.f10626e;
            if (textView4 != null) {
                textView4.setMaxWidth(C3165ad.m18372b(context, 153.0f));
            }
        } else {
            TextView textView5 = this.f10626e;
            if (textView5 != null) {
                textView5.setMaxWidth(C3165ad.m18372b(context, 404.0f));
            }
        }
        TTRatingBar2 tTRatingBar2 = this.f10622a;
        if (tTRatingBar2 != null) {
            C3165ad.m18366a((TextView) null, tTRatingBar2, abstractC2944q);
        }
        if (abstractC2944q.mo16320at() && (textView = this.f10629h) != null) {
            textView.setText(abstractC2944q.mo16248W());
        }
        if (this.f10628g.f10103j == 2 && abstractC2944q.mo16218B() == 1) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f10624c.getLayoutParams();
            layoutParams.height = C3165ad.m18372b(this.f10628g.f10091W, 55.0f);
            layoutParams.topMargin = C3165ad.m18372b(this.f10628g.f10091W, 20.0f);
            this.f10624c.setLayoutParams(layoutParams);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) getLayoutParams();
            layoutParams2.bottomMargin = C3165ad.m18372b(this.f10628g.f10091W, 12.0f);
            setLayoutParams(layoutParams2);
        }
        m15318b();
    }

    /* renamed from: a */
    public void m15316a() {
        Keyframe ofFloat = Keyframe.ofFloat(0.0f, 0.0f);
        Keyframe ofFloat2 = Keyframe.ofFloat(0.65f, 1.0f);
        Keyframe ofFloat3 = Keyframe.ofFloat(0.765f, 0.9f);
        Keyframe ofFloat4 = Keyframe.ofFloat(0.88f, 1.0f);
        Keyframe ofFloat5 = Keyframe.ofFloat(0.95f, 0.95f);
        Keyframe ofFloat6 = Keyframe.ofFloat(1.0f, 1.0f);
        ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(this, PropertyValuesHolder.ofKeyframe("scaleX", ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6), PropertyValuesHolder.ofKeyframe("scaleY", ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6));
        ofPropertyValuesHolder.setDuration(1000L);
        ofPropertyValuesHolder.start();
    }

    /* renamed from: a */
    public void m15317a(C2784a c2784a) {
        this.f10628g = c2784a;
        if (c2784a.f10094a.mo16218B() == 1) {
            m15309c();
        }
    }

    protected String getButtonTextForNewStyleBar() {
        boolean z;
        String mo16249X;
        String m18313g = C3164ac.m18313g(this.f10628g.f10091W);
        if (m18313g == null) {
            m18313g = "";
        }
        try {
            z = m18313g.equals(Locale.ENGLISH.getLanguage());
        } catch (Throwable unused) {
            z = false;
        }
        if (TextUtils.isEmpty(this.f10628g.f10094a.mo16249X())) {
            mo16249X = this.f10628g.f10094a.mo16238M() != 4 ? "View" : "Install";
        } else {
            mo16249X = this.f10628g.f10094a.mo16249X();
            if (mo16249X == null || !C3164ac.m18310f(mo16249X) || mo16249X.length() <= 2) {
                if (mo16249X != null && !C3164ac.m18310f(mo16249X) && mo16249X.length() > 7 && z) {
                    mo16249X = getCnOrEnBtnText();
                }
            } else if (z) {
                mo16249X = getCnOrEnBtnText();
            }
        }
        if (z && !C3164ac.m18310f(mo16249X)) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f10624c.getLayoutParams();
            layoutParams.bottomMargin = C3165ad.m18372b(this.f10628g.f10091W, 4.0f);
            this.f10624c.setLayoutParams(layoutParams);
        }
        return mo16249X;
    }

    private String getCnOrEnBtnText() {
        return this.f10628g.f10094a.mo16238M() != 4 ? "View" : "Install";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m15303a(final int i2, final String str, final String str2) {
        C2703c.m14204a(new AbstractRunnableC2513h("load_vast_icon_fail") { // from class: com.bytedance.sdk.openadsdk.component.reward.view.RFDownloadBarLayout.3
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("error_code", i2);
                    jSONObject.put("description", i2 + ":" + str);
                    jSONObject.put("url", str2);
                } catch (Throwable unused) {
                }
                C2703c.m14240b(RFDownloadBarLayout.this.f10628g.f10094a, RFDownloadBarLayout.this.f10628g.f10100g, "load_vast_icon_fail", jSONObject);
            }
        });
    }

    /* renamed from: b */
    public void m15318b() {
        AbstractC2860e m14821e = this.f10628g.f10080L.m14821e();
        final View.OnClickListener m14820d = this.f10628g.f10080L.m14820d();
        final AbstractC2944q abstractC2944q = this.f10628g.f10094a;
        if (abstractC2944q.mo16220C() == null) {
            return;
        }
        if (abstractC2944q.mo16218B() != 5 && this.f10624c != null) {
            if (abstractC2944q.mo16220C().f11248e) {
                this.f10624c.setOnClickListener(m14821e);
                this.f10624c.setOnTouchListener(m14821e);
            } else {
                this.f10624c.setOnClickListener(m14820d);
            }
        }
        if (abstractC2944q.mo16218B() == 1) {
            if (abstractC2944q.mo16220C().f11244a) {
                C3165ad.m18360a((View) this, (View.OnClickListener) m14821e, "TTBaseVideoActivity#mRlDownloadBar");
                C3165ad.m18361a((View) this, (View.OnTouchListener) m14821e, "TTBaseVideoActivity#mRlDownloadBar");
                this.f10626e.setOnClickListener(m14821e);
                this.f10626e.setOnTouchListener(m14821e);
                this.f10623b.setOnClickListener(m14821e);
                this.f10623b.setOnTouchListener(m14821e);
                this.f10622a.setOnClickListener(m14821e);
                this.f10622a.setOnTouchListener(m14821e);
                this.f10625d.setOnClickListener(m14821e);
                this.f10625d.setOnTouchListener(m14821e);
                return;
            }
            C3165ad.m18360a(this, m14820d, "TTBaseVideoActivity#mRlDownloadBar");
            this.f10626e.setOnClickListener(m14820d);
            this.f10623b.setOnClickListener(m14820d);
            this.f10622a.setOnClickListener(m14820d);
            this.f10625d.setOnClickListener(m14820d);
            return;
        }
        if (abstractC2944q.mo16218B() == 5) {
            String str = "VAST_ICON";
            if (abstractC2944q.mo16220C().f11248e) {
                AbstractC2862g abstractC2862g = new AbstractC2862g("VAST_ACTION_BUTTON", abstractC2944q.mo16321au(), m14821e) { // from class: com.bytedance.sdk.openadsdk.component.reward.view.RFDownloadBarLayout.4
                    @Override // com.bytedance.sdk.openadsdk.core.p240b.AbstractC2862g
                    /* renamed from: a */
                    public void mo15051a() {
                    }
                };
                AbstractC2862g abstractC2862g2 = new AbstractC2862g(str, abstractC2944q.mo16321au(), m14821e) { // from class: com.bytedance.sdk.openadsdk.component.reward.view.RFDownloadBarLayout.5
                    @Override // com.bytedance.sdk.openadsdk.core.p240b.AbstractC2862g
                    /* renamed from: a */
                    public void mo15051a() {
                    }
                };
                TextView textView = this.f10624c;
                if (textView != null) {
                    textView.setOnClickListener(abstractC2862g);
                    this.f10624c.setOnTouchListener(abstractC2862g);
                }
                TTRoundRectImageView tTRoundRectImageView = this.f10625d;
                if (tTRoundRectImageView != null) {
                    tTRoundRectImageView.setOnClickListener(abstractC2862g2);
                    this.f10625d.setOnTouchListener(abstractC2862g2);
                }
                TextView textView2 = this.f10626e;
                if (textView2 != null && !TextUtils.isEmpty(textView2.getText())) {
                    this.f10626e.setOnClickListener(abstractC2862g);
                    this.f10626e.setOnTouchListener(abstractC2862g);
                }
                TextView textView3 = this.f10629h;
                if (textView3 == null || TextUtils.isEmpty(textView3.getText())) {
                    return;
                }
                this.f10629h.setOnClickListener(abstractC2862g);
                this.f10629h.setOnTouchListener(abstractC2862g);
                return;
            }
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.RFDownloadBarLayout.6
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    View.OnClickListener onClickListener2 = m14820d;
                    if (onClickListener2 != null) {
                        onClickListener2.onClick(view);
                    }
                    if (view != null && "VAST_ICON".equals(view.getTag(570425345))) {
                        if (abstractC2944q.mo16321au() == null || abstractC2944q.mo16321au().m15688b() == null) {
                            return;
                        }
                        abstractC2944q.mo16321au().m15688b().m15774a(RFDownloadBarLayout.this.f10628g.f10075G.m14901g());
                        return;
                    }
                    if (abstractC2944q.mo16321au() != null) {
                        abstractC2944q.mo16321au().m15680a().m15822g(RFDownloadBarLayout.this.f10628g.f10075G.m14901g());
                    }
                }
            };
            TextView textView4 = this.f10624c;
            if (textView4 != null) {
                textView4.setOnClickListener(onClickListener);
            }
            TextView textView5 = this.f10626e;
            if (textView5 != null && !TextUtils.isEmpty(textView5.getText())) {
                this.f10626e.setOnClickListener(onClickListener);
            }
            TextView textView6 = this.f10629h;
            if (textView6 != null && !TextUtils.isEmpty(textView6.getText())) {
                this.f10629h.setOnClickListener(onClickListener);
            }
            TTRoundRectImageView tTRoundRectImageView2 = this.f10625d;
            if (tTRoundRectImageView2 != null) {
                tTRoundRectImageView2.setTag(570425345, "VAST_ICON");
                this.f10625d.setOnClickListener(m14820d);
                return;
            }
            return;
        }
        if (abstractC2944q.mo16220C().f11246c) {
            C3165ad.m18360a((View) this, (View.OnClickListener) m14821e, "TTBaseVideoActivity#mRlDownloadBar");
            C3165ad.m18361a((View) this, (View.OnTouchListener) m14821e, "TTBaseVideoActivity#mRlDownloadBar");
        } else {
            C3165ad.m18360a(this, m14820d, "TTBaseVideoActivity#mRlDownloadBar");
        }
    }

    /* renamed from: e */
    private void m15312e() {
        Context context = getContext();
        TTRoundRectImageView m15302a = m15302a(context);
        this.f10625d = m15302a;
        addView(m15302a);
        PAGLinearLayout pAGLinearLayout = new PAGLinearLayout(context);
        pAGLinearLayout.setOrientation(1);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -1);
        layoutParams.addRule(1, C3174i.f13164b);
        layoutParams.addRule(17, C3174i.f13164b);
        addView(pAGLinearLayout, layoutParams);
        TextView m15305b = m15305b(context);
        this.f10626e = m15305b;
        m15305b.setMaxWidth(C3165ad.m18372b(context, 176.0f));
        pAGLinearLayout.addView(this.f10626e);
        PAGLinearLayout pAGLinearLayout2 = new PAGLinearLayout(context);
        pAGLinearLayout2.setGravity(16);
        pAGLinearLayout2.setOrientation(0);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.leftMargin = C3165ad.m18372b(context, 14.0f);
        layoutParams2.topMargin = C3165ad.m18372b(context, 10.0f);
        pAGLinearLayout.addView(pAGLinearLayout2, layoutParams2);
        TTRatingBar2 m15301a = m15301a(context, 17);
        this.f10622a = m15301a;
        pAGLinearLayout2.addView(m15301a);
        TextView m15307c = m15307c(context);
        this.f10623b = m15307c;
        pAGLinearLayout2.addView(m15307c);
    }

    /* renamed from: f */
    private void m15313f() {
        Context context = getContext();
        TTRoundRectImageView m15302a = m15302a(context);
        this.f10625d = m15302a;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) m15302a.getLayoutParams();
        int m18372b = C3165ad.m18372b(context, 52.0f);
        layoutParams.height = m18372b;
        layoutParams.width = m18372b;
        addView(this.f10625d);
        PAGLinearLayout pAGLinearLayout = new PAGLinearLayout(context);
        pAGLinearLayout.setGravity(17);
        pAGLinearLayout.setId(C3174i.f13194f);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(C3165ad.m18372b(context, 100.0f), C3165ad.m18372b(context, 45.0f));
        layoutParams2.addRule(11);
        layoutParams2.addRule(21);
        layoutParams2.addRule(15);
        layoutParams2.rightMargin = C3165ad.m18372b(context, 15.0f);
        addView(pAGLinearLayout, layoutParams2);
        this.f10624c = m15310d(context);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, C3165ad.m18372b(context, 41.0f));
        layoutParams3.bottomMargin = C3165ad.m18372b(context, 3.0f);
        pAGLinearLayout.addView(this.f10624c, layoutParams3);
        PAGLinearLayout pAGLinearLayout2 = new PAGLinearLayout(context);
        pAGLinearLayout2.setGravity(16);
        pAGLinearLayout2.setOrientation(1);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -1);
        layoutParams4.addRule(0, C3174i.f13194f);
        layoutParams4.addRule(1, C3174i.f13164b);
        addView(pAGLinearLayout2, layoutParams4);
        TextView m15305b = m15305b(context);
        this.f10626e = m15305b;
        m15305b.setTextColor(Color.parseColor("#222222"));
        this.f10626e.setTextSize(2, 16.0f);
        LinearLayout.LayoutParams layoutParams5 = (LinearLayout.LayoutParams) this.f10626e.getLayoutParams();
        layoutParams5.width = -1;
        layoutParams5.height = C3165ad.m18372b(context, 22.0f);
        layoutParams5.leftMargin = C3165ad.m18372b(context, 10.0f);
        pAGLinearLayout2.addView(this.f10626e);
        PAGTextView pAGTextView = new PAGTextView(context);
        this.f10629h = pAGTextView;
        pAGTextView.setEllipsize(TextUtils.TruncateAt.END);
        this.f10629h.setSingleLine(true);
        this.f10629h.setTextColor(Color.parseColor("#4A4A4A"));
        this.f10629h.setTextSize(2, 14.0f);
        this.f10629h.setId(C3174i.f13195g);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-1, C3165ad.m18372b(context, 16.0f));
        layoutParams6.leftMargin = C3165ad.m18372b(context, 10.0f);
        layoutParams6.topMargin = C3165ad.m18372b(context, 5.0f);
        pAGLinearLayout2.addView(this.f10629h, layoutParams6);
    }

    /* renamed from: g */
    private void m15314g() {
        Context context = getContext();
        TTRoundRectImageView m15302a = m15302a(context);
        this.f10625d = m15302a;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) m15302a.getLayoutParams();
        int m18372b = C3165ad.m18372b(context, 52.0f);
        layoutParams.height = m18372b;
        layoutParams.width = m18372b;
        addView(this.f10625d);
        PAGLinearLayout pAGLinearLayout = new PAGLinearLayout(context);
        pAGLinearLayout.setId(C3174i.f13194f);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(C3165ad.m18372b(context, 76.0f), C3165ad.m18372b(context, 45.0f));
        layoutParams2.addRule(11);
        layoutParams2.addRule(21);
        layoutParams2.addRule(15);
        layoutParams2.rightMargin = C3165ad.m18372b(context, 15.0f);
        int[] iArr = {Color.parseColor("#0070FF")};
        C3043c.m17467a(pAGLinearLayout, new C3043c.a().m17468a(iArr[0]).m17471b(Color.parseColor("#80000000")).m17469a(iArr).m17472c(C3165ad.m18372b(context, 17.0f)).m17473d(0).m17474e(C3165ad.m18372b(context, 3.0f)));
        addView(pAGLinearLayout, layoutParams2);
        this.f10624c = m15310d(context);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -1);
        layoutParams3.bottomMargin = C3165ad.m18372b(context, 3.0f);
        pAGLinearLayout.addView(this.f10624c, layoutParams3);
        PAGLinearLayout pAGLinearLayout2 = new PAGLinearLayout(context);
        pAGLinearLayout2.setGravity(16);
        pAGLinearLayout2.setOrientation(1);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -1);
        layoutParams4.addRule(16, C3174i.f13194f);
        layoutParams4.addRule(0, C3174i.f13194f);
        layoutParams4.addRule(1, C3174i.f13164b);
        layoutParams4.addRule(17, C3174i.f13164b);
        addView(pAGLinearLayout2, layoutParams4);
        TextView m15305b = m15305b(context);
        this.f10626e = m15305b;
        m15305b.setTextColor(Color.parseColor("#222222"));
        this.f10626e.setTextSize(2, 16.0f);
        LinearLayout.LayoutParams layoutParams5 = (LinearLayout.LayoutParams) this.f10626e.getLayoutParams();
        layoutParams5.width = -1;
        layoutParams5.height = C3165ad.m18372b(context, 22.0f);
        layoutParams5.leftMargin = C3165ad.m18372b(context, 10.0f);
        pAGLinearLayout2.addView(this.f10626e);
        PAGLinearLayout pAGLinearLayout3 = new PAGLinearLayout(context);
        pAGLinearLayout3.setGravity(16);
        pAGLinearLayout3.setOrientation(0);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams6.leftMargin = C3165ad.m18372b(context, 14.0f);
        layoutParams6.topMargin = C3165ad.m18372b(context, 5.0f);
        pAGLinearLayout2.addView(pAGLinearLayout3, layoutParams6);
        TTRatingBar2 m15301a = m15301a(context, -1);
        this.f10622a = m15301a;
        ((LinearLayout.LayoutParams) m15301a.getLayoutParams()).height = C3165ad.m18372b(context, 12.0f);
        pAGLinearLayout3.addView(this.f10622a);
        TextView m15307c = m15307c(context);
        this.f10623b = m15307c;
        m15307c.setTextColor(Color.parseColor("#4A4A4A"));
        this.f10623b.setTextSize(2, 14.0f);
        this.f10623b.setMaxWidth(C3165ad.m18372b(context, 83.0f));
        ((LinearLayout.LayoutParams) this.f10623b.getLayoutParams()).height = C3165ad.m18372b(context, 20.0f);
        pAGLinearLayout3.addView(this.f10623b);
    }

    /* renamed from: h */
    private void m15315h() {
        Context context = getContext();
        TTRoundRectImageView m15302a = m15302a(context);
        this.f10625d = m15302a;
        addView(m15302a);
        TextView m15310d = m15310d(context);
        this.f10624c = m15310d;
        m15310d.setBackgroundResource(C2535s.m13529d(context, "tt_download_corner_bg"));
        this.f10624c.setMaxWidth(C3165ad.m18372b(context, 105.0f));
        this.f10624c.setText(C2535s.m13526b(context, "tt_video_download_apk"));
        this.f10624c.setTextSize(2, 17.0f);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, C3165ad.m18372b(context, 36.0f));
        layoutParams.addRule(21);
        layoutParams.addRule(11);
        layoutParams.addRule(15);
        layoutParams.rightMargin = C3165ad.m18372b(context, 15.0f);
        addView(this.f10624c, layoutParams);
        PAGLinearLayout pAGLinearLayout = new PAGLinearLayout(context);
        pAGLinearLayout.setGravity(16);
        pAGLinearLayout.setOrientation(1);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -1);
        layoutParams2.addRule(0, this.f10624c.getId());
        layoutParams2.addRule(16, this.f10624c.getId());
        layoutParams2.addRule(1, this.f10625d.getId());
        layoutParams2.addRule(17, this.f10625d.getId());
        addView(pAGLinearLayout, layoutParams2);
        TextView m15305b = m15305b(context);
        this.f10626e = m15305b;
        m15305b.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        pAGLinearLayout.addView(this.f10626e);
        PAGLinearLayout pAGLinearLayout2 = new PAGLinearLayout(context);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.leftMargin = C3165ad.m18372b(context, 14.0f);
        layoutParams3.topMargin = C3165ad.m18372b(context, 5.0f);
        pAGLinearLayout.addView(pAGLinearLayout2, layoutParams3);
        pAGLinearLayout2.setGravity(16);
        pAGLinearLayout2.setOrientation(0);
        TTRatingBar2 m15301a = m15301a(context, 17);
        this.f10622a = m15301a;
        pAGLinearLayout2.addView(m15301a);
        TextView m15307c = m15307c(context);
        this.f10623b = m15307c;
        m15307c.setTextColor(Color.parseColor("#4A4A4A"));
        this.f10623b.setTextSize(2, 11.0f);
        pAGLinearLayout2.addView(this.f10623b);
    }
}
