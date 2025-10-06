package com.bytedance.sdk.component.p178c;

import android.text.TextUtils;
import android.util.Base64;
import com.bytedance.sdk.component.utils.C2528l;
import com.ironsource.sdk.constants.C7199b;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: AES.java */
/* renamed from: com.bytedance.sdk.component.c.a */
/* loaded from: classes2.dex */
public class C2348a {

    /* renamed from: a */
    private static String f8034a;

    @Deprecated
    /* renamed from: a */
    public static String m12476a(String str, String str2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(str2.getBytes(), "AES");
            if (TextUtils.isEmpty(f8034a)) {
                f8034a = m12475a("AES/CBC/PKCS5Padding");
            }
            Cipher cipher = Cipher.getInstance(f8034a);
            cipher.init(1, secretKeySpec);
            return Base64.encodeToString(cipher.doFinal(str.getBytes(C7199b.f17716L)), 0);
        } catch (Throwable th) {
            C2528l.m13476b(th.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    public static String m12477a(String str, String str2, String str3) {
        SecretKeySpec secretKeySpec = new SecretKeySpec(str3.getBytes(), "AES");
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(1, secretKeySpec, new IvParameterSpec(str2.getBytes()));
            return Base64.encodeToString(cipher.doFinal(str.getBytes(C7199b.f17716L)), 0);
        } catch (Throwable th) {
            C2528l.m13485d(th.getMessage());
            return null;
        }
    }

    /* renamed from: b */
    public static String m12480b(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            byte[] decode = Base64.decode(str, 0);
            SecretKeySpec secretKeySpec = new SecretKeySpec(str3.getBytes(), "AES");
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(2, secretKeySpec, new IvParameterSpec(str2.getBytes()));
            return new String(cipher.doFinal(decode));
        } catch (Throwable th) {
            C2528l.m13485d(th.getMessage());
            return null;
        }
    }

    @Deprecated
    /* renamed from: b */
    public static String m12479b(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            byte[] decode = Base64.decode(str, 0);
            SecretKeySpec secretKeySpec = new SecretKeySpec(str2.getBytes(), "AES");
            if (TextUtils.isEmpty(f8034a)) {
                f8034a = m12475a("AES/CBC/PKCS5Padding");
            }
            Cipher cipher = Cipher.getInstance(f8034a);
            cipher.init(2, secretKeySpec);
            return new String(cipher.doFinal(decode));
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static String m12475a(String str) {
        int[] iArr = new int[str.length()];
        iArr[4] = 6;
        iArr[5] = 1;
        iArr[6] = 1;
        return new String(m12478a(str.getBytes(), iArr));
    }

    /* renamed from: a */
    public static byte[] m12478a(byte[] bArr, int[] iArr) {
        if (bArr == null || bArr.length == 0 || iArr == null || iArr.length == 0) {
            return bArr;
        }
        byte[] bArr2 = new byte[bArr.length];
        for (int i2 = 0; i2 < bArr.length; i2++) {
            bArr2[i2] = (byte) (bArr[i2] ^ iArr[i2 % iArr.length]);
        }
        return bArr2;
    }
}
