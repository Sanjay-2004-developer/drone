package com.bytedance.sdk.component.adexpress.widget;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.layout.TTDynamicHandShake;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.component.utils.C2535s;

/* loaded from: classes2.dex */
public class ShakeClickView extends ShakeAnimationView {

    /* renamed from: a */
    private TextView f7817a;

    public ShakeClickView(Context context, View view, int i2, int i3, int i4) {
        super(context, view, i2, i3, i4);
    }

    @Override // com.bytedance.sdk.component.adexpress.widget.ShakeAnimationView
    /* renamed from: a */
    protected void mo12246a(Context context, View view) {
        addView(view);
        if (view instanceof TTDynamicHandShake) {
            this.f7817a = ((TTDynamicHandShake) view).getTvButText();
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.widget.ShakeAnimationView
    public void setShakeText(String str) {
        if (this.f7817a == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            try {
                this.f7817a.setText(C2535s.m13526b(this.f7817a.getContext(), "tt_splash_default_click_shake"));
                return;
            } catch (Exception e2) {
                C2528l.m13490e("shakeClickView", e2.getMessage());
                return;
            }
        }
        this.f7817a.setText(str);
    }
}
