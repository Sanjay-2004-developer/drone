package com.mbridge.msdk.dycreator.baseview.rewardpopview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.GravityCompat;
import com.mbridge.msdk.dycreator.baseview.rewardpopview.MBGradientAndShadowTextView;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7717af;
import java.util.ArrayList;
import java.util.Random;

/* loaded from: classes3.dex */
public class MBAcquireRewardPopView extends RelativeLayout {

    /* renamed from: a */
    private final String f19648a;

    /* renamed from: b */
    private AcquireRewardPopViewParameters f19649b;

    /* renamed from: c */
    private AnimationSet f19650c;

    /* renamed from: d */
    private float f19651d;

    /* renamed from: e */
    private float f19652e;

    /* renamed from: f */
    private float f19653f;

    /* renamed from: g */
    private float f19654g;

    /* renamed from: h */
    private int f19655h;

    /* renamed from: i */
    private boolean f19656i;

    /* renamed from: j */
    private boolean f19657j;

    /* renamed from: k */
    private TextView f19658k;

    /* renamed from: l */
    private final View.OnClickListener f19659l;

    /* renamed from: m */
    private Runnable f19660m;

    /* renamed from: n */
    private Runnable f19661n;

    /* renamed from: o */
    private View.OnTouchListener f19662o;

    /* renamed from: p */
    private final View.OnClickListener f19663p;

    /* renamed from: q */
    private final View.OnClickListener f19664q;

    /* renamed from: i */
    static /* synthetic */ int m24706i(MBAcquireRewardPopView mBAcquireRewardPopView) {
        int i2 = mBAcquireRewardPopView.f19655h;
        mBAcquireRewardPopView.f19655h = i2 - 1;
        return i2;
    }

