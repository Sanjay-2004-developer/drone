package com.bytedance.sdk.openadsdk.p278n.p279a;

import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;

/* compiled from: PAGDisplayMrcTracker.java */
/* renamed from: com.bytedance.sdk.openadsdk.n.a.c */
/* loaded from: classes2.dex */
public class C3149c extends AbstractC3148b {

    /* renamed from: d */
    private int f12990d;

    @Override // com.bytedance.sdk.openadsdk.p278n.p279a.AbstractC3148b
    /* renamed from: b */
    protected void mo18157b(int i2) {
    }

    @Override // com.bytedance.sdk.openadsdk.p278n.p279a.AbstractC3148b
    /* renamed from: f */
    public int mo18161f() {
        return 100;
    }

    public C3149c(Integer num, View view, AbstractC2944q abstractC2944q, int i2) {
        super(num, view, abstractC2944q, 1000, i2);
        this.f12990d = -1;
        m18169b(view);
    }

    @Override // com.bytedance.sdk.openadsdk.p278n.p279a.AbstractC3148b
    /* renamed from: c */
    protected boolean mo18158c() {
        if (this.f12981a == null || this.f12981a.get() == null) {
            return false;
        }
        View view = this.f12981a.get();
        if (this.f12990d == -1) {
            m18169b(view);
        }
        return C3152f.m18182a(view, this.f12990d == 1, this.f12982b.mo16294aT());
    }

    /* renamed from: b */
    private void m18169b(View view) {
        if (view != null) {
            int width = view.getWidth();
            int height = view.getHeight();
            if (width <= 0 || height <= 0) {
                return;
            }
            this.f12990d = width * height >= 242500 ? 1 : 0;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.p278n.p279a.AbstractC3148b
    /* renamed from: d */
    protected void mo18159d() {
        super.mo18159d();
    }
}
