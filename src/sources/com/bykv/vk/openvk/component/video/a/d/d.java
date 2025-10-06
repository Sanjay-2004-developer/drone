package com.bykv.vk.openvk.component.video.a.d;

import android.graphics.SurfaceTexture;
import android.net.Uri;
import android.os.Build;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.bykv.vk.openvk.component.video.a.d.c;
import com.bykv.vk.openvk.component.video.api.a;
import com.bytedance.sdk.component.g.i;
import com.bytedance.sdk.component.utils.x;
import com.ironsource.sdk.constants.a;
import java.io.File;
import java.io.FileInputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: SSMediaPlayerWrapper.java */
/* loaded from: classes.dex */
public class d implements c.a, c.b, c.InterfaceC0096c, c.d, c.e, c.f, c.g, com.bykv.vk.openvk.component.video.api.a, x.a {
    private static final SparseIntArray x = new SparseIntArray();
    private volatile boolean H;

    /* renamed from: a, reason: collision with root package name */
    private SurfaceTexture f1633a;

    /* renamed from: b, reason: collision with root package name */
    private SurfaceHolder f1634b;

    /* renamed from: d, reason: collision with root package name */
    private int f1636d;

    /* renamed from: i, reason: collision with root package name */
    private boolean f1641i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f1642j;

    /* renamed from: m, reason: collision with root package name */
    private x f1645m;
    private boolean t;
    private ArrayList<Runnable> u;
    private boolean y;

    /* renamed from: c, reason: collision with root package name */
    private int f1635c = 0;

    /* renamed from: e, reason: collision with root package name */
    private boolean f1637e = false;

    /* renamed from: f, reason: collision with root package name */
    private volatile c f1638f = null;

    /* renamed from: g, reason: collision with root package name */
    private final boolean f1639g = false;

    /* renamed from: h, reason: collision with root package name */
    private boolean f1640h = false;

    /* renamed from: k, reason: collision with root package name */
    private volatile int f1643k = 201;

    /* renamed from: l, reason: collision with root package name */
    private long f1644l = -1;

    /* renamed from: n, reason: collision with root package name */
    private boolean f1646n = false;

    /* renamed from: o, reason: collision with root package name */
    private long f1647o = 0;

    /* renamed from: p, reason: collision with root package name */
    private long f1648p = Long.MIN_VALUE;

    /* renamed from: q, reason: collision with root package name */
    private long f1649q = 0;

    /* renamed from: r, reason: collision with root package name */
    private long f1650r = 0;

    /* renamed from: s, reason: collision with root package name */
    private long f1651s = 0;
    private int v = 0;
    private String w = "0";
    private final List<WeakReference<a.InterfaceC0097a>> z = new CopyOnWriteArrayList();
    private com.bykv.vk.openvk.component.video.api.c.c A = null;
    private boolean B = false;
    private volatile int C = 200;
    private AtomicBoolean D = new AtomicBoolean(false);
    private Surface E = null;
    private final Runnable F = new Runnable() { // from class: com.bykv.vk.openvk.component.video.a.d.d.1
        @Override // java.lang.Runnable
        public void run() {
            if (d.this.f1638f == null) {
                return;
            }
            long q2 = d.this.q();
            if (q2 > 0 && Build.VERSION.SDK_INT >= 23 && d.this.f() && d.this.f1648p != Long.MIN_VALUE) {
                try {
                    if (d.this.f1648p == q2) {
                        if (!d.this.f1646n && d.this.f1649q >= 400) {
                            d.this.b(701, 800);
                            d.this.f1646n = true;
                        }
                        d.this.f1649q += d.this.C;
                    } else {
                        if (d.this.f1646n) {
                            d.this.f1647o += d.this.f1649q;
                            d.this.b(702, 800);
                            com.bykv.vk.openvk.component.video.api.f.c.b("CSJ_VIDEO_MEDIA", "handleMsg:  bufferingDuration =", Long.valueOf(d.this.f1647o), "  bufferCount =", Integer.valueOf(d.this.f1635c));
                        }
                        d.this.f1649q = 0L;
                        d.this.f1646n = false;
                    }
                } catch (Throwable th) {
                    com.bykv.vk.openvk.component.video.api.f.c.b("CSJ_VIDEO_MEDIA", "error:" + th.getMessage());
                }
            }
            if (d.this.p() > 0) {
                if (d.this.f1648p != q2) {
                    if (com.bykv.vk.openvk.component.video.api.c.e()) {
                        com.bykv.vk.openvk.component.video.api.f.c.b("CSJ_VIDEO_MEDIA", "run: lastCur = ", Long.valueOf(d.this.f1648p), "  curPosition = ", Long.valueOf(q2));
                    }
                    d dVar = d.this;
                    dVar.a(q2, dVar.p());
                }
                d.this.f1648p = q2;
            }
            if (!d.this.b()) {
                if (d.this.f1645m != null) {
                    d.this.f1645m.postDelayed(this, d.this.C);
                }
            } else {
                d dVar2 = d.this;
                dVar2.a(dVar2.p(), d.this.p());
            }
        }
    };
    private final a G = new a();
    private long I = 0;
    private long J = 0;
    private boolean K = false;

