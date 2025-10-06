package com.bytedance.sdk.openadsdk.component.reward.p237a;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Paint;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.p179d.InterfaceC2403j;
import com.bytedance.sdk.component.p179d.InterfaceC2404k;
import com.bytedance.sdk.component.p179d.InterfaceC2408o;
import com.bytedance.sdk.component.utils.C2535s;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.component.reward.view.PAGLoadingBaseLayout;
import com.bytedance.sdk.openadsdk.component.reward.view.PAGPAGLoadingFourLayout;
import com.bytedance.sdk.openadsdk.component.reward.view.PAGPAGLoadingOneLayout;
import com.bytedance.sdk.openadsdk.component.reward.view.PAGPAGLoadingThreeLayout;
import com.bytedance.sdk.openadsdk.component.reward.view.PAGPAGLoadingTwoLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGProgressBar;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.model.C2947t;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.TTRoundRectImageView;
import com.bytedance.sdk.openadsdk.core.widget.TwoSemicirclesView;
import com.bytedance.sdk.openadsdk.p259f.C3065b;
import com.bytedance.sdk.openadsdk.p259f.C3067d;
import com.bytedance.sdk.openadsdk.utils.C3165ad;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: RewardFullVideoLoadingManager.java */
/* renamed from: com.bytedance.sdk.openadsdk.component.reward.a.k */
/* loaded from: classes2.dex */
public class C2794k {

    /* renamed from: a */
    TTRoundRectImageView f10205a;

    /* renamed from: b */
    TextView f10206b;

    /* renamed from: c */
    PAGProgressBar f10207c;

    /* renamed from: d */
    TextView f10208d;

    /* renamed from: e */
    private final AbstractC2944q f10209e;

    /* renamed from: f */
    private final Context f10210f;

    /* renamed from: g */
    private int f10211g = 0;

    /* renamed from: h */
    private PAGLoadingBaseLayout f10212h;

    /* renamed from: i */
    private LinearLayout f10213i;

    /* renamed from: j */
    private TwoSemicirclesView f10214j;

    /* renamed from: k */
    private TwoSemicirclesView f10215k;

    /* renamed from: l */
    private PAGLogoView f10216l;

    /* renamed from: m */
    private final String f10217m;

    /* renamed from: n */
    private final int f10218n;

    /* renamed from: o */
    private AnimatorSet f10219o;

    /* renamed from: p */
    private AnimatorSet f10220p;

    public C2794k(C2784a c2784a) {
        this.f10210f = c2784a.f10091W;
        this.f10209e = c2784a.f10094a;
        this.f10217m = c2784a.f10100g;
        this.f10218n = c2784a.f10103j;
    }

    /* renamed from: a */
    public void m14867a() {
        try {
            if (!AbstractC2944q.m16212c(this.f10209e) || C2947t.m16469k(this.f10209e)) {
                return;
            }
            try {
                this.f10211g = new JSONObject(this.f10209e.mo16232I().m16451j()).optInt("loading_page_type", 0);
            } catch (JSONException unused) {
            }
            int i2 = this.f10211g;
            if (i2 == 1) {
                m14857e();
                return;
            }
            if (i2 == 2) {
                m14858f();
            } else if (i2 == 3) {
                m14859g();
            } else {
                if (i2 != 4) {
                    return;
                }
                m14860h();
            }
        } catch (Throwable unused2) {
        }
    }

    /* renamed from: b */
    public void m14868b() {
        try {
            int i2 = this.f10211g;
            if (i2 == 1) {
                m14861i();
            } else if (i2 == 2) {
                m14862j();
            } else if (i2 == 3) {
                m14863k();
            } else if (i2 == 4) {
                m14864l();
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: e */
    private void m14857e() {
        PAGPAGLoadingOneLayout pAGPAGLoadingOneLayout = new PAGPAGLoadingOneLayout(this.f10210f);
        this.f10212h = pAGPAGLoadingOneLayout;
        this.f10205a = pAGPAGLoadingOneLayout.getLoadingIcon();
        this.f10206b = this.f10212h.getLoadingAppName();
        this.f10207c = this.f10212h.getLoadingProgressBar();
        this.f10208d = this.f10212h.getLoadingProgressNumber();
        this.f10216l = this.f10212h.getLoadingLogo();
        if (this.f10218n == 1 && this.f10209e.mo16301aa() != null && !TextUtils.isEmpty(this.f10209e.mo16301aa().m16016b())) {
            this.f10206b.setText(this.f10209e.mo16301aa().m16016b());
        } else if (!TextUtils.isEmpty(this.f10209e.mo16247V())) {
            this.f10206b.setText(this.f10209e.mo16247V());
        } else {
            this.f10206b.setVisibility(8);
        }
        m14865m();
        this.f10216l.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.k.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                TTWebsiteActivity.m13959a(C2794k.this.f10210f, C2794k.this.f10209e, C2794k.this.f10217m);
            }
        });
    }

