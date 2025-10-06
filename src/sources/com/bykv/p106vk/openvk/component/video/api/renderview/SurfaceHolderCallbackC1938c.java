package com.bykv.p106vk.openvk.component.video.api.renderview;

import android.view.SurfaceHolder;
import java.lang.ref.WeakReference;

/* compiled from: WeakSurfaceCallback.java */
/* renamed from: com.bykv.vk.openvk.component.video.api.renderview.c */
/* loaded from: classes.dex */
public class SurfaceHolderCallbackC1938c implements SurfaceHolder.Callback {

    /* renamed from: a */
    private final WeakReference<SurfaceHolder.Callback> f6205a;

    public SurfaceHolderCallbackC1938c(SurfaceHolder.Callback callback) {
        this.f6205a = new WeakReference<>(callback);
    }

    /* renamed from: a */
    public SurfaceHolder.Callback m10713a() {
        return this.f6205a.get();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        SurfaceHolder.Callback callback = this.f6205a.get();
        if (callback != null) {
            callback.surfaceCreated(surfaceHolder);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i2, int i3, int i4) {
        SurfaceHolder.Callback callback = this.f6205a.get();
        if (callback != null) {
            callback.surfaceChanged(surfaceHolder, i2, i3, i4);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        SurfaceHolder.Callback callback = this.f6205a.get();
        if (callback != null) {
            callback.surfaceDestroyed(surfaceHolder);
        }
    }
}
