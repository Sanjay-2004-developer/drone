package com.pgl.ssdk;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* renamed from: com.pgl.ssdk.r */
/* loaded from: classes4.dex */
public class HandlerC8601r extends Handler {

    /* renamed from: a */
    protected WeakReference f24692a;

    public HandlerC8601r(Looper looper, InterfaceC8600q interfaceC8600q) {
        super(looper);
        if (interfaceC8600q != null) {
            this.f24692a = new WeakReference(interfaceC8600q);
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        InterfaceC8600q interfaceC8600q;
        WeakReference weakReference = this.f24692a;
        if (weakReference == null || (interfaceC8600q = (InterfaceC8600q) weakReference.get()) == null || message == null) {
            return;
        }
        interfaceC8600q.m29089a(message);
    }
}
