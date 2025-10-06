package com.bytedance.sdk.component.adexpress.widget;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.widget.TextSwitcher;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import com.bytedance.sdk.component.adexpress.dynamic.p170c.C2218j;
import com.bytedance.sdk.component.utils.C2535s;
import com.bytedance.sdk.component.utils.HandlerC2540x;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class AnimationText extends TextSwitcher implements ViewSwitcher.ViewFactory, HandlerC2540x.a {

    /* renamed from: a */
    Animation.AnimationListener f7640a;

    /* renamed from: b */
    private List<String> f7641b;

    /* renamed from: c */
    private int f7642c;

    /* renamed from: d */
    private final int f7643d;

    /* renamed from: e */
    private Context f7644e;

    /* renamed from: f */
    private TextView f7645f;

    /* renamed from: g */
    private int f7646g;

    /* renamed from: h */
    private int f7647h;

    /* renamed from: i */
    private float f7648i;

    /* renamed from: j */
    private int f7649j;

    /* renamed from: k */
    private int f7650k;

    /* renamed from: l */
    private int f7651l;

    /* renamed from: m */
    private int f7652m;

    /* renamed from: n */
    private Handler f7653n;

    public AnimationText(Context context, int i2, float f2, int i3, int i4) {
        super(context);
        this.f7641b = new ArrayList();
        this.f7642c = 0;
        this.f7643d = 1;
        this.f7653n = new HandlerC2540x(Looper.getMainLooper(), this);
        this.f7640a = new Animation.AnimationListener() { // from class: com.bytedance.sdk.component.adexpress.widget.AnimationText.1
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                if (AnimationText.this.f7645f != null) {
                    AnimationText.this.f7645f.setText("");
                }
            }
        };
        this.f7647h = i2;
        this.f7648i = f2;
        this.f7649j = i3;
        this.f7652m = i4;
        m12149c();
    }

    /* renamed from: c */
    private void m12149c() {
        setFactory(this);
    }

    public void setAnimationType(int i2) {
        this.f7651l = i2;
    }

    public void setAnimationDuration(int i2) {
        this.f7646g = i2;
    }

    /* renamed from: a */
    public void m12150a() {
        int i2 = this.f7651l;
        if (i2 == 1) {
            setInAnimation(getContext(), C2535s.m13535j(this.f7644e, "tt_text_animation_y_in"));
            setOutAnimation(getContext(), C2535s.m13535j(this.f7644e, "tt_text_animation_y_out"));
        } else if (i2 == 0) {
            setInAnimation(getContext(), C2535s.m13535j(this.f7644e, "tt_text_animation_x_in"));
            setOutAnimation(getContext(), C2535s.m13535j(this.f7644e, "tt_text_animation_x_in"));
            getInAnimation().setInterpolator(new LinearInterpolator());
            getOutAnimation().setInterpolator(new LinearInterpolator());
            getInAnimation().setAnimationListener(this.f7640a);
            getOutAnimation().setAnimationListener(this.f7640a);
        }
        this.f7653n.sendEmptyMessage(1);
    }

    public void setAnimationText(List<String> list) {
        this.f7641b = list;
    }

    /* renamed from: b */
    public void m12151b() {
        List<String> list = this.f7641b;
        if (list == null || list.size() <= 0) {
            return;
        }
        int i2 = this.f7642c;
        this.f7642c = i2 + 1;
        this.f7650k = i2;
        setText(this.f7641b.get(i2));
        if (this.f7642c > this.f7641b.size() - 1) {
            this.f7642c = 0;
        }
    }

    public void setTextColor(int i2) {
        this.f7647h = i2;
    }

    public void setTextSize(float f2) {
        this.f7648i = f2;
    }

    public void setMaxLines(int i2) {
        this.f7649j = i2;
    }

    @Override // android.widget.ViewSwitcher.ViewFactory
    public View makeView() {
        TextView textView = new TextView(getContext());
        this.f7645f = textView;
        textView.setTextColor(this.f7647h);
        this.f7645f.setTextSize(this.f7648i);
        this.f7645f.setMaxLines(this.f7649j);
        this.f7645f.setTextAlignment(this.f7652m);
        return this.f7645f;
    }

    @Override // com.bytedance.sdk.component.utils.HandlerC2540x.a
    /* renamed from: a */
    public void mo10470a(Message message) {
        if (message.what != 1) {
            return;
        }
        m12151b();
        this.f7653n.sendEmptyMessageDelayed(1, this.f7646g);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i2, int i3) {
        try {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(C2218j.m12045b(this.f7641b.get(this.f7650k), this.f7648i, false)[0], 1073741824), i2);
        } catch (Exception unused) {
            super.onMeasure(i2, i3);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f7653n.removeMessages(1);
    }
}
