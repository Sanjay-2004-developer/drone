package com.bytedance.sdk.component.d.c;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.widget.ImageView;
import com.bytedance.sdk.component.d.i;
import com.bytedance.sdk.component.d.j;
import com.bytedance.sdk.component.d.k;
import com.bytedance.sdk.component.d.o;
import com.bytedance.sdk.component.d.s;
import com.bytedance.sdk.component.d.t;
import com.bytedance.sdk.component.d.u;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.Queue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;

/* compiled from: ImageRequest.java */
/* loaded from: classes2.dex */
public class c implements i {
    private int A;
    private boolean B;
    private ExecutorService C;
    private boolean D;

    /* renamed from: a, reason: collision with root package name */
    Future<?> f3493a;

    /* renamed from: b, reason: collision with root package name */
    private String f3494b;

    /* renamed from: c, reason: collision with root package name */
    private String f3495c;

    /* renamed from: d, reason: collision with root package name */
    private String f3496d;

    /* renamed from: e, reason: collision with root package name */
    private o f3497e;

    /* renamed from: f, reason: collision with root package name */
    private ImageView.ScaleType f3498f;

    /* renamed from: g, reason: collision with root package name */
    private Bitmap.Config f3499g;

    /* renamed from: h, reason: collision with root package name */
    private int f3500h;

    /* renamed from: i, reason: collision with root package name */
    private int f3501i;

    /* renamed from: j, reason: collision with root package name */
    private com.bytedance.sdk.component.d.h f3502j;

    /* renamed from: k, reason: collision with root package name */
    private u f3503k;

    /* renamed from: l, reason: collision with root package name */
    private WeakReference<ImageView> f3504l;

    /* renamed from: m, reason: collision with root package name */
    private volatile boolean f3505m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f3506n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f3507o;

    /* renamed from: p, reason: collision with root package name */
    private s f3508p;

    /* renamed from: q, reason: collision with root package name */
    private t f3509q;

    /* renamed from: r, reason: collision with root package name */
    private Queue<com.bytedance.sdk.component.d.d.i> f3510r;

    /* renamed from: s, reason: collision with root package name */
    private final Handler f3511s;
    private boolean t;
    private com.bytedance.sdk.component.d.g u;
    private int v;
    private f w;
    private com.bytedance.sdk.component.d.c.a x;
    private com.bytedance.sdk.component.d.b y;
    private int z;

    private c(b bVar) {
        this.f3510r = new LinkedBlockingQueue();
        this.f3511s = new Handler(Looper.getMainLooper());
        this.t = true;
        this.f3494b = bVar.f3527d;
        this.f3497e = new a(bVar.f3524a);
        this.f3504l = new WeakReference<>(bVar.f3525b);
        this.f3498f = bVar.f3528e;
        this.f3499g = bVar.f3529f;
        this.f3500h = bVar.f3530g;
        this.f3501i = bVar.f3531h;
        this.f3503k = bVar.f3532i == null ? u.AUTO : bVar.f3532i;
        this.f3509q = bVar.f3533j == null ? t.MAIN : bVar.f3533j;
        this.f3508p = bVar.f3534k;
        this.y = a(bVar);
        if (!TextUtils.isEmpty(bVar.f3526c)) {
            b(bVar.f3526c);
            a(bVar.f3526c);
        }
        this.f3506n = bVar.f3535l;
        this.f3507o = bVar.f3536m;
        this.w = bVar.f3539p;
        this.f3502j = bVar.f3540q;
        this.A = bVar.f3542s;
        this.z = bVar.f3541r;
        this.C = bVar.u;
        this.B = bVar.t;
        this.D = bVar.v;
        this.f3510r.add(new com.bytedance.sdk.component.d.d.c());
    }

    private com.bytedance.sdk.component.d.b a(b bVar) {
        if (bVar.f3538o != null) {
            return bVar.f3538o;
        }
        if (!TextUtils.isEmpty(bVar.f3537n)) {
            return com.bytedance.sdk.component.d.c.a.a.a(new File(bVar.f3537n));
        }
        return com.bytedance.sdk.component.d.c.a.a.g();
    }

    public int g() {
        return this.z;
    }

    public int h() {
        return this.A;
    }

    @Override // com.bytedance.sdk.component.d.i
    public String a() {
        return this.f3494b;
    }

    public o i() {
        return this.f3497e;
    }

    public String j() {
        return this.f3496d;
    }

    public void a(String str) {
        this.f3496d = str;
    }

    @Override // com.bytedance.sdk.component.d.i
    public String e() {
        return this.f3495c;
    }

    @Override // com.bytedance.sdk.component.d.i
    public Bitmap.Config f() {
        return this.f3499g;
    }

    public void b(String str) {
        WeakReference<ImageView> weakReference = this.f3504l;
        if (weakReference != null && weakReference.get() != null) {
            this.f3504l.get().setTag(1094453505, str);
        }
        this.f3495c = str;
    }

