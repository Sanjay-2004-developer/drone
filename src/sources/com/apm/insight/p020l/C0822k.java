package com.apm.insight.p020l;

import com.apm.insight.p016h.C0787a;
import java.io.Closeable;
import java.io.IOException;
import java.util.zip.ZipFile;

/* renamed from: com.apm.insight.l.k */
/* loaded from: classes.dex */
public final class C0822k {
    /* renamed from: a */
    public static void m1698a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: a */
    public static void m1699a(String str, int i2) {
        C0787a.m1448a("android.os.FileUtils", "setPermissions", str, Integer.valueOf(i2), -1, -1);
    }

    /* renamed from: a */
    public static void m1700a(ZipFile zipFile) {
        if (zipFile == null) {
            return;
        }
        try {
            zipFile.close();
        } catch (IOException unused) {
        }
    }
}
