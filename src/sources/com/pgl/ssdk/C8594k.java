package com.pgl.ssdk;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;

/* renamed from: com.pgl.ssdk.k */
/* loaded from: classes4.dex */
class C8594k implements Handler.Callback {

    /* renamed from: a */
    final /* synthetic */ AbstractC8595l f24669a;

    C8594k(AbstractC8595l abstractC8595l) {
        this.f24669a = abstractC8595l;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        int i2;
        int i3;
        boolean m29074a;
        Handler handler;
        int i4;
        HandlerThread handlerThread;
        HandlerThread handlerThread2;
        i2 = this.f24669a.f24679j;
        i3 = this.f24669a.f24678i;
        if (i2 >= i3) {
            this.f24669a.f24680k = false;
            this.f24669a.f24679j = 0;
            handlerThread2 = this.f24669a.f24681l;
            handlerThread2.quit();
            return false;
        }
        m29074a = this.f24669a.m29074a();
        if (m29074a) {
            this.f24669a.f24680k = false;
            this.f24669a.f24679j = 0;
            handlerThread = this.f24669a.f24681l;
            handlerThread.quit();
            return true;
        }
        handler = this.f24669a.f24682m;
        i4 = this.f24669a.f24677h;
        handler.sendEmptyMessageDelayed(1, i4 * 1);
        AbstractC8595l.m29076b(this.f24669a);
        return false;
    }
}
