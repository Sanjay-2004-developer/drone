package com.bytedance.sdk.openadsdk.core;

import com.bytedance.sdk.openadsdk.apiImpl.p218b.InterfaceC2671b;
import com.bytedance.sdk.openadsdk.apiImpl.p219c.InterfaceC2673b;
import com.bytedance.sdk.openadsdk.apiImpl.p220d.InterfaceC2674a;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.model.C2928a;

/* compiled from: SingleAppData.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.s */
/* loaded from: classes2.dex */
public class C2989s {

    /* renamed from: a */
    private static C2989s f11833a;

    /* renamed from: b */
    private C2928a f11834b;

    /* renamed from: c */
    private AbstractC2944q f11835c;

    /* renamed from: d */
    private InterfaceC2674a f11836d;

    /* renamed from: e */
    private InterfaceC2671b f11837e;

    /* renamed from: f */
    private InterfaceC2673b f11838f;

    private C2989s() {
    }

    /* renamed from: a */
    public static C2989s m16792a() {
        if (f11833a == null) {
            f11833a = new C2989s();
        }
        return f11833a;
    }

    /* renamed from: b */
    public AbstractC2944q m16798b() {
        return this.f11835c;
    }

    /* renamed from: a */
    public void m16797a(AbstractC2944q abstractC2944q) {
        this.f11835c = abstractC2944q;
    }

    /* renamed from: c */
    public InterfaceC2674a m16799c() {
        return this.f11836d;
    }

    /* renamed from: d */
    public InterfaceC2671b m16800d() {
        return this.f11837e;
    }

    /* renamed from: e */
    public InterfaceC2673b m16801e() {
        return this.f11838f;
    }

    /* renamed from: a */
    public void m16793a(InterfaceC2671b interfaceC2671b) {
        this.f11837e = interfaceC2671b;
    }

    /* renamed from: a */
    public void m16795a(InterfaceC2674a interfaceC2674a) {
        this.f11836d = interfaceC2674a;
    }

    /* renamed from: a */
    public void m16794a(InterfaceC2673b interfaceC2673b) {
        this.f11838f = interfaceC2673b;
    }

    /* renamed from: f */
    public void m16802f() {
        this.f11835c = null;
        this.f11834b = null;
        this.f11836d = null;
        this.f11837e = null;
        this.f11838f = null;
    }

    /* renamed from: g */
    public C2928a m16803g() {
        return this.f11834b;
    }

    /* renamed from: a */
    public void m16796a(C2928a c2928a) {
        this.f11834b = c2928a;
    }
}
