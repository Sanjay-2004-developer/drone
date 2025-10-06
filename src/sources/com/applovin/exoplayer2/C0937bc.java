package com.applovin.exoplayer2;

import android.content.Context;
import android.net.wifi.WifiManager;
import com.applovin.exoplayer2.p063l.C1409q;
import com.ironsource.network.C7167b;

/* renamed from: com.applovin.exoplayer2.bc */
/* loaded from: classes.dex */
final class C0937bc {

    /* renamed from: iV */
    private boolean f2261iV;

    /* renamed from: iW */
    private boolean f2262iW;

    /* renamed from: iX */
    private final WifiManager f2263iX;

    /* renamed from: iY */
    private WifiManager.WifiLock f2264iY;

    public C0937bc(Context context) {
        this.f2263iX = (WifiManager) context.getApplicationContext().getSystemService(C7167b.f17126b);
    }

    public void setEnabled(boolean z) {
        if (z && this.f2264iY == null) {
            WifiManager wifiManager = this.f2263iX;
            if (wifiManager == null) {
                C1409q.m6001h("WifiLockManager", "WifiManager is null, therefore not creating the WifiLock.");
                return;
            } else {
                WifiManager.WifiLock createWifiLock = wifiManager.createWifiLock(3, "ExoPlayer:WifiLockManager");
                this.f2264iY = createWifiLock;
                createWifiLock.setReferenceCounted(false);
            }
        }
        this.f2261iV = z;
        m3237dp();
    }

    /* renamed from: C */
    public void m3238C(boolean z) {
        this.f2262iW = z;
        m3237dp();
    }

    /* renamed from: dp */
    private void m3237dp() {
        WifiManager.WifiLock wifiLock = this.f2264iY;
        if (wifiLock == null) {
            return;
        }
        if (this.f2261iV && this.f2262iW) {
            wifiLock.acquire();
        } else {
            wifiLock.release();
        }
    }
}
