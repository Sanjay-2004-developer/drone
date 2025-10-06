package com.bytedance.sdk.openadsdk.n.a;

import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.q;

/* compiled from: PAGVideoMrcTracker.java */
/* loaded from: classes2.dex */
public class h extends b {

    /* renamed from: d, reason: collision with root package name */
    private int f7629d;

    @Override // com.bytedance.sdk.openadsdk.n.a.b
    public int f() {
        return 200;
    }

    public h(Integer num, View view, q qVar, int i2) {
        super(num, view, qVar, 2000, i2);
        this.f7629d = 0;
    }

    @Override // com.bytedance.sdk.openadsdk.n.a.b
    protected boolean c() {
        return f.a(this.f7613a.get(), this.f7614b.aT()) && this.f7629d == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.n.a.b
    protected void d() {
        super.d();
    }

    @Override // com.bytedance.sdk.openadsdk.n.a.b
    public void a() {
        if (this.f7629d != 1) {
            return;
        }
        super.a();
    }

    @Override // com.bytedance.sdk.openadsdk.n.a.b
    protected void b(int i2) {
        if (i()) {
            return;
        }
        if (i2 == 6 || i2 == 5) {
            this.f7629d = 0;
            h();
        }
        if (i2 == 3 || i2 == 2) {
            this.f7629d = 2;
            h();
        }
        if (this.f7629d == 1 || i2 != 0) {
            return;
        }
        this.f7629d = 1;
        a();
    }

    @Override // com.bytedance.sdk.openadsdk.n.a.b
    public boolean l() {
        int i2 = this.f7629d;
        boolean z = i2 == 2 || i2 == 0;
        if (z) {
            this.f7615c.set(false);
        }
        return !z || super.l();
    }
}
