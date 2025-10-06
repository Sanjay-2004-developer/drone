package com.mbridge.msdk.dycreator.baseview.cusview;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.RotateAnimation;
import android.view.animation.ScaleAnimation;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.same.p341c.C7617b;
import com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.foundation.tools.C7745t;

/* loaded from: classes3.dex */
public class MBridgeBaitClickView extends RelativeLayout {
    public static final int ANIMATION_TYPE_DOUBLE_CLICK = 4;
    public static final int ANIMATION_TYPE_FAST_SCALE = 1;
    public static final int ANIMATION_TYPE_ROTATE = 5;
    public static final int ANIMATION_TYPE_SLOW_SCALE = 2;
    public static final int ANIMATION_TYPE_SLOW_SCALE_WITH_PAUSE = 3;

    /* renamed from: a */
    private MBridgeDyImageView f19553a;

    /* renamed from: b */
    private MBridgeDyImageView f19554b;

    /* renamed from: c */
    private TextView f19555c;

    /* renamed from: d */
    private String f19556d;

    /* renamed from: e */
    private String f19557e;

    /* renamed from: f */
    private String f19558f;

    /* renamed from: g */
    private int f19559g;

    /* renamed from: h */
    private int f19560h;

    /* renamed from: i */
    private Animation f19561i;

    /* renamed from: j */
    private Animation f19562j;

    /* renamed from: k */
    private Animation f19563k;

    /* renamed from: l */
    private Animation f19564l;

    public MBridgeBaitClickView(Context context) {
        super(context);
        this.f19556d = "";
        this.f19557e = "";
        this.f19558f = "Click now for details";
        this.f19559g = 1;
        this.f19560h = 1342177280;
    }

