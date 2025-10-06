package com.facebook.ads.redexgen.p284X;

import android.os.Handler;
import android.os.Looper;
import java.util.Arrays;
import org.json.JSONObject;

/* renamed from: com.facebook.ads.redexgen.X.8z */
/* loaded from: assets/audience_network.dex */
public class C38478z extends AbstractC4732Nn {
    public static byte[] A01;
    public final /* synthetic */ C4780OZ A00;

    static {
        A01();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 17);
        }
        return new String(copyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{-78, -65, -65, -68, -65};
    }

    public C38478z(C4780OZ c4780oz) {
        this.A00 = c4780oz;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.p284X.AbstractC38228a
    /* renamed from: A02, reason: merged with bridge method [inline-methods] */
    public final void A03(C4765OK c4765ok) {
        InterfaceC4779OY interfaceC4779OY;
        JSONObject A03;
        new Handler(Looper.getMainLooper()).post(new RunnableC4778OX(this));
        interfaceC4779OY = this.A00.A0B;
        A03 = this.A00.A03();
        interfaceC4779OY.ADO(A00(0, 5, 60), A03);
    }
}
