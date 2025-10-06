package com.mbridge.msdk.splash.view.nativeview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.tools.C7717af;

/* loaded from: classes3.dex */
public class MBSplashClickView extends RelativeLayout {
    public final int TYPE_SPLASH_BTN_CLICK;
    public final int TYPE_SPLASH_BTN_GO;
    public final int TYPE_SPLASH_BTN_OPEN;

    /* renamed from: a */
    private final String f23051a;

    /* renamed from: b */
    private final String f23052b;

    /* renamed from: c */
    private final String f23053c;

    /* renamed from: d */
    private final String f23054d;

    /* renamed from: e */
    private final String f23055e;

    /* renamed from: f */
    private final String f23056f;

    /* renamed from: g */
    private final String f23057g;

    /* renamed from: h */
    private final String f23058h;

    /* renamed from: i */
    private final String f23059i;

    /* renamed from: j */
    private final String f23060j;

    /* renamed from: k */
    private final String f23061k;

    /* renamed from: l */
    private String f23062l;

    /* renamed from: m */
    private int f23063m;

    /* renamed from: n */
    private ImageView f23064n;

    /* renamed from: o */
    private ImageView f23065o;

    /* renamed from: p */
    private final RectF f23066p;

    /* renamed from: q */
    private final Paint f23067q;

    /* renamed from: r */
    private final Paint f23068r;

    public MBSplashClickView(Context context) {
        super(context);
        this.f23051a = "浏览第三方应用";
        this.f23052b = "View";
        this.f23053c = "打开第三方应用";
        this.f23054d = "Open";
        this.f23055e = "下载第三方应用";
        this.f23056f = "Install";
        this.f23057g = "mbridge_splash_btn_arrow_right";
        this.f23058h = "mbridge_splash_btn_circle";
        this.f23059i = "mbridge_splash_btn_finger";
        this.f23060j = "mbridge_splash_btn_go";
        this.f23061k = "mbridge_splash_btn_light";
        this.TYPE_SPLASH_BTN_OPEN = 1;
        this.TYPE_SPLASH_BTN_GO = 2;
        this.TYPE_SPLASH_BTN_CLICK = 3;
        this.f23066p = new RectF();
        this.f23067q = new Paint();
        this.f23068r = new Paint();
        m27896a();
    }

