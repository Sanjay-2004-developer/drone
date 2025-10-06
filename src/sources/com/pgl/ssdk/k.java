package com.pgl.ssdk;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;

/* loaded from: classes4.dex */
class k implements Handler.Callback {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ l f17099a;

    k(l lVar) {
        this.f17099a = lVar;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        int i2;
        int i3;
        boolean a2;
        Handler handler;
        int i4;
        HandlerThread handlerThread;
        HandlerThread handlerThread2;
        i2 = this.f17099a.f17109j;
        i3 = this.f17099a.f17108i;
        if (i2 >= i3) {
            this.f17099a.f17110k = false;
            this.f17099a.f17109j = 0;
            handlerThread2 = this.f17099a.f17111l;
            handlerThread2.quit();
            return false;
        }
        a2 = this.f17099a.a();
        if (a2) {
            this.f17099a.f17110k = false;
            this.f17099a.f17109j = 0;
            handlerThread = this.f17099a.f17111l;
            handlerThread.quit();
            return true;
        }
        handler = this.f17099a.f17112m;
        i4 = this.f17099a.f17107h;
        handler.sendEmptyMessageDelayed(1, i4 * 1);
        l.b(this.f17099a);
        return false;
    }
}
