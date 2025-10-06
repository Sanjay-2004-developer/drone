package com.pgl.ssdk;

import android.os.HandlerThread;
import java.lang.ref.WeakReference;

/* loaded from: classes4.dex */
public class v extends r implements w {

    /* renamed from: b, reason: collision with root package name */
    private final HandlerThread f17126b;

    v(HandlerThread handlerThread, q qVar) {
        super(handlerThread.getLooper(), qVar);
        this.f17126b = handlerThread;
    }

    public void a(q qVar) {
        this.f17122a = new WeakReference(qVar);
    }

    public void a(String str) {
        HandlerThread handlerThread = this.f17126b;
        if (handlerThread != null) {
            handlerThread.setName(str);
        }
    }
}
