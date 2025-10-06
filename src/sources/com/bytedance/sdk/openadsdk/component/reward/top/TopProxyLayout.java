package com.bytedance.sdk.openadsdk.component.reward.top;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.utils.C3174i;

/* loaded from: classes2.dex */
public class TopProxyLayout extends View implements InterfaceC2825a<TopProxyLayout> {

    /* renamed from: a */
    private InterfaceC2825a<TopProxyLayout> f10596a;

    @Override // android.view.View
    protected void dispatchDraw(Canvas canvas) {
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
    }

    public TopProxyLayout(Context context) {
        this(context, null);
    }

    public TopProxyLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TopProxyLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        setVisibility(8);
        setWillNotDraw(true);
    }

    public View getITopLayout() {
        Object obj = this.f10596a;
        if (obj instanceof View) {
            return (View) obj;
        }
        return null;
    }

    /* renamed from: a */
    public TopProxyLayout m15266a(boolean z, AbstractC2944q abstractC2944q) {
        TopLayoutDislike2 m15258a = new TopLayoutDislike2(getContext()).m15258a(z, abstractC2944q);
        this.f10596a = m15258a;
        ViewParent parent = getParent();
        if (parent != null && (parent instanceof ViewGroup)) {
            m15265a(m15258a, (ViewGroup) parent);
        }
        return this;
    }

    /* renamed from: a */
    private void m15265a(View view, ViewGroup viewGroup) {
        int indexOfChild = viewGroup.indexOfChild(this);
        viewGroup.removeViewInLayout(this);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            viewGroup.addView(view, indexOfChild, layoutParams);
        } else {
            viewGroup.addView(view, indexOfChild);
        }
        if (view != null) {
            view.setId(C3174i.f13183bs);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i2, int i3) {
        setMeasuredDimension(0, 0);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.InterfaceC2825a
    public void setShowSkip(boolean z) {
        InterfaceC2825a<TopProxyLayout> interfaceC2825a = this.f10596a;
        if (interfaceC2825a != null) {
            interfaceC2825a.setShowSkip(z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.InterfaceC2825a
    public void setSkipEnable(boolean z) {
        InterfaceC2825a<TopProxyLayout> interfaceC2825a = this.f10596a;
        if (interfaceC2825a != null) {
            interfaceC2825a.setSkipEnable(z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.InterfaceC2825a
    /* renamed from: c */
    public void mo15262c() {
        InterfaceC2825a<TopProxyLayout> interfaceC2825a = this.f10596a;
        if (interfaceC2825a != null) {
            interfaceC2825a.mo15262c();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.InterfaceC2825a
    public void setSkipText(CharSequence charSequence) {
        InterfaceC2825a<TopProxyLayout> interfaceC2825a = this.f10596a;
        if (interfaceC2825a != null) {
            interfaceC2825a.setSkipText(charSequence);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.InterfaceC2825a
    /* renamed from: d */
    public void mo15263d() {
        InterfaceC2825a<TopProxyLayout> interfaceC2825a = this.f10596a;
        if (interfaceC2825a != null) {
            interfaceC2825a.mo15263d();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.InterfaceC2825a
    /* renamed from: e */
    public void mo15264e() {
        InterfaceC2825a<TopProxyLayout> interfaceC2825a = this.f10596a;
        if (interfaceC2825a != null) {
            interfaceC2825a.mo15264e();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.InterfaceC2825a
    public void setShowSound(boolean z) {
        InterfaceC2825a<TopProxyLayout> interfaceC2825a = this.f10596a;
        if (interfaceC2825a != null) {
            interfaceC2825a.setShowSound(z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.InterfaceC2825a
    public void setSoundMute(boolean z) {
        InterfaceC2825a<TopProxyLayout> interfaceC2825a = this.f10596a;
        if (interfaceC2825a != null) {
            interfaceC2825a.setSoundMute(z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.InterfaceC2825a
    /* renamed from: a */
    public void mo15260a(CharSequence charSequence, CharSequence charSequence2) {
        InterfaceC2825a<TopProxyLayout> interfaceC2825a = this.f10596a;
        if (interfaceC2825a != null) {
            interfaceC2825a.mo15260a(charSequence, charSequence2);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.InterfaceC2825a
    public void setShowDislike(boolean z) {
        InterfaceC2825a<TopProxyLayout> interfaceC2825a = this.f10596a;
        if (interfaceC2825a != null) {
            interfaceC2825a.setShowDislike(z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.InterfaceC2825a
    public void setListener(InterfaceC2826b interfaceC2826b) {
        InterfaceC2825a<TopProxyLayout> interfaceC2825a = this.f10596a;
        if (interfaceC2825a != null) {
            interfaceC2825a.setListener(interfaceC2826b);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.InterfaceC2825a
    /* renamed from: a */
    public void mo15259a() {
        InterfaceC2825a<TopProxyLayout> interfaceC2825a = this.f10596a;
        if (interfaceC2825a != null) {
            interfaceC2825a.mo15259a();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.InterfaceC2825a
    /* renamed from: b */
    public void mo15261b() {
        InterfaceC2825a<TopProxyLayout> interfaceC2825a = this.f10596a;
        if (interfaceC2825a != null) {
            interfaceC2825a.mo15261b();
        }
    }
}
