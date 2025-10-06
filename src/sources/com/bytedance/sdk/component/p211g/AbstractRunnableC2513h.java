package com.bytedance.sdk.component.p211g;

/* compiled from: TTRunnable.java */
/* renamed from: com.bytedance.sdk.component.g.h */
/* loaded from: classes2.dex */
public abstract class AbstractRunnableC2513h implements Comparable<AbstractRunnableC2513h>, Runnable {

    /* renamed from: a */
    private int f8699a;

    /* renamed from: b */
    private String f8700b;

    public AbstractRunnableC2513h(String str, int i2) {
        this.f8699a = 0;
        this.f8699a = i2 == 0 ? 5 : i2;
        this.f8700b = str;
    }

    public AbstractRunnableC2513h(String str) {
        this.f8699a = 5;
        this.f8700b = str;
    }

    public void setPriority(int i2) {
        this.f8699a = i2;
    }

    public int getPriority() {
        return this.f8699a;
    }

    @Override // java.lang.Comparable
    public int compareTo(AbstractRunnableC2513h abstractRunnableC2513h) {
        if (getPriority() < abstractRunnableC2513h.getPriority()) {
            return 1;
        }
        return getPriority() >= abstractRunnableC2513h.getPriority() ? -1 : 0;
    }

    public String getName() {
        return this.f8700b;
    }
}
