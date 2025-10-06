package com.facebook.ads.redexgen.p284X;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/* renamed from: com.facebook.ads.redexgen.X.Mj */
/* loaded from: assets/audience_network.dex */
public final class C4666Mj extends LinearLayout {
    public static final int A03 = (int) (C4553Ku.A02 * 40.0f);
    public static final int A04 = (int) (C4553Ku.A02 * 20.0f);
    public static final int A05 = (int) (C4553Ku.A02 * 10.0f);
    public final C34522K A00;
    public final C5371YA A01;
    public final InterfaceC4650MT A02;

    public C4666Mj(C5371YA c5371ya, C34522K c34522k, InterfaceC4650MT interfaceC4650MT, EnumC4598Ld enumC4598Ld) {
        this(c5371ya, c34522k, interfaceC4650MT, null, enumC4598Ld);
    }

    public C4666Mj(C5371YA c5371ya, C34522K c34522k, InterfaceC4650MT interfaceC4650MT, String str, EnumC4598Ld enumC4598Ld) {
        super(c5371ya);
        this.A01 = c5371ya;
        this.A00 = c34522k;
        this.A02 = interfaceC4650MT;
        setOrientation(1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        if (!TextUtils.isEmpty(str)) {
            View A01 = A01(str);
            A01.setPadding(0, 0, 0, 0);
            View view = new View(getContext());
            view.setLayoutParams(new LinearLayout.LayoutParams(-1, 1));
            C4590LV.A0M(view, -10459280);
            addView(A01, layoutParams);
            addView(view);
        }
        if (!TextUtils.isEmpty(c34522k.A03())) {
            View A00 = A00(enumC4598Ld, c34522k.A03());
            int i2 = A05;
            A00.setPadding(0, i2, 0, i2);
            addView(A00, layoutParams);
        }
        C4672Mp A032 = A03();
        A032.setPadding(0, A05, 0, 0);
        addView(A032, layoutParams);
    }

    private View A00(EnumC4598Ld enumC4598Ld, String str) {
        ImageView imageView = new ImageView(getContext());
        imageView.setColorFilter(-10459280);
        int i2 = A04;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i2, i2);
        layoutParams.gravity = 16;
        imageView.setImageBitmap(C4599Le.A01(enumC4598Ld));
        TextView textView = new TextView(getContext());
        C4590LV.A0X(textView, true, 14);
        textView.setTextColor(-10459280);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        textView.setText(str);
        textView.setPadding(A05, 0, 0, 0);
        textView.setFocusable(true);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.addView(imageView, layoutParams);
        linearLayout.addView(textView, layoutParams2);
        return linearLayout;
    }

    private View A01(String str) {
        ImageView imageView = new ImageView(getContext());
        imageView.setColorFilter(-10459280);
        imageView.setImageBitmap(C4599Le.A01(EnumC4598Ld.BACK_ARROW));
        int i2 = A05;
        imageView.setPadding(0, i2, i2 * 2, i2);
        int i3 = A03;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i3, i3);
        imageView.setOnClickListener(new ViewOnClickListenerC4664Mh(this));
        TextView titleView = new TextView(getContext());
        titleView.setGravity(17);
        titleView.setText(str);
        C4590LV.A0X(titleView, true, 16);
        titleView.setTextColor(-14934495);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.setMargins(0, 0, i3, 0);
        layoutParams2.gravity = 17;
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.addView(imageView, layoutParams);
        linearLayout.addView(titleView, layoutParams2);
        return linearLayout;
    }

    private C4672Mp A03() {
        C4672Mp c4672Mp = new C4672Mp(this.A01);
        for (C34522K c34522k : this.A00.A05()) {
            C4652MV c4652mv = new C4652MV(this.A01);
            c4652mv.setData(c34522k.A04(), null);
            c4652mv.setOnClickListener(new ViewOnClickListenerC4665Mi(this, c4652mv, c34522k));
            c4672Mp.addView(c4652mv);
        }
        return c4672Mp;
    }
}
