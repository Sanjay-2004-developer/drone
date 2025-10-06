package com.bytedance.sdk.component.adexpress.dynamic.interact;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget;
import com.bytedance.sdk.component.adexpress.widget.ClickSlideUpShakeView;
import com.bytedance.sdk.component.adexpress.widget.ShakeAnimationView;
import com.bytedance.sdk.component.adexpress.widget.ShakeClickView;

/* compiled from: ClickSlideUpShakeInteract.java */
/* loaded from: classes2.dex */
public class f extends p<ClickSlideUpShakeView> {
    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.p
    protected void d() {
    }

    public f(Context context, DynamicBaseWidget dynamicBaseWidget, com.bytedance.sdk.component.adexpress.dynamic.b.g gVar, int i2, int i3, int i4) {
        super(context, dynamicBaseWidget, gVar);
        this.f2943b = context;
        this.f2945d = gVar;
        this.f2944c = dynamicBaseWidget;
        a(i2, i3, i4, gVar);
    }

    private void a(int i2, int i3, int i4, com.bytedance.sdk.component.adexpress.dynamic.b.g gVar) {
        this.f2942a = new ClickSlideUpShakeView(this.f2943b, i2, i3, i4);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int) com.bytedance.sdk.component.adexpress.c.e.a(this.f2943b, 300.0f));
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = (int) com.bytedance.sdk.component.adexpress.c.e.a(this.f2943b, gVar.N() > 0 ? gVar.N() : 0.0f);
        this.f2942a.setLayoutParams(layoutParams);
        this.f2942a.setClipChildren(false);
        this.f2942a.setSlideText(this.f2945d.R());
        if (this.f2942a instanceof ClickSlideUpShakeView) {
            ((ClickSlideUpShakeView) this.f2942a).setShakeText(this.f2945d.T());
            final ShakeClickView shakeView = ((ClickSlideUpShakeView) this.f2942a).getShakeView();
            if (shakeView != null) {
                shakeView.setOnShakeViewListener(new ShakeAnimationView.a() { // from class: com.bytedance.sdk.component.adexpress.dynamic.interact.f.1
                });
                shakeView.setOnClickListener((View.OnClickListener) this.f2944c.getDynamicClickListener());
            }
        }
    }
}
