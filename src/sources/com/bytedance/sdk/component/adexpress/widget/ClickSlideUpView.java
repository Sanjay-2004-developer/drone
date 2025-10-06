package com.bytedance.sdk.component.adexpress.widget;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.animation.CycleInterpolator;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.layout.TTDynamicClickSlideUp;
import com.bytedance.sdk.component.adexpress.p165c.C2170e;

/* loaded from: classes2.dex */
public class ClickSlideUpView extends SlideUpView {

    /* renamed from: a */
    private TextView f7700a;

    /* renamed from: b */
    private TTDynamicClickSlideUp f7701b;

    /* renamed from: c */
    private AnimatorSet f7702c;

    @Override // com.bytedance.sdk.component.adexpress.widget.SlideUpView
    /* renamed from: a */
    protected void mo12184a(Context context) {
    }

    public ClickSlideUpView(Context context) {
        super(context);
        this.f7702c = new AnimatorSet();
        m12181b(context);
    }

    /* renamed from: b */
    private void m12181b(Context context) {
        this.f7701b = new TTDynamicClickSlideUp(context);
        setClipChildren(false);
        addView(this.f7701b);
        this.f7700a = this.f7701b.getTvButText();
    }

    public void setButtonText(String str) {
        if (this.f7700a == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.f7700a.setText(str);
    }

    /* renamed from: d */
    private void m12182d() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f7701b.getBgContainer(), "translationY", 0.0f, C2170e.m11558a(getContext(), -3.0f));
        ofFloat.setInterpolator(new CycleInterpolator(1.0f));
        ofFloat.setDuration(1000L);
        ofFloat.setRepeatCount(-1);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.f7701b.getBgContainer(), "alpha", 1.0f, 0.8f);
        ofFloat2.setDuration(1000L);
        ofFloat2.setInterpolator(new CycleInterpolator(1.0f));
        ofFloat2.setRepeatCount(-1);
        this.f7702c.playTogether(ofFloat, ofFloat2);
        this.f7702c.setDuration(1000L);
        this.f7702c.start();
    }

    @Override // com.bytedance.sdk.component.adexpress.widget.SlideUpView
    public void setSlideText(String str) {
        if (this.f7701b.getTvButText() != null) {
            if (TextUtils.isEmpty(str)) {
                this.f7701b.getTvButText().setText("");
            } else {
                this.f7701b.getTvButText().setText(str);
            }
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.widget.SlideUpView
    /* renamed from: a */
    public void mo12183a() {
        m12182d();
    }

    @Override // com.bytedance.sdk.component.adexpress.widget.SlideUpView
    /* renamed from: b */
    public void mo12185b() {
        this.f7702c.cancel();
    }
}
