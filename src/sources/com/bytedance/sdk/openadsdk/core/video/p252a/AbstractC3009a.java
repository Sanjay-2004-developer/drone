package com.bytedance.sdk.openadsdk.core.video.p252a;

import android.app.Activity;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.os.Looper;
import android.os.Message;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import com.bykv.p106vk.openvk.component.video.api.InterfaceC1919a;
import com.bykv.p106vk.openvk.component.video.api.p123c.C1925a;
import com.bykv.p106vk.openvk.component.video.api.p123c.C1927c;
import com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1929b;
import com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c;
import com.bykv.p106vk.openvk.component.video.api.renderview.SSRenderTextureView;
import com.bykv.p106vk.openvk.component.video.p107a.p118c.C1912a;
import com.bykv.p106vk.openvk.component.video.p107a.p120e.C1917a;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.component.utils.C2535s;
import com.bytedance.sdk.component.utils.HandlerC2540x;
import com.bytedance.sdk.openadsdk.core.C2922h;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.p246g.C2917f;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.C3031e;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.InterfaceC3027a;
import com.bytedance.sdk.openadsdk.core.video.p254c.C3017d;
import com.bytedance.sdk.openadsdk.core.widget.C3045e;
import com.bytedance.sdk.openadsdk.p221b.C2729g;
import com.bytedance.sdk.openadsdk.p221b.p222a.C2690d;
import com.bytedance.sdk.openadsdk.p221b.p225d.p226a.C2711a;
import com.bytedance.sdk.openadsdk.p221b.p225d.p227b.C2726o;
import com.bytedance.sdk.openadsdk.p278n.C3146a;
import com.bytedance.sdk.openadsdk.utils.C3185t;
import com.bytedance.sdk.openadsdk.utils.C3187v;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: BaseController.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.video.a.a */
/* loaded from: classes2.dex */
public abstract class AbstractC3009a implements InterfaceC1930c, HandlerC2540x.a, InterfaceC3027a {

    /* renamed from: A */
    protected C2917f f11966A;

    /* renamed from: B */
    protected long f11967B;

    /* renamed from: D */
    private long f11969D;

    /* renamed from: c */
    protected SurfaceHolder f11975c;

    /* renamed from: d */
    protected SurfaceTexture f11976d;

    /* renamed from: e */
    protected C3017d f11977e;

    /* renamed from: f */
    protected C3031e f11978f;

    /* renamed from: g */
    protected final AbstractC2944q f11979g;

    /* renamed from: j */
    protected final Context f11982j;

    /* renamed from: o */
    protected boolean f11987o;

    /* renamed from: t */
    protected boolean f11992t;

    /* renamed from: v */
    protected C3010b f11994v;

    /* renamed from: w */
    protected boolean f11995w;

    /* renamed from: x */
    protected final ViewGroup f11996x;

    /* renamed from: y */
    protected WeakReference<InterfaceC1930c.b> f11997y;

    /* renamed from: z */
    protected InterfaceC1930c.a f11998z;

    /* renamed from: a */
    protected String f11973a = "TTAD.VideoController";

    /* renamed from: b */
    protected final HandlerC2540x f11974b = new HandlerC2540x(Looper.getMainLooper(), this);

    /* renamed from: h */
    protected long f11980h = 0;

    /* renamed from: i */
    protected long f11981i = 0;

    /* renamed from: k */
    protected final List<Runnable> f11983k = new ArrayList();

    /* renamed from: l */
    protected boolean f11984l = false;

    /* renamed from: m */
    protected boolean f11985m = false;

    /* renamed from: n */
    protected boolean f11986n = true;

    /* renamed from: p */
    protected boolean f11988p = false;

    /* renamed from: q */
    protected boolean f11989q = false;

    /* renamed from: r */
    protected boolean f11990r = false;

    /* renamed from: s */
    protected AtomicBoolean f11991s = new AtomicBoolean(false);

    /* renamed from: u */
    protected boolean f11993u = true;

