package com.bykv.p106vk.openvk.component.video.p107a.p120e;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

/* compiled from: VideoFilesUtils.java */
/* renamed from: com.bykv.vk.openvk.component.video.a.e.b */
/* loaded from: classes.dex */
public class C1918b {
    /* renamed from: a */
    public static long m10502a(String str, String str2) {
        File m10505c = m10505c(str, str2);
        if (m10505c.exists()) {
            return m10505c.length();
        }
        File m10504b = m10504b(str, str2);
        if (m10504b.exists()) {
            return m10504b.length();
        }
        return 0L;
    }

    /* renamed from: b */
    public static File m10504b(String str, String str2) {
        File file = new File(str);
        if (file.isFile()) {
            file.delete();
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        return new File(file, str2 + ".temp");
    }

    /* renamed from: c */
    public static File m10505c(String str, String str2) {
        File file = new File(str);
        if (file.isFile()) {
            file.delete();
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        return new File(file, str2);
    }

    /* renamed from: a */
    public static void m10503a(RandomAccessFile randomAccessFile, byte[] bArr, int i2, int i3, String str) throws IOException {
        try {
            randomAccessFile.seek(i2);
            randomAccessFile.write(bArr, 0, i3);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
