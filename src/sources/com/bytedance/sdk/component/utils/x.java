package com.bytedance.sdk.component.utils;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* compiled from: WeakHandler.java */
/* loaded from: classes2.dex */
public class x extends Handler {

    /* renamed from: a, reason: collision with root package name */
    protected WeakReference<a> f4045a;

    /* compiled from: WeakHandler.java */
    public interface a {
        void a(Message message);
    }

    public x(a aVar) {
        if (aVar != null) {
            this.f4045a = new WeakReference<>(aVar);
        }
    }

    public x(Looper looper, a aVar) {
        super(looper);
        if (aVar != null) {
            this.f4045a = new WeakReference<>(aVar);
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        a aVar;
        WeakReference<a> weakReference = this.f4045a;
        if (weakReference == null || (aVar = weakReference.get()) == null || message == null) {
            return;
        }
        aVar.a(message);
    }
}
