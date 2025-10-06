package com.pgl.ssdk;

import android.os.HandlerThread;
import java.lang.ref.WeakReference;

/* renamed from: com.pgl.ssdk.v */
/* loaded from: classes4.dex */
public class HandlerC8605v extends HandlerC8601r implements InterfaceC8606w {

    /* renamed from: b */
    private final HandlerThread f24696b;

    HandlerC8605v(HandlerThread handlerThread, InterfaceC8600q interfaceC8600q) {
        super(handlerThread.getLooper(), interfaceC8600q);
        this.f24696b = handlerThread;
    }

    /* renamed from: a */
    public void m29093a(InterfaceC8600q interfaceC8600q) {
        this.f24692a = new WeakReference(interfaceC8600q);
    }

    /* renamed from: a */
    public void m29094a(String str) {
        HandlerThread handlerThread = this.f24696b;
        if (handlerThread != null) {
            handlerThread.setName(str);
        }
    }
}
