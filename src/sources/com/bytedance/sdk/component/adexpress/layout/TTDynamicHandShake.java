package com.bytedance.sdk.component.adexpress.layout;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.p165c.C2170e;
import com.bytedance.sdk.component.utils.C2535s;

/* loaded from: classes2.dex */
public class TTDynamicHandShake extends LinearLayout {

    /* renamed from: a */
    TextView f7606a;

    /* renamed from: b */
    private Context f7607b;

    public TTDynamicHandShake(Context context) {
        super(context);
        this.f7607b = context;
        m12139a();
    }

    public TextView getTvButText() {
        return this.f7606a;
    }

    /* renamed from: a */
    private void m12139a() {
        setGravity(17);
        setOrientation(0);
        setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        setBackgroundResource(C2535s.m13529d(this.f7607b, "tt_splash_unlock_btn_bg"));
        setPadding((int) C2170e.m11558a(this.f7607b, 38.0f), (int) C2170e.m11558a(this.f7607b, 20.0f), (int) C2170e.m11558a(this.f7607b, 38.0f), (int) C2170e.m11558a(this.f7607b, 20.0f));
        ImageView imageView = new ImageView(this.f7607b);
        imageView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        imageView.setBackgroundResource(C2535s.m13529d(this.f7607b, "tt_splash_shake_hand"));
        addView(imageView);
        this.f7606a = new TextView(this.f7607b);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        marginLayoutParams.leftMargin = (int) C2170e.m11558a(this.f7607b, 8.0f);
        this.f7606a.setLayoutParams(marginLayoutParams);
        this.f7606a.setTextColor(-1);
        this.f7606a.setTextSize(17.0f);
        addView(this.f7606a);
    }
}
