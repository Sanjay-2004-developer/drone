package com.bytedance.sdk.component.utils;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* compiled from: WeakHandler.java */
/* renamed from: com.bytedance.sdk.component.utils.x */
/* loaded from: classes2.dex */
public class HandlerC2540x extends Handler {

    /* renamed from: a */
    protected WeakReference<a> f8743a;

    /* compiled from: WeakHandler.java */
    /* renamed from: com.bytedance.sdk.component.utils.x$a */
    public interface a {
        /* renamed from: a */
        void mo10470a(Message message);
    }

    public HandlerC2540x(a aVar) {
        if (aVar != null) {
            this.f8743a = new WeakReference<>(aVar);
        }
    }

    public HandlerC2540x(Looper looper, a aVar) {
        super(looper);
        if (aVar != null) {
            this.f8743a = new WeakReference<>(aVar);
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        a aVar;
        WeakReference<a> weakReference = this.f8743a;
        if (weakReference == null || (aVar = weakReference.get()) == null || message == null) {
            return;
        }
        aVar.mo10470a(message);
    }
}