    @Override // com.bytedance.sdk.component.d.i
    public ImageView.ScaleType d() {
        return this.f3498f;
    }

    public Bitmap.Config k() {
        return this.f3499g;
    }

    @Override // com.bytedance.sdk.component.d.i
    public int b() {
        return this.f3500h;
    }

    @Override // com.bytedance.sdk.component.d.i
    public int c() {
        return this.f3501i;
    }

    public u l() {
        return this.f3503k;
    }

    public boolean m() {
        return this.f3506n;
    }

    public boolean n() {
        return this.f3507o;
    }

    public void a(boolean z) {
        this.t = z;
    }

    public boolean o() {
        return this.t;
    }

    public com.bytedance.sdk.component.d.g p() {
        return this.u;
    }

    public void a(com.bytedance.sdk.component.d.g gVar) {
        this.u = gVar;
    }

    public int q() {
        return this.v;
    }

    public void a(int i2) {
        this.v = i2;
    }

    public com.bytedance.sdk.component.d.c.a r() {
        return this.x;
    }

    public void a(com.bytedance.sdk.component.d.c.a aVar) {
        this.x = aVar;
    }

    public f s() {
        return this.w;
    }

    public com.bytedance.sdk.component.d.b t() {
        return this.y;
    }

    public boolean a(com.bytedance.sdk.component.d.d.i iVar) {
        if (this.f3505m) {
            return false;
        }
        return this.f3510r.add(iVar);
    }

