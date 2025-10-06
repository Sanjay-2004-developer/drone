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
public class TTDynamicSplashSlideUp5 extends RelativeLayout {

    /* renamed from: a */
    private Context f7622a;

    public TTDynamicSplashSlideUp5(Context context) {
        super(context);
        this.f7622a = context;
        m12143a();
    }

    /* renamed from: a */
    private void m12143a() {
        setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        setGravity(15);
        setClipChildren(false);
        setClipToPadding(false);
        RelativeLayout relativeLayout = new RelativeLayout(this.f7622a);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) C2170e.m11558a(this.f7622a, 255.0f), -1);
        layoutParams.addRule(13);
        relativeLayout.setLayoutParams(layoutParams);
        relativeLayout.setPadding((int) C2170e.m11558a(this.f7622a, 60.0f), 0, 0, 0);
        relativeLayout.setClipChildren(false);
        relativeLayout.setClipToPadding(false);
        addView(relativeLayout);
        ImageView imageView = new ImageView(this.f7622a);
        imageView.setId(C2178a.f7114n);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams((int) C2170e.m11558a(this.f7622a, 80.0f), (int) C2170e.m11558a(this.f7622a, 80.0f));
        layoutParams2.addRule(9);
        layoutParams2.addRule(12);
        layoutParams2.bottomMargin = -((int) C2170e.m11558a(this.f7622a, 40.0f));
        imageView.setLayoutParams(layoutParams2);
        imageView.setAlpha(0);
        imageView.setBackgroundResource(C2535s.m13529d(this.f7622a, "tt_splash_slide_up_circle"));
        relativeLayout.addView(imageView);
        ImageView imageView2 = new ImageView(this.f7622a);
        imageView2.setId(C2178a.f7116p);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams((int) C2170e.m11558a(this.f7622a, 16.0f), (int) C2170e.m11558a(this.f7622a, 0.0f));
        layoutParams3.addRule(9);
        layoutParams3.addRule(12);
        layoutParams3.leftMargin = (int) C2170e.m11558a(this.f7622a, 36.0f);
        imageView2.setLayoutParams(layoutParams3);
        imageView2.setBackgroundResource(C2535s.m13529d(this.f7622a, "tt_splash_slide_up_bg"));
        relativeLayout.addView(imageView2);
        ImageView imageView3 = new ImageView(this.f7622a);
        imageView3.setId(C2178a.f7115o);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams((int) C2170e.m11558a(this.f7622a, 160.0f), (int) C2170e.m11558a(this.f7622a, 120.0f));
        layoutParams4.addRule(12);
        layoutParams4.leftMargin = (int) C2170e.m11558a(this.f7622a, 35.0f);
        layoutParams4.bottomMargin = -((int) C2170e.m11558a(this.f7622a, 40.0f));
        imageView3.setLayoutParams(layoutParams4);
        imageView3.setAlpha(0);
        imageView3.setBackgroundResource(C2535s.m13529d(this.f7622a, "tt_splash_slide_up_finger"));
        relativeLayout.addView(imageView3);
        TextView textView = new TextView(this.f7622a);
        textView.setId(C2178a.f7119s);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-1, (int) C2170e.m11558a(this.f7622a, 20.0f));
        layoutParams5.addRule(12);
        layoutParams5.bottomMargin = -((int) C2170e.m11558a(this.f7622a, 95.0f));
        textView.setLayoutParams(layoutParams5);
        textView.setTextColor(-1);
        textView.setTextSize(14.0f);
        textView.setShadowLayer(4.0f, 3.0f, 3.0f, Color.parseColor("#99000000"));
        textView.setGravity(1);
        addView(textView);
    }
}
