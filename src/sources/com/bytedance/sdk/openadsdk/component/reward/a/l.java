package com.bytedance.sdk.openadsdk.component.reward.a;

import android.app.Activity;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import com.bykv.vk.openvk.component.video.api.d.c;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.b.d.b.o;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.model.t;
import com.bytedance.sdk.openadsdk.utils.ac;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import java.io.File;
import java.util.Map;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* compiled from: RewardFullVideoPlayerManager.java */
/* loaded from: classes2.dex */
public class l {

    /* renamed from: c, reason: collision with root package name */
    boolean f5341c;

    /* renamed from: d, reason: collision with root package name */
    final boolean f5342d;

    /* renamed from: f, reason: collision with root package name */
    com.bykv.vk.openvk.component.video.api.d.c f5344f;

    /* renamed from: g, reason: collision with root package name */
    private final Activity f5345g;

    /* renamed from: h, reason: collision with root package name */
    private final q f5346h;

    /* renamed from: i, reason: collision with root package name */
    private FrameLayout f5347i;

    /* renamed from: j, reason: collision with root package name */
    private final String f5348j;

    /* renamed from: k, reason: collision with root package name */
    private long f5349k;

    /* renamed from: l, reason: collision with root package name */
    private long f5350l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f5351m;

    /* renamed from: n, reason: collision with root package name */
    private final a f5352n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f5353o;

    /* renamed from: p, reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.b.g f5354p;

    /* renamed from: a, reason: collision with root package name */
    protected boolean f5339a = false;

    /* renamed from: b, reason: collision with root package name */
    boolean f5340b = false;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f5343e = false;

    public com.bytedance.sdk.openadsdk.b.g a() {
        return this.f5354p;
    }

    public l(a aVar) {
        this.f5352n = aVar;
        this.f5345g = aVar.V;
        this.f5346h = aVar.f5216a;
        this.f5342d = aVar.f5221f;
        this.f5348j = aVar.f5222g;
    }

    public void a(FrameLayout frameLayout, com.bytedance.sdk.openadsdk.b.g gVar) {
        if (this.f5351m) {
            return;
        }
        this.f5351m = true;
        this.f5347i = frameLayout;
        this.f5354p = gVar;
        if (q.c(this.f5346h)) {
            this.f5344f = new com.bytedance.sdk.openadsdk.core.video.c.a(this.f5345g, this.f5347i, this.f5346h, gVar);
            e(this.f5353o);
        } else {
            this.f5344f = new com.bytedance.sdk.openadsdk.component.reward.c(this.f5346h, gVar);
        }
    }

    public boolean b() {
        com.bykv.vk.openvk.component.video.api.d.c cVar = this.f5344f;
        return (cVar == null || cVar.l() == null || !this.f5344f.l().f()) ? false : true;
    }

    public com.bykv.vk.openvk.component.video.api.b.a c() {
        com.bykv.vk.openvk.component.video.api.d.c cVar = this.f5344f;
        if (cVar == null) {
            return null;
        }
        if (cVar instanceof com.bytedance.sdk.openadsdk.component.reward.c) {
            return ((com.bytedance.sdk.openadsdk.component.reward.c) cVar).r();
        }
        return cVar.m();
    }

    public boolean d() {
        com.bykv.vk.openvk.component.video.api.d.c cVar = this.f5344f;
        return (cVar == null || cVar.l() == null || !this.f5344f.l().g()) ? false : true;
    }

    public boolean e() {
        com.bykv.vk.openvk.component.video.api.d.c cVar = this.f5344f;
        return cVar != null && cVar.p();
    }

    public void a(long j2) {
        this.f5350l = j2;
    }

    public boolean f() {
        return this.f5339a;
    }

    public long g() {
        com.bykv.vk.openvk.component.video.api.d.c cVar = this.f5344f;
        if (cVar != null) {
            return cVar.e();
        }
        return this.f5349k;
    }

    public long h() {
        return this.f5350l;
    }

    public long i() {
        return this.f5349k;
    }

