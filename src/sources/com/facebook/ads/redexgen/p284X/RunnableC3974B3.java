package com.facebook.ads.redexgen.p284X;

/* renamed from: com.facebook.ads.redexgen.X.B3 */
/* loaded from: assets/audience_network.dex */
public class RunnableC3974B3 implements Runnable {
    public static String[] A03 = {"sDcLoG09GWCWYCahQPpTUylp9", "ZxBqMK1DCICEyNIlPwVLbJWcni1aAKYH", "ShXSarSfvvPI4GGBk7ldbg6DgX3AvNA2", "G9jT0KjuKOHKxFW7zmztJXurp6ft8Iew", "tWsnZRQ738EgHelN8w82d1XQPVgdbuqM", "bfEH2x8bkPgD1YcnPf", "78dR9FbzkCZt9pXqdWRiXavApJeMag5x", "ewkJf6EYJ8xAq"};
    public final /* synthetic */ C3978B7 A00;
    public final /* synthetic */ InterfaceC3979B8 A01;
    public final /* synthetic */ Exception A02;

    public RunnableC3974B3(C3978B7 c3978b7, InterfaceC3979B8 interfaceC3979B8, Exception exc) {
        this.A00 = c3978b7;
        this.A01 = interfaceC3979B8;
        this.A02 = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            this.A01.ABC(this.A02);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
            String[] strArr = A03;
            if (strArr[3].charAt(31) == strArr[6].charAt(31)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A03;
            strArr2[0] = "JTjbQLaMYhZHgvDskMiTPaTFd";
            strArr2[5] = "3CN4wPIlTKQCQQpPOs";
        }
    }
}
