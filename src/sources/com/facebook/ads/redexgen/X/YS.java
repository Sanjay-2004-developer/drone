package com.facebook.ads.redexgen.X;

import android.os.Handler;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: assets/audience_network.dex */
public class YS extends K8 {
    public static byte[] A01;
    public final /* synthetic */ C05195q A00;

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

    public YS(C05195q c05195q) {
        this.A00 = c05195q;
    }

    @Override // com.facebook.ads.redexgen.X.K8
    public final void A06() {
        Handler handler;
        JSONObject jSONObject;
        C6Q c6q;
        String str;
        String str2;
        try {
            jSONObject = this.A00.A05;
            JSONArray jSONArray = jSONObject.getJSONArray(A00(0, 6, 77));
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                C05175o assetData = C05175o.A00(jSONArray.getJSONObject(i2));
                this.A00.A09(assetData.A04, assetData);
            }
            c6q = this.A00.A02;
            YU yu = new YU(this);
            str = this.A00.A04;
            str2 = this.A00.A03;
            c6q.A0W(yu, new C6J(str, str2));
        } catch (JSONException unused) {
            handler = this.A00.A00;
            handler.post(new YT(this));
        }
    }
}
