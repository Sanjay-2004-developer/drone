package com.bytedance.sdk.openadsdk.component.reward.top;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.bytedance.sdk.component.adexpress.C2172d;
import com.bytedance.sdk.component.utils.C2535s;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.model.C2942o;
import com.bytedance.sdk.openadsdk.core.widget.ShadowImageView;
import com.bytedance.sdk.openadsdk.core.widget.ShadowTextView;
import com.bytedance.sdk.openadsdk.utils.C3165ad;

/* loaded from: classes2.dex */
public class TopLayoutDislike2 extends PAGLinearLayout implements InterfaceC2825a<TopLayoutDislike2> {

    /* renamed from: a */
    private View f10579a;

    /* renamed from: b */
    private ImageView f10580b;

    /* renamed from: c */
    private ShadowImageView f10581c;

    /* renamed from: d */
    private TextView f10582d;

    /* renamed from: e */
    private int f10583e;

    /* renamed from: f */
    private int f10584f;

    /* renamed from: g */
    private boolean f10585g;

    /* renamed from: h */
    private boolean f10586h;

    /* renamed from: i */
    private InterfaceC2826b f10587i;

    /* renamed from: j */
    private boolean f10588j;

    /* renamed from: k */
    private boolean f10589k;

    /* renamed from: l */
    private CharSequence f10590l;

    /* renamed from: m */
    private boolean f10591m;

    public TopLayoutDislike2(Context context) {
        this(context, null);
    }

    public TopLayoutDislike2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TopLayoutDislike2(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f10590l = "";
        setOrientation(0);
    }

    public void setShouldShowSkipTime(boolean z) {
        this.f10588j = z;
    }

    /* renamed from: a */
    public TopLayoutDislike2 m15258a(boolean z, AbstractC2944q abstractC2944q) {
        m15250a(abstractC2944q);
        this.f10579a.setVisibility(0);
        ((ImageView) this.f10579a).setImageResource(C2535s.m13529d(C2985o.m16723a(), "tt_reward_full_feedback"));
        this.f10580b.setImageResource(C2535s.m13529d(C2985o.m16723a(), "tt_skip_btn"));
        if (this.f10580b.getDrawable() != null) {
            this.f10580b.getDrawable().setAutoMirrored(true);
        }
        this.f10580b.setVisibility(8);
        this.f10583e = abstractC2944q.mo16236K() == null ? 0 : ((int) abstractC2944q.mo16236K().m10554f()) * abstractC2944q.mo16236K().m10577w();
        if (C2942o.m16152c(abstractC2944q) && abstractC2944q.mo16380i() != null) {
            this.f10583e = (int) abstractC2944q.mo16380i().m16200b();
        }
        if (this.f10583e <= 0) {
            this.f10583e = 10;
        }
        if (abstractC2944q.mo16293aS() == 8 && abstractC2944q.mo16222D() != null) {
            this.f10584f = C2985o.m16727d().mo16909q(abstractC2944q.mo16222D().getCodeId());
        } else {
            this.f10584f = C2985o.m16727d().mo16895j(abstractC2944q.mo16222D().getCodeId());
        }
        int i2 = this.f10584f;
        this.f10588j = i2 == -1 || i2 >= this.f10583e;
        if (abstractC2944q.mo16320at()) {
            this.f10579a.setVisibility(8);
            this.f10585g = true;
        }
        this.f10582d.setVisibility(0);
        this.f10582d.setText("");
        this.f10582d.setEnabled(false);
        this.f10582d.setClickable(false);
        m15257g();
        return this;
    }

    /* renamed from: a */
    private void m15250a(AbstractC2944q abstractC2944q) {
        m15256f();
    }

