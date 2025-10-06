package com.bytedance.sdk.openadsdk.component.reward.b;

import android.widget.FrameLayout;
import com.bytedance.sdk.component.utils.x;
import com.bytedance.sdk.openadsdk.component.reward.a.j;
import com.bytedance.sdk.openadsdk.component.reward.a.l;
import com.bytedance.sdk.openadsdk.component.reward.a.m;
import com.bytedance.sdk.openadsdk.component.reward.view.FullRewardExpressView;
import com.bytedance.sdk.openadsdk.core.model.o;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.model.t;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;

/* compiled from: BaseRewardFullAdType.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    protected com.bytedance.sdk.openadsdk.component.reward.a.a f5420a;

    /* renamed from: b, reason: collision with root package name */
    protected q f5421b;

    /* renamed from: c, reason: collision with root package name */
    protected int f5422c;

    /* renamed from: d, reason: collision with root package name */
    protected int f5423d;

    /* renamed from: e, reason: collision with root package name */
    protected final l f5424e;

    /* renamed from: f, reason: collision with root package name */
    protected final com.bytedance.sdk.openadsdk.component.reward.view.e f5425f;

    /* renamed from: g, reason: collision with root package name */
    protected final m f5426g;

    /* renamed from: h, reason: collision with root package name */
    protected final j f5427h;

    /* renamed from: i, reason: collision with root package name */
    protected com.bytedance.sdk.openadsdk.core.video.c.b f5428i;

    /* renamed from: j, reason: collision with root package name */
    protected x f5429j;

    public a(com.bytedance.sdk.openadsdk.component.reward.a.a aVar) {
        this.f5420a = aVar;
        this.f5421b = aVar.f5216a;
        this.f5422c = aVar.f5227l;
        this.f5423d = aVar.f5228m;
        this.f5424e = aVar.G;
        this.f5425f = aVar.T;
        this.f5426g = aVar.Q;
        this.f5427h = aVar.R;
    }

    public void a(com.bytedance.sdk.openadsdk.core.video.c.b bVar, x xVar) {
        this.f5428i = bVar;
        this.f5429j = xVar;
    }

    public boolean a() {
        return this.f5420a.f5216a.at() || this.f5420a.f5216a.ad() == 15 || this.f5420a.f5216a.ad() == 5 || this.f5420a.f5216a.ad() == 50;
    }

    public void a(boolean z) {
        if (this.f5420a.u.get()) {
            return;
        }
        q qVar = this.f5421b;
        if (qVar != null && qVar.bd()) {
            this.f5427h.c(false);
            this.f5427h.a(true);
            this.f5420a.T.c(8);
            this.f5420a.T.d(8);
            return;
        }
        if (!z) {
            this.f5427h.c(false);
            this.f5427h.a(false);
            this.f5427h.d(false);
            this.f5420a.T.f(8);
        } else {
            this.f5427h.a(this.f5420a.f5216a.an());
            if (t.k(this.f5420a.f5216a) || a()) {
                this.f5427h.c(true);
            }
            if (a() || ((this instanceof g) && this.f5420a.V.p())) {
                this.f5427h.d(true);
            } else {
                this.f5427h.f();
                this.f5420a.T.f(0);
            }
        }
        if (!z) {
            this.f5420a.T.c(4);
            this.f5420a.T.d(8);
        } else if (this.f5420a.f5226k != FullRewardExpressView.f5676a || !a()) {
            this.f5420a.T.c(8);
            this.f5420a.T.d(8);
        } else {
            this.f5420a.T.c(0);
            this.f5420a.T.d(0);
        }
    }

    public boolean b() {
        if (!o.b(this.f5420a.f5216a) || !this.f5420a.D.get()) {
            return (this.f5420a.u.get() || this.f5420a.v.get() || t.k(this.f5420a.f5216a)) ? false : true;
        }
        FrameLayout f2 = this.f5420a.T.f();
        f2.setVisibility(4);
        f2.setVisibility(0);
        return false;
    }

    protected void c() {
        if (t.b(this.f5420a.f5216a) && DeviceUtils.f() == 0) {
            this.f5420a.f5219d = true;
        }
        this.f5420a.R.b(this.f5420a.f5219d);
    }
}
