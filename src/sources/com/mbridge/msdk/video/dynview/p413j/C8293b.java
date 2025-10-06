package com.mbridge.msdk.video.dynview.p413j;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mbridge.msdk.dycreator.baseview.MBFrameLayout;
import com.mbridge.msdk.dycreator.baseview.MBStarLevelLayoutView;
import com.mbridge.msdk.dycreator.baseview.MBTextView;
import com.mbridge.msdk.dycreator.baseview.cusview.MBridgeFramLayout;
import com.mbridge.msdk.dycreator.baseview.cusview.MBridgeTextView;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.foundation.tools.C7745t;
import com.mbridge.msdk.video.dynview.C8271c;
import com.mbridge.msdk.video.dynview.p400a.C8267a;
import com.mbridge.msdk.video.dynview.p408h.C8286b;
import com.mbridge.msdk.video.dynview.p409i.p411b.C8289a;
import com.mbridge.msdk.video.dynview.widget.MBridgeLevelLayoutView;
import com.mbridge.msdk.video.dynview.widget.MBridgeRelativeLayout;
import com.mbridge.msdk.video.module.MBridgeClickCTAView;
import java.util.Map;

/* compiled from: UIEnergizeWrapper.java */
/* renamed from: com.mbridge.msdk.video.dynview.j.b */
/* loaded from: classes4.dex */
public final class C8293b {

    /* renamed from: a */
    private String f23507a = "mbridge_top_play_bg";

    /* renamed from: b */
    private String f23508b = "mbridge_top_finger_bg";

    /* renamed from: c */
    private String f23509c = "mbridge_bottom_play_bg";

    /* renamed from: d */
    private String f23510d = "mbridge_bottom_finger_bg";

    /* renamed from: e */
    private String f23511e = "mbridge_tv_count";

    /* renamed from: f */
    private String f23512f = "mbridge_sound_switch";

    /* renamed from: g */
    private String f23513g = "mbridge_top_control";

    /* renamed from: h */
    private String f23514h = "mbridge_tv_title";

    /* renamed from: i */
    private String f23515i = "mbridge_tv_desc";

    /* renamed from: j */
    private String f23516j = "mbridge_tv_install";

    /* renamed from: k */
    private String f23517k = "mbridge_sv_starlevel";

    /* renamed from: l */
    private String f23518l = "mbridge_sv_heat_count_level";

    /* renamed from: m */
    private String f23519m = "mbridge_tv_cta";

    /* renamed from: n */
    private String f23520n = "mbridge_native_ec_controller";

    /* renamed from: o */
    private String f23521o = "mbridge_reward_shape_choice_rl";

    /* renamed from: p */
    private String f23522p = "#FFFFFF";

    /* renamed from: q */
    private String f23523q = "#FF000000";

    /* renamed from: r */
    private String f23524r = "#40000000";

    /* renamed from: s */
    private String f23525s = "#CAEF79";

    /* renamed from: t */
    private String f23526t = "#2196F3";

    /* renamed from: u */
    private String f23527u = "#402196F3";

    /* renamed from: v */
    private String f23528v = "#8FC31F";

    /* renamed from: w */
    private String f23529w = "#03A9F4";

    /* renamed from: x */
    private boolean f23530x = false;

    /* renamed from: a */
    public final void m28277a(View view, Map<String, Object> map) {
        ImageView imageView;
        ImageView imageView2;
        ImageView imageView3;
        ImageView imageView4;
        if (view == null || !(view instanceof MBridgeFramLayout)) {
            return;
        }
        MBridgeFramLayout mBridgeFramLayout = (MBridgeFramLayout) view;
        AnimatorSet animatorSet = new AnimatorSet();
        if (view.getContext() != null) {
            if (map != null && map.containsKey("is_dy_success")) {
                this.f23530x = ((Boolean) map.get("is_dy_success")).booleanValue();
            }
            if (this.f23530x) {
                imageView = (ImageView) view.findViewById(m28274b(this.f23507a));
                imageView2 = (ImageView) view.findViewById(m28274b(this.f23508b));
                imageView3 = (ImageView) view.findViewById(m28274b(this.f23509c));
                imageView4 = (ImageView) view.findViewById(m28274b(this.f23510d));
            } else {
                imageView = (ImageView) view.findViewById(m28273a(this.f23507a));
                imageView2 = (ImageView) view.findViewById(m28273a(this.f23508b));
                imageView3 = (ImageView) view.findViewById(m28273a(this.f23509c));
                imageView4 = (ImageView) view.findViewById(m28273a(this.f23510d));
            }
            ObjectAnimator m28219a = imageView != null ? new C8286b().m28219a(imageView) : null;
            ObjectAnimator m28223b = imageView2 != null ? new C8286b().m28223b(imageView2) : null;
            ObjectAnimator m28219a2 = imageView3 != null ? new C8286b().m28219a(imageView3) : null;
            ObjectAnimator m28223b2 = imageView4 != null ? new C8286b().m28223b(imageView4) : null;
            if (m28219a == null || m28219a2 == null || m28223b == null || m28223b2 == null) {
                return;
            }
            animatorSet.playTogether(m28219a, m28219a2, m28223b, m28223b2);
            mBridgeFramLayout.setAnimatorSet(animatorSet);
        }
    }

