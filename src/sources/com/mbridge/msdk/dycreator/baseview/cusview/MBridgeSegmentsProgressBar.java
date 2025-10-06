package com.mbridge.msdk.dycreator.baseview.cusview;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ScaleDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7745t;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class MBridgeSegmentsProgressBar extends LinearLayout {

    /* renamed from: a */
    private final String f19595a;

    /* renamed from: b */
    private int f19596b;

    /* renamed from: c */
    private int f19597c;

    /* renamed from: d */
    private int f19598d;

    /* renamed from: e */
    private int f19599e;

    /* renamed from: f */
    private int f19600f;

    /* renamed from: g */
    private int f19601g;

    /* renamed from: h */
    private int f19602h;

    /* renamed from: i */
    private List<ProgressBar> f19603i;

    /* renamed from: j */
    private TextView f19604j;

    /* renamed from: k */
    private String f19605k;

    /* renamed from: l */
    private boolean f19606l;

    public MBridgeSegmentsProgressBar(Context context) {
        super(context);
        this.f19595a = "MBridgeSegmentsProgressBar";
        this.f19597c = 1;
        this.f19598d = 20;
        this.f19599e = 10;
        this.f19600f = 1;
        this.f19601g = -1711276033;
        this.f19602h = -1;
        this.f19603i = new ArrayList();
        this.f19606l = false;
    }

    public MBridgeSegmentsProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f19595a = "MBridgeSegmentsProgressBar";
        this.f19597c = 1;
        this.f19598d = 20;
        this.f19599e = 10;
        this.f19600f = 1;
        this.f19601g = -1711276033;
        this.f19602h = -1;
        this.f19603i = new ArrayList();
        this.f19606l = false;
    }

    public MBridgeSegmentsProgressBar(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f19595a = "MBridgeSegmentsProgressBar";
        this.f19597c = 1;
        this.f19598d = 20;
        this.f19599e = 10;
        this.f19600f = 1;
        this.f19601g = -1711276033;
        this.f19602h = -1;
        this.f19603i = new ArrayList();
        this.f19606l = false;
    }

    public MBridgeSegmentsProgressBar(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
        this.f19595a = "MBridgeSegmentsProgressBar";
        this.f19597c = 1;
        this.f19598d = 20;
        this.f19599e = 10;
        this.f19600f = 1;
        this.f19601g = -1711276033;
        this.f19602h = -1;
        this.f19603i = new ArrayList();
        this.f19606l = false;
    }

    public void init(int i2, int i3) {
        this.f19596b = i2;
        this.f19597c = i3;
        m24685a();
    }

    public void init(int i2, int i3, int i4, int i5) {
        this.f19596b = i2;
        this.f19597c = i3;
        this.f19602h = i4;
        this.f19601g = i5;
        m24685a();
    }

    public void init(int i2, int i3, int i4, int i5, int i6, int i7) {
        this.f19596b = i2;
        this.f19597c = i3;
        this.f19602h = i4;
        this.f19601g = i5;
        this.f19598d = i6;
        this.f19599e = i7;
        m24685a();
    }

    /* renamed from: a */
    private void m24685a() {
        Drawable drawable;
        try {
            this.f19606l = getContext().getResources().getConfiguration().locale.getLanguage().contains("zh");
        } catch (Throwable th) {
            C7712aa.m26198d("MBridgeSegmentsProgressBar", th.getMessage());
        }
        try {
            if (this.f19597c == 1) {
                setOrientation(1);
                if (TextUtils.isEmpty(this.f19605k)) {
                    this.f19605k = this.f19606l ? "正在播放第%s个，共%s个视频" : "The %s is playing, %s videos.";
                }
            }
            if (this.f19597c == 2) {
                setOrientation(0);
                if (TextUtils.isEmpty(this.f19605k)) {
                    this.f19605k = this.f19606l ? "广告 %s/%s" : "ADS %s/%s";
                }
            }
            this.f19603i.clear();
            removeAllViews();
            setBackground(m24687c());
            TextView textView = new TextView(getContext());
            this.f19604j = textView;
            textView.setTextColor(-1);
            this.f19604j.setTextSize(12.0f);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            this.f19604j.setLayoutParams(layoutParams);
            if (this.f19597c == 1) {
                layoutParams.gravity = 5;
                TextView textView2 = this.f19604j;
                int i2 = this.f19598d;
                textView2.setPadding(i2 / 2, 15, i2 / 2, 5);
            }
            if (this.f19597c == 2) {
                this.f19604j.setGravity(16);
                TextView textView3 = this.f19604j;
                int i3 = this.f19598d;
                textView3.setPadding(i3 / 2, 0, i3 / 2, 0);
            }
            try {
                int m26412a = C7745t.m26412a(getContext(), "mbridge_reward_video_icon", "drawable");
                if (m26412a != 0 && (drawable = getContext().getResources().getDrawable(m26412a)) != null) {
                    drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
                    this.f19604j.setCompoundDrawables(drawable, null, null, null);
                    this.f19604j.setCompoundDrawablePadding(5);
                }
            } catch (Throwable th2) {
                C7712aa.m26198d("MBridgeSegmentsProgressBar", th2.getMessage());
            }
            this.f19604j.setText(m24684a(this.f19600f));
            LinearLayout linearLayout = new LinearLayout(getContext());
            linearLayout.setOrientation(0);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, 25);
            linearLayout.setLayoutParams(layoutParams2);
            for (int i4 = 0; i4 < this.f19596b; i4++) {
                ProgressBar progressBar = new ProgressBar(getContext(), null, R.attr.progressBarStyleHorizontal);
                progressBar.setMax(100);
                progressBar.setProgress(0);
                progressBar.setProgressDrawable(m24686b());
                LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, 20, 1.0f);
                layoutParams3.leftMargin = this.f19598d / 2;
                layoutParams3.rightMargin = this.f19598d / 2;
                progressBar.setLayoutParams(layoutParams3);
                linearLayout.addView(progressBar);
                this.f19603i.add(progressBar);
            }
            if (this.f19597c == 1) {
                setPadding(15, 10, 15, 25);
                addView(this.f19604j);
                addView(linearLayout);
            }
            if (this.f19597c == 2) {
                setPadding(15, 0, 15, 25);
                layoutParams2.gravity = 16;
                layoutParams2.weight = 1.0f;
                addView(linearLayout);
                addView(this.f19604j);
            }
        } catch (Throwable th3) {
            C7712aa.m26198d("MBridgeSegmentsProgressBar", th3.getMessage());
        }
    }

    public void setIndicatorText(String str) {
        this.f19605k = str;
    }

    public void setProgress(int i2, int i3) {
        try {
            if (this.f19603i.size() == 0) {
                return;
            }
            if (i3 < this.f19603i.size()) {
                this.f19603i.get(i3).setProgress(i2);
            }
            int i4 = i3 + 1;
            if (i4 > this.f19600f) {
                this.f19600f = i4;
                TextView textView = this.f19604j;
                if (textView != null) {
                    textView.setText(m24684a(i4));
                }
            }
        } catch (Throwable th) {
            C7712aa.m26198d("MBridgeSegmentsProgressBar", th.getMessage());
        }
    }

    /* renamed from: a */
    private StringBuilder m24684a(int i2) {
        StringBuilder sb = new StringBuilder();
        try {
            sb.append(String.format(this.f19605k, Integer.valueOf(i2), Integer.valueOf(this.f19596b)));
        } catch (Throwable th) {
            sb.append(this.f19596b);
            sb.append("videos, the");
            sb.append(i2);
            sb.append(" is playing.");
            C7712aa.m26198d("MBridgeSegmentsProgressBar", th.getMessage());
        }
        return sb;
    }

    public void dismiss() {
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(1000L);
        alphaAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.mbridge.msdk.dycreator.baseview.cusview.MBridgeSegmentsProgressBar.1
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                MBridgeSegmentsProgressBar.this.setVisibility(8);
            }
        });
        startAnimation(alphaAnimation);
    }

    /* renamed from: b */
    private LayerDrawable m24686b() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(this.f19599e);
        gradientDrawable.setColor(this.f19601g);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(0);
        gradientDrawable2.setCornerRadius(this.f19599e);
        gradientDrawable2.setColor(this.f19602h);
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{gradientDrawable, new ScaleDrawable(gradientDrawable2, 3, 1.0f, -1.0f)});
        layerDrawable.setId(0, R.id.background);
        layerDrawable.setId(1, R.id.progress);
        return layerDrawable;
    }

    /* renamed from: c */
    private GradientDrawable m24687c() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setGradientType(0);
        gradientDrawable.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
        gradientDrawable.setDither(true);
        gradientDrawable.setColors(new int[]{0, 1291845632});
        return gradientDrawable;
    }
}
