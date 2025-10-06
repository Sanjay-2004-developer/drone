package com.facebook.ads.redexgen.p284X;

import android.os.AsyncTask;
import android.text.TextUtils;
import android.util.Log;
import java.net.URLEncoder;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* renamed from: com.facebook.ads.redexgen.X.R1 */
/* loaded from: assets/audience_network.dex */
public final class AsyncTaskC4932R1 extends AsyncTask<String, Void, C4933R2> {
    public static byte[] A05;
    public static String[] A06 = {"iMGBqiSHm2uYyOurEO", "JHkNge3qKUrOixxb", "Efd0ZU7p6XsOViiGEn9FTnCEMV0phXsZ", "Qqux8MYyckh5CceEy", "ksejtLtP", "6qwv67", "yXEFufBpuo", "JuPO8KFa"};
    public static final String A07;
    public static final Set<String> A08;
    public C37537S A00;
    public InterfaceC4911Qg A01;
    public InterfaceC4931R0 A02;
    public Map<String, String> A03;
    public Map<String, String> A04;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private final C4933R2 A00(String... strArr) {
        if (C4499K0.A02(this)) {
            return null;
        }
        try {
            String str = strArr[0];
            if (!TextUtils.isEmpty(str) && !A08.contains(str)) {
                String A02 = A02(str);
                Map<String, String> map = this.A03;
                if (map != null && !map.isEmpty()) {
                    for (Map.Entry<String, String> entry : this.A03.entrySet()) {
                        A02 = A03(A02, entry.getKey(), entry.getValue());
                    }
                }
                int i2 = 1;
                while (true) {
                    int i3 = i2 + 1;
                    if (i2 > 2) {
                        return null;
                    }
                    if (A06(A02)) {
                        return new C4933R2(this.A01);
                    }
                    i2 = i3;
                }
            }
            return null;
        } catch (Throwable th) {
            C4499K0.A00(th, this);
            return null;
        }
    }

    public static String A01(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A05, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 90);
        }
        return new String(copyOfRange);
    }

    public static void A04() {
        A05 = new byte[]{48, 0, 3, 57, 33, 22, 22, 11, 22, 68, 11, 20, 1, 10, 13, 10, 3, 68, 17, 22, 8, 94, 68, 122, 117, 122, 119, 116, 124, 44, 55, 46, 46};
    }

    static {
        A04();
        A07 = AsyncTaskC4932R1.class.getSimpleName();
        HashSet hashSet = new HashSet();
        A08 = hashSet;
        hashSet.add(A01(0, 1, 73));
        hashSet.add(A01(29, 4, 24));
    }

    public AsyncTaskC4932R1(C37537S c37537s) {
        this(c37537s, null, null);
    }

    public AsyncTaskC4932R1(C37537S c37537s, Map<String, String> extraData) {
        this(c37537s, extraData, null);
    }

    public AsyncTaskC4932R1(C37537S c37537s, Map<String, String> extraData, Map<String, String> postData) {
        this.A00 = c37537s;
        this.A03 = extraData != null ? new HashMap(extraData) : null;
        this.A04 = postData != null ? new HashMap(postData) : null;
    }

    private String A02(String str) {
        try {
            return A03(str, A01(23, 6, 65), C4559L0.A01(this.A00.A03().A5w()));
        } catch (Exception unused) {
            return str;
        }
    }

    private String A03(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            return str;
        }
        String A01 = A01(3, 1, 92);
        if (str.contains(A01)) {
            A01 = A01(1, 1, 124);
        }
        StringBuilder append = new StringBuilder().append(str).append(A01).append(str2);
        String prepend = A01(2, 1, 100);
        StringBuilder append2 = append.append(prepend);
        String prepend2 = URLEncoder.encode(str3);
        return append2.append(prepend2).toString();
    }

    private final void A05(C4933R2 response) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            InterfaceC4931R0 interfaceC4931R0 = this.A02;
            if (interfaceC4931R0 != null) {
                interfaceC4931R0.AE2(response);
            }
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    private boolean A06(String str) {
        InterfaceC4911Qg ADo;
        InterfaceC4912Qh A00 = C4930Qz.A00(this.A00);
        try {
            Map<String, String> map = this.A04;
            if (map == null || map.size() == 0) {
                ADo = A00.ADo(str, new C4926Qv());
            } else {
                C4926Qv params = new C4926Qv();
                params.A05(this.A04);
                ADo = A00.ADp(str, params.A08());
            }
            this.A01 = ADo;
        } catch (Exception e2) {
            Log.e(A07, A01(4, 19, 62) + str, e2);
        }
        InterfaceC4911Qg interfaceC4911Qg = this.A01;
        String[] strArr = A06;
        if (strArr[4].length() != strArr[7].length()) {
            throw new RuntimeException();
        }
        A06[2] = "iiLT70HajwBiOF9fGWlLisdNhF1wiwwV";
        return interfaceC4911Qg != null && interfaceC4911Qg.A7v() == 200;
    }

    public final void A07(InterfaceC4931R0 interfaceC4931R0) {
        this.A02 = interfaceC4931R0;
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ C4933R2 doInBackground(String[] strArr) {
        if (C4499K0.A02(this)) {
            return null;
        }
        try {
            return A00(strArr);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
            return null;
        }
    }

    @Override // android.os.AsyncTask
    public final void onCancelled() {
        InterfaceC4931R0 interfaceC4931R0 = this.A02;
        if (interfaceC4931R0 != null) {
            interfaceC4931R0.AE0();
        }
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ void onPostExecute(C4933R2 c4933r2) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A05(c4933r2);
        } catch (Throwable th) {
            if (A06[3].length() != 17) {
                throw new RuntimeException();
            }
            A06[2] = "KahWFkeddZk466vYoInqTxrEqXEaISmf";
            C4499K0.A00(th, this);
        }
    }
}
