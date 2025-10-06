package sg.bigo.ads.common.utils;

import android.webkit.ValueCallback;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.io.UnsupportedEncodingException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import sg.bigo.ads.common.p470k.C9080a;

/* renamed from: sg.bigo.ads.common.utils.o */
/* loaded from: classes4.dex */
public final class C9130o {

    /* renamed from: a */
    private static final byte[] f26505a = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};

    /* renamed from: b */
    private static final byte[] f26506b = {1, 2, 3, 4, 5, 6, 7, 8, 9, 16, 17, 18, 19, 20, 21, 22};

    /* renamed from: a */
    public static String m30760a(String str, String str2) {
        return m30769c(str, str2);
    }

    /* renamed from: a */
    public static String m30761a(String str, String str2, ValueCallback<Exception> valueCallback) {
        try {
            byte[] m30767b = m30767b(str, str2, valueCallback);
            if (m30767b != null) {
                return new String(m30767b, C7963C.UTF8_NAME);
            }
            return null;
        } catch (Exception e2) {
            m30762a(valueCallback, e2);
            C9080a.m30532a(0, "SDKCipher", "Failed to decrypt data: ".concat(String.valueOf(str)));
            return null;
        }
    }

    /* renamed from: a */
    private static void m30762a(ValueCallback<Exception> valueCallback, Exception exc) {
        if (valueCallback != null) {
            valueCallback.onReceiveValue(exc);
        }
    }

    /* renamed from: a */
    public static byte[] m30763a(byte[] bArr) {
        return m30764a(bArr, f26506b);
    }

    /* renamed from: a */
    private static byte[] m30764a(byte[] bArr, byte[] bArr2) {
        if (bArr != null && bArr2 != null) {
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, "AES");
            IvParameterSpec ivParameterSpec = new IvParameterSpec(f26505a);
            try {
                Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
                cipher.init(1, secretKeySpec, ivParameterSpec);
                return cipher.doFinal(bArr);
            } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException e2) {
                m30762a((ValueCallback<Exception>) null, e2);
                if (e2 instanceof NoSuchAlgorithmException) {
                    C9080a.m30532a(0, "SDKCipher", "sdk cipher.encrypt failed, no such algorithm");
                    return bArr;
                }
                C9080a.m30532a(0, "SDKCipher", "sdk cipher.encrypt failed");
            }
        }
        return null;
    }

    /* renamed from: a */
    private static byte[] m30765a(byte[] bArr, byte[] bArr2, ValueCallback<Exception> valueCallback) {
        if (bArr != null && bArr2 != null) {
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, "AES");
            IvParameterSpec ivParameterSpec = new IvParameterSpec(f26505a);
            try {
                Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
                cipher.init(2, secretKeySpec, ivParameterSpec);
                return cipher.doFinal(bArr);
            } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException e2) {
                m30762a(valueCallback, e2);
                C9080a.m30532a(0, "SDKCipher", "sdk cipher.decrypt new key failed,input len:" + bArr.length + ",input data:" + Arrays.toString(bArr));
                if (e2 instanceof NoSuchAlgorithmException) {
                    return bArr;
                }
            }
        }
        return null;
    }

    /* renamed from: b */
    public static String m30766b(String str, String str2) {
        return m30761a(str, str2, (ValueCallback<Exception>) null);
    }

    /* renamed from: b */
    public static byte[] m30767b(String str, String str2, ValueCallback<Exception> valueCallback) {
        try {
            return m30765a(C9132q.m30794d(str), C9132q.m30794d(str2), valueCallback);
        } catch (Exception e2) {
            m30762a(valueCallback, e2);
            C9080a.m30532a(0, "SDKCipher", "Failed to decrypt data: ".concat(String.valueOf(str)));
            return null;
        }
    }

    /* renamed from: b */
    public static byte[] m30768b(byte[] bArr) {
        return m30765a(bArr, f26506b, (ValueCallback<Exception>) null);
    }

    /* renamed from: c */
    private static String m30769c(String str, String str2) {
        try {
            return C9132q.m30788a(m30764a(str.getBytes(C7963C.UTF8_NAME), C9132q.m30794d(str2)));
        } catch (UnsupportedEncodingException e2) {
            m30762a((ValueCallback<Exception>) null, e2);
            return null;
        }
    }
}
