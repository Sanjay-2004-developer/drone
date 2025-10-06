package com.facebook.ads.redexgen.p284X;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.p433io.encoding.Base64;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.facebook.ads.redexgen.X.JB */
/* loaded from: assets/audience_network.dex */
public class RunnableC4451JB implements Runnable {
    public static byte[] A03;
    public final /* synthetic */ C37537S A00;
    public final /* synthetic */ C4454JE A01;
    public final /* synthetic */ String A02;

    static {
        A01();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A03, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 121);
        }
        return new String(copyOfRange);
    }

    public static void A01() {
        A03 = new byte[]{3, 27, 5, 60, Base64.padSymbol, 39, 32, 59, 38, 45, 89, 78, 91, 68, 89, 95, 66, 69, 76, 54, 33, 53, 49, 33, 55, 48, 27, 45, 32};
    }

    public RunnableC4451JB(C4454JE c4454je, String str, C37537S c37537s) {
        this.A01 = c4454je;
        this.A02 = str;
        this.A00 = c37537s;
    }

    @Override // java.lang.Runnable
    public final void run() {
        List list;
        List list2;
        ArrayList arrayList;
        List list3;
        int i2;
        int i3;
        int i4;
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            C37857y c37857y = new C37857y(A00(0, 3, 52));
            JSONObject jSONObject = new JSONObject();
            JSONArray logArray = new JSONArray();
            jSONObject.put(A00(3, 7, 45), logArray);
            jSONObject.put(A00(19, 10, 61), this.A02);
            list = this.A01.A0D;
            synchronized (list) {
                list2 = this.A01.A0D;
                arrayList = new ArrayList(list2);
                list3 = this.A01.A0D;
                list3.clear();
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C4453JD c4453jd = (C4453JD) it.next();
                StringBuilder append = new StringBuilder().append(A00(0, 0, 60));
                i2 = c4453jd.A00;
                StringBuilder append2 = append.append(i2).append(';');
                i3 = c4453jd.A02;
                StringBuilder append3 = append2.append(i3).append(';');
                i4 = c4453jd.A01;
                logArray.put(append3.append(i4).toString());
            }
            c37857y.A05(jSONObject);
            c37857y.A03(1);
            this.A00.A07().A9N(A00(10, 9, 82), C37847x.A2Q, c37857y);
        } catch (JSONException unused) {
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }
}
