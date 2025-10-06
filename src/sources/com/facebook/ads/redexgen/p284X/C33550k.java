package com.facebook.ads.redexgen.p284X;

import android.text.TextUtils;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.facebook.ads.redexgen.X.0k */
/* loaded from: assets/audience_network.dex */
public final class C33550k {
    public static byte[] A00;
    public static String[] A01 = {"4Fi3cRKjKwjo", "pfwDmZC0EgnSHGG3akphHDiSxRpjxWfc", "OwKyFlCBYoW0NHpoiuFf2exuC", "FTixXnraWBf7yQ9sseM6khJqknPB2", "87lno6sBf8EnLpq9v2WrftgOrdI4V", "hcLSbPhFObKmfxN2jEGb0Jf71EM4", "MV7VLhl", "AE1L1nhQpeYYJvXkfFkincgpQRIdvuit"};

    public static String A02(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A00, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 56);
        }
        return new String(copyOfRange);
    }

    public static void A05() {
        A00 = new byte[]{101, 64, 4, 77, 87, 4, 77, 74, 82, 69, 72, 77, 64, 69, 80, 65, 64, 4, 83, 77, 80, 76, 75, 81, 80, 4, 80, 75, 79, 65, 74, 10, 10, 27, 2, 39, 38, 55, 38, 32, 55, 42, 44, 45, 28, 48, 55, 49, 42, 45, 36, 48, 35, 36, 60, 43, 38, 35, 46, 43, 62, 35, 37, 36, 21, 40, 47, 34, 43, 60, 35, 37, 56, 98, 115, 96, 97, 123, 124, 117};
    }

    static {
        A05();
    }

    public static EnumC33530i A00(JSONObject jSONObject) {
        return EnumC33530i.A00(jSONObject.optString(A02(52, 21, 114)));
    }

    public static C5541ax A01(C5371YA c5371ya, JSONObject jSONObject, String str) {
        return new C5541ax(jSONObject, c5371ya, str);
    }

    public static Collection<String> A03(C5371YA c5371ya, JSONObject jSONObject) {
        JSONArray jSONArray = null;
        try {
            String detectionStringJSON = jSONObject.optString(A02(35, 17, 123));
            if (!TextUtils.isEmpty(detectionStringJSON)) {
                JSONArray detectionStringsArray = new JSONArray(detectionStringJSON);
                jSONArray = detectionStringsArray;
            }
        } catch (JSONException e2) {
            c5371ya.A07().A9M(A02(73, 7, 42), C37847x.A2B, new C37857y(e2));
        }
        return A04(jSONArray);
    }

    public static Collection<String> A04(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return null;
        }
        HashSet hashSet = new HashSet();
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            hashSet.add(jSONArray.optString(i2));
        }
        return hashSet;
    }

    public static boolean A06(C5371YA c5371ya, InterfaceC33540j interfaceC33540j, InterfaceC4419If interfaceC4419If) {
        EnumC33530i A77 = interfaceC33540j.A77();
        if (A77 != null) {
            EnumC33530i invalidationBehavior = EnumC33530i.A03;
            if (A77 != invalidationBehavior) {
                boolean packageInstalled = false;
                Collection<String> A6g = interfaceC33540j.A6g();
                if (A6g == null || A6g.isEmpty()) {
                    return false;
                }
                Iterator<String> it = A6g.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (C4562L3.A04(c5371ya, it.next())) {
                        packageInstalled = true;
                        break;
                    }
                }
                EnumC33530i invalidationBehavior2 = EnumC33530i.A02;
                if (packageInstalled != (A77 == invalidationBehavior2)) {
                    return false;
                }
                String A6N = interfaceC33540j.A6N();
                boolean isEmpty = TextUtils.isEmpty(A6N);
                String[] strArr = A01;
                String clientToken = strArr[7];
                if (clientToken.charAt(25) != strArr[1].charAt(25)) {
                    throw new RuntimeException();
                }
                A01[2] = "Y0XUyINdugWnNFuKX72emGLWk";
                if (!isEmpty) {
                    interfaceC4419If.A9T(A6N, null);
                    return true;
                }
                c5371ya.A07().A9M(A02(32, 3, 83), C37847x.A0Z, new C37857y(A02(0, 32, 28)));
                return true;
            }
        }
        return false;
    }
}
