package com.bykv.p106vk.openvk.component.video.api.p126f;

import android.text.TextUtils;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* compiled from: MD5.java */
/* renamed from: com.bykv.vk.openvk.component.video.api.f.b */
/* loaded from: classes.dex */
public class C1934b {

    /* renamed from: a */
    private static final MessageDigest f6194a = m10685a();

    /* renamed from: b */
    private static final char[] f6195b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    private C1934b() {
    }

    /* renamed from: a */
    private static MessageDigest m10685a() {
        try {
            return MessageDigest.getInstance("md5");
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static String m10683a(String str) {
        byte[] digest;
        MessageDigest messageDigest = f6194a;
        if (messageDigest == null || TextUtils.isEmpty(str)) {
            return "";
        }
        byte[] bytes = str.getBytes(Charset.forName(C7963C.UTF8_NAME));
        synchronized (C1934b.class) {
            digest = messageDigest.digest(bytes);
        }
        return m10684a(digest);
    }

    /* renamed from: a */
    public static String m10684a(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        char[] cArr = new char[bArr.length << 1];
        int i2 = 0;
        for (byte b2 : bArr) {
            int i3 = i2 + 1;
            char[] cArr2 = f6195b;
            cArr[i2] = cArr2[(b2 & 240) >> 4];
            i2 = i3 + 1;
            cArr[i3] = cArr2[b2 & 15];
        }
        return new String(cArr);
    }
}
