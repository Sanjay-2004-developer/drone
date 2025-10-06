package sg.bigo.ads.core.player.a;

import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes4.dex */
final class f extends ProxySelector {

    /* renamed from: a, reason: collision with root package name */
    private static final List<Proxy> f19943a = Arrays.asList(Proxy.NO_PROXY);

    /* renamed from: b, reason: collision with root package name */
    private final ProxySelector f19944b;

    /* renamed from: c, reason: collision with root package name */
    private final String f19945c;

    /* renamed from: d, reason: collision with root package name */
    private final int f19946d;

    private f(ProxySelector proxySelector, String str, int i2) {
        this.f19944b = (ProxySelector) sg.bigo.ads.common.h.a(proxySelector);
        this.f19945c = (String) sg.bigo.ads.common.h.a(str);
        this.f19946d = i2;
    }

    static void a(String str, int i2) {
        ProxySelector.setDefault(new f(ProxySelector.getDefault(), str, i2));
    }

    @Override // java.net.ProxySelector
    public final void connectFailed(URI uri, SocketAddress socketAddress, IOException iOException) {
        this.f19944b.connectFailed(uri, socketAddress, iOException);
    }

    @Override // java.net.ProxySelector
    public final List<Proxy> select(URI uri) {
        return this.f19945c.equals(uri.getHost()) && this.f19946d == uri.getPort() ? f19943a : this.f19944b.select(uri);
    }
}
