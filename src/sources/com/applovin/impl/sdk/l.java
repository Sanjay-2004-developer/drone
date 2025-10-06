package com.applovin.impl.sdk;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.l;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
class l implements AppLovinBroadcastManager.Receiver {
    private static AlertDialog aAu;
    private static final AtomicBoolean aAv = new AtomicBoolean();
    private final m aAt;
    private com.applovin.impl.sdk.utils.r ayU;

    public interface a {
        void Be();

        void Bf();
    }

    l(m mVar, n nVar) {
        this.aAt = mVar;
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_PAUSED));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_RESUMED));
    }

    public void a(long j2, final n nVar, final a aVar) {
        if (j2 <= 0) {
            return;
        }
        AlertDialog alertDialog = aAu;
        if (alertDialog == null || !alertDialog.isShowing()) {
            if (aAv.getAndSet(true)) {
                if (j2 < this.ayU.AH()) {
                    nVar.BN();
                    if (x.Fn()) {
                        nVar.BN().f("ConsentAlertManager", "Scheduling consent alert earlier (" + j2 + "ms) than remaining scheduled time (" + this.ayU.AH() + "ms)");
                    }
                    this.ayU.tT();
                } else {
                    nVar.BN();
                    if (x.Fn()) {
                        nVar.BN().h("ConsentAlertManager", "Skip scheduling consent alert - one scheduled already with remaining time of " + this.ayU.AH() + " milliseconds");
                        return;
                    }
                    return;
                }
            }
            nVar.BN();
            if (x.Fn()) {
                nVar.BN().f("ConsentAlertManager", "Scheduling consent alert for " + j2 + " milliseconds");
            }
            this.ayU = com.applovin.impl.sdk.utils.r.b(j2, nVar, new Runnable() { // from class: com.applovin.impl.sdk.l$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    l.this.a(nVar, aVar);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(final n nVar, final a aVar) {
        if (this.aAt.Bg()) {
            nVar.BN();
            if (x.Fn()) {
                nVar.BN().i("ConsentAlertManager", "Consent dialog already showing, skip showing of consent alert");
                return;
            }
            return;
        }
        Activity Az = nVar.BM().Az();
        if (Az == null || !com.applovin.impl.sdk.utils.i.aa(n.getApplicationContext())) {
            if (Az == null) {
                nVar.BN();
                if (x.Fn()) {
                    nVar.BN().i("ConsentAlertManager", "No parent Activity found - rescheduling consent alert...");
                }
            } else {
                nVar.BN();
                if (x.Fn()) {
                    nVar.BN().i("ConsentAlertManager", "No internet available - rescheduling consent alert...");
                }
            }
            aAv.set(false);
            a(((Long) nVar.a(com.applovin.impl.sdk.c.b.aLf)).longValue(), nVar, aVar);
            return;
        }
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.l$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                l.this.b(nVar, aVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(final n nVar, final a aVar) {
        AlertDialog create = new AlertDialog.Builder(nVar.BM().Az()).setTitle((CharSequence) nVar.a(com.applovin.impl.sdk.c.b.aLg)).setMessage((CharSequence) nVar.a(com.applovin.impl.sdk.c.b.aLh)).setCancelable(false).setPositiveButton((CharSequence) nVar.a(com.applovin.impl.sdk.c.b.aLi), new DialogInterface.OnClickListener() { // from class: com.applovin.impl.sdk.l$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                l.a(l.a.this, dialogInterface, i2);
            }
        }).setNegativeButton((CharSequence) nVar.a(com.applovin.impl.sdk.c.b.aLj), new DialogInterface.OnClickListener() { // from class: com.applovin.impl.sdk.l$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                l.this.a(aVar, nVar, dialogInterface, i2);
            }
        }).create();
        aAu = create;
        create.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(a aVar, DialogInterface dialogInterface, int i2) {
        aVar.Be();
        dialogInterface.dismiss();
        aAv.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(a aVar, n nVar, DialogInterface dialogInterface, int i2) {
        aVar.Bf();
        dialogInterface.dismiss();
        aAv.set(false);
        a(((Long) nVar.a(com.applovin.impl.sdk.c.b.aLe)).longValue(), nVar, aVar);
    }

    @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
    public void onReceive(Intent intent, Map<String, Object> map) {
        if (this.ayU == null) {
            return;
        }
        String action = intent.getAction();
        if (SessionTracker.ACTION_APPLICATION_PAUSED.equals(action)) {
            this.ayU.pause();
        } else if (SessionTracker.ACTION_APPLICATION_RESUMED.equals(action)) {
            this.ayU.resume();
        }
    }
}
