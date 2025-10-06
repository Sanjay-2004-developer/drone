package com.bykv.p106vk.openvk.component.video.p107a.p119d;

import com.bykv.p106vk.openvk.component.video.api.p126f.C1935c;
import com.bykv.p106vk.openvk.component.video.p107a.p119d.InterfaceC1915c;

/* compiled from: AbstractMediaPlayer.java */
/* renamed from: com.bykv.vk.openvk.component.video.a.d.a */
/* loaded from: classes.dex */
public abstract class AbstractC1913a implements InterfaceC1915c {

    /* renamed from: a */
    protected boolean f6061a = false;

    /* renamed from: b */
    private InterfaceC1915c.e f6062b;

    /* renamed from: c */
    private InterfaceC1915c.b f6063c;

    /* renamed from: d */
    private InterfaceC1915c.a f6064d;

    /* renamed from: e */
    private InterfaceC1915c.f f6065e;

    /* renamed from: f */
    private InterfaceC1915c.g f6066f;

    /* renamed from: g */
    private InterfaceC1915c.c f6067g;

    /* renamed from: h */
    private InterfaceC1915c.d f6068h;

    @Override // com.bykv.p106vk.openvk.component.video.p107a.p119d.InterfaceC1915c
    /* renamed from: a */
    public final void mo10382a(InterfaceC1915c.e eVar) {
        this.f6062b = eVar;
    }

    @Override // com.bykv.p106vk.openvk.component.video.p107a.p119d.InterfaceC1915c
    /* renamed from: a */
    public final void mo10379a(InterfaceC1915c.b bVar) {
        this.f6063c = bVar;
    }

    @Override // com.bykv.p106vk.openvk.component.video.p107a.p119d.InterfaceC1915c
    /* renamed from: a */
    public final void mo10378a(InterfaceC1915c.a aVar) {
        this.f6064d = aVar;
    }

    @Override // com.bykv.p106vk.openvk.component.video.p107a.p119d.InterfaceC1915c
    /* renamed from: a */
    public final void mo10383a(InterfaceC1915c.f fVar) {
        this.f6065e = fVar;
    }

    @Override // com.bykv.p106vk.openvk.component.video.p107a.p119d.InterfaceC1915c
    /* renamed from: a */
    public final void mo10380a(InterfaceC1915c.c cVar) {
        this.f6067g = cVar;
    }

    @Override // com.bykv.p106vk.openvk.component.video.p107a.p119d.InterfaceC1915c
    /* renamed from: a */
    public final void mo10381a(InterfaceC1915c.d dVar) {
        this.f6068h = dVar;
    }

    @Override // com.bykv.p106vk.openvk.component.video.p107a.p119d.InterfaceC1915c
    /* renamed from: a */
    public final void mo10384a(InterfaceC1915c.g gVar) {
        this.f6066f = gVar;
    }

    /* renamed from: a */
    public void m10375a() {
        this.f6062b = null;
        this.f6064d = null;
        this.f6063c = null;
        this.f6065e = null;
        this.f6066f = null;
        this.f6067g = null;
        this.f6068h = null;
    }

    /* renamed from: b */
    protected final void m10387b() {
        try {
            InterfaceC1915c.e eVar = this.f6062b;
            if (eVar != null) {
                eVar.mo10419b(this);
            }
        } catch (Throwable th) {
            C1935c.m10700c("AbstractMediaPlayer", "AbstractMediaPlayer.notifyOnPrepared error: ", th);
        }
    }

    /* renamed from: c */
    protected final void m10389c() {
        try {
            InterfaceC1915c.b bVar = this.f6063c;
            if (bVar != null) {
                bVar.mo10416a(this);
            }
        } catch (Throwable th) {
            C1935c.m10700c("AbstractMediaPlayer", "AbstractMediaPlayer.notifyOnCompletion error: ", th);
        }
    }

    /* renamed from: a */
    protected final void m10376a(int i2) {
        try {
            InterfaceC1915c.a aVar = this.f6064d;
            if (aVar != null) {
                aVar.mo10415a(this, i2);
            }
        } catch (Throwable th) {
            C1935c.m10700c("AbstractMediaPlayer", "AbstractMediaPlayer.notifyOnBufferingUpdate error: ", th);
        }
    }

    /* renamed from: d */
    protected final void m10390d() {
        try {
            InterfaceC1915c.f fVar = this.f6065e;
            if (fVar != null) {
                fVar.mo10420c(this);
            }
        } catch (Throwable th) {
            C1935c.m10700c("AbstractMediaPlayer", "AbstractMediaPlayer.notifyOnSeekComplete error: ", th);
        }
    }

    /* renamed from: a */
    protected final void m10377a(int i2, int i3, int i4, int i5) {
        try {
            InterfaceC1915c.g gVar = this.f6066f;
            if (gVar != null) {
                gVar.mo10421a(this, i2, i3, i4, i5);
            }
        } catch (Throwable th) {
            C1935c.m10700c("AbstractMediaPlayer", "AbstractMediaPlayer.notifyOnVideoSizeChanged error: ", th);
        }
    }

    /* renamed from: a */
    protected final boolean m10386a(int i2, int i3) {
        try {
            InterfaceC1915c.c cVar = this.f6067g;
            if (cVar != null) {
                return cVar.mo10417a(this, i2, i3);
            }
            return false;
        } catch (Throwable th) {
            C1935c.m10700c("AbstractMediaPlayer", "AbstractMediaPlayer.notifyOnError error: ", th);
            return false;
        }
    }

    /* renamed from: b */
    protected final boolean m10388b(int i2, int i3) {
        try {
            InterfaceC1915c.d dVar = this.f6068h;
            if (dVar != null) {
                return dVar.mo10418b(this, i2, i3);
            }
            return false;
        } catch (Throwable th) {
            C1935c.m10700c("AbstractMediaPlayer", "AbstractMediaPlayer.notifyOnInfo error: ", th);
            return false;
        }
    }

    @Override // com.bykv.p106vk.openvk.component.video.p107a.p119d.InterfaceC1915c
    /* renamed from: a */
    public void mo10385a(boolean z) {
        this.f6061a = z;
    }
}
