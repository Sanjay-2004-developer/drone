package com.facebook.ads.redexgen.p284X;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;

/* renamed from: com.facebook.ads.redexgen.X.Ks */
/* loaded from: assets/audience_network.dex */
public final class C4551Ks {
    public static void A00(DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2, Context context) {
        if (context == null || !(context instanceof Activity)) {
            onClickListener.onClick(null, 0);
        } else {
            AlertDialog.Builder builder = new AlertDialog.Builder(context).setTitle(C4403IP.A0X(context)).setMessage(C4403IP.A0V(context)).setPositiveButton(C4403IP.A0W(context), new DialogInterfaceOnClickListenerC4550Kr(onClickListener)).setNegativeButton(C4403IP.A0U(context), new DialogInterfaceOnClickListenerC4549Kq(onClickListener2));
            builder.show();
        }
    }
}
