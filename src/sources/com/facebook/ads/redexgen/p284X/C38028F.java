package com.facebook.ads.redexgen.p284X;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;

/* renamed from: com.facebook.ads.redexgen.X.8F */
/* loaded from: assets/audience_network.dex */
public final class C38028F {
    public static byte[] A07;
    public C38038G A01;
    public String A02;
    public String A03;
    public String A04;
    public JSONObject A06;
    public int A00 = 0;
    public List<C38008D> A05 = new ArrayList();

    static {
        A01();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A07, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 109);
        }
        return new String(copyOfRange);
    }

    public static void A01() {
        A07 = new byte[]{79, 88};
    }

    public C38028F(C38038G c38038g, String str, String str2, String str3) {
        this.A01 = c38038g;
        this.A04 = str;
        this.A02 = str2;
        this.A03 = str3;
    }

    public final int A02() {
        return this.A05.size();
    }

    public final long A03() {
        C38038G c38038g = this.A01;
        if (c38038g != null) {
            return c38038g.A0C() + this.A01.A03();
        }
        return -1L;
    }

    public final C38008D A04() {
        if (this.A00 < this.A05.size()) {
            int i2 = this.A00 + 1;
            this.A00 = i2;
            return this.A05.get(i2 - 1);
        }
        return null;
    }

    public final C38038G A05() {
        return this.A01;
    }

    public final String A06() {
        return this.A02;
    }

    public final String A07() {
        int i2 = this.A00;
        if (i2 > 0 && i2 <= this.A05.size()) {
            return this.A05.get(this.A00 - 1).A04().optString(A00(0, 2, 65));
        }
        return null;
    }

    public final String A08() {
        return this.A03;
    }

    public final String A09() {
        return this.A04;
    }

    public final JSONObject A0A() {
        return this.A06;
    }

    public final void A0B(C38008D c38008d) {
        this.A05.add(c38008d);
    }

    public final void A0C(JSONObject jSONObject) {
        this.A06 = jSONObject;
    }

    public final boolean A0D() {
        return this.A01 == null || C4581LM.A00() > this.A01.A0C() + ((long) this.A01.A03());
    }
}
