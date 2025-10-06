package com.applovin.exoplayer2.p064m.p065a;

import android.graphics.SurfaceTexture;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.opengl.GLSurfaceView;
import android.os.Handler;
import android.view.Surface;
import com.applovin.exoplayer2.p064m.InterfaceC1440l;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: com.applovin.exoplayer2.m.a.i */
/* loaded from: classes.dex */
public final class C1429i extends GLSurfaceView {

    /* renamed from: Hm */
    private Surface f5127Hm;
    private final Handler acG;
    private final CopyOnWriteArrayList<a> afS;
    private final SensorManager afT;
    private final Sensor afU;
    private final C1424d afV;
    private final C1428h afW;
    private SurfaceTexture afX;
    private boolean afY;
    private boolean afZ;
    private boolean aga;

    /* renamed from: com.applovin.exoplayer2.m.a.i$a */
    public interface a {
        /* renamed from: a */
        void mo2860a(Surface surface);
    }

    /* renamed from: a */
    public void m6160a(a aVar) {
        this.afS.add(aVar);
    }

    /* renamed from: b */
    public void m6161b(a aVar) {
        this.afS.remove(aVar);
    }

    public Surface getVideoSurface() {
        return this.f5127Hm;
    }

    public InterfaceC1440l getVideoFrameMetadataListener() {
        return this.afW;
    }

    public InterfaceC1421a getCameraMotionListener() {
        return this.afW;
    }

    public void setDefaultStereoMode(int i2) {
        this.afW.setDefaultStereoMode(i2);
    }

    public void setUseSensorRotation(boolean z) {
        this.afY = z;
        m6158qL();
    }

    @Override // android.opengl.GLSurfaceView
    public void onResume() {
        super.onResume();
        this.afZ = true;
        m6158qL();
    }

    @Override // android.opengl.GLSurfaceView
    public void onPause() {
        this.afZ = false;
        m6158qL();
        super.onPause();
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.acG.post(new Runnable() { // from class: com.applovin.exoplayer2.m.a.i$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                C1429i.this.m6159qM();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: qM */
    public /* synthetic */ void m6159qM() {
        Surface surface = this.f5127Hm;
        if (surface != null) {
            Iterator<a> it = this.afS.iterator();
            while (it.hasNext()) {
                it.next().mo2860a(surface);
            }
        }
        m6157a(this.afX, surface);
        this.afX = null;
        this.f5127Hm = null;
    }

    /* renamed from: qL */
    private void m6158qL() {
        boolean z = this.afY && this.afZ;
        Sensor sensor = this.afU;
        if (sensor == null || z == this.aga) {
            return;
        }
        if (z) {
            this.afT.registerListener(this.afV, sensor, 0);
        } else {
            this.afT.unregisterListener(this.afV);
        }
        this.aga = z;
    }

    /* renamed from: a */
    private static void m6157a(SurfaceTexture surfaceTexture, Surface surface) {
        if (surfaceTexture != null) {
            surfaceTexture.release();
        }
        if (surface != null) {
            surface.release();
        }
    }
}
