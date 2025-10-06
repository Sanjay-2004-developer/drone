package com.facebook.ads.redexgen.p284X;

import android.content.DialogInterface;
import java.util.Map;

/* renamed from: com.facebook.ads.redexgen.X.NU */
/* loaded from: assets/audience_network.dex */
public class DialogInterfaceOnClickListenerC4713NU implements DialogInterface.OnClickListener {
    public final /* synthetic */ C4715NW A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ Map A02;

    public DialogInterfaceOnClickListenerC4713NU(C4715NW c4715nw, String str, Map map) {
        this.A00 = c4715nw;
        this.A01 = str;
        this.A02 = map;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i2) {
        InterfaceC4419If interfaceC4419If;
        interfaceC4419If = this.A00.A05;
        interfaceC4419If.A9n(this.A01, this.A02);
    }
}
