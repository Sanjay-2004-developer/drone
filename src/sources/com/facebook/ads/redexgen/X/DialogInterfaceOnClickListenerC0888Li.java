package com.facebook.ads.redexgen.X;

import android.content.DialogInterface;
import android.widget.EditText;
import java.util.concurrent.Executor;

/* renamed from: com.facebook.ads.redexgen.X.Li, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class DialogInterfaceOnClickListenerC0888Li implements DialogInterface.OnClickListener {
    public final /* synthetic */ EditText A00;
    public final /* synthetic */ C1102Tp A01;

    public DialogInterfaceOnClickListenerC0888Li(C1102Tp c1102Tp, EditText editText) {
        this.A01 = c1102Tp;
        this.A00 = editText;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i2) {
        Executor executor;
        executor = this.A01.A03;
        executor.execute(new C1103Tq(this, dialogInterface));
    }
}
