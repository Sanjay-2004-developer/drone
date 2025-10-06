package com.facebook.ads.redexgen.p284X;

import com.facebook.ads.internal.adapters.datamodels.AdInfo;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.p433io.encoding.Base64;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.objectweb.asm.Opcodes;

/* renamed from: com.facebook.ads.redexgen.X.aS */
/* loaded from: assets/audience_network.dex */
public abstract class AbstractC5510aS extends AbstractC33821C implements Serializable {
    public static JSONObject A0F = null;
    public static byte[] A0G = null;
    public static String[] A0H = {"1gqRR9im7tmNjhPy8NnQpjCX4rd8Ielc", "ZkOx7RNEMabKvQ7fgN15WIbWDw11JZFu", "ifeh8sROmLFDdOYqa0sy0eFfj5RHH1gU", "fnDzwAhU6GMUs0cCq2fTQuWEzv5lBJki", "OVtNfYqIZ80xqW4zrHdkYxbTKYgYXHc", "chIpxbYwiAOd1RIHlv8aEwW7ihQHRwI", "GnSiEcQE", "uApEYGhuY9oy1RN675k2bDQ9FUD4oA7y"};
    public static final LinkedHashMap<String, String> A0I;
    public static final long serialVersionUID = -5352540727250859603L;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public C337919 A05;
    public C33971R A06;
    public C34001U A07;
    public C34031X A08;
    public C34091d A09;
    public String A0A;
    public final List<C33831D> A0D;
    public boolean A0B = false;
    public boolean A0C = false;
    public final Map<String, String> A0E = new HashMap();

