package com.bytedance.sdk.openadsdk.component.reward.a;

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
import com.bytedance.sdk.component.d.o;
import com.bytedance.sdk.component.utils.s;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.component.reward.view.PAGLoadingBaseLayout;
import com.bytedance.sdk.openadsdk.component.reward.view.PAGPAGLoadingFourLayout;
import com.bytedance.sdk.openadsdk.component.reward.view.PAGPAGLoadingOneLayout;
import com.bytedance.sdk.openadsdk.component.reward.view.PAGPAGLoadingThreeLayout;
import com.bytedance.sdk.openadsdk.component.reward.view.PAGPAGLoadingTwoLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGProgressBar;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.model.t;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.TTRoundRectImageView;
import com.bytedance.sdk.openadsdk.core.widget.TwoSemicirclesView;
import com.bytedance.sdk.openadsdk.utils.ad;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: RewardFullVideoLoadingManager.java */
/* loaded from: classes2.dex */
public class k {

    /* renamed from: a, reason: collision with root package name */
    TTRoundRectImageView f5316a;

    /* renamed from: b, reason: collision with root package name */
    TextView f5317b;

    /* renamed from: c, reason: collision with root package name */
    PAGProgressBar f5318c;

    /* renamed from: d, reason: collision with root package name */
    TextView f5319d;

    /* renamed from: e, reason: collision with root package name */
    private final q f5320e;

    /* renamed from: f, reason: collision with root package name */
    private final Context f5321f;

    /* renamed from: g, reason: collision with root package name */
    private int f5322g = 0;

    /* renamed from: h, reason: collision with root package name */
    private PAGLoadingBaseLayout f5323h;

    /* renamed from: i, reason: collision with root package name */
    private LinearLayout f5324i;

    /* renamed from: j, reason: collision with root package name */
    private TwoSemicirclesView f5325j;

    /* renamed from: k, reason: collision with root package name */
    private TwoSemicirclesView f5326k;

    /* renamed from: l, reason: collision with root package name */
    private PAGLogoView f5327l;

    /* renamed from: m, reason: collision with root package name */
    private final String f5328m;

    /* renamed from: n, reason: collision with root package name */
    private final int f5329n;

    /* renamed from: o, reason: collision with root package name */
    private AnimatorSet f5330o;

    /* renamed from: p, reason: collision with root package name */
    private AnimatorSet f5331p;

    public k(com.bytedance.sdk.openadsdk.component.reward.a.a aVar) {
        this.f5321f = aVar.W;
        this.f5320e = aVar.f5216a;
        this.f5328m = aVar.f5222g;
        this.f5329n = aVar.f5225j;
    }

    public void a() {
        try {
            if (!q.c(this.f5320e) || t.k(this.f5320e)) {
                return;
            }
            try {
                this.f5322g = new JSONObject(this.f5320e.I().j()).optInt("loading_page_type", 0);
            } catch (JSONException unused) {
            }
            int i2 = this.f5322g;
            if (i2 == 1) {
                e();
                return;
            }
            if (i2 == 2) {
                f();
            } else if (i2 == 3) {
                g();
            } else {
                if (i2 != 4) {
                    return;
                }
                h();
            }
        } catch (Throwable unused2) {
        }
    }

    public void b() {
        try {
            int i2 = this.f5322g;
            if (i2 == 1) {
                i();
            } else if (i2 == 2) {
                j();
            } else if (i2 == 3) {
                k();
            } else if (i2 == 4) {
                l();
            }
        } catch (Throwable unused) {
        }
    }

