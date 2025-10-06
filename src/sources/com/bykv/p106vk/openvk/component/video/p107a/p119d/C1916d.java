package com.bykv.p106vk.openvk.component.video.p107a.p119d;

import android.graphics.SurfaceTexture;
import android.net.Uri;
import android.os.Build;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.bykv.p106vk.openvk.component.video.api.C1922b;
import com.bykv.p106vk.openvk.component.video.api.C1924c;
import com.bykv.p106vk.openvk.component.video.api.InterfaceC1919a;
import com.bykv.p106vk.openvk.component.video.api.p123c.C1925a;
import com.bykv.p106vk.openvk.component.video.api.p123c.C1927c;
import com.bykv.p106vk.openvk.component.video.api.p126f.C1935c;
import com.bykv.p106vk.openvk.component.video.p107a.p111b.p117f.C1905a;
import com.bykv.p106vk.openvk.component.video.p107a.p119d.InterfaceC1915c;
import com.bytedance.sdk.component.p211g.ThreadFactoryC2514i;
import com.bytedance.sdk.component.p211g.p212a.C2502a;
import com.bytedance.sdk.component.utils.HandlerC2540x;
import com.ironsource.sdk.constants.C7198a;
import java.io.File;
import java.io.FileInputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: SSMediaPlayerWrapper.java */
/* renamed from: com.bykv.vk.openvk.component.video.a.d.d */
/* loaded from: classes.dex */
public class C1916d implements InterfaceC1915c.a, InterfaceC1915c.b, InterfaceC1915c.c, InterfaceC1915c.d, InterfaceC1915c.e, InterfaceC1915c.f, InterfaceC1915c.g, InterfaceC1919a, HandlerC2540x.a {

    /* renamed from: x */
    private static final SparseIntArray f6076x = new SparseIntArray();

    /* renamed from: H */
    private volatile boolean f6084H;

    /* renamed from: a */
    private SurfaceTexture f6088a;

    /* renamed from: b */
    private SurfaceHolder f6089b;

    /* renamed from: d */
    private int f6091d;

    /* renamed from: i */
    private boolean f6096i;

    /* renamed from: j */
    private boolean f6097j;

    /* renamed from: m */
    private HandlerC2540x f6100m;

    /* renamed from: t */
    private boolean f6107t;

    /* renamed from: u */
    private ArrayList<Runnable> f6108u;

    /* renamed from: y */
    private boolean f6111y;

    /* renamed from: c */
    private int f6090c = 0;

    /* renamed from: e */
    private boolean f6092e = false;

    /* renamed from: f */
    private volatile InterfaceC1915c f6093f = null;

    /* renamed from: g */
    private final boolean f6094g = false;

    /* renamed from: h */
    private boolean f6095h = false;

    /* renamed from: k */
    private volatile int f6098k = 201;

    /* renamed from: l */
    private long f6099l = -1;

    /* renamed from: n */
    private boolean f6101n = false;

    /* renamed from: o */
    private long f6102o = 0;

    /* renamed from: p */
    private long f6103p = Long.MIN_VALUE;

    /* renamed from: q */
    private long f6104q = 0;

    /* renamed from: r */
    private long f6105r = 0;

    /* renamed from: s */
    private long f6106s = 0;

    /* renamed from: v */
    private int f6109v = 0;

    /* renamed from: w */
    private String f6110w = "0";

    /* renamed from: z */
    private final List<WeakReference<InterfaceC1919a.a>> f6112z = new CopyOnWriteArrayList();

    /* renamed from: A */
    private C1927c f6077A = null;

    /* renamed from: B */
    private boolean f6078B = false;

    /* renamed from: C */
    private volatile int f6079C = 200;

    /* renamed from: D */
    private AtomicBoolean f6080D = new AtomicBoolean(false);

    /* renamed from: E */
    private Surface f6081E = null;

    /* renamed from: F */
    private final Runnable f6082F = new Runnable() { // from class: com.bykv.vk.openvk.component.video.a.d.d.1
        @Override // java.lang.Runnable
        public void run() {
            if (C1916d.this.f6093f == null) {
                return;
            }
            long mo10494q = C1916d.this.mo10494q();
            if (mo10494q > 0 && Build.VERSION.SDK_INT >= 23 && C1916d.this.mo10483f() && C1916d.this.f6103p != Long.MIN_VALUE) {
                try {
                    if (C1916d.this.f6103p == mo10494q) {
                        if (!C1916d.this.f6101n && C1916d.this.f6104q >= 400) {
                            C1916d.this.m10441b(701, 800);
                            C1916d.this.f6101n = true;
                        }
                        C1916d.this.f6104q += C1916d.this.f6079C;
                    } else {
                        if (C1916d.this.f6101n) {
                            C1916d.this.f6102o += C1916d.this.f6104q;
                            C1916d.this.m10441b(702, 800);
                            C1935c.m10697b("CSJ_VIDEO_MEDIA", "handleMsg:  bufferingDuration =", Long.valueOf(C1916d.this.f6102o), "  bufferCount =", Integer.valueOf(C1916d.this.f6090c));
                        }
                        C1916d.this.f6104q = 0L;
                        C1916d.this.f6101n = false;
                    }
                } catch (Throwable th) {
                    C1935c.m10695b("CSJ_VIDEO_MEDIA", "error:" + th.getMessage());
                }
            }
            if (C1916d.this.mo10493p() > 0) {
                if (C1916d.this.f6103p != mo10494q) {
                    if (C1924c.m10531e()) {
                        C1935c.m10697b("CSJ_VIDEO_MEDIA", "run: lastCur = ", Long.valueOf(C1916d.this.f6103p), "  curPosition = ", Long.valueOf(mo10494q));
                    }
                    C1916d c1916d = C1916d.this;
                    c1916d.m10432a(mo10494q, c1916d.mo10493p());
                }
                C1916d.this.f6103p = mo10494q;
            }
            if (!C1916d.this.mo10479b()) {
                if (C1916d.this.f6100m != null) {
                    C1916d.this.f6100m.postDelayed(this, C1916d.this.f6079C);
                }
            } else {
                C1916d c1916d2 = C1916d.this;
                c1916d2.m10432a(c1916d2.mo10493p(), C1916d.this.mo10493p());
            }
        }
    };

