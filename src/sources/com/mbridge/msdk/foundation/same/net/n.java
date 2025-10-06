package com.mbridge.msdk.foundation.same.net;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.nio.ByteBuffer;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.GZIPInputStream;

/* compiled from: SocketManager.java */
/* loaded from: classes3.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    private static volatile AtomicInteger f13926a = new AtomicInteger(1);

    /* renamed from: b, reason: collision with root package name */
    private ExecutorService f13927b;

    private n() {
        this.f13927b = new ThreadPoolExecutor(5, 10, 5L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new ThreadFactory() { // from class: com.mbridge.msdk.foundation.same.net.n.1
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                Thread newThread = Executors.defaultThreadFactory().newThread(runnable);
                newThread.setName("SocketThreadPool");
                return newThread;
            }
        }, new ThreadPoolExecutor.DiscardPolicy());
    }

    public static n a() {
        return b.f13940a;
    }

    /* compiled from: SocketManager.java */
    private static final class b {

        /* renamed from: a, reason: collision with root package name */
        private static n f13940a = new n();
    }

    public final void a(String str, int i2, String str2, boolean z, e eVar) {
        final a aVar = new a(str, i2, str2, z, eVar);
        this.f13927b.execute(new Runnable() { // from class: com.mbridge.msdk.foundation.same.net.n.2
            @Override // java.lang.Runnable
            public final void run() {
                aVar.a();
            }
        });
    }

    /* compiled from: SocketManager.java */
    public class a {

        /* renamed from: b, reason: collision with root package name */
        private String f13932b;

        /* renamed from: c, reason: collision with root package name */
        private ByteBuffer f13933c;

        /* renamed from: d, reason: collision with root package name */
        private OutputStream f13934d;

        /* renamed from: e, reason: collision with root package name */
        private boolean f13935e;

        /* renamed from: f, reason: collision with root package name */
        private e f13936f;

        /* renamed from: g, reason: collision with root package name */
        private Socket f13937g;

        /* renamed from: h, reason: collision with root package name */
        private String f13938h;

        /* renamed from: i, reason: collision with root package name */
        private int f13939i;

        a(String str, int i2, String str2, boolean z, e eVar) {
            this.f13938h = str;
            this.f13939i = i2;
            this.f13932b = str2;
            this.f13935e = z;
            this.f13936f = eVar;
        }

        /* JADX WARN: Finally extract failed */
        /* JADX WARN: Removed duplicated region for block: B:104:0x0155  */
        /* JADX WARN: Removed duplicated region for block: B:105:0x014f  */
        /* JADX WARN: Removed duplicated region for block: B:106:0x00c5 A[Catch: all -> 0x02a6, TryCatch #4 {all -> 0x02a6, blocks: (B:4:0x0010, B:6:0x0030, B:10:0x0042, B:12:0x008b, B:13:0x009d, B:15:0x00b3, B:16:0x0108, B:22:0x0156, B:26:0x018c, B:29:0x0199, B:44:0x01ba, B:56:0x01e3, B:69:0x0205, B:71:0x0209, B:82:0x0217, B:90:0x0293, B:100:0x027d, B:103:0x0290, B:106:0x00c5, B:108:0x00c9, B:111:0x00f2, B:112:0x00d3, B:113:0x00ec, B:114:0x0091, B:117:0x009a, B:85:0x0237, B:86:0x0244, B:88:0x024a, B:89:0x0251, B:98:0x023e), top: B:3:0x0010, outer: #5, inners: #6 }] */
        /* JADX WARN: Removed duplicated region for block: B:114:0x0091 A[Catch: all -> 0x02a6, TryCatch #4 {all -> 0x02a6, blocks: (B:4:0x0010, B:6:0x0030, B:10:0x0042, B:12:0x008b, B:13:0x009d, B:15:0x00b3, B:16:0x0108, B:22:0x0156, B:26:0x018c, B:29:0x0199, B:44:0x01ba, B:56:0x01e3, B:69:0x0205, B:71:0x0209, B:82:0x0217, B:90:0x0293, B:100:0x027d, B:103:0x0290, B:106:0x00c5, B:108:0x00c9, B:111:0x00f2, B:112:0x00d3, B:113:0x00ec, B:114:0x0091, B:117:0x009a, B:85:0x0237, B:86:0x0244, B:88:0x024a, B:89:0x0251, B:98:0x023e), top: B:3:0x0010, outer: #5, inners: #6 }] */
        /* JADX WARN: Removed duplicated region for block: B:12:0x008b A[Catch: all -> 0x02a6, TryCatch #4 {all -> 0x02a6, blocks: (B:4:0x0010, B:6:0x0030, B:10:0x0042, B:12:0x008b, B:13:0x009d, B:15:0x00b3, B:16:0x0108, B:22:0x0156, B:26:0x018c, B:29:0x0199, B:44:0x01ba, B:56:0x01e3, B:69:0x0205, B:71:0x0209, B:82:0x0217, B:90:0x0293, B:100:0x027d, B:103:0x0290, B:106:0x00c5, B:108:0x00c9, B:111:0x00f2, B:112:0x00d3, B:113:0x00ec, B:114:0x0091, B:117:0x009a, B:85:0x0237, B:86:0x0244, B:88:0x024a, B:89:0x0251, B:98:0x023e), top: B:3:0x0010, outer: #5, inners: #6 }] */
        /* JADX WARN: Removed duplicated region for block: B:15:0x00b3 A[Catch: all -> 0x02a6, TryCatch #4 {all -> 0x02a6, blocks: (B:4:0x0010, B:6:0x0030, B:10:0x0042, B:12:0x008b, B:13:0x009d, B:15:0x00b3, B:16:0x0108, B:22:0x0156, B:26:0x018c, B:29:0x0199, B:44:0x01ba, B:56:0x01e3, B:69:0x0205, B:71:0x0209, B:82:0x0217, B:90:0x0293, B:100:0x027d, B:103:0x0290, B:106:0x00c5, B:108:0x00c9, B:111:0x00f2, B:112:0x00d3, B:113:0x00ec, B:114:0x0091, B:117:0x009a, B:85:0x0237, B:86:0x0244, B:88:0x024a, B:89:0x0251, B:98:0x023e), top: B:3:0x0010, outer: #5, inners: #6 }] */
        /* JADX WARN: Removed duplicated region for block: B:18:0x014d  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x0153  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x019d  */
        /* JADX WARN: Removed duplicated region for block: B:42:0x01b6  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void a() {
            /*
                Method dump skipped, instructions count: 753
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.same.net.n.a.a():void");
        }

        private void a(String str) {
            if (this.f13936f != null) {
                if (TextUtils.isEmpty(str)) {
                    str = "Unknown exception";
                }
                this.f13936f.onError(new com.mbridge.msdk.foundation.same.net.b.a(13, new com.mbridge.msdk.foundation.same.net.f.c(TTAdConstant.DEEPLINK_FALLBACK_CODE, str.getBytes(), null)));
            }
        }
    }

    public final String a(byte[] bArr) throws IOException {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        GZIPInputStream gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
        byte[] bArr2 = new byte[1024];
        while (true) {
            int read = gZIPInputStream.read(bArr2, 0, 1024);
            if (read > 0) {
                byteArrayOutputStream.write(bArr2, 0, read);
            } else {
                gZIPInputStream.close();
                byteArrayInputStream.close();
                byteArrayOutputStream.flush();
                byteArrayOutputStream.close();
                return byteArrayOutputStream.toString();
            }
        }
    }
}
