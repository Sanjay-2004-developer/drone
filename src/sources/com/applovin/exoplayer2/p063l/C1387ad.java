package com.applovin.exoplayer2.p063l;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;

/* renamed from: com.applovin.exoplayer2.l.ad */
/* loaded from: classes.dex */
public class C1387ad implements InterfaceC1396d {
    @Override // com.applovin.exoplayer2.p063l.InterfaceC1396d
    /* renamed from: oM */
    public void mo5805oM() {
    }

    protected C1387ad() {
    }

    @Override // com.applovin.exoplayer2.p063l.InterfaceC1396d
    /* renamed from: oK */
    public long mo5803oK() {
        return SystemClock.elapsedRealtime();
    }

    @Override // com.applovin.exoplayer2.p063l.InterfaceC1396d
    /* renamed from: oL */
    public long mo5804oL() {
        return SystemClock.uptimeMillis();
    }

    @Override // com.applovin.exoplayer2.p063l.InterfaceC1396d
    /* renamed from: a */
    public InterfaceC1407o mo5802a(Looper looper, Handler.Callback callback) {
        return new C1388ae(new Handler(looper, callback));
    }
}
