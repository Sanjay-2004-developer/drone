package com.facebook.ads.redexgen.p284X;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Choreographer;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.IA */
/* loaded from: assets/audience_network.dex */
public final class ChoreographerFrameCallbackC4388IA implements Choreographer.FrameCallback, Handler.Callback {
    public static byte[] A05;
    public static final ChoreographerFrameCallbackC4388IA A06;
    public int A00;
    public Choreographer A01;
    public final Handler A02;
    public final HandlerThread A03;
    public volatile long A04 = C7963C.TIME_UNSET;

    public static String A01(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A05, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 91);
        }
        return new String(copyOfRange);
    }

    public static void A05() {
        A05 = new byte[]{105, 66, 69, 88, 79, 69, 77, 88, 75, 90, 66, 79, 88, 101, 93, 68, 79, 88, 16, 98, 75, 68, 78, 70, 79, 88};
    }

    static {
        A05();
        A06 = new ChoreographerFrameCallbackC4388IA();
    }

    public ChoreographerFrameCallbackC4388IA() {
        HandlerThread handlerThread = new HandlerThread(A01(0, 26, 113));
        this.A03 = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper(), this);
        this.A02 = handler;
        handler.sendEmptyMessage(0);
    }

    public static ChoreographerFrameCallbackC4388IA A00() {
        return A06;
    }

    private void A02() {
        int i2 = this.A00 + 1;
        this.A00 = i2;
        if (i2 == 1) {
            this.A01.postFrameCallback(this);
        }
    }

    private void A03() {
        this.A01 = Choreographer.getInstance();
    }

    private void A04() {
        int i2 = this.A00 - 1;
        this.A00 = i2;
        if (i2 == 0) {
            this.A01.removeFrameCallback(this);
            this.A04 = C7963C.TIME_UNSET;
        }
    }

    public final void A06() {
        this.A02.sendEmptyMessage(1);
    }

    public final void A07() {
        this.A02.sendEmptyMessage(2);
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j2) {
        this.A04 = j2;
        this.A01.postFrameCallbackDelayed(this, 500L);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        switch (message.what) {
            case 0:
                A03();
                break;
            case 1:
                A02();
                break;
            case 2:
                A04();
                break;
        }
        return true;
    }
}
