package sg.bigo.ads.core.player.p511a;

import android.os.SystemClock;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import androidx.work.PeriodicWorkRequest;
import com.mbridge.msdk.interstitial.view.MBInterstitialActivity;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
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
import sg.bigo.ads.common.p465f.C9060c;
import sg.bigo.ads.common.p465f.ThreadFactoryC9059b;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.utils.C9132q;
import sg.bigo.ads.core.p498d.C9252a;
import sg.bigo.ads.core.player.C9330a;

/* renamed from: sg.bigo.ads.core.player.a.d */
/* loaded from: classes4.dex */
public final class C9335d {

    /* renamed from: b */
    ServerSocket f27811b;

    /* renamed from: c */
    public int f27812c;

    /* renamed from: d */
    public C9339h f27813d;

    /* renamed from: g */
    private Thread f27816g;

    /* renamed from: e */
    private final Object f27814e = new Object();

    /* renamed from: a */
    final ExecutorService f27810a = new ThreadPoolExecutor(0, 3, 10, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC9059b("Play"));

    /* renamed from: f */
    private final Map<String, C9336e> f27815f = new ConcurrentHashMap();

    /* renamed from: sg.bigo.ads.core.player.a.d$a */
    final class a implements Runnable {

        /* renamed from: b */
        private final Socket f27818b;

        public a(Socket socket) {
            this.f27818b = socket;
        }

