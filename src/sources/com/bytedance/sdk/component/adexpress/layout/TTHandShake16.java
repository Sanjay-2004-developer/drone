package com.bytedance.sdk.component.adexpress.layout;

import android.content.Context;
import android.graphics.Color;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.p165c.C2170e;
import com.bytedance.sdk.component.utils.C2535s;

/* loaded from: classes2.dex */
public class TTHandShake16 extends LinearLayout implements InterfaceC2277a {

    /* renamed from: a */
    private Context f7628a;

    /* renamed from: b */
    private LinearLayout f7629b;

    /* renamed from: c */
    private ImageView f7630c;

    /* renamed from: d */
    private TextView f7631d;

    /* renamed from: e */
    private TextView f7632e;

    public TTHandShake16(Context context) {
        super(context);
        this.f7628a = context;
        m12145a();
    }

    @Override // com.bytedance.sdk.component.adexpress.layout.InterfaceC2277a
    public LinearLayout getHandContainer() {
        return this.f7629b;
    }

    @Override // com.bytedance.sdk.component.adexpress.layout.InterfaceC2277a
    public ImageView getRockImg() {
        return this.f7630c;
    }

    @Override // com.bytedance.sdk.component.adexpress.layout.InterfaceC2277a
    public TextView getRockTopText() {
        return this.f7631d;
    }

    @Override // com.bytedance.sdk.component.adexpress.layout.InterfaceC2277a
    public TextView getRockText() {
        return this.f7632e;
    }

    /* renamed from: a */
    private void m12145a() {
        setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        setOrientation(1);
        this.f7629b = new LinearLayout(this.f7628a);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((int) C2170e.m11558a(this.f7628a, 80.0f), (int) C2170e.m11558a(this.f7628a, 80.0f));
        this.f7629b.setLayoutParams(layoutParams);
        layoutParams.gravity = 17;
        this.f7629b.setGravity(17);
        this.f7629b.setOrientation(1);
        ImageView imageView = new ImageView(this.f7628a);
        this.f7630c = imageView;
        imageView.setLayoutParams(new LinearLayout.LayoutParams((int) C2170e.m11558a(this.f7628a, 60.0f), (int) C2170e.m11558a(this.f7628a, 60.0f)));
        this.f7630c.setImageDrawable(C2535s.m13528c(this.f7628a, "tt_splash_rock"));
        this.f7629b.addView(this.f7630c);
        addView(this.f7629b);
        this.f7631d = new TextView(this.f7628a);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        this.f7631d.setSingleLine(true);
        layoutParams2.topMargin = (int) C2170e.m11558a(this.f7628a, 12.0f);
        this.f7631d.setLayoutParams(layoutParams2);
        this.f7631d.setTextColor(-1);
        this.f7631d.setText(C2535s.m13526b(this.f7628a, "tt_splash_rock_top_text"));
        this.f7631d.setTextSize(18.0f);
        this.f7631d.setShadowLayer(4.0f, 3.0f, 3.0f, Color.parseColor("#99000000"));
        addView(this.f7631d);
        this.f7632e = new TextView(this.f7628a);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 17;
        this.f7632e.setLayoutParams(layoutParams3);
        this.f7632e.setTextColor(-1);
        this.f7632e.setText(C2535s.m13526b(this.f7628a, "tt_splash_rock_text"));
        this.f7632e.setTextSize(14.0f);
        this.f7632e.setShadowLayer(4.0f, 3.0f, 3.0f, Color.parseColor("#99000000"));
        addView(this.f7632e);
    }
}
