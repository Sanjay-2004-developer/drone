package com.bykv.vk.openvk.component.video.api.renderview;

import android.view.SurfaceHolder;
import android.view.View;

/* compiled from: IRenderView.java */
/* loaded from: classes.dex */
public interface b {

    /* compiled from: IRenderView.java */
    public interface a {
        void a(int i2);
    }

    void a(int i2, int i3);

    void a(com.bykv.vk.openvk.component.video.api.renderview.a aVar);

    SurfaceHolder getHolder();

    View getView();

    void setVisibility(int i2);
}