        @Override // java.lang.Runnable
        public final void run() {
            C9336e c9336e;
            long j2;
            StringBuilder sb;
            String str;
            String str2;
            StringBuilder sb2;
            String str3;
            C9335d c9335d = C9335d.this;
            Socket socket = this.f27818b;
            try {
                try {
                    try {
                        C9333b m31527a = C9333b.m31527a(socket.getInputStream());
                        if (m31527a == null) {
                            C9335d.m31530a(socket);
                            C9080a.m30531a(0, 3, "ProxyCache", "Opened connections: " + c9335d.m31531a());
                            return;
                        }
                        C9080a.m30531a(0, 3, "ProxyCache", "Request to cache proxy:request=".concat(String.valueOf(m31527a)));
                        String m30797g = C9132q.m30797g(m31527a.f27806a);
                        if ("ping".equals(m30797g)) {
                            try {
                                OutputStream outputStream = socket.getOutputStream();
                                outputStream.write("HTTP/1.1 200 OK\n\n".getBytes());
                                outputStream.write("ping ok".getBytes());
                            } catch (IOException e2) {
                                C9080a.m30532a(0, "ProxyCache", "Pinger#responseToPing, error message is : " + e2.toString());
                            }
                        } else if (!TextUtils.isEmpty(m30797g)) {
                            final C9336e m31532a = c9335d.m31532a(m30797g);
                            if (m31532a.m31533a()) {
                                try {
                                    if (SystemClock.elapsedRealtime() - m31532a.f27825e > PeriodicWorkRequest.MIN_PERIODIC_FLEX_MILLIS) {
                                        int andSet = m31532a.f27826f.getAndSet(0);
                                        m31532a.f27825e = SystemClock.elapsedRealtime();
                                        C9080a.m30531a(0, 3, "ProxyCache", "reset resetRetryCount=".concat(String.valueOf(andSet)));
                                    }
                                    m31532a.f27821a.incrementAndGet();
                                    if (m31532a.f27823c != null) {
                                        if (!(m31532a.f27823c.f26177i == 1) && !m31532a.f27823c.m30302b() && SystemClock.elapsedRealtime() - m31532a.f27824d > MBInterstitialActivity.WEB_LOAD_TIME && m31532a.f27826f.getAndIncrement() < 3) {
                                            C9080a.m30531a(0, 3, "ProxyCache", "keepDownloadTaskAlive retryCount=" + m31532a.f27826f.get());
                                            m31532a.f27824d = SystemClock.elapsedRealtime();
                                            C9060c.m30439a(1, new Runnable() { // from class: sg.bigo.ads.core.player.a.e.1
                                                AnonymousClass1() {
                                                }

                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    C9330a.m31513a().f27792e.m30319a(C9336e.this.f27823c, true);
                                                }
                                            });
                                        }
                                    }
                                    C9334c c9334c = m31532a.f27822b;
                                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(socket.getOutputStream());
                                    String m30797g2 = C9132q.m30797g(m31527a.f27806a);
                                    MimeTypeMap singleton = MimeTypeMap.getSingleton();
                                    String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(m30797g2);
                                    String mimeTypeFromExtension = TextUtils.isEmpty(fileExtensionFromUrl) ? null : singleton.getMimeTypeFromExtension(fileExtensionFromUrl);
                                    boolean z = !TextUtils.isEmpty(mimeTypeFromExtension);
                                    long mo31524a = c9334c.f27809a.mo31526c() ? c9334c.f27809a.mo31524a() : c9334c.f27809a.f27802b.f26176h;
                                    boolean z2 = mo31524a >= 0;
                                    if (m31527a.f27808c) {
                                        c9336e = m31532a;
                                        try {
                                            j2 = mo31524a - m31527a.f27807b;
                                        } catch (Throwable th) {
                                            th = th;
                                            c9336e.m31534b();
                                            throw th;
                                        }
                                    } else {
                                        c9336e = m31532a;
                                        j2 = mo31524a;
                                    }
                                    boolean z3 = z2 && m31527a.f27808c;
                                    StringBuilder sb3 = new StringBuilder();
                                    sb3.append(m31527a.f27808c ? "HTTP/1.1 206 PARTIAL CONTENT\n" : "HTTP/1.1 200 OK\n");
                                    sb3.append("Accept-Ranges: bytes\n");
                                    if (z2) {
                                        str = "";
                                        Object[] objArr = {Long.valueOf(j2)};
                                        sb = sb3;
                                        str2 = C9334c.m31528a("Content-Length: %d\n", objArr);
                                    } else {
                                        sb = sb3;
                                        str = "";
                                        str2 = str;
                                    }
                                    sb.append(str2);
                                    if (z3) {
                                        str3 = C9334c.m31528a("Content-Range: bytes %d-%d/%d\n", Long.valueOf(m31527a.f27807b), Long.valueOf(mo31524a - 1), Long.valueOf(mo31524a));
                                        sb2 = sb;
                                    } else {
                                        sb2 = sb;
                                        str3 = str;
                                    }
                                    sb2.append(str3);
                                    sb2.append(z ? C9334c.m31528a("Content-Type: %s\n", mimeTypeFromExtension) : str);
                                    sb2.append("\n");
                                    String sb4 = sb2.toString();
                                    C9080a.m30531a(0, 3, "ProxyCache", "newResponseHeaders =".concat(String.valueOf(sb4)));
                                    bufferedOutputStream.write(sb4.getBytes(C7963C.UTF8_NAME));
                                    c9334c.m31529a(bufferedOutputStream, m31527a.f27807b);
                                    c9336e.m31534b();
                                } catch (Throwable th2) {
                                    th = th2;
                                    c9336e = m31532a;
                                }
                            } else {
                                C9080a.m30532a(0, "ProxyCache", "startProcessRequest failed");
                                m31532a.m31534b();
                            }
                        }
                    } catch (IOException e3) {
                        e = e3;
                        C9080a.m30532a(0, "ProxyCache", "Error processing request, error message is : " + e.toString());
                        C9335d.m31530a(socket);
                        C9080a.m30531a(0, 3, "ProxyCache", "Opened connections: " + c9335d.m31531a());
                    }
                } catch (SocketException unused) {
                    C9080a.m30532a(0, "ProxyCache", "Closing socket… Socket is closed by client.");
                    C9335d.m31530a(socket);
                    C9080a.m30531a(0, 3, "ProxyCache", "Opened connections: " + c9335d.m31531a());
                } catch (C9341j e4) {
                    e = e4;
                    C9080a.m30532a(0, "ProxyCache", "Error processing request, error message is : " + e.toString());
                    C9335d.m31530a(socket);
                    C9080a.m30531a(0, 3, "ProxyCache", "Opened connections: " + c9335d.m31531a());
                }
            } finally {
                C9335d.m31530a(socket);
                C9080a.m30531a(0, 3, "ProxyCache", "Opened connections: " + c9335d.m31531a());
            }
        }
    }

    /* renamed from: sg.bigo.ads.core.player.a.d$b */
    final class b implements Runnable {

        /* renamed from: b */
        private final CountDownLatch f27820b;

        public b(CountDownLatch countDownLatch) {
            this.f27820b = countDownLatch;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f27820b.countDown();
            C9335d c9335d = C9335d.this;
            while (!Thread.currentThread().isInterrupted()) {
                try {
                    Socket accept = c9335d.f27811b.accept();
                    C9080a.m30531a(0, 3, "ProxyCache", "Accept new socket socket=".concat(String.valueOf(accept)));
                    c9335d.f27810a.submit(c9335d.new a(accept));
                } catch (IOException e2) {
                    C9252a.m31116a(3005, 10111, e2.toString());
                    C9080a.m30532a(0, "ProxyCache", "Error during waiting connection, error message is : " + e2.toString());
                    return;
                }
            }
        }
    }

    public C9335d() {
        try {
            ServerSocket serverSocket = new ServerSocket(0, 8, InetAddress.getByName("127.0.0.1"));
            this.f27811b = serverSocket;
            int localPort = serverSocket.getLocalPort();
            this.f27812c = localPort;
            C9337f.m31535a("127.0.0.1", localPort);
            CountDownLatch countDownLatch = new CountDownLatch(1);
            Thread thread = new Thread(new b(countDownLatch));
            this.f27816g = thread;
            thread.setName("BGAd-Conn");
            this.f27816g.start();
            countDownLatch.await();
            this.f27813d = new C9339h("127.0.0.1", this.f27812c);
            C9080a.m30531a(0, 3, "ProxyCache", "Proxy cache server started. Is it alive? " + this.f27813d.m31541a());
        } catch (IOException | InterruptedException e2) {
            this.f27810a.shutdown();
            C9252a.m31116a(3005, 10110, "Error starting local proxy server, error message is : " + e2.toString());
            C9080a.m30532a(0, "ProxyCache", "Error starting local proxy server, error message is : " + e2.toString());
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(3:2|3|(1:5))|7|8|(1:10)|12|13|(2:15|16)(1:19)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0030, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0031, code lost:
    
        sg.bigo.ads.common.p470k.C9080a.m30532a(0, "ProxyCache", "Failed to close socket on proxy side: {}. It seems client have already closed connection." + r2.getMessage());
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002c A[Catch: IOException -> 0x0030, TRY_LEAVE, TryCatch #1 {IOException -> 0x0030, blocks: (B:8:0x0026, B:10:0x002c), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004c A[Catch: IOException -> 0x0050, TRY_LEAVE, TryCatch #0 {IOException -> 0x0050, blocks: (B:13:0x0046, B:15:0x004c), top: B:12:0x0046 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static void m31530a(java.net.Socket r5) {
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
            sg.bigo.ads.common.p470k.C9080a.m30532a(r1, r0, r2)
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
            sg.bigo.ads.common.p470k.C9080a.m30532a(r1, r0, r2)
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
            sg.bigo.ads.common.p470k.C9080a.m30532a(r1, r0, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.core.player.p511a.C9335d.m31530a(java.net.Socket):void");
    }

    /* renamed from: a */
    final int m31531a() {
        int i2;
        synchronized (this.f27814e) {
            Iterator<C9336e> it = this.f27815f.values().iterator();
            i2 = 0;
            while (it.hasNext()) {
                i2 += it.next().f27821a.get();
            }
        }
        return i2;
    }

    /* renamed from: a */
    final C9336e m31532a(String str) {
        C9336e c9336e;
        synchronized (this.f27814e) {
            c9336e = this.f27815f.get(str);
            if (c9336e == null) {
                c9336e = new C9336e(str);
                this.f27815f.put(str, c9336e);
            }
        }
        return c9336e;
    }
}
