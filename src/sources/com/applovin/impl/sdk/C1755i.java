package com.applovin.impl.sdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.C1755i;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* renamed from: com.applovin.impl.sdk.i */
/* loaded from: classes.dex */
public class C1755i extends BroadcastReceiver implements AppLovinBroadcastManager.Receiver {
    public static int aAb = -1;

    /* renamed from: E */
    private final Context f5618E;

    /* renamed from: K */
    private final AudioManager f5619K;
    private final Set<a> aAc = new HashSet();
    private final Object aAd = new Object();
    private boolean aAe;
    private int aAf;
    private final C1760n sdk;

    /* renamed from: com.applovin.impl.sdk.i$a */
    public interface a {
        /* renamed from: ge */
        void mo6832ge(int i2);
    }

    /* renamed from: gx */
    public static boolean m8991gx(int i2) {
        return i2 == 0 || i2 == 1;
    }

    C1755i(C1760n c1760n) {
        this.sdk = c1760n;
        Context applicationContext = C1760n.getApplicationContext();
        this.f5618E = applicationContext;
        this.f5619K = (AudioManager) applicationContext.getSystemService("audio");
    }

    /* renamed from: AV */
    public int m8993AV() {
        return this.f5619K.getRingerMode();
    }

    /* renamed from: a */
    public void m8994a(a aVar) {
        synchronized (this.aAd) {
            if (this.aAc.contains(aVar)) {
                return;
            }
            this.aAc.add(aVar);
            if (this.aAc.size() == 1) {
                m8988AW();
            }
        }
    }

    /* renamed from: b */
    public void m8995b(a aVar) {
        synchronized (this.aAd) {
            if (this.aAc.contains(aVar)) {
                this.aAc.remove(aVar);
                if (this.aAc.isEmpty()) {
                    m8989AX();
                }
            }
        }
    }

    /* renamed from: AW */
    private void m8988AW() {
        this.sdk.m9105BN();
        if (C1820x.m10022Fn()) {
            this.sdk.m9105BN().m10033f("AudioSessionManager", "Observing ringer mode...");
        }
        this.aAf = aAb;
        this.f5618E.registerReceiver(this, new IntentFilter("android.media.RINGER_MODE_CHANGED"));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_PAUSED));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_RESUMED));
    }

    /* renamed from: AX */
    private void m8989AX() {
        this.sdk.m9105BN();
        if (C1820x.m10022Fn()) {
            this.sdk.m9105BN().m10033f("AudioSessionManager", "Stopping observation of mute switch state...");
        }
        this.f5618E.unregisterReceiver(this);
        AppLovinBroadcastManager.unregisterReceiver(this);
    }

    /* renamed from: gy */
    private void m8992gy(final int i2) {
        if (this.aAe) {
            return;
        }
        this.sdk.m9105BN();
        if (C1820x.m10022Fn()) {
            this.sdk.m9105BN().m10033f("AudioSessionManager", "Ringer mode is " + i2);
        }
        synchronized (this.aAd) {
            for (final a aVar : this.aAc) {
                AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.i$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        C1755i.a.this.mo6832ge(i2);
                    }
                });
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if ("android.media.RINGER_MODE_CHANGED".equals(intent.getAction())) {
            m8992gy(this.f5619K.getRingerMode());
        }
    }

    @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
    public void onReceive(Intent intent, Map<String, Object> map) {
        String action = intent.getAction();
        if (SessionTracker.ACTION_APPLICATION_PAUSED.equals(action)) {
            this.aAe = true;
            this.aAf = this.f5619K.getRingerMode();
        } else if (SessionTracker.ACTION_APPLICATION_RESUMED.equals(action)) {
            this.aAe = false;
            if (this.aAf != this.f5619K.getRingerMode()) {
                this.aAf = aAb;
                m8992gy(this.f5619K.getRingerMode());
            }
        }
    }
}