    /* renamed from: f */
    private void m14858f() {
        PAGPAGLoadingTwoLayout pAGPAGLoadingTwoLayout = new PAGPAGLoadingTwoLayout(this.f10210f);
        this.f10212h = pAGPAGLoadingTwoLayout;
        this.f10205a = pAGPAGLoadingTwoLayout.getLoadingIcon();
        this.f10208d = this.f10212h.getLoadingProgressNumber();
        this.f10216l = this.f10212h.getLoadingLogo();
        m14865m();
        this.f10216l.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.k.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                TTWebsiteActivity.m13959a(C2794k.this.f10210f, C2794k.this.f10209e, C2794k.this.f10217m);
            }
        });
    }

    /* renamed from: g */
    private void m14859g() {
        PAGPAGLoadingThreeLayout pAGPAGLoadingThreeLayout = new PAGPAGLoadingThreeLayout(this.f10210f);
        this.f10212h = pAGPAGLoadingThreeLayout;
        this.f10213i = pAGPAGLoadingThreeLayout.getWaveContainer();
        this.f10208d = this.f10212h.getLoadingProgressNumber();
        PAGLogoView loadingLogo = this.f10212h.getLoadingLogo();
        this.f10216l = loadingLogo;
        loadingLogo.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.k.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                TTWebsiteActivity.m13959a(C2794k.this.f10210f, C2794k.this.f10209e, C2794k.this.f10217m);
            }
        });
    }

    /* renamed from: h */
    private void m14860h() {
        PAGPAGLoadingFourLayout pAGPAGLoadingFourLayout = new PAGPAGLoadingFourLayout(this.f10210f);
        this.f10212h = pAGPAGLoadingFourLayout;
        this.f10214j = pAGPAGLoadingFourLayout.getInnerCircle();
        this.f10215k = this.f10212h.getOuterCircle();
        this.f10214j.setRadius(C3165ad.m18372b(this.f10210f, 80.0f));
        Paint paintTwo = this.f10214j.getPaintTwo();
        paintTwo.setColor(Color.parseColor("#C4C4C4"));
        this.f10214j.setPaintTwo(paintTwo);
        this.f10215k.setRadius(C3165ad.m18372b(this.f10210f, 95.0f));
        Paint paintTwo2 = this.f10215k.getPaintTwo();
        paintTwo2.setStrokeWidth(6.0f);
        paintTwo2.setColor(Color.parseColor("#118BFF"));
        this.f10215k.setPaintTwo(paintTwo2);
        this.f10208d = this.f10212h.getLoadingProgressNumber();
        PAGLogoView loadingLogo = this.f10212h.getLoadingLogo();
        this.f10216l = loadingLogo;
        loadingLogo.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.k.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                TTWebsiteActivity.m13959a(C2794k.this.f10210f, C2794k.this.f10209e, C2794k.this.f10217m);
            }
        });
    }

    /* renamed from: i */
    private void m14861i() {
        m14866n();
    }

    /* renamed from: j */
    private void m14862j() {
        Context context = this.f10210f;
        this.f10205a.setAnimation(AnimationUtils.loadAnimation(context, C2535s.m13535j(context, "tt_loading_two_icon_scale")));
        m14866n();
    }

    /* renamed from: k */
    private void m14863k() {
        this.f10219o = new AnimatorSet();
        LinearLayout linearLayout = this.f10213i;
        if (linearLayout != null) {
            ObjectAnimator duration = ObjectAnimator.ofFloat(linearLayout.getChildAt(0), "translationY", -9.0f, 9.0f).setDuration(300L);
            duration.setRepeatMode(2);
            duration.setRepeatCount(-1);
            AnimatorSet.Builder play = this.f10219o.play(duration);
            for (int i2 = 1; i2 < this.f10213i.getChildCount(); i2++) {
                float f2 = i2 % 2 == 0 ? 9.0f : -9.0f;
                ObjectAnimator duration2 = ObjectAnimator.ofFloat(this.f10213i.getChildAt(i2), "translationY", -f2, f2).setDuration(300L);
                duration2.setRepeatMode(2);
                duration2.setRepeatCount(-1);
                play = play.with(duration2);
            }
            this.f10219o.start();
        }
        m14866n();
    }

    /* renamed from: l */
    private void m14864l() {
        this.f10219o = new AnimatorSet();
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.f10214j, "rotation", 0.0f, 360.0f).setDuration(1500L);
        duration.setInterpolator(new LinearInterpolator());
        duration.setRepeatCount(-1);
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(this.f10215k, "rotation", 0.0f, 360.0f).setDuration(2500L);
        duration2.setRepeatCount(-1);
        this.f10219o.playTogether(duration, duration2);
        this.f10219o.start();
        m14866n();
    }

    /* renamed from: m */
    private void m14865m() {
        if (this.f10209e.mo16239N() != null && !TextUtils.isEmpty(this.f10209e.mo16239N().m16133a())) {
            try {
                InterfaceC2403j m17703a = C3067d.m17703a(this.f10209e.mo16239N());
                AbstractC2944q abstractC2944q = this.f10209e;
                m17703a.mo12668a(new C3065b(abstractC2944q, abstractC2944q.mo16239N().m16133a(), new a(this.f10205a)));
                return;
            } catch (Throwable unused) {
                this.f10205a.setVisibility(8);
                return;
            }
        }
        this.f10205a.setVisibility(8);
    }

    /* renamed from: n */
    private void m14866n() {
        ValueAnimator ofInt = ValueAnimator.ofInt(1, 80);
        ofInt.setDuration(2000L);
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.k.5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (C2794k.this.f10207c != null) {
                    C2794k.this.f10207c.setProgress(intValue);
                }
                C2794k.this.f10208d.setText(String.valueOf(intValue));
            }
        });
        ValueAnimator ofInt2 = ValueAnimator.ofInt(81, 99);
        ofInt2.setDuration(3000L);
        ofInt2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.k.6
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (C2794k.this.f10207c != null) {
                    C2794k.this.f10207c.setProgress(intValue);
                }
                C2794k.this.f10208d.setText(String.valueOf(intValue));
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        this.f10220p = animatorSet;
        animatorSet.play(ofInt).before(ofInt2);
        this.f10220p.start();
    }

    /* renamed from: c */
    public void m14869c() {
        AnimatorSet animatorSet = this.f10219o;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = this.f10220p;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
    }

    /* renamed from: d */
    public View m14870d() {
        return this.f10212h;
    }

    /* compiled from: RewardFullVideoLoadingManager.java */
    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.a.k$a */
    private static class a implements InterfaceC2408o<Bitmap> {

        /* renamed from: a */
        private final WeakReference<ImageView> f10227a;

        public a(ImageView imageView) {
            this.f10227a = new WeakReference<>(imageView);
        }

        @Override // com.bytedance.sdk.component.p179d.InterfaceC2408o
        /* renamed from: a */
        public void mo12076a(InterfaceC2404k<Bitmap> interfaceC2404k) {
            ImageView imageView = this.f10227a.get();
            if (imageView == null) {
                return;
            }
            if (interfaceC2404k != null) {
                try {
                    if (interfaceC2404k.mo12690b() != null) {
                        imageView.setImageBitmap(interfaceC2404k.mo12690b());
                    }
                } catch (Throwable unused) {
                    imageView.setVisibility(8);
                    return;
                }
            }
            imageView.setVisibility(8);
        }

        @Override // com.bytedance.sdk.component.p179d.InterfaceC2408o
        /* renamed from: a */
        public void mo12075a(int i2, String str, Throwable th) {
            ImageView imageView = this.f10227a.get();
            if (imageView == null) {
                return;
            }
            imageView.setVisibility(8);
        }
    }
}
