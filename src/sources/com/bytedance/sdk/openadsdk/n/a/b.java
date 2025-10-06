package com.bytedance.sdk.openadsdk.n.a;

import android.view.View;
import androidx.core.view.InputDeviceCompat;
import com.bytedance.sdk.openadsdk.core.model.q;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: PAGBaseMrcTracker.java */
/* loaded from: classes2.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    protected WeakReference<View> f7613a;

    /* renamed from: b, reason: collision with root package name */
    protected q f7614b;

    /* renamed from: c, reason: collision with root package name */
    protected final AtomicBoolean f7615c;

    /* renamed from: d, reason: collision with root package name */
    private final AtomicLong f7616d;

    /* renamed from: e, reason: collision with root package name */
    private final AtomicBoolean f7617e;

    /* renamed from: f, reason: collision with root package name */
    private final int f7618f;

    /* renamed from: g, reason: collision with root package name */
    private final Integer f7619g;

    /* renamed from: h, reason: collision with root package name */
    private volatile boolean f7620h = false;

    /* renamed from: i, reason: collision with root package name */
    private final int f7621i;

    protected abstract void b(int i2);

    protected abstract boolean c();

    public abstract int f();

    public static b a(boolean z, Integer num, View view, q qVar, int i2) {
        return z ? new h(num, view, qVar, i2) : new c(num, view, qVar, i2);
    }

    public b(Integer num, View view, q qVar, int i2, int i3) {
        this.f7619g = num;
        this.f7618f = i2;
        this.f7614b = qVar;
        this.f7621i = i3;
        a(view);
        this.f7615c = new AtomicBoolean(false);
        this.f7616d = new AtomicLong(-1L);
        this.f7617e = new AtomicBoolean(false);
    }

    public void a() {
        if (this.f7615c.compareAndSet(false, true)) {
            g.a(this);
        }
    }

    public int b() {
        if (i()) {
            return 1;
        }
        WeakReference<View> weakReference = this.f7613a;
        View view = weakReference != null ? weakReference.get() : null;
        if (view == null || this.f7620h) {
            return 3;
        }
        if (k().equals(view.getTag(InputDeviceCompat.SOURCE_HDMI))) {
            return k().equals(view.getTag(InputDeviceCompat.SOURCE_HDMI)) && c() ? 1 : 2;
        }
        j();
        e.b(k());
        return 3;
    }

    protected void d() {
        if (this.f7617e.compareAndSet(false, true)) {
            d.a(this.f7614b, e(), this.f7621i);
        }
    }

    protected a e() {
        WeakReference<View> weakReference = this.f7613a;
        if (weakReference == null) {
            return new a(-1, -1, -1.0f);
        }
        View view = weakReference.get();
        if (view == null) {
            return new a(0, 0, 0.0f);
        }
        return new a(view.getWidth(), view.getHeight(), view.getAlpha());
    }

    public void g() {
        if (i()) {
            return;
        }
        if (!this.f7615c.get()) {
            h();
        } else if (!this.f7616d.compareAndSet(-1L, System.currentTimeMillis()) && System.currentTimeMillis() - this.f7616d.get() >= this.f7618f) {
            d();
        }
    }

    public void h() {
        this.f7616d.set(-1L);
    }

    public boolean i() {
        return this.f7617e.get();
    }

    public void j() {
        this.f7620h = true;
        g.b(this);
    }

    public void a(int i2) {
        if (i2 == 4) {
            a();
            return;
        }
        if (i2 == 8) {
            m();
        } else if (i2 == 9) {
            d();
        } else {
            b(i2);
        }
    }

    public Integer k() {
        return this.f7619g;
    }

    public boolean l() {
        return this.f7615c.get();
    }

    public void m() {
        this.f7615c.set(false);
        h();
    }

    public void a(View view) {
        if (view != null) {
            view.setTag(InputDeviceCompat.SOURCE_HDMI, k());
        }
        this.f7613a = new WeakReference<>(view);
    }
}
