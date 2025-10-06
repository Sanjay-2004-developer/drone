package sg.bigo.ads.core.player.a;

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

/* loaded from: classes4.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    private final ExecutorService f19950a = Executors.newSingleThreadExecutor(new sg.bigo.ads.common.f.b("Ping"));

    /* renamed from: b, reason: collision with root package name */
    private final String f19951b;

    /* renamed from: c, reason: collision with root package name */
    private final int f19952c;

    class a implements Callable<Boolean> {
        private a() {
        }

        /* synthetic */ a(h hVar, byte b2) {
            this();
        }

        @Override // java.util.concurrent.Callable
        public final /* synthetic */ Boolean call() {
            return Boolean.valueOf(h.this.b());
        }
    }

    h(String str, int i2) {
        this.f19951b = (String) sg.bigo.ads.common.h.a(str);
        this.f19952c = i2;
    }

    private List<Proxy> c() {
        ArrayList arrayList = new ArrayList();
        try {
            return ProxySelector.getDefault().select(new URI(d()));
        } catch (URISyntaxException e2) {
            sg.bigo.ads.common.k.a.a(0, "ProxyCache", "Pinger#getDefaultProxies, error message is : " + e2.toString());
            return arrayList;
        }
    }

    private String d() {
        return String.format(Locale.US, "http://%s:%d/%s", this.f19951b, Integer.valueOf(this.f19952c), "ping");
    }

    public final boolean a() {
        String str;
        int i2 = 70;
        byte b2 = 0;
        int i3 = 0;
        while (i3 < 3) {
            try {
            } catch (InterruptedException | ExecutionException unused) {
                str = "Error pinging server due to unexpected error";
                sg.bigo.ads.common.k.a.a(0, "ProxyCache", str);
                i3++;
                i2 *= 2;
            } catch (TimeoutException unused2) {
                str = "Error pinging server (attempt: " + i3 + ", timeout: " + i2 + "). ";
                sg.bigo.ads.common.k.a.a(0, "ProxyCache", str);
                i3++;
                i2 *= 2;
            }
            if (((Boolean) this.f19950a.submit(new a(this, b2)).get(i2, TimeUnit.MILLISECONDS)).booleanValue()) {
                return true;
            }
            i3++;
            i2 *= 2;
        }
        sg.bigo.ads.common.k.a.a(0, "ProxyCache", String.format(Locale.US, "Error pinging server (attempts: %d, max timeout: %d). If you see this message, please, report at https://github.com/danikula/AndroidVideoCache/issues/134. Default proxies are: %s", Integer.valueOf(i3), Integer.valueOf(i2 / 2), c()));
        return false;
    }

    final boolean b() {
        g gVar = new g(d());
        try {
            byte[] bytes = "ping ok".getBytes();
            try {
                gVar.f19947a = gVar.b();
                if (gVar.f19947a != null) {
                    gVar.f19948b = new BufferedInputStream(gVar.f19947a.getInputStream(), 8192);
                }
            } catch (IOException e2) {
                sg.bigo.ads.common.k.a.a(0, "ProxyCache", "Error opening connection for " + gVar.f19949c + " with offset 0, error message is : " + e2.toString());
            }
            byte[] bArr = new byte[bytes.length];
            gVar.a(bArr);
            boolean equals = Arrays.equals(bytes, bArr);
            sg.bigo.ads.common.k.a.a(0, 3, "ProxyCache", "Ping response: `" + new String(bArr) + "`, pinged? " + equals);
            return equals;
        } finally {
            gVar.a();
        }
    }
}
