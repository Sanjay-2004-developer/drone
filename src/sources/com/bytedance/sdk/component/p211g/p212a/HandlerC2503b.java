package com.bytedance.sdk.component.p211g.p212a;

import android.os.HandlerThread;
import com.bytedance.sdk.component.utils.HandlerC2540x;
import java.lang.ref.WeakReference;

/* compiled from: HandlerWapper.java */
/* renamed from: com.bytedance.sdk.component.g.a.b */
/* loaded from: classes2.dex */
public class HandlerC2503b extends HandlerC2540x implements InterfaceC2504c {

    /* renamed from: b */
    private final HandlerThread f8665b;

    HandlerC2503b(HandlerThread handlerThread, HandlerC2540x.a aVar) {
        super(handlerThread.getLooper(), aVar);
        this.f8665b = handlerThread;
    }

    @Override // com.bytedance.sdk.component.p211g.p212a.InterfaceC2504c
    /* renamed from: a */
    public void mo13376a() {
        removeCallbacksAndMessages(null);
        if (this.f8743a != null) {
            this.f8743a.clear();
            this.f8743a = null;
        }
    }

    /* renamed from: a */
    public void m13377a(HandlerC2540x.a aVar) {
        this.f8743a = new WeakReference<>(aVar);
    }

    /* renamed from: b */
    public void m13378b() {
        HandlerThread handlerThread = this.f8665b;
        if (handlerThread != null) {
            handlerThread.quit();
        }
    }
}
