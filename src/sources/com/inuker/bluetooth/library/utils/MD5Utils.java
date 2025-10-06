package com.inuker.bluetooth.library.utils;

import com.mbridge.msdk.foundation.tools.SameMD5;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;

/* loaded from: classes3.dex */
public class MD5Utils {
    public static byte[] MD5_12(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(SameMD5.TAG);
            messageDigest.update(str.getBytes(), 0, str.length());
            byte[] digest = messageDigest.digest();
            int length = digest.length;
            if (length >= 12) {
                int i2 = length / 2;
                return Arrays.copyOfRange(digest, i2 - 6, i2 + 6);
            }
            return ByteUtils.EMPTY_BYTES;
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }
}
