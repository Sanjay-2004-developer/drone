package com.applovin.exoplayer2;

import android.content.Context;
import android.os.PowerManager;
import com.applovin.exoplayer2.p063l.C1409q;

/* renamed from: com.applovin.exoplayer2.bb */
/* loaded from: classes.dex */
final class C0936bb {

    /* renamed from: iT */
    private final PowerManager f2257iT;

    /* renamed from: iU */
    private PowerManager.WakeLock f2258iU;

    /* renamed from: iV */
    private boolean f2259iV;

    /* renamed from: iW */
    private boolean f2260iW;

    public C0936bb(Context context) {
        this.f2257iT = (PowerManager) context.getApplicationContext().getSystemService("power");
    }

    public void setEnabled(boolean z) {
        if (z && this.f2258iU == null) {
            PowerManager powerManager = this.f2257iT;
            if (powerManager == null) {
                C1409q.m6001h("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
                return;
            } else {
                PowerManager.WakeLock newWakeLock = powerManager.newWakeLock(1, "ExoPlayer:WakeLockManager");
                this.f2258iU = newWakeLock;
                newWakeLock.setReferenceCounted(false);
            }
        }
        this.f2259iV = z;
        m3235do();
    }

    /* renamed from: C */
    public void m3236C(boolean z) {
        this.f2260iW = z;
        m3235do();
    }

    /* renamed from: do */
    private void m3235do() {
        PowerManager.WakeLock wakeLock = this.f2258iU;
        if (wakeLock == null) {
            return;
        }
        if (this.f2259iV && this.f2260iW) {
            wakeLock.acquire();
        } else {
            wakeLock.release();
        }
    }
}
