package com.mbridge.msdk.foundation.same.report;

import com.mbridge.msdk.p327e.p328a.p329a.AbstractC7464a;
import java.io.OutputStream;
import java.net.Socket;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: SocketStack.java */
/* renamed from: com.mbridge.msdk.foundation.same.report.t */
/* loaded from: classes3.dex */
public final class C7704t extends AbstractC7464a {

    /* renamed from: b */
    private static final AtomicInteger f21053b = new AtomicInteger(1);

    /* renamed from: a */
    private final byte f21054a;

    public C7704t(byte b2) {
        this.f21054a = b2;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0102 A[Catch: all -> 0x0139, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x0139, blocks: (B:36:0x00c1, B:39:0x00d3, B:42:0x00e5, B:48:0x0102, B:51:0x0119, B:55:0x0121, B:56:0x012e), top: B:35:0x00c1 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0119 A[Catch: all -> 0x0139, TRY_ENTER, TryCatch #2 {all -> 0x0139, blocks: (B:36:0x00c1, B:39:0x00d3, B:42:0x00e5, B:48:0x0102, B:51:0x0119, B:55:0x0121, B:56:0x012e), top: B:35:0x00c1 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0098 A[Catch: all -> 0x013e, TryCatch #4 {all -> 0x013e, blocks: (B:15:0x004a, B:17:0x005b, B:20:0x005f, B:21:0x0067, B:23:0x0074, B:27:0x007a, B:30:0x007e, B:33:0x0099, B:34:0x00b1, B:70:0x0098, B:72:0x00a7, B:73:0x0064), top: B:14:0x004a }] */
    @Override // com.mbridge.msdk.p327e.p328a.p329a.AbstractC7464a
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.mbridge.msdk.p327e.p328a.p329a.C7469f mo24798a(com.mbridge.msdk.p327e.p328a.AbstractC7486m<?> r12, java.util.Map<java.lang.String, java.lang.String> r13) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 364
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.same.report.C7704t.mo24798a(com.mbridge.msdk.e.a.m, java.util.Map):com.mbridge.msdk.e.a.a.f");
    }

    /* renamed from: a */
    private void m26180a(ByteBuffer byteBuffer) {
        if (byteBuffer != null) {
            try {
                byteBuffer.clear();
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a */
    private static void m26178a(OutputStream outputStream) {
        if (outputStream != null) {
            try {
                outputStream.close();
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a */
    private static void m26179a(Socket socket) {
        if (socket != null) {
            try {
                socket.close();
            } catch (Exception unused) {
            }
        }
    }
}
