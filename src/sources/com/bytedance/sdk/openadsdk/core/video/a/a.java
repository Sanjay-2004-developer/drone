package com.bytedance.sdk.openadsdk.core.video.a;

import android.app.Activity;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.os.Looper;
import android.os.Message;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import com.bykv.vk.openvk.component.video.api.d.c;
import com.bykv.vk.openvk.component.video.api.renderview.SSRenderTextureView;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.component.utils.s;
import com.bytedance.sdk.component.utils.x;
import com.bytedance.sdk.openadsdk.b.d.b.o;
import com.bytedance.sdk.openadsdk.b.g;
import com.bytedance.sdk.openadsdk.core.g.f;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.video.c.d;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.e;
import com.bytedance.sdk.openadsdk.core.widget.e;
import com.bytedance.sdk.openadsdk.utils.t;
import com.bytedance.sdk.openadsdk.utils.v;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: BaseController.java */
/* loaded from: classes2.dex */
public abstract class a implements c, x.a, com.bytedance.sdk.openadsdk.core.video.nativevideo.a {
    protected f A;
    protected long B;
    private long D;

    /* renamed from: c, reason: collision with root package name */
    protected SurfaceHolder f6836c;

    /* renamed from: d, reason: collision with root package name */
    protected SurfaceTexture f6837d;

    /* renamed from: e, reason: collision with root package name */
    protected d f6838e;

    /* renamed from: f, reason: collision with root package name */
    protected e f6839f;

    /* renamed from: g, reason: collision with root package name */
    protected final q f6840g;

    /* renamed from: j, reason: collision with root package name */
    protected final Context f6843j;

    /* renamed from: o, reason: collision with root package name */
    protected boolean f6848o;
    protected boolean t;
    protected b v;
    protected boolean w;
    protected final ViewGroup x;
    protected WeakReference<c.b> y;
    protected c.a z;

    /* renamed from: a, reason: collision with root package name */
    protected String f6834a = "TTAD.VideoController";

    /* renamed from: b, reason: collision with root package name */
    protected final x f6835b = new x(Looper.getMainLooper(), this);

    /* renamed from: h, reason: collision with root package name */
    protected long f6841h = 0;

    /* renamed from: i, reason: collision with root package name */
    protected long f6842i = 0;

    /* renamed from: k, reason: collision with root package name */
    protected final List<Runnable> f6844k = new ArrayList();

    /* renamed from: l, reason: collision with root package name */
    protected boolean f6845l = false;

    /* renamed from: m, reason: collision with root package name */
    protected boolean f6846m = false;

    /* renamed from: n, reason: collision with root package name */
    protected boolean f6847n = true;

    /* renamed from: p, reason: collision with root package name */
    protected boolean f6849p = false;

    /* renamed from: q, reason: collision with root package name */
    protected boolean f6850q = false;

    /* renamed from: r, reason: collision with root package name */
    protected boolean f6851r = false;

