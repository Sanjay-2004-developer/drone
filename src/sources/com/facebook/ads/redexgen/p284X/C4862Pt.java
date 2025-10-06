package com.facebook.ads.redexgen.p284X;

import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;

/* renamed from: com.facebook.ads.redexgen.X.Pt */
/* loaded from: assets/audience_network.dex */
public class C4862Pt implements AudioManager.OnAudioFocusChangeListener {
    public final /* synthetic */ C37246s A00;

    public C4862Pt(C37246s c37246s) {
        this.A00 = c37246s;
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i2) {
        new Handler(Looper.getMainLooper()).post(new C4500K1(this, i2));
    }
}
