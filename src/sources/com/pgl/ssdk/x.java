package com.pgl.ssdk;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/* loaded from: classes4.dex */
public class x {

    /* renamed from: a, reason: collision with root package name */
    private BlockingQueue f17127a = new LinkedBlockingQueue();

    private x(int i2) {
    }

    public static x a(int i2) {
        return new x(i2);
    }

    public w a() {
        return (w) this.f17127a.poll();
    }
}
