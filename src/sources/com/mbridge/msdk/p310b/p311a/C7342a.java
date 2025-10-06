package com.mbridge.msdk.p310b.p311a;

import com.mbridge.msdk.out.PreloadListener;
import java.lang.ref.WeakReference;

/* compiled from: PreloadListenerEx.java */
/* renamed from: com.mbridge.msdk.b.a.a */
/* loaded from: classes3.dex */
public final class C7342a implements PreloadListener {

    /* renamed from: a */
    WeakReference<PreloadListener> f18902a;

    /* renamed from: b */
    private boolean f18903b = false;

    /* renamed from: c */
    private int f18904c = 0;

    /* renamed from: a */
    public final boolean m24194a() {
        return this.f18903b;
    }

    /* renamed from: a */
    public final void m24193a(boolean z) {
        this.f18903b = z;
    }

    public C7342a(PreloadListener preloadListener) {
        if (preloadListener != null) {
            this.f18902a = new WeakReference<>(preloadListener);
        }
    }

    @Override // com.mbridge.msdk.out.PreloadListener
    public final void onPreloadSucceed() {
        WeakReference<PreloadListener> weakReference = this.f18902a;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f18902a.get().onPreloadSucceed();
    }

    @Override // com.mbridge.msdk.out.PreloadListener
    public final void onPreloadFaild(String str) {
        WeakReference<PreloadListener> weakReference = this.f18902a;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f18902a.get().onPreloadFaild(str);
    }
}
