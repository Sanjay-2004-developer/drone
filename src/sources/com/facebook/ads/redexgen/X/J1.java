package com.facebook.ads.redexgen.X;

import android.content.DialogInterface;
import java.util.Map;

/* loaded from: assets/audience_network.dex */
public class J1 implements DialogInterface.OnClickListener {
    public final /* synthetic */ UL A00;

    public J1(UL ul) {
        this.A00 = ul;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i2) {
        Map<String, String> A01;
        if (this.A00.A01.A0a != null) {
            C1307ah c1307ah = this.A00.A01.A0a;
            A01 = this.A00.A01();
            c1307ah.A0P(A01);
        }
    }
}
