package com.facebook.ads.redexgen.p284X;

import android.graphics.drawable.ColorDrawable;
import com.facebook.ads.internal.api.AdCompanionView;
import com.facebook.ads.internal.api.AdCompanionViewApi;
import com.facebook.ads.internal.api.AdComponentViewApi;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.Yv */
/* loaded from: assets/audience_network.dex */
public final class C5418Yv extends C36395O implements AdCompanionViewApi {
    public static byte[] A05;
    public AbstractC5510aS A00;
    public AdCompanionView A01;
    public C5371YA A02;
    public InterfaceC4419If A03;
    public C385395 A04;

    static {
        A01();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A05, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 21);
        }
        return new String(copyOfRange);
    }

    public static void A01() {
        A05 = new byte[]{-120, -108, -110, 83, -117, -122, -120, -118, -121, -108, -108, -112, 83, -122, -119, -104, 83, -114, -109, -103, -118, -105, -104, -103, -114, -103, -114, -122, -111, 83, -120, -111, -114, -120, -112, -118, -119};
    }

    public final void A02() {
        this.A04 = null;
    }

    public final void A03(C5371YA c5371ya, AbstractC5510aS abstractC5510aS) {
        AdCompanionView adCompanionView = this.A01;
        if (adCompanionView == null) {
            return;
        }
        this.A02 = c5371ya;
        this.A00 = abstractC5510aS;
        C35103H.A0A(adCompanionView, new ColorDrawable(0));
        this.A03 = this.A02.A09();
        C385395 c385395 = new C385395(this.A02, this.A03, this.A00, A00(0, 37, 16), 3);
        this.A04 = c385395;
        this.A01.addView(c385395);
    }

    @Override // com.facebook.ads.internal.api.AdComponentViewApiProvider
    public final AdComponentViewApi getAdComponentViewApi() {
        return this;
    }

    @Override // com.facebook.ads.internal.api.AdCompanionViewApi
    public final void initialize(AdCompanionView adCompanionView) {
        this.A01 = adCompanionView;
    }
}
