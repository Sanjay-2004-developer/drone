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

/* renamed from: com.ironsource.sdk.precache.f */
/* loaded from: classes3.dex */
class CallableC7276f implements Callable<C7273c> {

    /* renamed from: d */
    private static final String f18540d = "FileWorkerThread";

    /* renamed from: a */
    private final C7272b f18541a;

    /* renamed from: b */
    private final String f18542b;

    /* renamed from: c */
    private long f18543c;

    CallableC7276f(C7272b c7272b, String str, long j2) {
        this.f18541a = c7272b;
        this.f18542b = str;
        this.f18543c = j2;
    }

    /* renamed from: a */
    int m23728a(byte[] bArr, String str) throws Exception {
        return IronSourceStorageUtils.saveFile(bArr, str);
    }

    @Override // java.util.concurrent.Callable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public C7273c call() {
        int i2;
        int m23713b;
        if (this.f18543c == 0) {
            this.f18543c = 1L;
        }
        C7273c c7273c = null;
        for (int i3 = 0; i3 < this.f18543c && ((m23713b = (c7273c = m23730a(this.f18541a.m23708e(), i3, this.f18541a.m23704a(), this.f18541a.m23706c())).m23713b()) == 1008 || m23713b == 1009); i3++) {
        }
        if (c7273c != null && c7273c.m23712a() != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(this.f18542b);
            String str = File.separator;
            sb.append(str);
            sb.append(this.f18541a.m23705b().getName());
            String sb2 = sb.toString();
            String str2 = this.f18541a.m23707d() + str + C7271a.f18495E + this.f18541a.m23705b().getName();
            try {
                if (m23728a(c7273c.m23712a(), str2) == 0) {
                    c7273c.m23709a(1006);
                } else if (!m23731a(str2, sb2)) {
                    c7273c.m23709a(1014);
                }
            } catch (FileNotFoundException unused) {
                i2 = 1018;
                c7273c.m23709a(i2);
            } catch (Error e2) {
                if (!TextUtils.isEmpty(e2.getMessage())) {
                    Logger.m23808i(f18540d, e2.getMessage());
                }
                i2 = 1019;
                c7273c.m23709a(i2);
            } catch (Exception e3) {
                if (!TextUtils.isEmpty(e3.getMessage())) {
                    Logger.m23808i(f18540d, e3.getMessage());
                }
                c7273c.m23709a(1009);
            }
        }
        return c7273c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x007e A[Catch: all -> 0x0085, TRY_ENTER, TryCatch #2 {all -> 0x0085, blocks: (B:18:0x007e, B:19:0x0081, B:43:0x00af, B:45:0x00b4), top: B:8:0x001a }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    com.ironsource.sdk.precache.C7273c m23730a(java.lang.String r8, int r9, int r10, int r11) {
        /*
            Method dump skipped, instructions count: 352
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.sdk.precache.CallableC7276f.m23730a(java.lang.String, int, int, int):com.ironsource.sdk.precache.c");
    }

    /* renamed from: a */
    boolean m23731a(String str, String str2) throws Exception {
        return IronSourceStorageUtils.renameFile(str, str2);
    }

    /* renamed from: a */
    byte[] m23732a(InputStream inputStream) throws IOException {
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
