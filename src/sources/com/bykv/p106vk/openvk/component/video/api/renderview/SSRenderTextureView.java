package com.bykv.p106vk.openvk.component.video.api.renderview;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.util.AttributeSet;
import android.view.SurfaceHolder;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import com.bykv.p106vk.openvk.component.video.api.p126f.C1935c;
import com.bykv.p106vk.openvk.component.video.api.renderview.InterfaceC1937b;

/* loaded from: classes.dex */
public class SSRenderTextureView extends TextureView implements TextureView.SurfaceTextureListener, InterfaceC1937b {

    /* renamed from: a */
    private InterfaceC1936a f6203a;

    /* renamed from: b */
    private InterfaceC1937b.a f6204b;

    @Override // com.bykv.p106vk.openvk.component.video.api.renderview.InterfaceC1937b
    public SurfaceHolder getHolder() {
        return null;
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.renderview.InterfaceC1937b
    public View getView() {
        return this;
    }

    public SSRenderTextureView(Context context) {
        this(context, null);
    }

    public SSRenderTextureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.renderview.InterfaceC1937b
    /* renamed from: a */
    public void mo10704a(InterfaceC1936a interfaceC1936a) {
        this.f6203a = interfaceC1936a;
        setSurfaceTextureListener(this);
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.renderview.InterfaceC1937b
    /* renamed from: a */
    public void mo10703a(int i2, int i3) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = i3;
        layoutParams.width = i2;
        setLayoutParams(layoutParams);
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        try {
            super.onDetachedFromWindow();
        } catch (Throwable th) {
            th.printStackTrace();
            if (C1935c.m10701c()) {
                C1935c.m10696b("CSJ_VIDEO_TextureView", "rethrow exception for debug & local_test, (TextureView)", th);
            }
        }
    }

    @Override // android.view.TextureView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.TextureView, android.view.View
    protected void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i2, int i3) {
        C1935c.m10695b("CSJ_VIDEO_TextureView", "onSurfaceTextureAvailable: ");
        InterfaceC1936a interfaceC1936a = this.f6203a;
        if (interfaceC1936a != null) {
            interfaceC1936a.mo10705a(surfaceTexture, i2, i3);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i2, int i3) {
        C1935c.m10695b("CSJ_VIDEO_TextureView", "onSurfaceTextureSizeChanged: ");
        InterfaceC1936a interfaceC1936a = this.f6203a;
        if (interfaceC1936a != null) {
            interfaceC1936a.mo10710b(surfaceTexture, i2, i3);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        C1935c.m10695b("CSJ_VIDEO_TextureView", "onSurfaceTextureDestroyed: ");
        InterfaceC1936a interfaceC1936a = this.f6203a;
        if (interfaceC1936a != null) {
            return interfaceC1936a.mo10708a(surfaceTexture);
        }
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        InterfaceC1936a interfaceC1936a = this.f6203a;
        if (interfaceC1936a != null) {
            interfaceC1936a.mo10709b(surfaceTexture);
        }
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i2) {
        super.onWindowVisibilityChanged(i2);
        InterfaceC1937b.a aVar = this.f6204b;
        if (aVar != null) {
            aVar.m10712a(i2);
        }
    }

    public void setWindowVisibilityChangedListener(InterfaceC1937b.a aVar) {
        this.f6204b = aVar;
    }
}
