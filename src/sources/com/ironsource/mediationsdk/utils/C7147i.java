package com.ironsource.mediationsdk.utils;

import android.text.TextUtils;
import android.util.Base64;
import com.ironsource.mediationsdk.logger.IronLog;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.io.UnsupportedEncodingException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;

/* renamed from: com.ironsource.mediationsdk.utils.i */
/* loaded from: classes3.dex */
public class C7147i {

    /* renamed from: a */
    public static final int f16822a = 1024;

    /* renamed from: b */
    public static final String f16823b = "RSA/ECB/PKCS1Padding";

    /* renamed from: a */
    public static String m22637a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return Base64.encodeToString(m22641a(str.getBytes(C7963C.UTF8_NAME), m22639a(str2)), 0).replaceAll(System.getProperty("line.separator"), "");
        } catch (Exception e2) {
            IronLog.INTERNAL.error("exception on string encryption error: " + e2.getMessage());
            e2.printStackTrace();
            return "";
        }
    }

    /* renamed from: a */
    public static KeyPair m22638a() {
        try {
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(f16823b);
            keyPairGenerator.initialize(1024);
            return keyPairGenerator.genKeyPair();
        } catch (NoSuchAlgorithmException e2) {
            IronLog.INTERNAL.error("exception on key generation error: " + e2.getMessage());
            throw new RuntimeException(e2);
        }
    }

    /* renamed from: a */
    private static RSAPublicKey m22639a(String str) throws NoSuchAlgorithmException, InvalidKeySpecException, UnsupportedEncodingException {
        return (RSAPublicKey) KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str, 0)));
    }

    /* renamed from: a */
    public static byte[] m22640a(byte[] bArr, PrivateKey privateKey) {
        try {
            Cipher cipher = Cipher.getInstance(f16823b);
            cipher.init(2, privateKey);
            return cipher.doFinal(bArr);
        } catch (Exception e2) {
            IronLog.INTERNAL.error("exception on decryption error: " + e2.getMessage());
            throw new RuntimeException(e2);
        }
    }

    /* renamed from: a */
    public static byte[] m22641a(byte[] bArr, PublicKey publicKey) {
        try {
            Cipher cipher = Cipher.getInstance(f16823b);
            cipher.init(1, publicKey);
            return cipher.doFinal(bArr);
        } catch (Exception e2) {
            IronLog.INTERNAL.error("exception on encryption error: " + e2.getMessage());
            throw new RuntimeException(e2);
        }
    }
}
