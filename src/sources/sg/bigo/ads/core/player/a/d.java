package sg.bigo.ads.core.player.a;

import android.os.SystemClock;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import androidx.work.PeriodicWorkRequest;
import com.mbridge.msdk.interstitial.view.MBInterstitialActivity;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import sg.bigo.ads.common.utils.q;

/* loaded from: classes4.dex */
public final class d {

    /* renamed from: b, reason: collision with root package name */
    ServerSocket f19925b;

    /* renamed from: c, reason: collision with root package name */
    public int f19926c;

    /* renamed from: d, reason: collision with root package name */
    public h f19927d;

    /* renamed from: g, reason: collision with root package name */
    private Thread f19930g;

    /* renamed from: e, reason: collision with root package name */
    private final Object f19928e = new Object();

    /* renamed from: a, reason: collision with root package name */
    final ExecutorService f19924a = new ThreadPoolExecutor(0, 3, 10, TimeUnit.SECONDS, new LinkedBlockingQueue(), new sg.bigo.ads.common.f.b("Play"));

    /* renamed from: f, reason: collision with root package name */
    private final Map<String, e> f19929f = new ConcurrentHashMap();

    final class a implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        private final Socket f19932b;

        public a(Socket socket) {
            this.f19932b = socket;
        }

        @Override // java.lang.Runnable
        public final void run() {
            e eVar;
            long j2;
            StringBuilder sb;
            String str;
            String str2;
            StringBuilder sb2;
            String str3;
            d dVar = d.this;
            Socket socket = this.f19932b;
            try {
                try {
                    try {
                        sg.bigo.ads.core.player.a.b a2 = sg.bigo.ads.core.player.a.b.a(socket.getInputStream());
                        if (a2 == null) {
                            d.a(socket);
                            sg.bigo.ads.common.k.a.a(0, 3, "ProxyCache", "Opened connections: " + dVar.a());
                            return;
                        }
                        sg.bigo.ads.common.k.a.a(0, 3, "ProxyCache", "Request to cache proxy:request=".concat(String.valueOf(a2)));
                        String g2 = q.g(a2.f19920a);
                        if ("ping".equals(g2)) {
                            try {
                                OutputStream outputStream = socket.getOutputStream();
                                outputStream.write("HTTP/1.1 200 OK\n\n".getBytes());
                                outputStream.write("ping ok".getBytes());
                            } catch (IOException e2) {
                                sg.bigo.ads.common.k.a.a(0, "ProxyCache", "Pinger#responseToPing, error message is : " + e2.toString());
                            }
                        } else if (!TextUtils.isEmpty(g2)) {
                            final e a3 = dVar.a(g2);
                            if (a3.a()) {
                                try {
                                    if (SystemClock.elapsedRealtime() - a3.f19939e > PeriodicWorkRequest.MIN_PERIODIC_FLEX_MILLIS) {
                                        int andSet = a3.f19940f.getAndSet(0);
                                        a3.f19939e = SystemClock.elapsedRealtime();
                                        sg.bigo.ads.common.k.a.a(0, 3, "ProxyCache", "reset resetRetryCount=".concat(String.valueOf(andSet)));
                                    }
                                    a3.f19935a.incrementAndGet();
                                    if (a3.f19937c != null) {
                                        if (!(a3.f19937c.f18405i == 1) && !a3.f19937c.b() && SystemClock.elapsedRealtime() - a3.f19938d > MBInterstitialActivity.WEB_LOAD_TIME && a3.f19940f.getAndIncrement() < 3) {
                                            sg.bigo.ads.common.k.a.a(0, 3, "ProxyCache", "keepDownloadTaskAlive retryCount=" + a3.f19940f.get());
                                            a3.f19938d = SystemClock.elapsedRealtime();
                                            sg.bigo.ads.common.f.c.a(1, new Runnable() { // from class: sg.bigo.ads.core.player.a.e.1
                                                AnonymousClass1() {
                                                }

                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    sg.bigo.ads.core.player.a.a().f19906e.a(e.this.f19937c, true);
                                                }
                                            });
                                        }
                                    }
                                    c cVar = a3.f19936b;
                                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(socket.getOutputStream());
                                    String g3 = q.g(a2.f19920a);
                                    MimeTypeMap singleton = MimeTypeMap.getSingleton();
                                    String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(g3);
                                    String mimeTypeFromExtension = TextUtils.isEmpty(fileExtensionFromUrl) ? null : singleton.getMimeTypeFromExtension(fileExtensionFromUrl);
                                    boolean z = !TextUtils.isEmpty(mimeTypeFromExtension);
                                    long a4 = cVar.f19923a.c() ? cVar.f19923a.a() : cVar.f19923a.f19916b.f18404h;
                                    boolean z2 = a4 >= 0;
                                    if (a2.f19922c) {
                                        eVar = a3;
                                        try {
                                            j2 = a4 - a2.f19921b;
                                        } catch (Throwable th) {
                                            th = th;
                                            eVar.b();
                                            throw th;
                                        }
                                    } else {
                                        eVar = a3;
                                        j2 = a4;
                                    }
                                    boolean z3 = z2 && a2.f19922c;
                                    StringBuilder sb3 = new StringBuilder();
                                    sb3.append(a2.f19922c ? "HTTP/1.1 206 PARTIAL CONTENT\n" : "HTTP/1.1 200 OK\n");
                                    sb3.append("Accept-Ranges: bytes\n");
                                    if (z2) {
                                        str = "";
                                        Object[] objArr = {Long.valueOf(j2)};
                                        sb = sb3;
                                        str2 = c.a("Content-Length: %d\n", objArr);
                                    } else {
                                        sb = sb3;
                                        str = "";
                                        str2 = str;
                                    }
                                    sb.append(str2);
                                    if (z3) {
                                        str3 = c.a("Content-Range: bytes %d-%d/%d\n", Long.valueOf(a2.f19921b), Long.valueOf(a4 - 1), Long.valueOf(a4));
                                        sb2 = sb;
                                    } else {
                                        sb2 = sb;
                                        str3 = str;
                                    }
                                    sb2.append(str3);
                                    sb2.append(z ? c.a("Content-Type: %s\n", mimeTypeFromExtension) : str);
                                    sb2.append("\n");
                                    String sb4 = sb2.toString();
                                    sg.bigo.ads.common.k.a.a(0, 3, "ProxyCache", "newResponseHeaders =".concat(String.valueOf(sb4)));
                                    bufferedOutputStream.write(sb4.getBytes(C.UTF8_NAME));
                                    cVar.a(bufferedOutputStream, a2.f19921b);
                                    eVar.b();
                                } catch (Throwable th2) {
                                    th = th2;
                                    eVar = a3;
                                }
                            } else {
                                sg.bigo.ads.common.k.a.a(0, "ProxyCache", "startProcessRequest failed");
                                a3.b();
                            }
                        }
                    } catch (IOException e3) {
                        e = e3;
                        sg.bigo.ads.common.k.a.a(0, "ProxyCache", "Error processing request, error message is : " + e.toString());
                        d.a(socket);
                        sg.bigo.ads.common.k.a.a(0, 3, "ProxyCache", "Opened connections: " + dVar.a());
                    }
                } catch (SocketException unused) {
                    sg.bigo.ads.common.k.a.a(0, "ProxyCache", "Closing socket… Socket is closed by client.");
                    d.a(socket);
                    sg.bigo.ads.common.k.a.a(0, 3, "ProxyCache", "Opened connections: " + dVar.a());
                } catch (j e4) {
                    e = e4;
                    sg.bigo.ads.common.k.a.a(0, "ProxyCache", "Error processing request, error message is : " + e.toString());
                    d.a(socket);
                    sg.bigo.ads.common.k.a.a(0, 3, "ProxyCache", "Opened connections: " + dVar.a());
                }
            } finally {
                d.a(socket);
                sg.bigo.ads.common.k.a.a(0, 3, "ProxyCache", "Opened connections: " + dVar.a());
            }
        }
    }

    final class b implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        private final CountDownLatch f19934b;

        public b(CountDownLatch countDownLatch) {
            this.f19934b = countDownLatch;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f19934b.countDown();
            d dVar = d.this;
            while (!Thread.currentThread().isInterrupted()) {
                try {
                    Socket accept = dVar.f19925b.accept();
                    sg.bigo.ads.common.k.a.a(0, 3, "ProxyCache", "Accept new socket socket=".concat(String.valueOf(accept)));
                    dVar.f19924a.submit(dVar.new a(accept));
                } catch (IOException e2) {
                    sg.bigo.ads.core.d.a.a(3005, 10111, e2.toString());
                    sg.bigo.ads.common.k.a.a(0, "ProxyCache", "Error during waiting connection, error message is : " + e2.toString());
                    return;
                }
            }
        }
    }

    public d() {
        try {
            ServerSocket serverSocket = new ServerSocket(0, 8, InetAddress.getByName("127.0.0.1"));
            this.f19925b = serverSocket;
            int localPort = serverSocket.getLocalPort();
            this.f19926c = localPort;
            f.a("127.0.0.1", localPort);
            CountDownLatch countDownLatch = new CountDownLatch(1);
            Thread thread = new Thread(new b(countDownLatch));
            this.f19930g = thread;
            thread.setName("BGAd-Conn");
            this.f19930g.start();
            countDownLatch.await();
            this.f19927d = new h("127.0.0.1", this.f19926c);
            sg.bigo.ads.common.k.a.a(0, 3, "ProxyCache", "Proxy cache server started. Is it alive? " + this.f19927d.a());
        } catch (IOException | InterruptedException e2) {
            this.f19924a.shutdown();
            sg.bigo.ads.core.d.a.a(3005, 10110, "Error starting local proxy server, error message is : " + e2.toString());
            sg.bigo.ads.common.k.a.a(0, "ProxyCache", "Error starting local proxy server, error message is : " + e2.toString());
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(3:2|3|(1:5))|7|8|(1:10)|12|13|(2:15|16)(1:19)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0030, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0031, code lost:
    
        sg.bigo.ads.common.k.a.a(0, "ProxyCache", "Failed to close socket on proxy side: {}. It seems client have already closed connection." + r2.getMessage());
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002c A[Catch: IOException -> 0x0030, TRY_LEAVE, TryCatch #1 {IOException -> 0x0030, blocks: (B:8:0x0026, B:10:0x002c), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004c A[Catch: IOException -> 0x0050, TRY_LEAVE, TryCatch #0 {IOException -> 0x0050, blocks: (B:13:0x0046, B:15:0x004c), top: B:12:0x0046 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static void a(java.net.Socket r5) {
        /*
            java.lang.String r0 = "ProxyCache"
            r1 = 0
            boolean r2 = r5.isInputShutdown()     // Catch: java.io.IOException -> Ld java.net.SocketException -> L21
            if (r2 != 0) goto L26
            r5.shutdownInput()     // Catch: java.io.IOException -> Ld java.net.SocketException -> L21
            goto L26
        Ld:
            r2 = move-exception
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Error closing socket input stream, error message is "
            r3.<init>(r4)
            java.lang.String r2 = r2.getMessage()
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            goto L23
        L21:
            java.lang.String r2 = "Releasing input stream… Socket is closed by client."
        L23:
            sg.bigo.ads.common.k.a.a(r1, r0, r2)
        L26:
            boolean r2 = r5.isOutputShutdown()     // Catch: java.io.IOException -> L30
            if (r2 != 0) goto L46
            r5.shutdownOutput()     // Catch: java.io.IOException -> L30
            goto L46
        L30:
            r2 = move-exception
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Failed to close socket on proxy side: {}. It seems client have already closed connection."
            r3.<init>(r4)
            java.lang.String r2 = r2.getMessage()
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            sg.bigo.ads.common.k.a.a(r1, r0, r2)
        L46:
            boolean r2 = r5.isClosed()     // Catch: java.io.IOException -> L50
            if (r2 != 0) goto L4f
            r5.close()     // Catch: java.io.IOException -> L50
        L4f:
            return
        L50:
            r5 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Error closing socket"
            r2.<init>(r3)
            java.lang.String r5 = r5.getMessage()
            r2.append(r5)
            java.lang.String r5 = r2.toString()
            sg.bigo.ads.common.k.a.a(r1, r0, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.core.player.a.d.a(java.net.Socket):void");
    }

    final int a() {
        int i2;
        synchronized (this.f19928e) {
            Iterator<e> it = this.f19929f.values().iterator();
            i2 = 0;
            while (it.hasNext()) {
                i2 += it.next().f19935a.get();
            }
        }
        return i2;
    }

    final e a(String str) {
        e eVar;
        synchronized (this.f19928e) {
            eVar = this.f19929f.get(str);
            if (eVar == null) {
                eVar = new e(str);
                this.f19929f.put(str, eVar);
            }
        }
        return eVar;
    }
}