    public void b(long j2) {
        this.f5349k = j2;
    }

    public void a(boolean z) {
        this.f5339a = z;
    }

    public void j() {
        try {
            if (b()) {
                this.f5344f.a();
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.l.d("RewardFullVideoPlayerManager onPause throw Exception :" + th.getMessage());
        }
    }

    public void a(int i2, int i3) {
        if (this.f5344f != null) {
            o.a aVar = new o.a();
            aVar.b(k());
            aVar.c(s());
            aVar.a(g());
            aVar.a(i2);
            aVar.b(i3);
            com.bytedance.sdk.openadsdk.b.d.a.a.d(this.f5344f.m(), aVar);
        }
    }

    public long k() {
        com.bykv.vk.openvk.component.video.api.d.c cVar = this.f5344f;
        if (cVar != null) {
            return cVar.f();
        }
        return 0L;
    }

    private void E() {
        com.bykv.vk.openvk.component.video.api.d.c cVar = this.f5344f;
        if (cVar == null || cVar.l() == null) {
            return;
        }
        this.f5349k = this.f5344f.e();
        if (this.f5344f.l().c() || !this.f5344f.l().b()) {
            this.f5344f.a();
            this.f5344f.c();
            this.f5339a = true;
        }
    }

    public void l() {
        com.bykv.vk.openvk.component.video.api.d.c cVar = this.f5344f;
        if (cVar == null) {
            return;
        }
        cVar.c();
        this.f5344f = null;
    }

    public void m() {
        com.bykv.vk.openvk.component.video.api.d.c cVar = this.f5344f;
        if (cVar != null) {
            cVar.d();
        }
    }

    public void n() {
        com.bykv.vk.openvk.component.video.api.d.c cVar = this.f5344f;
        if (cVar != null) {
            cVar.b();
        }
    }

    public void o() {
        com.bykv.vk.openvk.component.video.api.d.c cVar = this.f5344f;
        if (cVar != null) {
            cVar.a();
        }
    }

    public void a(Map<String, Object> map) {
        com.bykv.vk.openvk.component.video.api.d.c cVar = this.f5344f;
        if (cVar != null) {
            cVar.a(map);
        }
    }

    public void a(c.a aVar) {
        com.bykv.vk.openvk.component.video.api.d.c cVar = this.f5344f;
        if (cVar != null) {
            cVar.a(aVar);
        }
    }

    public void b(boolean z) {
        com.bykv.vk.openvk.component.video.api.d.c cVar = this.f5344f;
        if (cVar != null) {
            cVar.b(z);
        }
    }

    public long p() {
        com.bykv.vk.openvk.component.video.api.d.c cVar = this.f5344f;
        if (cVar != null) {
            return cVar.h();
        }
        return 0L;
    }

    public int q() {
        com.bykv.vk.openvk.component.video.api.d.c cVar = this.f5344f;
        if (cVar != null) {
            return cVar.j();
        }
        return 0;
    }

    public int r() {
        com.bykv.vk.openvk.component.video.api.d.c cVar = this.f5344f;
        if (cVar != null) {
            return cVar.g();
        }
        return 0;
    }

    public long s() {
        com.bykv.vk.openvk.component.video.api.d.c cVar = this.f5344f;
        if (cVar != null) {
            return cVar.h() + this.f5344f.f();
        }
        return 0L;
    }

    public void a(String str) {
        com.bykv.vk.openvk.component.video.api.d.c cVar = this.f5344f;
        if (cVar != null) {
            com.bytedance.sdk.openadsdk.b.c.a(this.f5346h, this.f5348j, str, g(), q(), ac.a(this.f5346h, cVar.f(), this.f5344f.l()), this.f5354p);
            com.bytedance.sdk.component.utils.l.b("TTAD.RFVideoPlayerMag", "event tag:" + this.f5348j + ", TotalPlayDuration=" + s() + ",mBasevideoController.getPct()=" + q());
        }
        D();
    }

    public long t() {
        com.bykv.vk.openvk.component.video.api.d.c cVar = this.f5344f;
        if (cVar != null) {
            return cVar.h();
        }
        return 0L;
    }

    public boolean u() {
        com.bykv.vk.openvk.component.video.api.d.c cVar = this.f5344f;
        if (cVar != null) {
            if (cVar.l() != null) {
                com.bykv.vk.openvk.component.video.api.a l2 = this.f5344f.l();
                if (l2.g() || l2.h()) {
                    com.bykv.vk.openvk.component.video.api.d.c cVar2 = this.f5344f;
                    if (cVar2 instanceof com.bytedance.sdk.openadsdk.core.video.c.a) {
                        ((com.bytedance.sdk.openadsdk.core.video.c.a) cVar2).G();
                    }
                    return true;
                }
            } else if (f()) {
                a(false);
                com.bykv.vk.openvk.component.video.api.d.c cVar3 = this.f5344f;
                if (cVar3 instanceof com.bytedance.sdk.openadsdk.core.video.c.a) {
                    ((com.bytedance.sdk.openadsdk.core.video.c.a) cVar3).G();
                }
                return true;
            }
        }
        return false;
    }

    public boolean v() {
        return this.f5344f != null;
    }

    public boolean w() {
        com.bykv.vk.openvk.component.video.api.d.c cVar = this.f5344f;
        return cVar != null && cVar.l() == null;
    }

    public boolean a(long j2, boolean z, Map<String, Object> map, com.bytedance.sdk.openadsdk.component.reward.b.b bVar) {
        boolean z2 = false;
        if (!v()) {
            return false;
        }
        if (com.bytedance.sdk.openadsdk.core.model.o.c(this.f5352n.f5216a)) {
            return true;
        }
        if (!z || !w()) {
            a(bVar);
        }
        try {
            z2 = a(j2, this.f5352n.f5219d);
        } catch (Exception e2) {
            Log.e("TTAD.RFVideoPlayerMag", "playVideo: ", e2);
        }
        if (z2 && !z) {
            this.f5352n.L.a(map);
        }
        return z2;
    }

    public void a(com.bytedance.sdk.openadsdk.component.reward.b.b bVar) {
        if (this.f5352n.u.get() || !this.f5352n.f5220e || t.k(this.f5352n.f5216a)) {
            return;
        }
        if ((!q.c(this.f5352n.f5216a) && com.bytedance.sdk.openadsdk.core.o.d().l(String.valueOf(this.f5352n.f5230o)) == 1 && this.f5352n.J.d()) || com.bytedance.sdk.openadsdk.core.model.o.c(this.f5352n.f5216a) || !bVar.f()) {
            return;
        }
        this.f5352n.X.removeMessages(IjkMediaCodecInfo.RANK_SECURE);
        Message obtain = Message.obtain();
        obtain.what = IjkMediaCodecInfo.RANK_SECURE;
        this.f5352n.X.sendMessageDelayed(obtain, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
    }

    private boolean a(long j2, boolean z) {
        com.bytedance.sdk.component.utils.l.b("TTAD.RFVideoPlayerMag", "playVideo start");
        if (this.f5344f == null || this.f5346h.K() == null) {
            com.bytedance.sdk.component.utils.l.b("TTAD.RFVideoPlayerMag", "playVideo controller is Empty");
            return false;
        }
        String a2 = CacheDirFactory.getICacheDir(this.f5346h.aK()).a();
        File file = new File(a2, this.f5346h.K().n());
        if (file.exists() && file.length() > 0) {
            this.f5340b = true;
        }
        com.bytedance.sdk.openadsdk.core.video.a.b a3 = q.a(a2, this.f5346h);
        a3.b(this.f5346h.Y());
        a3.a(this.f5347i.getWidth());
        a3.b(this.f5347i.getHeight());
        a3.c(this.f5346h.ac());
        a3.a(j2);
        a3.a(z);
        if (this.f5352n.V.p() && !this.f5352n.J.h() && q.c(this.f5346h)) {
            a3.f1710d = 1;
        }
        return this.f5344f.a(a3);
    }

    public void c(boolean z) {
        this.f5341c = z;
    }

    public boolean x() {
        return this.f5341c;
    }

    public void d(final boolean z) {
        l();
        com.bytedance.sdk.openadsdk.core.l.b().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.l.1
            @Override // java.lang.Runnable
            public void run() {
                if (l.this.f5341c) {
                    return;
                }
                if (z) {
                    com.bytedance.sdk.openadsdk.component.reward.l.a(com.bytedance.sdk.openadsdk.core.o.a()).a(l.this.f5346h.D());
                } else {
                    com.bytedance.sdk.openadsdk.component.reward.e.a(com.bytedance.sdk.openadsdk.core.o.a()).a(l.this.f5346h.D());
                }
            }
        });
    }

