package com.mbridge.msdk.video.signal.factory;

import com.mbridge.msdk.video.signal.a.d;
import com.mbridge.msdk.video.signal.a.g;
import com.mbridge.msdk.video.signal.c;
import com.mbridge.msdk.video.signal.e;
import com.mbridge.msdk.video.signal.f;
import com.mbridge.msdk.video.signal.h;
import com.mbridge.msdk.video.signal.i;

/* compiled from: DefaultJSFactory.java */
/* loaded from: classes4.dex */
public class a implements IJSFactory {

    /* renamed from: a, reason: collision with root package name */
    protected com.mbridge.msdk.video.signal.a f16806a;

    /* renamed from: b, reason: collision with root package name */
    protected c f16807b;

    /* renamed from: c, reason: collision with root package name */
    protected i f16808c;

    /* renamed from: d, reason: collision with root package name */
    protected f f16809d;

    /* renamed from: e, reason: collision with root package name */
    protected e f16810e;

    /* renamed from: f, reason: collision with root package name */
    protected h f16811f;

    /* renamed from: g, reason: collision with root package name */
    protected com.mbridge.msdk.video.signal.b f16812g;

    @Override // com.mbridge.msdk.video.signal.factory.IJSFactory
    public com.mbridge.msdk.video.signal.a getActivityProxy() {
        if (this.f16806a == null) {
            this.f16806a = new com.mbridge.msdk.video.signal.a.a();
        }
        return this.f16806a;
    }

    @Override // com.mbridge.msdk.video.signal.factory.IJSFactory
    public c getJSCommon() {
        if (this.f16807b == null) {
            this.f16807b = new com.mbridge.msdk.video.signal.a.c();
        }
        return this.f16807b;
    }

    @Override // com.mbridge.msdk.video.signal.factory.IJSFactory
    public i getJSVideoModule() {
        if (this.f16808c == null) {
            this.f16808c = new g();
        }
        return this.f16808c;
    }

    @Override // com.mbridge.msdk.video.signal.factory.IJSFactory
    public f getJSNotifyProxy() {
        if (this.f16809d == null) {
            this.f16809d = new com.mbridge.msdk.video.signal.a.e();
        }
        return this.f16809d;
    }

    @Override // com.mbridge.msdk.video.signal.factory.IJSFactory
    public e getJSContainerModule() {
        if (this.f16810e == null) {
            this.f16810e = new d();
        }
        return this.f16810e;
    }

    @Override // com.mbridge.msdk.video.signal.factory.IJSFactory
    public h getIJSRewardVideoV1() {
        if (this.f16811f == null) {
            this.f16811f = new com.mbridge.msdk.video.signal.a.f();
        }
        return this.f16811f;
    }

    @Override // com.mbridge.msdk.video.signal.factory.IJSFactory
    public com.mbridge.msdk.video.signal.b getJSBTModule() {
        if (this.f16812g == null) {
            this.f16812g = new com.mbridge.msdk.video.signal.a.b();
        }
        return this.f16812g;
    }
}
