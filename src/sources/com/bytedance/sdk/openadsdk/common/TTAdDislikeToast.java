package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.utils.C2535s;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.utils.C3165ad;

/* loaded from: classes2.dex */
public class TTAdDislikeToast extends PAGFrameLayout {

    /* renamed from: c */
    private static String f9836c;

    /* renamed from: d */
    private static String f9837d;

    /* renamed from: e */
    private static String f9838e;

    /* renamed from: a */
    private final Handler f9839a;

    /* renamed from: b */
    private TextView f9840b;

    public TTAdDislikeToast(Context context) {
        this(context, null);
    }

    public TTAdDislikeToast(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TTAdDislikeToast(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f9839a = new Handler(Looper.getMainLooper());
        setVisibility(8);
        setClickable(false);
        setFocusable(false);
        m14494a(context);
    }

    public static String getDislikeTip() {
        if (f9836c == null) {
            f9836c = C2535s.m13523a(C2985o.m16723a(), "tt_feedback_submit_text");
        }
        return f9836c;
    }

    public static String getSkipText() {
        if (f9837d == null) {
            f9837d = C2535s.m13523a(C2985o.m16723a(), "tt_txt_skip");
        }
        return f9837d;
    }

    public static String getDislikeSendTip() {
        if (f9838e == null) {
            Context m16723a = C2985o.m16723a();
            f9838e = C2535s.m13523a(m16723a, "tt_feedback_thank_text") + "\n" + C2535s.m13523a(m16723a, "tt_feedback_experience_text");
        }
        return f9838e;
    }

    /* renamed from: a */
    public static void m14493a() {
        Context m16723a = C2985o.m16723a();
        f9837d = C2535s.m13523a(m16723a, "tt_txt_skip");
        f9836c = C2535s.m13523a(m16723a, "tt_feedback_submit_text");
        f9838e = C2535s.m13523a(m16723a, "tt_feedback_thank_text") + "\n" + C2535s.m13523a(m16723a, "tt_feedback_experience_text");
    }

    /* renamed from: a */
    private void m14494a(Context context) {
        TextView textView = new TextView(context);
        this.f9840b = textView;
        textView.setClickable(false);
        this.f9840b.setFocusable(false);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        int m18372b = C3165ad.m18372b(C2985o.m16723a(), 20.0f);
        int m18372b2 = C3165ad.m18372b(C2985o.m16723a(), 12.0f);
        this.f9840b.setPadding(m18372b, m18372b2, m18372b, m18372b2);
        this.f9840b.setLayoutParams(layoutParams);
        this.f9840b.setTextColor(-1);
        this.f9840b.setTextSize(16.0f);
        this.f9840b.setGravity(17);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(Color.parseColor("#CC000000"));
        gradientDrawable.setCornerRadius(C3165ad.m18372b(C2985o.m16723a(), 6.0f));
        this.f9840b.setBackgroundDrawable(gradientDrawable);
        addView(this.f9840b);
    }

    /* renamed from: a */
    public void m14495a(final String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f9839a.removeCallbacksAndMessages(null);
        this.f9839a.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.TTAdDislikeToast.1
            @Override // java.lang.Runnable
            public void run() {
                if (TTAdDislikeToast.this.f9840b != null) {
                    TTAdDislikeToast.this.f9840b.setText(String.valueOf(str));
                }
                TTAdDislikeToast.this.setVisibility(0);
            }
        });
        this.f9839a.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.TTAdDislikeToast.2
            @Override // java.lang.Runnable
            public void run() {
                TTAdDislikeToast.this.setVisibility(8);
            }
        }, 2000L);
    }

    /* renamed from: b */
    public void m14496b() {
        setVisibility(8);
        this.f9839a.removeCallbacksAndMessages(null);
    }

    /* renamed from: c */
    public void m14497c() {
        setVisibility(8);
        this.f9839a.removeCallbacksAndMessages(null);
    }
}
