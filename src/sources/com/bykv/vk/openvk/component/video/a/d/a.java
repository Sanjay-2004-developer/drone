package com.bykv.vk.openvk.component.video.a.d;

import com.bykv.vk.openvk.component.video.a.d.c;

/* compiled from: AbstractMediaPlayer.java */
/* loaded from: classes.dex */
public abstract class a implements c {

    /* renamed from: a, reason: collision with root package name */
    protected boolean f1618a = false;

    /* renamed from: b, reason: collision with root package name */
    private c.e f1619b;

    /* renamed from: c, reason: collision with root package name */
    private c.b f1620c;

    /* renamed from: d, reason: collision with root package name */
    private c.a f1621d;

    /* renamed from: e, reason: collision with root package name */
    private c.f f1622e;

    /* renamed from: f, reason: collision with root package name */
    private c.g f1623f;

    /* renamed from: g, reason: collision with root package name */
    private c.InterfaceC0096c f1624g;

    /* renamed from: h, reason: collision with root package name */
    private c.d f1625h;

    @Override // com.bykv.vk.openvk.component.video.a.d.c
    public final void a(c.e eVar) {
        this.f1619b = eVar;
    }

    @Override // com.bykv.vk.openvk.component.video.a.d.c
    public final void a(c.b bVar) {
        this.f1620c = bVar;
    }

    @Override // com.bykv.vk.openvk.component.video.a.d.c
    public final void a(c.a aVar) {
        this.f1621d = aVar;
    }

    @Override // com.bykv.vk.openvk.component.video.a.d.c
    public final void a(c.f fVar) {
        this.f1622e = fVar;
    }

    @Override // com.bykv.vk.openvk.component.video.a.d.c
    public final void a(c.InterfaceC0096c interfaceC0096c) {
        this.f1624g = interfaceC0096c;
    }

    @Override // com.bykv.vk.openvk.component.video.a.d.c
    public final void a(c.d dVar) {
        this.f1625h = dVar;
    }

    @Override // com.bykv.vk.openvk.component.video.a.d.c
    public final void a(c.g gVar) {
        this.f1623f = gVar;
    }

    public void a() {
        this.f1619b = null;
        this.f1621d = null;
        this.f1620c = null;
        this.f1622e = null;
        this.f1623f = null;
        this.f1624g = null;
        this.f1625h = null;
    }

    protected final void b() {
        try {
            c.e eVar = this.f1619b;
            if (eVar != null) {
                eVar.b(this);
            }
        } catch (Throwable th) {
            com.bykv.vk.openvk.component.video.api.f.c.c("AbstractMediaPlayer", "AbstractMediaPlayer.notifyOnPrepared error: ", th);
        }
    }

    protected final void c() {
        try {
            c.b bVar = this.f1620c;
            if (bVar != null) {
                bVar.a(this);
            }
        } catch (Throwable th) {
            com.bykv.vk.openvk.component.video.api.f.c.c("AbstractMediaPlayer", "AbstractMediaPlayer.notifyOnCompletion error: ", th);
        }
    }

    protected final void a(int i2) {
        try {
            c.a aVar = this.f1621d;
            if (aVar != null) {
                aVar.a(this, i2);
            }
        } catch (Throwable th) {
            com.bykv.vk.openvk.component.video.api.f.c.c("AbstractMediaPlayer", "AbstractMediaPlayer.notifyOnBufferingUpdate error: ", th);
        }
    }

    protected final void d() {
        try {
            c.f fVar = this.f1622e;
            if (fVar != null) {
                fVar.c(this);
            }
        } catch (Throwable th) {
            com.bykv.vk.openvk.component.video.api.f.c.c("AbstractMediaPlayer", "AbstractMediaPlayer.notifyOnSeekComplete error: ", th);
        }
    }

    protected final void a(int i2, int i3, int i4, int i5) {
        try {
            c.g gVar = this.f1623f;
            if (gVar != null) {
                gVar.a(this, i2, i3, i4, i5);
            }
        } catch (Throwable th) {
            com.bykv.vk.openvk.component.video.api.f.c.c("AbstractMediaPlayer", "AbstractMediaPlayer.notifyOnVideoSizeChanged error: ", th);
        }
    }

    protected final boolean a(int i2, int i3) {
        try {
            c.InterfaceC0096c interfaceC0096c = this.f1624g;
            if (interfaceC0096c != null) {
                return interfaceC0096c.a(this, i2, i3);
            }
            return false;
        } catch (Throwable th) {
            com.bykv.vk.openvk.component.video.api.f.c.c("AbstractMediaPlayer", "AbstractMediaPlayer.notifyOnError error: ", th);
            return false;
        }
    }

    protected final boolean b(int i2, int i3) {
        try {
            c.d dVar = this.f1625h;
            if (dVar != null) {
                return dVar.b(this, i2, i3);
            }
            return false;
        } catch (Throwable th) {
            com.bykv.vk.openvk.component.video.api.f.c.c("AbstractMediaPlayer", "AbstractMediaPlayer.notifyOnInfo error: ", th);
            return false;
        }
    }

    @Override // com.bykv.vk.openvk.component.video.a.d.c
    public void a(boolean z) {
        this.f1618a = z;
    }
}
