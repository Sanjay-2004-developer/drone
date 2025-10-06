package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.C2172d;
import com.bytedance.sdk.component.adexpress.dynamic.InterfaceC2208c;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2206h;
import com.bytedance.sdk.component.adexpress.p165c.C2170e;
import com.bytedance.sdk.component.utils.C2535s;

/* loaded from: classes2.dex */
public class DynamicSkipCountDownBtn extends DynamicButton implements InterfaceC2208c {

    /* renamed from: a */
    private int[] f7456a;

    /* renamed from: b */
    private int f7457b;

    /* renamed from: t */
    private int f7458t;

    public DynamicSkipCountDownBtn(Context context, DynamicRootView dynamicRootView, C2206h c2206h) {
        super(context, dynamicRootView, c2206h);
        dynamicRootView.setTimeOutListener(this);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicButton, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.InterfaceC2247d
    /* renamed from: i */
    public boolean mo12074i() {
        super.mo12074i();
        ((TextView) this.f7408o).setText("");
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget
    /* renamed from: f */
    public void mo12067f() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.f7400g, this.f7401h);
        layoutParams.gravity = 8388629;
        layoutParams.setMarginStart(layoutParams.leftMargin);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        if (TextUtils.isEmpty(((TextView) this.f7408o).getText())) {
            setMeasuredDimension(0, this.f7401h);
        } else {
            setMeasuredDimension(this.f7400g, this.f7401h);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.InterfaceC2208c
    /* renamed from: a */
    public void mo11976a(CharSequence charSequence, boolean z, int i2, boolean z2) {
        String m13523a = C2535s.m13523a(C2172d.m11568a(), "tt_reward_screen_skip_tx");
        if (i2 == 0) {
            this.f7408o.setVisibility(0);
            ((TextView) this.f7408o).setText("| " + m13523a);
            this.f7408o.measure(-2, -2);
            this.f7456a = new int[]{this.f7408o.getMeasuredWidth() + 1, this.f7408o.getMeasuredHeight()};
            View view = this.f7408o;
            int[] iArr = this.f7456a;
            view.setLayoutParams(new FrameLayout.LayoutParams(iArr[0], iArr[1]));
            ((TextView) this.f7408o).setGravity(17);
            ((TextView) this.f7408o).setIncludeFontPadding(false);
            m12087a();
            this.f7408o.setPadding(this.f7405l.m11914c(), this.f7457b, this.f7405l.m11915d(), this.f7458t);
        }
        requestLayout();
    }

    /* renamed from: a */
    private void m12087a() {
        int m11558a = (int) C2170e.m11558a(this.f7404k, this.f7405l.m11916e());
        this.f7457b = ((this.f7401h - m11558a) / 2) - this.f7405l.m11909a();
        this.f7458t = 0;
    }
}