    /* JADX INFO: Access modifiers changed from: private */
    public void a(long j2, long j3) {
        for (WeakReference<a.InterfaceC0097a> weakReference : this.z) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().a(this, j2, j3);
            }
        }
    }

    public d() {
        a("SSMediaPlayerWrapper");
    }

    private void a(String str) {
        this.v = 0;
        this.f1645m = com.bytedance.sdk.component.g.a.a.a().a(this, i.THREAD_NAME_PRE + str);
        this.K = true;
        u();
    }

    private void t() {
        this.f1647o = 0L;
        this.f1635c = 0;
        this.f1649q = 0L;
        this.f1646n = false;
        this.f1648p = Long.MIN_VALUE;
    }

    public void a(final boolean z) {
        if (h()) {
            return;
        }
        this.y = z;
        if (this.f1638f != null) {
            this.f1638f.a(z);
            return;
        }
        x xVar = this.f1645m;
        if (xVar != null) {
            xVar.post(new Runnable() { // from class: com.bykv.vk.openvk.component.video.a.d.d.9
                @Override // java.lang.Runnable
                public void run() {
                    if (d.this.f1638f != null) {
                        d.this.f1638f.a(z);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u() {
        StringBuilder sb = new StringBuilder("initMediaPlayer: ");
        sb.append(this.f1645m != null);
        com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", sb.toString());
        x xVar = this.f1645m;
        if (xVar != null) {
            xVar.post(new Runnable() { // from class: com.bykv.vk.openvk.component.video.a.d.d.10
                @Override // java.lang.Runnable
                public void run() {
                    if (d.this.f1638f == null) {
                        try {
                            d.this.f1638f = new b();
                        } catch (Throwable th) {
                            com.bykv.vk.openvk.component.video.api.f.c.c("CSJ_VIDEO_MEDIA", th.getMessage());
                        }
                        if (d.this.f1638f == null) {
                            return;
                        }
                        StringBuilder sb2 = new StringBuilder("initMediaPlayer mMediaPlayer is null :");
                        sb2.append(d.this.f1638f == null);
                        com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", sb2.toString());
                        d.this.w = "0";
                        d.this.f1638f.a((c.e) d.this);
                        d.this.f1638f.a((c.b) d.this);
                        d.this.f1638f.a((c.InterfaceC0096c) d.this);
                        d.this.f1638f.a((c.a) d.this);
                        d.this.f1638f.a((c.f) d.this);
                        d.this.f1638f.a((c.d) d.this);
                        d.this.f1638f.a((c.g) d.this);
                        try {
                            d.this.f1638f.c(false);
                        } catch (Throwable th2) {
                            com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "setLooping error: ", th2);
                        }
                        d.this.f1640h = false;
                    }
                }
            });
        }
    }

    public void i() {
        if (h()) {
            return;
        }
        com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "[video] MediaPlayerProxy#restart:" + this.f1643k);
        if (this.f1638f == null) {
            return;
        }
        this.D.set(true);
        if (this.f1643k == 206) {
            return;
        }
        t();
        this.H = false;
        this.G.a(true);
        b(0L);
        x xVar = this.f1645m;
        if (xVar != null) {
            xVar.removeCallbacks(this.F);
            this.f1645m.postDelayed(this.F, this.C);
        }
    }

    public void a(boolean z, long j2, boolean z2) {
        StringBuilder sb = new StringBuilder("[video] MediaPlayerProxy#start firstSeekToPosition=");
        sb.append(j2);
        sb.append(",isFirst :");
        sb.append(z);
        sb.append(",isPauseOtherMusicVolume=");
        sb.append(z2);
        sb.append(" ");
        sb.append(this.f1643k);
        sb.append(" ");
        sb.append(this.f1638f == null);
        com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", sb.toString());
        if (h()) {
            return;
        }
        u();
        this.B = z2;
        this.D.set(true);
        this.H = false;
        b(z2);
        if (z) {
            com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "[video] first start , SSMediaPlayer  start method !");
            this.f1644l = j2;
            v();
        } else {
            b(j2);
        }
        x xVar = this.f1645m;
        if (xVar != null) {
            xVar.removeCallbacks(this.F);
            this.f1645m.postDelayed(this.F, this.C);
        }
    }

    private void b(long j2) {
        this.G.a(j2);
        if (this.y) {
            b(this.G);
        } else if (b(this.A)) {
            b(this.G);
        } else {
            a(this.G);
        }
    }

    private boolean b(com.bykv.vk.openvk.component.video.api.c.c cVar) {
        return cVar != null && cVar.d();
    }

    public void j() {
        if (h() || this.f1645m == null) {
            return;
        }
        this.D.set(true);
        this.f1645m.post(new Runnable() { // from class: com.bykv.vk.openvk.component.video.a.d.d.11
            @Override // java.lang.Runnable
            public void run() {
                if (!d.this.g() || d.this.f1638f == null) {
                    return;
                }
                try {
                    d.this.f1638f.e();
                    com.bykv.vk.openvk.component.video.api.f.c.b("CSJ_VIDEO_MEDIA", "resume play exec start ");
                    for (WeakReference weakReference : d.this.z) {
                        if (weakReference != null && weakReference.get() != null) {
                            ((a.InterfaceC0097a) weakReference.get()).e(d.this);
                        }
                    }
                    d.this.f1643k = 206;
                } catch (Throwable th) {
                    com.bykv.vk.openvk.component.video.api.f.c.b("CSJ_VIDEO_MEDIA", "play: catch exception ", th.getMessage());
                }
            }
        });
    }

    /* compiled from: SSMediaPlayerWrapper.java */
    class a implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        private long f1673b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f1674c;

        a() {
        }

        public void a(boolean z) {
            this.f1674c = z;
        }

        public void a(long j2) {
            this.f1673b = j2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (d.this.f1638f != null) {
                try {
                    if (!this.f1674c) {
                        d.this.f1644l = Math.max(this.f1673b, d.this.f1638f.i());
                    }
                    com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "[video] MediaPlayerProxy#start, OpStartTask:" + d.this.f1644l);
                } catch (Throwable th) {
                    com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "[video] MediaPlayerProxy#start  error: getCurrentPosition :" + th);
                }
            }
            if (d.this.f1645m != null) {
                d.this.f1645m.sendEmptyMessageDelayed(100, 0L);
            }
            com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "[video] MediaPlayerProxy#start not first play ! sendMsg --> OP_START , video start to play !");
        }
    }

    public void k() {
        x xVar;
        com.bykv.vk.openvk.component.video.api.f.c.b("CSJ_VIDEO_MEDIA", "pause: from outer");
        if (h() || (xVar = this.f1645m) == null) {
            return;
        }
        xVar.removeMessages(100);
        this.H = true;
        if (!this.K) {
            if (this.t || b(this.A)) {
                x xVar2 = this.f1645m;
                if (xVar2 != null) {
                    xVar2.sendEmptyMessage(101);
                    return;
                }
                return;
            }
            a(new Runnable() { // from class: com.bykv.vk.openvk.component.video.a.d.d.12
                @Override // java.lang.Runnable
                public void run() {
                    if (d.this.f1645m != null) {
                        d.this.f1645m.sendEmptyMessage(101);
                    }
                }
            });
            return;
        }
        if (this.f1637e || b(this.A)) {
            x xVar3 = this.f1645m;
            if (xVar3 != null) {
                xVar3.sendEmptyMessage(101);
                return;
            }
            return;
        }
        a(new Runnable() { // from class: com.bykv.vk.openvk.component.video.a.d.d.13
            @Override // java.lang.Runnable
            public void run() {
                if (d.this.f1645m != null) {
                    d.this.f1645m.sendEmptyMessage(101);
                }
            }
        });
    }

    public void l() {
        if (h()) {
            return;
        }
        this.f1642j = true;
        D();
        x xVar = this.f1645m;
        if (xVar != null) {
            try {
                xVar.removeCallbacksAndMessages(null);
                if (this.f1638f != null) {
                    this.f1645m.sendEmptyMessage(103);
                }
            } finally {
                try {
                } finally {
                }
            }
        }
    }

    private void v() {
        com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "[video] MediaPlayerProxy#start first play prepare invoke !");
        b(new Runnable() { // from class: com.bykv.vk.openvk.component.video.a.d.d.14
            @Override // java.lang.Runnable
            public void run() {
                if (d.this.f1645m != null) {
                    d.this.f1645m.sendEmptyMessage(104);
                    com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "[video] MediaPlayerProxy#start first play prepare invoke ! sendMsg --> OP_PREPARE_ASYNC");
                }
            }
        });
    }

    public void a(final long j2) {
        if (h()) {
            return;
        }
        if (this.f1643k == 207 || this.f1643k == 206 || this.f1643k == 209) {
            b(new Runnable() { // from class: com.bykv.vk.openvk.component.video.a.d.d.2
                @Override // java.lang.Runnable
                public void run() {
                    if (d.this.f1645m != null) {
                        d.this.f1645m.obtainMessage(106, Long.valueOf(j2)).sendToTarget();
                    }
                }
            });
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.a
    public boolean a() {
        return this.f1637e;
    }

    public void a(final SurfaceTexture surfaceTexture) {
        if (h()) {
            return;
        }
        this.f1633a = surfaceTexture;
        a(true);
        b(new Runnable() { // from class: com.bykv.vk.openvk.component.video.a.d.d.3
            @Override // java.lang.Runnable
            public void run() {
                com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "setSurface() runnable exec");
                d.this.u();
                if (d.this.f1645m != null) {
                    d.this.f1645m.obtainMessage(111, surfaceTexture).sendToTarget();
                }
            }
        });
    }

    public void a(final SurfaceHolder surfaceHolder) {
        if (h()) {
            return;
        }
        this.f1634b = surfaceHolder;
        a(true);
        b(new Runnable() { // from class: com.bykv.vk.openvk.component.video.a.d.d.4
            @Override // java.lang.Runnable
            public void run() {
                com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "setDisplay() runnable exec");
                d.this.u();
                if (d.this.f1645m != null) {
                    d.this.f1645m.obtainMessage(110, surfaceHolder).sendToTarget();
                }
            }
        });
    }

    public void a(final com.bykv.vk.openvk.component.video.api.c.c cVar) {
        if (h()) {
            return;
        }
        this.A = cVar;
        if (cVar != null) {
            this.K = this.K && !cVar.d();
        }
        b(new Runnable() { // from class: com.bykv.vk.openvk.component.video.a.d.d.5
            @Override // java.lang.Runnable
            public void run() {
                com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "setDataSource() runnable exec ");
                d.this.u();
                if (d.this.f1645m != null) {
                    d.this.f1645m.obtainMessage(107, cVar).sendToTarget();
                }
            }
        });
    }

    @Override // com.bykv.vk.openvk.component.video.api.a
    public boolean f() {
        x xVar;
        return (this.f1643k == 206 || ((xVar = this.f1645m) != null && xVar.hasMessages(100))) && !this.H;
    }

    @Override // com.bykv.vk.openvk.component.video.api.a
    public boolean c() {
        return m() || f() || g();
    }

    @Override // com.bykv.vk.openvk.component.video.api.a
    public boolean g() {
        x xVar;
        return ((this.f1643k != 207 && !this.H) || (xVar = this.f1645m) == null || xVar.hasMessages(100)) ? false : true;
    }

    @Override // com.bykv.vk.openvk.component.video.api.a
    public boolean h() {
        return this.f1642j;
    }

    public boolean m() {
        return this.f1643k == 205;
    }

    @Override // com.bykv.vk.openvk.component.video.api.a
    public boolean b() {
        return this.f1643k == 209;
    }

    @Override // com.bytedance.sdk.component.utils.x.a
    public void a(Message message) {
        int i2 = this.f1643k;
        int i3 = message.what;
        com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "[video]  execute , mCurrentState = " + this.f1643k + " handlerMsg=" + i3);
        boolean z = false;
        if (this.f1638f != null) {
            switch (message.what) {
                case 100:
                    com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "OP_START");
                    if (this.f1643k == 205 || this.f1643k == 207 || this.f1643k == 209) {
                        try {
                            this.f1638f.e();
                            this.f1651s = SystemClock.elapsedRealtime();
                            com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "[video] OP_START execute , mMediaPlayer real start !");
                            this.f1643k = 206;
                            if (this.f1644l > 0) {
                                com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "[video] OP_START, seekTo:" + this.f1644l);
                                this.f1638f.a(this.f1644l, this.f1636d);
                                this.f1644l = -1L;
                            }
                            if (this.A != null) {
                                b(this.B);
                                break;
                            }
                        } catch (Throwable th) {
                            com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "OP_START error: ", th);
                            break;
                        }
                    }
                    z = true;
                    break;
                case 101:
                    com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "OP_PAUSE");
                    if (this.f1646n) {
                        this.f1647o += this.f1649q;
                    }
                    this.f1646n = false;
                    this.f1649q = 0L;
                    this.f1648p = Long.MIN_VALUE;
                    if (this.f1643k == 206 || this.f1643k == 207 || this.f1643k == 209) {
                        try {
                            com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "[video] OP_PAUSE execute , mMediaPlayer  OP_PAUSE !");
                            this.f1638f.g();
                            this.f1643k = 207;
                            this.H = false;
                            for (WeakReference<a.InterfaceC0097a> weakReference : this.z) {
                                if (weakReference != null && weakReference.get() != null) {
                                    weakReference.get().d(this);
                                }
                            }
                            break;
                        } catch (Throwable th2) {
                            com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "OP_PAUSE error: ", th2);
                            break;
                        }
                    }
                    z = true;
                    break;
                case 102:
                    com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "OP_RESET");
                    try {
                        this.f1638f.l();
                        com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "[video] OP_RESET execute!");
                        this.f1643k = 201;
                        break;
                    } catch (Throwable th3) {
                        com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "OP_RESET error: ", th3);
                        break;
                    }
                case 103:
                    com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "OP_RELEASE");
                    try {
                        w();
                        com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "[video] OP_RELEASE execute , releaseMediaplayer !");
                    } catch (Throwable th4) {
                        com.bykv.vk.openvk.component.video.api.f.c.c("CSJ_VIDEO_MEDIA", "OP_RELEASE error: ", th4);
                    }
                    for (WeakReference<a.InterfaceC0097a> weakReference2 : this.z) {
                        if (weakReference2 != null && weakReference2.get() != null) {
                            weakReference2.get().c(this);
                        }
                    }
                    this.f1643k = 203;
                    break;
                case 104:
                    com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "OP_PREPARE_ASYNC");
                    if (this.f1643k == 202 || this.f1643k == 208) {
                        try {
                            this.f1638f.h();
                            com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "[video] OP_PREPARE_ASYNC execute , mMediaPlayer real prepareAsync !");
                            break;
                        } catch (Throwable th5) {
                            com.bykv.vk.openvk.component.video.api.f.c.c("CSJ_VIDEO_MEDIA", "OP_PREPARE_ASYNC error: ", th5);
                            break;
                        }
                    }
                    z = true;
                    break;
                case 105:
                    com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "OP_STOP");
                    if (this.f1643k == 205 || this.f1643k == 206 || this.f1643k == 208 || this.f1643k == 207 || this.f1643k == 209) {
                        try {
                            this.f1638f.f();
                            this.f1643k = 208;
                            break;
                        } catch (Throwable th6) {
                            com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "OP_STOP error: ", th6);
                            break;
                        }
                    }
                    z = true;
                    break;
                case 106:
                    com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "OP_SEEKTO");
                    if (this.f1643k == 206 || this.f1643k == 207 || this.f1643k == 209) {
                        try {
                            this.f1638f.a(((Long) message.obj).longValue(), this.f1636d);
                            break;
                        } catch (Throwable th7) {
                            com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "OP_SEEKTO error: ", th7);
                            break;
                        }
                    }
                    z = true;
                    break;
                case 107:
                    com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "OP_SET_DATASOURCE");
                    t();
                    if (this.f1643k == 201 || this.f1643k == 203) {
                        try {
                            com.bykv.vk.openvk.component.video.api.c.c cVar = (com.bykv.vk.openvk.component.video.api.c.c) message.obj;
                            if (TextUtils.isEmpty(cVar.b())) {
                                cVar.a(com.bykv.vk.openvk.component.video.api.c.b());
                            }
                            File file = new File(cVar.b(), cVar.n());
                            if (file.exists()) {
                                com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "setDataSource： try paly local:" + file.getAbsolutePath());
                                if (com.bykv.vk.openvk.component.video.api.c.c()) {
                                    b(file.getAbsolutePath());
                                } else {
                                    this.f1638f.a(file.getAbsolutePath());
                                }
                            } else {
                                com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "setDataSource： paly net:" + cVar.m());
                                if (cVar.f1708b == 1 && Build.VERSION.SDK_INT < 23) {
                                    this.f1638f.a(cVar.m());
                                    com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "setDataSource：  url" + cVar.m());
                                } else if (Build.VERSION.SDK_INT >= 23) {
                                    this.f1638f.a(cVar);
                                    com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "setDataSource： MediaDataSource url" + cVar.m());
                                } else {
                                    String b2 = com.bykv.vk.openvk.component.video.a.b.f.a.a().b(cVar);
                                    com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "setDataSource：  local url = ", b2);
                                    if (b2 != null && com.bykv.vk.openvk.component.video.api.c.c() && b2.startsWith(a.h.f11154b)) {
                                        b(Uri.parse(b2).getPath());
                                    } else {
                                        this.f1638f.a(b2);
                                    }
                                }
                            }
                            this.f1643k = 202;
                            break;
                        } catch (Throwable th8) {
                            com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "OP_SET_DATASOURCE error: ", th8);
                            break;
                        }
                    }
                    z = true;
                    break;
                case 110:
                    com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "OP_SET_DISPLAY");
                    try {
                        this.f1638f.a((SurfaceHolder) message.obj);
                        this.f1638f.b(true);
                        C();
                        break;
                    } catch (Throwable th9) {
                        com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "OP_SET_DISPLAY error: ", th9);
                        break;
                    }
                case 111:
                    com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "OP_SET_SURFACE");
                    try {
                        this.E = new Surface((SurfaceTexture) message.obj);
                        this.f1638f.a(this.E);
                        this.f1638f.b(true);
                        C();
                        break;
                    } catch (Throwable th10) {
                        com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "OP_SET_SURFACE error: ", th10);
                        break;
                    }
            }
        }
        if (z) {
            com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "wrongState");
            this.f1643k = 200;
            if (this.f1640h) {
                return;
            }
            com.bykv.vk.openvk.component.video.api.c.a aVar = new com.bykv.vk.openvk.component.video.api.c.a(308, i3);
            aVar.a(i2 + "," + i3);
            for (WeakReference<a.InterfaceC0097a> weakReference3 : this.z) {
                if (weakReference3 != null && weakReference3.get() != null) {
                    weakReference3.get().a(this, aVar);
                }
            }
            this.f1640h = true;
        }
    }

    private void b(String str) throws Throwable {
        FileInputStream fileInputStream = new FileInputStream(str);
        this.f1638f.a(fileInputStream.getFD());
        fileInputStream.close();
    }

    private void w() {
        com.bykv.vk.openvk.component.video.api.f.c.b("CSJ_VIDEO_MEDIA", "releaseMediaPlayer: ");
        if (this.f1638f == null) {
            return;
        }
        try {
            this.f1638f.l();
        } catch (Throwable th) {
            com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "releaseMediaplayer error1: ", th);
        }
        this.f1638f.a((c.b) null);
        this.f1638f.a((c.g) null);
        this.f1638f.a((c.a) null);
        this.f1638f.a((c.d) null);
        this.f1638f.a((c.InterfaceC0096c) null);
        this.f1638f.a((c.e) null);
        this.f1638f.a((c.f) null);
        try {
            this.f1638f.k();
        } catch (Throwable th2) {
            com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "releaseMediaplayer error2: ", th2);
        }
    }

    private void x() {
        x xVar = this.f1645m;
        if (xVar == null || xVar.getLooper() == null) {
            return;
        }
        this.f1645m.post(new Runnable() { // from class: com.bykv.vk.openvk.component.video.a.d.d.6
            @Override // java.lang.Runnable
            public void run() {
                if (d.this.f1645m == null || d.this.f1645m.getLooper() == null) {
                    return;
                }
                try {
                    com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "onDestory............");
                    com.bytedance.sdk.component.g.a.a.a().a(d.this.f1645m);
                    d.this.f1645m = null;
                } catch (Throwable th) {
                    com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "onDestroy error: ", th);
                }
            }
        });
    }

    @Override // com.bykv.vk.openvk.component.video.a.d.c.a
    public void a(c cVar, int i2) {
        if (this.f1638f != cVar) {
            return;
        }
        for (WeakReference<a.InterfaceC0097a> weakReference : this.z) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().b(this, i2);
            }
        }
    }

    private void y() {
        SparseIntArray sparseIntArray = x;
        Integer valueOf = Integer.valueOf(sparseIntArray.get(this.v));
        if (valueOf == null) {
            sparseIntArray.put(this.v, 1);
        } else {
            sparseIntArray.put(this.v, Integer.valueOf(valueOf.intValue() + 1).intValue());
        }
    }

    @Override // com.bykv.vk.openvk.component.video.a.d.c.b
    public void a(c cVar) {
        this.f1643k = 209;
        x.delete(this.v);
        x xVar = this.f1645m;
        if (xVar != null) {
            xVar.removeCallbacks(this.F);
        }
        for (WeakReference<a.InterfaceC0097a> weakReference : this.z) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().a(this);
            }
        }
    }

    @Override // com.bykv.vk.openvk.component.video.a.d.c.InterfaceC0096c
    public boolean a(c cVar, int i2, int i3) {
        com.bykv.vk.openvk.component.video.api.f.c.c("CSJ_VIDEO_MEDIA", "what=" + i2 + "extra=" + i3);
        y();
        this.f1643k = 200;
        x xVar = this.f1645m;
        if (xVar != null) {
            xVar.removeCallbacks(this.F);
        }
        if (a(i2, i3)) {
            x();
        }
        if (!this.D.get()) {
            return true;
        }
        this.D.set(false);
        com.bykv.vk.openvk.component.video.api.c.a aVar = new com.bykv.vk.openvk.component.video.api.c.a(i2, i3);
        for (WeakReference<a.InterfaceC0097a> weakReference : this.z) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().a(this, aVar);
            }
        }
        return true;
    }

    private boolean a(int i2, int i3) {
        com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "OnError - Error code: " + i2 + " Extra code: " + i3);
        boolean z = i2 == -1010 || i2 == -1007 || i2 == -1004 || i2 == -110 || i2 == 100 || i2 == 200;
        if (i3 == 1 || i3 == 700 || i3 == 800) {
            return true;
        }
        return z;
    }

    @Override // com.bykv.vk.openvk.component.video.a.d.c.d
    public boolean b(c cVar, int i2, int i3) {
        com.bykv.vk.openvk.component.video.api.f.c.c("CSJ_VIDEO_MEDIA", "what,extra:" + i2 + "," + i3);
        if (this.f1638f != cVar) {
            return false;
        }
        if (i3 == -1004) {
            com.bykv.vk.openvk.component.video.api.c.a aVar = new com.bykv.vk.openvk.component.video.api.c.a(i2, i3);
            for (WeakReference<a.InterfaceC0097a> weakReference : this.z) {
                if (weakReference != null && weakReference.get() != null) {
                    weakReference.get().a(this, aVar);
                }
            }
        }
        b(i2, i3);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i2, int i3) {
        if (i2 == 701) {
            this.I = SystemClock.elapsedRealtime();
            this.f1635c++;
            for (WeakReference<a.InterfaceC0097a> weakReference : this.z) {
                if (weakReference != null && weakReference.get() != null) {
                    weakReference.get().a(this, Integer.MAX_VALUE, 0, 0);
                }
            }
            com.bykv.vk.openvk.component.video.api.f.c.b("CSJ_VIDEO_MEDIA", "bufferCount = ", Integer.valueOf(this.f1635c));
            return;
        }
        if (i2 == 702) {
            if (this.I > 0) {
                this.J += SystemClock.elapsedRealtime() - this.I;
                this.I = 0L;
            }
            for (WeakReference<a.InterfaceC0097a> weakReference2 : this.z) {
                if (weakReference2 != null && weakReference2.get() != null) {
                    weakReference2.get().a((com.bykv.vk.openvk.component.video.api.a) this, Integer.MAX_VALUE);
                }
            }
            com.bykv.vk.openvk.component.video.api.f.c.b("CSJ_VIDEO_MEDIA", "bufferCount = ", Integer.valueOf(this.f1635c), " mBufferTotalTime = ", Long.valueOf(this.J));
            return;
        }
        if (this.K && i2 == 3) {
            com.bykv.vk.openvk.component.video.api.f.c.b("CSJ_VIDEO_MEDIA", "hasPendingPauseCommand:" + this.H);
            C();
            z();
            b(this.B);
            com.bykv.vk.openvk.component.video.api.f.c.b("CSJ_VIDEO_MEDIA", "onRenderStart");
        }
    }

    @Override // com.bykv.vk.openvk.component.video.a.d.c.e
    public void b(c cVar) {
        if (h()) {
            return;
        }
        this.f1643k = 205;
        try {
            com.bykv.vk.openvk.component.video.api.c.c cVar2 = this.A;
            if (cVar2 != null) {
                float l2 = cVar2.l();
                if (l2 > 0.0f) {
                    com.bykv.vk.openvk.component.video.api.b bVar = new com.bykv.vk.openvk.component.video.api.b();
                    bVar.a(l2);
                    this.f1638f.a(bVar);
                }
            }
        } catch (Throwable th) {
            com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "speed error: ", th);
        }
        if (this.f1645m != null) {
            if (this.H) {
                A();
            } else {
                com.bykv.vk.openvk.component.video.api.f.c.c("CSJ_VIDEO_MEDIA", "onPrepared op_Start");
                x xVar = this.f1645m;
                xVar.sendMessage(xVar.obtainMessage(100, -1, -1));
            }
        }
        x.delete(this.v);
        com.bykv.vk.openvk.component.video.api.f.c.c("CSJ_VIDEO_MEDIA", "onPrepared:" + this.K + " " + this.t);
        if (!this.K && !this.t) {
            z();
            this.t = true;
        }
        for (WeakReference<a.InterfaceC0097a> weakReference : this.z) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().b(this);
            }
        }
    }

    private void z() {
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.f1651s;
        for (WeakReference<a.InterfaceC0097a> weakReference : this.z) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().a(this, elapsedRealtime);
            }
        }
        this.f1637e = true;
    }

    private void A() {
        x xVar = this.f1645m;
        if (xVar != null) {
            xVar.post(new Runnable() { // from class: com.bykv.vk.openvk.component.video.a.d.d.7
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        d.this.f1638f.g();
                        d.this.f1643k = 207;
                        d.this.H = false;
                    } catch (Throwable th) {
                        com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "pauseBeforePlayIfNeed error: ", th);
                    }
                }
            });
        }
    }

    @Override // com.bykv.vk.openvk.component.video.a.d.c.f
    public void c(c cVar) {
        for (WeakReference<a.InterfaceC0097a> weakReference : this.z) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().a((com.bykv.vk.openvk.component.video.api.a) this, true);
            }
        }
    }

    private void a(Runnable runnable) {
        try {
            com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "enqueueAction()");
            if (this.u == null) {
                this.u = new ArrayList<>();
            }
            this.u.add(runnable);
        } catch (Throwable th) {
            com.bykv.vk.openvk.component.video.api.f.c.c("CSJ_VIDEO_MEDIA", th.getMessage());
        }
    }

    private void B() {
        if (this.f1641i) {
            return;
        }
        this.f1641i = true;
        Iterator it = new ArrayList(this.u).iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.u.clear();
        this.f1641i = false;
    }

    private void C() {
        ArrayList<Runnable> arrayList = this.u;
        boolean z = arrayList == null || arrayList.isEmpty();
        com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "isPendingAction:" + z);
        if (z) {
            return;
        }
        B();
    }

    private void D() {
        ArrayList<Runnable> arrayList = this.u;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        this.u.clear();
    }

    private void b(Runnable runnable) {
        if (runnable == null || h()) {
            return;
        }
        if (!this.f1642j) {
            runnable.run();
        } else {
            a(runnable);
        }
    }

    public void b(final boolean z) {
        if (h()) {
            return;
        }
        x xVar = this.f1645m;
        if (xVar == null) {
            com.bykv.vk.openvk.component.video.api.f.c.b("CSJ_VIDEO_MEDIA", "quietPlay set opHandler is null");
        } else {
            xVar.post(new Runnable() { // from class: com.bykv.vk.openvk.component.video.a.d.d.8
                @Override // java.lang.Runnable
                public void run() {
                    if (d.this.h() || d.this.f1638f == null) {
                        return;
                    }
                    try {
                        d.this.B = z;
                        d.this.f1638f.d(z);
                    } catch (Throwable th) {
                        com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "setQuietPlay error: ", th);
                    }
                }
            });
        }
    }

    public long n() {
        if (Build.VERSION.SDK_INT >= 23) {
            if (this.f1646n) {
                long j2 = this.f1649q;
                if (j2 > 0) {
                    return this.f1647o + j2;
                }
            }
            return this.f1647o;
        }
        return this.J;
    }

    @Override // com.bykv.vk.openvk.component.video.api.a
    public int d() {
        if (this.f1638f == null || h()) {
            return 0;
        }
        return this.f1638f.m();
    }

    @Override // com.bykv.vk.openvk.component.video.api.a
    public int e() {
        if (this.f1638f == null || h()) {
            return 0;
        }
        return this.f1638f.n();
    }

    public int o() {
        return this.f1635c;
    }

    @Override // com.bykv.vk.openvk.component.video.a.d.c.g
    public void a(c cVar, int i2, int i3, int i4, int i5) {
        for (WeakReference<a.InterfaceC0097a> weakReference : this.z) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().a((com.bykv.vk.openvk.component.video.api.a) this, i2, i3);
            }
        }
    }

    public long p() {
        long j2 = this.f1650r;
        if (j2 != 0) {
            return j2;
        }
        if (this.f1643k == 206 || this.f1643k == 207) {
            try {
                this.f1650r = this.f1638f.j();
            } catch (Throwable unused) {
            }
        }
        return this.f1650r;
    }

    public long q() {
        if (h()) {
            return 0L;
        }
        if (this.f1643k == 206 || this.f1643k == 207) {
            try {
                return this.f1638f.i();
            } catch (Throwable unused) {
            }
        }
        return 0L;
    }

    public void a(a.InterfaceC0097a interfaceC0097a) {
        if (interfaceC0097a == null) {
            return;
        }
        for (WeakReference<a.InterfaceC0097a> weakReference : this.z) {
            if (weakReference != null && weakReference.get() == interfaceC0097a) {
                return;
            }
        }
        this.z.add(new WeakReference<>(interfaceC0097a));
    }

    public void a(int i2) {
        if (h()) {
            return;
        }
        this.C = i2;
    }

    public SurfaceHolder r() {
        return this.f1634b;
    }

    public SurfaceTexture s() {
        return this.f1633a;
    }

    public void b(int i2) {
        this.f1636d = i2;
    }
}
