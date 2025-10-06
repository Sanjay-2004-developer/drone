package com.mbridge.msdk.p327e.p328a.p329a;

import com.mbridge.msdk.p327e.p328a.C7494u;
import com.mbridge.msdk.p327e.p328a.C7495v;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: NetworkUtility.java */
/* renamed from: com.mbridge.msdk.e.a.a.h */
/* loaded from: classes3.dex */
final class C7471h {
    /* renamed from: a */
    static byte[] m24819a(InputStream inputStream, int i2, C7466c c7466c) throws IOException {
        byte[] bArr;
        C7473j c7473j = new C7473j(c7466c, i2);
        try {
            bArr = c7466c.m24802a(1024);
            while (true) {
                try {
                    int read = inputStream.read(bArr);
                    if (read == -1) {
                        break;
                    }
                    c7473j.write(bArr, 0, read);
                } catch (Throwable th) {
                    th = th;
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException unused) {
                            C7495v.m24887a("Error occurred when closing InputStream", new Object[0]);
                        }
                    }
                    c7466c.m24801a(bArr);
                    c7473j.close();
                    throw th;
                }
            }
            byte[] byteArray = c7473j.toByteArray();
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException unused2) {
                    C7495v.m24887a("Error occurred when closing InputStream", new Object[0]);
                }
            }
            c7466c.m24801a(bArr);
            c7473j.close();
            return byteArray;
        } catch (Throwable th2) {
            th = th2;
            bArr = null;
        }
    }

    /* compiled from: NetworkUtility.java */
    /* renamed from: com.mbridge.msdk.e.a.a.h$a */
    static class a {

        /* renamed from: a */
        private final String f19868a;

        /* renamed from: b */
        private final C7494u f19869b;

        private a(String str, C7494u c7494u) {
            this.f19868a = str;
            this.f19869b = c7494u;
        }
    }
}
