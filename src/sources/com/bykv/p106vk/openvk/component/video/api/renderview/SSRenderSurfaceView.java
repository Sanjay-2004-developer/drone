package com.bykv.p106vk.openvk.component.video.api.renderview;

import android.content.Context;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import com.bykv.p106vk.openvk.component.video.api.p126f.C1935c;
import com.bykv.p106vk.openvk.component.video.api.renderview.InterfaceC1937b;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class SSRenderSurfaceView extends SSSurfaceView implements SurfaceHolder.Callback, InterfaceC1937b {

    /* renamed from: c */
    private static final ArrayList<SurfaceHolderCallbackC1938c> f6199c = new ArrayList<>();

    /* renamed from: a */
    private WeakReference<InterfaceC1936a> f6200a;

    /* renamed from: b */
    private SurfaceHolderCallbackC1938c f6201b;

    /* renamed from: d */
    private InterfaceC1937b.a f6202d;

    @Override // com.bykv.p106vk.openvk.component.video.api.renderview.InterfaceC1937b
    public View getView() {
        return this;
    }

    public SSRenderSurfaceView(Context context) {
        super(context);
        C1935c.m10695b("CSJ_VIDEO_SurfaceView", "SSRenderSurfaceView: ");
        m10702a();
    }

    /* renamed from: a */
    private void m10702a() {
        SurfaceHolderCallbackC1938c surfaceHolderCallbackC1938c = new SurfaceHolderCallbackC1938c(this);
        this.f6201b = surfaceHolderCallbackC1938c;
        f6199c.add(surfaceHolderCallbackC1938c);
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.renderview.InterfaceC1937b
    /* renamed from: a */
    public void mo10704a(InterfaceC1936a interfaceC1936a) {
        this.f6200a = new WeakReference<>(interfaceC1936a);
        SurfaceHolder holder = getHolder();
        holder.setFormat(-3);
        Iterator<SurfaceHolderCallbackC1938c> it = f6199c.iterator();
        while (it.hasNext()) {
            SurfaceHolderCallbackC1938c next = it.next();
            if (next != null && next.m10713a() == null) {
                holder.removeCallback(next);
                it.remove();
            }
        }
        holder.addCallback(this.f6201b);
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.renderview.InterfaceC1937b
    /* renamed from: a */
    public void mo10703a(int i2, int i3) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = i3;
        layoutParams.width = i2;
        setLayoutParams(layoutParams);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        WeakReference<InterfaceC1936a> weakReference = this.f6200a;
        if (weakReference != null && weakReference.get() != null) {
            this.f6200a.get().mo10706a(surfaceHolder);
        }
        C1935c.m10695b("CSJ_VIDEO_SurfaceView", "surfaceCreated: ");
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i2, int i3, int i4) {
        C1935c.m10695b("CSJ_VIDEO_SurfaceView", "surfaceChanged: ");
        WeakReference<InterfaceC1936a> weakReference = this.f6200a;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f6200a.get().mo10707a(surfaceHolder, i2, i3, i4);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        C1935c.m10695b("CSJ_VIDEO_SurfaceView", "surfaceDestroyed: ");
        WeakReference<InterfaceC1936a> weakReference = this.f6200a;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f6200a.get().mo10711b(surfaceHolder);
    }

    @Override // android.view.SurfaceView, android.view.View
    protected void onWindowVisibilityChanged(int i2) {
        super.onWindowVisibilityChanged(i2);
        InterfaceC1937b.a aVar = this.f6202d;
        if (aVar != null) {
            aVar.m10712a(i2);
        }
    }

    public void setWindowVisibilityChangedListener(InterfaceC1937b.a aVar) {
        this.f6202d = aVar;
    }
}
