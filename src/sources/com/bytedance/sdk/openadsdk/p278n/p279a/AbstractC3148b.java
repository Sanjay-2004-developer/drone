package com.bytedance.sdk.openadsdk.p278n.p279a;

import android.view.View;
import androidx.core.view.InputDeviceCompat;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: PAGBaseMrcTracker.java */
/* renamed from: com.bytedance.sdk.openadsdk.n.a.b */
/* loaded from: classes2.dex */
public abstract class AbstractC3148b {

    /* renamed from: a */
    protected WeakReference<View> f12981a;

    /* renamed from: b */
    protected AbstractC2944q f12982b;

    /* renamed from: c */
    protected final AtomicBoolean f12983c;

    /* renamed from: d */
    private final AtomicLong f12984d;

    /* renamed from: e */
    private final AtomicBoolean f12985e;

    /* renamed from: f */
    private final int f12986f;

    /* renamed from: g */
    private final Integer f12987g;

    /* renamed from: h */
    private volatile boolean f12988h = false;

    /* renamed from: i */
    private final int f12989i;

    /* renamed from: b */
    protected abstract void mo18157b(int i2);

    /* renamed from: c */
    protected abstract boolean mo18158c();

    /* renamed from: f */
    public abstract int mo18161f();

    /* renamed from: a */
    public static AbstractC3148b m18152a(boolean z, Integer num, View view, AbstractC2944q abstractC2944q, int i2) {
        return z ? new C3154h(num, view, abstractC2944q, i2) : new C3149c(num, view, abstractC2944q, i2);
    }

    public AbstractC3148b(Integer num, View view, AbstractC2944q abstractC2944q, int i2, int i3) {
        this.f12987g = num;
        this.f12986f = i2;
        this.f12982b = abstractC2944q;
        this.f12989i = i3;
        m18155a(view);
        this.f12983c = new AtomicBoolean(false);
        this.f12984d = new AtomicLong(-1L);
        this.f12985e = new AtomicBoolean(false);
    }

    /* renamed from: a */
    public void mo18153a() {
        if (this.f12983c.compareAndSet(false, true)) {
            C3153g.m18184a(this);
        }
    }

    /* renamed from: b */
    public int m18156b() {
        if (m18164i()) {
            return 1;
        }
        WeakReference<View> weakReference = this.f12981a;
        View view = weakReference != null ? weakReference.get() : null;
        if (view == null || this.f12988h) {
            return 3;
        }
        if (m18166k().equals(view.getTag(InputDeviceCompat.SOURCE_HDMI))) {
            return m18166k().equals(view.getTag(InputDeviceCompat.SOURCE_HDMI)) && mo18158c() ? 1 : 2;
        }
        m18165j();
        C3151e.m18179b(m18166k());
        return 3;
    }

    /* renamed from: d */
    protected void mo18159d() {
        if (this.f12985e.compareAndSet(false, true)) {
            C3150d.m18170a(this.f12982b, m18160e(), this.f12989i);
        }
    }

    /* renamed from: e */
    protected C3147a m18160e() {
        WeakReference<View> weakReference = this.f12981a;
        if (weakReference == null) {
            return new C3147a(-1, -1, -1.0f);
        }
        View view = weakReference.get();
        if (view == null) {
            return new C3147a(0, 0, 0.0f);
        }
        return new C3147a(view.getWidth(), view.getHeight(), view.getAlpha());
    }

    /* renamed from: g */
    public void m18162g() {
        if (m18164i()) {
            return;
        }
        if (!this.f12983c.get()) {
            m18163h();
        } else if (!this.f12984d.compareAndSet(-1L, System.currentTimeMillis()) && System.currentTimeMillis() - this.f12984d.get() >= this.f12986f) {
            mo18159d();
        }
    }

    /* renamed from: h */
    public void m18163h() {
        this.f12984d.set(-1L);
    }

    /* renamed from: i */
    public boolean m18164i() {
        return this.f12985e.get();
    }

    /* renamed from: j */
    public void m18165j() {
        this.f12988h = true;
        C3153g.m18186b(this);
    }

    /* renamed from: a */
    public void m18154a(int i2) {
        if (i2 == 4) {
            mo18153a();
            return;
        }
        if (i2 == 8) {
            m18168m();
        } else if (i2 == 9) {
            mo18159d();
        } else {
            mo18157b(i2);
        }
    }

    /* renamed from: k */
    public Integer m18166k() {
        return this.f12987g;
    }

    /* renamed from: l */
    public boolean mo18167l() {
        return this.f12983c.get();
    }

    /* renamed from: m */
    public void m18168m() {
        this.f12983c.set(false);
        m18163h();
    }

    /* renamed from: a */
    public void m18155a(View view) {
        if (view != null) {
            view.setTag(InputDeviceCompat.SOURCE_HDMI, m18166k());
        }
        this.f12981a = new WeakReference<>(view);
    }
}
