package com.bytedance.sdk.component.g.a;

import android.os.HandlerThread;
import com.bytedance.sdk.component.utils.x;
import java.lang.ref.WeakReference;

/* compiled from: HandlerWapper.java */
/* loaded from: classes2.dex */
public class b extends x implements c {

    /* renamed from: b, reason: collision with root package name */
    private final HandlerThread f3967b;

    b(HandlerThread handlerThread, x.a aVar) {
        super(handlerThread.getLooper(), aVar);
        this.f3967b = handlerThread;
    }

    @Override // com.bytedance.sdk.component.g.a.c
    public void a() {
        removeCallbacksAndMessages(null);
        if (this.f4045a != null) {
            this.f4045a.clear();
            this.f4045a = null;
        }
    }

    public void a(x.a aVar) {
        this.f4045a = new WeakReference<>(aVar);
    }

    public void b() {
        HandlerThread handlerThread = this.f3967b;
        if (handlerThread != null) {
            handlerThread.quit();
        }
    }
}
