package com.bytedance.sdk.component.adexpress.dynamic.interact;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2205g;
import com.bytedance.sdk.component.adexpress.p165c.C2170e;
import com.bytedance.sdk.component.adexpress.widget.SlideUpView;

/* compiled from: SlideUpInteract.java */
/* renamed from: com.bytedance.sdk.component.adexpress.dynamic.interact.p */
/* loaded from: classes2.dex */
public class C2274p<E extends SlideUpView> implements InterfaceC2265g<E> {

    /* renamed from: a */
    protected SlideUpView f7584a;

    /* renamed from: b */
    protected Context f7585b;

    /* renamed from: c */
    protected DynamicBaseWidget f7586c;

    /* renamed from: d */
    protected C2205g f7587d;

    /* renamed from: e */
    protected int f7588e;

    public C2274p(Context context, DynamicBaseWidget dynamicBaseWidget, C2205g c2205g, int i2) {
        this.f7588e = i2;
        this.f7585b = context;
        this.f7586c = dynamicBaseWidget;
        this.f7587d = c2205g;
        mo12122d();
    }

    public C2274p(Context context, DynamicBaseWidget dynamicBaseWidget, C2205g c2205g) {
        this(context, dynamicBaseWidget, c2205g, 0);
    }

    /* renamed from: d */
    protected void mo12122d() {
        this.f7584a = new SlideUpView(this.f7585b, this.f7587d.m11893K());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int) C2170e.m11558a(this.f7585b, 200.0f));
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = (int) C2170e.m11558a(this.f7585b, 100 - this.f7588e);
        this.f7584a.setLayoutParams(layoutParams);
        try {
            this.f7584a.setGuideText(this.f7587d.m11900R());
        } catch (Throwable unused) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.InterfaceC2265g
    /* renamed from: a */
    public void mo12112a() {
        this.f7584a.mo12183a();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.InterfaceC2265g
    /* renamed from: b */
    public void mo12113b() {
        this.f7584a.mo12185b();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.InterfaceC2265g
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public E mo12114c() {
        return (E) this.f7584a;
    }
}
