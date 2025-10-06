package com.mbridge.msdk.b.a;

import com.mbridge.msdk.out.PreloadListener;
import java.lang.ref.WeakReference;

/* compiled from: PreloadListenerEx.java */
/* loaded from: classes3.dex */
public final class a implements PreloadListener {

    /* renamed from: a, reason: collision with root package name */
    WeakReference<PreloadListener> f12251a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f12252b = false;

    /* renamed from: c, reason: collision with root package name */
    private int f12253c = 0;

    public final boolean a() {
        return this.f12252b;
    }

    public final void a(boolean z) {
        this.f12252b = z;
    }

    public a(PreloadListener preloadListener) {
        if (preloadListener != null) {
            this.f12251a = new WeakReference<>(preloadListener);
        }
    }

    @Override // com.mbridge.msdk.out.PreloadListener
    public final void onPreloadSucceed() {
        WeakReference<PreloadListener> weakReference = this.f12251a;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f12251a.get().onPreloadSucceed();
    }

    @Override // com.mbridge.msdk.out.PreloadListener
    public final void onPreloadFaild(String str) {
        WeakReference<PreloadListener> weakReference = this.f12251a;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f12251a.get().onPreloadFaild(str);
    }
}
