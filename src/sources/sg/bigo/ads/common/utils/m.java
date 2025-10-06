package sg.bigo.ads.common.utils;

import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Random;

/* loaded from: classes4.dex */
public final class m {
    public static String a(String str) {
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
        String b2 = b(str + ((Object) sb));
        if (q.a((CharSequence) b2)) {
            sg.bigo.ads.common.k.a.a(0, SameMD5.TAG, "md5WithSalt is empty!");
            return b2;
        }
        char[] cArr = new char[48];
        for (int i2 = 0; i2 < 48; i2++) {
            int i3 = i2 / 3;
            int i4 = i2 % 3;
            if (i4 == 0) {
                cArr[i2] = b2.charAt(i3 * 2);
            } else if (i4 != 1) {
                cArr[i2] = b2.charAt((i3 * 2) + 1);
            } else {
                cArr[i2] = sb.charAt(i3);
            }
        }
        String str2 = new String(cArr);
        sg.bigo.ads.common.k.a.a(0, 3, SameMD5.TAG, "getMD5MixSalt, val=" + str + ", salt=" + ((Object) sb) + ", md5WithSalt=" + b2 + ", md5MixSalt=" + str2);
        return str2;
    }

    private static String b(String str) {
        byte[] bArr;
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(SameMD5.TAG);
            messageDigest.update(str.getBytes(C.UTF8_NAME));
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
