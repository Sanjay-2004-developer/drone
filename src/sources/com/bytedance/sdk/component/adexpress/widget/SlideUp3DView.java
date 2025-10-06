package com.bytedance.sdk.component.adexpress.widget;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.AnimationDrawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.C2172d;
import com.bytedance.sdk.component.adexpress.p165c.C2170e;
import com.bytedance.sdk.component.utils.C2535s;

/* loaded from: classes2.dex */
public class SlideUp3DView extends FrameLayout {

    /* renamed from: a */
    private Context f7831a;

    /* renamed from: b */
    private ImageView f7832b;

    /* renamed from: c */
    private TextView f7833c;

    /* renamed from: d */
    private TextView f7834d;

    /* renamed from: e */
    private AnimationDrawable f7835e;

    public SlideUp3DView(Context context) {
        super(context);
        this.f7831a = context;
        m12256a();
    }

    /* renamed from: a */
    public void m12256a() {
        this.f7832b = new ImageView(this.f7831a);
        this.f7834d = new TextView(this.f7831a);
        this.f7833c = new TextView(this.f7831a);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) C2170e.m11558a(this.f7831a, 200.0f), (int) C2170e.m11558a(this.f7831a, 200.0f));
        layoutParams.gravity = 49;
        layoutParams.bottomMargin = (int) C2170e.m11558a(this.f7831a, 70.0f);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 81;
        layoutParams2.bottomMargin = (int) C2170e.m11558a(this.f7831a, 25.0f);
        this.f7834d.setText(C2535s.m13526b(this.f7831a, "tt_slide_up_3d"));
        this.f7834d.setTextColor(-1);
        this.f7834d.setTextSize(24.0f);
        this.f7834d.setShadowLayer(4.0f, 3.0f, 3.0f, Color.parseColor("#59000000"));
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 81;
        this.f7833c.setShadowLayer(4.0f, 3.0f, 3.0f, Color.parseColor("#59000000"));
        this.f7833c.setTextColor(-1);
        this.f7833c.setTextSize(14.0f);
        addView(this.f7832b, layoutParams);
        if (!C2172d.m11569b()) {
            addView(this.f7834d, layoutParams2);
        }
        addView(this.f7833c, layoutParams3);
    }

    public void setGuideText(String str) {
        this.f7833c.setText(str);
    }

    /* renamed from: d */
    private void m12255d() {
        this.f7835e = new AnimationDrawable();
        m12254a(100, "tt_slide_up_1");
        m12254a(100, "tt_slide_up_2");
        m12254a(100, "tt_slide_up_3");
        m12254a(100, "tt_slide_up_4");
        m12254a(100, "tt_slide_up_5");
        m12254a(100, "tt_slide_up_6");
        m12254a(100, "tt_slide_up_7");
        m12254a(100, "tt_slide_up_8");
        m12254a(100, "tt_slide_up_9");
        m12254a(100, "tt_slide_up_10");
        m12254a(120, "tt_slide_up_11");
        m12254a(120, "tt_slide_up_12");
        m12254a(120, "tt_slide_up_13");
        m12254a(120, "tt_slide_up_14");
        m12254a(120, "tt_slide_up_15");
        this.f7835e.setOneShot(false);
    }

    /* renamed from: a */
    private void m12254a(int i2, String str) {
        this.f7835e.addFrame(C2535s.m13528c(this.f7831a, str), i2);
    }

    /* renamed from: b */
    public void m12257b() {
        if (this.f7835e == null) {
            m12255d();
        }
        this.f7832b.setImageDrawable(this.f7835e);
        this.f7835e.start();
    }

    /* renamed from: c */
    public void m12258c() {
        AnimationDrawable animationDrawable = this.f7835e;
        if (animationDrawable != null) {
            animationDrawable.stop();
            this.f7835e = null;
        }
    }
}
