package com.facebook.ads.redexgen.p284X;

import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.Ml */
/* loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC4668Ml implements View.OnClickListener {
    public static String[] A02 = {"0jbDV4SqpRnuIwDLdLhaSwFsy", "4CrQo2YdoWcqlYT3QJHt1izZuISw0o1a", "L1hOW0A7sRjLAVrGrG7yuKVrDUUFxwrZ", "r8z", "jBR", "EADx", "Dw2r3KoKizw7HI548vOXrftmgV6TcaYT", "JzZVJSkZeh7kJVI6l2oDTz"};
    public final /* synthetic */ C4652MV A00;
    public final /* synthetic */ C5077TM A01;

    public ViewOnClickListenerC4668Ml(C5077TM c5077tm, C4652MV c4652mv) {
        this.A01 = c5077tm;
        this.A00 = c4652mv;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            this.A00.A01();
            this.A01.A0B.AC6(EnumC34502I.A03);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
            if (A02[7].length() == 1) {
                throw new RuntimeException();
            }
            String[] strArr = A02;
            strArr[4] = "wzs";
            strArr[0] = "95EfxSbyIArn9raLN6CoppC7A";
        }
    }
}
