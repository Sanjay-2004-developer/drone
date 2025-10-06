package com.bytedance.sdk.component.adexpress.layout;

import android.content.Context;
import android.graphics.Color;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.dynamic.C2178a;
import com.bytedance.sdk.component.adexpress.p165c.C2170e;
import com.bytedance.sdk.component.utils.C2535s;

/* loaded from: classes2.dex */
public class TTDynamicSplashSlideUp extends RelativeLayout {

    /* renamed from: a */
    private Context f7621a;

    public TTDynamicSplashSlideUp(Context context) {
        super(context);
        this.f7621a = context;
        m12142a();
    }

    /* renamed from: a */
    private void m12142a() {
        setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        setGravity(15);
        setClipChildren(false);
        ImageView imageView = new ImageView(this.f7621a);
        imageView.setId(C2178a.f7114n);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) C2170e.m11558a(this.f7621a, 36.0f), (int) C2170e.m11558a(this.f7621a, 36.0f));
        layoutParams.addRule(14);
        layoutParams.addRule(8, C2178a.f7117q);
        layoutParams.bottomMargin = (int) C2170e.m11558a(this.f7621a, -24.0f);
        imageView.setLayoutParams(layoutParams);
        imageView.setAlpha(0);
        imageView.setBackgroundResource(C2535s.m13529d(this.f7621a, "tt_splash_slide_up_circle"));
        addView(imageView);
        ImageView imageView2 = new ImageView(this.f7621a);
        imageView2.setId(C2178a.f7115o);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams((int) C2170e.m11558a(this.f7621a, 67.0f), (int) C2170e.m11558a(this.f7621a, 51.0f));
        layoutParams2.addRule(14);
        layoutParams2.addRule(8, C2178a.f7117q);
        layoutParams2.addRule(1, C2178a.f7117q);
        layoutParams2.bottomMargin = (int) C2170e.m11558a(this.f7621a, -20.0f);
        layoutParams2.leftMargin = (int) C2170e.m11558a(this.f7621a, -7.0f);
        imageView2.setLayoutParams(layoutParams2);
        imageView2.setAlpha(0);
        imageView2.setBackgroundResource(C2535s.m13529d(this.f7621a, "tt_splash_slide_up_finger"));
        addView(imageView2);
        ImageView imageView3 = new ImageView(this.f7621a);
        imageView3.setId(C2178a.f7116p);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams((int) C2170e.m11558a(this.f7621a, 10.0f), (int) C2170e.m11558a(this.f7621a, 0.0f));
        layoutParams3.addRule(14);
        layoutParams3.addRule(8, C2178a.f7117q);
        imageView3.setLayoutParams(layoutParams3);
        imageView3.setBackgroundResource(C2535s.m13529d(this.f7621a, "tt_splash_slide_up_bg"));
        addView(imageView3);
        ImageView imageView4 = new ImageView(this.f7621a);
        imageView4.setId(C2178a.f7117q);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams((int) C2170e.m11558a(this.f7621a, 14.0f), (int) C2170e.m11558a(this.f7621a, 100.0f));
        layoutParams4.addRule(14);
        imageView4.setLayoutParams(layoutParams4);
        imageView4.setBackgroundResource(C2535s.m13529d(this.f7621a, "tt_splash_slide_up_arrow"));
        addView(imageView4);
        TextView textView = new TextView(this.f7621a);
        textView.setId(C2178a.f7118r);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams5.addRule(3, C2178a.f7117q);
        textView.setLayoutParams(layoutParams5);
        textView.setTextColor(-1);
        textView.setText("wipe up");
        textView.setTextSize(18.0f);
        textView.setShadowLayer(4.0f, 3.0f, 3.0f, Color.parseColor("#99000000"));
        textView.setGravity(1);
        addView(textView);
        TextView textView2 = new TextView(this.f7621a);
        textView2.setId(C2178a.f7119s);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams6.addRule(3, C2178a.f7118r);
        textView2.setLayoutParams(layoutParams6);
        textView2.setTextColor(-1);
        textView2.setTextSize(14.0f);
        textView2.setShadowLayer(4.0f, 3.0f, 3.0f, Color.parseColor("#99000000"));
        textView2.setGravity(1);
        addView(textView2);
    }
}
