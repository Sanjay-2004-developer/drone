package com.bytedance.sdk.openadsdk.p278n.p279a;

import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;

/* compiled from: PAGVideoMrcTracker.java */
/* renamed from: com.bytedance.sdk.openadsdk.n.a.h */
/* loaded from: classes2.dex */
public class C3154h extends AbstractC3148b {

    /* renamed from: d */
    private int f12997d;

    @Override // com.bytedance.sdk.openadsdk.p278n.p279a.AbstractC3148b
    /* renamed from: f */
    public int mo18161f() {
        return 200;
    }

    public C3154h(Integer num, View view, AbstractC2944q abstractC2944q, int i2) {
        super(num, view, abstractC2944q, 2000, i2);
        this.f12997d = 0;
    }

    @Override // com.bytedance.sdk.openadsdk.p278n.p279a.AbstractC3148b
    /* renamed from: c */
    protected boolean mo18158c() {
        return C3152f.m18181a(this.f12981a.get(), this.f12982b.mo16294aT()) && this.f12997d == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.p278n.p279a.AbstractC3148b
    /* renamed from: d */
    protected void mo18159d() {
        super.mo18159d();
    }

    @Override // com.bytedance.sdk.openadsdk.p278n.p279a.AbstractC3148b
    /* renamed from: a */
    public void mo18153a() {
        if (this.f12997d != 1) {
            return;
        }
        super.mo18153a();
    }

    @Override // com.bytedance.sdk.openadsdk.p278n.p279a.AbstractC3148b
    /* renamed from: b */
    protected void mo18157b(int i2) {
        if (m18164i()) {
            return;
        }
        if (i2 == 6 || i2 == 5) {
            this.f12997d = 0;
            m18163h();
        }
        if (i2 == 3 || i2 == 2) {
            this.f12997d = 2;
            m18163h();
        }
        if (this.f12997d == 1 || i2 != 0) {
            return;
        }
        this.f12997d = 1;
        mo18153a();
    }

    @Override // com.bytedance.sdk.openadsdk.p278n.p279a.AbstractC3148b
    /* renamed from: l */
    public boolean mo18167l() {
        int i2 = this.f12997d;
        boolean z = i2 == 2 || i2 == 0;
        if (z) {
            this.f12983c.set(false);
        }
        return !z || super.mo18167l();
    }
}
