package com.facebook.ads.redexgen.X;

import android.content.DialogInterface;
import java.util.Map;

/* renamed from: com.facebook.ads.redexgen.X.Tq, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C1103Tq extends K8 {
    public static String[] A02 = {"r", "tRYI", "7UJuVMqBcP2QEoAe5I9ReZPElv0qEy55", "leQvAr8Bdm", "IrxDcEzjLLQBxw", "x58zC904VQqUCNnuzCjkyAfM", "58DZzAqOGTGaE", "1xO3"};
    public final /* synthetic */ DialogInterface A00;
    public final /* synthetic */ DialogInterfaceOnClickListenerC0888Li A01;

    public C1103Tq(DialogInterfaceOnClickListenerC0888Li dialogInterfaceOnClickListenerC0888Li, DialogInterface dialogInterface) {
        this.A01 = dialogInterfaceOnClickListenerC0888Li;
        this.A00 = dialogInterface;
    }

    @Override // com.facebook.ads.redexgen.X.K8
    public final void A06() {
        InterfaceC1017Qh interfaceC1017Qh;
        InterfaceC1017Qh interfaceC1017Qh2;
        Y9 y9;
        Map<? extends String, ? extends String> A022;
        interfaceC1017Qh = this.A01.A01.A02;
        if (interfaceC1017Qh != null) {
            interfaceC1017Qh2 = this.A01.A01.A02;
            y9 = this.A01.A01.A00;
            String A03 = C0845Jo.A03(y9);
            C1031Qv c1031Qv = new C1031Qv();
            A022 = this.A01.A01.A02(this.A01.A00.getText().toString());
            interfaceC1017Qh2.ADp(A03, c1031Qv.A05(A022).A08());
        }
        DialogInterface dialogInterface = this.A00;
        if (A02[6].length() != 13) {
            throw new RuntimeException();
        }
        A02[6] = "1hADnGgCLejuT";
        dialogInterface.cancel();
    }
}
