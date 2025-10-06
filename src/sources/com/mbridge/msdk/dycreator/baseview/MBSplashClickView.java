package com.mbridge.msdk.dycreator.baseview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.same.p341c.C7617b;
import com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7717af;

/* loaded from: classes3.dex */
public class MBSplashClickView extends MBRelativeLayout {
    public final int TYPE_SPLASH_BTN_CLICK;
    public final int TYPE_SPLASH_BTN_GO;
    public final int TYPE_SPLASH_BTN_OPEN;

    /* renamed from: a */
    private final String f19469a;

    /* renamed from: b */
    private final String f19470b;

    /* renamed from: c */
    private final String f19471c;

    /* renamed from: d */
    private final String f19472d;

    /* renamed from: e */
    private final String f19473e;

    /* renamed from: f */
    private final String f19474f;

    /* renamed from: g */
    private final String f19475g;

    /* renamed from: h */
    private final String f19476h;

    /* renamed from: i */
    private final String f19477i;

    /* renamed from: j */
    private final String f19478j;

    /* renamed from: k */
    private final String f19479k;

    /* renamed from: l */
    private final String f19480l;

    /* renamed from: m */
    private String f19481m;

    /* renamed from: n */
    private int f19482n;

    /* renamed from: o */
    private ImageView f19483o;

    /* renamed from: p */
    private ImageView f19484p;

    /* renamed from: q */
    private final RectF f19485q;

    /* renamed from: r */
    private final Paint f19486r;

    /* renamed from: s */
    private final Paint f19487s;

    public MBSplashClickView(Context context) {
        super(context);
        this.f19469a = "浏览第三方应用";
        this.f19470b = "View";
        this.f19471c = "打开第三方应用";
        this.f19472d = "Open";
        this.f19473e = "下载第三方应用";
        this.f19474f = "Install";
        this.f19475g = "mbridge_splash_btn_arrow_right";
        this.f19476h = "mbridge_splash_btn_circle";
        this.f19477i = "mbridge_splash_btn_finger";
        this.f19478j = "mbridge_splash_btn_go";
        this.f19479k = "mbridge_splash_btn_light";
        this.f19480l = "mbridge_expand_data";
        this.TYPE_SPLASH_BTN_OPEN = 1;
        this.TYPE_SPLASH_BTN_GO = 2;
        this.TYPE_SPLASH_BTN_CLICK = 3;
        this.f19485q = new RectF();
        this.f19486r = new Paint();
        this.f19487s = new Paint();
        m24672a();
    }

