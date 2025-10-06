package com.facebook.ads.redexgen.X;

import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;

/* renamed from: com.facebook.ads.redexgen.X.Pt, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C1003Pt implements AudioManager.OnAudioFocusChangeListener {
    public final /* synthetic */ C05416s A00;

    public C1003Pt(C05416s c05416s) {
        this.A00 = c05416s;
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i2) {
        new Handler(Looper.getMainLooper()).post(new K1(this, i2));
    }
}