    public void y() {
        try {
            if (b()) {
                this.f5343e = true;
                o();
            }
        } catch (Exception e2) {
            com.bytedance.sdk.component.utils.l.e("TTAD.RFVideoPlayerMag", "onPause throw Exception :" + e2.getMessage());
        }
    }

    public void a(com.bytedance.sdk.openadsdk.core.video.c.b bVar) {
        try {
            this.f5343e = false;
            if (f()) {
                E();
                b(bVar);
            } else if (d()) {
                n();
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.l.e("TTAD.RFVideoPlayerMag", "onContinue throw Exception :" + th.getMessage());
        }
    }

    public void a(boolean z, com.bytedance.sdk.openadsdk.core.video.c.b bVar, boolean z2) {
        if (!z2 || z || this.f5343e) {
            return;
        }
        if (d()) {
            n();
            Log.i("TTAD.RFVideoPlayerMag", "resumeOrRestartVideo: continue play");
        } else {
            E();
            b(bVar);
            Log.i("TTAD.RFVideoPlayerMag", "resumeOrRestartVideo: recreate video player & exec play");
        }
    }

    public boolean z() {
        com.bykv.vk.openvk.component.video.api.d.c cVar = this.f5344f;
        if (cVar == null || cVar.l() == null) {
            return false;
        }
        return this.f5344f.l().a();
    }

    protected void b(com.bytedance.sdk.openadsdk.core.video.c.b bVar) {
        if (!u() || bVar == null) {
            return;
        }
        bVar.a(i(), true);
    }

    public double A() {
        if (com.bytedance.sdk.openadsdk.core.model.o.c(this.f5346h) && this.f5346h.i() != null) {
            return this.f5346h.i().b();
        }
        com.bykv.vk.openvk.component.video.api.c.b K = this.f5346h.K();
        if (K != null) {
            return K.f() * K.w();
        }
        return 0.0d;
    }

    public void B() {
        com.bykv.vk.openvk.component.video.api.d.c cVar = this.f5344f;
        if (cVar instanceof com.bytedance.sdk.openadsdk.core.video.c.a) {
            ((com.bytedance.sdk.openadsdk.core.video.c.a) cVar).F();
        }
    }

    public View C() {
        com.bykv.vk.openvk.component.video.api.d.c cVar = this.f5344f;
        if (cVar instanceof com.bytedance.sdk.openadsdk.core.video.c.a) {
            return (View) ((com.bytedance.sdk.openadsdk.core.video.c.a) cVar).H();
        }
        return null;
    }

    public void D() {
        com.bykv.vk.openvk.component.video.api.d.c cVar = this.f5344f;
        if (cVar instanceof com.bytedance.sdk.openadsdk.core.video.c.a) {
            ((com.bytedance.sdk.openadsdk.core.video.c.a) cVar).I();
        }
    }

    public void e(boolean z) {
        this.f5353o = z;
        if (this.f5344f instanceof com.bytedance.sdk.openadsdk.core.video.c.a) {
            if (z) {
                ((com.bytedance.sdk.openadsdk.core.video.c.a) this.f5344f).b(this.f5346h.K().w());
            } else {
                this.f5346h.K().j(1);
                ((com.bytedance.sdk.openadsdk.core.video.c.a) this.f5344f).b(1);
            }
        }
    }
}
