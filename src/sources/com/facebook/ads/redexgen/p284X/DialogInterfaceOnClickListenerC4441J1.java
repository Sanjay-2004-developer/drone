package com.facebook.ads.redexgen.p284X;

import android.content.DialogInterface;
import java.util.Map;

/* renamed from: com.facebook.ads.redexgen.X.J1 */
/* loaded from: assets/audience_network.dex */
public class DialogInterfaceOnClickListenerC4441J1 implements DialogInterface.OnClickListener {
    public final /* synthetic */ ViewOnClickListenerC5137UL A00;

    public DialogInterfaceOnClickListenerC4441J1(ViewOnClickListenerC5137UL viewOnClickListenerC5137UL) {
        this.A00 = viewOnClickListenerC5137UL;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i2) {
        Map<String, String> A01;
        if (this.A00.A01.A0a != null) {
            C5525ah c5525ah = this.A00.A01.A0a;
            A01 = this.A00.A01();
            c5525ah.A0P(A01);
        }
    }
}
