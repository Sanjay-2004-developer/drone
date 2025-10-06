package com.applovin.impl.sdk;

import com.applovin.impl.sdk.p101ad.AppLovinAdImpl;
import java.util.LinkedList;
import java.util.Queue;

/* renamed from: com.applovin.impl.sdk.z */
/* loaded from: classes.dex */
class C1822z {
    private final Queue<AppLovinAdImpl> aFu = new LinkedList();
    private final Object aFv = new Object();

    C1822z() {
    }

    /* renamed from: Fq */
    int m10047Fq() {
        int size;
        synchronized (this.aFv) {
            size = this.aFu.size();
        }
        return size;
    }

    boolean isEmpty() {
        boolean z;
        synchronized (this.aFv) {
            z = m10047Fq() == 0;
        }
        return z;
    }

    /* renamed from: c */
    void m10050c(AppLovinAdImpl appLovinAdImpl) {
        synchronized (this.aFv) {
            if (m10047Fq() <= 25) {
                this.aFu.offer(appLovinAdImpl);
            } else {
                C1820x.m10024H("AppLovinSdk", "Maximum queue capacity reached - discarding ad...");
            }
        }
    }

    /* renamed from: Fr */
    AppLovinAdImpl m10048Fr() {
        AppLovinAdImpl poll;
        synchronized (this.aFv) {
            poll = !isEmpty() ? this.aFu.poll() : null;
        }
        return poll;
    }

    /* renamed from: Fs */
    AppLovinAdImpl m10049Fs() {
        AppLovinAdImpl peek;
        synchronized (this.aFv) {
            peek = this.aFu.peek();
        }
        return peek;
    }

    /* renamed from: d */
    void m10051d(AppLovinAdImpl appLovinAdImpl) {
        synchronized (this.aFv) {
            this.aFu.remove(appLovinAdImpl);
        }
    }
}
