package com.applovin.impl.sdk.p102b;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.p101ad.AbstractC1694e;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.sdk.AppLovinSdkUtils;

/* renamed from: com.applovin.impl.sdk.b.b */
/* loaded from: classes.dex */
public class C1705b {
    private final Activity aIZ;
    private AlertDialog aJa;
    private a aJb;
    private final C1760n sdk;

    /* renamed from: com.applovin.impl.sdk.b.b$a */
    public interface a {
        /* renamed from: sR */
        void mo6840sR();

        /* renamed from: sS */
        void mo6841sS();
    }

    public C1705b(Activity activity, C1760n c1760n) {
        this.sdk = c1760n;
        this.aIZ = activity;
    }

    /* renamed from: a */
    public void m8693a(a aVar) {
        this.aJb = aVar;
    }

    /* renamed from: Jw */
    public void m8689Jw() {
        this.aIZ.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.b.b$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                C1705b.this.m8683JA();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: JA */
    public /* synthetic */ void m8683JA() {
        AlertDialog alertDialog = this.aJa;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Jz */
    public /* synthetic */ void m8684Jz() {
        this.aJa = new AlertDialog.Builder(this.aIZ).setTitle((CharSequence) this.sdk.m9165a(C1709b.aMh)).setMessage((CharSequence) this.sdk.m9165a(C1709b.aMi)).setCancelable(false).setPositiveButton((CharSequence) this.sdk.m9165a(C1709b.aMk), new DialogInterface.OnClickListener() { // from class: com.applovin.impl.sdk.b.b$$ExternalSyntheticLambda4
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                C1705b.this.m8688c(dialogInterface, i2);
            }
        }).setNegativeButton((CharSequence) this.sdk.m9165a(C1709b.aMj), new DialogInterface.OnClickListener() { // from class: com.applovin.impl.sdk.b.b$$ExternalSyntheticLambda5
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                C1705b.this.m8686b(dialogInterface, i2);
            }
        }).show();
    }

    /* renamed from: Jx */
    public void m8690Jx() {
        this.aIZ.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.b.b$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                C1705b.this.m8684Jz();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public /* synthetic */ void m8688c(DialogInterface dialogInterface, int i2) {
        this.aJb.mo6840sR();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m8686b(DialogInterface dialogInterface, int i2) {
        this.aJb.mo6841sS();
    }

    /* renamed from: a */
    public void m8692a(final AbstractC1694e abstractC1694e, final Runnable runnable) {
        this.aIZ.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.b.b$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                C1705b.this.m8687b(abstractC1694e, runnable);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m8687b(AbstractC1694e abstractC1694e, final Runnable runnable) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this.aIZ);
        builder.setTitle(abstractC1694e.m8600Hd());
        String m8601He = abstractC1694e.m8601He();
        if (AppLovinSdkUtils.isValidString(m8601He)) {
            builder.setMessage(m8601He);
        }
        builder.setPositiveButton(abstractC1694e.m8602Hf(), new DialogInterface.OnClickListener() { // from class: com.applovin.impl.sdk.b.b$$ExternalSyntheticLambda3
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                C1705b.m8685a(runnable, dialogInterface, i2);
            }
        });
        builder.setCancelable(false);
        this.aJa = builder.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m8685a(Runnable runnable, DialogInterface dialogInterface, int i2) {
        if (runnable != null) {
            runnable.run();
        }
    }

    /* renamed from: Jy */
    public boolean m8691Jy() {
        AlertDialog alertDialog = this.aJa;
        if (alertDialog != null) {
            return alertDialog.isShowing();
        }
        return false;
    }
}