    public boolean u() {
        return this.B;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public i w() {
        f fVar;
        try {
            fVar = this.w;
        } catch (Exception e2) {
            Log.e("ImageRequest", e2.getMessage());
        }
        if (fVar == null) {
            o oVar = this.f3497e;
            if (oVar != null) {
                oVar.a(1005, "not init !", null);
            }
            return this;
        }
        if (this.C == null) {
            this.C = fVar.f();
        }
        Runnable runnable = new Runnable() { // from class: com.bytedance.sdk.component.d.c.c.1
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.component.d.d.i iVar;
                while (!c.this.f3505m && (iVar = (com.bytedance.sdk.component.d.d.i) c.this.f3510r.poll()) != null) {
                    try {
                        if (c.this.f3508p != null) {
                            c.this.f3508p.a(iVar.a(), c.this);
                        }
                        iVar.a(c.this);
                        if (c.this.f3508p != null) {
                            c.this.f3508p.b(iVar.a(), c.this);
                        }
                    } catch (Throwable th) {
                        c.this.a(2000, th.getMessage(), th);
                        if (c.this.f3508p != null) {
                            c.this.f3508p.b("exception", c.this);
                            return;
                        }
                        return;
                    }
                }
                if (c.this.f3505m) {
                    c.this.a(1003, "canceled", null);
                }
            }
        };
        if (this.D) {
            runnable.run();
        } else {
            ExecutorService executorService = this.C;
            if (executorService != null) {
                this.f3493a = executorService.submit(runnable);
            }
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i2, String str, Throwable th) {
        new com.bytedance.sdk.component.d.d.h(i2, str, th).a(this);
        this.f3510r.clear();
    }

    public String v() {
        return e() + l();
    }

    /* compiled from: ImageRequest.java */
    public static class b implements j {

        /* renamed from: a, reason: collision with root package name */
        private o f3524a;

        /* renamed from: b, reason: collision with root package name */
        private ImageView f3525b;

        /* renamed from: c, reason: collision with root package name */
        private String f3526c;

        /* renamed from: d, reason: collision with root package name */
        private String f3527d;

        /* renamed from: e, reason: collision with root package name */
        private ImageView.ScaleType f3528e;

        /* renamed from: f, reason: collision with root package name */
        private Bitmap.Config f3529f;

        /* renamed from: g, reason: collision with root package name */
        private int f3530g;

        /* renamed from: h, reason: collision with root package name */
        private int f3531h;

        /* renamed from: i, reason: collision with root package name */
        private u f3532i;

        /* renamed from: j, reason: collision with root package name */
        private t f3533j;

        /* renamed from: k, reason: collision with root package name */
        private s f3534k;

        /* renamed from: l, reason: collision with root package name */
        private boolean f3535l;

        /* renamed from: m, reason: collision with root package name */
        private boolean f3536m;

        /* renamed from: n, reason: collision with root package name */
        private String f3537n;

        /* renamed from: o, reason: collision with root package name */
        private com.bytedance.sdk.component.d.b f3538o;

        /* renamed from: p, reason: collision with root package name */
        private f f3539p;

        /* renamed from: q, reason: collision with root package name */
        private com.bytedance.sdk.component.d.h f3540q;

        /* renamed from: r, reason: collision with root package name */
        private int f3541r;

        /* renamed from: s, reason: collision with root package name */
        private int f3542s;
        private boolean t;
        private ExecutorService u;
        private boolean v;

        public b(f fVar) {
            this.f3539p = fVar;
        }

        public j c(String str) {
            this.f3527d = str;
            return this;
        }

        @Override // com.bytedance.sdk.component.d.j
        public j a(String str) {
            this.f3526c = str;
            return this;
        }

        @Override // com.bytedance.sdk.component.d.j
        public j a(ImageView.ScaleType scaleType) {
            this.f3528e = scaleType;
            return this;
        }

        @Override // com.bytedance.sdk.component.d.j
        public j a(Bitmap.Config config) {
            this.f3529f = config;
            return this;
        }

        @Override // com.bytedance.sdk.component.d.j
        public j a(int i2) {
            this.f3530g = i2;
            return this;
        }

        @Override // com.bytedance.sdk.component.d.j
        public j b(int i2) {
            this.f3531h = i2;
            return this;
        }

        @Override // com.bytedance.sdk.component.d.j
        public j a(u uVar) {
            this.f3532i = uVar;
            return this;
        }

        @Override // com.bytedance.sdk.component.d.j
        public j a(s sVar) {
            this.f3534k = sVar;
            return this;
        }

        @Override // com.bytedance.sdk.component.d.j
        public j a(boolean z) {
            this.f3536m = z;
            return this;
        }

        @Override // com.bytedance.sdk.component.d.j
        public j b(String str) {
            this.f3537n = str;
            return this;
        }

        @Override // com.bytedance.sdk.component.d.j
        public i a(o oVar, t tVar) {
            this.f3533j = tVar;
            return a(oVar);
        }

        @Override // com.bytedance.sdk.component.d.j
        public i a(o oVar) {
            this.f3524a = oVar;
            return new c(this).w();
        }

        @Override // com.bytedance.sdk.component.d.j
        public i a(ImageView imageView) {
            this.f3525b = imageView;
            return new c(this).w();
        }

        @Override // com.bytedance.sdk.component.d.j
        public j a(com.bytedance.sdk.component.d.h hVar) {
            this.f3540q = hVar;
            return this;
        }

        @Override // com.bytedance.sdk.component.d.j
        public j c(int i2) {
            this.f3541r = i2;
            return this;
        }

        @Override // com.bytedance.sdk.component.d.j
        public j d(int i2) {
            this.f3542s = i2;
            return this;
        }
    }

    /* compiled from: ImageRequest.java */
    private class a implements o {

        /* renamed from: b, reason: collision with root package name */
        private o f3514b;

        public a(o oVar) {
            this.f3514b = oVar;
        }

        @Override // com.bytedance.sdk.component.d.o
        public void a(final k kVar) {
            final ImageView imageView = (ImageView) c.this.f3504l.get();
            if (imageView != null && c.this.f3503k != u.RAW && a(imageView) && (kVar.b() instanceof Bitmap)) {
                final Bitmap bitmap = (Bitmap) kVar.b();
                c.this.f3511s.post(new Runnable() { // from class: com.bytedance.sdk.component.d.c.c.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        imageView.setImageBitmap(bitmap);
                    }
                });
            }
            try {
                if (c.this.f3502j != null && (kVar.b() instanceof Bitmap)) {
                    com.bytedance.sdk.component.d.h hVar = c.this.f3502j;
                    Bitmap bitmap2 = (Bitmap) kVar.b();
                    Bitmap bitmap3 = bitmap2;
                    Bitmap a2 = hVar.a(bitmap2);
                    if (a2 != null) {
                        kVar.a(a2);
                    }
                }
            } catch (Throwable unused) {
            }
            if (c.this.f3509q == t.MAIN) {
                c.this.f3511s.postAtFrontOfQueue(new Runnable() { // from class: com.bytedance.sdk.component.d.c.c.a.2
                    @Override // java.lang.Runnable
                    public void run() {
                        if (a.this.f3514b != null) {
                            a.this.f3514b.a(kVar);
                        }
                    }
                });
                return;
            }
            o oVar = this.f3514b;
            if (oVar != null) {
                oVar.a(kVar);
            }
        }

        private boolean a(ImageView imageView) {
            Object tag;
            return (imageView == null || (tag = imageView.getTag(1094453505)) == null || !tag.equals(c.this.f3495c)) ? false : true;
        }

        @Override // com.bytedance.sdk.component.d.o
        public void a(final int i2, final String str, final Throwable th) {
            if (c.this.f3509q == t.MAIN) {
                c.this.f3511s.post(new Runnable() { // from class: com.bytedance.sdk.component.d.c.c.a.3
                    @Override // java.lang.Runnable
                    public void run() {
                        if (a.this.f3514b != null) {
                            a.this.f3514b.a(i2, str, th);
                        }
                    }
                });
                return;
            }
            o oVar = this.f3514b;
            if (oVar != null) {
                oVar.a(i2, str, th);
            }
        }
    }
}
