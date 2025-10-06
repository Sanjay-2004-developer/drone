package com.bytedance.sdk.component.adexpress.layout;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.dynamic.C2178a;
import com.bytedance.sdk.component.adexpress.p165c.C2170e;
import com.bytedance.sdk.component.adexpress.widget.BrushMaskView;
import com.bytedance.sdk.component.utils.C2535s;

/* loaded from: classes2.dex */
public class TTDynamicSplashLayoutBrushMaskView extends RelativeLayout {

    /* renamed from: a */
    private Context f7614a;

    /* renamed from: b */
    private BrushMaskView f7615b;

    /* renamed from: c */
    private RelativeLayout f7616c;

    /* renamed from: d */
    private ImageView f7617d;

    /* renamed from: e */
    private TextView f7618e;

    /* renamed from: f */
    private FrameLayout f7619f;

    /* renamed from: g */
    private ImageView f7620g;

    public TTDynamicSplashLayoutBrushMaskView(Context context) {
        super(context);
        this.f7614a = context;
        m12141a();
    }

    public BrushMaskView getBrushMaskView() {
        return this.f7615b;
    }

    public RelativeLayout getBrushHandRelativeLayout() {
        return this.f7616c;
    }

    public ImageView getFirstStepImage() {
        return this.f7617d;
    }

    public TextView getBrushView() {
        return this.f7618e;
    }

    public ImageView getImageHand() {
        return this.f7620g;
    }

    public FrameLayout getSplashBrushFl() {
        return this.f7619f;
    }

    /* renamed from: a */
    private void m12141a() {
        setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
        FrameLayout frameLayout = new FrameLayout(this.f7614a);
        this.f7619f = frameLayout;
        frameLayout.setId(C2178a.f7112l);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) C2170e.m11558a(this.f7614a, 300.0f), (int) C2170e.m11558a(this.f7614a, 60.0f));
        layoutParams.addRule(14);
        this.f7619f.setLayoutParams(layoutParams);
        this.f7619f.setBackgroundResource(C2535s.m13529d(this.f7614a, "tt_interact_round_rect"));
        addView(this.f7619f);
        BrushMaskView brushMaskView = new BrushMaskView(this.f7614a);
        this.f7615b = brushMaskView;
        brushMaskView.setId(C2178a.f7113m);
        this.f7615b.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.f7619f.addView(this.f7615b);
        this.f7617d = new ImageView(this.f7614a);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) C2170e.m11558a(this.f7614a, 150.0f), (int) C2170e.m11558a(this.f7614a, 30.0f));
        layoutParams2.leftMargin = (int) C2170e.m11558a(this.f7614a, 40.0f);
        layoutParams2.topMargin = (int) C2170e.m11558a(this.f7614a, 30.0f);
        this.f7617d.setLayoutParams(layoutParams2);
        this.f7617d.setBackgroundResource(C2535s.m13529d(this.f7614a, "tt_interact_round_rect"));
        this.f7619f.addView(this.f7617d);
        RelativeLayout relativeLayout = new RelativeLayout(this.f7614a);
        relativeLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.f7619f.addView(relativeLayout);
        LinearLayout linearLayout = new LinearLayout(this.f7614a);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        linearLayout.setGravity(17);
        linearLayout.setOrientation(1);
        relativeLayout.addView(linearLayout);
        TextView textView = new TextView(this.f7614a);
        textView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        textView.setText(C2535s.m13526b(this.f7614a, "tt_splash_brush_mask_title"));
        textView.setTextColor(-1);
        textView.setTextSize(20.0f);
        linearLayout.addView(textView);
        this.f7618e = new TextView(this.f7614a);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.topMargin = (int) C2170e.m11558a(this.f7614a, 5.0f);
        layoutParams3.leftMargin = (int) C2170e.m11558a(this.f7614a, 20.0f);
        layoutParams3.rightMargin = (int) C2170e.m11558a(this.f7614a, 20.0f);
        this.f7618e.setLayoutParams(layoutParams3);
        this.f7618e.setText(C2535s.m13526b(this.f7614a, "tt_splash_brush_mask_hint"));
        this.f7618e.setTextColor(-1);
        this.f7618e.setTextSize(14.0f);
        linearLayout.addView(this.f7618e);
        this.f7616c = new RelativeLayout(this.f7614a);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams4.leftMargin = (int) C2170e.m11558a(this.f7614a, 40.0f);
        layoutParams4.rightMargin = (int) C2170e.m11558a(this.f7614a, 30.0f);
        this.f7616c.setLayoutParams(layoutParams4);
        ImageView imageView = new ImageView(this.f7614a);
        this.f7620g = imageView;
        imageView.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
        this.f7620g.setImageDrawable(C2535s.m13528c(this.f7614a, "tt_splash_hand3"));
        this.f7616c.addView(this.f7620g);
        addView(this.f7616c);
    }
}
