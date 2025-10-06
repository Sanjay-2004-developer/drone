package com.ironsource.sdk.controller;

import java.util.ArrayList;

/* loaded from: classes3.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private a f11292a = a.NOT_READY;

    /* renamed from: b, reason: collision with root package name */
    private ArrayList f11293b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    private String f11294c;

    enum a {
        NOT_READY,
        READY
    }

    public d(String str) {
        this.f11294c = str;
    }

    public synchronized void a() {
        Object[] array = this.f11293b.toArray();
        for (int i2 = 0; i2 < array.length; i2++) {
            ((Runnable) array[i2]).run();
            array[i2] = null;
        }
        this.f11293b.clear();
    }

    public synchronized void a(Runnable runnable) {
        if (this.f11292a != a.READY) {
            this.f11293b.add(runnable);
        } else {
            runnable.run();
        }
    }

    public synchronized void b() {
        this.f11292a = a.NOT_READY;
    }

    public synchronized void c() {
        this.f11292a = a.READY;
    }
}
