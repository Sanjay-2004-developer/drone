package com.facebook.ads.redexgen.p284X;

import android.content.DialogInterface;
import android.widget.EditText;
import java.util.concurrent.Executor;

/* renamed from: com.facebook.ads.redexgen.X.Li */
/* loaded from: assets/audience_network.dex */
public class DialogInterfaceOnClickListenerC4603Li implements DialogInterface.OnClickListener {
    public final /* synthetic */ EditText A00;
    public final /* synthetic */ C5105Tp A01;

    public DialogInterfaceOnClickListenerC4603Li(C5105Tp c5105Tp, EditText editText) {
        this.A01 = c5105Tp;
        this.A00 = editText;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i2) {
        Executor executor;
        executor = this.A01.A03;
        executor.execute(new C5106Tq(this, dialogInterface));
    }
}
