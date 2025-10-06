package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.Sq, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C1078Sq implements N5 {
    public static byte[] A01;
    public static String[] A02 = {"BdhBL09M4Kf5pZVFq3hu", "RvApnOP5TrfSVKNiPYUqrJes", "fe7XFV8kXqba2R6pM5eLN8KkTFIqEiwl", "blbqgiQJp6cs", "NwOGI73VJjSa3U5NpZL78Ksqq7LFe", "B8ngslNEnR5wDlhREJljtiUu", "QAhn6ShnFRB2OsCPxSM", "0DHDykPyyqwhMMlodysb3VmSPsGurPgY"};
    public final /* synthetic */ C1073Sl A00;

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

    public C1078Sq(C1073Sl c1073Sl) {
        this.A00 = c1073Sl;
    }

    @Override // com.facebook.ads.redexgen.X.N5
    public final void ACG(String str) {
        C0929Mx c0929Mx;
        C0929Mx c0929Mx2;
        AbstractC1292aS abstractC1292aS;
        TJ tj;
        AbstractC1292aS abstractC1292aS2;
        TJ tj2;
        this.A00.A0U = false;
        c0929Mx = this.A00.A0I;
        c0929Mx.setProgress(100);
        c0929Mx2 = this.A00.A0I;
        LV.A0N(c0929Mx2, 8);
        abstractC1292aS = this.A00.A0G;
        if (abstractC1292aS.A0l()) {
            tj = this.A00.A0J;
            if (tj != null) {
                abstractC1292aS2 = this.A00.A0G;
                String A0Q = abstractC1292aS2.A0Q();
                if (!TextUtils.isEmpty(A0Q)) {
                    tj2 = this.A00.A0J;
                    tj2.loadUrl(A0Q);
                }
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.N5
    public final void ACI(String str) {
        C0929Mx c0929Mx;
        C0928Mw c0928Mw;
        boolean z;
        int i2;
        this.A00.A0U = true;
        c0929Mx = this.A00.A0I;
        LV.A0N(c0929Mx, 0);
        c0928Mw = this.A00.A0H;
        c0928Mw.setUrl(str);
        z = this.A00.A0T;
        if (!z) {
            i2 = this.A00.A01;
            if (i2 > 1) {
                this.A00.A0T = true;
                this.A00.A0e(A00(0, 19, 51));
            }
        }
        C1073Sl.A03(this.A00);
    }

    @Override // com.facebook.ads.redexgen.X.N5
    public final void ACa(int i2) {
        boolean z;
        C0929Mx c0929Mx;
        z = this.A00.A0U;
        if (z) {
            c0929Mx = this.A00.A0I;
            String[] strArr = A02;
            if (strArr[6].length() == strArr[3].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A02;
            strArr2[2] = "QY4HeEjZ5INYif1SeRyocKWTC9N0iQjQ";
            strArr2[7] = "IhWprrJJT2Yl4c8tLv2o4taD3peu2qkx";
            c0929Mx.setProgress(i2);
        }
    }

    @Override // com.facebook.ads.redexgen.X.N5
    public final void ACf(String str) {
        C0928Mw c0928Mw;
        c0928Mw = this.A00.A0H;
        c0928Mw.setTitle(str);
    }

    @Override // com.facebook.ads.redexgen.X.N5
    public final void ACh() {
        C0957Nz c0957Nz;
        c0957Nz = this.A00.A0L;
        c0957Nz.A09().AAl(14);
    }
}
