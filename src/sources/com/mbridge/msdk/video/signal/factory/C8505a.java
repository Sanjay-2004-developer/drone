package com.mbridge.msdk.video.signal.factory;

import com.mbridge.msdk.video.signal.InterfaceC8394a;
import com.mbridge.msdk.video.signal.InterfaceC8409b;
import com.mbridge.msdk.video.signal.InterfaceC8410c;
import com.mbridge.msdk.video.signal.InterfaceC8503e;
import com.mbridge.msdk.video.signal.InterfaceC8504f;
import com.mbridge.msdk.video.signal.InterfaceC8508h;
import com.mbridge.msdk.video.signal.InterfaceC8509i;
import com.mbridge.msdk.video.signal.p419a.C8395a;
import com.mbridge.msdk.video.signal.p419a.C8396b;
import com.mbridge.msdk.video.signal.p419a.C8397c;
import com.mbridge.msdk.video.signal.p419a.C8398d;
import com.mbridge.msdk.video.signal.p419a.C8399e;
import com.mbridge.msdk.video.signal.p419a.C8400f;
import com.mbridge.msdk.video.signal.p419a.C8401g;

/* compiled from: DefaultJSFactory.java */
/* renamed from: com.mbridge.msdk.video.signal.factory.a */
/* loaded from: classes4.dex */
public class C8505a implements IJSFactory {

    /* renamed from: a */
    protected InterfaceC8394a f24312a;

    /* renamed from: b */
    protected InterfaceC8410c f24313b;

    /* renamed from: c */
    protected InterfaceC8509i f24314c;

    /* renamed from: d */
    protected InterfaceC8504f f24315d;

    /* renamed from: e */
    protected InterfaceC8503e f24316e;

    /* renamed from: f */
    protected InterfaceC8508h f24317f;

    /* renamed from: g */
    protected InterfaceC8409b f24318g;

    @Override // com.mbridge.msdk.video.signal.factory.IJSFactory
    public InterfaceC8394a getActivityProxy() {
        if (this.f24312a == null) {
            this.f24312a = new C8395a();
        }
        return this.f24312a;
    }

    @Override // com.mbridge.msdk.video.signal.factory.IJSFactory
    public InterfaceC8410c getJSCommon() {
        if (this.f24313b == null) {
            this.f24313b = new C8397c();
        }
        return this.f24313b;
    }

    @Override // com.mbridge.msdk.video.signal.factory.IJSFactory
    public InterfaceC8509i getJSVideoModule() {
        if (this.f24314c == null) {
            this.f24314c = new C8401g();
        }
        return this.f24314c;
    }

    @Override // com.mbridge.msdk.video.signal.factory.IJSFactory
    public InterfaceC8504f getJSNotifyProxy() {
        if (this.f24315d == null) {
            this.f24315d = new C8399e();
        }
        return this.f24315d;
    }

    @Override // com.mbridge.msdk.video.signal.factory.IJSFactory
    public InterfaceC8503e getJSContainerModule() {
        if (this.f24316e == null) {
            this.f24316e = new C8398d();
        }
        return this.f24316e;
    }

    @Override // com.mbridge.msdk.video.signal.factory.IJSFactory
    public InterfaceC8508h getIJSRewardVideoV1() {
        if (this.f24317f == null) {
            this.f24317f = new C8400f();
        }
        return this.f24317f;
    }

    @Override // com.mbridge.msdk.video.signal.factory.IJSFactory
    public InterfaceC8409b getJSBTModule() {
        if (this.f24318g == null) {
            this.f24318g = new C8396b();
        }
        return this.f24318g;
    }
}
