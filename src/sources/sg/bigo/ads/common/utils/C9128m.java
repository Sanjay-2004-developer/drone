package sg.bigo.ads.common.utils;

import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Random;
import sg.bigo.ads.common.p470k.C9080a;

/* renamed from: sg.bigo.ads.common.utils.m */
/* loaded from: classes4.dex */
public final class C9128m {
    /* renamed from: a */
    public static String m30754a(String str) {
        Random random = new Random();
        StringBuilder sb = new StringBuilder(16);
        sb.append(random.nextInt(99999999));
        sb.append(random.nextInt(99999999));
        while (sb.length() < 16) {
            sb.append('0');
        }
        if (sb.length() > 16) {
            sb.delete(16, sb.length());
        }
        String m30755b = m30755b(str + ((Object) sb));
        if (C9132q.m30789a((CharSequence) m30755b)) {
            C9080a.m30532a(0, SameMD5.TAG, "md5WithSalt is empty!");
            return m30755b;
        }
        char[] cArr = new char[48];
        for (int i2 = 0; i2 < 48; i2++) {
            int i3 = i2 / 3;
            int i4 = i2 % 3;
            if (i4 == 0) {
                cArr[i2] = m30755b.charAt(i3 * 2);
            } else if (i4 != 1) {
                cArr[i2] = m30755b.charAt((i3 * 2) + 1);
            } else {
                cArr[i2] = sb.charAt(i3);
            }
        }
        String str2 = new String(cArr);
        C9080a.m30531a(0, 3, SameMD5.TAG, "getMD5MixSalt, val=" + str + ", salt=" + ((Object) sb) + ", md5WithSalt=" + m30755b + ", md5MixSalt=" + str2);
        return str2;
    }

    /* renamed from: b */
    private static String m30755b(String str) {
        byte[] bArr;
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(SameMD5.TAG);
            messageDigest.update(str.getBytes(C7963C.UTF8_NAME));
            bArr = messageDigest.digest();
        } catch (UnsupportedEncodingException | NoSuchAlgorithmException unused) {
            bArr = null;
        }
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (byte b2 : bArr) {
            int i2 = b2 & 255;
            if (i2 <= 15) {
                sb.append(0);
            }
            sb.append(Integer.toHexString(i2));
        }
        return sb.toString().toLowerCase();
    }
}