    /* renamed from: f */
    private void m15256f() {
        this.f10581c = new ShadowImageView(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(C3165ad.m18372b(getContext(), 28.0f), C3165ad.m18372b(getContext(), 28.0f));
        layoutParams.leftMargin = C3165ad.m18372b(getContext(), 16.0f);
        layoutParams.topMargin = C3165ad.m18372b(getContext(), 20.0f);
        this.f10581c.setLayoutParams(layoutParams);
        this.f10581c.setScaleType(ImageView.ScaleType.CENTER);
        ShadowImageView shadowImageView = new ShadowImageView(getContext());
        this.f10579a = shadowImageView;
        shadowImageView.setId(520093713);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(C3165ad.m18372b(getContext(), 28.0f), C3165ad.m18372b(getContext(), 28.0f));
        layoutParams2.topMargin = C3165ad.m18372b(getContext(), 20.0f);
        layoutParams2.leftMargin = C3165ad.m18372b(getContext(), 16.0f);
        this.f10579a.setLayoutParams(layoutParams2);
        ((ImageView) this.f10579a).setScaleType(ImageView.ScaleType.CENTER);
        View view = new View(getContext());
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, 0);
        layoutParams3.weight = 1.0f;
        view.setLayoutParams(layoutParams3);
        ShadowTextView shadowTextView = new ShadowTextView(getContext());
        this.f10582d = shadowTextView;
        shadowTextView.setId(520093714);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, C3165ad.m18372b(getContext(), 28.0f));
        layoutParams4.topMargin = C3165ad.m18372b(getContext(), 20.0f);
        int m18372b = C3165ad.m18372b(getContext(), 16.0f);
        layoutParams2.rightMargin = m18372b;
        layoutParams4.rightMargin = m18372b;
        this.f10582d.setLayoutParams(layoutParams4);
        this.f10582d.setGravity(17);
        this.f10582d.setTextColor(Color.parseColor("#ffffff"));
        this.f10582d.setTextSize(14.0f);
        this.f10582d.setVisibility(8);
        this.f10580b = new ShadowImageView(getContext());
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(C3165ad.m18372b(getContext(), 28.0f), C3165ad.m18372b(getContext(), 28.0f));
        layoutParams5.topMargin = C3165ad.m18372b(getContext(), 20.0f);
        layoutParams5.rightMargin = C3165ad.m18372b(getContext(), 16.0f);
        this.f10580b.setLayoutParams(layoutParams5);
        this.f10580b.setPadding(C3165ad.m18372b(getContext(), 4.0f), C3165ad.m18372b(getContext(), 4.0f), C3165ad.m18372b(getContext(), 4.0f), C3165ad.m18372b(getContext(), 4.0f));
        this.f10580b.setScaleType(ImageView.ScaleType.CENTER_CROP);
        addView(this.f10581c);
        addView(this.f10579a);
        addView(view);
        addView(this.f10582d);
        addView(this.f10580b);
    }

    /* renamed from: g */
    private void m15257g() {
        View view = this.f10579a;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.top.TopLayoutDislike2.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (TopLayoutDislike2.this.f10587i != null) {
                        TopLayoutDislike2.this.f10587i.mo13794c(view2);
                    }
                }
            });
        }
        ShadowImageView shadowImageView = this.f10581c;
        if (shadowImageView != null) {
            shadowImageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.top.TopLayoutDislike2.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    int m13529d;
                    TopLayoutDislike2.this.f10586h = !r0.f10586h;
                    if (TopLayoutDislike2.this.f10580b != null) {
                        m13529d = TopLayoutDislike2.this.f10586h ? C2535s.m13529d(TopLayoutDislike2.this.getContext(), "tt_reward_full_mute") : C2535s.m13529d(TopLayoutDislike2.this.getContext(), "tt_reward_full_unmute");
                    } else {
                        m13529d = TopLayoutDislike2.this.f10586h ? C2535s.m13529d(TopLayoutDislike2.this.getContext(), "tt_mute_wrapper") : C2535s.m13529d(TopLayoutDislike2.this.getContext(), "tt_unmute_wrapper");
                    }
                    TopLayoutDislike2.this.f10581c.setImageResource(m13529d);
                    if (TopLayoutDislike2.this.f10581c.getDrawable() != null) {
                        TopLayoutDislike2.this.f10581c.getDrawable().setAutoMirrored(true);
                    }
                    if (TopLayoutDislike2.this.f10587i != null) {
                        TopLayoutDislike2.this.f10587i.mo13793b(view2);
                    }
                }
            });
        }
        ImageView imageView = this.f10580b;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.top.TopLayoutDislike2.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (TopLayoutDislike2.this.f10587i != null) {
                        TopLayoutDislike2.this.f10587i.mo13792a(view2);
                    }
                }
            });
            return;
        }
        TextView textView = this.f10582d;
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.top.TopLayoutDislike2.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (TopLayoutDislike2.this.f10587i != null) {
                        TopLayoutDislike2.this.f10587i.mo13792a(view2);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.InterfaceC2825a
    public void setShowSkip(boolean z) {
        TextView textView = this.f10582d;
        if (textView != null) {
            if (!z) {
                textView.setText("");
            }
            if (this.f10580b.getVisibility() == 4) {
                return;
            }
            this.f10589k = !z;
            this.f10580b.setVisibility((z && this.f10591m) ? 0 : 8);
            this.f10582d.setVisibility(z ? 0 : 8);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.InterfaceC2825a
    public void setSkipEnable(boolean z) {
        ImageView imageView = this.f10580b;
        if (imageView != null) {
            imageView.setEnabled(z);
            this.f10580b.setClickable(z);
            return;
        }
        TextView textView = this.f10582d;
        if (textView != null) {
            textView.setEnabled(z);
            this.f10582d.setClickable(z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.InterfaceC2825a
    public void setShowSound(boolean z) {
        ShadowImageView shadowImageView = this.f10581c;
        if (shadowImageView != null) {
            shadowImageView.setVisibility(z ? 0 : 8);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.InterfaceC2825a
    public void setSoundMute(boolean z) {
        int m13529d;
        this.f10586h = z;
        if (this.f10580b != null) {
            if (z) {
                m13529d = C2535s.m13529d(getContext(), "tt_reward_full_mute");
            } else {
                m13529d = C2535s.m13529d(getContext(), "tt_reward_full_unmute");
            }
        } else if (z) {
            m13529d = C2535s.m13529d(getContext(), "tt_mute_wrapper");
        } else {
            m13529d = C2535s.m13529d(getContext(), "tt_unmute_wrapper");
        }
        this.f10581c.setImageResource(m13529d);
        if (this.f10581c.getDrawable() != null) {
            this.f10581c.getDrawable().setAutoMirrored(true);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.InterfaceC2825a
    /* renamed from: a */
    public void mo15260a(CharSequence charSequence, CharSequence charSequence2) {
        int parseInt;
        if (!TextUtils.isEmpty(charSequence)) {
            this.f10590l = charSequence;
        }
        if (this.f10580b != null) {
            this.f10591m = true;
            if (this.f10588j) {
                this.f10582d.setText(((Object) this.f10590l) + ApsMetricsDataMap.APSMETRICS_FIELD_SDK);
                m15251a(false);
                return;
            }
            String str = (String) this.f10590l;
            try {
                int i2 = this.f10584f;
                if (i2 == 0) {
                    parseInt = Integer.parseInt(str);
                } else {
                    parseInt = i2 - (this.f10583e - Integer.parseInt(str));
                }
                if (parseInt > 0) {
                    if (this.f10584f == 0) {
                        m15251a(false);
                        return;
                    } else {
                        this.f10582d.setText(String.format(C2535s.m13523a(C2172d.m11568a(), "tt_reward_full_skip"), Integer.valueOf(parseInt)));
                        m15251a(true);
                        return;
                    }
                }
                this.f10582d.setText(((Object) this.f10590l) + ApsMetricsDataMap.APSMETRICS_FIELD_SDK);
                m15251a(false);
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a */
    private void m15251a(boolean z) {
        if (this.f10589k) {
            return;
        }
        if (this.f10588j) {
            this.f10580b.setVisibility(8);
            this.f10582d.setVisibility(0);
        } else if (z) {
            this.f10582d.setVisibility(0);
            this.f10580b.setVisibility(8);
        } else {
            this.f10580b.setVisibility(0);
            this.f10582d.setVisibility(8);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.InterfaceC2825a
    public void setSkipText(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            return;
        }
        this.f10582d.setText(charSequence);
        ImageView imageView = this.f10580b;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.InterfaceC2825a
    public void setShowDislike(boolean z) {
        View view = this.f10579a;
        if (view == null || this.f10585g) {
            return;
        }
        view.setVisibility(z ? 0 : 8);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.InterfaceC2825a
    public void setListener(InterfaceC2826b interfaceC2826b) {
        this.f10587i = interfaceC2826b;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.InterfaceC2825a
    /* renamed from: a */
    public void mo15259a() {
        ImageView imageView = this.f10580b;
        if (imageView != null) {
            imageView.performClick();
        }
        TextView textView = this.f10582d;
        if (textView != null) {
            textView.performClick();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.InterfaceC2825a
    /* renamed from: b */
    public void mo15261b() {
        ShadowImageView shadowImageView = this.f10581c;
        if (shadowImageView != null) {
            shadowImageView.performClick();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.InterfaceC2825a
    /* renamed from: d */
    public void mo15263d() {
        this.f10582d.setVisibility(0);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.InterfaceC2825a
    /* renamed from: e */
    public void mo15264e() {
        ImageView imageView = this.f10580b;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        this.f10582d.setVisibility(8);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.InterfaceC2825a
    /* renamed from: c */
    public void mo15262c() {
        this.f10582d.setWidth(20);
        this.f10582d.setVisibility(4);
        this.f10580b.setVisibility(4);
        this.f10589k = true;
    }
}