    /* renamed from: s, reason: collision with root package name */
    protected AtomicBoolean f6852s = new AtomicBoolean(false);
    protected boolean u = true;
    protected Runnable C = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.a.a.1
        @Override // java.lang.Runnable
        public void run() {
            l.b(a.this.f6834a, "resumeVideo: run ", Boolean.valueOf(a.this.f6845l));
            a.this.u();
        }
    };
    private long E = 0;
    private boolean F = true;
    private int G = 1;

    @Override // com.bytedance.sdk.component.utils.x.a
    public void a(Message message) {
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.a
    public void a(com.bykv.vk.openvk.component.video.api.d.b bVar, SurfaceHolder surfaceHolder, int i2, int i3, int i4) {
    }

    public void a(com.bykv.vk.openvk.component.video.api.d.b bVar, View view, boolean z) {
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c
    public void a(c.d dVar) {
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c
    public final void a(Map<String, Object> map) {
    }

    public final void c(int i2) {
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.a
    public void f(com.bykv.vk.openvk.component.video.api.d.b bVar, View view) {
    }

    public a(Context context, q qVar, ViewGroup viewGroup) {
        this.f6840g = qVar;
        this.f6843j = context;
        this.x = viewGroup;
        this.f6834a += hashCode();
    }

    protected void s() {
        if (this.f6838e == null) {
            return;
        }
        if (r()) {
            SurfaceTexture surfaceTexture = this.f6837d;
            if (surfaceTexture == null || surfaceTexture == this.f6838e.s()) {
                return;
            }
            this.f6838e.a(this.f6837d);
            return;
        }
        SurfaceHolder surfaceHolder = this.f6836c;
        if (surfaceHolder == null || surfaceHolder == this.f6838e.r()) {
            return;
        }
        this.f6838e.a(this.f6836c);
    }

    private boolean r() {
        e eVar = this.f6839f;
        if (eVar != null) {
            return eVar.m() instanceof SSRenderTextureView;
        }
        return false;
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c
    public boolean q() {
        q qVar = this.f6840g;
        if (qVar != null && qVar.aK() == 1 && Build.VERSION.SDK_INT < 23) {
            return true;
        }
        if ((t.e() && Build.VERSION.SDK_INT >= 29) || v.a(this.f6840g) || h.v() || "Pixel 4".equals(Build.MODEL)) {
            return true;
        }
        return h.b().o();
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c
    public long e() {
        return this.f6841h;
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c
    public void a(long j2) {
        this.f6841h = j2;
        this.f6842i = Math.max(this.f6842i, j2);
    }

    protected void a(Runnable runnable) {
        if (this.f6839f.v() && this.f6845l) {
            runnable.run();
        } else {
            b(runnable);
        }
    }

    protected void b(Runnable runnable) {
        this.f6844k.add(runnable);
    }

    protected void t() {
        l.c(this.f6834a, "execPendingActions: before ");
        if (this.f6844k.isEmpty()) {
            return;
        }
        l.c(this.f6834a, "execPendingActions:  exec");
        Iterator it = new ArrayList(this.f6844k).iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.f6844k.clear();
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.a
    public void a(com.bykv.vk.openvk.component.video.api.d.b bVar, SurfaceHolder surfaceHolder) {
        this.f6845l = true;
        this.f6836c = surfaceHolder;
        d dVar = this.f6838e;
        if (dVar == null) {
            return;
        }
        dVar.a(surfaceHolder);
        l.c(this.f6834a, "surfaceCreated: ");
        t();
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.a
    public void b(com.bykv.vk.openvk.component.video.api.d.b bVar, SurfaceHolder surfaceHolder) {
        this.f6845l = false;
        this.f6836c = null;
        d dVar = this.f6838e;
        if (dVar != null) {
            dVar.a(false);
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.a
    public void a(com.bykv.vk.openvk.component.video.api.d.b bVar, SurfaceTexture surfaceTexture) {
        this.f6845l = true;
        this.f6837d = surfaceTexture;
        d dVar = this.f6838e;
        if (dVar != null) {
            dVar.a(surfaceTexture);
            this.f6838e.a(this.f6845l);
        }
        l.c(this.f6834a, "surfaceTextureCreated: ");
        t();
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.a
    public void b(com.bykv.vk.openvk.component.video.api.d.b bVar, SurfaceTexture surfaceTexture) {
        this.f6845l = false;
        l.c(this.f6834a, "surfaceTextureDestroyed: ");
        d dVar = this.f6838e;
        if (dVar != null) {
            dVar.a(false);
        }
        this.f6837d = null;
        t();
    }

    protected void u() {
        this.f6835b.postAtFrontOfQueue(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.a.a.2
            @Override // java.lang.Runnable
            public void run() {
                if (a.this.f6838e != null) {
                    l.b(a.this.f6834a, "resumeVideo: execResumePlay", Boolean.valueOf(a.this.f6845l));
                    a.this.f6838e.j();
                }
            }
        });
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c
    public com.bykv.vk.openvk.component.video.api.a l() {
        return this.f6838e;
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public final e m() {
        return this.f6839f;
    }

    public boolean w() {
        return this.f6847n;
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c
    public void a(boolean z) {
        this.f6847n = z;
        e eVar = this.f6839f;
        if (eVar != null) {
            eVar.d(z);
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c
    public void b(long j2) {
        this.E = j2;
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c
    public boolean k() {
        return this.f6849p;
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c
    public void c(long j2) {
        this.B = j2;
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c
    public final long f() {
        d dVar = this.f6838e;
        if (dVar == null) {
            return 0L;
        }
        return dVar.n();
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c
    public final int g() {
        d dVar = this.f6838e;
        if (dVar == null) {
            return 0;
        }
        return dVar.o();
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c
    public boolean n() {
        return this.f6848o;
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c
    public final void b(final boolean z) {
        this.f6848o = z;
        d dVar = this.f6838e;
        if (dVar != null) {
            dVar.b(z);
        }
        if (this.A != null) {
            if (com.bykv.vk.openvk.component.video.a.c.a.b()) {
                this.A.a(z);
            } else {
                this.f6835b.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.a.a.3
                    @Override // java.lang.Runnable
                    public void run() {
                        a.this.A.a(z);
                    }
                });
            }
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c
    public final long h() {
        d dVar = this.f6838e;
        if (dVar == null) {
            return 0L;
        }
        return dVar.p();
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c
    public boolean o() {
        return this.f6846m;
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c
    public final void c(boolean z) {
        this.f6846m = z;
    }

    protected void f(boolean z) {
        this.f6851r = z;
    }

    public boolean x() {
        return this.F;
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c
    public final void d(boolean z) {
        this.F = z;
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c
    public void b(com.bykv.vk.openvk.component.video.api.c.c cVar) {
        b bVar = (b) cVar;
        this.v = bVar;
        this.f6848o = bVar.h();
        cVar.d(String.valueOf(this.f6840g.aZ()));
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c
    public final boolean p() {
        return this.w;
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c
    public final int j() {
        return com.bykv.vk.openvk.component.video.a.e.a.a(this.f6842i, this.B);
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c
    public void e(boolean z) {
        this.u = z;
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.a
    public final void b(com.bykv.vk.openvk.component.video.api.d.b bVar, View view) {
        b(bVar, view, false, false);
    }

    public final void b(com.bykv.vk.openvk.component.video.api.d.b bVar, View view, boolean z, boolean z2) {
        f(!this.f6851r);
        Context context = this.f6843j;
        if (context == null) {
            return;
        }
        if (!(context instanceof Activity)) {
            l.b(this.f6834a, "context is not activity, not support this function.");
            return;
        }
        if (this.f6851r) {
            a(z ? 8 : 0);
            e eVar = this.f6839f;
            if (eVar != null) {
                eVar.a(this.x);
                this.f6839f.c(false);
            }
        } else {
            a(1);
            e eVar2 = this.f6839f;
            if (eVar2 != null) {
                eVar2.b(this.x);
                this.f6839f.c(false);
            }
        }
        WeakReference<c.b> weakReference = this.y;
        c.b bVar2 = weakReference != null ? weakReference.get() : null;
        if (bVar2 != null) {
            bVar2.a(this.f6851r);
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c
    public final void a(c.b bVar) {
        this.y = new WeakReference<>(bVar);
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.a
    public final void e(com.bykv.vk.openvk.component.video.api.d.b bVar, View view) {
        a(bVar, view, false);
    }

    public final boolean y() {
        d dVar = this.f6838e;
        return dVar == null || dVar.b();
    }

    public final boolean z() {
        d dVar = this.f6838e;
        return dVar != null && dVar.f();
    }

    public final void a(int i2) {
        Context context = this.f6843j;
        if (context == null) {
            return;
        }
        boolean z = i2 == 0 || i2 == 8;
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            try {
                activity.setRequestedOrientation(i2);
            } catch (Throwable unused) {
            }
            if (!z) {
                activity.getWindow().setFlags(1024, 1024);
            } else {
                activity.getWindow().clearFlags(1024);
            }
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.a
    public final void c(com.bykv.vk.openvk.component.video.api.d.b bVar, View view) {
        e eVar = this.f6839f;
        if (eVar != null) {
            eVar.i();
        }
        a(true, 3);
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.a
    public final void a(com.bykv.vk.openvk.component.video.api.d.b bVar, View view, boolean z, boolean z2) {
        if (this.f6847n) {
            a();
        }
        if (z && !this.f6847n && !y()) {
            this.f6839f.b(!z(), false);
            this.f6839f.a(z2, true, false);
        }
        d dVar = this.f6838e;
        if (dVar != null && dVar.f()) {
            this.f6839f.f();
            this.f6839f.e();
        } else {
            this.f6839f.f();
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.a
    public final void d(com.bykv.vk.openvk.component.video.api.d.b bVar, View view) {
        if (this.f6851r) {
            f(false);
            e eVar = this.f6839f;
            if (eVar != null) {
                eVar.b(this.x);
            }
            a(1);
            return;
        }
        a(true, 3);
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.a
    public final void a(com.bykv.vk.openvk.component.video.api.d.b bVar, int i2, boolean z) {
        if (this.f6843j == null) {
            return;
        }
        long l2 = (long) (((i2 * this.B) * 1.0f) / s.l(r5, "tt_video_progress_max"));
        if (this.B > 0) {
            this.D = (int) l2;
        } else {
            this.D = 0L;
        }
        e eVar = this.f6839f;
        if (eVar != null) {
            eVar.a(this.D);
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.a
    public final void a(com.bykv.vk.openvk.component.video.api.d.b bVar, int i2) {
        if (this.f6838e == null) {
            return;
        }
        a(this.D, d(i2));
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.a
    public final void b(com.bykv.vk.openvk.component.video.api.d.b bVar, int i2) {
        e eVar = this.f6839f;
        if (eVar != null) {
            eVar.f();
        }
    }

    private void a(long j2, boolean z) {
        if (this.f6838e == null) {
            return;
        }
        if (z) {
            F();
        }
        this.f6838e.a(j2);
    }

    private boolean d(int i2) {
        return this.f6839f.b(i2);
    }

    private void F() {
        e eVar = this.f6839f;
        if (eVar != null) {
            eVar.d(0);
            this.f6839f.a(false, false);
            this.f6839f.c(false);
            this.f6839f.e();
            this.f6839f.g();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void a(g gVar) {
        if (this.f6852s.compareAndSet(false, true)) {
            o.a aVar = new o.a();
            aVar.a(x());
            aVar.c(h());
            com.bytedance.sdk.openadsdk.b.d.a.a.a(com.bytedance.sdk.openadsdk.core.o.a(), this.f6839f, aVar, gVar);
        }
    }

    protected final void A() {
        o.a aVar = new o.a();
        aVar.a(e());
        aVar.c(h() / D());
        aVar.b(f());
        com.bytedance.sdk.openadsdk.b.d.a.a.b(m(), aVar);
    }

    protected final void B() {
        o.a aVar = new o.a();
        aVar.a(e());
        aVar.c(h() / D());
        aVar.b(f());
        com.bytedance.sdk.openadsdk.b.d.a.a.a(this.f6839f, aVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void b(g gVar) {
        o.a aVar = new o.a();
        aVar.a(e());
        aVar.c(h() / D());
        aVar.b(f());
        aVar.d(g());
        com.bytedance.sdk.openadsdk.b.d.a.a.b(this.f6839f, aVar, gVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void a(com.bykv.vk.openvk.component.video.api.c.a aVar) {
        o.a aVar2 = new o.a();
        aVar2.b(f());
        aVar2.c(h() / D());
        aVar2.a(e());
        aVar2.a(aVar);
        com.bytedance.sdk.openadsdk.b.d.a.a.c(m(), aVar2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void C() {
        com.bytedance.sdk.openadsdk.b.d.a.a.a(this.f6840g, this.f6839f, this.v);
    }

    public int D() {
        return this.G;
    }

    public void b(int i2) {
        this.G = i2;
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c
    public final void a(c.a aVar) {
        this.z = aVar;
    }

    /* compiled from: BaseController.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.video.a.a$4, reason: invalid class name */
    static /* synthetic */ class AnonymousClass4 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f6857a;

        static {
            int[] iArr = new int[e.a.values().length];
            f6857a = iArr;
            try {
                iArr[e.a.PAUSE_VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6857a[e.a.RELEASE_VIDEO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6857a[e.a.START_VIDEO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public final void a(e.a aVar, String str) {
        int i2 = AnonymousClass4.f6857a[aVar.ordinal()];
        if (i2 == 1) {
            a();
            return;
        }
        if (i2 == 2) {
            c();
        } else {
            if (i2 != 3) {
                return;
            }
            b();
            this.f6849p = false;
            this.f6850q = true;
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c
    public final long i() {
        return e() + f();
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c
    public final void a() {
        d dVar = this.f6838e;
        if (dVar != null) {
            dVar.k();
        }
        if (this.t || !this.f6852s.get()) {
            return;
        }
        B();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void E() {
        com.bytedance.sdk.openadsdk.b.a.d.a(com.bytedance.sdk.openadsdk.n.a.a(this.f6840g.U(), true, this.f6840g));
    }

    public final void d(long j2) {
        this.f6841h = j2;
        this.f6842i = Math.max(this.f6842i, j2);
        com.bytedance.sdk.openadsdk.core.video.nativevideo.e eVar = this.f6839f;
        if (eVar != null) {
            eVar.a();
        }
        d dVar = this.f6838e;
        if (dVar != null) {
            dVar.a(true, this.f6841h, this.f6848o);
        }
    }
}
