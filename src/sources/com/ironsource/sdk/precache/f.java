package com.ironsource.sdk.precache;

import android.text.TextUtils;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import com.ironsource.sdk.utils.Logger;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.Callable;

/* loaded from: classes3.dex */
class f implements Callable<c> {

    /* renamed from: d, reason: collision with root package name */
    private static final String f11927d = "FileWorkerThread";

    /* renamed from: a, reason: collision with root package name */
    private final b f11928a;

    /* renamed from: b, reason: collision with root package name */
    private final String f11929b;

    /* renamed from: c, reason: collision with root package name */
    private long f11930c;

    f(b bVar, String str, long j2) {
        this.f11928a = bVar;
        this.f11929b = str;
        this.f11930c = j2;
    }

    int a(byte[] bArr, String str) throws Exception {
        return IronSourceStorageUtils.saveFile(bArr, str);
    }

    @Override // java.util.concurrent.Callable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public c call() {
        int i2;
        int b2;
        if (this.f11930c == 0) {
            this.f11930c = 1L;
        }
        c cVar = null;
        for (int i3 = 0; i3 < this.f11930c && ((b2 = (cVar = a(this.f11928a.e(), i3, this.f11928a.a(), this.f11928a.c())).b()) == 1008 || b2 == 1009); i3++) {
        }
        if (cVar != null && cVar.a() != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(this.f11929b);
            String str = File.separator;
            sb.append(str);
            sb.append(this.f11928a.b().getName());
            String sb2 = sb.toString();
            String str2 = this.f11928a.d() + str + a.E + this.f11928a.b().getName();
            try {
                if (a(cVar.a(), str2) == 0) {
                    cVar.a(1006);
                } else if (!a(str2, sb2)) {
                    cVar.a(1014);
                }
            } catch (FileNotFoundException unused) {
                i2 = 1018;
                cVar.a(i2);
            } catch (Error e2) {
                if (!TextUtils.isEmpty(e2.getMessage())) {
                    Logger.i(f11927d, e2.getMessage());
                }
                i2 = 1019;
                cVar.a(i2);
            } catch (Exception e3) {
                if (!TextUtils.isEmpty(e3.getMessage())) {
                    Logger.i(f11927d, e3.getMessage());
                }
                cVar.a(1009);
            }
        }
        return cVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x007e A[Catch: all -> 0x0085, TRY_ENTER, TryCatch #2 {all -> 0x0085, blocks: (B:18:0x007e, B:19:0x0081, B:43:0x00af, B:45:0x00b4), top: B:8:0x001a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    com.ironsource.sdk.precache.c a(java.lang.String r8, int r9, int r10, int r11) {
        /*
            Method dump skipped, instructions count: 352
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.sdk.precache.f.a(java.lang.String, int, int, int):com.ironsource.sdk.precache.c");
    }

    boolean a(String str, String str2) throws Exception {
        return IronSourceStorageUtils.renameFile(str, str2);
    }

    byte[] a(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        while (true) {
            int read = inputStream.read(bArr, 0, 8192);
            if (read == -1) {
                byteArrayOutputStream.flush();
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, read);
        }
    }
}