    private void e() {
        PAGPAGLoadingOneLayout pAGPAGLoadingOneLayout = new PAGPAGLoadingOneLayout(this.f5321f);
        this.f5323h = pAGPAGLoadingOneLayout;
        this.f5316a = pAGPAGLoadingOneLayout.getLoadingIcon();
        this.f5317b = this.f5323h.getLoadingAppName();
        this.f5318c = this.f5323h.getLoadingProgressBar();
        this.f5319d = this.f5323h.getLoadingProgressNumber();
        this.f5327l = this.f5323h.getLoadingLogo();
        if (this.f5329n == 1 && this.f5320e.aa() != null && !TextUtils.isEmpty(this.f5320e.aa().b())) {
            this.f5317b.setText(this.f5320e.aa().b());
        } else if (!TextUtils.isEmpty(this.f5320e.V())) {
            this.f5317b.setText(this.f5320e.V());
        } else {
            this.f5317b.setVisibility(8);
        }
        m();
        this.f5327l.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.k.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                TTWebsiteActivity.a(k.this.f5321f, k.this.f5320e, k.this.f5328m);
            }
        });
    }

    private void f() {
        PAGPAGLoadingTwoLayout pAGPAGLoadingTwoLayout = new PAGPAGLoadingTwoLayout(this.f5321f);
        this.f5323h = pAGPAGLoadingTwoLayout;
        this.f5316a = pAGPAGLoadingTwoLayout.getLoadingIcon();
        this.f5319d = this.f5323h.getLoadingProgressNumber();
        this.f5327l = this.f5323h.getLoadingLogo();
        m();
        this.f5327l.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.k.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                TTWebsiteActivity.a(k.this.f5321f, k.this.f5320e, k.this.f5328m);
            }
        });
    }

    private void g() {
        PAGPAGLoadingThreeLayout pAGPAGLoadingThreeLayout = new PAGPAGLoadingThreeLayout(this.f5321f);
        this.f5323h = pAGPAGLoadingThreeLayout;
        this.f5324i = pAGPAGLoadingThreeLayout.getWaveContainer();
        this.f5319d = this.f5323h.getLoadingProgressNumber();
        PAGLogoView loadingLogo = this.f5323h.getLoadingLogo();
        this.f5327l = loadingLogo;
        loadingLogo.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.k.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                TTWebsiteActivity.a(k.this.f5321f, k.this.f5320e, k.this.f5328m);
            }
        });
    }

    private void h() {
        PAGPAGLoadingFourLayout pAGPAGLoadingFourLayout = new PAGPAGLoadingFourLayout(this.f5321f);
        this.f5323h = pAGPAGLoadingFourLayout;
        this.f5325j = pAGPAGLoadingFourLayout.getInnerCircle();
        this.f5326k = this.f5323h.getOuterCircle();
        this.f5325j.setRadius(ad.b(this.f5321f, 80.0f));
        Paint paintTwo = this.f5325j.getPaintTwo();
        paintTwo.setColor(Color.parseColor("#C4C4C4"));
        this.f5325j.setPaintTwo(paintTwo);
        this.f5326k.setRadius(ad.b(this.f5321f, 95.0f));
        Paint paintTwo2 = this.f5326k.getPaintTwo();
        paintTwo2.setStrokeWidth(6.0f);
        paintTwo2.setColor(Color.parseColor("#118BFF"));
        this.f5326k.setPaintTwo(paintTwo2);
        this.f5319d = this.f5323h.getLoadingProgressNumber();
        PAGLogoView loadingLogo = this.f5323h.getLoadingLogo();
        this.f5327l = loadingLogo;
        loadingLogo.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.k.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                TTWebsiteActivity.a(k.this.f5321f, k.this.f5320e, k.this.f5328m);
            }
        });
    }

    private void i() {
        n();
    }

    private void j() {
        Context context = this.f5321f;
        this.f5316a.setAnimation(AnimationUtils.loadAnimation(context, s.j(context, "tt_loading_two_icon_scale")));
        n();
    }

    private void k() {
        this.f5330o = new AnimatorSet();
        LinearLayout linearLayout = this.f5324i;
        if (linearLayout != null) {
            ObjectAnimator duration = ObjectAnimator.ofFloat(linearLayout.getChildAt(0), "translationY", -9.0f, 9.0f).setDuration(300L);
            duration.setRepeatMode(2);
            duration.setRepeatCount(-1);
            AnimatorSet.Builder play = this.f5330o.play(duration);
            for (int i2 = 1; i2 < this.f5324i.getChildCount(); i2++) {
                float f2 = i2 % 2 == 0 ? 9.0f : -9.0f;
                ObjectAnimator duration2 = ObjectAnimator.ofFloat(this.f5324i.getChildAt(i2), "translationY", -f2, f2).setDuration(300L);
                duration2.setRepeatMode(2);
                duration2.setRepeatCount(-1);
                play = play.with(duration2);
            }
            this.f5330o.start();
        }
        n();
    }

    private void l() {
        this.f5330o = new AnimatorSet();
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.f5325j, "rotation", 0.0f, 360.0f).setDuration(1500L);
        duration.setInterpolator(new LinearInterpolator());
        duration.setRepeatCount(-1);
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(this.f5326k, "rotation", 0.0f, 360.0f).setDuration(2500L);
        duration2.setRepeatCount(-1);
        this.f5330o.playTogether(duration, duration2);
        this.f5330o.start();
        n();
    }

    private void m() {
        if (this.f5320e.N() != null && !TextUtils.isEmpty(this.f5320e.N().a())) {
            try {
                com.bytedance.sdk.component.d.j a2 = com.bytedance.sdk.openadsdk.f.d.a(this.f5320e.N());
                q qVar = this.f5320e;
                a2.a(new com.bytedance.sdk.openadsdk.f.b(qVar, qVar.N().a(), new a(this.f5316a)));
                return;
            } catch (Throwable unused) {
                this.f5316a.setVisibility(8);
                return;
            }
        }
        this.f5316a.setVisibility(8);
    }

    private void n() {
        ValueAnimator ofInt = ValueAnimator.ofInt(1, 80);
        ofInt.setDuration(2000L);
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.k.5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (k.this.f5318c != null) {
                    k.this.f5318c.setProgress(intValue);
                }
                k.this.f5319d.setText(String.valueOf(intValue));
            }
        });
        ValueAnimator ofInt2 = ValueAnimator.ofInt(81, 99);
        ofInt2.setDuration(3000L);
        ofInt2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.k.6
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (k.this.f5318c != null) {
                    k.this.f5318c.setProgress(intValue);
                }
                k.this.f5319d.setText(String.valueOf(intValue));
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        this.f5331p = animatorSet;
        animatorSet.play(ofInt).before(ofInt2);
        this.f5331p.start();
    }

    public void c() {
        AnimatorSet animatorSet = this.f5330o;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = this.f5331p;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
    }

    public View d() {
        return this.f5323h;
    }

    /* compiled from: RewardFullVideoLoadingManager.java */
    private static class a implements o<Bitmap> {

        /* renamed from: a, reason: collision with root package name */
        private final WeakReference<ImageView> f5338a;

        public a(ImageView imageView) {
            this.f5338a = new WeakReference<>(imageView);
        }

        @Override // com.bytedance.sdk.component.d.o
        public void a(com.bytedance.sdk.component.d.k<Bitmap> kVar) {
            ImageView imageView = this.f5338a.get();
            if (imageView == null) {
                return;
            }
            if (kVar != null) {
                try {
                    if (kVar.b() != null) {
                        imageView.setImageBitmap(kVar.b());
                    }
                } catch (Throwable unused) {
                    imageView.setVisibility(8);
                    return;
                }
            }
            imageView.setVisibility(8);
        }

        @Override // com.bytedance.sdk.component.d.o
        public void a(int i2, String str, Throwable th) {
            ImageView imageView = this.f5338a.get();
            if (imageView == null) {
                return;
            }
            imageView.setVisibility(8);
        }
    }
}
