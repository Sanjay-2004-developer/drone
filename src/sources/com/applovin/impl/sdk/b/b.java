package com.applovin.impl.sdk.b;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import com.applovin.impl.sdk.ad.e;
import com.applovin.impl.sdk.n;
import com.applovin.sdk.AppLovinSdkUtils;

/* loaded from: classes.dex */
public class b {
    private final Activity aIZ;
    private AlertDialog aJa;
    private a aJb;
    private final n sdk;

    public interface a {
        void sR();

        void sS();
    }

    public b(Activity activity, n nVar) {
        this.sdk = nVar;
        this.aIZ = activity;
    }

    public void a(a aVar) {
        this.aJb = aVar;
    }

    public void Jw() {
        this.aIZ.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.b.b$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                b.this.JA();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void JA() {
        AlertDialog alertDialog = this.aJa;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Jz() {
        this.aJa = new AlertDialog.Builder(this.aIZ).setTitle((CharSequence) this.sdk.a(com.applovin.impl.sdk.c.b.aMh)).setMessage((CharSequence) this.sdk.a(com.applovin.impl.sdk.c.b.aMi)).setCancelable(false).setPositiveButton((CharSequence) this.sdk.a(com.applovin.impl.sdk.c.b.aMk), new DialogInterface.OnClickListener() { // from class: com.applovin.impl.sdk.b.b$$ExternalSyntheticLambda4
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                b.this.c(dialogInterface, i2);
            }
        }).setNegativeButton((CharSequence) this.sdk.a(com.applovin.impl.sdk.c.b.aMj), new DialogInterface.OnClickListener() { // from class: com.applovin.impl.sdk.b.b$$ExternalSyntheticLambda5
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                b.this.b(dialogInterface, i2);
            }
        }).show();
    }

    public void Jx() {
        this.aIZ.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.b.b$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                b.this.Jz();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(DialogInterface dialogInterface, int i2) {
        this.aJb.sR();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(DialogInterface dialogInterface, int i2) {
        this.aJb.sS();
    }

    public void a(final e eVar, final Runnable runnable) {
        this.aIZ.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.b.b$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                b.this.b(eVar, runnable);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(e eVar, final Runnable runnable) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this.aIZ);
        builder.setTitle(eVar.Hd());
        String He = eVar.He();
        if (AppLovinSdkUtils.isValidString(He)) {
            builder.setMessage(He);
        }
        builder.setPositiveButton(eVar.Hf(), new DialogInterface.OnClickListener() { // from class: com.applovin.impl.sdk.b.b$$ExternalSyntheticLambda3
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                b.a(runnable, dialogInterface, i2);
            }
        });
        builder.setCancelable(false);
        this.aJa = builder.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Runnable runnable, DialogInterface dialogInterface, int i2) {
        if (runnable != null) {
            runnable.run();
        }
    }

    public boolean Jy() {
        AlertDialog alertDialog = this.aJa;
        if (alertDialog != null) {
            return alertDialog.isShowing();
        }
        return false;
    }
}