    public MBSplashClickView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f19469a = "浏览第三方应用";
        this.f19470b = "View";
        this.f19471c = "打开第三方应用";
        this.f19472d = "Open";
        this.f19473e = "下载第三方应用";
        this.f19474f = "Install";
        this.f19475g = "mbridge_splash_btn_arrow_right";
        this.f19476h = "mbridge_splash_btn_circle";
        this.f19477i = "mbridge_splash_btn_finger";
        this.f19478j = "mbridge_splash_btn_go";
        this.f19479k = "mbridge_splash_btn_light";
        this.f19480l = "mbridge_expand_data";
        this.TYPE_SPLASH_BTN_OPEN = 1;
        this.TYPE_SPLASH_BTN_GO = 2;
        this.TYPE_SPLASH_BTN_CLICK = 3;
        this.f19485q = new RectF();
        this.f19486r = new Paint();
        this.f19487s = new Paint();
        m24672a();
    }

    public MBSplashClickView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f19469a = "浏览第三方应用";
        this.f19470b = "View";
        this.f19471c = "打开第三方应用";
        this.f19472d = "Open";
        this.f19473e = "下载第三方应用";
        this.f19474f = "Install";
        this.f19475g = "mbridge_splash_btn_arrow_right";
        this.f19476h = "mbridge_splash_btn_circle";
        this.f19477i = "mbridge_splash_btn_finger";
        this.f19478j = "mbridge_splash_btn_go";
        this.f19479k = "mbridge_splash_btn_light";
        this.f19480l = "mbridge_expand_data";
        this.TYPE_SPLASH_BTN_OPEN = 1;
        this.TYPE_SPLASH_BTN_GO = 2;
        this.TYPE_SPLASH_BTN_CLICK = 3;
        this.f19485q = new RectF();
        this.f19486r = new Paint();
        this.f19487s = new Paint();
        m24672a();
    }

    /* renamed from: a */
    private void m24672a() {
        this.f19486r.setAntiAlias(true);
        this.f19486r.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        this.f19487s.setAntiAlias(true);
        this.f19487s.setColor(-1);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public void initView(String str) {
        char c2;
        boolean z;
        RelativeLayout.LayoutParams layoutParams;
        View m24670a;
        this.f19481m = str;
        str.hashCode();
        final int i2 = 0;
        switch (str.hashCode()) {
            case -672744069:
                if (str.equals("Install")) {
                    c2 = 0;
                    break;
                }
                c2 = 65535;
                break;
            case 2464362:
                if (str.equals("Open")) {
                    c2 = 1;
                    break;
                }
                c2 = 65535;
                break;
            case 2666181:
                if (str.equals("View")) {
                    c2 = 2;
                    break;
                }
                c2 = 65535;
                break;
            case 855294846:
                if (str.equals("下载第三方应用")) {
                    c2 = 3;
                    break;
                }
                c2 = 65535;
                break;
            case 1383132195:
                if (str.equals("打开第三方应用")) {
                    c2 = 4;
                    break;
                }
                c2 = 65535;
                break;
            case 1681333335:
                if (str.equals("浏览第三方应用")) {
                    c2 = 5;
                    break;
                }
                c2 = 65535;
                break;
            default:
                c2 = 65535;
                break;
        }
        switch (c2) {
            case 0:
            case 3:
                this.f19482n = 3;
                z = true;
                break;
            case 1:
            case 4:
                this.f19482n = 1;
                z = true;
                break;
            case 2:
            case 5:
                this.f19482n = 2;
                z = true;
                break;
            default:
                z = false;
                break;
        }
        if (!z) {
            boolean contains = getContext().getResources().getConfiguration().locale.getLanguage().contains("zh");
            if (TextUtils.isEmpty(this.f19481m)) {
                this.f19481m = contains ? "浏览第三方应用" : "View";
            }
            this.f19482n = 2;
        }
        ViewGroup viewGroup = (ViewGroup) getParent();
        String charSequence = (viewGroup == null || (m24670a = m24670a(viewGroup, "mbridge_expand_data")) == null || !(m24670a instanceof TextView)) ? "" : ((TextView) m24670a).getText().toString();
        int i3 = this.f19482n;
        int parseColor = Color.parseColor("#666666");
        int parseColor2 = Color.parseColor("#8FC31F");
        int parseColor3 = Color.parseColor("#000000");
        GradientDrawable gradientDrawable = new GradientDrawable();
        if (i3 == 2) {
            gradientDrawable.setColor(parseColor2);
        } else {
            gradientDrawable.setColor(parseColor3);
            gradientDrawable.setStroke(2, parseColor);
        }
        gradientDrawable.setCornerRadius(200);
        setBackground(gradientDrawable);
        TextView textView = new TextView(getContext());
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams2.addRule(15);
        textView.setLayoutParams(layoutParams2);
        textView.setGravity(17);
        textView.setTextSize(20.0f);
        textView.setTextColor(-1);
        textView.setText(this.f19481m);
        this.f19483o = new ImageView(getContext());
        int i4 = this.f19482n;
        if (i4 == 2) {
            i2 = getResources().getIdentifier("mbridge_splash_btn_go", "drawable", C7535b.m25216d().m25227b());
            layoutParams = new RelativeLayout.LayoutParams(C7717af.m26267b(getContext(), 35.0f), C7717af.m26267b(getContext(), 35.0f));
            layoutParams.addRule(11);
            layoutParams.addRule(15);
            layoutParams.rightMargin = C7717af.m26267b(getContext(), 10.0f);
        } else if (i4 == 1) {
            i2 = getResources().getIdentifier("mbridge_splash_btn_light", "drawable", C7535b.m25216d().m25227b());
            layoutParams = new RelativeLayout.LayoutParams(-2, -1);
            layoutParams.leftMargin = 20;
            layoutParams.rightMargin = 20;
            ImageView imageView = new ImageView(getContext());
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -1);
            layoutParams3.addRule(11);
            layoutParams3.addRule(15);
            layoutParams3.rightMargin = C7717af.m26267b(getContext(), 50.0f);
            imageView.setImageResource(getResources().getIdentifier("mbridge_splash_btn_arrow_right", "drawable", C7535b.m25216d().m25227b()));
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setLayoutParams(layoutParams3);
            addView(imageView);
        } else if (i4 == 3) {
            i2 = getResources().getIdentifier("mbridge_splash_btn_finger", "drawable", C7535b.m25216d().m25227b());
            layoutParams = new RelativeLayout.LayoutParams(C7717af.m26267b(getContext(), 25.0f), C7717af.m26267b(getContext(), 25.0f));
            layoutParams.addRule(11);
            layoutParams.rightMargin = C7717af.m26267b(getContext(), 50.0f);
            layoutParams.topMargin = C7717af.m26267b(getContext(), 18.0f);
            this.f19484p = new ImageView(getContext());
            RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(C7717af.m26267b(getContext(), 30.0f), C7717af.m26267b(getContext(), 30.0f));
            layoutParams4.addRule(11);
            layoutParams4.rightMargin = C7717af.m26267b(getContext(), 50.0f);
            layoutParams4.topMargin = C7717af.m26267b(getContext(), 5.0f);
            this.f19484p.setLayoutParams(layoutParams4);
            this.f19484p.setImageResource(getResources().getIdentifier("mbridge_splash_btn_circle", "drawable", C7535b.m25216d().m25227b()));
            addView(this.f19484p);
        } else {
            layoutParams = null;
        }
        this.f19483o.setLayoutParams(layoutParams);
        if (TextUtils.isEmpty(charSequence)) {
            this.f19483o.setImageResource(i2);
        } else {
            final ImageView imageView2 = this.f19483o;
            if (imageView2 != null) {
                try {
                    if (TextUtils.isEmpty(charSequence)) {
                        imageView2.setBackgroundResource(i2);
                    }
                    C7617b.m25692a(C7535b.m25216d().m25238g()).m25705a(charSequence, new InterfaceC7618c() { // from class: com.mbridge.msdk.dycreator.baseview.MBSplashClickView.4
                        @Override // com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c
                        public void onSuccessLoad(Bitmap bitmap, String str2) {
                            if (imageView2 != null) {
                                if (bitmap != null && !bitmap.isRecycled()) {
                                    if (MBSplashClickView.this.f19484p != null) {
                                        MBSplashClickView mBSplashClickView = MBSplashClickView.this;
                                        mBSplashClickView.removeView(mBSplashClickView.f19484p);
                                    }
                                    imageView2.setImageBitmap(bitmap);
                                    return;
                                }
                                imageView2.setBackgroundResource(i2);
                            }
                        }

                        @Override // com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c
                        public void onFailedLoad(String str2, String str3) {
                            ImageView imageView3 = imageView2;
                            if (imageView3 != null) {
                                imageView3.setBackgroundResource(i2);
                            }
                        }
                    });
                } catch (Exception e2) {
                    C7712aa.m26192a("MBSplashClickView", e2.getMessage());
                    if (imageView2 != null) {
                        imageView2.setBackgroundResource(i2);
                    }
                }
            }
        }
        addView(textView);
        addView(this.f19483o);
        invalidate();
    }

    @Override // com.mbridge.msdk.dycreator.baseview.MBRelativeLayout, android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        this.f19485q.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        canvas.saveLayer(this.f19485q, this.f19487s, 31);
        canvas.drawRoundRect(this.f19485q, 200.0f, 200.0f, this.f19487s);
        canvas.saveLayer(this.f19485q, this.f19486r, 31);
        super.draw(canvas);
        canvas.restore();
    }

    @Override // com.mbridge.msdk.dycreator.baseview.MBRelativeLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i2 = this.f19482n;
        if (i2 == 2) {
            ScaleAnimation scaleAnimation = new ScaleAnimation(0.8f, 1.0f, 0.8f, 1.0f, 1, 0.5f, 1, 0.5f);
            scaleAnimation.setDuration(500L);
            scaleAnimation.setRepeatCount(-1);
            scaleAnimation.setRepeatMode(2);
            this.f19483o.startAnimation(scaleAnimation);
            return;
        }
        if (i2 == 1) {
            TranslateAnimation translateAnimation = new TranslateAnimation(0, -100.0f, 0, 1000.0f, 0, 0.0f, 0, 0.0f);
            translateAnimation.setDuration(1000L);
            translateAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.mbridge.msdk.dycreator.baseview.MBSplashClickView.3
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                    MBSplashClickView.this.f19483o.setVisibility(0);
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(final Animation animation) {
                    MBSplashClickView.this.f19483o.setVisibility(4);
                    MBSplashClickView.this.f19483o.postDelayed(new Runnable() { // from class: com.mbridge.msdk.dycreator.baseview.MBSplashClickView.3.1
                        @Override // java.lang.Runnable
                        public void run() {
                            MBSplashClickView.this.f19483o.startAnimation(animation);
                        }
                    }, 2000L);
                }
            });
            this.f19483o.startAnimation(translateAnimation);
            return;
        }
        if (i2 == 3) {
            ScaleAnimation scaleAnimation2 = new ScaleAnimation(1.0f, 0.7f, 1.0f, 0.7f, 1, 0.5f, 1, 0.5f);
            scaleAnimation2.setDuration(1000L);
            scaleAnimation2.setRepeatCount(-1);
            scaleAnimation2.setRepeatMode(2);
            final ScaleAnimation scaleAnimation3 = new ScaleAnimation(0.0f, 0.5f, 0.0f, 0.5f, 1, 0.5f, 1, 0.5f);
            scaleAnimation3.setDuration(400L);
            scaleAnimation3.setAnimationListener(new Animation.AnimationListener() { // from class: com.mbridge.msdk.dycreator.baseview.MBSplashClickView.1
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                    MBSplashClickView.this.f19484p.setVisibility(0);
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    MBSplashClickView.this.f19484p.setVisibility(4);
                    MBSplashClickView.this.f19484p.postDelayed(new Runnable() { // from class: com.mbridge.msdk.dycreator.baseview.MBSplashClickView.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            MBSplashClickView.this.f19484p.startAnimation(scaleAnimation3);
                        }
                    }, 1600L);
                }
            });
            this.f19484p.setVisibility(4);
            this.f19483o.startAnimation(scaleAnimation2);
            this.f19484p.postDelayed(new Runnable() { // from class: com.mbridge.msdk.dycreator.baseview.MBSplashClickView.2
                @Override // java.lang.Runnable
                public void run() {
                    MBSplashClickView.this.f19484p.startAnimation(scaleAnimation3);
                }
            }, 800L);
        }
    }

    /* renamed from: a */
    private View m24670a(ViewGroup viewGroup, String str) {
        if (viewGroup != null) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    if (viewGroup.getId() == str.hashCode()) {
                        return viewGroup;
                    }
                    int childCount = viewGroup.getChildCount();
                    for (int i2 = 0; i2 < childCount; i2++) {
                        View childAt = viewGroup.getChildAt(i2);
                        if (childAt.getId() == str.hashCode()) {
                            return childAt;
                        }
                        if (childAt instanceof ViewGroup) {
                            m24670a((ViewGroup) childAt, str);
                        }
                    }
                    return null;
                }
            } catch (Exception e2) {
                C7712aa.m26198d("MBSplashClickView", e2.getMessage());
            }
        }
        return null;
    }
}
