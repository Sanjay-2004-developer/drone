package com.mbridge.msdk.foundation.same.net.p349e;

import com.mbridge.msdk.foundation.same.net.AbstractC7667j;
import com.mbridge.msdk.foundation.same.net.C7669l;
import com.mbridge.msdk.foundation.same.net.p346b.C7637a;
import com.mbridge.msdk.foundation.same.net.p350f.C7653c;
import com.mbridge.msdk.foundation.tools.C7712aa;
import java.io.File;

/* compiled from: FileDownloadRequest.java */
/* renamed from: com.mbridge.msdk.foundation.same.net.e.a */
/* loaded from: classes3.dex */
public class C7644a extends AbstractC7667j<Void> {

    /* renamed from: c */
    private static final String f20689c = "a";

    /* renamed from: d */
    private File f20690d;

    /* renamed from: e */
    private File f20691e;

    @Override // com.mbridge.msdk.foundation.same.net.AbstractC7667j
    /* renamed from: h */
    public final int mo25799h() {
        return 1;
    }

    public C7644a(File file, String str) {
        super(0, str);
        this.f20690d = file;
        this.f20691e = new File(file + ".tmp");
    }

    @Override // com.mbridge.msdk.foundation.same.net.AbstractC7667j
    /* renamed from: a */
    protected final C7669l<Void> mo25797a(C7653c c7653c) {
        if (!m25873d()) {
            if (this.f20691e.canRead() && this.f20691e.length() > 0) {
                if (this.f20691e.renameTo(this.f20690d)) {
                    return C7669l.m25893a(null, c7653c);
                }
                C7712aa.m26195b(f20689c, "Can't rename the download temporary file!");
                return C7669l.m25892a(new C7637a(4, c7653c));
            }
            C7712aa.m26195b(f20689c, "Download temporary file was invalid!");
            return C7669l.m25892a(new C7637a(4, c7653c));
        }
        return C7669l.m25892a(new C7637a(-2, c7653c));
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0095, code lost:
    
        r18.mo25790b(r16);
     */
    @Override // com.mbridge.msdk.foundation.same.net.AbstractC7667j
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final byte[] mo25798a(com.mbridge.msdk.foundation.same.net.p350f.C7652b r17, com.mbridge.msdk.foundation.same.net.InterfaceC7638c r18) throws java.io.IOException {
        /*
            r16 = this;
            r7 = r16
            java.lang.String r8 = "Error occured when calling InputStream.close"
            java.util.List r0 = r17.m25812b()
            java.lang.String r1 = "Content-Length"
            java.lang.String r0 = com.mbridge.msdk.foundation.same.net.p351g.C7656b.m25818a(r0, r1)
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            r2 = 0
            if (r1 != 0) goto L20
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            long r0 = r0.longValue()
            r9 = r0
            goto L21
        L20:
            r9 = r2
        L21:
            int r0 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            if (r0 > 0) goto L2c
            java.lang.String r1 = com.mbridge.msdk.foundation.same.net.p349e.C7644a.f20689c
            java.lang.String r4 = "Response doesn't present Content-Length!"
            com.mbridge.msdk.foundation.tools.C7712aa.m26195b(r1, r4)
        L2c:
            r11 = 0
            if (r0 <= 0) goto L4a
            java.io.File r0 = r7.f20690d
            long r0 = r0.length()
            int r4 = (r0 > r9 ? 1 : (r0 == r9 ? 0 : -1))
            if (r4 != 0) goto L4a
            java.io.File r0 = r7.f20690d
            java.io.File r1 = r7.f20691e
            r0.renameTo(r1)
            r1 = r18
            r2 = r16
            r3 = r9
            r5 = r9
            r1.mo25787a(r2, r3, r5)
            return r11
        L4a:
            java.io.RandomAccessFile r12 = new java.io.RandomAccessFile
            java.io.File r0 = r7.f20691e
            java.lang.String r0 = r0.getAbsolutePath()
            java.lang.String r1 = "rw"
            r12.<init>(r0, r1)
            r12.setLength(r2)
            java.io.InputStream r1 = r17.m25813c()     // Catch: java.lang.Throwable -> Lb4
            java.util.List r0 = r17.m25812b()     // Catch: java.lang.Throwable -> Lb1
            boolean r0 = com.mbridge.msdk.foundation.same.net.p351g.C7656b.m25822b(r0)     // Catch: java.lang.Throwable -> Lb1
            if (r0 == 0) goto L73
            boolean r0 = r1 instanceof java.util.zip.GZIPInputStream     // Catch: java.lang.Throwable -> Lb1
            if (r0 != 0) goto L73
            java.util.zip.GZIPInputStream r0 = new java.util.zip.GZIPInputStream     // Catch: java.lang.Throwable -> Lb1
            r0.<init>(r1)     // Catch: java.lang.Throwable -> Lb1
            r13 = r0
            goto L74
        L73:
            r13 = r1
        L74:
            r0 = 6144(0x1800, float:8.61E-42)
            byte[] r0 = new byte[r0]     // Catch: java.lang.Throwable -> Lae
        L78:
            int r1 = r13.read(r0)     // Catch: java.lang.Throwable -> Lae
            r4 = -1
            if (r1 == r4) goto L9f
            r4 = 0
            r12.write(r0, r4, r1)     // Catch: java.lang.Throwable -> Lae
            long r4 = (long) r1     // Catch: java.lang.Throwable -> Lae
            long r14 = r2 + r4
            r1 = r18
            r2 = r16
            r3 = r9
            r5 = r14
            r1.mo25787a(r2, r3, r5)     // Catch: java.lang.Throwable -> Lae
            boolean r1 = r16.m25873d()     // Catch: java.lang.Throwable -> Lae
            if (r1 == 0) goto L9b
            r1 = r18
            r1.mo25790b(r7)     // Catch: java.lang.Throwable -> Lae
            goto L9f
        L9b:
            r1 = r18
            r2 = r14
            goto L78
        L9f:
            if (r13 == 0) goto Laa
            r13.close()     // Catch: java.lang.Exception -> La5
            goto Laa
        La5:
            java.lang.String r0 = com.mbridge.msdk.foundation.same.net.p349e.C7644a.f20689c
            com.mbridge.msdk.foundation.tools.C7712aa.m26198d(r0, r8)
        Laa:
            r12.close()
            return r11
        Lae:
            r0 = move-exception
            r11 = r13
            goto Lb5
        Lb1:
            r0 = move-exception
            r11 = r1
            goto Lb5
        Lb4:
            r0 = move-exception
        Lb5:
            if (r11 == 0) goto Lc0
            r11.close()     // Catch: java.lang.Exception -> Lbb
            goto Lc0
        Lbb:
            java.lang.String r1 = com.mbridge.msdk.foundation.same.net.p349e.C7644a.f20689c
            com.mbridge.msdk.foundation.tools.C7712aa.m26198d(r1, r8)
        Lc0:
            r12.close()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.same.net.p349e.C7644a.mo25798a(com.mbridge.msdk.foundation.same.net.f.b, com.mbridge.msdk.foundation.same.net.c):byte[]");
    }
}
