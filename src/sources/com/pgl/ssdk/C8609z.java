package com.pgl.ssdk;

import android.content.Context;
import android.os.Handler;
import android.os.Message;

/* renamed from: com.pgl.ssdk.z */
/* loaded from: classes4.dex */
class C8609z implements Handler.Callback {

    /* renamed from: a */
    final /* synthetic */ HandlerThreadC8572A f24702a;

    C8609z(HandlerThreadC8572A handlerThreadC8572A) {
        this.f24702a = handlerThreadC8572A;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        int i2;
        byte[] bArr;
        int i3;
        HandlerC8601r m29092b;
        Context context;
        String str;
        byte[] bArr2;
        HandlerThreadC8572A handlerThreadC8572A = this.f24702a;
        int i4 = handlerThreadC8572A.f24609b;
        i2 = handlerThreadC8572A.f24608a;
        if (i4 >= i2) {
            HandlerThreadC8572A handlerThreadC8572A2 = this.f24702a;
            handlerThreadC8572A2.f24609b = 0;
            handlerThreadC8572A2.quit();
            C8608y.f24698a = 500;
            return false;
        }
        try {
            str = this.f24702a.f24612e;
            bArr2 = this.f24702a.f24613f;
            bArr = C8576E.m29031a(str, bArr2);
        } catch (Throwable unused) {
            bArr = null;
        }
        if (bArr != null && (m29092b = C8604u.m29091a().m29092b()) != null) {
            context = this.f24702a.f24611d;
            m29092b.post(new RunnableC8574C(bArr, context, this.f24702a));
            return true;
        }
        HandlerThreadC8572A handlerThreadC8572A3 = this.f24702a;
        Handler handler = handlerThreadC8572A3.f24614g;
        i3 = handlerThreadC8572A3.f24610c;
        handler.sendEmptyMessageDelayed(1, i3 * 1);
        this.f24702a.f24609b++;
        return false;
    }
}
