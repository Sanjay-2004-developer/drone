package com.facebook.ads.redexgen.p284X;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import kotlin.p433io.encoding.Base64;
import okio.Utf8;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.objectweb.asm.Opcodes;

/* renamed from: com.facebook.ads.redexgen.X.14 */
/* loaded from: assets/audience_network.dex */
public final class C337414 {
    public static byte[] A00;
    public static String[] A01 = {"qHmRz", "buvn2cesYrN8zmkoMAJdpkbnyQRY3iAF", "x7vS8I9TWcDRkC3QyQGWlMzhObF4g2wW", "AIjy2jeTbkREqnWnmOA9dVfWABJZ", "IfUpOWHYsX9n2UOxpamTmBNI3XVXxi7a", "s9Ktc", "3piv7SWQV7vtTtwTZRFeo4G9v1NaSSob", "iW7v8IxehIW1LC67DBoujqNPrB3dw9pM"};

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static C337212 A01(C5371YA c5371ya, JSONObject jSONObject, String str, boolean z, int i2, int i3) {
        if (jSONObject == null) {
            return new C337212();
        }
        C4541Ki.A02(c5371ya, A02(0, 23, 77));
        String optString = jSONObject.optString(A02(371, 10, 84));
        int optInt = jSONObject.optInt(A02(116, 12, 73), 0);
        String optString2 = jSONObject.optString(A02(253, 13, 84));
        String A02 = C4559L0.A02(jSONObject, A02(266, 12, 117));
        Uri A002 = TextUtils.isEmpty(A02) ? null : C4535Kc.A00(A02);
        String A022 = C4559L0.A02(jSONObject, A02(128, 4, 27));
        String A012 = C4574LF.A01(A022);
        String A023 = C4559L0.A02(jSONObject, A02(101, 15, 115));
        String A024 = C4559L0.A02(jSONObject, A02(485, 5, 93));
        String A025 = C4559L0.A02(jSONObject, A02(477, 8, 5));
        String A026 = C4559L0.A02(jSONObject, A02(278, 8, 19));
        String A027 = C4559L0.A02(jSONObject, A02(431, 14, 38));
        String A028 = C4559L0.A02(jSONObject, A02(295, 16, 116));
        String A029 = C4559L0.A02(jSONObject, A02(445, 21, 93));
        String A0210 = C4559L0.A02(jSONObject, A02(87, 14, 42));
        String A0211 = C4559L0.A02(jSONObject, A02(351, 20, 77));
        String A0212 = C4559L0.A02(jSONObject, A02(335, 16, 70));
        String A0213 = C4559L0.A02(jSONObject, A02(318, 17, 98));
        String A0214 = C4559L0.A02(jSONObject, A02(132, 14, 22));
        C4197Ez A0215 = C4197Ez.A02(jSONObject, c5371ya);
        C4444J4 A003 = C4444J4.A00(jSONObject.optJSONObject(A02(286, 4, 64)));
        C4444J4 A004 = C4444J4.A00(jSONObject.optJSONObject(A02(290, 5, 93)));
        C4445J5 A005 = C4445J5.A00(jSONObject.optJSONObject(A02(466, 11, 125)));
        String A0216 = C4559L0.A02(jSONObject, A02(490, 15, 84));
        boolean optBoolean = jSONObject.optBoolean(A02(238, 15, 6));
        boolean optBoolean2 = jSONObject.optBoolean(A02(219, 19, 21));
        int optInt2 = jSONObject.optInt(A02(TTAdConstant.LANDING_PAGE_TYPE_CODE, 25, 21), 4);
        int optInt3 = jSONObject.optInt(A02(381, 25, 112), 0);
        int optInt4 = jSONObject.optInt(A02(569, 31, 30), 0);
        int optInt5 = jSONObject.optInt(A02(600, 26, 108), 1000);
        JSONObject optJSONObject = jSONObject.optJSONObject(A02(53, 15, 6));
        C4444J4 A006 = optJSONObject != null ? C4444J4.A00(optJSONObject) : null;
        String A0217 = C4559L0.A02(jSONObject, A02(68, 19, 17));
        EnumC33530i A007 = C33550k.A00(jSONObject);
        Collection<String> A03 = C33550k.A03(c5371ya, jSONObject);
        String A0218 = C4559L0.A02(jSONObject, A02(560, 9, 56));
        long optLong = jSONObject.optLong(A02(536, 24, 95), -1L);
        String A0219 = C4559L0.A02(jSONObject, A02(IronSourceError.ERROR_NON_EXISTENT_INSTANCE, 9, 77));
        String A0220 = A02(IronSourceError.ERROR_CODE_KEY_NOT_SET, 22, 61);
        EnumC4449J9 enumC4449J9 = !jSONObject.has(A0220) ? EnumC4449J9.A03 : jSONObject.optBoolean(A0220) ? EnumC4449J9.A05 : EnumC4449J9.A04;
        boolean optBoolean3 = jSONObject.optBoolean(A02(Opcodes.ARRAYLENGTH, 29, 72));
        int optInt6 = jSONObject.optInt(A02(154, 36, 110), 100);
        ArrayList arrayList = null;
        try {
            JSONArray optJSONArray = jSONObject.optJSONArray(A02(Opcodes.I2C, 8, 0));
            if (optJSONArray != null && optJSONArray.length() > 0) {
                int length = optJSONArray.length();
                ArrayList arrayList2 = new ArrayList(length);
                for (int i4 = 0; i4 < length; i4++) {
                    try {
                        arrayList2.add(A01(c5371ya, optJSONArray.getJSONObject(i4), str, true, i4, length));
                    } catch (JSONException e2) {
                        e = e2;
                        if (A01[6].charAt(19) != 'e') {
                            throw new RuntimeException();
                        }
                        String[] strArr = A01;
                        strArr[0] = "nA4Cb";
                        strArr[5] = "npWbY";
                        arrayList = arrayList2;
                        c5371ya.A07().A9M(A02(311, 7, 91), C37847x.A29, new C37857y(e));
                        Log.e(C5525ah.A0C, A02(23, 30, 50), e);
                        return new C337212(A0217, A012, A022, A023, A024, A025, A026, A027, A028, A029, A0210, A0211, A0212, A0213, A0214, A006, A0215, A003, A004, A005, A0218, A0219, optLong, enumC4449J9, z, i2, i3, arrayList, str, optString, optInt, optString2, A002, A0216, optBoolean, optBoolean2, optInt3, optInt2, optInt4, optInt5, A007, A03, optInt6, optBoolean3);
                    }
                }
                arrayList = arrayList2;
            }
        } catch (JSONException e3) {
            e = e3;
        }
        return new C337212(A0217, A012, A022, A023, A024, A025, A026, A027, A028, A029, A0210, A0211, A0212, A0213, A0214, A006, A0215, A003, A004, A005, A0218, A0219, optLong, enumC4449J9, z, i2, i3, arrayList, str, optString, optInt, optString2, A002, A0216, optBoolean, optBoolean2, optInt3, optInt2, optInt4, optInt5, A007, A03, optInt6, optBoolean3);
    }