    public static String A05(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A0G, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 60);
        }
        return new String(copyOfRange);
    }

    public static void A09() {
        String[] strArr = A0H;
        if (strArr[2].charAt(14) == strArr[1].charAt(14)) {
            throw new RuntimeException();
        }
        A0H[5] = "bfB1pGz3pHLReaUGKuLSmGsyYLYBAtW";
        A0G = new byte[]{40, 45, 22, 42, 33, 38, 32, 42, 44, 58, 22, 37, 32, 39, 34, 22, 60, 59, 37, 118, 121, 72, 123, 120, 112, 120, 72, 99, 110, 103, 114, 81, 69, 68, 95, 83, 92, 89, 83, 91, 111, 83, 95, 69, 94, 68, 84, 95, 71, 94, 111, 68, 89, 93, 85, 89, 77, 76, 87, 91, 84, 81, 91, 83, 103, 91, 76, 89, 103, 76, 81, 85, 93, 37, 49, 48, 43, 39, 40, 45, 39, 47, 27, 34, 40, 37, 50, 43, 54, 0, 2, 0, 11, 6, 60, 2, 16, 16, 6, 23, 16, 34, 32, 51, 46, 52, 50, 36, 45, 9, 2, 11, 3, 4, 53, 11, 14, 25, 53, 12, 24, 15, 27, 31, 15, 4, 9, 19, 102, 106, 104, 43, 99, 100, 102, 96, 103, 106, 106, 110, 43, 100, 97, 118, 43, 108, 107, 113, 96, 119, 118, 113, 108, 113, 108, 100, 105, 43, 99, 108, 107, 108, 118, 109, 90, 100, 102, 113, 108, 115, 108, 113, 124, 81, 70, 35, 52, 43, 24, 38, 55, 55, 24, 37, 40, 50, 41, 35, 24, 50, 53, 43, 52, 82, 86, 0, 85, 107, 83, 68, 107, 91, 66, 81, 70, 88, 85, 77, 107, 71, 81, 87, 65, 70, 81, 107, 64, 91, 95, 81, 90, 10, 0, 12, 13, 45, 42, 55, 48, 37, 40, 40, 27, 54, 33, 34, 33, 54, 54, 33, 54, 91, 92, 70, 87, 64, 65, 70, 91, 70, 91, 83, 94, 78, 67, 76, 70, 81, 65, 67, 82, 71, 73, 68, 92, 74, 80, 81, 108, 115, 110, 104, 110, 125, 117, 104, 50, 37, 55, 33, 50, 36, 37, 36, 31, 54, 41, 36, 37, 47, 59, 32, 39, Base64.padSymbol, 36, 44, 23, 36, 39, 47, 23, 41, 38, 49, 23, 33, 41, 42, 23, 43, 36, 33, 43, 35, 23, 39, 38, 43, 45, 112, 109, 112, 104, 97, 25, 30, 0};
    }

    static {
        A09();
        A0I = new LinkedHashMap<>(10, 0.75f, false);
    }

    public AbstractC5510aS(List<C33831D> list) {
        this.A0D = list;
    }

    public static String A06(String str) {
        return A0I.get(str);
    }

    private HashMap<String, String> A07(JSONObject jSONObject) {
        JSONObject optJSONObject = jSONObject.optJSONObject(A05(Opcodes.DRETURN, 18, 123));
        HashMap<String, String> hashMap = new HashMap<>();
        if (optJSONObject == null) {
            return hashMap;
        }
        Iterator<String> nameItr = optJSONObject.keys();
        while (nameItr.hasNext()) {
            try {
                String next = nameItr.next();
                hashMap.put(next, optJSONObject.getString(next));
            } catch (JSONException unused) {
            }
        }
        return hashMap;
    }

    public static List<C33831D> A08(JSONObject jSONObject, C5371YA c5371ya, InterfaceC33951P interfaceC33951P) {
        JSONArray optJSONArray = jSONObject.optJSONArray(A05(101, 8, 125));
        if (optJSONArray != null && optJSONArray.length() > 0) {
            return C33911L.A01(optJSONArray, jSONObject, c5371ya, interfaceC33951P);
        }
        List<AdInfo> adInfoList = new ArrayList<>();
        C33831D A00 = C33831D.A00(jSONObject);
        interfaceC33951P.A3J(A00, jSONObject);
        adInfoList.add(A00);
        return adInfoList;
    }

    private void A0A(int i2) {
        this.A00 = i2;
    }

    private final void A0B(int i2) {
        this.A04 = i2;
    }

    private void A0C(C337919 c337919) {
        this.A05 = c337919;
    }

    private final void A0D(C33971R c33971r) {
        this.A06 = c33971r;
    }

    private void A0E(C34001U c34001u) {
        this.A07 = c34001u;
    }

    private final void A0F(C34031X c34031x) {
        this.A08 = c34031x;
    }

    private void A0G(C34091d c34091d) {
        this.A09 = c34091d;
    }

    private void A0H(String str) {
        this.A0A = str;
    }

    public final int A0p() {
        return this.A00;
    }

    public final int A0q() {
        return this.A01;
    }

    public final int A0r() {
        return this.A02;
    }

    public final int A0s() {
        return this.A03;
    }

    public final int A0t() {
        return this.A04;
    }

    public final C337919 A0u() {
        return this.A05;
    }

    public final C33831D A0v() {
        return this.A0D.get(0);
    }

    public final C33831D A0w(int i2) {
        if (i2 < 0 || i2 >= this.A0D.size()) {
            return null;
        }
        return this.A0D.get(i2);
    }

    public final C33971R A0x() {
        return this.A06;
    }

    public final C34001U A0y() {
        return this.A07;
    }

    public final C34031X A0z() {
        return this.A08;
    }

    public final C34091d A10() {
        return this.A09;
    }

    public final String A11() {
        return this.A0A;
    }

    public final String A12(String str) {
        return this.A0E.get(str);
    }

    public final List<C33831D> A13() {
        return Collections.unmodifiableList(this.A0D);
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x000f A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void A14(com.facebook.ads.redexgen.p284X.InterfaceC4614Lt r8) {
        /*
            r7 = this;
            java.lang.String r3 = r7.A0O()
            int r0 = r3.hashCode()
            switch(r0) {
                case -1364000502: goto L27;
                case 604727084: goto L59;
                default: goto Lb;
            }
        Lb:
            r0 = -1
        Lc:
            switch(r0) {
                case 0: goto L10;
                case 1: goto L1d;
                default: goto Lf;
            }
        Lf:
            return
        L10:
            r2 = 128(0x80, float:1.794E-43)
            r1 = 45
            r0 = 57
            java.lang.String r0 = A05(r2, r1, r0)
            r8.A3z(r0)
        L1d:
            com.facebook.ads.redexgen.X.Pm r0 = com.facebook.ads.redexgen.p284X.EnumC4855Pm.A08
            java.lang.String r0 = r0.A02()
            r8.A3z(r0)
            goto Lf
        L27:
            r6 = 276(0x114, float:3.87E-43)
            r5 = 14
            r4 = 124(0x7c, float:1.74E-43)
            java.lang.String[] r2 = com.facebook.ads.redexgen.p284X.AbstractC5510aS.A0H
            r0 = 2
            r1 = r2[r0]
            r0 = 1
            r2 = r2[r0]
            r0 = 14
            char r1 = r1.charAt(r0)
            char r0 = r2.charAt(r0)
            if (r1 == r0) goto L6b
            java.lang.String[] r2 = com.facebook.ads.redexgen.p284X.AbstractC5510aS.A0H
            java.lang.String r1 = "ynfghRupyY8lJ5WDqUPqAC0JO3E4ojqs"
            r0 = 3
            r2[r0] = r1
            java.lang.String r1 = "OEwRxUcpVPGJQFz3LRrAkRkf0LWdVsmf"
            r0 = 0
            r2[r0] = r1
            java.lang.String r0 = A05(r6, r5, r4)
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto Lb
            r0 = 1
            goto Lc
        L59:
            r2 = 241(0xf1, float:3.38E-43)
            r1 = 12
            r0 = 14
            java.lang.String r0 = A05(r2, r1, r0)
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto Lb
            r0 = 0
            goto Lc
        L6b:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.p284X.AbstractC5510aS.A14(com.facebook.ads.redexgen.X.Lt):void");
    }

    public final void A15(JSONObject jSONObject) {
        String A05;
        JSONObject layoutObject;
        A0D(C33971R.A00(jSONObject.optJSONObject(A05(225, 16, 120))));
        A0F = jSONObject.optJSONObject(A05(89, 12, 95));
        C34021W A06 = new C34021W().A06(jSONObject.optString(A05(319, 5, 56)));
        String A052 = A05(221, 4, 95);
        if (jSONObject.optJSONObject(A052) != null) {
            A05 = jSONObject.optJSONObject(A052).optString(A05(324, 3, 80));
        } else {
            A05 = A05(0, 0, 70);
        }
        A0F(A06.A05(A05).A04(jSONObject.optString(A05(0, 19, 117))).A07(C34041Y.A03(jSONObject)).A08());
        JSONObject optJSONObject = jSONObject.optJSONObject(A05(262, 6, 25));
        if (optJSONObject != null) {
            String A053 = A05(268, 8, 32);
            if (A0H[5].length() != 31) {
                throw new RuntimeException();
            }
            String[] strArr = A0H;
            strArr[2] = "L9OC0yGJthGch16tOTqUcqcE9MnsMaz6";
            strArr[1] = "n6CgIEssquLp46jPM2UWfBhL1rINMjIc";
            layoutObject = optJSONObject.optJSONObject(A053);
        } else {
            layoutObject = null;
        }
        A0C(new C337919(C33921M.A01(layoutObject), C33921M.A01(optJSONObject != null ? optJSONObject.optJSONObject(A05(253, 9, 30)) : null)));
        A0G(C34041Y.A01(jSONObject));
        A0E(C34041Y.A00(jSONObject));
        A0A(jSONObject.optInt(A05(19, 12, 43), 0));
        A0B(jSONObject.optInt(A05(109, 19, 86), -1));
        this.A0E.putAll(A07(jSONObject));
        this.A03 = jSONObject.optInt(A05(55, 18, 4), 0);
        this.A01 = jSONObject.optInt(A05(73, 16, 120), 1);
        this.A0C = jSONObject.optBoolean(A05(290, 29, 116), false);
        this.A02 = jSONObject.optInt(A05(31, 24, 12), this.A03);
        String optString = jSONObject.optString(A05(Opcodes.LRETURN, 2, 14));
        A0H(optString);
        A0I.put(optString, jSONObject.optString(A05(Opcodes.INSTANCEOF, 28, 8)));
        A0b(jSONObject);
    }

    public final void A16(boolean z) {
        this.A0B = z;
    }

    public final boolean A17() {
        return this.A0B;
    }

    public final boolean A18() {
        return this.A0C;
    }
}