    /* renamed from: G */
    private final a f6083G = new a();

    /* renamed from: I */
    private long f6085I = 0;

    /* renamed from: J */
    private long f6086J = 0;

    /* renamed from: K */
    private boolean f6087K = false;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m10432a(long j2, long j3) {
        for (WeakReference<InterfaceC1919a.a> weakReference : this.f6112z) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().mo10513a(this, j2, j3);
            }
        }
    }

    public C1916d() {
        m10436a("SSMediaPlayerWrapper");
    }

    /* renamed from: a */
    private void m10436a(String str) {
        this.f6109v = 0;
        this.f6100m = C2502a.m13358a().m13362a(this, ThreadFactoryC2514i.THREAD_NAME_PRE + str);
        this.f6087K = true;
        m10461u();
    }

    /* renamed from: t */
    private void m10460t() {
        this.f6102o = 0L;
        this.f6090c = 0;
        this.f6104q = 0L;
        this.f6101n = false;
        this.f6103p = Long.MIN_VALUE;
    }

    /* renamed from: a */
    public void m10474a(final boolean z) {
        if (mo10485h()) {
            return;
        }
        this.f6111y = z;
        if (this.f6093f != null) {
            this.f6093f.mo10385a(z);
            return;
        }
        HandlerC2540x handlerC2540x = this.f6100m;
        if (handlerC2540x != null) {
            handlerC2540x.post(new Runnable() { // from class: com.bykv.vk.openvk.component.video.a.d.d.9
                @Override // java.lang.Runnable
                public void run() {
                    if (C1916d.this.f6093f != null) {
                        C1916d.this.f6093f.mo10385a(z);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u */
    public void m10461u() {
        StringBuilder sb = new StringBuilder("initMediaPlayer: ");
        sb.append(this.f6100m != null);
        C1935c.m10690a("CSJ_VIDEO_MEDIA", sb.toString());
        HandlerC2540x handlerC2540x = this.f6100m;
        if (handlerC2540x != null) {
            handlerC2540x.post(new Runnable() { // from class: com.bykv.vk.openvk.component.video.a.d.d.10
                @Override // java.lang.Runnable
                public void run() {
                    if (C1916d.this.f6093f == null) {
                        try {
                            C1916d.this.f6093f = new C1914b();
                        } catch (Throwable th) {
                            C1935c.m10699c("CSJ_VIDEO_MEDIA", th.getMessage());
                        }
                        if (C1916d.this.f6093f == null) {
                            return;
                        }
                        StringBuilder sb2 = new StringBuilder("initMediaPlayer mMediaPlayer is null :");
                        sb2.append(C1916d.this.f6093f == null);
                        C1935c.m10690a("CSJ_VIDEO_MEDIA", sb2.toString());
                        C1916d.this.f6110w = "0";
                        C1916d.this.f6093f.mo10382a((InterfaceC1915c.e) C1916d.this);
                        C1916d.this.f6093f.mo10379a((InterfaceC1915c.b) C1916d.this);
                        C1916d.this.f6093f.mo10380a((InterfaceC1915c.c) C1916d.this);
                        C1916d.this.f6093f.mo10378a((InterfaceC1915c.a) C1916d.this);
                        C1916d.this.f6093f.mo10383a((InterfaceC1915c.f) C1916d.this);
                        C1916d.this.f6093f.mo10381a((InterfaceC1915c.d) C1916d.this);
                        C1916d.this.f6093f.mo10384a((InterfaceC1915c.g) C1916d.this);
                        try {
                            C1916d.this.f6093f.mo10403c(false);
                        } catch (Throwable th2) {
                            C1935c.m10691a("CSJ_VIDEO_MEDIA", "setLooping error: ", th2);
                        }
                        C1916d.this.f6095h = false;
                    }
                }
            });
        }
    }

    /* renamed from: i */
    public void m10486i() {
        if (mo10485h()) {
            return;
        }
        C1935c.m10690a("CSJ_VIDEO_MEDIA", "[video] MediaPlayerProxy#restart:" + this.f6098k);
        if (this.f6093f == null) {
            return;
        }
        this.f6080D.set(true);
        if (this.f6098k == 206) {
            return;
        }
        m10460t();
        this.f6084H = false;
        this.f6083G.m10498a(true);
        m10442b(0L);
        HandlerC2540x handlerC2540x = this.f6100m;
        if (handlerC2540x != null) {
            handlerC2540x.removeCallbacks(this.f6082F);
            this.f6100m.postDelayed(this.f6082F, this.f6079C);
        }
    }

    /* renamed from: a */
    public void m10475a(boolean z, long j2, boolean z2) {
        StringBuilder sb = new StringBuilder("[video] MediaPlayerProxy#start firstSeekToPosition=");
        sb.append(j2);
        sb.append(",isFirst :");
        sb.append(z);
        sb.append(",isPauseOtherMusicVolume=");
        sb.append(z2);
        sb.append(" ");
        sb.append(this.f6098k);
        sb.append(" ");
        sb.append(this.f6093f == null);
        C1935c.m10690a("CSJ_VIDEO_MEDIA", sb.toString());
        if (mo10485h()) {
            return;
        }
        m10461u();
        this.f6078B = z2;
        this.f6080D.set(true);
        this.f6084H = false;
        m10478b(z2);
        if (z) {
            C1935c.m10690a("CSJ_VIDEO_MEDIA", "[video] first start , SSMediaPlayer  start method !");
            this.f6099l = j2;
            m10462v();
        } else {
            m10442b(j2);
        }
        HandlerC2540x handlerC2540x = this.f6100m;
        if (handlerC2540x != null) {
            handlerC2540x.removeCallbacks(this.f6082F);
            this.f6100m.postDelayed(this.f6082F, this.f6079C);
        }
    }

    /* renamed from: b */
    private void m10442b(long j2) {
        this.f6083G.m10497a(j2);
        if (this.f6111y) {
            m10443b(this.f6083G);
        } else if (m10446b(this.f6077A)) {
            m10443b(this.f6083G);
        } else {
            m10435a(this.f6083G);
        }
    }

    /* renamed from: b */
    private boolean m10446b(C1927c c1927c) {
        return c1927c != null && c1927c.m10592d();
    }

    /* renamed from: j */
    public void m10487j() {
        if (mo10485h() || this.f6100m == null) {
            return;
        }
        this.f6080D.set(true);
        this.f6100m.post(new Runnable() { // from class: com.bykv.vk.openvk.component.video.a.d.d.11
            @Override // java.lang.Runnable
            public void run() {
                if (!C1916d.this.mo10484g() || C1916d.this.f6093f == null) {
                    return;
                }
                try {
                    C1916d.this.f6093f.mo10405e();
                    C1935c.m10695b("CSJ_VIDEO_MEDIA", "resume play exec start ");
                    for (WeakReference weakReference : C1916d.this.f6112z) {
                        if (weakReference != null && weakReference.get() != null) {
                            ((InterfaceC1919a.a) weakReference.get()).mo10520e(C1916d.this);
                        }
                    }
                    C1916d.this.f6098k = 206;
                } catch (Throwable th) {
                    C1935c.m10697b("CSJ_VIDEO_MEDIA", "play: catch exception ", th.getMessage());
                }
            }
        });
    }

    /* compiled from: SSMediaPlayerWrapper.java */
    /* renamed from: com.bykv.vk.openvk.component.video.a.d.d$a */
    class a implements Runnable {

        /* renamed from: b */
        private long f6134b;

        /* renamed from: c */
        private boolean f6135c;

        a() {
        }

        /* renamed from: a */
        public void m10498a(boolean z) {
            this.f6135c = z;
        }

        /* renamed from: a */
        public void m10497a(long j2) {
            this.f6134b = j2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C1916d.this.f6093f != null) {
                try {
                    if (!this.f6135c) {
                        C1916d.this.f6099l = Math.max(this.f6134b, C1916d.this.f6093f.mo10409i());
                    }
                    C1935c.m10690a("CSJ_VIDEO_MEDIA", "[video] MediaPlayerProxy#start, OpStartTask:" + C1916d.this.f6099l);
                } catch (Throwable th) {
                    C1935c.m10690a("CSJ_VIDEO_MEDIA", "[video] MediaPlayerProxy#start  error: getCurrentPosition :" + th);
                }
            }
            if (C1916d.this.f6100m != null) {
                C1916d.this.f6100m.sendEmptyMessageDelayed(100, 0L);
            }
            C1935c.m10690a("CSJ_VIDEO_MEDIA", "[video] MediaPlayerProxy#start not first play ! sendMsg --> OP_START , video start to play !");
        }
    }

    /* renamed from: k */
    public void m10488k() {
        HandlerC2540x handlerC2540x;
        C1935c.m10695b("CSJ_VIDEO_MEDIA", "pause: from outer");
        if (mo10485h() || (handlerC2540x = this.f6100m) == null) {
            return;
        }
        handlerC2540x.removeMessages(100);
        this.f6084H = true;
        if (!this.f6087K) {
            if (this.f6107t || m10446b(this.f6077A)) {
                HandlerC2540x handlerC2540x2 = this.f6100m;
                if (handlerC2540x2 != null) {
                    handlerC2540x2.sendEmptyMessage(101);
                    return;
                }
                return;
            }
            m10435a(new Runnable() { // from class: com.bykv.vk.openvk.component.video.a.d.d.12
                @Override // java.lang.Runnable
                public void run() {
                    if (C1916d.this.f6100m != null) {
                        C1916d.this.f6100m.sendEmptyMessage(101);
                    }
                }
            });
            return;
        }
        if (this.f6092e || m10446b(this.f6077A)) {
            HandlerC2540x handlerC2540x3 = this.f6100m;
            if (handlerC2540x3 != null) {
                handlerC2540x3.sendEmptyMessage(101);
                return;
            }
            return;
        }
        m10435a(new Runnable() { // from class: com.bykv.vk.openvk.component.video.a.d.d.13
            @Override // java.lang.Runnable
            public void run() {
                if (C1916d.this.f6100m != null) {
                    C1916d.this.f6100m.sendEmptyMessage(101);
                }
            }
        });
    }

    /* renamed from: l */
    public void m10489l() {
        if (mo10485h()) {
            return;
        }
        this.f6097j = true;
        m10425D();
        HandlerC2540x handlerC2540x = this.f6100m;
        if (handlerC2540x != null) {
            try {
                handlerC2540x.removeCallbacksAndMessages(null);
                if (this.f6093f != null) {
                    this.f6100m.sendEmptyMessage(103);
                }
            } finally {
                try {
                } finally {
                }
            }
        }
    }

    /* renamed from: v */
    private void m10462v() {
        C1935c.m10690a("CSJ_VIDEO_MEDIA", "[video] MediaPlayerProxy#start first play prepare invoke !");
        m10443b(new Runnable() { // from class: com.bykv.vk.openvk.component.video.a.d.d.14
            @Override // java.lang.Runnable
            public void run() {
                if (C1916d.this.f6100m != null) {
                    C1916d.this.f6100m.sendEmptyMessage(104);
                    C1935c.m10690a("CSJ_VIDEO_MEDIA", "[video] MediaPlayerProxy#start first play prepare invoke ! sendMsg --> OP_PREPARE_ASYNC");
                }
            }
        });
    }

    /* renamed from: a */
    public void m10468a(final long j2) {
        if (mo10485h()) {
            return;
        }
        if (this.f6098k == 207 || this.f6098k == 206 || this.f6098k == 209) {
            m10443b(new Runnable() { // from class: com.bykv.vk.openvk.component.video.a.d.d.2
                @Override // java.lang.Runnable
                public void run() {
                    if (C1916d.this.f6100m != null) {
                        C1916d.this.f6100m.obtainMessage(106, Long.valueOf(j2)).sendToTarget();
                    }
                }
            });
        }
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.InterfaceC1919a
    /* renamed from: a */
    public boolean mo10476a() {
        return this.f6092e;
    }

    /* renamed from: a */
    public void m10469a(final SurfaceTexture surfaceTexture) {
        if (mo10485h()) {
            return;
        }
        this.f6088a = surfaceTexture;
        m10474a(true);
        m10443b(new Runnable() { // from class: com.bykv.vk.openvk.component.video.a.d.d.3
            @Override // java.lang.Runnable
            public void run() {
                C1935c.m10690a("CSJ_VIDEO_MEDIA", "setSurface() runnable exec");
                C1916d.this.m10461u();
                if (C1916d.this.f6100m != null) {
                    C1916d.this.f6100m.obtainMessage(111, surfaceTexture).sendToTarget();
                }
            }
        });
    }

    /* renamed from: a */
    public void m10471a(final SurfaceHolder surfaceHolder) {
        if (mo10485h()) {
            return;
        }
        this.f6089b = surfaceHolder;
        m10474a(true);
        m10443b(new Runnable() { // from class: com.bykv.vk.openvk.component.video.a.d.d.4
            @Override // java.lang.Runnable
            public void run() {
                C1935c.m10690a("CSJ_VIDEO_MEDIA", "setDisplay() runnable exec");
                C1916d.this.m10461u();
                if (C1916d.this.f6100m != null) {
                    C1916d.this.f6100m.obtainMessage(110, surfaceHolder).sendToTarget();
                }
            }
        });
    }

    /* renamed from: a */
    public void m10473a(final C1927c c1927c) {
        if (mo10485h()) {
            return;
        }
        this.f6077A = c1927c;
        if (c1927c != null) {
            this.f6087K = this.f6087K && !c1927c.m10592d();
        }
        m10443b(new Runnable() { // from class: com.bykv.vk.openvk.component.video.a.d.d.5
            @Override // java.lang.Runnable
            public void run() {
                C1935c.m10690a("CSJ_VIDEO_MEDIA", "setDataSource() runnable exec ");
                C1916d.this.m10461u();
                if (C1916d.this.f6100m != null) {
                    C1916d.this.f6100m.obtainMessage(107, c1927c).sendToTarget();
                }
            }
        });
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.InterfaceC1919a
    /* renamed from: f */
    public boolean mo10483f() {
        HandlerC2540x handlerC2540x;
        return (this.f6098k == 206 || ((handlerC2540x = this.f6100m) != null && handlerC2540x.hasMessages(100))) && !this.f6084H;
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.InterfaceC1919a
    /* renamed from: c */
    public boolean mo10480c() {
        return m10490m() || mo10483f() || mo10484g();
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.InterfaceC1919a
    /* renamed from: g */
    public boolean mo10484g() {
        HandlerC2540x handlerC2540x;
        return ((this.f6098k != 207 && !this.f6084H) || (handlerC2540x = this.f6100m) == null || handlerC2540x.hasMessages(100)) ? false : true;
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.InterfaceC1919a
    /* renamed from: h */
    public boolean mo10485h() {
        return this.f6097j;
    }

    /* renamed from: m */
    public boolean m10490m() {
        return this.f6098k == 205;
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.InterfaceC1919a
    /* renamed from: b */
    public boolean mo10479b() {
        return this.f6098k == 209;
    }

    @Override // com.bytedance.sdk.component.utils.HandlerC2540x.a
    /* renamed from: a */
    public void mo10470a(Message message) {
        int i2 = this.f6098k;
        int i3 = message.what;
        C1935c.m10690a("CSJ_VIDEO_MEDIA", "[video]  execute , mCurrentState = " + this.f6098k + " handlerMsg=" + i3);
        boolean z = false;
        if (this.f6093f != null) {
            switch (message.what) {
                case 100:
                    C1935c.m10690a("CSJ_VIDEO_MEDIA", "OP_START");
                    if (this.f6098k == 205 || this.f6098k == 207 || this.f6098k == 209) {
                        try {
                            this.f6093f.mo10405e();
                            this.f6106s = SystemClock.elapsedRealtime();
                            C1935c.m10690a("CSJ_VIDEO_MEDIA", "[video] OP_START execute , mMediaPlayer real start !");
                            this.f6098k = 206;
                            if (this.f6099l > 0) {
                                C1935c.m10690a("CSJ_VIDEO_MEDIA", "[video] OP_START, seekTo:" + this.f6099l);
                                this.f6093f.mo10395a(this.f6099l, this.f6091d);
                                this.f6099l = -1L;
                            }
                            if (this.f6077A != null) {
                                m10478b(this.f6078B);
                                break;
                            }
                        } catch (Throwable th) {
                            C1935c.m10691a("CSJ_VIDEO_MEDIA", "OP_START error: ", th);
                            break;
                        }
                    }
                    z = true;
                    break;
                case 101:
                    C1935c.m10690a("CSJ_VIDEO_MEDIA", "OP_PAUSE");
                    if (this.f6101n) {
                        this.f6102o += this.f6104q;
                    }
                    this.f6101n = false;
                    this.f6104q = 0L;
                    this.f6103p = Long.MIN_VALUE;
                    if (this.f6098k == 206 || this.f6098k == 207 || this.f6098k == 209) {
                        try {
                            C1935c.m10690a("CSJ_VIDEO_MEDIA", "[video] OP_PAUSE execute , mMediaPlayer  OP_PAUSE !");
                            this.f6093f.mo10407g();
                            this.f6098k = 207;
                            this.f6084H = false;
                            for (WeakReference<InterfaceC1919a.a> weakReference : this.f6112z) {
                                if (weakReference != null && weakReference.get() != null) {
                                    weakReference.get().mo10519d(this);
                                }
                            }
                            break;
                        } catch (Throwable th2) {
                            C1935c.m10691a("CSJ_VIDEO_MEDIA", "OP_PAUSE error: ", th2);
                            break;
                        }
                    }
                    z = true;
                    break;
                case 102:
                    C1935c.m10690a("CSJ_VIDEO_MEDIA", "OP_RESET");
                    try {
                        this.f6093f.mo10412l();
                        C1935c.m10690a("CSJ_VIDEO_MEDIA", "[video] OP_RESET execute!");
                        this.f6098k = 201;
                        break;
                    } catch (Throwable th3) {
                        C1935c.m10691a("CSJ_VIDEO_MEDIA", "OP_RESET error: ", th3);
                        break;
                    }
                case 103:
                    C1935c.m10690a("CSJ_VIDEO_MEDIA", "OP_RELEASE");
                    try {
                        m10463w();
                        C1935c.m10690a("CSJ_VIDEO_MEDIA", "[video] OP_RELEASE execute , releaseMediaplayer !");
                    } catch (Throwable th4) {
                        C1935c.m10700c("CSJ_VIDEO_MEDIA", "OP_RELEASE error: ", th4);
                    }
                    for (WeakReference<InterfaceC1919a.a> weakReference2 : this.f6112z) {
                        if (weakReference2 != null && weakReference2.get() != null) {
                            weakReference2.get().mo10518c(this);
                        }
                    }
                    this.f6098k = 203;
                    break;
                case 104:
                    C1935c.m10690a("CSJ_VIDEO_MEDIA", "OP_PREPARE_ASYNC");
                    if (this.f6098k == 202 || this.f6098k == 208) {
                        try {
                            this.f6093f.mo10408h();
                            C1935c.m10690a("CSJ_VIDEO_MEDIA", "[video] OP_PREPARE_ASYNC execute , mMediaPlayer real prepareAsync !");
                            break;
                        } catch (Throwable th5) {
                            C1935c.m10700c("CSJ_VIDEO_MEDIA", "OP_PREPARE_ASYNC error: ", th5);
                            break;
                        }
                    }
                    z = true;
                    break;
                case 105:
                    C1935c.m10690a("CSJ_VIDEO_MEDIA", "OP_STOP");
                    if (this.f6098k == 205 || this.f6098k == 206 || this.f6098k == 208 || this.f6098k == 207 || this.f6098k == 209) {
                        try {
                            this.f6093f.mo10406f();
                            this.f6098k = 208;
                            break;
                        } catch (Throwable th6) {
                            C1935c.m10691a("CSJ_VIDEO_MEDIA", "OP_STOP error: ", th6);
                            break;
                        }
                    }
                    z = true;
                    break;
                case 106:
                    C1935c.m10690a("CSJ_VIDEO_MEDIA", "OP_SEEKTO");
                    if (this.f6098k == 206 || this.f6098k == 207 || this.f6098k == 209) {
                        try {
                            this.f6093f.mo10395a(((Long) message.obj).longValue(), this.f6091d);
                            break;
                        } catch (Throwable th7) {
                            C1935c.m10691a("CSJ_VIDEO_MEDIA", "OP_SEEKTO error: ", th7);
                            break;
                        }
                    }
                    z = true;
                    break;
                case 107:
                    C1935c.m10690a("CSJ_VIDEO_MEDIA", "OP_SET_DATASOURCE");
                    m10460t();
                    if (this.f6098k == 201 || this.f6098k == 203) {
                        try {
                            C1927c c1927c = (C1927c) message.obj;
                            if (TextUtils.isEmpty(c1927c.m10584b())) {
                                c1927c.m10581a(C1924c.m10528b());
                            }
                            File file = new File(c1927c.m10584b(), c1927c.m10606n());
                            if (file.exists()) {
                                C1935c.m10690a("CSJ_VIDEO_MEDIA", "setDataSource： try paly local:" + file.getAbsolutePath());
                                if (C1924c.m10529c()) {
                                    m10444b(file.getAbsolutePath());
                                } else {
                                    this.f6093f.mo10401a(file.getAbsolutePath());
                                }
                            } else {
                                C1935c.m10690a("CSJ_VIDEO_MEDIA", "setDataSource： paly net:" + c1927c.m10605m());
                                if (c1927c.f6170b == 1 && Build.VERSION.SDK_INT < 23) {
                                    this.f6093f.mo10401a(c1927c.m10605m());
                                    C1935c.m10690a("CSJ_VIDEO_MEDIA", "setDataSource：  url" + c1927c.m10605m());
                                } else if (Build.VERSION.SDK_INT >= 23) {
                                    this.f6093f.mo10399a(c1927c);
                                    C1935c.m10690a("CSJ_VIDEO_MEDIA", "setDataSource： MediaDataSource url" + c1927c.m10605m());
                                } else {
                                    String m10304b = C1905a.m10301a().m10304b(c1927c);
                                    C1935c.m10692a("CSJ_VIDEO_MEDIA", "setDataSource：  local url = ", m10304b);
                                    if (m10304b != null && C1924c.m10529c() && m10304b.startsWith(C7198a.h.f17585b)) {
                                        m10444b(Uri.parse(m10304b).getPath());
                                    } else {
                                        this.f6093f.mo10401a(m10304b);
                                    }
                                }
                            }
                            this.f6098k = 202;
                            break;
                        } catch (Throwable th8) {
                            C1935c.m10691a("CSJ_VIDEO_MEDIA", "OP_SET_DATASOURCE error: ", th8);
                            break;
                        }
                    }
                    z = true;
                    break;
                case 110:
                    C1935c.m10690a("CSJ_VIDEO_MEDIA", "OP_SET_DISPLAY");
                    try {
                        this.f6093f.mo10397a((SurfaceHolder) message.obj);
                        this.f6093f.mo10402b(true);
                        m10424C();
                        break;
                    } catch (Throwable th9) {
                        C1935c.m10691a("CSJ_VIDEO_MEDIA", "OP_SET_DISPLAY error: ", th9);
                        break;
                    }
                case 111:
                    C1935c.m10690a("CSJ_VIDEO_MEDIA", "OP_SET_SURFACE");
                    try {
                        this.f6081E = new Surface((SurfaceTexture) message.obj);
                        this.f6093f.mo10396a(this.f6081E);
                        this.f6093f.mo10402b(true);
                        m10424C();
                        break;
                    } catch (Throwable th10) {
                        C1935c.m10691a("CSJ_VIDEO_MEDIA", "OP_SET_SURFACE error: ", th10);
                        break;
                    }
            }
        }
        if (z) {
            C1935c.m10690a("CSJ_VIDEO_MEDIA", "wrongState");
            this.f6098k = 200;
            if (this.f6095h) {
                return;
            }
            C1925a c1925a = new C1925a(308, i3);
            c1925a.m10534a(i2 + "," + i3);
            for (WeakReference<InterfaceC1919a.a> weakReference3 : this.f6112z) {
                if (weakReference3 != null && weakReference3.get() != null) {
                    weakReference3.get().mo10514a(this, c1925a);
                }
            }
            this.f6095h = true;
        }
    }

    /* renamed from: b */
    private void m10444b(String str) throws Throwable {
        FileInputStream fileInputStream = new FileInputStream(str);
        this.f6093f.mo10400a(fileInputStream.getFD());
        fileInputStream.close();
    }

    /* renamed from: w */
    private void m10463w() {
        C1935c.m10695b("CSJ_VIDEO_MEDIA", "releaseMediaPlayer: ");
        if (this.f6093f == null) {
            return;
        }
        try {
            this.f6093f.mo10412l();
        } catch (Throwable th) {
            C1935c.m10691a("CSJ_VIDEO_MEDIA", "releaseMediaplayer error1: ", th);
        }
        this.f6093f.mo10379a((InterfaceC1915c.b) null);
        this.f6093f.mo10384a((InterfaceC1915c.g) null);
        this.f6093f.mo10378a((InterfaceC1915c.a) null);
        this.f6093f.mo10381a((InterfaceC1915c.d) null);
        this.f6093f.mo10380a((InterfaceC1915c.c) null);
        this.f6093f.mo10382a((InterfaceC1915c.e) null);
        this.f6093f.mo10383a((InterfaceC1915c.f) null);
        try {
            this.f6093f.mo10411k();
        } catch (Throwable th2) {
            C1935c.m10691a("CSJ_VIDEO_MEDIA", "releaseMediaplayer error2: ", th2);
        }
    }

    /* renamed from: x */
    private void m10464x() {
        HandlerC2540x handlerC2540x = this.f6100m;
        if (handlerC2540x == null || handlerC2540x.getLooper() == null) {
            return;
        }
        this.f6100m.post(new Runnable() { // from class: com.bykv.vk.openvk.component.video.a.d.d.6
            @Override // java.lang.Runnable
            public void run() {
                if (C1916d.this.f6100m == null || C1916d.this.f6100m.getLooper() == null) {
                    return;
                }
                try {
                    C1935c.m10690a("CSJ_VIDEO_MEDIA", "onDestory............");
                    C2502a.m13358a().m13364a(C1916d.this.f6100m);
                    C1916d.this.f6100m = null;
                } catch (Throwable th) {
                    C1935c.m10691a("CSJ_VIDEO_MEDIA", "onDestroy error: ", th);
                }
            }
        });
    }

    @Override // com.bykv.p106vk.openvk.component.video.p107a.p119d.InterfaceC1915c.a
    /* renamed from: a */
    public void mo10415a(InterfaceC1915c interfaceC1915c, int i2) {
        if (this.f6093f != interfaceC1915c) {
            return;
        }
        for (WeakReference<InterfaceC1919a.a> weakReference : this.f6112z) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().mo10517b(this, i2);
            }
        }
    }

    /* renamed from: y */
    private void m10465y() {
        SparseIntArray sparseIntArray = f6076x;
        Integer valueOf = Integer.valueOf(sparseIntArray.get(this.f6109v));
        if (valueOf == null) {
            sparseIntArray.put(this.f6109v, 1);
        } else {
            sparseIntArray.put(this.f6109v, Integer.valueOf(valueOf.intValue() + 1).intValue());
        }
    }

    @Override // com.bykv.p106vk.openvk.component.video.p107a.p119d.InterfaceC1915c.b
    /* renamed from: a */
    public void mo10416a(InterfaceC1915c interfaceC1915c) {
        this.f6098k = 209;
        f6076x.delete(this.f6109v);
        HandlerC2540x handlerC2540x = this.f6100m;
        if (handlerC2540x != null) {
            handlerC2540x.removeCallbacks(this.f6082F);
        }
        for (WeakReference<InterfaceC1919a.a> weakReference : this.f6112z) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().mo10508a(this);
            }
        }
    }

    @Override // com.bykv.p106vk.openvk.component.video.p107a.p119d.InterfaceC1915c.c
    /* renamed from: a */
    public boolean mo10417a(InterfaceC1915c interfaceC1915c, int i2, int i3) {
        C1935c.m10699c("CSJ_VIDEO_MEDIA", "what=" + i2 + "extra=" + i3);
        m10465y();
        this.f6098k = 200;
        HandlerC2540x handlerC2540x = this.f6100m;
        if (handlerC2540x != null) {
            handlerC2540x.removeCallbacks(this.f6082F);
        }
        if (m10437a(i2, i3)) {
            m10464x();
        }
        if (!this.f6080D.get()) {
            return true;
        }
        this.f6080D.set(false);
        C1925a c1925a = new C1925a(i2, i3);
        for (WeakReference<InterfaceC1919a.a> weakReference : this.f6112z) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().mo10514a(this, c1925a);
            }
        }
        return true;
    }

    /* renamed from: a */
    private boolean m10437a(int i2, int i3) {
        C1935c.m10690a("CSJ_VIDEO_MEDIA", "OnError - Error code: " + i2 + " Extra code: " + i3);
        boolean z = i2 == -1010 || i2 == -1007 || i2 == -1004 || i2 == -110 || i2 == 100 || i2 == 200;
        if (i3 == 1 || i3 == 700 || i3 == 800) {
            return true;
        }
        return z;
    }

    @Override // com.bykv.p106vk.openvk.component.video.p107a.p119d.InterfaceC1915c.d
    /* renamed from: b */
    public boolean mo10418b(InterfaceC1915c interfaceC1915c, int i2, int i3) {
        C1935c.m10699c("CSJ_VIDEO_MEDIA", "what,extra:" + i2 + "," + i3);
        if (this.f6093f != interfaceC1915c) {
            return false;
        }
        if (i3 == -1004) {
            C1925a c1925a = new C1925a(i2, i3);
            for (WeakReference<InterfaceC1919a.a> weakReference : this.f6112z) {
                if (weakReference != null && weakReference.get() != null) {
                    weakReference.get().mo10514a(this, c1925a);
                }
            }
        }
        m10441b(i2, i3);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m10441b(int i2, int i3) {
        if (i2 == 701) {
            this.f6085I = SystemClock.elapsedRealtime();
            this.f6090c++;
            for (WeakReference<InterfaceC1919a.a> weakReference : this.f6112z) {
                if (weakReference != null && weakReference.get() != null) {
                    weakReference.get().mo10511a(this, Integer.MAX_VALUE, 0, 0);
                }
            }
            C1935c.m10697b("CSJ_VIDEO_MEDIA", "bufferCount = ", Integer.valueOf(this.f6090c));
            return;
        }
        if (i2 == 702) {
            if (this.f6085I > 0) {
                this.f6086J += SystemClock.elapsedRealtime() - this.f6085I;
                this.f6085I = 0L;
            }
            for (WeakReference<InterfaceC1919a.a> weakReference2 : this.f6112z) {
                if (weakReference2 != null && weakReference2.get() != null) {
                    weakReference2.get().mo10509a((InterfaceC1919a) this, Integer.MAX_VALUE);
                }
            }
            C1935c.m10697b("CSJ_VIDEO_MEDIA", "bufferCount = ", Integer.valueOf(this.f6090c), " mBufferTotalTime = ", Long.valueOf(this.f6086J));
            return;
        }
        if (this.f6087K && i2 == 3) {
            C1935c.m10695b("CSJ_VIDEO_MEDIA", "hasPendingPauseCommand:" + this.f6084H);
            m10424C();
            m10466z();
            m10478b(this.f6078B);
            C1935c.m10695b("CSJ_VIDEO_MEDIA", "onRenderStart");
        }
    }

    @Override // com.bykv.p106vk.openvk.component.video.p107a.p119d.InterfaceC1915c.e
    /* renamed from: b */
    public void mo10419b(InterfaceC1915c interfaceC1915c) {
        if (mo10485h()) {
            return;
        }
        this.f6098k = 205;
        try {
            C1927c c1927c = this.f6077A;
            if (c1927c != null) {
                float m10604l = c1927c.m10604l();
                if (m10604l > 0.0f) {
                    C1922b c1922b = new C1922b();
                    c1922b.m10522a(m10604l);
                    this.f6093f.mo10398a(c1922b);
                }
            }
        } catch (Throwable th) {
            C1935c.m10691a("CSJ_VIDEO_MEDIA", "speed error: ", th);
        }
        if (this.f6100m != null) {
            if (this.f6084H) {
                m10422A();
            } else {
                C1935c.m10699c("CSJ_VIDEO_MEDIA", "onPrepared op_Start");
                HandlerC2540x handlerC2540x = this.f6100m;
                handlerC2540x.sendMessage(handlerC2540x.obtainMessage(100, -1, -1));
            }
        }
        f6076x.delete(this.f6109v);
        C1935c.m10699c("CSJ_VIDEO_MEDIA", "onPrepared:" + this.f6087K + " " + this.f6107t);
        if (!this.f6087K && !this.f6107t) {
            m10466z();
            this.f6107t = true;
        }
        for (WeakReference<InterfaceC1919a.a> weakReference : this.f6112z) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().mo10516b(this);
            }
        }
    }

    /* renamed from: z */
    private void m10466z() {
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.f6106s;
        for (WeakReference<InterfaceC1919a.a> weakReference : this.f6112z) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().mo10512a(this, elapsedRealtime);
            }
        }
        this.f6092e = true;
    }

    /* renamed from: A */
    private void m10422A() {
        HandlerC2540x handlerC2540x = this.f6100m;
        if (handlerC2540x != null) {
            handlerC2540x.post(new Runnable() { // from class: com.bykv.vk.openvk.component.video.a.d.d.7
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        C1916d.this.f6093f.mo10407g();
                        C1916d.this.f6098k = 207;
                        C1916d.this.f6084H = false;
                    } catch (Throwable th) {
                        C1935c.m10691a("CSJ_VIDEO_MEDIA", "pauseBeforePlayIfNeed error: ", th);
                    }
                }
            });
        }
    }

    @Override // com.bykv.p106vk.openvk.component.video.p107a.p119d.InterfaceC1915c.f
    /* renamed from: c */
    public void mo10420c(InterfaceC1915c interfaceC1915c) {
        for (WeakReference<InterfaceC1919a.a> weakReference : this.f6112z) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().mo10515a((InterfaceC1919a) this, true);
            }
        }
    }

    /* renamed from: a */
    private void m10435a(Runnable runnable) {
        try {
            C1935c.m10690a("CSJ_VIDEO_MEDIA", "enqueueAction()");
            if (this.f6108u == null) {
                this.f6108u = new ArrayList<>();
            }
            this.f6108u.add(runnable);
        } catch (Throwable th) {
            C1935c.m10699c("CSJ_VIDEO_MEDIA", th.getMessage());
        }
    }

    /* renamed from: B */
    private void m10423B() {
        if (this.f6096i) {
            return;
        }
        this.f6096i = true;
        Iterator it = new ArrayList(this.f6108u).iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.f6108u.clear();
        this.f6096i = false;
    }

    /* renamed from: C */
    private void m10424C() {
        ArrayList<Runnable> arrayList = this.f6108u;
        boolean z = arrayList == null || arrayList.isEmpty();
        C1935c.m10690a("CSJ_VIDEO_MEDIA", "isPendingAction:" + z);
        if (z) {
            return;
        }
        m10423B();
    }

    /* renamed from: D */
    private void m10425D() {
        ArrayList<Runnable> arrayList = this.f6108u;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        this.f6108u.clear();
    }

    /* renamed from: b */
    private void m10443b(Runnable runnable) {
        if (runnable == null || mo10485h()) {
            return;
        }
        if (!this.f6097j) {
            runnable.run();
        } else {
            m10435a(runnable);
        }
    }

    /* renamed from: b */
    public void m10478b(final boolean z) {
        if (mo10485h()) {
            return;
        }
        HandlerC2540x handlerC2540x = this.f6100m;
        if (handlerC2540x == null) {
            C1935c.m10695b("CSJ_VIDEO_MEDIA", "quietPlay set opHandler is null");
        } else {
            handlerC2540x.post(new Runnable() { // from class: com.bykv.vk.openvk.component.video.a.d.d.8
                @Override // java.lang.Runnable
                public void run() {
                    if (C1916d.this.mo10485h() || C1916d.this.f6093f == null) {
                        return;
                    }
                    try {
                        C1916d.this.f6078B = z;
                        C1916d.this.f6093f.mo10404d(z);
                    } catch (Throwable th) {
                        C1935c.m10691a("CSJ_VIDEO_MEDIA", "setQuietPlay error: ", th);
                    }
                }
            });
        }
    }

    /* renamed from: n */
    public long m10491n() {
        if (Build.VERSION.SDK_INT >= 23) {
            if (this.f6101n) {
                long j2 = this.f6104q;
                if (j2 > 0) {
                    return this.f6102o + j2;
                }
            }
            return this.f6102o;
        }
        return this.f6086J;
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.InterfaceC1919a
    /* renamed from: d */
    public int mo10481d() {
        if (this.f6093f == null || mo10485h()) {
            return 0;
        }
        return this.f6093f.mo10413m();
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.InterfaceC1919a
    /* renamed from: e */
    public int mo10482e() {
        if (this.f6093f == null || mo10485h()) {
            return 0;
        }
        return this.f6093f.mo10414n();
    }

    /* renamed from: o */
    public int m10492o() {
        return this.f6090c;
    }

    @Override // com.bykv.p106vk.openvk.component.video.p107a.p119d.InterfaceC1915c.g
    /* renamed from: a */
    public void mo10421a(InterfaceC1915c interfaceC1915c, int i2, int i3, int i4, int i5) {
        for (WeakReference<InterfaceC1919a.a> weakReference : this.f6112z) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().mo10510a((InterfaceC1919a) this, i2, i3);
            }
        }
    }

    /* renamed from: p */
    public long mo10493p() {
        long j2 = this.f6105r;
        if (j2 != 0) {
            return j2;
        }
        if (this.f6098k == 206 || this.f6098k == 207) {
            try {
                this.f6105r = this.f6093f.mo10410j();
            } catch (Throwable unused) {
            }
        }
        return this.f6105r;
    }

    /* renamed from: q */
    public long mo10494q() {
        if (mo10485h()) {
            return 0L;
        }
        if (this.f6098k == 206 || this.f6098k == 207) {
            try {
                return this.f6093f.mo10409i();
            } catch (Throwable unused) {
            }
        }
        return 0L;
    }

    /* renamed from: a */
    public void mo10472a(InterfaceC1919a.a aVar) {
        if (aVar == null) {
            return;
        }
        for (WeakReference<InterfaceC1919a.a> weakReference : this.f6112z) {
            if (weakReference != null && weakReference.get() == aVar) {
                return;
            }
        }
        this.f6112z.add(new WeakReference<>(aVar));
    }

    /* renamed from: a */
    public void m10467a(int i2) {
        if (mo10485h()) {
            return;
        }
        this.f6079C = i2;
    }

    /* renamed from: r */
    public SurfaceHolder m10495r() {
        return this.f6089b;
    }

    /* renamed from: s */
    public SurfaceTexture m10496s() {
        return this.f6088a;
    }

    /* renamed from: b */
    public void m10477b(int i2) {
        this.f6091d = i2;
    }
}
