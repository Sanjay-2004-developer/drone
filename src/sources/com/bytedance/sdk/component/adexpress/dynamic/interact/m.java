package com.bytedance.sdk.component.adexpress.dynamic.interact;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget;
import com.bytedance.sdk.component.adexpress.layout.TTHandShake;
import com.bytedance.sdk.component.adexpress.layout.TTHandShake16;
import com.bytedance.sdk.component.adexpress.widget.ShakeAnimationView;

/* compiled from: ShakeInteract.java */
/* loaded from: classes2.dex */
public class m implements g<ShakeAnimationView> {

    /* renamed from: a, reason: collision with root package name */
    private ShakeAnimationView f2925a;

    /* renamed from: b, reason: collision with root package name */
    private Context f2926b;

    /* renamed from: c, reason: collision with root package name */
    private DynamicBaseWidget f2927c;

    /* renamed from: d, reason: collision with root package name */
    private com.bytedance.sdk.component.adexpress.dynamic.b.g f2928d;

    /* renamed from: e, reason: collision with root package name */
    private String f2929e;

    /* renamed from: f, reason: collision with root package name */
    private int f2930f;

    /* renamed from: g, reason: collision with root package name */
    private int f2931g;

    /* renamed from: h, reason: collision with root package name */
    private int f2932h;

    public m(Context context, DynamicBaseWidget dynamicBaseWidget, com.bytedance.sdk.component.adexpress.dynamic.b.g gVar, String str, int i2, int i3, int i4) {
        this.f2926b = context;
        this.f2927c = dynamicBaseWidget;
        this.f2928d = gVar;
        this.f2929e = str;
        this.f2930f = i2;
        this.f2931g = i3;
        this.f2932h = i4;
        e();
    }

    private void e() {
        if ("16".equals(this.f2929e)) {
            ShakeAnimationView shakeAnimationView = new ShakeAnimationView(this.f2926b, new TTHandShake16(this.f2926b), this.f2930f, this.f2931g, this.f2932h);
            this.f2925a = shakeAnimationView;
            if (shakeAnimationView.getShakeLayout() != null) {
                this.f2925a.getShakeLayout().setOnClickListener((View.OnClickListener) this.f2927c.getDynamicClickListener());
            }
        } else {
            this.f2925a = new ShakeAnimationView(this.f2926b, new TTHandShake(this.f2926b), this.f2930f, this.f2931g, this.f2932h);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = (int) com.bytedance.sdk.component.adexpress.c.e.a(this.f2926b, 80.0f);
        this.f2925a.setLayoutParams(layoutParams);
        this.f2925a.setShakeText(this.f2928d.R());
        this.f2925a.setClipChildren(false);
        this.f2925a.setOnShakeViewListener(new ShakeAnimationView.a() { // from class: com.bytedance.sdk.component.adexpress.dynamic.interact.m.1
        });
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.g
    public void a() {
        this.f2925a.a();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.g
    public void b() {
        this.f2925a.clearAnimation();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.g
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public ShakeAnimationView c() {
        return this.f2925a;
    }
}
