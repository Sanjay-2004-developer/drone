package com.ironsource.sdk.controller;

import java.util.ArrayList;

/* renamed from: com.ironsource.sdk.controller.d */
/* loaded from: classes3.dex */
public class C7214d {

    /* renamed from: a */
    private a f17831a = a.NOT_READY;

    /* renamed from: b */
    private ArrayList f17832b = new ArrayList();

    /* renamed from: c */
    private String f17833c;

    /* renamed from: com.ironsource.sdk.controller.d$a */
    enum a {
        NOT_READY,
        READY
    }

    public C7214d(String str) {
        this.f17833c = str;
    }

    /* renamed from: a */
    public synchronized void m23118a() {
        Object[] array = this.f17832b.toArray();
        for (int i2 = 0; i2 < array.length; i2++) {
            ((Runnable) array[i2]).run();
            array[i2] = null;
        }
        this.f17832b.clear();
    }

    /* renamed from: a */
    public synchronized void m23119a(Runnable runnable) {
        if (this.f17831a != a.READY) {
            this.f17832b.add(runnable);
        } else {
            runnable.run();
        }
    }

    /* renamed from: b */
    public synchronized void m23120b() {
        this.f17831a = a.NOT_READY;
    }

    /* renamed from: c */
    public synchronized void m23121c() {
        this.f17831a = a.READY;
    }
}