    public static String A02(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A00, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 112);
        }
        return new String(copyOfRange);
    }

    public static void A03() {
        A00 = new byte[]{-2, 50, 33, 38, 34, 43, 32, 34, -35, 11, 34, 49, 52, 44, 47, 40, -35, 9, 44, 30, 33, 34, 33, -9, 16, 3, 4, 14, 7, -62, 22, 17, -62, 18, 3, 20, 21, 7, -62, 5, 3, 20, 17, 23, 21, 7, 14, -62, 6, 3, 22, 3, -48, -41, -38, -43, -39, -34, -27, -33, -39, -37, -23, -43, -33, -39, -27, -28, -30, -27, -32, -28, -23, -16, -22, -28, -26, -12, -32, -19, -22, -17, -20, -32, -10, -13, -19, -5, -2, -7, 14, 12, -5, 8, 13, 6, -5, 14, 3, 9, 8, 68, 71, 89, 72, 85, 87, 76, 86, 72, 85, 66, 81, 68, 80, 72, 26, 39, 24, 37, 40, 32, 40, 24, 45, 50, 41, 30, -19, -6, -17, 4, -23, -25, -14, -14, -27, -6, -11, -27, -25, -23, -6, -17, -11, -12, -45, -47, -30, -33, -27, -29, -43, -36, 65, 77, 76, 82, Utf8.REPLACEMENT_BYTE, 71, 76, 67, 80, Base64.padSymbol, 84, 71, 67, 85, Utf8.REPLACEMENT_BYTE, 64, 71, 74, 71, 82, 87, Base64.padSymbol, 65, 70, 67, 65, 73, Base64.padSymbol, 71, 76, 82, 67, 80, 84, Utf8.REPLACEMENT_BYTE, 74, 27, 39, 38, 44, 25, 33, 38, 29, 42, 23, 46, 33, 29, 47, 25, 26, 33, 36, 33, 44, 49, 23, 29, 38, 25, 26, 36, 29, 28, -22, -13, -26, -25, -15, -22, -28, -8, -13, -26, -11, -8, -19, -12, -7, -28, -15, -12, -20, -37, -28, -41, -40, -30, -37, -43, -20, -33, -37, -19, -43, -30, -27, -35, 41, 50, 39, 54, Base64.padSymbol, 52, 56, 41, 40, 35, 39, 52, 49, 75, 71, 70, 73, 68, 72, 84, 82, 82, 70, 83, 73, -21, -24, -28, -25, -17, -20, -15, -24, 25, 19, 31, 30, 54, 58, 46, 52, 50, 80, 77, 82, 79, 67, 72, 73, 87, 71, 86, 77, 84, 88, 77, 83, 82, 59, 44, Base64.padSymbol, 62, 52, 57, 50, 66, 51, 71, 69, 55, 49, 70, 68, 51, 64, 69, 62, 51, 70, 59, 65, 64, 38, 34, 23, 47, 21, 42, 40, 23, 36, 41, 34, 23, 42, 31, 37, 36, 45, 47, 44, 42, 44, 49, 34, 33, 28, 49, 47, 30, 43, 48, 41, 30, 49, 38, 44, 43, 54, 41, 53, 57, 41, 55, 56, 35, 45, 40, 83, 78, 65, 80, 83, 72, 79, 84, Utf8.REPLACEMENT_BYTE, 67, 79, 77, 80, 82, 69, 83, 83, Utf8.REPLACEMENT_BYTE, 81, 85, 65, 76, 73, 84, 89, -8, -13, -26, -11, -8, -19, -12, -7, -28, -15, -12, -20, -28, -23, -22, -15, -26, -2, -28, -8, -22, -24, -12, -13, -23, 9, 5, -7, -1, -9, 2, -11, -7, 5, 4, 10, -5, 14, 10, 64, Base64.padSymbol, 60, 59, 64, 60, Utf8.REPLACEMENT_BYTE, 50, 49, 44, 65, Utf8.REPLACEMENT_BYTE, 46, 59, 64, 57, 46, 65, 54, 60, 59, 96, 97, 78, 95, 76, 95, 78, 97, 86, 91, 84, -24, -22, -41, -23, -34, -23, -31, -38, 65, 54, 65, 57, 50, 57, 55, 41, 40, 35, 54, 41, 52, 51, 54, 56, 35, 57, 54, 48, 35, 22, 17, 18, 28, 12, 14, 34, 33, 28, 29, 25, 14, 38, 12, 18, 27, 14, 15, 25, 18, 17, 51, 38, 33, 34, 44, 28, 42, 45, 33, 69, 56, 51, 52, 62, 46, Utf8.REPLACEMENT_BYTE, 65, 52, 59, 62, 48, 51, 46, 66, 56, 73, 52, 46, 49, 72, 67, 52, 66, 30, 17, 12, 13, 23, 7, 29, 26, 20, 4, -9, -13, 5, -17, -16, -9, -6, -9, 2, 7, -19, -15, -10, -13, -15, -7, -19, -9, -4, -9, 2, -9, -17, -6, -19, -14, -13, -6, -17, 7, 82, 69, 65, 83, Base64.padSymbol, 62, 69, 72, 69, 80, 85, 59, Utf8.REPLACEMENT_BYTE, 68, 65, Utf8.REPLACEMENT_BYTE, 71, 59, 69, 74, 80, 65, 78, 82, Base64.padSymbol, 72};
        String[] strArr = A01;
        if (strArr[1].charAt(29) != strArr[4].charAt(29)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A01;
        strArr2[0] = "aYUm7";
        strArr2[5] = "aSssW";
    }

    static {
        A03();
    }

    public static C337212 A00(C5371YA c5371ya, JSONObject jSONObject, String str) {
        return A01(c5371ya, jSONObject, str, false, -1, 0);
    }
}
