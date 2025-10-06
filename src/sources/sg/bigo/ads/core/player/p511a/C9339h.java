package sg.bigo.ads.core.player.p511a;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import sg.bigo.ads.common.C9068h;
import sg.bigo.ads.common.p465f.ThreadFactoryC9059b;
import sg.bigo.ads.common.p470k.C9080a;

/* renamed from: sg.bigo.ads.core.player.a.h */
/* loaded from: classes4.dex */
public final class C9339h {

    /* renamed from: a */
    private final ExecutorService f27836a = Executors.newSingleThreadExecutor(new ThreadFactoryC9059b("Ping"));

    /* renamed from: b */
    private final String f27837b;

    /* renamed from: c */
    private final int f27838c;

    /* renamed from: sg.bigo.ads.core.player.a.h$a */
    class a implements Callable<Boolean> {
        private a() {
        }

        /* synthetic */ a(C9339h c9339h, byte b2) {
            this();
        }

        @Override // java.util.concurrent.Callable
        public final /* synthetic */ Boolean call() {
            return Boolean.valueOf(C9339h.this.m31542b());
        }
    }

    C9339h(String str, int i2) {
        this.f27837b = (String) C9068h.m30476a(str);
        this.f27838c = i2;
    }

    /* renamed from: c */
    private List<Proxy> m31539c() {
        ArrayList arrayList = new ArrayList();
        try {
            return ProxySelector.getDefault().select(new URI(m31540d()));
        } catch (URISyntaxException e2) {
            C9080a.m30532a(0, "ProxyCache", "Pinger#getDefaultProxies, error message is : " + e2.toString());
            return arrayList;
        }
    }

    /* renamed from: d */
    private String m31540d() {
        return String.format(Locale.US, "http://%s:%d/%s", this.f27837b, Integer.valueOf(this.f27838c), "ping");
    }

    /* renamed from: a */
    public final boolean m31541a() {
        String str;
        int i2 = 70;
        byte b2 = 0;
        int i3 = 0;
        while (i3 < 3) {
            try {
            } catch (InterruptedException | ExecutionException unused) {
                str = "Error pinging server due to unexpected error";
                C9080a.m30532a(0, "ProxyCache", str);
                i3++;
                i2 *= 2;
            } catch (TimeoutException unused2) {
                str = "Error pinging server (attempt: " + i3 + ", timeout: " + i2 + "). ";
                C9080a.m30532a(0, "ProxyCache", str);
                i3++;
                i2 *= 2;
            }
            if (((Boolean) this.f27836a.submit(new a(this, b2)).get(i2, TimeUnit.MILLISECONDS)).booleanValue()) {
                return true;
            }
            i3++;
            i2 *= 2;
        }
        C9080a.m30532a(0, "ProxyCache", String.format(Locale.US, "Error pinging server (attempts: %d, max timeout: %d). If you see this message, please, report at https://github.com/danikula/AndroidVideoCache/issues/134. Default proxies are: %s", Integer.valueOf(i3), Integer.valueOf(i2 / 2), m31539c()));
        return false;
    }

    /* renamed from: b */
    final boolean m31542b() {
        C9338g c9338g = new C9338g(m31540d());
        try {
            byte[] bytes = "ping ok".getBytes();
            try {
                c9338g.f27833a = c9338g.m31538b();
                if (c9338g.f27833a != null) {
                    c9338g.f27834b = new BufferedInputStream(c9338g.f27833a.getInputStream(), 8192);
                }
            } catch (IOException e2) {
                C9080a.m30532a(0, "ProxyCache", "Error opening connection for " + c9338g.f27835c + " with offset 0, error message is : " + e2.toString());
            }
            byte[] bArr = new byte[bytes.length];
            c9338g.m31536a(bArr);
            boolean equals = Arrays.equals(bytes, bArr);
            C9080a.m30531a(0, 3, "ProxyCache", "Ping response: `" + new String(bArr) + "`, pinged? " + equals);
            return equals;
        } finally {
            c9338g.m31537a();
        }
    }
}
