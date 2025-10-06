package com.bytedance.sdk.openadsdk.n.a;

import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.q;

/* compiled from: PAGDisplayMrcTracker.java */
/* loaded from: classes2.dex */
public class c extends b {

    /* renamed from: d, reason: collision with root package name */
    private int f7622d;

    @Override // com.bytedance.sdk.openadsdk.n.a.b
    protected void b(int i2) {
    }

    @Override // com.bytedance.sdk.openadsdk.n.a.b
    public int f() {
        return 100;
    }

    public c(Integer num, View view, q qVar, int i2) {
        super(num, view, qVar, 1000, i2);
        this.f7622d = -1;
        b(view);
    }

    @Override // com.bytedance.sdk.openadsdk.n.a.b
    protected boolean c() {
        if (this.f7613a == null || this.f7613a.get() == null) {
            return false;
        }
        View view = this.f7613a.get();
        if (this.f7622d == -1) {
            b(view);
        }
        return f.a(view, this.f7622d == 1, this.f7614b.aT());
    }

    private void b(View view) {
        if (view != null) {
            int width = view.getWidth();
            int height = view.getHeight();
            if (width <= 0 || height <= 0) {
                return;
            }
            this.f7622d = width * height >= 242500 ? 1 : 0;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.n.a.b
    protected void d() {
        super.d();
    }
}
