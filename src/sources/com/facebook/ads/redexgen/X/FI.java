package com.facebook.ads.redexgen.X;

import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.objectweb.asm.Opcodes;

/* loaded from: assets/audience_network.dex */
public final class FI extends AbstractC1322aw {
    public static byte[] A03;
    public static String[] A04 = {"eZwrQOnpnpQE2xbRo0zNjy7tlobdqdqH", "SFt7WwZUn", "NjRPf9lXQVcUlHZaPZ2tHyzwDKEOZm5m", "vsw9aGbGyLBdbL44W3z8tEYPUFR7w9", "bZApvv", "GYK1wV", "jBSwIULngy0dc0IzE6SbgF9ev3BAFzHy", "9HFC3JFq8"};
    public static final String A05;
    public final Uri A00;
    public final C1R A01;
    public final Map<String, String> A02;

    public static String A03(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A03, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            int i6 = (copyOfRange[i5] - i4) - 27;
            String[] strArr = A04;
            if (strArr[6].charAt(23) == strArr[0].charAt(23)) {
                throw new RuntimeException();
            }
            A04[3] = "uqLwDcTKX4SWJds2FMBMp5QNw2MnWtU";
            copyOfRange[i5] = (byte) i6;
        }
        return new String(copyOfRange);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private final List<Intent> A05() {
        List<C03880l> A042 = A04();
        ArrayList arrayList = new ArrayList();
        if (A042 != null) {
            Iterator<C03880l> it = A042.iterator();
            while (it.hasNext()) {
                Intent A00 = A00(it.next());
                if (A00 != null) {
                    arrayList.add(A00);
                }
            }
        }
        return arrayList;
    }

    public static void A06() {
        A03 = new byte[]{106, -105, -105, -108, -105, 69, -107, -122, -105, -104, -114, -109, -116, 69, -122, -107, -107, -104, -114, -103, -118, -124, -119, -122, -103, -122, -124, -97, -89, -86, -93, -94, 94, -78, -83, 94, -83, -82, -93, -84, 94, -85, -97, -80, -87, -93, -78, 94, -77, -80, -86, 120, 94, -29, -27, -5, 8, -2, 12, 9, 3, -2, -108, -95, -105, -91, -94, -100, -105, 97, -100, -95, -89, -104, -95, -89, 97, -108, -106, -89, -100, -94, -95, 97, 119, 124, 116, Byte.MAX_VALUE, -94, -81, -91, -77, -80, -86, -91, 111, -86, -81, -75, -90, -81, -75, 111, -94, -92, -75, -86, -80, -81, 111, -105, -118, -122, -104, -8, 7, 7, 10, 0, 11, -4, -10, -5, -8, 11, -8, -3, -15, 2, -5, -11, 4, -54, -65, -65, -12, -11, 4, -15, -7, -4, 3, -49, -7, -12, -51, -75, 3, -26, -25, -36, -27, -36, -37, -42, -37, -36, -36, -25, -29, -32, -27, -30, -108, -107, -118, -109, -118, -119, -124, -104, -103, -108, -105, -118, -124, -117, -122, -111, -111, -121, -122, -120, -112, -124, -102, -105, -111, -38, -37, -48, -39, -48, -49, -54, -34, -33, -38, -35, -48, -54, -32, -35, -41, -70, -85, -68, -67, -77, -72, -79, -51, -50, -55, -52, -65, -71, -61, -66, -10, -9, -14, -11, -24, -30, -8, -11, -17, -96, -95, -100, -97, -110, -116, -94, -97, -103, -116, -92, -110, -113, -116, -109, -114, -103, -103, -113, -114, -112, -104, -90, -105, -98, 108, -72, -87, -80, -76, -74, -77, -79, -76, -72, 126};
    }

    static {
        A06();
        A05 = FI.class.getSimpleName();
    }