    public MBSplashClickView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f23051a = "浏览第三方应用";
        this.f23052b = "View";
        this.f23053c = "打开第三方应用";
        this.f23054d = "Open";
        this.f23055e = "下载第三方应用";
        this.f23056f = "Install";
        this.f23057g = "mbridge_splash_btn_arrow_right";
        this.f23058h = "mbridge_splash_btn_circle";
        this.f23059i = "mbridge_splash_btn_finger";
        this.f23060j = "mbridge_splash_btn_go";
        this.f23061k = "mbridge_splash_btn_light";
        this.TYPE_SPLASH_BTN_OPEN = 1;
        this.TYPE_SPLASH_BTN_GO = 2;
        this.TYPE_SPLASH_BTN_CLICK = 3;
        this.f23066p = new RectF();
        this.f23067q = new Paint();
        this.f23068r = new Paint();
        m27896a();
    }

    public MBSplashClickView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f23051a = "浏览第三方应用";
        this.f23052b = "View";
        this.f23053c = "打开第三方应用";
        this.f23054d = "Open";
        this.f23055e = "下载第三方应用";
        this.f23056f = "Install";
        this.f23057g = "mbridge_splash_btn_arrow_right";
        this.f23058h = "mbridge_splash_btn_circle";
        this.f23059i = "mbridge_splash_btn_finger";
        this.f23060j = "mbridge_splash_btn_go";
        this.f23061k = "mbridge_splash_btn_light";
        this.TYPE_SPLASH_BTN_OPEN = 1;
        this.TYPE_SPLASH_BTN_GO = 2;
        this.TYPE_SPLASH_BTN_CLICK = 3;
        this.f23066p = new RectF();
        this.f23067q = new Paint();
        this.f23068r = new Paint();
        m27896a();
    }

    public MBSplashClickView(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
        this.f23051a = "浏览第三方应用";
        this.f23052b = "View";
        this.f23053c = "打开第三方应用";
        this.f23054d = "Open";
        this.f23055e = "下载第三方应用";
        this.f23056f = "Install";
        this.f23057g = "mbridge_splash_btn_arrow_right";
        this.f23058h = "mbridge_splash_btn_circle";
        this.f23059i = "mbridge_splash_btn_finger";
        this.f23060j = "mbridge_splash_btn_go";
        this.f23061k = "mbridge_splash_btn_light";
        this.TYPE_SPLASH_BTN_OPEN = 1;
        this.TYPE_SPLASH_BTN_GO = 2;
        this.TYPE_SPLASH_BTN_CLICK = 3;
        this.f23066p = new RectF();
        this.f23067q = new Paint();
        this.f23068r = new Paint();
    }

    /* renamed from: a */
    private void m27896a() {
        this.f23067q.setAntiAlias(true);
        this.f23067q.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        this.f23068r.setAntiAlias(true);
        this.f23068r.setColor(-1);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public void initView(String str) {
        char c2;
        boolean z;
        RelativeLayout.LayoutParams layoutParams;
        this.f23062l = str;
        str.hashCode();
        int i2 = 0;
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
                this.f23063m = 3;
                z = true;
                break;
            case 1:
            case 4:
                this.f23063m = 1;
                z = true;
                break;
            case 2:
            case 5:
                this.f23063m = 2;
                z = true;
                break;
            default:
                z = false;
                break;
        }
        if (!z) {
            boolean contains = getContext().getResources().getConfiguration().locale.getLanguage().contains("zh");
            if (TextUtils.isEmpty(this.f23062l)) {
                this.f23062l = contains ? "浏览第三方应用" : "View";
            }
            this.f23063m = 2;
        }
        int i3 = this.f23063m;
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
        textView.setText(this.f23062l);
        this.f23064n = new ImageView(getContext());
        int i4 = this.f23063m;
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
            this.f23065o = new ImageView(getContext());
            RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(C7717af.m26267b(getContext(), 30.0f), C7717af.m26267b(getContext(), 30.0f));
            layoutParams4.addRule(11);
            layoutParams4.rightMargin = C7717af.m26267b(getContext(), 50.0f);
            layoutParams4.topMargin = C7717af.m26267b(getContext(), 5.0f);
            this.f23065o.setLayoutParams(layoutParams4);
            this.f23065o.setImageResource(getResources().getIdentifier("mbridge_splash_btn_circle", "drawable", C7535b.m25216d().m25227b()));
            addView(this.f23065o);
        } else {
            layoutParams = null;
        }
        this.f23064n.setLayoutParams(layoutParams);
        this.f23064n.setImageResource(i2);
        addView(textView);
        addView(this.f23064n);
        invalidate();
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        this.f23066p.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        canvas.saveLayer(this.f23066p, this.f23068r, 31);
        canvas.drawRoundRect(this.f23066p, 200.0f, 200.0f, this.f23068r);
        canvas.saveLayer(this.f23066p, this.f23067q, 31);
        super.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i2 = this.f23063m;
        if (i2 == 2) {
            ScaleAnimation scaleAnimation = new ScaleAnimation(0.8f, 1.0f, 0.8f, 1.0f, 1, 0.5f, 1, 0.5f);
            scaleAnimation.setDuration(500L);
            scaleAnimation.setRepeatCount(-1);
            scaleAnimation.setRepeatMode(2);
            this.f23064n.startAnimation(scaleAnimation);
            return;
        }
        if (i2 == 1) {
            TranslateAnimation translateAnimation = new TranslateAnimation(0, -100.0f, 0, 1000.0f, 0, 0.0f, 0, 0.0f);
            translateAnimation.setDuration(1000L);
            translateAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.mbridge.msdk.splash.view.nativeview.MBSplashClickView.3
                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationStart(Animation animation) {
                    MBSplashClickView.this.f23064n.setVisibility(0);
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationEnd(final Animation animation) {
                    MBSplashClickView.this.f23064n.setVisibility(4);
                    MBSplashClickView.this.f23064n.postDelayed(new Runnable() { // from class: com.mbridge.msdk.splash.view.nativeview.MBSplashClickView.3.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            MBSplashClickView.this.f23064n.startAnimation(animation);
                        }
                    }, 2000L);
                }
            });
            this.f23064n.startAnimation(translateAnimation);
            return;
        }
        if (i2 == 3) {
            ScaleAnimation scaleAnimation2 = new ScaleAnimation(1.0f, 0.7f, 1.0f, 0.7f, 1, 0.5f, 1, 0.5f);
            scaleAnimation2.setDuration(400L);
            scaleAnimation2.setRepeatCount(-1);
            scaleAnimation2.setRepeatMode(2);
            final ScaleAnimation scaleAnimation3 = new ScaleAnimation(0.0f, 0.5f, 0.0f, 0.5f, 1, 0.5f, 1, 0.5f);
            scaleAnimation3.setDuration(200L);
            scaleAnimation3.setAnimationListener(new Animation.AnimationListener() { // from class: com.mbridge.msdk.splash.view.nativeview.MBSplashClickView.1
                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationStart(Animation animation) {
                    MBSplashClickView.this.f23065o.setVisibility(0);
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationEnd(Animation animation) {
                    MBSplashClickView.this.f23065o.setVisibility(4);
                    MBSplashClickView.this.f23065o.postDelayed(new Runnable() { // from class: com.mbridge.msdk.splash.view.nativeview.MBSplashClickView.1.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            MBSplashClickView.this.f23065o.startAnimation(scaleAnimation3);
                        }
                    }, 700L);
                }
            });
            this.f23065o.setVisibility(4);
            this.f23064n.startAnimation(scaleAnimation2);
            this.f23065o.postDelayed(new Runnable() { // from class: com.mbridge.msdk.splash.view.nativeview.MBSplashClickView.2
                @Override // java.lang.Runnable
                public final void run() {
                    MBSplashClickView.this.f23065o.startAnimation(scaleAnimation3);
                }
            }, 500L);
        }
    }
}
