package com.mbridge.msdk.foundation.tools;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* compiled from: SameFileMD5.java */
/* renamed from: com.mbridge.msdk.foundation.tools.x */
/* loaded from: classes3.dex */
public class C7749x {

    /* renamed from: a */
    protected static char[] f21252a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: b */
    protected static MessageDigest f21253b = null;

    /* renamed from: c */
    private static String f21254c = "SameFileMD5";

    static {
        f21253b = null;
        try {
            f21253b = MessageDigest.getInstance(SameMD5.TAG);
        } catch (NoSuchAlgorithmException e2) {
            System.err.println(C7749x.class.getName() + "初始化失败，MessageDigest不支持MD5Util.");
            e2.printStackTrace();
        }
    }

    /* renamed from: a */
    public static String m26473a(File file) throws IOException {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        try {
            try {
                fileInputStream = new FileInputStream(file);
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e2) {
            e = e2;
        }
        try {
            f21253b.update(fileInputStream.getChannel().map(FileChannel.MapMode.READ_ONLY, 0L, file.length()));
            byte[] digest = f21253b.digest();
            String m26474a = m26474a(digest, 0, digest.length);
            fileInputStream.close();
            return m26474a;
        } catch (Exception e3) {
            e = e3;
            fileInputStream2 = fileInputStream;
            C7712aa.m26196b(f21254c, "FILE EXCEPTION", e);
            if (fileInputStream2 == null) {
                return "";
            }
            fileInputStream2.close();
            return "";
        } catch (Throwable th2) {
            th = th2;
            fileInputStream2 = fileInputStream;
            if (fileInputStream2 != null) {
                fileInputStream2.close();
            }
            throw th;
        }
    }

    /* renamed from: a */
    private static String m26474a(byte[] bArr, int i2, int i3) {
        StringBuffer stringBuffer = new StringBuffer(i3 * 2);
        int i4 = i3 + i2;
        while (i2 < i4) {
            byte b2 = bArr[i2];
            char[] cArr = f21252a;
            char c2 = cArr[(b2 & 240) >> 4];
            char c3 = cArr[b2 & 15];
            stringBuffer.append(c2);
            stringBuffer.append(c3);
            i2++;
        }
        return stringBuffer.toString();
    }
}
