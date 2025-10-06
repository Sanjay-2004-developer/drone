package com.mbridge.msdk.foundation.same.report;

import java.io.OutputStream;
import java.net.Socket;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: SocketStack.java */
/* loaded from: classes3.dex */
public final class t extends com.mbridge.msdk.e.a.a.a {

    /* renamed from: b, reason: collision with root package name */
    private static final AtomicInteger f14144b = new AtomicInteger(1);

    /* renamed from: a, reason: collision with root package name */
    private final byte f14145a;

    public t(byte b2) {
        this.f14145a = b2;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0102 A[Catch: all -> 0x0139, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x0139, blocks: (B:36:0x00c1, B:39:0x00d3, B:42:0x00e5, B:48:0x0102, B:51:0x0119, B:55:0x0121, B:56:0x012e), top: B:35:0x00c1 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0119 A[Catch: all -> 0x0139, TRY_ENTER, TryCatch #2 {all -> 0x0139, blocks: (B:36:0x00c1, B:39:0x00d3, B:42:0x00e5, B:48:0x0102, B:51:0x0119, B:55:0x0121, B:56:0x012e), top: B:35:0x00c1 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0098 A[Catch: all -> 0x013e, TryCatch #4 {all -> 0x013e, blocks: (B:15:0x004a, B:17:0x005b, B:20:0x005f, B:21:0x0067, B:23:0x0074, B:27:0x007a, B:30:0x007e, B:33:0x0099, B:34:0x00b1, B:70:0x0098, B:72:0x00a7, B:73:0x0064), top: B:14:0x004a }] */
    @Override // com.mbridge.msdk.e.a.a.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.mbridge.msdk.e.a.a.f a(com.mbridge.msdk.e.a.m<?> r12, java.util.Map<java.lang.String, java.lang.String> r13) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 364
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.same.report.t.a(com.mbridge.msdk.e.a.m, java.util.Map):com.mbridge.msdk.e.a.a.f");
    }

    private void a(ByteBuffer byteBuffer) {
        if (byteBuffer != null) {
            try {
                byteBuffer.clear();
            } catch (Exception unused) {
            }
        }
    }

    private static void a(OutputStream outputStream) {
        if (outputStream != null) {
            try {
                outputStream.close();
            } catch (Exception unused) {
            }
        }
    }

    private static void a(Socket socket) {
        if (socket != null) {
            try {
                socket.close();
            } catch (Exception unused) {
            }
        }
    }
}
