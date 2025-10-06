package com.facebook.ads.redexgen.p284X;

/* renamed from: com.facebook.ads.redexgen.X.OD */
/* loaded from: assets/audience_network.dex */
public class RunnableC4758OD implements Runnable {
    public static String[] A01 = {"ZvDtHAz5m48M18w3xVBvW9UUvAxUfTco", "Su9zcdtZ9ImnInrf0ILgVeApSeGsgvZI", "xXqvKIRF0PBjEGaR7TZ18ROMB", "m2Hewa3Z6gbURtNYV3SWt7DVdluwrYvz", "mWXUFmbAmKViJClAM9LXlAC", "0Y7AahKvzPLarINwhoocY8ezozCmsz", "5fBoxvqmYpNfoXwOAmWasRGE3QCsQXLn", "O4RwXCXfxOQMJWQD0Tqe5fA"};
    public final /* synthetic */ C5040Sl A00;

    public RunnableC4758OD(C5040Sl c5040Sl) {
        this.A00 = c5040Sl;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            z = this.A00.A0O;
            if (!z) {
                return;
            }
            this.A00.A0N();
        } catch (Throwable th) {
            String[] strArr = A01;
            if (strArr[0].charAt(31) == strArr[6].charAt(31)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A01;
            strArr2[7] = "0ZDTnX20ALQ1qRFYGfQrfbk";
            strArr2[4] = "BYw49wL2ISjP5kGNoOWH1Xi";
            C4499K0.A00(th, this);
        }
    }
}
