package com.bykv.vk.openvk.component.video.a.b;

import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.util.Collections;
import java.util.List;

/* compiled from: SkipProxySelector.java */
/* loaded from: classes.dex */
class j extends ProxySelector {

    /* renamed from: a, reason: collision with root package name */
    private static final List<Proxy> f1601a = Collections.singletonList(Proxy.NO_PROXY);

    /* renamed from: b, reason: collision with root package name */
    private final ProxySelector f1602b = ProxySelector.getDefault();

    /* renamed from: c, reason: collision with root package name */
    private final String f1603c;

    /* renamed from: d, reason: collision with root package name */
    private final int f1604d;

    private j(String str, int i2) {
        this.f1603c = str;
        this.f1604d = i2;
    }

    @Override // java.net.ProxySelector
    public List<Proxy> select(URI uri) {
        if (uri != null) {
            return (this.f1603c.equalsIgnoreCase(uri.getHost()) && this.f1604d == uri.getPort()) ? f1601a : this.f1602b.select(uri);
        }
        throw new IllegalArgumentException("URI can't be null");
    }

    @Override // java.net.ProxySelector
    public void connectFailed(URI uri, SocketAddress socketAddress, IOException iOException) {
        this.f1602b.connectFailed(uri, socketAddress, iOException);
    }

    static void a(String str, int i2) {
        ProxySelector.setDefault(new j(str, i2));
    }
}
