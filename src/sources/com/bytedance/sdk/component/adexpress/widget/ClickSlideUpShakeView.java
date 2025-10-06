package com.bytedance.sdk.component.adexpress.widget;

import android.content.Context;
import android.text.TextUtils;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.adexpress.layout.TTDynamicHandShake;

/* loaded from: classes2.dex */
public class ClickSlideUpShakeView extends SlideUpView {

    /* renamed from: a */
    private ShakeClickView f7699a;

    public ClickSlideUpShakeView(Context context, int i2, int i3, int i4) {
        super(context);
        m12180a(context, i2, i3, i4);
    }

    /* renamed from: a */
    private void m12180a(Context context, int i2, int i3, int i4) {
        ShakeClickView shakeClickView = new ShakeClickView(context, new TTDynamicHandShake(context), i2, i3, i4);
        this.f7699a = shakeClickView;
        addView(shakeClickView);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(14);
        layoutParams.addRule(12);
        this.f7699a.setLayoutParams(layoutParams);
    }

    public ShakeClickView getShakeView() {
        return this.f7699a;
    }

    public void setShakeText(String str) {
        if (this.f7699a == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            this.f7699a.setShakeText("");
        } else {
            this.f7699a.setShakeText(str);
        }
    }
}
