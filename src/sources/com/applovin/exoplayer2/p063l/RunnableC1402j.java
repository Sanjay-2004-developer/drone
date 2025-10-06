package com.applovin.exoplayer2.p063l;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Handler;

/* renamed from: com.applovin.exoplayer2.l.j */
/* loaded from: classes.dex */
public final class RunnableC1402j implements SurfaceTexture.OnFrameAvailableListener, Runnable {
    private static final int[] abU = {12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12327, 12344, 12339, 4, 12344};
    private final int[] abV;
    private final b abW;
    private EGLDisplay abX;
    private EGLContext abY;
    private EGLSurface abZ;
    private SurfaceTexture aca;

    /* renamed from: jS */
    private final Handler f5089jS;

    /* renamed from: com.applovin.exoplayer2.l.j$b */
    public interface b {
        /* renamed from: oU */
        void m5965oU();
    }

    /* renamed from: com.applovin.exoplayer2.l.j$a */
    public static final class a extends RuntimeException {
        private a(String str) {
            super(str);
        }
    }

    public RunnableC1402j(Handler handler) {
        this(handler, null);
    }

    public RunnableC1402j(Handler handler, b bVar) {
        this.f5089jS = handler;
        this.abW = bVar;
        this.abV = new int[1];
    }

    /* renamed from: fm */
    public void m5963fm(int i2) {
        EGLDisplay m5962oT = m5962oT();
        this.abX = m5962oT;
        EGLConfig m5957a = m5957a(m5962oT);
        EGLContext m5958a = m5958a(this.abX, m5957a, i2);
        this.abY = m5958a;
        this.abZ = m5959a(this.abX, m5957a, m5958a, i2);
        m5960g(this.abV);
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.abV[0]);
        this.aca = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void release() {
        this.f5089jS.removeCallbacks(this);
        try {
            SurfaceTexture surfaceTexture = this.aca;
            if (surfaceTexture != null) {
                surfaceTexture.release();
                GLES20.glDeleteTextures(1, this.abV, 0);
            }
        } finally {
            EGLDisplay eGLDisplay = this.abX;
            if (eGLDisplay != null && !eGLDisplay.equals(EGL14.EGL_NO_DISPLAY)) {
                EGL14.eglMakeCurrent(this.abX, EGL14.EGL_NO_SURFACE, EGL14.EGL_NO_SURFACE, EGL14.EGL_NO_CONTEXT);
            }
            EGLSurface eGLSurface = this.abZ;
            if (eGLSurface != null && !eGLSurface.equals(EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface(this.abX, this.abZ);
            }
            EGLContext eGLContext = this.abY;
            if (eGLContext != null) {
                EGL14.eglDestroyContext(this.abX, eGLContext);
            }
            if (C1392ai.acV >= 19) {
                EGL14.eglReleaseThread();
            }
            EGLDisplay eGLDisplay2 = this.abX;
            if (eGLDisplay2 != null && !eGLDisplay2.equals(EGL14.EGL_NO_DISPLAY)) {
                EGL14.eglTerminate(this.abX);
            }
            this.abX = null;
            this.abY = null;
            this.abZ = null;
            this.aca = null;
        }
    }

    /* renamed from: oR */
    public SurfaceTexture m5964oR() {
        return (SurfaceTexture) C1383a.checkNotNull(this.aca);
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.f5089jS.post(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        m5961oS();
        SurfaceTexture surfaceTexture = this.aca;
        if (surfaceTexture != null) {
            try {
                surfaceTexture.updateTexImage();
            } catch (RuntimeException unused) {
            }
        }
    }

    /* renamed from: oS */
    private void m5961oS() {
        b bVar = this.abW;
        if (bVar != null) {
            bVar.m5965oU();
        }
    }

    /* renamed from: oT */
    private static EGLDisplay m5962oT() {
        EGLDisplay eglGetDisplay = EGL14.eglGetDisplay(0);
        if (eglGetDisplay == null) {
            throw new a("eglGetDisplay failed");
        }
        int[] iArr = new int[2];
        if (EGL14.eglInitialize(eglGetDisplay, iArr, 0, iArr, 1)) {
            return eglGetDisplay;
        }
        throw new a("eglInitialize failed");
    }

    /* renamed from: a */
    private static EGLConfig m5957a(EGLDisplay eGLDisplay) {
        EGLConfig eGLConfig;
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr = new int[1];
        boolean eglChooseConfig = EGL14.eglChooseConfig(eGLDisplay, abU, 0, eGLConfigArr, 0, 1, iArr, 0);
        if (!eglChooseConfig || iArr[0] <= 0 || (eGLConfig = eGLConfigArr[0]) == null) {
            throw new a(C1392ai.m5859a("eglChooseConfig failed: success=%b, numConfigs[0]=%d, configs[0]=%s", Boolean.valueOf(eglChooseConfig), Integer.valueOf(iArr[0]), eGLConfigArr[0]));
        }
        return eGLConfig;
    }

    /* renamed from: a */
    private static EGLContext m5958a(EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i2) {
        EGLContext eglCreateContext = EGL14.eglCreateContext(eGLDisplay, eGLConfig, EGL14.EGL_NO_CONTEXT, i2 == 0 ? new int[]{12440, 2, 12344} : new int[]{12440, 2, 12992, 1, 12344}, 0);
        if (eglCreateContext != null) {
            return eglCreateContext;
        }
        throw new a("eglCreateContext failed");
    }

    /* renamed from: a */
    private static EGLSurface m5959a(EGLDisplay eGLDisplay, EGLConfig eGLConfig, EGLContext eGLContext, int i2) {
        EGLSurface eglCreatePbufferSurface;
        if (i2 == 1) {
            eglCreatePbufferSurface = EGL14.EGL_NO_SURFACE;
        } else {
            eglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, eGLConfig, i2 == 2 ? new int[]{12375, 1, 12374, 1, 12992, 1, 12344} : new int[]{12375, 1, 12374, 1, 12344}, 0);
            if (eglCreatePbufferSurface == null) {
                throw new a("eglCreatePbufferSurface failed");
            }
        }
        if (EGL14.eglMakeCurrent(eGLDisplay, eglCreatePbufferSurface, eglCreatePbufferSurface, eGLContext)) {
            return eglCreatePbufferSurface;
        }
        throw new a("eglMakeCurrent failed");
    }

    /* renamed from: g */
    private static void m5960g(int[] iArr) {
        GLES20.glGenTextures(1, iArr, 0);
        C1406n.m5985oX();
    }
}
