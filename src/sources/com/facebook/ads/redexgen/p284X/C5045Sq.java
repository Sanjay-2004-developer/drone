package com.facebook.ads.redexgen.p284X;

import android.text.TextUtils;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.Sq */
/* loaded from: assets/audience_network.dex */
public class C5045Sq implements InterfaceC4688N5 {
    public static byte[] A01;
    public static String[] A02 = {"BdhBL09M4Kf5pZVFq3hu", "RvApnOP5TrfSVKNiPYUqrJes", "fe7XFV8kXqba2R6pM5eLN8KkTFIqEiwl", "blbqgiQJp6cs", "NwOGI73VJjSa3U5NpZL78Ksqq7LFe", "B8ngslNEnR5wDlhREJljtiUu", "QAhn6ShnFRB2OsCPxSM", "0DHDykPyyqwhMMlodysb3VmSPsGurPgY"};
    public final /* synthetic */ C5040Sl A00;

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 10);
        }
        return new String(copyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{76, 74, 92, 75, 102, 87, 88, 79, 80, 94, 88, 77, 80, 86, 87, 102, 80, 88, 91};
    }

    static {
        A01();
    }

    public C5045Sq(C5040Sl c5040Sl) {
        this.A00 = c5040Sl;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4688N5
    public final void ACG(String str) {
        C4680Mx c4680Mx;
        C4680Mx c4680Mx2;
        AbstractC5510aS abstractC5510aS;
        C5074TJ c5074tj;
        AbstractC5510aS abstractC5510aS2;
        C5074TJ c5074tj2;
        this.A00.A0U = false;
        c4680Mx = this.A00.A0I;
        c4680Mx.setProgress(100);
        c4680Mx2 = this.A00.A0I;
        C4590LV.A0N(c4680Mx2, 8);
        abstractC5510aS = this.A00.A0G;
        if (abstractC5510aS.A0l()) {
            c5074tj = this.A00.A0J;
            if (c5074tj != null) {
                abstractC5510aS2 = this.A00.A0G;
                String A0Q = abstractC5510aS2.A0Q();
                if (!TextUtils.isEmpty(A0Q)) {
                    c5074tj2 = this.A00.A0J;
                    c5074tj2.loadUrl(A0Q);
                }
            }
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4688N5
    public final void ACI(String str) {
        C4680Mx c4680Mx;
        C4679Mw c4679Mw;
        boolean z;
        int i2;
        this.A00.A0U = true;
        c4680Mx = this.A00.A0I;
        C4590LV.A0N(c4680Mx, 0);
        c4679Mw = this.A00.A0H;
        c4679Mw.setUrl(str);
        z = this.A00.A0T;
        if (!z) {
            i2 = this.A00.A01;
            if (i2 > 1) {
                this.A00.A0T = true;
                this.A00.A0e(A00(0, 19, 51));
            }
        }
        C5040Sl.A03(this.A00);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4688N5
    public final void ACa(int i2) {
        boolean z;
        C4680Mx c4680Mx;
        z = this.A00.A0U;
        if (z) {
            c4680Mx = this.A00.A0I;
            String[] strArr = A02;
            if (strArr[6].length() == strArr[3].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A02;
            strArr2[2] = "QY4HeEjZ5INYif1SeRyocKWTC9N0iQjQ";
            strArr2[7] = "IhWprrJJT2Yl4c8tLv2o4taD3peu2qkx";
            c4680Mx.setProgress(i2);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4688N5
    public final void ACf(String str) {
        C4679Mw c4679Mw;
        c4679Mw = this.A00.A0H;
        c4679Mw.setTitle(str);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4688N5
    public final void ACh() {
        C4744Nz c4744Nz;
        c4744Nz = this.A00.A0L;
        c4744Nz.A09().AAl(14);
    }
}
