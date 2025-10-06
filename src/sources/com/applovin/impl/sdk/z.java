package com.applovin.impl.sdk;

import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import java.util.LinkedList;
import java.util.Queue;

/* loaded from: classes.dex */
class z {
    private final Queue<AppLovinAdImpl> aFu = new LinkedList();
    private final Object aFv = new Object();

    z() {
    }

    int Fq() {
        int size;
        synchronized (this.aFv) {
            size = this.aFu.size();
        }
        return size;
    }

    boolean isEmpty() {
        boolean z;
        synchronized (this.aFv) {
            z = Fq() == 0;
        }
        return z;
    }

    void c(AppLovinAdImpl appLovinAdImpl) {
        synchronized (this.aFv) {
            if (Fq() <= 25) {
                this.aFu.offer(appLovinAdImpl);
            } else {
                x.H("AppLovinSdk", "Maximum queue capacity reached - discarding ad...");
            }
        }
    }

    AppLovinAdImpl Fr() {
        AppLovinAdImpl poll;
        synchronized (this.aFv) {
            poll = !isEmpty() ? this.aFu.poll() : null;
        }
        return poll;
    }

    AppLovinAdImpl Fs() {
        AppLovinAdImpl peek;
        synchronized (this.aFv) {
            peek = this.aFu.peek();
        }
        return peek;
    }

    void d(AppLovinAdImpl appLovinAdImpl) {
        synchronized (this.aFv) {
            this.aFu.remove(appLovinAdImpl);
        }
    }
}