    public MBAcquireRewardPopView(Context context) {
        super(context);
        this.f19648a = "MBAcquireRewardPopView";
        this.f19651d = 0.0f;
        this.f19652e = 0.0f;
        this.f19653f = 0.0f;
        this.f19654g = 0.0f;
        this.f19659l = new View.OnClickListener() { // from class: com.mbridge.msdk.dycreator.baseview.rewardpopview.MBAcquireRewardPopView.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MBAcquireRewardPopView mBAcquireRewardPopView = MBAcquireRewardPopView.this;
                mBAcquireRewardPopView.removeCallbacks(mBAcquireRewardPopView.f19660m);
                String str = (String) view.getTag();
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                boolean contains = MBAcquireRewardPopView.this.f19649b.rightAnswerList.contains(str);
                MBAcquireRewardPopView mBAcquireRewardPopView2 = MBAcquireRewardPopView.this;
                View m24702e = contains ? MBAcquireRewardPopView.m24702e(mBAcquireRewardPopView2) : MBAcquireRewardPopView.m24703f(mBAcquireRewardPopView2);
                View childAt = MBAcquireRewardPopView.this.getChildAt(0);
                if (childAt != null) {
                    MBAcquireRewardPopView.m24693a(MBAcquireRewardPopView.this, childAt, m24702e);
                }
                if (MBAcquireRewardPopView.this.f19649b.behaviourListener != null) {
                    if (contains) {
                        MBAcquireRewardPopView.this.f19649b.behaviourListener.onReceivedSuccess(MBAcquireRewardPopView.this.f19649b.reduceTime);
                    } else {
                        MBAcquireRewardPopView.this.f19649b.behaviourListener.onReceivedFail(AcquireRewardPopViewConst.DEFAULT_REASON_CLICK_WRONG_ANSWER);
                    }
                }
                MBAcquireRewardPopView mBAcquireRewardPopView3 = MBAcquireRewardPopView.this;
                mBAcquireRewardPopView3.postDelayed(mBAcquireRewardPopView3.f19661n, 2000L);
            }
        };
        this.f19660m = new Runnable() { // from class: com.mbridge.msdk.dycreator.baseview.rewardpopview.MBAcquireRewardPopView.6
            @Override // java.lang.Runnable
            public void run() {
                if (MBAcquireRewardPopView.this.f19655h <= 0) {
                    if (MBAcquireRewardPopView.this.f19649b.behaviourListener != null) {
                        MBAcquireRewardPopView.this.f19649b.behaviourListener.onReceivedFail(AcquireRewardPopViewConst.DEFAULT_REASON_AUTO_DISMISS);
                    }
                    MBAcquireRewardPopView.this.f19656i = false;
                    MBAcquireRewardPopView.this.setVisibility(8);
                    MBAcquireRewardPopView.this.removeAllViews();
                    return;
                }
                MBAcquireRewardPopView.m24706i(MBAcquireRewardPopView.this);
                MBAcquireRewardPopView mBAcquireRewardPopView = MBAcquireRewardPopView.this;
                mBAcquireRewardPopView.postDelayed(mBAcquireRewardPopView.f19660m, 1000L);
            }
        };
        this.f19661n = new Runnable() { // from class: com.mbridge.msdk.dycreator.baseview.rewardpopview.MBAcquireRewardPopView.7
            @Override // java.lang.Runnable
            public void run() {
                AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
                alphaAnimation.setDuration(300L);
                alphaAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.mbridge.msdk.dycreator.baseview.rewardpopview.MBAcquireRewardPopView.7.1
                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationRepeat(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationStart(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationEnd(Animation animation) {
                        MBAcquireRewardPopView.this.f19656i = false;
                        MBAcquireRewardPopView.this.setVisibility(8);
                        MBAcquireRewardPopView.this.removeAllViews();
                    }
                });
                MBAcquireRewardPopView.this.startAnimation(alphaAnimation);
            }
        };
        this.f19662o = new View.OnTouchListener() { // from class: com.mbridge.msdk.dycreator.baseview.rewardpopview.MBAcquireRewardPopView.8
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    MBAcquireRewardPopView.this.f19651d = motionEvent.getX();
                    MBAcquireRewardPopView.this.f19652e = motionEvent.getY();
                } else if (action != 1) {
                    if (action == 2) {
                        MBAcquireRewardPopView.this.f19653f = motionEvent.getX();
                        MBAcquireRewardPopView.this.f19654g = motionEvent.getY();
                    }
                } else if (MBAcquireRewardPopView.this.f19653f <= MBAcquireRewardPopView.this.f19651d) {
                    MBAcquireRewardPopView.this.f19649b.behaviourListener.onOutOfContentClicked(MBAcquireRewardPopView.this.f19651d, MBAcquireRewardPopView.this.f19652e);
                } else if (Math.abs(MBAcquireRewardPopView.this.f19653f - MBAcquireRewardPopView.this.f19651d) <= 50.0f || Math.abs(MBAcquireRewardPopView.this.f19654g - MBAcquireRewardPopView.this.f19652e) >= 100.0f) {
                    MBAcquireRewardPopView.this.f19649b.behaviourListener.onOutOfContentClicked(MBAcquireRewardPopView.this.f19651d, MBAcquireRewardPopView.this.f19652e);
                } else {
                    if (MBAcquireRewardPopView.this.f19657j) {
                        return false;
                    }
                    MBAcquireRewardPopView mBAcquireRewardPopView = MBAcquireRewardPopView.this;
                    mBAcquireRewardPopView.removeCallbacks(mBAcquireRewardPopView.f19660m);
                    MBAcquireRewardPopView.this.f19657j = true;
                    View m24702e = MBAcquireRewardPopView.m24702e(MBAcquireRewardPopView.this);
                    View childAt = MBAcquireRewardPopView.this.getChildAt(0);
                    if (childAt != null) {
                        MBAcquireRewardPopView.m24693a(MBAcquireRewardPopView.this, childAt, m24702e);
                    }
                    if (MBAcquireRewardPopView.this.f19649b.behaviourListener != null) {
                        MBAcquireRewardPopView.this.f19649b.behaviourListener.onReceivedSuccess(MBAcquireRewardPopView.this.f19649b.reduceTime);
                    }
                    MBAcquireRewardPopView mBAcquireRewardPopView2 = MBAcquireRewardPopView.this;
                    mBAcquireRewardPopView2.postDelayed(mBAcquireRewardPopView2.f19661n, 2000L);
                }
                return false;
            }
        };
        this.f19663p = new View.OnClickListener() { // from class: com.mbridge.msdk.dycreator.baseview.rewardpopview.MBAcquireRewardPopView.9
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (MBAcquireRewardPopView.this.f19649b.behaviourListener != null) {
                    MBAcquireRewardPopView.this.f19649b.behaviourListener.onOutOfContentClicked(MBAcquireRewardPopView.this.f19651d, MBAcquireRewardPopView.this.f19652e);
                }
            }
        };
        this.f19664q = new View.OnClickListener() { // from class: com.mbridge.msdk.dycreator.baseview.rewardpopview.MBAcquireRewardPopView.10
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (MBAcquireRewardPopView.this.f19649b.behaviourListener != null) {
                    MBAcquireRewardPopView.this.f19649b.behaviourListener.onReceivedFail(AcquireRewardPopViewConst.DEFAULT_REASON_CLICK_CLOSE);
                }
                MBAcquireRewardPopView.this.f19656i = false;
                MBAcquireRewardPopView.this.setVisibility(8);
                MBAcquireRewardPopView.this.removeAllViews();
            }
        };
    }

    public MBAcquireRewardPopView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f19648a = "MBAcquireRewardPopView";
        this.f19651d = 0.0f;
        this.f19652e = 0.0f;
        this.f19653f = 0.0f;
        this.f19654g = 0.0f;
        this.f19659l = new View.OnClickListener() { // from class: com.mbridge.msdk.dycreator.baseview.rewardpopview.MBAcquireRewardPopView.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MBAcquireRewardPopView mBAcquireRewardPopView = MBAcquireRewardPopView.this;
                mBAcquireRewardPopView.removeCallbacks(mBAcquireRewardPopView.f19660m);
                String str = (String) view.getTag();
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                boolean contains = MBAcquireRewardPopView.this.f19649b.rightAnswerList.contains(str);
                MBAcquireRewardPopView mBAcquireRewardPopView2 = MBAcquireRewardPopView.this;
                View m24702e = contains ? MBAcquireRewardPopView.m24702e(mBAcquireRewardPopView2) : MBAcquireRewardPopView.m24703f(mBAcquireRewardPopView2);
                View childAt = MBAcquireRewardPopView.this.getChildAt(0);
                if (childAt != null) {
                    MBAcquireRewardPopView.m24693a(MBAcquireRewardPopView.this, childAt, m24702e);
                }
                if (MBAcquireRewardPopView.this.f19649b.behaviourListener != null) {
                    if (contains) {
                        MBAcquireRewardPopView.this.f19649b.behaviourListener.onReceivedSuccess(MBAcquireRewardPopView.this.f19649b.reduceTime);
                    } else {
                        MBAcquireRewardPopView.this.f19649b.behaviourListener.onReceivedFail(AcquireRewardPopViewConst.DEFAULT_REASON_CLICK_WRONG_ANSWER);
                    }
                }
                MBAcquireRewardPopView mBAcquireRewardPopView3 = MBAcquireRewardPopView.this;
                mBAcquireRewardPopView3.postDelayed(mBAcquireRewardPopView3.f19661n, 2000L);
            }
        };
        this.f19660m = new Runnable() { // from class: com.mbridge.msdk.dycreator.baseview.rewardpopview.MBAcquireRewardPopView.6
            @Override // java.lang.Runnable
            public void run() {
                if (MBAcquireRewardPopView.this.f19655h <= 0) {
                    if (MBAcquireRewardPopView.this.f19649b.behaviourListener != null) {
                        MBAcquireRewardPopView.this.f19649b.behaviourListener.onReceivedFail(AcquireRewardPopViewConst.DEFAULT_REASON_AUTO_DISMISS);
                    }
                    MBAcquireRewardPopView.this.f19656i = false;
                    MBAcquireRewardPopView.this.setVisibility(8);
                    MBAcquireRewardPopView.this.removeAllViews();
                    return;
                }
                MBAcquireRewardPopView.m24706i(MBAcquireRewardPopView.this);
                MBAcquireRewardPopView mBAcquireRewardPopView = MBAcquireRewardPopView.this;
                mBAcquireRewardPopView.postDelayed(mBAcquireRewardPopView.f19660m, 1000L);
            }
        };
        this.f19661n = new Runnable() { // from class: com.mbridge.msdk.dycreator.baseview.rewardpopview.MBAcquireRewardPopView.7
            @Override // java.lang.Runnable
            public void run() {
                AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
                alphaAnimation.setDuration(300L);
                alphaAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.mbridge.msdk.dycreator.baseview.rewardpopview.MBAcquireRewardPopView.7.1
                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationRepeat(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationStart(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationEnd(Animation animation) {
                        MBAcquireRewardPopView.this.f19656i = false;
                        MBAcquireRewardPopView.this.setVisibility(8);
                        MBAcquireRewardPopView.this.removeAllViews();
                    }
                });
                MBAcquireRewardPopView.this.startAnimation(alphaAnimation);
            }
        };
        this.f19662o = new View.OnTouchListener() { // from class: com.mbridge.msdk.dycreator.baseview.rewardpopview.MBAcquireRewardPopView.8
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    MBAcquireRewardPopView.this.f19651d = motionEvent.getX();
                    MBAcquireRewardPopView.this.f19652e = motionEvent.getY();
                } else if (action != 1) {
                    if (action == 2) {
                        MBAcquireRewardPopView.this.f19653f = motionEvent.getX();
                        MBAcquireRewardPopView.this.f19654g = motionEvent.getY();
                    }
                } else if (MBAcquireRewardPopView.this.f19653f <= MBAcquireRewardPopView.this.f19651d) {
                    MBAcquireRewardPopView.this.f19649b.behaviourListener.onOutOfContentClicked(MBAcquireRewardPopView.this.f19651d, MBAcquireRewardPopView.this.f19652e);
                } else if (Math.abs(MBAcquireRewardPopView.this.f19653f - MBAcquireRewardPopView.this.f19651d) <= 50.0f || Math.abs(MBAcquireRewardPopView.this.f19654g - MBAcquireRewardPopView.this.f19652e) >= 100.0f) {
                    MBAcquireRewardPopView.this.f19649b.behaviourListener.onOutOfContentClicked(MBAcquireRewardPopView.this.f19651d, MBAcquireRewardPopView.this.f19652e);
                } else {
                    if (MBAcquireRewardPopView.this.f19657j) {
                        return false;
                    }
                    MBAcquireRewardPopView mBAcquireRewardPopView = MBAcquireRewardPopView.this;
                    mBAcquireRewardPopView.removeCallbacks(mBAcquireRewardPopView.f19660m);
                    MBAcquireRewardPopView.this.f19657j = true;
                    View m24702e = MBAcquireRewardPopView.m24702e(MBAcquireRewardPopView.this);
                    View childAt = MBAcquireRewardPopView.this.getChildAt(0);
                    if (childAt != null) {
                        MBAcquireRewardPopView.m24693a(MBAcquireRewardPopView.this, childAt, m24702e);
                    }
                    if (MBAcquireRewardPopView.this.f19649b.behaviourListener != null) {
                        MBAcquireRewardPopView.this.f19649b.behaviourListener.onReceivedSuccess(MBAcquireRewardPopView.this.f19649b.reduceTime);
                    }
                    MBAcquireRewardPopView mBAcquireRewardPopView2 = MBAcquireRewardPopView.this;
                    mBAcquireRewardPopView2.postDelayed(mBAcquireRewardPopView2.f19661n, 2000L);
                }
                return false;
            }
        };
        this.f19663p = new View.OnClickListener() { // from class: com.mbridge.msdk.dycreator.baseview.rewardpopview.MBAcquireRewardPopView.9
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (MBAcquireRewardPopView.this.f19649b.behaviourListener != null) {
                    MBAcquireRewardPopView.this.f19649b.behaviourListener.onOutOfContentClicked(MBAcquireRewardPopView.this.f19651d, MBAcquireRewardPopView.this.f19652e);
                }
            }
        };
        this.f19664q = new View.OnClickListener() { // from class: com.mbridge.msdk.dycreator.baseview.rewardpopview.MBAcquireRewardPopView.10
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (MBAcquireRewardPopView.this.f19649b.behaviourListener != null) {
                    MBAcquireRewardPopView.this.f19649b.behaviourListener.onReceivedFail(AcquireRewardPopViewConst.DEFAULT_REASON_CLICK_CLOSE);
                }
                MBAcquireRewardPopView.this.f19656i = false;
                MBAcquireRewardPopView.this.setVisibility(8);
                MBAcquireRewardPopView.this.removeAllViews();
            }
        };
    }

    public MBAcquireRewardPopView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f19648a = "MBAcquireRewardPopView";
        this.f19651d = 0.0f;
        this.f19652e = 0.0f;
        this.f19653f = 0.0f;
        this.f19654g = 0.0f;
        this.f19659l = new View.OnClickListener() { // from class: com.mbridge.msdk.dycreator.baseview.rewardpopview.MBAcquireRewardPopView.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MBAcquireRewardPopView mBAcquireRewardPopView = MBAcquireRewardPopView.this;
                mBAcquireRewardPopView.removeCallbacks(mBAcquireRewardPopView.f19660m);
                String str = (String) view.getTag();
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                boolean contains = MBAcquireRewardPopView.this.f19649b.rightAnswerList.contains(str);
                MBAcquireRewardPopView mBAcquireRewardPopView2 = MBAcquireRewardPopView.this;
                View m24702e = contains ? MBAcquireRewardPopView.m24702e(mBAcquireRewardPopView2) : MBAcquireRewardPopView.m24703f(mBAcquireRewardPopView2);
                View childAt = MBAcquireRewardPopView.this.getChildAt(0);
                if (childAt != null) {
                    MBAcquireRewardPopView.m24693a(MBAcquireRewardPopView.this, childAt, m24702e);
                }
                if (MBAcquireRewardPopView.this.f19649b.behaviourListener != null) {
                    if (contains) {
                        MBAcquireRewardPopView.this.f19649b.behaviourListener.onReceivedSuccess(MBAcquireRewardPopView.this.f19649b.reduceTime);
                    } else {
                        MBAcquireRewardPopView.this.f19649b.behaviourListener.onReceivedFail(AcquireRewardPopViewConst.DEFAULT_REASON_CLICK_WRONG_ANSWER);
                    }
                }
                MBAcquireRewardPopView mBAcquireRewardPopView3 = MBAcquireRewardPopView.this;
                mBAcquireRewardPopView3.postDelayed(mBAcquireRewardPopView3.f19661n, 2000L);
            }
        };
        this.f19660m = new Runnable() { // from class: com.mbridge.msdk.dycreator.baseview.rewardpopview.MBAcquireRewardPopView.6
            @Override // java.lang.Runnable
            public void run() {
                if (MBAcquireRewardPopView.this.f19655h <= 0) {
                    if (MBAcquireRewardPopView.this.f19649b.behaviourListener != null) {
                        MBAcquireRewardPopView.this.f19649b.behaviourListener.onReceivedFail(AcquireRewardPopViewConst.DEFAULT_REASON_AUTO_DISMISS);
                    }
                    MBAcquireRewardPopView.this.f19656i = false;
                    MBAcquireRewardPopView.this.setVisibility(8);
                    MBAcquireRewardPopView.this.removeAllViews();
                    return;
                }
                MBAcquireRewardPopView.m24706i(MBAcquireRewardPopView.this);
                MBAcquireRewardPopView mBAcquireRewardPopView = MBAcquireRewardPopView.this;
                mBAcquireRewardPopView.postDelayed(mBAcquireRewardPopView.f19660m, 1000L);
            }
        };
        this.f19661n = new Runnable() { // from class: com.mbridge.msdk.dycreator.baseview.rewardpopview.MBAcquireRewardPopView.7
            @Override // java.lang.Runnable
            public void run() {
                AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
                alphaAnimation.setDuration(300L);
                alphaAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.mbridge.msdk.dycreator.baseview.rewardpopview.MBAcquireRewardPopView.7.1
                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationRepeat(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationStart(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationEnd(Animation animation) {
                        MBAcquireRewardPopView.this.f19656i = false;
                        MBAcquireRewardPopView.this.setVisibility(8);
                        MBAcquireRewardPopView.this.removeAllViews();
                    }
                });
                MBAcquireRewardPopView.this.startAnimation(alphaAnimation);
            }
        };
        this.f19662o = new View.OnTouchListener() { // from class: com.mbridge.msdk.dycreator.baseview.rewardpopview.MBAcquireRewardPopView.8
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    MBAcquireRewardPopView.this.f19651d = motionEvent.getX();
                    MBAcquireRewardPopView.this.f19652e = motionEvent.getY();
                } else if (action != 1) {
                    if (action == 2) {
                        MBAcquireRewardPopView.this.f19653f = motionEvent.getX();
                        MBAcquireRewardPopView.this.f19654g = motionEvent.getY();
                    }
                } else if (MBAcquireRewardPopView.this.f19653f <= MBAcquireRewardPopView.this.f19651d) {
                    MBAcquireRewardPopView.this.f19649b.behaviourListener.onOutOfContentClicked(MBAcquireRewardPopView.this.f19651d, MBAcquireRewardPopView.this.f19652e);
                } else if (Math.abs(MBAcquireRewardPopView.this.f19653f - MBAcquireRewardPopView.this.f19651d) <= 50.0f || Math.abs(MBAcquireRewardPopView.this.f19654g - MBAcquireRewardPopView.this.f19652e) >= 100.0f) {
                    MBAcquireRewardPopView.this.f19649b.behaviourListener.onOutOfContentClicked(MBAcquireRewardPopView.this.f19651d, MBAcquireRewardPopView.this.f19652e);
                } else {
                    if (MBAcquireRewardPopView.this.f19657j) {
                        return false;
                    }
                    MBAcquireRewardPopView mBAcquireRewardPopView = MBAcquireRewardPopView.this;
                    mBAcquireRewardPopView.removeCallbacks(mBAcquireRewardPopView.f19660m);
                    MBAcquireRewardPopView.this.f19657j = true;
                    View m24702e = MBAcquireRewardPopView.m24702e(MBAcquireRewardPopView.this);
                    View childAt = MBAcquireRewardPopView.this.getChildAt(0);
                    if (childAt != null) {
                        MBAcquireRewardPopView.m24693a(MBAcquireRewardPopView.this, childAt, m24702e);
                    }
                    if (MBAcquireRewardPopView.this.f19649b.behaviourListener != null) {
                        MBAcquireRewardPopView.this.f19649b.behaviourListener.onReceivedSuccess(MBAcquireRewardPopView.this.f19649b.reduceTime);
                    }
                    MBAcquireRewardPopView mBAcquireRewardPopView2 = MBAcquireRewardPopView.this;
                    mBAcquireRewardPopView2.postDelayed(mBAcquireRewardPopView2.f19661n, 2000L);
                }
                return false;
            }
        };
        this.f19663p = new View.OnClickListener() { // from class: com.mbridge.msdk.dycreator.baseview.rewardpopview.MBAcquireRewardPopView.9
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (MBAcquireRewardPopView.this.f19649b.behaviourListener != null) {
                    MBAcquireRewardPopView.this.f19649b.behaviourListener.onOutOfContentClicked(MBAcquireRewardPopView.this.f19651d, MBAcquireRewardPopView.this.f19652e);
                }
            }
        };
        this.f19664q = new View.OnClickListener() { // from class: com.mbridge.msdk.dycreator.baseview.rewardpopview.MBAcquireRewardPopView.10
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (MBAcquireRewardPopView.this.f19649b.behaviourListener != null) {
                    MBAcquireRewardPopView.this.f19649b.behaviourListener.onReceivedFail(AcquireRewardPopViewConst.DEFAULT_REASON_CLICK_CLOSE);
                }
                MBAcquireRewardPopView.this.f19656i = false;
                MBAcquireRewardPopView.this.setVisibility(8);
                MBAcquireRewardPopView.this.removeAllViews();
            }
        };
    }

    public MBAcquireRewardPopView(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
        this.f19648a = "MBAcquireRewardPopView";
        this.f19651d = 0.0f;
        this.f19652e = 0.0f;
        this.f19653f = 0.0f;
        this.f19654g = 0.0f;
        this.f19659l = new View.OnClickListener() { // from class: com.mbridge.msdk.dycreator.baseview.rewardpopview.MBAcquireRewardPopView.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MBAcquireRewardPopView mBAcquireRewardPopView = MBAcquireRewardPopView.this;
                mBAcquireRewardPopView.removeCallbacks(mBAcquireRewardPopView.f19660m);
                String str = (String) view.getTag();
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                boolean contains = MBAcquireRewardPopView.this.f19649b.rightAnswerList.contains(str);
                MBAcquireRewardPopView mBAcquireRewardPopView2 = MBAcquireRewardPopView.this;
                View m24702e = contains ? MBAcquireRewardPopView.m24702e(mBAcquireRewardPopView2) : MBAcquireRewardPopView.m24703f(mBAcquireRewardPopView2);
                View childAt = MBAcquireRewardPopView.this.getChildAt(0);
                if (childAt != null) {
                    MBAcquireRewardPopView.m24693a(MBAcquireRewardPopView.this, childAt, m24702e);
                }
                if (MBAcquireRewardPopView.this.f19649b.behaviourListener != null) {
                    if (contains) {
                        MBAcquireRewardPopView.this.f19649b.behaviourListener.onReceivedSuccess(MBAcquireRewardPopView.this.f19649b.reduceTime);
                    } else {
                        MBAcquireRewardPopView.this.f19649b.behaviourListener.onReceivedFail(AcquireRewardPopViewConst.DEFAULT_REASON_CLICK_WRONG_ANSWER);
                    }
                }
                MBAcquireRewardPopView mBAcquireRewardPopView3 = MBAcquireRewardPopView.this;
                mBAcquireRewardPopView3.postDelayed(mBAcquireRewardPopView3.f19661n, 2000L);
            }
        };
        this.f19660m = new Runnable() { // from class: com.mbridge.msdk.dycreator.baseview.rewardpopview.MBAcquireRewardPopView.6
            @Override // java.lang.Runnable
            public void run() {
                if (MBAcquireRewardPopView.this.f19655h <= 0) {
                    if (MBAcquireRewardPopView.this.f19649b.behaviourListener != null) {
                        MBAcquireRewardPopView.this.f19649b.behaviourListener.onReceivedFail(AcquireRewardPopViewConst.DEFAULT_REASON_AUTO_DISMISS);
                    }
                    MBAcquireRewardPopView.this.f19656i = false;
                    MBAcquireRewardPopView.this.setVisibility(8);
                    MBAcquireRewardPopView.this.removeAllViews();
                    return;
                }
                MBAcquireRewardPopView.m24706i(MBAcquireRewardPopView.this);
                MBAcquireRewardPopView mBAcquireRewardPopView = MBAcquireRewardPopView.this;
                mBAcquireRewardPopView.postDelayed(mBAcquireRewardPopView.f19660m, 1000L);
            }
        };
        this.f19661n = new Runnable() { // from class: com.mbridge.msdk.dycreator.baseview.rewardpopview.MBAcquireRewardPopView.7
            @Override // java.lang.Runnable
            public void run() {
                AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
                alphaAnimation.setDuration(300L);
                alphaAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.mbridge.msdk.dycreator.baseview.rewardpopview.MBAcquireRewardPopView.7.1
                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationRepeat(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationStart(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationEnd(Animation animation) {
                        MBAcquireRewardPopView.this.f19656i = false;
                        MBAcquireRewardPopView.this.setVisibility(8);
                        MBAcquireRewardPopView.this.removeAllViews();
                    }
                });
                MBAcquireRewardPopView.this.startAnimation(alphaAnimation);
            }
        };
        this.f19662o = new View.OnTouchListener() { // from class: com.mbridge.msdk.dycreator.baseview.rewardpopview.MBAcquireRewardPopView.8
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    MBAcquireRewardPopView.this.f19651d = motionEvent.getX();
                    MBAcquireRewardPopView.this.f19652e = motionEvent.getY();
                } else if (action != 1) {
                    if (action == 2) {
                        MBAcquireRewardPopView.this.f19653f = motionEvent.getX();
                        MBAcquireRewardPopView.this.f19654g = motionEvent.getY();
                    }
                } else if (MBAcquireRewardPopView.this.f19653f <= MBAcquireRewardPopView.this.f19651d) {
                    MBAcquireRewardPopView.this.f19649b.behaviourListener.onOutOfContentClicked(MBAcquireRewardPopView.this.f19651d, MBAcquireRewardPopView.this.f19652e);
                } else if (Math.abs(MBAcquireRewardPopView.this.f19653f - MBAcquireRewardPopView.this.f19651d) <= 50.0f || Math.abs(MBAcquireRewardPopView.this.f19654g - MBAcquireRewardPopView.this.f19652e) >= 100.0f) {
                    MBAcquireRewardPopView.this.f19649b.behaviourListener.onOutOfContentClicked(MBAcquireRewardPopView.this.f19651d, MBAcquireRewardPopView.this.f19652e);
                } else {
                    if (MBAcquireRewardPopView.this.f19657j) {
                        return false;
                    }
                    MBAcquireRewardPopView mBAcquireRewardPopView = MBAcquireRewardPopView.this;
                    mBAcquireRewardPopView.removeCallbacks(mBAcquireRewardPopView.f19660m);
                    MBAcquireRewardPopView.this.f19657j = true;
                    View m24702e = MBAcquireRewardPopView.m24702e(MBAcquireRewardPopView.this);
                    View childAt = MBAcquireRewardPopView.this.getChildAt(0);
                    if (childAt != null) {
                        MBAcquireRewardPopView.m24693a(MBAcquireRewardPopView.this, childAt, m24702e);
                    }
                    if (MBAcquireRewardPopView.this.f19649b.behaviourListener != null) {
                        MBAcquireRewardPopView.this.f19649b.behaviourListener.onReceivedSuccess(MBAcquireRewardPopView.this.f19649b.reduceTime);
                    }
                    MBAcquireRewardPopView mBAcquireRewardPopView2 = MBAcquireRewardPopView.this;
                    mBAcquireRewardPopView2.postDelayed(mBAcquireRewardPopView2.f19661n, 2000L);
                }
                return false;
            }
        };
        this.f19663p = new View.OnClickListener() { // from class: com.mbridge.msdk.dycreator.baseview.rewardpopview.MBAcquireRewardPopView.9
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (MBAcquireRewardPopView.this.f19649b.behaviourListener != null) {
                    MBAcquireRewardPopView.this.f19649b.behaviourListener.onOutOfContentClicked(MBAcquireRewardPopView.this.f19651d, MBAcquireRewardPopView.this.f19652e);
                }
            }
        };
        this.f19664q = new View.OnClickListener() { // from class: com.mbridge.msdk.dycreator.baseview.rewardpopview.MBAcquireRewardPopView.10
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (MBAcquireRewardPopView.this.f19649b.behaviourListener != null) {
                    MBAcquireRewardPopView.this.f19649b.behaviourListener.onReceivedFail(AcquireRewardPopViewConst.DEFAULT_REASON_CLICK_CLOSE);
                }
                MBAcquireRewardPopView.this.f19656i = false;
                MBAcquireRewardPopView.this.setVisibility(8);
                MBAcquireRewardPopView.this.removeAllViews();
            }
        };
    }

    public void init(AcquireRewardPopViewParameters acquireRewardPopViewParameters) {
        View view;
        if (acquireRewardPopViewParameters == null) {
            C7712aa.m26198d("MBAcquireRewardPopView", "Must generate parameters.");
            return;
        }
        this.f19649b = acquireRewardPopViewParameters;
        if (acquireRewardPopViewParameters.viewType == 1) {
            ArrayList<String> arrayList = new ArrayList<>();
            AcquireRewardPopViewParameters acquireRewardPopViewParameters2 = this.f19649b;
            if (acquireRewardPopViewParameters2 != null) {
                if (acquireRewardPopViewParameters2.rightAnswerList != null) {
                    arrayList.addAll(this.f19649b.rightAnswerList);
                }
                if (this.f19649b.wrongAnswerList != null) {
                    int nextInt = new Random().nextInt(this.f19649b.wrongAnswerList.size());
                    if (nextInt > this.f19649b.wrongAnswerList.size() - 1) {
                        nextInt = 0;
                    }
                    arrayList.add(this.f19649b.wrongAnswerList.get(nextInt));
                }
            }
            view = m24690a(arrayList);
            if (this.f19649b.canClickMaskArea) {
                setOnClickListener(this.f19663p);
            }
        } else {
            view = null;
        }
        if (this.f19649b.viewType == 2) {
            int m26267b = C7717af.m26267b(getContext(), 290.0f);
            LinearLayout linearLayout = new LinearLayout(getContext());
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(m26267b, -2);
            layoutParams.addRule(13);
            linearLayout.setLayoutParams(layoutParams);
            linearLayout.setOrientation(1);
            MBGradientAndShadowTextView.GradientAndShadowParameters gradientAndShadowParameters = new MBGradientAndShadowTextView.GradientAndShadowParameters();
            gradientAndShadowParameters.gradientStartColor = this.f19649b.successTitleGradientStartColor;
            gradientAndShadowParameters.gradientEndColor = this.f19649b.successTitleGradientEndColor;
            gradientAndShadowParameters.shadowColor = this.f19649b.successTitleShadowColor;
            gradientAndShadowParameters.textSize = 30;
            MBGradientAndShadowTextView mBGradientAndShadowTextView = new MBGradientAndShadowTextView(getContext(), gradientAndShadowParameters);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams2.setMargins(0, 0, 0, C7717af.m26267b(getContext(), 12.0f));
            layoutParams2.gravity = 1;
            mBGradientAndShadowTextView.setLayoutParams(layoutParams2);
            mBGradientAndShadowTextView.setText(String.format(" %s ", this.f19649b.slideTitle));
            mBGradientAndShadowTextView.setGravity(17);
            linearLayout.addView(mBGradientAndShadowTextView);
            GradientDrawable m24689a = m24689a(new int[]{AcquireRewardPopViewConst.DEFAULT_COLOR_00FDB258, AcquireRewardPopViewConst.DEFAULT_COLOR_FFE39E4A, AcquireRewardPopViewConst.DEFAULT_COLOR_FFE39E4A, AcquireRewardPopViewConst.DEFAULT_COLOR_00F3A850}, GradientDrawable.Orientation.LEFT_RIGHT);
            this.f19658k = new TextView(getContext());
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams3.gravity = 1;
            layoutParams3.setMargins(0, 0, 0, C7717af.m26267b(getContext(), 25.0f));
            this.f19658k.setLayoutParams(layoutParams3);
            this.f19658k.setTextSize(12.0f);
            this.f19658k.setGravity(17);
            this.f19658k.setTextColor(this.f19649b.successTipTextColor);
            this.f19658k.setText(String.format(this.f19649b.slideTip, Integer.valueOf(this.f19649b.reduceTime)));
            int m26267b2 = C7717af.m26267b(getContext(), 6.0f);
            int m26267b3 = C7717af.m26267b(getContext(), 32.0f);
            this.f19658k.setPadding(m26267b3, m26267b2, m26267b3, m26267b2);
            this.f19658k.setBackground(m24689a);
            linearLayout.addView(this.f19658k);
            ImageView imageView = new ImageView(getContext());
            LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams4.gravity = 1;
            imageView.setLayoutParams(layoutParams4);
            imageView.setBackgroundResource(getResources().getIdentifier("mbridge_slide_rightarrow", "drawable", C7535b.m25216d().m25227b()));
            linearLayout.addView(imageView);
            ImageView imageView2 = new ImageView(getContext());
            imageView2.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
            imageView2.setBackgroundResource(getResources().getIdentifier("mbridge_slide_hand", "drawable", C7535b.m25216d().m25227b()));
            linearLayout.addView(imageView2);
            imageView2.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.mbridge.msdk.dycreator.baseview.rewardpopview.MBAcquireRewardPopView.1
                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewAttachedToWindow(View view2) {
                    MBAcquireRewardPopView.m24692a(MBAcquireRewardPopView.this, view2);
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewDetachedFromWindow(View view2) {
                    if (MBAcquireRewardPopView.this.f19650c != null) {
                        MBAcquireRewardPopView.this.f19650c.cancel();
                    }
                }
            });
            linearLayout.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.mbridge.msdk.dycreator.baseview.rewardpopview.MBAcquireRewardPopView.2
                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewDetachedFromWindow(View view2) {
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewAttachedToWindow(View view2) {
                    MBAcquireRewardPopView.this.setLongClickable(true);
                    MBAcquireRewardPopView mBAcquireRewardPopView = MBAcquireRewardPopView.this;
                    mBAcquireRewardPopView.setOnTouchListener(mBAcquireRewardPopView.f19662o);
                }
            });
            view = linearLayout;
        }
        if (view != null) {
            setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
            setBackgroundColor(this.f19649b.containerBackgroundColor);
            addView(view);
            if (this.f19649b.autoDismissTime > 0) {
                this.f19655h = this.f19649b.autoDismissTime;
                post(this.f19660m);
                this.f19656i = true;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f19660m);
    }

    /* renamed from: a */
    private View m24690a(ArrayList<String> arrayList) {
        LinearLayout linearLayout = new LinearLayout(getContext());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(C7717af.m26267b(getContext(), 290.0f), -2);
        layoutParams.addRule(13);
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setOrientation(1);
        linearLayout.setClickable(true);
        int i2 = this.f19649b.viewBackLayerTopColor;
        int i3 = this.f19649b.viewBackLayerBottomColor;
        int i4 = this.f19649b.viewForegroundTopColor;
        int i5 = this.f19649b.viewForegroundBottomColor;
        GradientDrawable m24689a = m24689a(new int[]{i2, i3}, GradientDrawable.Orientation.TOP_BOTTOM);
        m24689a.setCornerRadius(C7717af.m26267b(getContext(), 12.0f));
        GradientDrawable m24689a2 = m24689a(new int[]{i4, i5}, GradientDrawable.Orientation.TOP_BOTTOM);
        m24689a2.setCornerRadius(C7717af.m26267b(getContext(), 12.0f));
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{m24689a, m24689a2});
        layerDrawable.setLayerInset(1, 5, 5, 5, 5);
        linearLayout.setBackground(layerDrawable);
        ImageView imageView = new ImageView(getContext());
        int m26267b = C7717af.m26267b(getContext(), 20.0f);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(m26267b, m26267b);
        layoutParams2.gravity = GravityCompat.END;
        layoutParams2.setMargins(0, 13, 13, 0);
        imageView.setLayoutParams(layoutParams2);
        imageView.setImageResource(getResources().getIdentifier("mbridge_reward_popview_close", "drawable", C7535b.m25216d().m25227b()));
        imageView.setOnClickListener(this.f19664q);
        linearLayout.addView(imageView);
        TextView textView = new TextView(getContext());
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 1;
        int m26267b2 = C7717af.m26267b(getContext(), 18.0f);
        layoutParams3.setMargins(m26267b2, 5, m26267b2, C7717af.m26267b(getContext(), 12.0f));
        textView.setLayoutParams(layoutParams3);
        textView.setText(this.f19649b.title);
        textView.setTextColor(this.f19649b.titleTextColor);
        textView.setTextSize(18.0f);
        textView.setGravity(17);
        linearLayout.addView(textView);
        if (arrayList != null && arrayList.size() > 1) {
            int m26267b3 = C7717af.m26267b(getContext(), 8.0f);
            int m26267b4 = C7717af.m26267b(getContext(), 24.0f);
            int m26267b5 = C7717af.m26267b(getContext(), 30.0f);
            int m26267b6 = C7717af.m26267b(getContext(), 12.0f);
            int m26267b7 = C7717af.m26267b(getContext(), 40.0f);
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                boolean contains = this.f19649b.rightAnswerList.contains(arrayList.get(i6));
                TextView textView2 = new TextView(getContext());
                LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
                layoutParams4.gravity = 1;
                layoutParams4.setMargins(m26267b5, m26267b6, m26267b5, 0);
                textView2.setPadding(m26267b4, m26267b3, m26267b4, m26267b3);
                textView2.setLayoutParams(layoutParams4);
                textView2.setText(arrayList.get(i6));
                textView2.setSingleLine(true);
                textView2.setEllipsize(TextUtils.TruncateAt.END);
                textView2.setTag(arrayList.get(i6));
                textView2.setTextSize(17.0f);
                textView2.setGravity(17);
                AcquireRewardPopViewParameters acquireRewardPopViewParameters = this.f19649b;
                textView2.setTextColor(contains ? acquireRewardPopViewParameters.buttonTextLightColor : acquireRewardPopViewParameters.buttonTextDarkColor);
                AcquireRewardPopViewParameters acquireRewardPopViewParameters2 = this.f19649b;
                int i7 = contains ? acquireRewardPopViewParameters2.buttonBackgroundLightColor : acquireRewardPopViewParameters2.buttonBackgroundDarkColor;
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setColor(i7);
                gradientDrawable.setShape(0);
                gradientDrawable.setCornerRadius(m26267b7);
                textView2.setBackground(gradientDrawable);
                textView2.setOnClickListener(this.f19659l);
                linearLayout.addView(textView2);
            }
        }
        this.f19658k = new TextView(getContext());
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
        int m26267b8 = C7717af.m26267b(getContext(), 16.0f);
        int m26267b9 = C7717af.m26267b(getContext(), 18.0f);
        layoutParams5.setMargins(m26267b9, m26267b8, m26267b9, m26267b8);
        layoutParams5.gravity = 1;
        this.f19658k.setLayoutParams(layoutParams5);
        this.f19658k.setText(String.format(this.f19649b.tips, Integer.valueOf(this.f19649b.reduceTime)));
        this.f19658k.setTextColor(this.f19649b.tipTextColor);
        this.f19658k.setGravity(17);
        this.f19658k.setTextSize(12.0f);
        linearLayout.addView(this.f19658k);
        return linearLayout;
    }

    /* renamed from: a */
    private GradientDrawable m24689a(int[] iArr, GradientDrawable.Orientation orientation) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColors(iArr);
        gradientDrawable.setGradientType(0);
        gradientDrawable.setOrientation(orientation);
        gradientDrawable.setShape(0);
        return gradientDrawable;
    }

    public void onTimeLessThanReduce(int i2) {
        this.f19649b.reduceTime = i2;
        TextView textView = this.f19658k;
        if (textView != null) {
            textView.setText(String.format(this.f19649b.tips, Integer.valueOf(this.f19649b.reduceTime)));
        }
    }

    public void onResume() {
        if (!this.f19656i || this.f19655h <= 0) {
            return;
        }
        post(this.f19660m);
    }

    public void onPause() {
        if (!this.f19656i || this.f19655h <= 0) {
            return;
        }
        removeCallbacks(this.f19660m);
    }

    public void onStop() {
        if (!this.f19656i || this.f19655h <= 0) {
            return;
        }
        removeCallbacks(this.f19660m);
    }

    /* renamed from: a */
    static /* synthetic */ void m24692a(MBAcquireRewardPopView mBAcquireRewardPopView, final View view) {
        TranslateAnimation translateAnimation = new TranslateAnimation(2, 0.0f, 2, 0.8f, 1, 0.0f, 1, 0.0f);
        translateAnimation.setDuration(1000L);
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setDuration(1000L);
        AnimationSet animationSet = new AnimationSet(true);
        mBAcquireRewardPopView.f19650c = animationSet;
        animationSet.addAnimation(translateAnimation);
        mBAcquireRewardPopView.f19650c.addAnimation(alphaAnimation);
        final AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation2.setDuration(1000L);
        alphaAnimation2.setAnimationListener(new Animation.AnimationListener() { // from class: com.mbridge.msdk.dycreator.baseview.rewardpopview.MBAcquireRewardPopView.3
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                view.startAnimation(MBAcquireRewardPopView.this.f19650c);
            }
        });
        mBAcquireRewardPopView.f19650c.setAnimationListener(new Animation.AnimationListener() { // from class: com.mbridge.msdk.dycreator.baseview.rewardpopview.MBAcquireRewardPopView.4
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                view.startAnimation(alphaAnimation2);
            }
        });
        view.startAnimation(mBAcquireRewardPopView.f19650c);
    }

    /* renamed from: e */
    static /* synthetic */ View m24702e(MBAcquireRewardPopView mBAcquireRewardPopView) {
        String str;
        LinearLayout linearLayout = new LinearLayout(mBAcquireRewardPopView.getContext());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13);
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setOrientation(1);
        MBGradientAndShadowTextView.GradientAndShadowParameters gradientAndShadowParameters = new MBGradientAndShadowTextView.GradientAndShadowParameters();
        gradientAndShadowParameters.gradientStartColor = mBAcquireRewardPopView.f19649b.successTitleGradientStartColor;
        gradientAndShadowParameters.gradientEndColor = mBAcquireRewardPopView.f19649b.successTitleGradientEndColor;
        gradientAndShadowParameters.shadowColor = mBAcquireRewardPopView.f19649b.successTitleShadowColor;
        MBGradientAndShadowTextView mBGradientAndShadowTextView = new MBGradientAndShadowTextView(mBAcquireRewardPopView.getContext(), gradientAndShadowParameters);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.setMargins(0, 0, 0, C7717af.m26267b(mBAcquireRewardPopView.getContext(), 12.0f));
        layoutParams2.gravity = 1;
        mBGradientAndShadowTextView.setLayoutParams(layoutParams2);
        if (mBAcquireRewardPopView.f19649b.viewType == 1) {
            str = mBAcquireRewardPopView.f19649b.successTitle;
        } else {
            str = mBAcquireRewardPopView.f19649b.viewType == 2 ? mBAcquireRewardPopView.f19649b.slideSuccessTitle : "";
        }
        mBGradientAndShadowTextView.setGravity(17);
        mBGradientAndShadowTextView.setText(String.format(" %s ", str));
        linearLayout.addView(mBGradientAndShadowTextView);
        GradientDrawable m24689a = mBAcquireRewardPopView.m24689a(new int[]{AcquireRewardPopViewConst.DEFAULT_COLOR_00FDB258, AcquireRewardPopViewConst.DEFAULT_COLOR_FFE39E4A, AcquireRewardPopViewConst.DEFAULT_COLOR_FFE39E4A, AcquireRewardPopViewConst.DEFAULT_COLOR_00F3A850}, GradientDrawable.Orientation.LEFT_RIGHT);
        TextView textView = new TextView(mBAcquireRewardPopView.getContext());
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 1;
        textView.setLayoutParams(layoutParams3);
        textView.setTextSize(12.0f);
        textView.setGravity(17);
        textView.setTextColor(mBAcquireRewardPopView.f19649b.successTipTextColor);
        textView.setText(String.format(mBAcquireRewardPopView.f19649b.successTip, Integer.valueOf(mBAcquireRewardPopView.f19649b.reduceTime)));
        int m26267b = C7717af.m26267b(mBAcquireRewardPopView.getContext(), 6.0f);
        int m26267b2 = C7717af.m26267b(mBAcquireRewardPopView.getContext(), 32.0f);
        textView.setPadding(m26267b2, m26267b, m26267b2, m26267b);
        textView.setBackground(m24689a);
        linearLayout.addView(textView);
        return linearLayout;
    }

    /* renamed from: f */
    static /* synthetic */ View m24703f(MBAcquireRewardPopView mBAcquireRewardPopView) {
        LinearLayout linearLayout = new LinearLayout(mBAcquireRewardPopView.getContext());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13);
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setOrientation(1);
        MBGradientAndShadowTextView.GradientAndShadowParameters gradientAndShadowParameters = new MBGradientAndShadowTextView.GradientAndShadowParameters();
        gradientAndShadowParameters.gradientStartColor = mBAcquireRewardPopView.f19649b.failTitleGradientStartColor;
        gradientAndShadowParameters.gradientEndColor = mBAcquireRewardPopView.f19649b.failTitleGradientEndColor;
        gradientAndShadowParameters.shadowColor = mBAcquireRewardPopView.f19649b.failTitleShadowColor;
        MBGradientAndShadowTextView mBGradientAndShadowTextView = new MBGradientAndShadowTextView(mBAcquireRewardPopView.getContext(), gradientAndShadowParameters);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.setMargins(0, 0, 0, C7717af.m26267b(mBAcquireRewardPopView.getContext(), 12.0f));
        layoutParams2.gravity = 1;
        mBGradientAndShadowTextView.setGravity(17);
        mBGradientAndShadowTextView.setLayoutParams(layoutParams2);
        mBGradientAndShadowTextView.setText(String.format(" %s ", mBAcquireRewardPopView.f19649b.failTitle));
        linearLayout.addView(mBGradientAndShadowTextView);
        GradientDrawable m24689a = mBAcquireRewardPopView.m24689a(new int[]{AcquireRewardPopViewConst.DEFAULT_COLOR_00B09A80, AcquireRewardPopViewConst.DEFAULT_COLOR_FFB09A80, AcquireRewardPopViewConst.DEFAULT_COLOR_FFB09A80, AcquireRewardPopViewConst.DEFAULT_COLOR_00B09A80}, GradientDrawable.Orientation.LEFT_RIGHT);
        TextView textView = new TextView(mBAcquireRewardPopView.getContext());
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 1;
        textView.setLayoutParams(layoutParams3);
        textView.setTextSize(12.0f);
        textView.setGravity(17);
        textView.setTextColor(mBAcquireRewardPopView.f19649b.failTipTextColor);
        textView.setText(String.format(mBAcquireRewardPopView.f19649b.failTip, ""));
        int m26267b = C7717af.m26267b(mBAcquireRewardPopView.getContext(), 6.0f);
        int m26267b2 = C7717af.m26267b(mBAcquireRewardPopView.getContext(), 32.0f);
        textView.setPadding(m26267b2, m26267b, m26267b2, m26267b);
        textView.setBackground(m24689a);
        linearLayout.addView(textView);
        return linearLayout;
    }

    /* renamed from: a */
    static /* synthetic */ void m24693a(MBAcquireRewardPopView mBAcquireRewardPopView, View view, View view2) {
        mBAcquireRewardPopView.removeView(view);
        mBAcquireRewardPopView.addView(view2);
    }
}
