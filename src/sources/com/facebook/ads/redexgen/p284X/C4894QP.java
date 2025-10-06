package com.facebook.ads.redexgen.p284X;

import android.widget.MediaController;

/* renamed from: com.facebook.ads.redexgen.X.QP */
/* loaded from: assets/audience_network.dex */
public class C4894QP implements MediaController.MediaPlayerControl {
    public static String[] A01 = {"T46fCpiGc88W2sm67KitVw29EyPc3", "CnzVRlVQiaWVzZBS", "ndpW2a6BPo0GfPTTlqn3VUL3zbZB353", "6dBvfVqLyh6nhF4N5m", "imXeYKfRY50epxOYIoCDJpdee5DGPOn9", "a2YCts1Ck8i", "mjIxnllGj7l0AybsaVU42LegCoMqgA9", "OPSSIwvLFtyh4B3JmayX8W92hCUnvGiN"};
    public final /* synthetic */ TextureViewSurfaceTextureListenerC4425Il A00;

    public C4894QP(TextureViewSurfaceTextureListenerC4425Il textureViewSurfaceTextureListenerC4425Il) {
        this.A00 = textureViewSurfaceTextureListenerC4425Il;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public final boolean canPause() {
        return true;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public final boolean canSeekBackward() {
        return true;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public final boolean canSeekForward() {
        return true;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public final int getAudioSessionId() {
        C4888QJ c4888qj;
        C4888QJ c4888qj2;
        c4888qj = this.A00.A0C;
        if (c4888qj == null) {
            return 0;
        }
        c4888qj2 = this.A00.A0C;
        return c4888qj2.A04();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public final int getBufferPercentage() {
        C4888QJ c4888qj;
        C4888QJ c4888qj2;
        c4888qj = this.A00.A0C;
        if (c4888qj == null) {
            return 0;
        }
        c4888qj2 = this.A00.A0C;
        return c4888qj2.A05();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public final int getCurrentPosition() {
        return this.A00.getCurrentPosition();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public final int getDuration() {
        return this.A00.getDuration();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public final boolean isPlaying() {
        C4888QJ c4888qj;
        C4888QJ c4888qj2;
        c4888qj = this.A00.A0C;
        if (c4888qj != null) {
            c4888qj2 = this.A00.A0C;
            if (c4888qj2.A0J()) {
                return true;
            }
        }
        return false;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public final void pause() {
        InterfaceC4904QZ interfaceC4904QZ;
        InterfaceC4904QZ interfaceC4904QZ2;
        interfaceC4904QZ = this.A00.A0F;
        if (interfaceC4904QZ != null) {
            interfaceC4904QZ2 = this.A00.A0F;
            String[] strArr = A01;
            if (strArr[1].length() == strArr[5].length()) {
                throw new RuntimeException();
            }
            A01[3] = "BHfWGVDMvGTMo8ZI3A6S5KtrLH6Ee";
            interfaceC4904QZ2.AC1();
        }
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public final void seekTo(int i2) {
        this.A00.seekTo(i2);
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public final void start() {
        InterfaceC4904QZ interfaceC4904QZ;
        InterfaceC4904QZ interfaceC4904QZ2;
        interfaceC4904QZ = this.A00.A0F;
        if (interfaceC4904QZ != null) {
            interfaceC4904QZ2 = this.A00.A0F;
            interfaceC4904QZ2.AC2();
        }
    }
}