    /* renamed from: C */
    protected Runnable f11968C = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.a.a.1
        @Override // java.lang.Runnable
        public void run() {
            C2528l.m13479b(AbstractC3009a.this.f11973a, "resumeVideo: run ", Boolean.valueOf(AbstractC3009a.this.f11984l));
            AbstractC3009a.this.m17026u();
        }
    };

    /* renamed from: E */
    private long f11970E = 0;

    /* renamed from: F */
    private boolean f11971F = true;

    /* renamed from: G */
    private int f11972G = 1;

    @Override // com.bytedance.sdk.component.utils.HandlerC2540x.a
    /* renamed from: a */
    public void mo10470a(Message message) {
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1928a
    /* renamed from: a */
    public void mo10618a(InterfaceC1929b interfaceC1929b, SurfaceHolder surfaceHolder, int i2, int i3, int i4) {
    }

    /* renamed from: a */
    public void mo17013a(InterfaceC1929b interfaceC1929b, View view, boolean z) {
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c
    /* renamed from: a */
    public void mo10639a(InterfaceC1930c.d dVar) {
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c
    /* renamed from: a */
    public final void mo10640a(Map<String, Object> map) {
    }

    /* renamed from: c */
    public final void m17021c(int i2) {
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1928a
    /* renamed from: f */
    public void mo10628f(InterfaceC1929b interfaceC1929b, View view) {
    }

    public AbstractC3009a(Context context, AbstractC2944q abstractC2944q, ViewGroup viewGroup) {
        this.f11979g = abstractC2944q;
        this.f11982j = context;
        this.f11996x = viewGroup;
        this.f11973a += hashCode();
    }

    /* renamed from: s */
    protected void m17024s() {
        if (this.f11977e == null) {
            return;
        }
        if (m17005r()) {
            SurfaceTexture surfaceTexture = this.f11976d;
            if (surfaceTexture == null || surfaceTexture == this.f11977e.m10496s()) {
                return;
            }
            this.f11977e.m10469a(this.f11976d);
            return;
        }
        SurfaceHolder surfaceHolder = this.f11975c;
        if (surfaceHolder == null || surfaceHolder == this.f11977e.m10495r()) {
            return;
        }
        this.f11977e.m10471a(this.f11975c);
    }

    /* renamed from: r */
    private boolean m17005r() {
        C3031e c3031e = this.f11978f;
        if (c3031e != null) {
            return c3031e.m17399m() instanceof SSRenderTextureView;
        }
        return false;
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c
    /* renamed from: q */
    public boolean mo10666q() {
        AbstractC2944q abstractC2944q = this.f11979g;
        if (abstractC2944q != null && abstractC2944q.mo16285aK() == 1 && Build.VERSION.SDK_INT < 23) {
            return true;
        }
        if ((C3185t.m18462e() && Build.VERSION.SDK_INT >= 29) || C3187v.m18488a(this.f11979g) || C2922h.m15909v() || "Pixel 4".equals(Build.MODEL)) {
            return true;
        }
        return C2922h.m15900b().m15939o();
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c
    /* renamed from: e */
    public long mo10653e() {
        return this.f11980h;
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c
    /* renamed from: a */
    public void mo10636a(long j2) {
        this.f11980h = j2;
        this.f11981i = Math.max(this.f11981i, j2);
    }

    /* renamed from: a */
    protected void m17016a(Runnable runnable) {
        if (this.f11978f.m17408v() && this.f11984l) {
            runnable.run();
        } else {
            m17020b(runnable);
        }
    }

    /* renamed from: b */
    protected void m17020b(Runnable runnable) {
        this.f11983k.add(runnable);
    }

    /* renamed from: t */
    protected void m17025t() {
        C2528l.m13482c(this.f11973a, "execPendingActions: before ");
        if (this.f11983k.isEmpty()) {
            return;
        }
        C2528l.m13482c(this.f11973a, "execPendingActions:  exec");
        Iterator it = new ArrayList(this.f11983k).iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.f11983k.clear();
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1928a
    /* renamed from: a */
    public void mo10617a(InterfaceC1929b interfaceC1929b, SurfaceHolder surfaceHolder) {
        this.f11984l = true;
        this.f11975c = surfaceHolder;
        C3017d c3017d = this.f11977e;
        if (c3017d == null) {
            return;
        }
        c3017d.m10471a(surfaceHolder);
        C2528l.m13482c(this.f11973a, "surfaceCreated: ");
        m17025t();
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1928a
    /* renamed from: b */
    public void mo10623b(InterfaceC1929b interfaceC1929b, SurfaceHolder surfaceHolder) {
        this.f11984l = false;
        this.f11975c = null;
        C3017d c3017d = this.f11977e;
        if (c3017d != null) {
            c3017d.m10474a(false);
        }
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1928a
    /* renamed from: a */
    public void mo10616a(InterfaceC1929b interfaceC1929b, SurfaceTexture surfaceTexture) {
        this.f11984l = true;
        this.f11976d = surfaceTexture;
        C3017d c3017d = this.f11977e;
        if (c3017d != null) {
            c3017d.m10469a(surfaceTexture);
            this.f11977e.m10474a(this.f11984l);
        }
        C2528l.m13482c(this.f11973a, "surfaceTextureCreated: ");
        m17025t();
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1928a
    /* renamed from: b */
    public void mo10622b(InterfaceC1929b interfaceC1929b, SurfaceTexture surfaceTexture) {
        this.f11984l = false;
        C2528l.m13482c(this.f11973a, "surfaceTextureDestroyed: ");
        C3017d c3017d = this.f11977e;
        if (c3017d != null) {
            c3017d.m10474a(false);
        }
        this.f11976d = null;
        m17025t();
    }

    /* renamed from: u */
    protected void m17026u() {
        this.f11974b.postAtFrontOfQueue(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.a.a.2
            @Override // java.lang.Runnable
            public void run() {
                if (AbstractC3009a.this.f11977e != null) {
                    C2528l.m13479b(AbstractC3009a.this.f11973a, "resumeVideo: execResumePlay", Boolean.valueOf(AbstractC3009a.this.f11984l));
                    AbstractC3009a.this.f11977e.m10487j();
                }
            }
        });
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c
    /* renamed from: l */
    public InterfaceC1919a mo10661l() {
        return this.f11977e;
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public final C3031e mo10662m() {
        return this.f11978f;
    }

    /* renamed from: w */
    public boolean m17028w() {
        return this.f11986n;
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c
    /* renamed from: a */
    public void mo10641a(boolean z) {
        this.f11986n = z;
        C3031e c3031e = this.f11978f;
        if (c3031e != null) {
            c3031e.m17397d(z);
        }
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c
    /* renamed from: b */
    public void mo10645b(long j2) {
        this.f11970E = j2;
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c
    /* renamed from: k */
    public boolean mo10660k() {
        return this.f11988p;
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c
    /* renamed from: c */
    public void mo10649c(long j2) {
        this.f11967B = j2;
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c
    /* renamed from: f */
    public final long mo10655f() {
        C3017d c3017d = this.f11977e;
        if (c3017d == null) {
            return 0L;
        }
        return c3017d.m10491n();
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c
    /* renamed from: g */
    public final int mo10656g() {
        C3017d c3017d = this.f11977e;
        if (c3017d == null) {
            return 0;
        }
        return c3017d.m10492o();
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c
    /* renamed from: n */
    public boolean mo10663n() {
        return this.f11987o;
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c
    /* renamed from: b */
    public final void mo10647b(final boolean z) {
        this.f11987o = z;
        C3017d c3017d = this.f11977e;
        if (c3017d != null) {
            c3017d.m10478b(z);
        }
        if (this.f11966A != null) {
            if (C1912a.m10373b()) {
                this.f11966A.m15864a(z);
            } else {
                this.f11974b.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.a.a.3
                    @Override // java.lang.Runnable
                    public void run() {
                        AbstractC3009a.this.f11966A.m15864a(z);
                    }
                });
            }
        }
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c
    /* renamed from: h */
    public final long mo10657h() {
        C3017d c3017d = this.f11977e;
        if (c3017d == null) {
            return 0L;
        }
        return c3017d.mo10493p();
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c
    /* renamed from: o */
    public boolean mo10664o() {
        return this.f11985m;
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c
    /* renamed from: c */
    public final void mo10650c(boolean z) {
        this.f11985m = z;
    }

    /* renamed from: f */
    protected void m17023f(boolean z) {
        this.f11990r = z;
    }

    /* renamed from: x */
    public boolean mo17029x() {
        return this.f11971F;
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c
    /* renamed from: d */
    public final void mo10652d(boolean z) {
        this.f11971F = z;
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c
    /* renamed from: b */
    public void mo10646b(C1927c c1927c) {
        C3010b c3010b = (C3010b) c1927c;
        this.f11994v = c3010b;
        this.f11987o = c3010b.m10600h();
        c1927c.m10591d(String.valueOf(this.f11979g.mo16300aZ()));
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c
    /* renamed from: p */
    public final boolean mo10665p() {
        return this.f11995w;
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c
    /* renamed from: j */
    public final int mo10659j() {
        return C1917a.m10499a(this.f11981i, this.f11967B);
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c
    /* renamed from: e */
    public void mo10654e(boolean z) {
        this.f11993u = z;
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1928a
    /* renamed from: b */
    public final void mo10624b(InterfaceC1929b interfaceC1929b, View view) {
        m17018b(interfaceC1929b, view, false, false);
    }

    /* renamed from: b */
    public final void m17018b(InterfaceC1929b interfaceC1929b, View view, boolean z, boolean z2) {
        m17023f(!this.f11990r);
        Context context = this.f11982j;
        if (context == null) {
            return;
        }
        if (!(context instanceof Activity)) {
            C2528l.m13477b(this.f11973a, "context is not activity, not support this function.");
            return;
        }
        if (this.f11990r) {
            m17011a(z ? 8 : 0);
            C3031e c3031e = this.f11978f;
            if (c3031e != null) {
                c3031e.mo17362a(this.f11996x);
                this.f11978f.mo17370c(false);
            }
        } else {
            m17011a(1);
            C3031e c3031e2 = this.f11978f;
            if (c3031e2 != null) {
                c3031e2.mo17367b(this.f11996x);
                this.f11978f.mo17370c(false);
            }
        }
        WeakReference<InterfaceC1930c.b> weakReference = this.f11997y;
        InterfaceC1930c.b bVar = weakReference != null ? weakReference.get() : null;
        if (bVar != null) {
            bVar.mo10671a(this.f11990r);
        }
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c
    /* renamed from: a */
    public final void mo10638a(InterfaceC1930c.b bVar) {
        this.f11997y = new WeakReference<>(bVar);
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1928a
    /* renamed from: e */
    public final void mo10627e(InterfaceC1929b interfaceC1929b, View view) {
        mo17013a(interfaceC1929b, view, false);
    }

    /* renamed from: y */
    public final boolean m17030y() {
        C3017d c3017d = this.f11977e;
        return c3017d == null || c3017d.mo10479b();
    }

    /* renamed from: z */
    public final boolean m17031z() {
        C3017d c3017d = this.f11977e;
        return c3017d != null && c3017d.mo10483f();
    }

    /* renamed from: a */
    public final void m17011a(int i2) {
        Context context = this.f11982j;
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

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1928a
    /* renamed from: c */
    public final void mo10625c(InterfaceC1929b interfaceC1929b, View view) {
        C3031e c3031e = this.f11978f;
        if (c3031e != null) {
            c3031e.mo17376i();
        }
        mo10642a(true, 3);
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1928a
    /* renamed from: a */
    public final void mo10620a(InterfaceC1929b interfaceC1929b, View view, boolean z, boolean z2) {
        if (this.f11986n) {
            mo10635a();
        }
        if (z && !this.f11986n && !m17030y()) {
            this.f11978f.m17392b(!m17031z(), false);
            this.f11978f.mo17366a(z2, true, false);
        }
        C3017d c3017d = this.f11977e;
        if (c3017d != null && c3017d.mo10483f()) {
            this.f11978f.mo17373f();
            this.f11978f.mo17372e();
        } else {
            this.f11978f.mo17373f();
        }
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1928a
    /* renamed from: d */
    public final void mo10626d(InterfaceC1929b interfaceC1929b, View view) {
        if (this.f11990r) {
            m17023f(false);
            C3031e c3031e = this.f11978f;
            if (c3031e != null) {
                c3031e.mo17367b(this.f11996x);
            }
            m17011a(1);
            return;
        }
        mo10642a(true, 3);
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1928a
    /* renamed from: a */
    public final void mo10615a(InterfaceC1929b interfaceC1929b, int i2, boolean z) {
        if (this.f11982j == null) {
            return;
        }
        long m13537l = (long) (((i2 * this.f11967B) * 1.0f) / C2535s.m13537l(r5, "tt_video_progress_max"));
        if (this.f11967B > 0) {
            this.f11969D = (int) m13537l;
        } else {
            this.f11969D = 0L;
        }
        C3031e c3031e = this.f11978f;
        if (c3031e != null) {
            c3031e.mo17358a(this.f11969D);
        }
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1928a
    /* renamed from: a */
    public final void mo10614a(InterfaceC1929b interfaceC1929b, int i2) {
        if (this.f11977e == null) {
            return;
        }
        m17003a(this.f11969D, m17004d(i2));
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1928a
    /* renamed from: b */
    public final void mo10621b(InterfaceC1929b interfaceC1929b, int i2) {
        C3031e c3031e = this.f11978f;
        if (c3031e != null) {
            c3031e.mo17373f();
        }
    }

    /* renamed from: a */
    private void m17003a(long j2, boolean z) {
        if (this.f11977e == null) {
            return;
        }
        if (z) {
            m17002F();
        }
        this.f11977e.m10468a(j2);
    }

    /* renamed from: d */
    private boolean m17004d(int i2) {
        return this.f11978f.mo17369b(i2);
    }

    /* renamed from: F */
    private void m17002F() {
        C3031e c3031e = this.f11978f;
        if (c3031e != null) {
            c3031e.m17396d(0);
            this.f11978f.mo17365a(false, false);
            this.f11978f.mo17370c(false);
            this.f11978f.mo17372e();
            this.f11978f.mo17374g();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final void m17014a(C2729g c2729g) {
        if (this.f11991s.compareAndSet(false, true)) {
            C2726o.a aVar = new C2726o.a();
            aVar.m14355a(mo17029x());
            aVar.m14361c(mo10657h());
            C2711a.m14284a(C2985o.m16723a(), this.f11978f, aVar, c2729g);
        }
    }

    /* renamed from: A */
    protected final void m17006A() {
        C2726o.a aVar = new C2726o.a();
        aVar.m14353a(mo10653e());
        aVar.m14361c(mo10657h() / m17009D());
        aVar.m14358b(mo10655f());
        C2711a.m14295b(mo10662m(), aVar);
    }

    /* renamed from: B */
    protected final void m17007B() {
        C2726o.a aVar = new C2726o.a();
        aVar.m14353a(mo10653e());
        aVar.m14361c(mo10657h() / m17009D());
        aVar.m14358b(mo10655f());
        C2711a.m14285a(this.f11978f, aVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public final void m17019b(C2729g c2729g) {
        C2726o.a aVar = new C2726o.a();
        aVar.m14353a(mo10653e());
        aVar.m14361c(mo10657h() / m17009D());
        aVar.m14358b(mo10655f());
        aVar.m14363d(mo10656g());
        C2711a.m14296b(this.f11978f, aVar, c2729g);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final void m17012a(C1925a c1925a) {
        C2726o.a aVar = new C2726o.a();
        aVar.m14358b(mo10655f());
        aVar.m14361c(mo10657h() / m17009D());
        aVar.m14353a(mo10653e());
        aVar.m14354a(c1925a);
        C2711a.m14299c(mo10662m(), aVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: C */
    public final void m17008C() {
        C2711a.m14292a(this.f11979g, this.f11978f, this.f11994v);
    }

    /* renamed from: D */
    public int m17009D() {
        return this.f11972G;
    }

    /* renamed from: b */
    public void m17017b(int i2) {
        this.f11972G = i2;
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c
    /* renamed from: a */
    public final void mo10637a(InterfaceC1930c.a aVar) {
        this.f11998z = aVar;
    }

    /* compiled from: BaseController.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.video.a.a$4, reason: invalid class name */
    static /* synthetic */ class AnonymousClass4 {

        /* renamed from: a */
        static final /* synthetic */ int[] f12003a;

        static {
            int[] iArr = new int[C3045e.a.values().length];
            f12003a = iArr;
            try {
                iArr[C3045e.a.PAUSE_VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12003a[C3045e.a.RELEASE_VIDEO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12003a[C3045e.a.START_VIDEO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.InterfaceC3027a
    /* renamed from: a */
    public final void mo17015a(C3045e.a aVar, String str) {
        int i2 = AnonymousClass4.f12003a[aVar.ordinal()];
        if (i2 == 1) {
            mo10635a();
            return;
        }
        if (i2 == 2) {
            mo10648c();
        } else {
            if (i2 != 3) {
                return;
            }
            mo10644b();
            this.f11988p = false;
            this.f11989q = true;
        }
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c
    /* renamed from: i */
    public final long mo10658i() {
        return mo10653e() + mo10655f();
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c
    /* renamed from: a */
    public final void mo10635a() {
        C3017d c3017d = this.f11977e;
        if (c3017d != null) {
            c3017d.m10488k();
        }
        if (this.f11992t || !this.f11991s.get()) {
            return;
        }
        m17007B();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: E */
    public final void m17010E() {
        C2690d.m14171a(C3146a.m18150a(this.f11979g.mo16246U(), true, this.f11979g));
    }

    /* renamed from: d */
    public final void m17022d(long j2) {
        this.f11980h = j2;
        this.f11981i = Math.max(this.f11981i, j2);
        C3031e c3031e = this.f11978f;
        if (c3031e != null) {
            c3031e.mo10629a();
        }
        C3017d c3017d = this.f11977e;
        if (c3017d != null) {
            c3017d.m10475a(true, this.f11980h, this.f11987o);
        }
    }
}
