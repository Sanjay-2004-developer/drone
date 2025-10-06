package com.facebook.ads.redexgen.p284X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Pair;

/* renamed from: com.facebook.ads.redexgen.X.Az */
/* loaded from: assets/audience_network.dex */
public class HandlerC3970Az extends Handler {
    public static String[] A01 = {"19chgsqBzMImuF0gwnX2kWBGh", "0va0RllBKLagHwkqX9d70BpModZgILa7", "XpojMROpw9tVkn", "wcizW", "UvDBMI562EynJYmanZ8wO6TzDmvB3zda", "jZLpPncA8U18qC4rrohpR2MIc", "dSPbX", "wnd1v8XwPzGQd7q91R22pRoLt2u"};
    public final /* synthetic */ C5310XB A00;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private boolean A01(Message message) {
        int i2;
        if (!(message.arg1 == 1)) {
            return false;
        }
        int i3 = message.arg2 + 1;
        i2 = this.A00.A0D;
        if (i3 > i2) {
            return false;
        }
        Message obtain = Message.obtain(message);
        obtain.arg2 = i3;
        sendMessageDelayed(obtain, A00(i3));
        return true;
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            Object obj = message.obj;
            try {
                switch (message.what) {
                    case 0:
                        e = this.A00.A0B.executeProvisionRequest(this.A00.A0C, (InterfaceC3995BQ) obj);
                        break;
                    case 1:
                        Pair pair = (Pair) obj;
                        e = this.A00.A0B.executeKeyRequest(this.A00.A0C, (InterfaceC3991BM) pair.first, (String) pair.second);
                        break;
                    default:
                        throw new RuntimeException();
                }
            } catch (Exception e2) {
                e = e2;
                if (A01(message)) {
                    return;
                }
                String[] strArr = A01;
                if (strArr[1].charAt(1) != strArr[4].charAt(1)) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A01;
                strArr2[6] = "iOxYX";
                strArr2[7] = "16FbQS5YLOa2TifOFD04FKBpDBi";
            }
            this.A00.A0A.obtainMessage(message.what, Pair.create(obj, e)).sendToTarget();
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Az != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DefaultDrmSession<T>$PostRequestHandler */
    public HandlerC3970Az(C5310XB c5310xb, Looper looper) {
        super(looper);
        this.A00 = c5310xb;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Az != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DefaultDrmSession<T>$PostRequestHandler */
    private long A00(int i2) {
        return Math.min((i2 - 1) * 1000, 5000);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Az != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DefaultDrmSession<T>$PostRequestHandler */
    public final void A02(int i2, Object obj, boolean z) {
        obtainMessage(i2, z ? 1 : 0, 0, obj).sendToTarget();
    }
}
