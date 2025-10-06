package com.facebook.ads.redexgen.p284X;

import android.content.DialogInterface;
import java.util.Map;

/* renamed from: com.facebook.ads.redexgen.X.Tq */
/* loaded from: assets/audience_network.dex */
public class C5106Tq extends AbstractRunnableC4507K8 {
    public static String[] A02 = {"r", "tRYI", "7UJuVMqBcP2QEoAe5I9ReZPElv0qEy55", "leQvAr8Bdm", "IrxDcEzjLLQBxw", "x58zC904VQqUCNnuzCjkyAfM", "58DZzAqOGTGaE", "1xO3"};
    public final /* synthetic */ DialogInterface A00;
    public final /* synthetic */ DialogInterfaceOnClickListenerC4603Li A01;

    public C5106Tq(DialogInterfaceOnClickListenerC4603Li dialogInterfaceOnClickListenerC4603Li, DialogInterface dialogInterface) {
        this.A01 = dialogInterfaceOnClickListenerC4603Li;
        this.A00 = dialogInterface;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractRunnableC4507K8
    public final void A06() {
        InterfaceC4912Qh interfaceC4912Qh;
        InterfaceC4912Qh interfaceC4912Qh2;
        C5370Y9 c5370y9;
        Map<? extends String, ? extends String> A022;
        interfaceC4912Qh = this.A01.A01.A02;
        if (interfaceC4912Qh != null) {
            interfaceC4912Qh2 = this.A01.A01.A02;
            c5370y9 = this.A01.A01.A00;
            String A03 = C4488Jo.A03(c5370y9);
            C4926Qv c4926Qv = new C4926Qv();
            A022 = this.A01.A01.A02(this.A01.A00.getText().toString());
            interfaceC4912Qh2.ADp(A03, c4926Qv.A05(A022).A08());
        }
        DialogInterface dialogInterface = this.A00;
        if (A02[6].length() != 13) {
            throw new RuntimeException();
        }
        A02[6] = "1hADnGgCLejuT";
        dialogInterface.cancel();
    }
}
