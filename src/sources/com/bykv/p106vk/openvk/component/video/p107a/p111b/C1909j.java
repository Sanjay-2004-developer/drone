package com.bykv.p106vk.openvk.component.video.p107a.p111b;

import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.util.Collections;
import java.util.List;

/* compiled from: SkipProxySelector.java */
/* renamed from: com.bykv.vk.openvk.component.video.a.b.j */
/* loaded from: classes.dex */
class C1909j extends ProxySelector {

    /* renamed from: a */
    private static final List<Proxy> f6044a = Collections.singletonList(Proxy.NO_PROXY);

    /* renamed from: b */
    private final ProxySelector f6045b = ProxySelector.getDefault();

    /* renamed from: c */
    private final String f6046c;

    /* renamed from: d */
    private final int f6047d;

    private C1909j(String str, int i2) {
        this.f6046c = str;
        this.f6047d = i2;
    }

    @Override // java.net.ProxySelector
    public List<Proxy> select(URI uri) {
        if (uri != null) {
            return (this.f6046c.equalsIgnoreCase(uri.getHost()) && this.f6047d == uri.getPort()) ? f6044a : this.f6045b.select(uri);
        }
        throw new IllegalArgumentException("URI can't be null");
    }

    @Override // java.net.ProxySelector
    public void connectFailed(URI uri, SocketAddress socketAddress, IOException iOException) {
        this.f6045b.connectFailed(uri, socketAddress, iOException);
    }

    /* renamed from: a */
    static void m10344a(String str, int i2) {
        ProxySelector.setDefault(new C1909j(str, i2));
    }
}
