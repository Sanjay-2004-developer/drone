package com.bytedance.sdk.component.adexpress.widget;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.layout.TTDynamicClickSlideUp2;
import org.objectweb.asm.Opcodes;

/* loaded from: classes2.dex */
public class ClickSlideUpView2 extends SlideUpView {

    /* renamed from: a */
    private TextView f7703a;

    /* renamed from: b */
    private ImageView f7704b;

    /* renamed from: c */
    private ImageView f7705c;

    /* renamed from: d */
    private ImageView f7706d;

    /* renamed from: e */
    private int f7707e;

    /* renamed from: f */
    private AnimatorSet f7708f;

    @Override // com.bytedance.sdk.component.adexpress.widget.SlideUpView
    /* renamed from: a */
    protected void mo12184a(Context context) {
    }

    public ClickSlideUpView2(Context context) {
        super(context);
        this.f7708f = new AnimatorSet();
        m12186b(context);
    }

    /* renamed from: b */
    private void m12186b(Context context) {
        TTDynamicClickSlideUp2 tTDynamicClickSlideUp2 = new TTDynamicClickSlideUp2(context);
        addView(tTDynamicClickSlideUp2);
        this.f7704b = tTDynamicClickSlideUp2.getIv1();
        this.f7705c = tTDynamicClickSlideUp2.getIv2();
        this.f7706d = tTDynamicClickSlideUp2.getIv3();
        this.f7703a = tTDynamicClickSlideUp2.getTvButText();
    }

    public void setButtonText(String str) {
        if (this.f7703a == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.f7703a.setText(str);
    }

    /* renamed from: d */
    private void m12187d() {
        ObjectAnimator ofInt = ObjectAnimator.ofInt(this, "alphaColor", 0, 60);
        ofInt.setInterpolator(new LinearInterpolator());
        ofInt.setDuration(2000L);
        ofInt.setRepeatCount(-1);
        ofInt.start();
    }

    public float getAlphaColor() {
        return this.f7707e;
    }

    public void setAlphaColor(int i2) {
        if (i2 < 0 || i2 > 60) {
            return;
        }
        int i3 = i2 + Opcodes.MONITOREXIT;
        this.f7706d.setColorFilter(Color.rgb(i3, i3, i3), PorterDuff.Mode.SRC_IN);
        int i4 = ((i2 + 20) % 60) + Opcodes.MONITOREXIT;
        this.f7705c.setColorFilter(Color.rgb(i4, i4, i4), PorterDuff.Mode.SRC_IN);
        int i5 = ((i2 + 40) % 60) + Opcodes.MONITOREXIT;
        this.f7704b.setColorFilter(Color.rgb(i5, i5, i5), PorterDuff.Mode.SRC_IN);
    }

    @Override // com.bytedance.sdk.component.adexpress.widget.SlideUpView
    /* renamed from: a */
    public void mo12183a() {
        m12187d();
    }

    @Override // com.bytedance.sdk.component.adexpress.widget.SlideUpView
    /* renamed from: b */
    public void mo12185b() {
        this.f7708f.cancel();
    }
}
