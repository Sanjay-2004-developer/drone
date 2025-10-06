package sg.bigo.ads.core.player.p511a;

import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.util.Arrays;
import java.util.List;
import sg.bigo.ads.common.C9068h;

/* renamed from: sg.bigo.ads.core.player.a.f */
/* loaded from: classes4.dex */
final class C9337f extends ProxySelector {

    /* renamed from: a */
    private static final List<Proxy> f27829a = Arrays.asList(Proxy.NO_PROXY);

    /* renamed from: b */
    private final ProxySelector f27830b;

    /* renamed from: c */
    private final String f27831c;

    /* renamed from: d */
    private final int f27832d;

    private C9337f(ProxySelector proxySelector, String str, int i2) {
        this.f27830b = (ProxySelector) C9068h.m30476a(proxySelector);
        this.f27831c = (String) C9068h.m30476a(str);
        this.f27832d = i2;
    }

    /* renamed from: a */
    static void m31535a(String str, int i2) {
        ProxySelector.setDefault(new C9337f(ProxySelector.getDefault(), str, i2));
    }

    @Override // java.net.ProxySelector
    public final void connectFailed(URI uri, SocketAddress socketAddress, IOException iOException) {
        this.f27830b.connectFailed(uri, socketAddress, iOException);
    }

    @Override // java.net.ProxySelector
    public final List<Proxy> select(URI uri) {
        return this.f27831c.equals(uri.getHost()) && this.f27832d == uri.getPort() ? f27829a : this.f27830b.select(uri);
    }
}
