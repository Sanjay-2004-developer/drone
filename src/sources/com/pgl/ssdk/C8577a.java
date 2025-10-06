package com.pgl.ssdk;

import android.content.Context;
import java.io.Closeable;
import java.io.IOException;
import java.util.zip.ZipFile;

/* renamed from: com.pgl.ssdk.a */
/* loaded from: classes4.dex */
public class C8577a {
    /* renamed from: a */
    public static int m29032a(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (Throwable unused) {
            return 0;
        }
    }

    /* renamed from: a */
    public static void m29033a(long j2) {
        try {
            Thread.currentThread();
            Thread.sleep(j2);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public static void m29034a(Closeable closeable) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (IOException unused) {
        }
    }

    /* renamed from: a */
    public static void m29035a(ZipFile zipFile) {
        if (zipFile == null) {
            return;
        }
        try {
            zipFile.close();
        } catch (IOException unused) {
        }
    }
}