    public MBridgeBaitClickView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f19556d = "";
        this.f19557e = "";
        this.f19558f = "Click now for details";
        this.f19559g = 1;
        this.f19560h = 1342177280;
    }

    public MBridgeBaitClickView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f19556d = "";
        this.f19557e = "";
        this.f19558f = "Click now for details";
        this.f19559g = 1;
        this.f19560h = 1342177280;
    }

    public MBridgeBaitClickView(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
        this.f19556d = "";
        this.f19557e = "";
        this.f19558f = "Click now for details";
        this.f19559g = 1;
        this.f19560h = 1342177280;
    }

    public void init(int i2) {
        this.f19559g = i2;
        init();
    }

    public void init(int i2, int i3) {
        this.f19560h = i2;
        this.f19559g = i3;
        init();
    }

    public void init(int i2, int i3, String str, String str2, String str3) {
        this.f19560h = i2;
        this.f19559g = i3;
        this.f19556d = str;
        this.f19557e = str2;
        this.f19558f = str3;
        init();
    }

    public void init() {
        try {
            setBackgroundColor(this.f19560h);
            try {
                this.f19558f = getContext().getResources().getConfiguration().locale.getLanguage().contains("zh") ? "点击查看详情" : "Click now for details";
            } catch (Throwable th) {
                C7712aa.m26198d("MBridgeAnimationClickView", th.getMessage());
            }
            RelativeLayout relativeLayout = new RelativeLayout(getContext());
            relativeLayout.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
            int m26267b = C7717af.m26267b(getContext(), 55.0f);
            int m26267b2 = C7717af.m26267b(getContext(), 33.0f);
            this.f19554b = new MBridgeDyImageView(getContext());
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(m26267b, m26267b);
            layoutParams.setMargins(m26267b2, m26267b2, 0, 0);
            this.f19554b.setLayoutParams(layoutParams);
            final int m26412a = C7745t.m26412a(getContext(), "mbridge_icon_click_circle", "drawable");
            if (TextUtils.isEmpty(this.f19557e)) {
                this.f19554b.setImageResource(m26412a);
            } else {
                C7617b.m25692a(C7535b.m25216d().m25238g()).m25705a(this.f19556d, new InterfaceC7618c() { // from class: com.mbridge.msdk.dycreator.baseview.cusview.MBridgeBaitClickView.1
                    @Override // com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c
                    public void onSuccessLoad(Bitmap bitmap, String str) {
                        if (bitmap.isRecycled()) {
                            return;
                        }
                        MBridgeBaitClickView.this.f19554b.setImageBitmap(bitmap);
                    }

                    @Override // com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c
                    public void onFailedLoad(String str, String str2) {
                        MBridgeBaitClickView.this.f19554b.setImageResource(m26412a);
                    }
                });
            }
            int m26267b3 = C7717af.m26267b(getContext(), 108.0f);
            int m26267b4 = C7717af.m26267b(getContext(), 35.0f);
            int m26267b5 = C7717af.m26267b(getContext(), 43.0f);
            this.f19553a = new MBridgeDyImageView(getContext());
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(m26267b3, m26267b3);
            layoutParams2.setMargins(m26267b4, m26267b5, 0, 0);
            this.f19553a.setLayoutParams(layoutParams2);
            final int m26412a2 = C7745t.m26412a(getContext(), "mbridge_icon_click_hand", "drawable");
            if (TextUtils.isEmpty(this.f19556d)) {
                this.f19553a.setImageResource(m26412a2);
            } else {
                C7617b.m25692a(C7535b.m25216d().m25238g()).m25705a(this.f19556d, new InterfaceC7618c() { // from class: com.mbridge.msdk.dycreator.baseview.cusview.MBridgeBaitClickView.2
                    @Override // com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c
                    public void onSuccessLoad(Bitmap bitmap, String str) {
                        if (bitmap.isRecycled()) {
                            return;
                        }
                        MBridgeBaitClickView.this.f19553a.setImageBitmap(bitmap);
                    }

                    @Override // com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c
                    public void onFailedLoad(String str, String str2) {
                        MBridgeBaitClickView.this.f19553a.setImageResource(m26412a2);
                    }
                });
            }
            relativeLayout.addView(this.f19554b);
            relativeLayout.addView(this.f19553a);
            LinearLayout linearLayout = new LinearLayout(getContext());
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams3.addRule(13);
            linearLayout.setLayoutParams(layoutParams3);
            linearLayout.setOrientation(1);
            linearLayout.setGravity(1);
            linearLayout.addView(relativeLayout);
            this.f19555c = new TextView(getContext());
            this.f19555c.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
            this.f19555c.setText(this.f19558f);
            this.f19555c.setTextColor(-1);
            this.f19555c.setGravity(14);
            linearLayout.addView(this.f19555c);
            addView(linearLayout);
        } catch (Throwable th2) {
            C7712aa.m26198d("MBridgeAnimationClickView", th2.getMessage());
        }
    }

    public void startAnimation() {
        int i2 = this.f19559g;
        if (i2 == 2) {
            this.f19554b.setVisibility(4);
            ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 0.7f, 1.0f, 0.7f, 1, 0.5f, 1, 0.5f);
            this.f19561i = scaleAnimation;
            scaleAnimation.setDuration(500L);
            this.f19561i.setRepeatCount(-1);
            this.f19561i.setRepeatMode(2);
            MBridgeDyImageView mBridgeDyImageView = this.f19553a;
            if (mBridgeDyImageView != null) {
                mBridgeDyImageView.startAnimation(this.f19561i);
                return;
            }
            return;
        }
        if (i2 == 3) {
            MBridgeDyImageView mBridgeDyImageView2 = this.f19554b;
            if (mBridgeDyImageView2 != null) {
                mBridgeDyImageView2.setVisibility(4);
            }
            ScaleAnimation scaleAnimation2 = new ScaleAnimation(1.0f, 0.7f, 1.0f, 0.7f, 1, 0.5f, 1, 0.5f);
            this.f19561i = scaleAnimation2;
            scaleAnimation2.setDuration(500L);
            this.f19561i.setRepeatCount(1);
            this.f19561i.setRepeatMode(2);
            ScaleAnimation scaleAnimation3 = new ScaleAnimation(0.0f, 1.5f, 0.0f, 1.5f, 1, 0.5f, 1, 0.5f);
            this.f19562j = scaleAnimation3;
            scaleAnimation3.setDuration(1000L);
            this.f19562j.setRepeatCount(0);
            AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
            this.f19563k = alphaAnimation;
            alphaAnimation.setDuration(1000L);
            this.f19563k.setRepeatCount(0);
            final AnimationSet animationSet = new AnimationSet(true);
            animationSet.addAnimation(this.f19562j);
            animationSet.addAnimation(this.f19563k);
            this.f19562j.setAnimationListener(new Animation.AnimationListener() { // from class: com.mbridge.msdk.dycreator.baseview.cusview.MBridgeBaitClickView.3
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                    if (MBridgeBaitClickView.this.f19554b != null) {
                        MBridgeBaitClickView.this.f19554b.setVisibility(0);
                    }
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    if (MBridgeBaitClickView.this.f19554b != null) {
                        MBridgeBaitClickView.this.f19554b.setVisibility(4);
                    }
                }
            });
            this.f19561i.setAnimationListener(new Animation.AnimationListener() { // from class: com.mbridge.msdk.dycreator.baseview.cusview.MBridgeBaitClickView.4
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                    MBridgeBaitClickView.this.postDelayed(new Runnable() { // from class: com.mbridge.msdk.dycreator.baseview.cusview.MBridgeBaitClickView.4.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (MBridgeBaitClickView.this.f19554b != null) {
                                MBridgeBaitClickView.this.f19554b.startAnimation(animationSet);
                            }
                        }
                    }, 550L);
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    MBridgeBaitClickView.this.postDelayed(new Runnable() { // from class: com.mbridge.msdk.dycreator.baseview.cusview.MBridgeBaitClickView.4.2
                        @Override // java.lang.Runnable
                        public void run() {
                            if (MBridgeBaitClickView.this.f19553a != null) {
                                MBridgeBaitClickView.this.f19553a.startAnimation(MBridgeBaitClickView.this.f19561i);
                            }
                        }
                    }, 1000L);
                }
            });
            MBridgeDyImageView mBridgeDyImageView3 = this.f19553a;
            if (mBridgeDyImageView3 != null) {
                mBridgeDyImageView3.startAnimation(this.f19561i);
                return;
            }
            return;
        }
        if (i2 == 4) {
            this.f19554b.setVisibility(4);
            ScaleAnimation scaleAnimation4 = new ScaleAnimation(0.8f, 1.0f, 0.8f, 1.0f, 1, 0.5f, 1, 0.5f);
            this.f19561i = scaleAnimation4;
            scaleAnimation4.setDuration(200L);
            this.f19561i.setRepeatCount(1);
            this.f19561i.setAnimationListener(new Animation.AnimationListener() { // from class: com.mbridge.msdk.dycreator.baseview.cusview.MBridgeBaitClickView.5
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    MBridgeBaitClickView.this.postDelayed(new Runnable() { // from class: com.mbridge.msdk.dycreator.baseview.cusview.MBridgeBaitClickView.5.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (MBridgeBaitClickView.this.f19553a != null) {
                                MBridgeBaitClickView.this.f19553a.startAnimation(MBridgeBaitClickView.this.f19561i);
                            }
                        }
                    }, 1000L);
                }
            });
            MBridgeDyImageView mBridgeDyImageView4 = this.f19553a;
            if (mBridgeDyImageView4 != null) {
                mBridgeDyImageView4.startAnimation(this.f19561i);
                return;
            }
            return;
        }
        if (i2 != 5) {
            ScaleAnimation scaleAnimation5 = new ScaleAnimation(1.0f, 0.7f, 1.0f, 0.7f, 1, 0.5f, 1, 0.5f);
            this.f19561i = scaleAnimation5;
            scaleAnimation5.setDuration(200L);
            this.f19561i.setRepeatCount(-1);
            this.f19561i.setRepeatMode(2);
            MBridgeDyImageView mBridgeDyImageView5 = this.f19553a;
            if (mBridgeDyImageView5 != null) {
                mBridgeDyImageView5.startAnimation(this.f19561i);
            }
            ScaleAnimation scaleAnimation6 = new ScaleAnimation(0.0f, 1.2f, 0.0f, 1.2f, 1, 0.5f, 1, 0.5f);
            this.f19562j = scaleAnimation6;
            scaleAnimation6.setDuration(400L);
            this.f19562j.setRepeatCount(-1);
            AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.3f);
            this.f19563k = alphaAnimation2;
            alphaAnimation2.setDuration(400L);
            this.f19563k.setRepeatCount(-1);
            AnimationSet animationSet2 = new AnimationSet(true);
            animationSet2.addAnimation(this.f19562j);
            animationSet2.addAnimation(this.f19563k);
            MBridgeDyImageView mBridgeDyImageView6 = this.f19554b;
            if (mBridgeDyImageView6 != null) {
                mBridgeDyImageView6.startAnimation(animationSet2);
                return;
            }
            return;
        }
        RotateAnimation rotateAnimation = new RotateAnimation(-10.0f, 30.0f, 1, 0.5f, 1, 0.5f);
        this.f19564l = rotateAnimation;
        rotateAnimation.setDuration(300L);
        this.f19564l.setRepeatMode(2);
        this.f19564l.setRepeatCount(-1);
        ScaleAnimation scaleAnimation7 = new ScaleAnimation(0.0f, 1.2f, 0.0f, 1.2f, 1, 0.5f, 1, 0.5f);
        this.f19562j = scaleAnimation7;
        scaleAnimation7.setDuration(600L);
        this.f19562j.setRepeatCount(-1);
        AlphaAnimation alphaAnimation3 = new AlphaAnimation(1.0f, 0.0f);
        this.f19563k = alphaAnimation3;
        alphaAnimation3.setDuration(600L);
        this.f19563k.setRepeatCount(-1);
        AnimationSet animationSet3 = new AnimationSet(true);
        animationSet3.addAnimation(this.f19562j);
        animationSet3.addAnimation(this.f19563k);
        MBridgeDyImageView mBridgeDyImageView7 = this.f19553a;
        if (mBridgeDyImageView7 != null) {
            mBridgeDyImageView7.startAnimation(this.f19564l);
        }
        MBridgeDyImageView mBridgeDyImageView8 = this.f19554b;
        if (mBridgeDyImageView8 != null) {
            mBridgeDyImageView8.startAnimation(animationSet3);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        clearAnimation();
        Animation animation = this.f19561i;
        if (animation != null) {
            animation.cancel();
        }
        Animation animation2 = this.f19562j;
        if (animation2 != null) {
            animation2.cancel();
        }
        Animation animation3 = this.f19563k;
        if (animation3 != null) {
            animation3.cancel();
        }
        Animation animation4 = this.f19564l;
        if (animation4 != null) {
            animation4.cancel();
        }
    }
}
