package com.pgl.ssdk;

import android.content.Context;
import androidx.work.WorkRequest;
import com.pgl.ssdk.ces.C8581a;

/* renamed from: com.pgl.ssdk.C */
/* loaded from: classes4.dex */
public class RunnableC8574C implements Runnable {

    /* renamed from: a */
    private final byte[] f24619a;

    /* renamed from: b */
    private final HandlerThreadC8572A f24620b;

    /* renamed from: c */
    private final Context f24621c;

    public RunnableC8574C(byte[] bArr, Context context, HandlerThreadC8572A handlerThreadC8572A) {
        this.f24619a = bArr;
        this.f24620b = handlerThreadC8572A;
        this.f24621c = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        Object meta = C8581a.meta(302, this.f24621c, this.f24619a);
        if ((meta instanceof Integer) && ((Integer) meta).intValue() == 0) {
            HandlerThreadC8572A handlerThreadC8572A = this.f24620b;
            handlerThreadC8572A.f24609b = 0;
            handlerThreadC8572A.quit();
        } else if (!(meta instanceof String)) {
            HandlerThreadC8572A handlerThreadC8572A2 = this.f24620b;
            handlerThreadC8572A2.f24609b++;
            handlerThreadC8572A2.f24614g.sendEmptyMessageDelayed(1, WorkRequest.MIN_BACKOFF_MILLIS);
            return;
        } else {
            HandlerThreadC8572A handlerThreadC8572A3 = this.f24620b;
            handlerThreadC8572A3.f24609b = 0;
            handlerThreadC8572A3.quit();
            C8608y.f24700c = (String) meta;
        }
        C8608y.f24698a = 200;
    }
}
