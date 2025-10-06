package com.pgl.ssdk;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/* renamed from: com.pgl.ssdk.x */
/* loaded from: classes4.dex */
public class C8607x {

    /* renamed from: a */
    private BlockingQueue f24697a = new LinkedBlockingQueue();

    private C8607x(int i2) {
    }

    /* renamed from: a */
    public static C8607x m29095a(int i2) {
        return new C8607x(i2);
    }

    /* renamed from: a */
    public InterfaceC8606w m29096a() {
        return (InterfaceC8606w) this.f24697a.poll();
    }
}