    /* renamed from: a */
    public final void m28276a(View view, C8271c c8271c, Map<String, Object> map) {
        TextView textView;
        TextView textView2;
        String str;
        String str2;
        float f2;
        RelativeLayout relativeLayout;
        Context context = view != null ? view.getContext() : null;
        if (context == null || c8271c == null) {
            return;
        }
        if (map != null && map.containsKey("is_dy_success")) {
            boolean booleanValue = ((Boolean) map.get("is_dy_success")).booleanValue();
            this.f23530x = booleanValue;
            if (booleanValue) {
                textView = (TextView) view.findViewById(m28274b(this.f23511e));
                textView2 = (TextView) view.findViewById(m28274b("mbridge_reward_click_tv"));
            } else {
                textView = (TextView) view.findViewById(m28273a(this.f23511e));
                textView2 = (TextView) view.findViewById(m28273a("mbridge_reward_click_tv"));
            }
        } else {
            textView = (TextView) view.findViewById(m28273a(this.f23511e));
            textView2 = (TextView) view.findViewById(m28273a("mbridge_reward_click_tv"));
        }
        if (textView != null) {
            textView.setBackgroundResource(C7745t.m26412a(context, "mbridge_reward_shape_progress", "drawable"));
            textView.setTextColor(Color.parseColor(this.f23522p));
            textView.setTextSize(11.0f);
        }
        if (textView2 != null) {
            textView2.setTextSize(20.0f);
            if (textView2 instanceof MBridgeTextView) {
                ((MBridgeTextView) textView2).setObjectAnimator(new C8286b().m28225c(textView2));
            }
            if (textView2 instanceof MBTextView) {
                ((MBTextView) textView2).setAnimator(new C8286b().m28225c(textView2));
            }
        }
        if (c8271c != null) {
            String str3 = this.f23523q;
            String str4 = this.f23525s;
            int m28143i = c8271c.m28143i();
            float f3 = 1.0f;
            if (m28143i == 302) {
                str = this.f23526t;
                str2 = this.f23529w;
                str3 = this.f23522p;
                str4 = this.f23527u;
                f2 = 10.0f;
            } else if (m28143i == 802) {
                str = this.f23522p;
                str3 = this.f23523q;
                str4 = this.f23524r;
                str2 = str;
                f3 = 0.5f;
                f2 = 25.0f;
            } else {
                str = this.f23528v;
                str2 = this.f23525s;
                f2 = 5.0f;
            }
            if (textView2 != null) {
                textView2.setTextColor(Color.parseColor(str3));
                C8289a.m28235a(textView2, f3, f2, str4, new String[]{str, str2}, GradientDrawable.Orientation.LEFT_RIGHT);
            }
            if (c8271c.m28140f() != null) {
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) c8271c.m28140f().getLayoutParams();
                layoutParams.setMargins(0, 0, 0, 0);
                c8271c.m28140f().setLayoutParams(layoutParams);
            }
            if (this.f23530x) {
                relativeLayout = (RelativeLayout) view.findViewById(m28274b(this.f23513g));
            } else {
                relativeLayout = (RelativeLayout) view.findViewById(m28273a(this.f23513g));
            }
            if (relativeLayout != null) {
                if (C8267a.f23358a == 0 && C8267a.f23359b == 0 && C8267a.f23360c == 0 && C8267a.f23361d == 0) {
                    return;
                }
                relativeLayout.setVisibility(4);
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 100.0f);
                alphaAnimation.setDuration(200L);
                relativeLayout.startAnimation(alphaAnimation);
                relativeLayout.setVisibility(0);
            }
        }
    }

    /* renamed from: a */
    public final void m28275a(View view, C8271c c8271c) {
        Context context;
        int m26267b;
        if (view == null || c8271c == null || (context = view.getContext()) == null) {
            return;
        }
        if (c8271c.m28139e() == 1) {
            view.setBackground(context.getResources().getDrawable(C7745t.m26412a(context, this.f23521o, "drawable")));
            TextView textView = (TextView) view.findViewById(m28273a(this.f23514h));
            if (textView != null) {
                textView.setTextColor(Color.parseColor(this.f23523q));
            }
            TextView textView2 = (TextView) view.findViewById(m28273a(this.f23515i));
            if (textView2 != null) {
                textView2.setTextColor(Color.parseColor(this.f23523q));
            }
            m26267b = C7717af.m26267b(context, 2.0f);
        } else {
            m26267b = C7717af.m26267b(context, 10.0f);
            view.getBackground().setAlpha(100);
        }
        int m26267b2 = C7717af.m26267b(context, 8.0f);
        View findViewById = view.findViewById(m28273a(this.f23516j));
        if (findViewById != null) {
            if (c8271c.m28140f() != null && (c8271c.m28140f() instanceof MBridgeClickCTAView)) {
                ((MBridgeClickCTAView) c8271c.m28140f()).setObjectAnimator(new C8286b().m28225c(findViewById));
            }
            if (findViewById instanceof TextView) {
                TextView textView3 = (TextView) findViewById;
                textView3.setTextColor(Color.parseColor(this.f23522p));
                textView3.setTextSize(15.0f);
                String str = this.f23525s;
                C8289a.m28235a(textView3, 1.0f, 5.0f, str, new String[]{this.f23528v, str}, GradientDrawable.Orientation.LEFT_RIGHT);
            }
        }
        if (view.getLayoutParams() == null) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.setMargins(m26267b, m26267b, m26267b, m26267b2);
            layoutParams.height = C7717af.m26267b(context, 60.0f);
            view.setLayoutParams(layoutParams);
        }
    }

    /* renamed from: b */
    public final void m28278b(View view, C8271c c8271c, Map<String, Object> map) {
        LinearLayout linearLayout;
        View findViewById;
        if (view == null || c8271c == null) {
            return;
        }
        if (view.getContext() != null) {
            if (map != null && map.containsKey("is_dy_success")) {
                this.f23530x = ((Boolean) map.get("is_dy_success")).booleanValue();
            }
            if (this.f23530x) {
                linearLayout = (LinearLayout) view.findViewById(m28274b(this.f23517k));
                findViewById = view.findViewById(m28274b(this.f23519m));
            } else {
                linearLayout = (LinearLayout) view.findViewById(m28273a(this.f23517k));
                findViewById = view.findViewById(m28273a(this.f23519m));
            }
            View view2 = findViewById;
            if (linearLayout != null && (linearLayout instanceof MBridgeLevelLayoutView)) {
                if (c8271c.m28139e() == 1) {
                    linearLayout.setOrientation(1);
                } else {
                    linearLayout.setOrientation(0);
                }
            }
            if (linearLayout != null && (linearLayout instanceof MBStarLevelLayoutView)) {
                linearLayout.setOrientation(0);
            }
            RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(m28273a(this.f23520n));
            if (relativeLayout != null) {
                if (c8271c.m28139e() == 1) {
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                    layoutParams.setMargins(layoutParams.leftMargin + C8267a.f23358a, layoutParams.topMargin + C8267a.f23360c, layoutParams.rightMargin + C8267a.f23359b, layoutParams.bottomMargin + C8267a.f23361d);
                    relativeLayout.setLayoutParams(layoutParams);
                } else {
                    RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
                    layoutParams2.setMargins(layoutParams2.leftMargin + C8267a.f23358a, layoutParams2.topMargin + C8267a.f23360c, layoutParams2.rightMargin + C8267a.f23359b, layoutParams2.bottomMargin + C8267a.f23361d);
                    relativeLayout.setLayoutParams(layoutParams2);
                }
            }
            if (view2 != null) {
                if (view2 instanceof TextView) {
                    TextView textView = (TextView) view2;
                    textView.setTextColor(Color.parseColor(this.f23522p));
                    textView.setTextSize(25.0f);
                    String str = this.f23525s;
                    C8289a.m28235a(view2, 1.0f, 5.0f, str, new String[]{this.f23528v, str}, GradientDrawable.Orientation.LEFT_RIGHT);
                }
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(new C8286b().m28225c(view2));
                if (view instanceof MBFrameLayout) {
                    ((MBFrameLayout) view).setAnimator(animatorSet);
                }
                if (view instanceof MBridgeFramLayout) {
                    ((MBridgeFramLayout) view).setAnimatorSet(animatorSet);
                }
                if (view instanceof MBridgeRelativeLayout) {
                    ((MBridgeRelativeLayout) view).setAnimatorSet(animatorSet);
                }
            }
        }
        new C8286b().m28226c(view, 500L);
    }

    /* renamed from: a */
    private int m28273a(String str) {
        return C7745t.m26412a(C7535b.m25216d().m25238g(), str, "id");
    }

    /* renamed from: b */
    private int m28274b(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        return str.hashCode();
    }
}
