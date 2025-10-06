package com.apm.insight.p016h;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import com.apm.insight.p020l.C0820i;
import com.apm.insight.p020l.C0822k;
import dalvik.system.BaseDexClassLoader;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* renamed from: com.apm.insight.h.c */
/* loaded from: classes.dex */
public class C0789c {

    /* renamed from: a */
    private static List<String> f1192a = new ArrayList();

    /* renamed from: a */
    public static String m1464a(Context context, String str, File file) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        String m1465a = m1465a(applicationInfo.sourceDir, str, file);
        if (m1465a == null) {
            return null;
        }
        for (String str2 : applicationInfo.splitSourceDirs) {
            m1465a = m1465a(str2, str, file);
            if (m1465a == null) {
                return null;
            }
        }
        try {
            ClassLoader classLoader = C0789c.class.getClassLoader();
            while (!(classLoader instanceof BaseDexClassLoader) && classLoader.getParent() != null) {
                classLoader = classLoader.getParent();
            }
            if (!(classLoader instanceof BaseDexClassLoader)) {
                return m1465a;
            }
            Field declaredField = BaseDexClassLoader.class.getDeclaredField("pathList");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(classLoader);
            Field declaredField2 = obj.getClass().getDeclaredField("nativeLibraryDirectories");
            declaredField2.setAccessible(true);
            for (String str3 : (String[]) declaredField2.get(obj)) {
                File file2 = new File(str3, System.mapLibraryName(str));
                if (file2.exists()) {
                    C0820i.m1671a(file2, file);
                    C0822k.m1699a(file.getAbsolutePath(), 493);
                    return null;
                }
            }
            return "not_found";
        } catch (Throwable th) {
            return th.getMessage();
        }
    }

    /* renamed from: a */
    public static String m1465a(String str, String str2, File file) {
        InputStream inputStream;
        ZipFile zipFile;
        String message;
        ZipEntry entry;
        FileOutputStream fileOutputStream = null;
        try {
            zipFile = new ZipFile(new File(str), 1);
            try {
                entry = zipFile.getEntry("lib/" + Build.CPU_ABI + "/" + System.mapLibraryName(str2));
            } catch (Throwable th) {
                th = th;
                inputStream = null;
            }
        } catch (Throwable th2) {
            th = th2;
            inputStream = null;
            zipFile = null;
        }
        if (entry == null) {
            int indexOf = Build.CPU_ABI.indexOf(45);
            StringBuilder sb = new StringBuilder("lib/");
            String str3 = Build.CPU_ABI;
            if (indexOf <= 0) {
                indexOf = Build.CPU_ABI.length();
            }
            sb.append(str3.substring(0, indexOf));
            sb.append("/");
            sb.append(System.mapLibraryName(str2));
            String sb2 = sb.toString();
            ZipEntry entry2 = zipFile.getEntry(sb2);
            if (entry2 == null) {
                message = "Library entry not found:" + sb2;
                C0822k.m1698a((Closeable) null);
                C0822k.m1698a((Closeable) null);
                C0822k.m1700a(zipFile);
                return message;
            }
            entry = entry2;
        }
        file.createNewFile();
        InputStream inputStream2 = zipFile.getInputStream(entry);
        try {
            FileOutputStream fileOutputStream2 = new FileOutputStream(file);
            try {
                byte[] bArr = new byte[4096];
                while (true) {
                    int read = inputStream2.read(bArr);
                    if (read <= 0) {
                        C0822k.m1699a(file.getAbsolutePath(), 493);
                        C0822k.m1698a(fileOutputStream2);
                        C0822k.m1698a(inputStream2);
                        C0822k.m1700a(zipFile);
                        return null;
                    }
                    fileOutputStream2.write(bArr, 0, read);
                }
            } catch (Throwable th3) {
                fileOutputStream = fileOutputStream2;
                inputStream = inputStream2;
                th = th3;
                try {
                    message = th.getMessage();
                    C0822k.m1698a(fileOutputStream);
                    C0822k.m1698a(inputStream);
                    C0822k.m1700a(zipFile);
                    return message;
                } catch (Throwable th4) {
                    C0822k.m1698a(fileOutputStream);
                    C0822k.m1698a(inputStream);
                    C0822k.m1700a(zipFile);
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            inputStream = inputStream2;
            th = th5;
        }
    }
}
