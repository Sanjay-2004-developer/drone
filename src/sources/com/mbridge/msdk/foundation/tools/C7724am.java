package com.mbridge.msdk.foundation.tools;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.SecureRandom;

/* compiled from: Util.java */
/* renamed from: com.mbridge.msdk.foundation.tools.am */
/* loaded from: classes3.dex */
final class C7724am {

    /* compiled from: Util.java */
    /* renamed from: com.mbridge.msdk.foundation.tools.am$a */
    private static class a {

        /* renamed from: a */
        static final SecureRandom f21117a = new SecureRandom();

        /* renamed from: b */
        static final char[] f21118b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    }

    /* renamed from: a */
    static String m26323a() {
        byte[] bArr = new byte[16];
        a.f21117a.nextBytes(bArr);
        char[] cArr = new char[32];
        for (int i2 = 0; i2 < 16; i2++) {
            byte b2 = bArr[i2];
            int i3 = i2 << 1;
            cArr[i3] = a.f21118b[(b2 >> 4) & 15];
            cArr[i3 + 1] = a.f21118b[b2 & 15];
        }
        return new String(cArr);
    }

    /* renamed from: b */
    static int m26328b() {
        try {
            Class<?> cls = Class.forName("sun.misc.Unsafe");
            Field declaredField = cls.getDeclaredField("theUnsafe");
            declaredField.setAccessible(true);
            Method declaredMethod = cls.getDeclaredMethod("pageSize", new Class[0]);
            declaredMethod.setAccessible(true);
            return ((Integer) declaredMethod.invoke(declaredField.get(null), new Object[0])).intValue();
        } catch (Throwable unused) {
            return 4096;
        }
    }

    /* renamed from: a */
    static boolean m26326a(File file) throws IOException {
        if (file.isFile()) {
            return true;
        }
        File parentFile = file.getParentFile();
        return parentFile != null && (parentFile.isDirectory() || parentFile.mkdirs()) && file.createNewFile();
    }

    /* renamed from: b */
    static byte[] m26329b(File file) throws IOException {
        if (!file.isFile()) {
            return null;
        }
        long length = file.length();
        if ((length >> 32) != 0) {
            throw new IllegalArgumentException("file too large, path:" + file.getPath());
        }
        int i2 = (int) length;
        byte[] bArr = new byte[i2];
        m26325a(file, bArr, i2);
        return bArr;
    }

    /* renamed from: a */
    static void m26325a(File file, byte[] bArr, int i2) throws IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
        int i3 = 0;
        while (i3 < i2) {
            try {
                int read = randomAccessFile.read(bArr, i3, i2 - i3);
                if (read < 0) {
                    break;
                } else {
                    i3 += read;
                }
            } finally {
                m26324a(randomAccessFile);
            }
        }
    }

    /* renamed from: a */
    static boolean m26327a(File file, byte[] bArr) {
        File file2;
        try {
            file2 = new File(file.getParent(), file.getName() + ".tmp");
        } catch (Exception unused) {
        }
        if (!m26326a(file2)) {
            return false;
        }
        RandomAccessFile randomAccessFile = new RandomAccessFile(file2, "rw");
        try {
            randomAccessFile.setLength(bArr.length);
            randomAccessFile.write(bArr);
            m26324a(randomAccessFile);
            if (!file.exists() || file.delete()) {
                return file2.renameTo(file);
            }
            return false;
        } catch (Throwable th) {
            m26324a(randomAccessFile);
            throw th;
        }
    }

    /* renamed from: a */
    static void m26324a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: c */
    static void m26330c(File file) {
        try {
            if (file.exists()) {
                m26331d(file);
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: d */
    private static void m26331d(File file) {
        File[] listFiles;
        if (file.isDirectory() && (listFiles = file.listFiles()) != null) {
            for (File file2 : listFiles) {
                m26331d(file2);
            }
        }
        file.delete();
    }
}
