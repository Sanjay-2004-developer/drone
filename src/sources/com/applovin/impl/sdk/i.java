package com.applovin.impl.sdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.i;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public class i extends BroadcastReceiver implements AppLovinBroadcastManager.Receiver {
    public static int aAb = -1;
    private final Context E;
    private final AudioManager K;
    private final Set<a> aAc = new HashSet();
    private final Object aAd = new Object();
    private boolean aAe;
    private int aAf;
    private final n sdk;

    public interface a {
        void ge(int i2);
    }

    public static boolean gx(int i2) {
        return i2 == 0 || i2 == 1;
    }

    i(n nVar) {
        this.sdk = nVar;
        Context applicationContext = n.getApplicationContext();
        this.E = applicationContext;
        this.K = (AudioManager) applicationContext.getSystemService("audio");
    }

    public int AV() {
        return this.K.getRingerMode();
    }

    public void a(a aVar) {
        synchronized (this.aAd) {
            if (this.aAc.contains(aVar)) {
                return;
            }
            this.aAc.add(aVar);
            if (this.aAc.size() == 1) {
                AW();
            }
        }
    }

    public void b(a aVar) {
        synchronized (this.aAd) {
            if (this.aAc.contains(aVar)) {
                this.aAc.remove(aVar);
                if (this.aAc.isEmpty()) {
                    AX();
                }
            }
        }
    }

    private void AW() {
        this.sdk.BN();
        if (x.Fn()) {
            this.sdk.BN().f("AudioSessionManager", "Observing ringer mode...");
        }
        this.aAf = aAb;
        this.E.registerReceiver(this, new IntentFilter("android.media.RINGER_MODE_CHANGED"));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_PAUSED));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_RESUMED));
    }

    private void AX() {
        this.sdk.BN();
        if (x.Fn()) {
            this.sdk.BN().f("AudioSessionManager", "Stopping observation of mute switch state...");
        }
        this.E.unregisterReceiver(this);
        AppLovinBroadcastManager.unregisterReceiver(this);
    }

    private void gy(final int i2) {
        if (this.aAe) {
            return;
        }
        this.sdk.BN();
        if (x.Fn()) {
            this.sdk.BN().f("AudioSessionManager", "Ringer mode is " + i2);
        }
        synchronized (this.aAd) {
            for (final a aVar : this.aAc) {
                AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.i$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        i.a.this.ge(i2);
                    }
                });
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if ("android.media.RINGER_MODE_CHANGED".equals(intent.getAction())) {
            gy(this.K.getRingerMode());
        }
    }

    @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
    public void onReceive(Intent intent, Map<String, Object> map) {
        String action = intent.getAction();
        if (SessionTracker.ACTION_APPLICATION_PAUSED.equals(action)) {
            this.aAe = true;
            this.aAf = this.K.getRingerMode();
        } else if (SessionTracker.ACTION_APPLICATION_RESUMED.equals(action)) {
            this.aAe = false;
            if (this.aAf != this.K.getRingerMode()) {
                this.aAf = aAb;
                gy(this.K.getRingerMode());
            }
        }
    }
}
