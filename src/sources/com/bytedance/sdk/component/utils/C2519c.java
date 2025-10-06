package com.bytedance.sdk.component.utils;

import android.content.Context;
import android.content.pm.Signature;
import com.mbridge.msdk.foundation.tools.SameMD5;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: AppSigning.java */
/* renamed from: com.bytedance.sdk.component.utils.c */
/* loaded from: classes2.dex */
public class C2519c {

    /* renamed from: a */
    private static HashMap<String, ArrayList<String>> f8707a = new HashMap<>();

    /* renamed from: a */
    public static ArrayList<String> m13437a(Context context, String str) {
        ArrayList<String> arrayList = null;
        if (context != null && str != null) {
            String packageName = context.getPackageName();
            if (packageName == null) {
                return null;
            }
            if (f8707a.get(str) != null) {
                return f8707a.get(str);
            }
            arrayList = new ArrayList<>();
            try {
                for (Signature signature : m13438b(context, packageName)) {
                    String str2 = "error!";
                    if (SameMD5.TAG.equals(str)) {
                        str2 = m13436a(signature, SameMD5.TAG);
                    } else if ("SHA1".equals(str)) {
                        str2 = m13436a(signature, "SHA1");
                    } else if ("SHA256".equals(str)) {
                        str2 = m13436a(signature, "SHA256");
                    }
                    arrayList.add(str2);
                }
            } catch (Exception e2) {
                C2528l.m13485d(e2.toString());
            }
            f8707a.put(str, arrayList);
        }
        return arrayList;
    }

    /* renamed from: a */
    public static String m13435a(Context context) {
        StringBuilder sb = new StringBuilder();
        ArrayList<String> m13437a = m13437a(context, "SHA1");
        if (m13437a != null && m13437a.size() != 0) {
            for (int i2 = 0; i2 < m13437a.size(); i2++) {
                sb.append(m13437a.get(i2));
                if (i2 < m13437a.size() - 1) {
                    sb.append(",");
                }
            }
        }
        return sb.toString();
    }

    /* renamed from: b */
    private static Signature[] m13438b(Context context, String str) {
        try {
            return context.getPackageManager().getPackageInfo(str, 64).signatures;
        } catch (Exception e2) {
            C2528l.m13485d(e2.toString());
            return null;
        }
    }

    /* renamed from: a */
    private static String m13436a(Signature signature, String str) {
        byte[] byteArray = signature.toByteArray();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(str);
            if (messageDigest == null) {
                return "error!";
            }
            byte[] digest = messageDigest.digest(byteArray);
            StringBuilder sb = new StringBuilder();
            for (byte b2 : digest) {
                sb.append(Integer.toHexString((b2 & 255) | 256).substring(1, 3).toUpperCase());
                sb.append(":");
            }
            return sb.substring(0, sb.length() - 1).toString();
        } catch (Exception e2) {
            C2528l.m13485d(e2.toString());
            return "error!";
        }
    }
}
