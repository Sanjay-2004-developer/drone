package com.bytedance.sdk.component.adexpress.layout;

import android.content.Context;
import android.graphics.Color;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.dynamic.C2178a;
import com.bytedance.sdk.component.adexpress.p165c.C2170e;
import com.bytedance.sdk.component.adexpress.widget.FlowLightView;
import com.bytedance.sdk.component.utils.C2535s;

/* loaded from: classes2.dex */
public class TTDynamicSplashInteractUnlock extends RelativeLayout {

    /* renamed from: a */
    private Context f7608a;

    /* renamed from: b */
    private RelativeLayout f7609b;

    /* renamed from: c */
    private TextView f7610c;

    /* renamed from: d */
    private ImageView f7611d;

    /* renamed from: e */
    private FlowLightView f7612e;

    /* renamed from: f */
    private ImageView f7613f;

    public TTDynamicSplashInteractUnlock(Context context) {
        super(context);
        this.f7608a = context;
        m12140a();
    }

    public RelativeLayout getUnlockBtn() {
        return this.f7609b;
    }

    public TextView getUnlockText() {
        return this.f7610c;
    }

    public ImageView getUnlockGo() {
        return this.f7611d;
    }

    public FlowLightView getFlowLightView() {
        return this.f7612e;
    }

    public ImageView getUnlockEmpty() {
        return this.f7613f;
    }

    /* renamed from: a */
    private void m12140a() {
        setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
        RelativeLayout relativeLayout = new RelativeLayout(this.f7608a);
        this.f7609b = relativeLayout;
        relativeLayout.setId(C2178a.f7107g);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) C2170e.m11558a(this.f7608a, 247.0f), (int) C2170e.m11558a(this.f7608a, 56.0f));
        layoutParams.addRule(14);
        this.f7609b.setLayoutParams(layoutParams);
        this.f7609b.setBackgroundResource(C2535s.m13529d(this.f7608a, "tt_splash_unlock_btn_bg"));
        addView(this.f7609b);
        this.f7611d = new ImageView(this.f7608a);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams((int) C2170e.m11558a(this.f7608a, 48.0f), (int) C2170e.m11558a(this.f7608a, 48.0f));
        this.f7611d.setLayoutParams(layoutParams2);
        layoutParams2.addRule(20);
        layoutParams2.addRule(15);
        layoutParams2.setMarginStart((int) C2170e.m11558a(this.f7608a, 4.0f));
        this.f7611d.setImageDrawable(C2535s.m13528c(this.f7608a, "tt_splash_unlock_image_go"));
        this.f7611d.setId(C2178a.f7108h);
        this.f7609b.addView(this.f7611d);
        FlowLightView flowLightView = new FlowLightView(this.f7608a);
        this.f7612e = flowLightView;
        flowLightView.setId(C2178a.f7109i);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, (int) C2170e.m11558a(this.f7608a, 24.0f));
        layoutParams3.addRule(15);
        layoutParams3.addRule(16, C2178a.f7110j);
        layoutParams3.addRule(17, C2178a.f7108h);
        layoutParams3.addRule(15);
        layoutParams3.setMarginStart((int) C2170e.m11558a(this.f7608a, 12.0f));
        layoutParams3.setMarginEnd((int) C2170e.m11558a(this.f7608a, 12.0f));
        this.f7612e.setLayoutParams(layoutParams3);
        this.f7609b.addView(this.f7612e);
        ImageView imageView = new ImageView(this.f7608a);
        this.f7613f = imageView;
        imageView.setId(C2178a.f7110j);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams((int) C2170e.m11558a(this.f7608a, 48.0f), (int) C2170e.m11558a(this.f7608a, 48.0f));
        layoutParams4.addRule(21);
        layoutParams4.addRule(15);
        layoutParams4.setMarginStart((int) C2170e.m11558a(this.f7608a, 2.0f));
        layoutParams4.setMarginEnd((int) C2170e.m11558a(this.f7608a, 4.0f));
        this.f7613f.setLayoutParams(layoutParams4);
        this.f7613f.setImageDrawable(C2535s.m13528c(this.f7608a, "tt_splash_unlock_icon_empty"));
        this.f7609b.addView(this.f7613f);
        TextView textView = new TextView(this.f7608a);
        this.f7610c = textView;
        textView.setId(C2178a.f7111k);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams5.topMargin = (int) C2170e.m11558a(this.f7608a, 12.0f);
        layoutParams5.addRule(14);
        layoutParams5.addRule(3, C2178a.f7107g);
        this.f7610c.setLayoutParams(layoutParams5);
        this.f7610c.setGravity(17);
        this.f7610c.setShadowLayer(4.0f, 3.0f, 3.0f, Color.parseColor("#99000000"));
        this.f7610c.setTextColor(-1);
        addView(this.f7610c);
    }
}
