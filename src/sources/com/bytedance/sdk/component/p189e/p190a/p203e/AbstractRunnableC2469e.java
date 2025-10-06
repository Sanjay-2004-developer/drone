package com.bytedance.sdk.component.p189e.p190a.p203e;

import java.util.UUID;

/* compiled from: TTRunnable.java */
/* renamed from: com.bytedance.sdk.component.e.a.e.e */
/* loaded from: classes2.dex */
public abstract class AbstractRunnableC2469e implements Comparable<AbstractRunnableC2469e>, Runnable {

    /* renamed from: a */
    private int f8497a = 5;

    /* renamed from: b */
    private String f8498b = UUID.randomUUID().toString() + "-" + String.valueOf(System.nanoTime());

    /* renamed from: c */
    private String f8499c;

    public AbstractRunnableC2469e(String str) {
        this.f8499c = str;
    }

    /* renamed from: a */
    public void m13115a(int i2) {
        this.f8497a = i2;
    }

    /* renamed from: a */
    public int m13113a() {
        return this.f8497a;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(AbstractRunnableC2469e abstractRunnableC2469e) {
        if (m13113a() < abstractRunnableC2469e.m13113a()) {
            return 1;
        }
        return m13113a() >= abstractRunnableC2469e.m13113a() ? -1 : 0;
    }
}
