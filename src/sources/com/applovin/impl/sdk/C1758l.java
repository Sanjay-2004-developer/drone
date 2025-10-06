package com.applovin.impl.sdk;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.C1758l;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.utils.C1800i;
import com.applovin.impl.sdk.utils.C1809r;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.applovin.impl.sdk.l */
/* loaded from: classes.dex */
class C1758l implements AppLovinBroadcastManager.Receiver {
    private static AlertDialog aAu;
    private static final AtomicBoolean aAv = new AtomicBoolean();
    private final C1759m aAt;
    private C1809r ayU;

    /* renamed from: com.applovin.impl.sdk.l$a */
    public interface a {
        /* renamed from: Be */
        void mo9035Be();

        /* renamed from: Bf */
        void mo9036Bf();
    }

    C1758l(C1759m c1759m, C1760n c1760n) {
        this.aAt = c1759m;
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_PAUSED));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_RESUMED));
    }

    /* renamed from: a */
    public void m9034a(long j2, final C1760n c1760n, final a aVar) {
        if (j2 <= 0) {
            return;
        }
        AlertDialog alertDialog = aAu;
        if (alertDialog == null || !alertDialog.isShowing()) {
            if (aAv.getAndSet(true)) {
                if (j2 < this.ayU.m9854AH()) {
                    c1760n.m9105BN();
                    if (C1820x.m10022Fn()) {
                        c1760n.m9105BN().m10033f("ConsentAlertManager", "Scheduling consent alert earlier (" + j2 + "ms) than remaining scheduled time (" + this.ayU.m9854AH() + "ms)");
                    }
                    this.ayU.m9855tT();
                } else {
                    c1760n.m9105BN();
                    if (C1820x.m10022Fn()) {
                        c1760n.m9105BN().m10035h("ConsentAlertManager", "Skip scheduling consent alert - one scheduled already with remaining time of " + this.ayU.m9854AH() + " milliseconds");
                        return;
                    }
                    return;
                }
            }
            c1760n.m9105BN();
            if (C1820x.m10022Fn()) {
                c1760n.m9105BN().m10033f("ConsentAlertManager", "Scheduling consent alert for " + j2 + " milliseconds");
            }
            this.ayU = C1809r.m9852b(j2, c1760n, new Runnable() { // from class: com.applovin.impl.sdk.l$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    C1758l.this.m9032a(c1760n, aVar);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m9032a(final C1760n c1760n, final a aVar) {
        if (this.aAt.m9049Bg()) {
            c1760n.m9105BN();
            if (C1820x.m10022Fn()) {
                c1760n.m9105BN().m10036i("ConsentAlertManager", "Consent dialog already showing, skip showing of consent alert");
                return;
            }
            return;
        }
        Activity m8419Az = c1760n.m9104BM().m8419Az();
        if (m8419Az == null || !C1800i.m9685aa(C1760n.getApplicationContext())) {
            if (m8419Az == null) {
                c1760n.m9105BN();
                if (C1820x.m10022Fn()) {
                    c1760n.m9105BN().m10036i("ConsentAlertManager", "No parent Activity found - rescheduling consent alert...");
                }
            } else {
                c1760n.m9105BN();
                if (C1820x.m10022Fn()) {
                    c1760n.m9105BN().m10036i("ConsentAlertManager", "No internet available - rescheduling consent alert...");
                }
            }
            aAv.set(false);
            m9034a(((Long) c1760n.m9165a(C1709b.aLf)).longValue(), c1760n, aVar);
            return;
        }
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.l$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                C1758l.this.m9033b(c1760n, aVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m9033b(final C1760n c1760n, final a aVar) {
        AlertDialog create = new AlertDialog.Builder(c1760n.m9104BM().m8419Az()).setTitle((CharSequence) c1760n.m9165a(C1709b.aLg)).setMessage((CharSequence) c1760n.m9165a(C1709b.aLh)).setCancelable(false).setPositiveButton((CharSequence) c1760n.m9165a(C1709b.aLi), new DialogInterface.OnClickListener() { // from class: com.applovin.impl.sdk.l$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                C1758l.m9030a(C1758l.a.this, dialogInterface, i2);
            }
        }).setNegativeButton((CharSequence) c1760n.m9165a(C1709b.aLj), new DialogInterface.OnClickListener() { // from class: com.applovin.impl.sdk.l$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                C1758l.this.m9031a(aVar, c1760n, dialogInterface, i2);
            }
        }).create();
        aAu = create;
        create.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m9030a(a aVar, DialogInterface dialogInterface, int i2) {
        aVar.mo9035Be();
        dialogInterface.dismiss();
        aAv.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m9031a(a aVar, C1760n c1760n, DialogInterface dialogInterface, int i2) {
        aVar.mo9036Bf();
        dialogInterface.dismiss();
        aAv.set(false);
        m9034a(((Long) c1760n.m9165a(C1709b.aLe)).longValue(), c1760n, aVar);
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