    public FI(YA ya, InterfaceC0812If interfaceC0812If, String str, Uri uri, Map<String, String> extraData, C03890n c03890n, boolean z, C1R c1r) {
        super(ya, interfaceC0812If, str, c03890n, z);
        this.A00 = uri;
        this.A02 = extraData;
        this.A01 = c1r;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0048, code lost:
    
        if (r3.startsWith(r0) != false) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private android.content.Intent A00(com.facebook.ads.redexgen.X.C03880l r10) {
        /*
            Method dump skipped, instructions count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.FI.A00(com.facebook.ads.redexgen.X.0l):android.content.Intent");
    }

    private Intent A01(C03880l c03880l) {
        Intent intent = new Intent(A03(88, 26, 38));
        intent.addFlags(268435456);
        if (!TextUtils.isEmpty(c03880l.A05()) && !TextUtils.isEmpty(c03880l.A04())) {
            intent.setComponent(new ComponentName(c03880l.A05(), c03880l.A04()));
        }
        if (!TextUtils.isEmpty(c03880l.A03())) {
            intent.setData(C0858Kc.A00(c03880l.A03()));
        }
        return intent;
    }

    private final Uri A02() {
        String queryParameter = this.A00.getQueryParameter(A03(219, 9, 104));
        if (!TextUtils.isEmpty(queryParameter)) {
            return C0858Kc.A00(queryParameter);
        }
        Uri uri = this.A00;
        String storeUrl = A03(211, 8, 63);
        String storeId = uri.getQueryParameter(storeUrl);
        Locale locale = Locale.US;
        Object[] objArr = {storeId};
        String storeUrl2 = A03(126, 22, 117);
        return C0858Kc.A00(String.format(locale, storeUrl2, objArr));
    }

    private List<C03880l> A04() {
        String queryParameter = this.A00.getQueryParameter(A03(114, 12, 124));
        if (TextUtils.isEmpty(queryParameter)) {
            return null;
        }
        String appsiteDataString = A03(53, 2, 109);
        if (appsiteDataString.equals(queryParameter)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            JSONObject jSONObject = new JSONObject(queryParameter);
            String appsiteDataString2 = A03(55, 7, 127);
            JSONArray optJSONArray = jSONObject.optJSONArray(appsiteDataString2);
            if (optJSONArray != null) {
                for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                    C03880l A00 = C03880l.A00(optJSONArray.optJSONObject(i2));
                    if (A00 != null) {
                        arrayList.add(A00);
                    }
                }
            }
        } catch (JSONException e2) {
            InterfaceC05667w A07 = ((AbstractC03830g) this).A00.A07();
            int i3 = C05677x.A23;
            C05687y c05687y = new C05687y(e2);
            String appsiteDataString3 = A03(204, 7, 47);
            A07.A9M(appsiteDataString3, i3, c05687y);
            String str = A05;
            String appsiteDataString4 = A03(0, 26, 10);
            Log.w(str, appsiteDataString4, e2);
        }
        return arrayList;
    }

    private boolean A07() {
        List<Intent> appLaunchIntents = A05();
        if (appLaunchIntents == null) {
            return false;
        }
        Iterator<Intent> it = appLaunchIntents.iterator();
        while (it.hasNext()) {
            if (KN.A0B(((AbstractC03830g) this).A00, it.next())) {
                return true;
            }
        }
        return false;
    }

    private boolean A08() throws KL {
        KZ kz = new KZ();
        try {
            KZ.A0C(kz, ((AbstractC03830g) this).A00, A02(), ((AbstractC03830g) this).A02);
            return true;
        } catch (Exception unused) {
            String str = A03(26, 27, 35) + this.A00.toString();
            String queryParameter = this.A00.getQueryParameter(A03(228, 22, 18));
            if (queryParameter != null && queryParameter.length() > 0) {
                KZ.A0C(kz, ((AbstractC03830g) this).A00, C0858Kc.A00(queryParameter), ((AbstractC03830g) this).A02);
                return false;
            }
            return false;
        }
    }

    public static boolean A09(YA ya, String str) {
        if (Build.VERSION.SDK_INT >= 30 && str != null) {
            boolean A1f = IP.A1f(ya);
            if (A04[3].length() == 13) {
                throw new RuntimeException();
            }
            String[] strArr = A04;
            strArr[7] = "1LqNNd92i";
            strArr[1] = "QkgxMECyk";
            if (A1f) {
                return true;
            }
        }
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC03830g
    public final EnumC03820f A0A() {
        EnumC03820f enumC03820f = null;
        String A032 = A03(Opcodes.LCMP, 15, 92);
        boolean A0F = A0F(this.A00);
        if (!A0F) {
            A0F = A07();
        }
        if (!A0F) {
            try {
                A032 = A08() ? A03(Opcodes.NEWARRAY, 16, 80) : A03(Opcodes.IF_ICMPGT, 25, 10);
            } catch (Exception unused) {
                enumC03820f = EnumC03820f.A02;
            }
        }
        this.A02.put(A032, String.valueOf(true));
        return enumC03820f;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1322aw
    public final void A0D() {
        EnumC03820f enumC03820f = null;
        if (((AbstractC1322aw) this).A02) {
            enumC03820f = A0A();
        } else {
            this.A02.put(A03(Opcodes.NEWARRAY, 16, 80), String.valueOf(true));
        }
        Map<String, String> map = this.A02;
        if (A04[3].length() == 13) {
            throw new RuntimeException();
        }
        A04[2] = "sgzsFq3t5RzUzGxHOqvhuB7Tq08HlvIk";
        A0E(map, enumC03820f);
        C1R.A06(this.A01, ((AbstractC03830g) this).A00);
    }
}
