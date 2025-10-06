package com.bytedance.sdk.component.adexpress.layout;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.p165c.C2170e;
import com.bytedance.sdk.component.utils.C2535s;

/* loaded from: classes2.dex */
public class TTDynamicClickSlideUp extends LinearLayout {

    /* renamed from: a */
    LinearLayout f7598a;

    /* renamed from: b */
    private Context f7599b;

    /* renamed from: c */
    private TextView f7600c;

    public TTDynamicClickSlideUp(Context context) {
        super(context);
        this.f7599b = context;
        m12137a();
    }

    public TextView getTvButText() {
        return this.f7600c;
    }

    public LinearLayout getBgContainer() {
        return this.f7598a;
    }

    /* renamed from: a */
    private void m12137a() {
        setClipChildren(false);
        setGravity(81);
        setOrientation(1);
        setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        LinearLayout linearLayout = new LinearLayout(this.f7599b);
        this.f7598a = linearLayout;
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams((int) C2170e.m11558a(this.f7599b, 46.0f), (int) C2170e.m11558a(this.f7599b, 32.0f)));
        this.f7598a.setGravity(17);
        this.f7598a.setOrientation(1);
        this.f7598a.setBackgroundResource(C2535s.m13529d(this.f7599b, "tt_interact_round_rect_stroke"));
        addView(this.f7598a);
        ImageView imageView = new ImageView(this.f7599b);
        imageView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        imageView.setBackgroundResource(C2535s.m13529d(this.f7599b, "tt_splash_slide_up_10"));
        this.f7598a.addView(imageView);
        View view = new View(this.f7599b);
        view.setLayoutParams(new ViewGroup.LayoutParams(0, (int) C2170e.m11558a(this.f7599b, 4.0f)));
        addView(view);
        this.f7600c = new TextView(this.f7599b);
        this.f7600c.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
        this.f7600c.setGravity(1);
        this.f7600c.setTextColor(-1);
        this.f7600c.setTextSize(14.0f);
        addView(this.f7600c);
    }
}
