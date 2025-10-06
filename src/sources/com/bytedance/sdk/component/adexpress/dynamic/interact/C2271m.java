package com.bytedance.sdk.component.adexpress.dynamic.interact;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2205g;
import com.bytedance.sdk.component.adexpress.layout.TTHandShake;
import com.bytedance.sdk.component.adexpress.layout.TTHandShake16;
import com.bytedance.sdk.component.adexpress.p165c.C2170e;
import com.bytedance.sdk.component.adexpress.widget.ShakeAnimationView;

/* compiled from: ShakeInteract.java */
/* renamed from: com.bytedance.sdk.component.adexpress.dynamic.interact.m */
/* loaded from: classes2.dex */
public class C2271m implements InterfaceC2265g<ShakeAnimationView> {

    /* renamed from: a */
    private ShakeAnimationView f7567a;

    /* renamed from: b */
    private Context f7568b;

    /* renamed from: c */
    private DynamicBaseWidget f7569c;

    /* renamed from: d */
    private C2205g f7570d;

    /* renamed from: e */
    private String f7571e;

    /* renamed from: f */
    private int f7572f;

    /* renamed from: g */
    private int f7573g;

    /* renamed from: h */
    private int f7574h;

    public C2271m(Context context, DynamicBaseWidget dynamicBaseWidget, C2205g c2205g, String str, int i2, int i3, int i4) {
        this.f7568b = context;
        this.f7569c = dynamicBaseWidget;
        this.f7570d = c2205g;
        this.f7571e = str;
        this.f7572f = i2;
        this.f7573g = i3;
        this.f7574h = i4;
        m12128e();
    }

    /* renamed from: e */
    private void m12128e() {
        if ("16".equals(this.f7571e)) {
            ShakeAnimationView shakeAnimationView = new ShakeAnimationView(this.f7568b, new TTHandShake16(this.f7568b), this.f7572f, this.f7573g, this.f7574h);
            this.f7567a = shakeAnimationView;
            if (shakeAnimationView.getShakeLayout() != null) {
                this.f7567a.getShakeLayout().setOnClickListener((View.OnClickListener) this.f7569c.getDynamicClickListener());
            }
        } else {
            this.f7567a = new ShakeAnimationView(this.f7568b, new TTHandShake(this.f7568b), this.f7572f, this.f7573g, this.f7574h);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = (int) C2170e.m11558a(this.f7568b, 80.0f);
        this.f7567a.setLayoutParams(layoutParams);
        this.f7567a.setShakeText(this.f7570d.m11900R());
        this.f7567a.setClipChildren(false);
        this.f7567a.setOnShakeViewListener(new ShakeAnimationView.InterfaceC2298a() { // from class: com.bytedance.sdk.component.adexpress.dynamic.interact.m.1
        });
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.InterfaceC2265g
    /* renamed from: a */
    public void mo12112a() {
        this.f7567a.m12245a();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.InterfaceC2265g
    /* renamed from: b */
    public void mo12113b() {
        this.f7567a.clearAnimation();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.InterfaceC2265g
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public ShakeAnimationView mo12114c() {
        return this.f7567a;
    }
}
