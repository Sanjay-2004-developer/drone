package com.bytedance.sdk.component.adexpress.layout;

import android.content.Context;
import android.graphics.Color;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.p165c.C2170e;
import com.bytedance.sdk.component.adexpress.widget.WriggleGuideView;
import com.bytedance.sdk.component.utils.C2535s;

/* loaded from: classes2.dex */
public class TTHandWriggleGuide extends LinearLayout {

    /* renamed from: a */
    private Context f7633a;

    /* renamed from: b */
    private LinearLayout f7634b;

    /* renamed from: c */
    private WriggleGuideView f7635c;

    /* renamed from: d */
    private ImageView f7636d;

    /* renamed from: e */
    private TextView f7637e;

    /* renamed from: f */
    private TextView f7638f;

    public TTHandWriggleGuide(Context context) {
        super(context);
        this.f7633a = context;
        m12146a();
    }

    public LinearLayout getWriggleLayout() {
        return this.f7634b;
    }

    public WriggleGuideView getProgressImg() {
        return this.f7635c;
    }

    public ImageView getTopImage() {
        return this.f7636d;
    }

    public TextView getTopText() {
        return this.f7637e;
    }

    public TextView getBarText() {
        return this.f7638f;
    }

    /* renamed from: a */
    private void m12146a() {
        setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        setOrientation(1);
        this.f7634b = new LinearLayout(this.f7633a);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((int) C2170e.m11558a(this.f7633a, 110.0f), (int) C2170e.m11558a(this.f7633a, 110.0f));
        layoutParams.gravity = 17;
        this.f7634b.setBottom((int) C2170e.m11558a(this.f7633a, 4.0f));
        this.f7634b.setLayoutParams(layoutParams);
        this.f7634b.setGravity(17);
        this.f7634b.setOrientation(1);
        addView(this.f7634b);
        WriggleGuideView wriggleGuideView = new WriggleGuideView(this.f7633a);
        this.f7635c = wriggleGuideView;
        wriggleGuideView.setLayoutParams(new LinearLayout.LayoutParams((int) C2170e.m11558a(this.f7633a, 60.0f), (int) C2170e.m11558a(this.f7633a, 20.0f)));
        this.f7634b.addView(this.f7635c);
        ImageView imageView = new ImageView(this.f7633a);
        this.f7636d = imageView;
        imageView.setLayoutParams(new LinearLayout.LayoutParams((int) C2170e.m11558a(this.f7633a, 60.0f), (int) C2170e.m11558a(this.f7633a, 60.0f)));
        this.f7636d.setImageDrawable(C2535s.m13528c(this.f7633a, "tt_splash_twist"));
        this.f7634b.addView(this.f7636d);
        this.f7637e = new TextView(this.f7633a);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 17;
        this.f7637e.setLayoutParams(layoutParams2);
        this.f7637e.setSingleLine(true);
        this.f7637e.setTextColor(-1);
        this.f7637e.setText(C2535s.m13526b(this.f7633a, "tt_splash_wriggle_top_text"));
        this.f7637e.setTextSize(18.0f);
        this.f7637e.setTypeface(null, 1);
        this.f7637e.setShadowLayer(2.0f, 0.0f, 1.0f, Color.parseColor("#4D000000"));
        addView(this.f7637e);
        this.f7638f = new TextView(this.f7633a);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 17;
        this.f7638f.setLayoutParams(layoutParams3);
        this.f7638f.setSingleLine(true);
        this.f7638f.setTextColor(-1);
        this.f7638f.setText(C2535s.m13526b(this.f7633a, "tt_splash_wriggle_text"));
        this.f7638f.setTextSize(14.0f);
        this.f7638f.setTypeface(null, 1);
        this.f7638f.setShadowLayer(2.0f, 0.0f, 1.0f, Color.parseColor("#4D000000"));
        addView(this.f7638f);
    }
}
