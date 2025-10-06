package com.mbridge.msdk.foundation.same.net;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.mbridge.msdk.foundation.same.net.p346b.C7637a;
import com.mbridge.msdk.foundation.same.net.p350f.C7653c;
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
/* renamed from: com.mbridge.msdk.foundation.same.net.n */
/* loaded from: classes3.dex */
public final class C7671n {

    /* renamed from: a */
    private static volatile AtomicInteger f20828a = new AtomicInteger(1);

    /* renamed from: b */
    private ExecutorService f20829b;

    private C7671n() {
        this.f20829b = new ThreadPoolExecutor(5, 10, 5L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new ThreadFactory() { // from class: com.mbridge.msdk.foundation.same.net.n.1
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                Thread newThread = Executors.defaultThreadFactory().newThread(runnable);
                newThread.setName("SocketThreadPool");
                return newThread;
            }
        }, new ThreadPoolExecutor.DiscardPolicy());
    }

    /* renamed from: a */
    public static C7671n m25894a() {
        return b.f20842a;
    }

    /* compiled from: SocketManager.java */
    /* renamed from: com.mbridge.msdk.foundation.same.net.n$b */
    private static final class b {

        /* renamed from: a */
        private static C7671n f20842a = new C7671n();
    }

    /* renamed from: a */
    public final void m25897a(String str, int i2, String str2, boolean z, InterfaceC7643e interfaceC7643e) {
        final a aVar = new a(str, i2, str2, z, interfaceC7643e);
        this.f20829b.execute(new Runnable() { // from class: com.mbridge.msdk.foundation.same.net.n.2
            @Override // java.lang.Runnable
            public final void run() {
                aVar.m25899a();
            }
        });
    }

    /* compiled from: SocketManager.java */
    /* renamed from: com.mbridge.msdk.foundation.same.net.n$a */
    public class a {

        /* renamed from: b */
        private String f20834b;

        /* renamed from: c */
        private ByteBuffer f20835c;

        /* renamed from: d */
        private OutputStream f20836d;

        /* renamed from: e */
        private boolean f20837e;

        /* renamed from: f */
        private InterfaceC7643e f20838f;

        /* renamed from: g */
        private Socket f20839g;

        /* renamed from: h */
        private String f20840h;

        /* renamed from: i */
        private int f20841i;

        a(String str, int i2, String str2, boolean z, InterfaceC7643e interfaceC7643e) {
            this.f20840h = str;
            this.f20841i = i2;
            this.f20834b = str2;
            this.f20837e = z;
            this.f20838f = interfaceC7643e;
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
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void m25899a() {
            /*
                Method dump skipped, instructions count: 753
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.same.net.C7671n.a.m25899a():void");
        }

        /* renamed from: a */
        private void m25898a(String str) {
            if (this.f20838f != null) {
                if (TextUtils.isEmpty(str)) {
                    str = "Unknown exception";
                }
                this.f20838f.onError(new C7637a(13, new C7653c(TTAdConstant.DEEPLINK_FALLBACK_CODE, str.getBytes(), null)));
            }
        }
    }

    /* renamed from: a */
    public final String m25896a(byte[] bArr) throws IOException {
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
