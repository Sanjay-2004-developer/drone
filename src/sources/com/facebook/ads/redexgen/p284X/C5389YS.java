package com.facebook.ads.redexgen.p284X;

import android.os.Handler;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.facebook.ads.redexgen.X.YS */
/* loaded from: assets/audience_network.dex */
public class C5389YS extends AbstractRunnableC4507K8 {
    public static byte[] A01;
    public final /* synthetic */ C36675q A00;

    static {
        A02();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 18);
        }
        return new String(copyOfRange);
    }

    public static void A02() {
        A01 = new byte[]{62, 44, 44, 58, 43, 44};
    }

    public C5389YS(C36675q c36675q) {
        this.A00 = c36675q;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractRunnableC4507K8
    public final void A06() {
        Handler handler;
        JSONObject jSONObject;
        C37026Q c37026q;
        String str;
        String str2;
        try {
            jSONObject = this.A00.A05;
            JSONArray jSONArray = jSONObject.getJSONArray(A00(0, 6, 77));
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                C36655o assetData = C36655o.A00(jSONArray.getJSONObject(i2));
                this.A00.A09(assetData.A04, assetData);
            }
            c37026q = this.A00.A02;
            C5391YU c5391yu = new C5391YU(this);
            str = this.A00.A04;
            str2 = this.A00.A03;
            c37026q.A0W(c5391yu, new C36956J(str, str2));
        } catch (JSONException unused) {
            handler = this.A00.A00;
            handler.post(new C5390YT(this));
        }
    }
}
