package com.bytedance.sdk.component.adexpress.dynamic.interact;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2205g;
import com.bytedance.sdk.component.adexpress.p165c.C2170e;
import com.bytedance.sdk.component.adexpress.widget.ClickSlideUpShakeView;
import com.bytedance.sdk.component.adexpress.widget.ShakeAnimationView;
import com.bytedance.sdk.component.adexpress.widget.ShakeClickView;

/* compiled from: ClickSlideUpShakeInteract.java */
/* renamed from: com.bytedance.sdk.component.adexpress.dynamic.interact.f */
/* loaded from: classes2.dex */
public class C2264f extends C2274p<ClickSlideUpShakeView> {
    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.C2274p
    /* renamed from: d */
    protected void mo12122d() {
    }

    public C2264f(Context context, DynamicBaseWidget dynamicBaseWidget, C2205g c2205g, int i2, int i3, int i4) {
        super(context, dynamicBaseWidget, c2205g);
        this.f7585b = context;
        this.f7587d = c2205g;
        this.f7586c = dynamicBaseWidget;
        m12124a(i2, i3, i4, c2205g);
    }

    /* renamed from: a */
    private void m12124a(int i2, int i3, int i4, C2205g c2205g) {
        this.f7584a = new ClickSlideUpShakeView(this.f7585b, i2, i3, i4);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int) C2170e.m11558a(this.f7585b, 300.0f));
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = (int) C2170e.m11558a(this.f7585b, c2205g.m11896N() > 0 ? c2205g.m11896N() : 0.0f);
        this.f7584a.setLayoutParams(layoutParams);
        this.f7584a.setClipChildren(false);
        this.f7584a.setSlideText(this.f7587d.m11900R());
        if (this.f7584a instanceof ClickSlideUpShakeView) {
            ((ClickSlideUpShakeView) this.f7584a).setShakeText(this.f7587d.m11902T());
            final ShakeClickView shakeView = ((ClickSlideUpShakeView) this.f7584a).getShakeView();
            if (shakeView != null) {
                shakeView.setOnShakeViewListener(new ShakeAnimationView.InterfaceC2298a() { // from class: com.bytedance.sdk.component.adexpress.dynamic.interact.f.1
                });
                shakeView.setOnClickListener((View.OnClickListener) this.f7586c.getDynamicClickListener());
            }
        }
    }
}
