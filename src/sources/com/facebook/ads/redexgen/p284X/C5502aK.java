package com.facebook.ads.redexgen.p284X;

import com.facebook.ads.AdError;
import java.util.ArrayList;

/* renamed from: com.facebook.ads.redexgen.X.aK */
/* loaded from: assets/audience_network.dex */
public class C5502aK implements InterfaceC36665p {
    public static String[] A05 = {"SGxBKOT0PnlxeQ2jGccieZy3bFeI", "1PQaT", "uVEahNbfwTxCxKVGO7p", "rVPhbhRBlKfAg8fviAhE", "2ov", "KrP87Bn8e271VzBAE5Wi", "4No2VIB7eIWgh7ub8hExBeYUcY", "mEjh"};
    public final /* synthetic */ AbstractC5510aS A00;
    public final /* synthetic */ InterfaceC34101e A01;
    public final /* synthetic */ C34111f A02;
    public final /* synthetic */ C5371YA A03;
    public final /* synthetic */ boolean A04;

    public C5502aK(C34111f c34111f, C5371YA c5371ya, boolean z, AbstractC5510aS abstractC5510aS, InterfaceC34101e interfaceC34101e) {
        this.A02 = c34111f;
        this.A03 = c5371ya;
        this.A04 = z;
        this.A00 = abstractC5510aS;
        this.A01 = interfaceC34101e;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC36665p
    public final void AAW() {
        ArrayList arrayList;
        if (C4403IP.A1P(this.A03) && this.A04) {
            arrayList = this.A02.A02;
            arrayList.add(C4789Oi.A01(this.A03, this.A00, 1, new C5503aL(this)));
            return;
        }
        InterfaceC34101e interfaceC34101e = this.A01;
        if (A05[2].length() != 19) {
            throw new RuntimeException();
        }
        String[] strArr = A05;
        strArr[5] = "X6BBoGIR5wPjpoFUlFYz";
        strArr[3] = "SlUPa0nBeexeGnx3tyWk";
        interfaceC34101e.AAQ();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC36665p
    public final void AAX() {
        this.A01.AAP(AdError.CACHE_ERROR);
    }
}
