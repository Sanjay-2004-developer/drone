package com.facebook.ads.redexgen.p284X;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.res.AssetManager;
import android.os.Build;
import android.text.TextUtils;
import com.facebook.ads.internal.dynamicloading.DynamicLoader;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory;
import com.ironsource.mediationsdk.logger.IronSourceError;
import dalvik.system.InMemoryDexClassLoader;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.p433io.encoding.Base64;
import okio.Utf8;
import org.json.JSONException;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* renamed from: com.facebook.ads.redexgen.X.1t */
/* loaded from: assets/audience_network.dex */
public final class C34251t {
    public static byte[] A00;
    public static final AtomicBoolean A01;

    public static String A01(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A00, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 36);
        }
        return new String(copyOfRange);
    }

    public static void A07() {
        A00 = new byte[]{69, 24, 2, 12, 5, 124, 103, 38, 32, 124, 5, 99, 18, 120, 7, 30, 57, 10, 30, Base64.padSymbol, 37, 16, 33, 25, 42, 5, 125, 38, 123, 50, 57, 29, 35, 5, 37, 59, 5, 123, 31, Byte.MAX_VALUE, 10, 5, 38, Byte.MAX_VALUE, 25, 103, 43, 13, 117, Byte.MAX_VALUE, 104, 116, 113, 121, 72, 111, 119, 96, 109, 104, 101, 33, 98, 100, 115, 117, 59, 33, 18, 53, 45, 58, 55, 50, Utf8.REPLACEMENT_BYTE, 123, 40, 50, 60, 53, 52, 48, 48, 59, 48, 19, 56, 55, 59, 30, 18, 8, 17, 18, 16, 62, 64, 14, 73, 59, 56, 40, 60, Utf8.REPLACEMENT_BYTE, 56, 56, 54, 58, 56, 40, 65, 56, 52, 48, 48, 59, 58, 30, 50, 58, 56, 40, 60, 56, 10, 33, 19, 72, 35, 64, 49, Base64.padSymbol, 54, 3, 13, 10, 43, 16, 20, 33, 55, 43, Utf8.REPLACEMENT_BYTE, 17, 115, Utf8.REPLACEMENT_BYTE, 50, 29, 27, 76, 78, 9, 33, 50, 11, 76, 55, 23, 42, 49, 3, 11, 44, 45, 19, 0, 20, Utf8.REPLACEMENT_BYTE, 27, 72, 55, 47, 20, 13, 27, 29, 28, 60, 20, 76, 55, 22, 43, 72, 22, 17, 9, 40, 32, 51, 18, 73, 41, 50, 53, 15, 17, 8, 56, 1, 28, 28, 28, 86, 27, 82, 10, 58, 22, 115, 79, 19, 55, 17, 56, 56, 47, 1, 86, 56, 43, 41, 65, 40, 20, 29, 29, 27, 9, 46, 31, 51, 56, 26, 20, 60, 47, 40, 64, 19, 64, 62, 21, 16, 76, 23, 29, 62, 13, 59, 40, 35, 55, 76, 51, 35, 82, 79, 31, 59, 54, 65, 16, 8, 52, 18, 40, 26, 43, 73, 20, 1, 75, 53, 115, 33, 77, 22, 51, 45, 53, 24, 10, 43, 74, 42, 21, 46, 15, 73, 24, 44, Utf8.REPLACEMENT_BYTE, 72, 52, 20, Base64.padSymbol, 27, 22, 41, 27, 17, 48, 64, 74, 43, 86, 18, 59, 42, 10, 62, 18, 44, 19, 47, 52, 75, 32, 27, 31, 77, 47, 52, 12, 29, 53, 13, 51, 12, 78, 60, 86, 32, 15, 1, 19, 76, 47, 115, 26, 11, 73, 46, 11, 65, 31, 18, 12, 12, 43, 13, 21, 12, 24, 43, 86, 40, 79, 30, 8, 28, 16, 55, 10, 23, 11, 58, 48, 60, 77, 77, 33, 33, 82, Base64.padSymbol, 75, 78, 64, 9, 43, 33, 17, 58, 33, 72, 11, 30, 54, 48, 22, 56, 20, 9, 35, 0, 24, 3, 30, 55, Base64.padSymbol, 15, 26, 43, 115, 19, 73, 45, 13, 26, 28, 20, 79, 41, Base64.padSymbol, 17, 40, 16, 78, 45, 32, 1, 65, 35, 44, 18, 77, 73, 76, 82, 31, 8, Base64.padSymbol, 48, 17, 60, 3, 51, 10, 64, 53, 43, 73, 44, 44, 11, 64, 26, 30, 20, 16, 8, 74, 56, 18, 45, 53, 78, 28, 18, 28, 15, 44, 50, 41, 35, Base64.padSymbol, 55, 29, 115, 64, 40, 48, Base64.padSymbol, 56, 40, 56, 59, 115, 80, 115, 123, Utf8.REPLACEMENT_BYTE, 94, 79, 86, 37, Utf8.REPLACEMENT_BYTE, 117, 116, 102, 124, 103, 110, 29, 26, 25, Utf8.REPLACEMENT_BYTE, 36, 45, 94, 89, 90, 27, 5, 24, 4, 62, Utf8.REPLACEMENT_BYTE, 45, 69, 126, 99, 101, 96, 96, Byte.MAX_VALUE, 98, 100, 117, 116, 48, 121, 126, 99, 100, 113, 124, 124, 117, 98, 71, 124, 97, 103, 98, 98, 125, 96, 102, 119, 118, 50, 100, 119, 96, 97, 123, 125, 124, 22, 100, 15, 32, 89, 72, 47, Base64.padSymbol, Base64.padSymbol, 43, 58, Base64.padSymbol, 17, 97, 47, 59, 42, 39, 43, 32, 45, 43, 17, 32, 43, 58, 57, 33, 60, 37, 96, 42, 43, 54, 96, 42, 47, 58, 14, 1, 124, 112, 114, 49, 126, 113, 123, 109, 112, 118, 123, 49, 105, 122, 113, 123, 118, 113, 120, 14, 2, 0, 67, 11, 12, 14, 8, 15, 2, 2, 6, 67, 12, 9, 30, 67, 4, 3, 25, 8, 31, 3, 12, 1, 67, 9, 20, 3, 12, 0, 4, 14, 1, 2, 12, 9, 4, 3, 10, 67, 41, 20, 3, 12, 0, 4, 14, 33, 2, 12, 9, 8, 31, 36, 0, 29, 1, 112, 124, 126, Base64.padSymbol, 117, 114, 112, 118, 113, 124, 124, 120, Base64.padSymbol, 114, 119, 96, Base64.padSymbol, 122, 125, 103, 118, 97, 125, 114, Byte.MAX_VALUE, Base64.padSymbol, 96, 118, 103, 103, 122, 125, 116, 96, Base64.padSymbol, 82, 119, 64, 119, 120, 69, 118, 97, 96, 122, 124, 125, 28, 16, 18, 81, 25, 30, 28, 26, 29, 16, 16, 20, 81, 20, 30, 11, 30, 17, 30, 73, 78, 65, 114, 89, 72, 94, 89, 22, 30, 6, 6, 26, 45, 43, 88, 80, 79, 64, 88, 87, 77, 17, 1, 1, 15, 13, 51, 57, 58, 39, 38, 44, 35, 57, 74, 64, 80, 34, 40, 56, 43, 53, 48, 58, 14, 11, 11, 13, 8, 8, 15, 89, 90, 84, 75, 83, 84, 1, 2, 1, 26, 112, 101, 112, 107, 51, Utf8.REPLACEMENT_BYTE, 69, 77, 90, 27, 7, 7, 90, 87, 79, 77, 84, 4, 77, 67, 116, 116, 100, 108, 99, 18, 18, 2, 21, 43, 43, 54, 110, 110, 118, 126, 69, 69, 66, 82, 83, 83, 81, 68, 104, 123, 108, 81, 83};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x034f: INVOKE 
      (r5 I:com.facebook.ads.redexgen.X.Y9)
      (r3 I:org.json.JSONObject)
      (r1 I:java.lang.String)
      (r0 I:int)
      (r4 I:org.json.JSONObject)
     STATIC call: com.facebook.ads.redexgen.X.1t.A0A(com.facebook.ads.redexgen.X.Y9, org.json.JSONObject, java.lang.String, int, org.json.JSONObject):void A[MD:(com.facebook.ads.redexgen.X.Y9, org.json.JSONObject, java.lang.String, int, org.json.JSONObject):void (m)], block:B:96:0x0349 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x035a: INVOKE 
      (r5 I:com.facebook.ads.redexgen.X.Y9)
      (r3 I:org.json.JSONObject)
      (r1 I:java.lang.String)
      (r0 I:int)
      (r4 I:org.json.JSONObject)
     STATIC call: com.facebook.ads.redexgen.X.1t.A0A(com.facebook.ads.redexgen.X.Y9, org.json.JSONObject, java.lang.String, int, org.json.JSONObject):void A[MD:(com.facebook.ads.redexgen.X.Y9, org.json.JSONObject, java.lang.String, int, org.json.JSONObject):void (m)], block:B:99:0x0354 */
    public static void A09(C5370Y9 c5370y9, String str) {
        C5370Y9 A0A;
        C5370Y9 A0A2;
        String A012 = A01(752, 3, 26);
        JSONObject A06 = A06(str);
        if (A06 == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            int optInt = A06.optInt(A01(791, 4, 72), -1);
            int optInt2 = A06.optInt(A01(795, 4, 57), -1);
            String optString = A06.optString(A01(554, 2, 28), A01(556, 32, 106));
            boolean z = A06.optBoolean(A01(IMediaPlayer.MEDIA_INFO_NOT_SEEKABLE, 3, 14), true) && !c5370y9.A04().A8o();
            boolean optBoolean = A06.optBoolean(A01(741, 3, 86), true);
            boolean optBoolean2 = A06.optBoolean(A01(842, 2, 3), true);
            boolean optBoolean3 = A06.optBoolean(A01(757, 3, 76), false);
            boolean optBoolean4 = A06.optBoolean(A01(785, 3, 17), false);
            boolean optBoolean5 = A06.optBoolean(A01(764, 4, 110), false);
            boolean optBoolean6 = A06.optBoolean(A01(760, 4, 123), false);
            boolean optBoolean7 = A06.optBoolean(A01(768, 3, 2), false);
            boolean optBoolean8 = A06.optBoolean(A01(771, 4, 106), false);
            boolean optBoolean9 = A06.optBoolean(A01(781, 4, 69), false);
            boolean optBoolean10 = A06.optBoolean(A01(778, 3, 70), false);
            boolean optBoolean11 = A06.optBoolean(A01(775, 3, 125), true);
            boolean optBoolean12 = A06.optBoolean(A01(788, 3, 3), true);
            int i2 = Build.VERSION.SDK_INT;
            String A013 = A01(804, 3, 80);
            if (i2 < 26) {
                if (optBoolean4) {
                    jSONObject.put(A013, false);
                    A0A(c5370y9, jSONObject, A01(479, 9, 59) + Build.VERSION.SDK_INT, 1005, A06);
                    return;
                }
                return;
            }
            jSONObject.put(A013, true);
            String A014 = A01(714, 19, 91);
            if (!optBoolean3 && A014.equals(c5370y9.getPackageName())) {
                A0A(c5370y9, jSONObject, A01(808, 7, 0), 1008, A06);
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            PackageManager packageManager = c5370y9.getPackageManager();
            if (packageManager == null) {
                return;
            }
            try {
                PackageInfo packageInfo = packageManager.getPackageInfo(A014, 64);
                jSONObject.put(A012, true);
                String str2 = packageInfo != null ? packageInfo.versionName : null;
                if (optBoolean7) {
                    jSONObject.put(A01(755, 2, 83), str2);
                }
                if (A0B(optInt, optInt2, str2)) {
                    if (optBoolean8) {
                        A0A(c5370y9, jSONObject, A01(531, 19, 54), 1001, A06);
                        return;
                    }
                    return;
                }
                String A02 = A02(c5370y9);
                if (optBoolean9) {
                    jSONObject.put(A01(750, 2, 13), A02);
                }
                if (z && !A01(590, 19, 59).equals(A02)) {
                    if (optBoolean10) {
                        A0A(c5370y9, jSONObject, A01(510, 21, 52) + A02, 1002, A06);
                        return;
                    }
                    return;
                }
                if (optBoolean12) {
                    jSONObject.put(A01(824, 3, 123), System.currentTimeMillis() - currentTimeMillis);
                }
                String A03 = A03(packageInfo);
                if (!A01(5, 44, 108).equals(A03)) {
                    if (optBoolean11) {
                        A0A(c5370y9, jSONObject, A01(54, 14, 37) + A03, 1003, A06);
                        return;
                    }
                    return;
                }
                if (optBoolean12) {
                    jSONObject.put(A01(831, 4, 21), System.currentTimeMillis() - currentTimeMillis);
                }
                Context createPackageContext = c5370y9.createPackageContext(A014, 3);
                ByteArrayOutputStream A002 = A00(createPackageContext.getAssets(), optString);
                ByteBuffer wrap = ByteBuffer.wrap(A002.toByteArray());
                if (optBoolean12) {
                    jSONObject.put(A01(827, 4, 62), System.currentTimeMillis() - currentTimeMillis);
                }
                if (!A0C(createPackageContext, A002, optString)) {
                    A0A(c5370y9, jSONObject, A01(68, 12, 127), 1006, A06);
                    return;
                }
                if (optBoolean12) {
                    jSONObject.put(A01(820, 4, 66), System.currentTimeMillis() - currentTimeMillis);
                }
                InMemoryDexClassLoader inMemoryDexClassLoader = new InMemoryDexClassLoader(wrap, DynamicLoaderFactory.class.getClassLoader());
                jSONObject.put(A01(744, 2, 70), true);
                if (optBoolean) {
                    jSONObject.put(A01(588, 2, 73), inMemoryDexClassLoader.loadClass(A01(IronSourceError.ERROR_BN_INSTANCE_RELOAD_TIMEOUT, 58, 73)).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]) instanceof DynamicLoader);
                    if (optBoolean12) {
                        jSONObject.put(A01(815, 5, 36), System.currentTimeMillis() - currentTimeMillis);
                    }
                }
                if (optBoolean2) {
                    jSONObject.put(A01(839, 3, 58), (String) inMemoryDexClassLoader.loadClass(A01(667, 47, 55)).getField(A01(49, 5, 25)).get(null));
                    if (optBoolean12) {
                        jSONObject.put(A01(835, 4, 3), System.currentTimeMillis() - currentTimeMillis);
                    }
                }
                A0A(c5370y9, jSONObject, null, -1, A06);
            } catch (PackageManager.NameNotFoundException e2) {
                if (optBoolean5) {
                    jSONObject.put(A012, false);
                    A0A(c5370y9, jSONObject, optBoolean6 ? e2.toString() : null, 1000, A06);
                }
            }
        } catch (FileNotFoundException e3) {
            A0A(A0A2, jSONObject, e3.toString(), 1004, A06);
        } catch (Throwable th) {
            A0A(A0A, jSONObject, th.toString(), 1007, A06);
        }
    }

    static {
        A07();
        A01 = new AtomicBoolean();
    }

    public static ByteArrayOutputStream A00(AssetManager assetManager, String str) throws IOException {
        InputStream open = assetManager.open(str);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] buffer = new byte[1024];
        while (true) {
            int read = open.read(buffer);
            if (read > 0) {
                byteArrayOutputStream.write(buffer, 0, read);
            } else {
                open.close();
                byteArrayOutputStream.flush();
                byteArrayOutputStream.close();
                return byteArrayOutputStream;
            }
        }
    }

    public static String A02(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null) {
            return null;
        }
        int i2 = Build.VERSION.SDK_INT;
        String A012 = A01(714, 19, 91);
        if (i2 >= 30) {
            try {
                return packageManager.getInstallSourceInfo(A012).getInstallingPackageName();
            } catch (PackageManager.NameNotFoundException unused) {
                return null;
            }
        }
        return packageManager.getInstallerPackageName(A012);
    }

    public static String A03(PackageInfo packageInfo) {
        String A012 = A01(0, 0, 103);
        if (packageInfo == null) {
            return A012;
        }
        try {
            Signature[] signatures = packageInfo.signatures;
            if (signatures.length == 0) {
                return A012;
            }
            return A04(signatures[0].toByteArray());
        } catch (NoSuchAlgorithmException unused) {
            return A012;
        }
    }

    public static String A04(byte[] bArr) throws NoSuchAlgorithmException {
        MessageDigest md = MessageDigest.getInstance(A01(491, 6, 11));
        byte[] publicKey = md.digest(bArr);
        return android.util.Base64.encodeToString(publicKey, 2);
    }

    public static PublicKey A05(String str) throws Exception {
        byte[] decode = android.util.Base64.decode(str.replaceAll(A01(552, 2, 119), A01(0, 0, 103)), 0);
        KeyFactory keyFactory = KeyFactory.getInstance(A01(488, 3, 3));
        return keyFactory.generatePublic(new X509EncodedKeySpec(decode));
    }

    public static JSONObject A06(String str) {
        if (str != null) {
            try {
                return new JSONObject(str);
            } catch (JSONException unused) {
                return null;
            }
        }
        return null;
    }

    public static void A08(C5370Y9 c5370y9, C38028F c38028f) {
        String dynamicLoadingTestPayload;
        if ((A01.getAndSet(true) && !c5370y9.A04().A8o()) || (dynamicLoadingTestPayload = c38028f.A08()) == null) {
            return;
        }
        new Thread(new C5490a8(c5370y9, dynamicLoadingTestPayload)).start();
    }

    public static void A0A(C5370Y9 c5370y9, JSONObject jSONObject, String str, int i2, JSONObject jSONObject2) {
        String A012 = A01(733, 8, 9);
        try {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put(A01(807, 1, 12), jSONObject);
            jSONObject3.put(A01(748, 2, 25), str);
            jSONObject3.put(A01(746, 2, 108), i2);
            jSONObject3.put(A01(799, 2, 120), jSONObject2);
            C37857y e2 = new C37857y(A012);
            e2.A05(jSONObject3);
            e2.A03(1);
            c5370y9.A07().A9N(A012, 3700, e2);
        } catch (JSONException unused) {
        }
    }

    public static boolean A0B(int i2, int i3, String str) {
        if ((i2 > 0 || i3 > 0) && !TextUtils.isEmpty(str)) {
            String[] split = str.split(A01(550, 2, 110));
            if (split.length > 0) {
                try {
                    int parseInt = Integer.parseInt(split[0]);
                    if (i3 > 0 && parseInt > i3) {
                        return true;
                    }
                    if (i2 > 0 && parseInt < i2) {
                        return true;
                    }
                } catch (NumberFormatException unused) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean A0C(Context context, ByteArrayOutputStream byteArrayOutputStream, String str) throws Exception {
        PublicKey A05 = A05(A01(80, 399, 93));
        java.security.Signature signature = java.security.Signature.getInstance(A01(497, 13, 72));
        signature.initVerify(A05);
        signature.update(byteArrayOutputStream.toByteArray());
        return signature.verify(A00(context.getAssets(), str + A01(0, 5, 79)).toByteArray());
    }
}
