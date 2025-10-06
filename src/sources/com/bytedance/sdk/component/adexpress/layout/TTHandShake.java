package com.bytedance.sdk.component.adexpress.layout;

import android.content.Context;
import android.graphics.Color;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.p165c.C2170e;
import com.bytedance.sdk.component.utils.C2535s;

/* loaded from: classes2.dex */
public class TTHandShake extends LinearLayout implements InterfaceC2277a {

    /* renamed from: a */
    private Context f7623a;

    /* renamed from: b */
    private LinearLayout f7624b;

    /* renamed from: c */
    private ImageView f7625c;

    /* renamed from: d */
    private TextView f7626d;

    /* renamed from: e */
    private TextView f7627e;

    public TTHandShake(Context context) {
        super(context);
        this.f7623a = context;
        m12144a();
    }

    @Override // com.bytedance.sdk.component.adexpress.layout.InterfaceC2277a
    public LinearLayout getHandContainer() {
        return this.f7624b;
    }

    @Override // com.bytedance.sdk.component.adexpress.layout.InterfaceC2277a
    public ImageView getRockImg() {
        return this.f7625c;
    }

    @Override // com.bytedance.sdk.component.adexpress.layout.InterfaceC2277a
    public TextView getRockTopText() {
        return this.f7626d;
    }

    @Override // com.bytedance.sdk.component.adexpress.layout.InterfaceC2277a
    public TextView getRockText() {
        return this.f7627e;
    }

    /* renamed from: a */
    private void m12144a() {
        setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        setOrientation(1);
        this.f7624b = new LinearLayout(this.f7623a);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((int) C2170e.m11558a(this.f7623a, 110.0f), (int) C2170e.m11558a(this.f7623a, 110.0f));
        this.f7624b.setLayoutParams(layoutParams);
        layoutParams.gravity = 17;
        this.f7624b.setGravity(17);
        this.f7624b.setOrientation(1);
        addView(this.f7624b);
        ImageView imageView = new ImageView(this.f7623a);
        this.f7625c = imageView;
        imageView.setLayoutParams(new LinearLayout.LayoutParams((int) C2170e.m11558a(this.f7623a, 60.0f), (int) C2170e.m11558a(this.f7623a, 60.0f)));
        this.f7625c.setImageDrawable(C2535s.m13528c(this.f7623a, "tt_splash_rock"));
        this.f7624b.addView(this.f7625c);
        this.f7626d = new TextView(this.f7623a);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 17;
        this.f7626d.setSingleLine(true);
        this.f7626d.setLayoutParams(layoutParams2);
        this.f7626d.setTextColor(-1);
        this.f7626d.setText("Shake it");
        this.f7626d.setTextSize(14.0f);
        this.f7626d.setShadowLayer(4.0f, 3.0f, 3.0f, Color.parseColor("#99000000"));
        this.f7624b.addView(this.f7626d);
        this.f7627e = new TextView(this.f7623a);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        this.f7627e.setLayoutParams(layoutParams3);
        layoutParams3.gravity = 17;
        layoutParams3.topMargin = (int) C2170e.m11558a(this.f7623a, 12.0f);
        this.f7627e.setTextColor(-1);
        this.f7627e.setText("Go to details page or third-party application");
        this.f7627e.setShadowLayer(4.0f, 3.0f, 3.0f, Color.parseColor("#99000000"));
        addView(this.f7627e);
    }
}
