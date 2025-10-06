package com.bytedance.sdk.component.adexpress.layout;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.p165c.C2170e;
import com.bytedance.sdk.component.utils.C2535s;

/* loaded from: classes2.dex */
public class TTDynamicClickSlideUp2 extends LinearLayout {

    /* renamed from: a */
    ImageView f7601a;

    /* renamed from: b */
    ImageView f7602b;

    /* renamed from: c */
    ImageView f7603c;

    /* renamed from: d */
    TextView f7604d;

    /* renamed from: e */
    private Context f7605e;

    public TTDynamicClickSlideUp2(Context context) {
        super(context);
        this.f7605e = context;
        m12138a();
    }

    public ImageView getIv1() {
        return this.f7601a;
    }

    public ImageView getIv2() {
        return this.f7602b;
    }

    public ImageView getIv3() {
        return this.f7603c;
    }

    public TextView getTvButText() {
        return this.f7604d;
    }

    /* renamed from: a */
    private void m12138a() {
        setGravity(81);
        setOrientation(1);
        setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        LinearLayout linearLayout = new LinearLayout(this.f7605e);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, (int) C2170e.m11558a(this.f7605e, 100.0f)));
        linearLayout.setGravity(17);
        linearLayout.setOrientation(1);
        addView(linearLayout);
        FrameLayout frameLayout = new FrameLayout(this.f7605e);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        this.f7601a = new ImageView(this.f7605e);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) C2170e.m11558a(this.f7605e, 19.0f), (int) C2170e.m11558a(this.f7605e, 15.0f));
        this.f7601a.setLayoutParams(layoutParams);
        layoutParams.gravity = 1;
        this.f7601a.setScaleType(ImageView.ScaleType.FIT_XY);
        this.f7601a.setImageDrawable(C2535s.m13528c(this.f7605e, "tt_white_slide_up"));
        frameLayout.addView(this.f7601a);
        this.f7602b = new ImageView(this.f7605e);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) C2170e.m11558a(this.f7605e, 19.0f), (int) C2170e.m11558a(this.f7605e, 15.0f));
        this.f7602b.setLayoutParams(layoutParams2);
        layoutParams2.gravity = 1;
        layoutParams2.topMargin = (int) C2170e.m11558a(this.f7605e, 7.0f);
        this.f7602b.setScaleType(ImageView.ScaleType.FIT_XY);
        this.f7602b.setImageDrawable(C2535s.m13528c(this.f7605e, "tt_white_slide_up"));
        frameLayout.addView(this.f7602b);
        this.f7603c = new ImageView(this.f7605e);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams((int) C2170e.m11558a(this.f7605e, 19.0f), (int) C2170e.m11558a(this.f7605e, 15.0f));
        this.f7603c.setLayoutParams(layoutParams3);
        layoutParams3.gravity = 1;
        layoutParams3.topMargin = (int) C2170e.m11558a(this.f7605e, 14.0f);
        this.f7603c.setScaleType(ImageView.ScaleType.FIT_XY);
        this.f7603c.setImageDrawable(C2535s.m13528c(this.f7605e, "tt_white_slide_up"));
        frameLayout.addView(this.f7603c);
        linearLayout.addView(frameLayout);
        View view = new View(this.f7605e);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, 0);
        layoutParams4.weight = 1.0f;
        view.setLayoutParams(layoutParams4);
        linearLayout.addView(view);
        this.f7604d = new TextView(this.f7605e);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
        marginLayoutParams.bottomMargin = (int) C2170e.m11558a(this.f7605e, 5.0f);
        this.f7604d.setLayoutParams(marginLayoutParams);
        this.f7604d.setGravity(1);
        this.f7604d.setTextColor(-1);
        this.f7604d.setTextSize(14.0f);
        linearLayout.addView(this.f7604d);
    }
}
