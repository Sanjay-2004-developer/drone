package com.bytedance.sdk.component.g;

/* compiled from: TTRunnable.java */
/* loaded from: classes2.dex */
public abstract class h implements Comparable<h>, Runnable {

    /* renamed from: a, reason: collision with root package name */
    private int f4001a;

    /* renamed from: b, reason: collision with root package name */
    private String f4002b;

    public h(String str, int i2) {
        this.f4001a = 0;
        this.f4001a = i2 == 0 ? 5 : i2;
        this.f4002b = str;
    }

    public h(String str) {
        this.f4001a = 5;
        this.f4002b = str;
    }

    public void setPriority(int i2) {
        this.f4001a = i2;
    }

    public int getPriority() {
        return this.f4001a;
    }

    @Override // java.lang.Comparable
    public int compareTo(h hVar) {
        if (getPriority() < hVar.getPriority()) {
            return 1;
        }
        return getPriority() >= hVar.getPriority() ? -1 : 0;
    }

    public String getName() {
        return this.f4002b;
    }
}
