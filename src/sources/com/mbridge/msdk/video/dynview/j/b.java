package com.mbridge.msdk.video.dynview.j;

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
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.foundation.tools.t;
import com.mbridge.msdk.video.dynview.widget.MBridgeLevelLayoutView;
import com.mbridge.msdk.video.dynview.widget.MBridgeRelativeLayout;
import com.mbridge.msdk.video.module.MBridgeClickCTAView;
import java.util.Map;

/* compiled from: UIEnergizeWrapper.java */
/* loaded from: classes4.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private String f16185a = "mbridge_top_play_bg";

    /* renamed from: b, reason: collision with root package name */
    private String f16186b = "mbridge_top_finger_bg";

    /* renamed from: c, reason: collision with root package name */
    private String f16187c = "mbridge_bottom_play_bg";

    /* renamed from: d, reason: collision with root package name */
    private String f16188d = "mbridge_bottom_finger_bg";

    /* renamed from: e, reason: collision with root package name */
    private String f16189e = "mbridge_tv_count";

    /* renamed from: f, reason: collision with root package name */
    private String f16190f = "mbridge_sound_switch";

    /* renamed from: g, reason: collision with root package name */
    private String f16191g = "mbridge_top_control";

    /* renamed from: h, reason: collision with root package name */
    private String f16192h = "mbridge_tv_title";

    /* renamed from: i, reason: collision with root package name */
    private String f16193i = "mbridge_tv_desc";

    /* renamed from: j, reason: collision with root package name */
    private String f16194j = "mbridge_tv_install";

    /* renamed from: k, reason: collision with root package name */
    private String f16195k = "mbridge_sv_starlevel";

    /* renamed from: l, reason: collision with root package name */
    private String f16196l = "mbridge_sv_heat_count_level";

    /* renamed from: m, reason: collision with root package name */
    private String f16197m = "mbridge_tv_cta";

    /* renamed from: n, reason: collision with root package name */
    private String f16198n = "mbridge_native_ec_controller";

    /* renamed from: o, reason: collision with root package name */
    private String f16199o = "mbridge_reward_shape_choice_rl";

    /* renamed from: p, reason: collision with root package name */
    private String f16200p = "#FFFFFF";

    /* renamed from: q, reason: collision with root package name */
    private String f16201q = "#FF000000";

    /* renamed from: r, reason: collision with root package name */
    private String f16202r = "#40000000";

    /* renamed from: s, reason: collision with root package name */
    private String f16203s = "#CAEF79";
    private String t = "#2196F3";
    private String u = "#402196F3";
    private String v = "#8FC31F";
    private String w = "#03A9F4";
    private boolean x = false;

    public final void a(View view, Map<String, Object> map) {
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
                this.x = ((Boolean) map.get("is_dy_success")).booleanValue();
            }
            if (this.x) {
                imageView = (ImageView) view.findViewById(b(this.f16185a));
                imageView2 = (ImageView) view.findViewById(b(this.f16186b));
                imageView3 = (ImageView) view.findViewById(b(this.f16187c));
                imageView4 = (ImageView) view.findViewById(b(this.f16188d));
            } else {
                imageView = (ImageView) view.findViewById(a(this.f16185a));
                imageView2 = (ImageView) view.findViewById(a(this.f16186b));
                imageView3 = (ImageView) view.findViewById(a(this.f16187c));
                imageView4 = (ImageView) view.findViewById(a(this.f16188d));
            }
            ObjectAnimator a2 = imageView != null ? new com.mbridge.msdk.video.dynview.h.b().a(imageView) : null;
            ObjectAnimator b2 = imageView2 != null ? new com.mbridge.msdk.video.dynview.h.b().b(imageView2) : null;
            ObjectAnimator a3 = imageView3 != null ? new com.mbridge.msdk.video.dynview.h.b().a(imageView3) : null;
            ObjectAnimator b3 = imageView4 != null ? new com.mbridge.msdk.video.dynview.h.b().b(imageView4) : null;
            if (a2 == null || a3 == null || b2 == null || b3 == null) {
                return;
            }
            animatorSet.playTogether(a2, a3, b2, b3);
            mBridgeFramLayout.setAnimatorSet(animatorSet);
        }
    }

    public final void a(View view, com.mbridge.msdk.video.dynview.c cVar, Map<String, Object> map) {
        TextView textView;
        TextView textView2;
        String str;
        String str2;
        float f2;
        RelativeLayout relativeLayout;
        Context context = view != null ? view.getContext() : null;
        if (context == null || cVar == null) {
            return;
        }
        if (map != null && map.containsKey("is_dy_success")) {
            boolean booleanValue = ((Boolean) map.get("is_dy_success")).booleanValue();
            this.x = booleanValue;
            if (booleanValue) {
                textView = (TextView) view.findViewById(b(this.f16189e));
                textView2 = (TextView) view.findViewById(b("mbridge_reward_click_tv"));
            } else {
                textView = (TextView) view.findViewById(a(this.f16189e));
                textView2 = (TextView) view.findViewById(a("mbridge_reward_click_tv"));
            }
        } else {
            textView = (TextView) view.findViewById(a(this.f16189e));
            textView2 = (TextView) view.findViewById(a("mbridge_reward_click_tv"));
        }
        if (textView != null) {
            textView.setBackgroundResource(t.a(context, "mbridge_reward_shape_progress", "drawable"));
            textView.setTextColor(Color.parseColor(this.f16200p));
            textView.setTextSize(11.0f);
        }
        if (textView2 != null) {
            textView2.setTextSize(20.0f);
            if (textView2 instanceof MBridgeTextView) {
                ((MBridgeTextView) textView2).setObjectAnimator(new com.mbridge.msdk.video.dynview.h.b().c(textView2));
            }
            if (textView2 instanceof MBTextView) {
                ((MBTextView) textView2).setAnimator(new com.mbridge.msdk.video.dynview.h.b().c(textView2));
            }
        }
        if (cVar != null) {
            String str3 = this.f16201q;
            String str4 = this.f16203s;
            int i2 = cVar.i();
            float f3 = 1.0f;
            if (i2 == 302) {
                str = this.t;
                str2 = this.w;
                str3 = this.f16200p;
                str4 = this.u;
                f2 = 10.0f;
            } else if (i2 == 802) {
                str = this.f16200p;
                str3 = this.f16201q;
                str4 = this.f16202r;
                str2 = str;
                f3 = 0.5f;
                f2 = 25.0f;
            } else {
                str = this.v;
                str2 = this.f16203s;
                f2 = 5.0f;
            }
            if (textView2 != null) {
                textView2.setTextColor(Color.parseColor(str3));
                com.mbridge.msdk.video.dynview.i.b.a.a(textView2, f3, f2, str4, new String[]{str, str2}, GradientDrawable.Orientation.LEFT_RIGHT);
            }
            if (cVar.f() != null) {
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) cVar.f().getLayoutParams();
                layoutParams.setMargins(0, 0, 0, 0);
                cVar.f().setLayoutParams(layoutParams);
            }
            if (this.x) {
                relativeLayout = (RelativeLayout) view.findViewById(b(this.f16191g));
            } else {
                relativeLayout = (RelativeLayout) view.findViewById(a(this.f16191g));
            }
            if (relativeLayout != null) {
                if (com.mbridge.msdk.video.dynview.a.a.f16036a == 0 && com.mbridge.msdk.video.dynview.a.a.f16037b == 0 && com.mbridge.msdk.video.dynview.a.a.f16038c == 0 && com.mbridge.msdk.video.dynview.a.a.f16039d == 0) {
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

    public final void a(View view, com.mbridge.msdk.video.dynview.c cVar) {
        Context context;
        int b2;
        if (view == null || cVar == null || (context = view.getContext()) == null) {
            return;
        }
        if (cVar.e() == 1) {
            view.setBackground(context.getResources().getDrawable(t.a(context, this.f16199o, "drawable")));
            TextView textView = (TextView) view.findViewById(a(this.f16192h));
            if (textView != null) {
                textView.setTextColor(Color.parseColor(this.f16201q));
            }
            TextView textView2 = (TextView) view.findViewById(a(this.f16193i));
            if (textView2 != null) {
                textView2.setTextColor(Color.parseColor(this.f16201q));
            }
            b2 = af.b(context, 2.0f);
        } else {
            b2 = af.b(context, 10.0f);
            view.getBackground().setAlpha(100);
        }
        int b3 = af.b(context, 8.0f);
        View findViewById = view.findViewById(a(this.f16194j));
        if (findViewById != null) {
            if (cVar.f() != null && (cVar.f() instanceof MBridgeClickCTAView)) {
                ((MBridgeClickCTAView) cVar.f()).setObjectAnimator(new com.mbridge.msdk.video.dynview.h.b().c(findViewById));
            }
            if (findViewById instanceof TextView) {
                TextView textView3 = (TextView) findViewById;
                textView3.setTextColor(Color.parseColor(this.f16200p));
                textView3.setTextSize(15.0f);
                String str = this.f16203s;
                com.mbridge.msdk.video.dynview.i.b.a.a(textView3, 1.0f, 5.0f, str, new String[]{this.v, str}, GradientDrawable.Orientation.LEFT_RIGHT);
            }
        }
        if (view.getLayoutParams() == null) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.setMargins(b2, b2, b2, b3);
            layoutParams.height = af.b(context, 60.0f);
            view.setLayoutParams(layoutParams);
        }
    }

    public final void b(View view, com.mbridge.msdk.video.dynview.c cVar, Map<String, Object> map) {
        LinearLayout linearLayout;
        View findViewById;
        if (view == null || cVar == null) {
            return;
        }
        if (view.getContext() != null) {
            if (map != null && map.containsKey("is_dy_success")) {
                this.x = ((Boolean) map.get("is_dy_success")).booleanValue();
            }
            if (this.x) {
                linearLayout = (LinearLayout) view.findViewById(b(this.f16195k));
                findViewById = view.findViewById(b(this.f16197m));
            } else {
                linearLayout = (LinearLayout) view.findViewById(a(this.f16195k));
                findViewById = view.findViewById(a(this.f16197m));
            }
            View view2 = findViewById;
            if (linearLayout != null && (linearLayout instanceof MBridgeLevelLayoutView)) {
                if (cVar.e() == 1) {
                    linearLayout.setOrientation(1);
                } else {
                    linearLayout.setOrientation(0);
                }
            }
            if (linearLayout != null && (linearLayout instanceof MBStarLevelLayoutView)) {
                linearLayout.setOrientation(0);
            }
            RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(a(this.f16198n));
            if (relativeLayout != null) {
                if (cVar.e() == 1) {
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                    layoutParams.setMargins(layoutParams.leftMargin + com.mbridge.msdk.video.dynview.a.a.f16036a, layoutParams.topMargin + com.mbridge.msdk.video.dynview.a.a.f16038c, layoutParams.rightMargin + com.mbridge.msdk.video.dynview.a.a.f16037b, layoutParams.bottomMargin + com.mbridge.msdk.video.dynview.a.a.f16039d);
                    relativeLayout.setLayoutParams(layoutParams);
                } else {
                    RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
                    layoutParams2.setMargins(layoutParams2.leftMargin + com.mbridge.msdk.video.dynview.a.a.f16036a, layoutParams2.topMargin + com.mbridge.msdk.video.dynview.a.a.f16038c, layoutParams2.rightMargin + com.mbridge.msdk.video.dynview.a.a.f16037b, layoutParams2.bottomMargin + com.mbridge.msdk.video.dynview.a.a.f16039d);
                    relativeLayout.setLayoutParams(layoutParams2);
                }
            }
            if (view2 != null) {
                if (view2 instanceof TextView) {
                    TextView textView = (TextView) view2;
                    textView.setTextColor(Color.parseColor(this.f16200p));
                    textView.setTextSize(25.0f);
                    String str = this.f16203s;
                    com.mbridge.msdk.video.dynview.i.b.a.a(view2, 1.0f, 5.0f, str, new String[]{this.v, str}, GradientDrawable.Orientation.LEFT_RIGHT);
                }
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(new com.mbridge.msdk.video.dynview.h.b().c(view2));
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
        new com.mbridge.msdk.video.dynview.h.b().c(view, 500L);
    }

    private int a(String str) {
        return t.a(com.mbridge.msdk.foundation.controller.b.d().g(), str, "id");
    }

    private int b(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        return str.hashCode();
    }
}
