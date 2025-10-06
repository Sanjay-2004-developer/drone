package com.bytedance.sdk.component.p179d.p182c;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.widget.ImageView;
import com.bytedance.sdk.component.p179d.EnumC2413t;
import com.bytedance.sdk.component.p179d.EnumC2414u;
import com.bytedance.sdk.component.p179d.InterfaceC2353b;
import com.bytedance.sdk.component.p179d.InterfaceC2400g;
import com.bytedance.sdk.component.p179d.InterfaceC2401h;
import com.bytedance.sdk.component.p179d.InterfaceC2402i;
import com.bytedance.sdk.component.p179d.InterfaceC2403j;
import com.bytedance.sdk.component.p179d.InterfaceC2404k;
import com.bytedance.sdk.component.p179d.InterfaceC2408o;
import com.bytedance.sdk.component.p179d.InterfaceC2412s;
import com.bytedance.sdk.component.p179d.p182c.p183a.C2361a;
import com.bytedance.sdk.component.p179d.p188d.C2387c;
import com.bytedance.sdk.component.p179d.p188d.C2392h;
import com.bytedance.sdk.component.p179d.p188d.InterfaceC2393i;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.Queue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;

/* compiled from: ImageRequest.java */
/* renamed from: com.bytedance.sdk.component.d.c.c */
/* loaded from: classes2.dex */
public class C2375c implements InterfaceC2402i {

    /* renamed from: A */
    private int f8135A;

    /* renamed from: B */
    private boolean f8136B;

    /* renamed from: C */
    private ExecutorService f8137C;

    /* renamed from: D */
    private boolean f8138D;

    /* renamed from: a */
    Future<?> f8139a;

    /* renamed from: b */
    private String f8140b;

    /* renamed from: c */
    private String f8141c;

    /* renamed from: d */
    private String f8142d;

    /* renamed from: e */
    private InterfaceC2408o f8143e;

    /* renamed from: f */
    private ImageView.ScaleType f8144f;

    /* renamed from: g */
    private Bitmap.Config f8145g;

    /* renamed from: h */
    private int f8146h;

    /* renamed from: i */
    private int f8147i;

    /* renamed from: j */
    private InterfaceC2401h f8148j;

    /* renamed from: k */
    private EnumC2414u f8149k;

    /* renamed from: l */
    private WeakReference<ImageView> f8150l;

    /* renamed from: m */
    private volatile boolean f8151m;

    /* renamed from: n */
    private boolean f8152n;

    /* renamed from: o */
    private boolean f8153o;

    /* renamed from: p */
    private InterfaceC2412s f8154p;

    /* renamed from: q */
    private EnumC2413t f8155q;

    /* renamed from: r */
    private Queue<InterfaceC2393i> f8156r;

    /* renamed from: s */
    private final Handler f8157s;

    /* renamed from: t */
    private boolean f8158t;

    /* renamed from: u */
    private InterfaceC2400g f8159u;

    /* renamed from: v */
    private int f8160v;

    /* renamed from: w */
    private C2381f f8161w;

    /* renamed from: x */
    private C2360a f8162x;

    /* renamed from: y */
    private InterfaceC2353b f8163y;

    /* renamed from: z */
    private int f8164z;

    private C2375c(b bVar) {
        this.f8156r = new LinkedBlockingQueue();
        this.f8157s = new Handler(Looper.getMainLooper());
        this.f8158t = true;
        this.f8140b = bVar.f8180d;
        this.f8143e = new a(bVar.f8177a);
        this.f8150l = new WeakReference<>(bVar.f8178b);
        this.f8144f = bVar.f8181e;
        this.f8145g = bVar.f8182f;
        this.f8146h = bVar.f8183g;
        this.f8147i = bVar.f8184h;
        this.f8149k = bVar.f8185i == null ? EnumC2414u.AUTO : bVar.f8185i;
        this.f8155q = bVar.f8186j == null ? EnumC2413t.MAIN : bVar.f8186j;
        this.f8154p = bVar.f8187k;
        this.f8163y = m12597a(bVar);
        if (!TextUtils.isEmpty(bVar.f8179c)) {
            m12619b(bVar.f8179c);
            m12615a(bVar.f8179c);
        }
        this.f8152n = bVar.f8188l;
        this.f8153o = bVar.f8189m;
        this.f8161w = bVar.f8192p;
        this.f8148j = bVar.f8193q;
        this.f8135A = bVar.f8195s;
        this.f8164z = bVar.f8194r;
        this.f8137C = bVar.f8197u;
        this.f8136B = bVar.f8196t;
        this.f8138D = bVar.f8198v;
        this.f8156r.add(new C2387c());
    }

    /* renamed from: a */
    private InterfaceC2353b m12597a(b bVar) {
        if (bVar.f8191o != null) {
            return bVar.f8191o;
        }
        if (!TextUtils.isEmpty(bVar.f8190n)) {
            return C2361a.m12515a(new File(bVar.f8190n));
        }
        return C2361a.m12517g();
    }

    /* renamed from: g */
    public int m12624g() {
        return this.f8164z;
    }

    /* renamed from: h */
    public int m12625h() {
        return this.f8135A;
    }

    @Override // com.bytedance.sdk.component.p179d.InterfaceC2402i
    /* renamed from: a */
    public String mo12611a() {
        return this.f8140b;
    }

    /* renamed from: i */
    public InterfaceC2408o m12626i() {
        return this.f8143e;
    }

    /* renamed from: j */
    public String m12627j() {
        return this.f8142d;
    }

    /* renamed from: a */
    public void m12615a(String str) {
        this.f8142d = str;
    }

    @Override // com.bytedance.sdk.component.p179d.InterfaceC2402i
    /* renamed from: e */
    public String mo12622e() {
        return this.f8141c;
    }

    @Override // com.bytedance.sdk.component.p179d.InterfaceC2402i
    /* renamed from: f */
    public Bitmap.Config mo12623f() {
        return this.f8145g;
    }

    /* renamed from: b */
    public void m12619b(String str) {
        WeakReference<ImageView> weakReference = this.f8150l;
        if (weakReference != null && weakReference.get() != null) {
            this.f8150l.get().setTag(1094453505, str);
        }
        this.f8141c = str;
    }

    @Override // com.bytedance.sdk.component.p179d.InterfaceC2402i
    /* renamed from: d */
    public ImageView.ScaleType mo12621d() {
        return this.f8144f;
    }

    /* renamed from: k */
    public Bitmap.Config m12628k() {
        return this.f8145g;
    }

    @Override // com.bytedance.sdk.component.p179d.InterfaceC2402i
    /* renamed from: b */
    public int mo12618b() {
        return this.f8146h;
    }

    @Override // com.bytedance.sdk.component.p179d.InterfaceC2402i
    /* renamed from: c */
    public int mo12620c() {
        return this.f8147i;
    }

    /* renamed from: l */
    public EnumC2414u m12629l() {
        return this.f8149k;
    }

    /* renamed from: m */
    public boolean m12630m() {
        return this.f8152n;
    }

    /* renamed from: n */
    public boolean m12631n() {
        return this.f8153o;
    }

    /* renamed from: a */
    public void m12616a(boolean z) {
        this.f8158t = z;
    }

    /* renamed from: o */
    public boolean m12632o() {
        return this.f8158t;
    }

    /* renamed from: p */
    public InterfaceC2400g m12633p() {
        return this.f8159u;
    }

    /* renamed from: a */
    public void m12614a(InterfaceC2400g interfaceC2400g) {
        this.f8159u = interfaceC2400g;
    }

    /* renamed from: q */
    public int m12634q() {
        return this.f8160v;
    }

    /* renamed from: a */
    public void m12612a(int i2) {
        this.f8160v = i2;
    }

    /* renamed from: r */
    public C2360a m12635r() {
        return this.f8162x;
    }

    /* renamed from: a */
    public void m12613a(C2360a c2360a) {
        this.f8162x = c2360a;
    }

    /* renamed from: s */
    public C2381f m12636s() {
        return this.f8161w;
    }

    /* renamed from: t */
    public InterfaceC2353b m12637t() {
        return this.f8163y;
    }

    /* renamed from: a */
    public boolean m12617a(InterfaceC2393i interfaceC2393i) {
        if (this.f8151m) {
            return false;
        }
        return this.f8156r.add(interfaceC2393i);
    }

    /* renamed from: u */
    public boolean m12638u() {
        return this.f8136B;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w */
    public InterfaceC2402i m12610w() {
        C2381f c2381f;
        try {
            c2381f = this.f8161w;
        } catch (Exception e2) {
            Log.e("ImageRequest", e2.getMessage());
        }
        if (c2381f == null) {
            InterfaceC2408o interfaceC2408o = this.f8143e;
            if (interfaceC2408o != null) {
                interfaceC2408o.mo12075a(1005, "not init !", null);
            }
            return this;
        }
        if (this.f8137C == null) {
            this.f8137C = c2381f.m12733f();
        }
        Runnable runnable = new Runnable() { // from class: com.bytedance.sdk.component.d.c.c.1
            @Override // java.lang.Runnable
            public void run() {
                InterfaceC2393i interfaceC2393i;
                while (!C2375c.this.f8151m && (interfaceC2393i = (InterfaceC2393i) C2375c.this.f8156r.poll()) != null) {
                    try {
                        if (C2375c.this.f8154p != null) {
                            C2375c.this.f8154p.mo12749a(interfaceC2393i.mo12738a(), C2375c.this);
                        }
                        interfaceC2393i.mo12739a(C2375c.this);
                        if (C2375c.this.f8154p != null) {
                            C2375c.this.f8154p.mo12750b(interfaceC2393i.mo12738a(), C2375c.this);
                        }
                    } catch (Throwable th) {
                        C2375c.this.m12598a(2000, th.getMessage(), th);
                        if (C2375c.this.f8154p != null) {
                            C2375c.this.f8154p.mo12750b("exception", C2375c.this);
                            return;
                        }
                        return;
                    }
                }
                if (C2375c.this.f8151m) {
                    C2375c.this.m12598a(1003, "canceled", null);
                }
            }
        };
        if (this.f8138D) {
            runnable.run();
        } else {
            ExecutorService executorService = this.f8137C;
            if (executorService != null) {
                this.f8139a = executorService.submit(runnable);
            }
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m12598a(int i2, String str, Throwable th) {
        new C2392h(i2, str, th).mo12739a(this);
        this.f8156r.clear();
    }

    /* renamed from: v */
    public String m12639v() {
        return mo12622e() + m12629l();
    }

    /* compiled from: ImageRequest.java */
    /* renamed from: com.bytedance.sdk.component.d.c.c$b */
    public static class b implements InterfaceC2403j {

        /* renamed from: a */
        private InterfaceC2408o f8177a;

        /* renamed from: b */
        private ImageView f8178b;

        /* renamed from: c */
        private String f8179c;

        /* renamed from: d */
        private String f8180d;

        /* renamed from: e */
        private ImageView.ScaleType f8181e;

        /* renamed from: f */
        private Bitmap.Config f8182f;

        /* renamed from: g */
        private int f8183g;

        /* renamed from: h */
        private int f8184h;

        /* renamed from: i */
        private EnumC2414u f8185i;

        /* renamed from: j */
        private EnumC2413t f8186j;

        /* renamed from: k */
        private InterfaceC2412s f8187k;

        /* renamed from: l */
        private boolean f8188l;

        /* renamed from: m */
        private boolean f8189m;

        /* renamed from: n */
        private String f8190n;

        /* renamed from: o */
        private InterfaceC2353b f8191o;

        /* renamed from: p */
        private C2381f f8192p;

        /* renamed from: q */
        private InterfaceC2401h f8193q;

        /* renamed from: r */
        private int f8194r;

        /* renamed from: s */
        private int f8195s;

        /* renamed from: t */
        private boolean f8196t;

        /* renamed from: u */
        private ExecutorService f8197u;

        /* renamed from: v */
        private boolean f8198v;

        public b(C2381f c2381f) {
            this.f8192p = c2381f;
        }

        /* renamed from: c */
        public InterfaceC2403j m12681c(String str) {
            this.f8180d = str;
            return this;
        }

        @Override // com.bytedance.sdk.component.p179d.InterfaceC2403j
        /* renamed from: a */
        public InterfaceC2403j mo12676a(String str) {
            this.f8179c = str;
            return this;
        }

        @Override // com.bytedance.sdk.component.p179d.InterfaceC2403j
        /* renamed from: a */
        public InterfaceC2403j mo12672a(ImageView.ScaleType scaleType) {
            this.f8181e = scaleType;
            return this;
        }

        @Override // com.bytedance.sdk.component.p179d.InterfaceC2403j
        /* renamed from: a */
        public InterfaceC2403j mo12671a(Bitmap.Config config) {
            this.f8182f = config;
            return this;
        }

        @Override // com.bytedance.sdk.component.p179d.InterfaceC2403j
        /* renamed from: a */
        public InterfaceC2403j mo12670a(int i2) {
            this.f8183g = i2;
            return this;
        }

        @Override // com.bytedance.sdk.component.p179d.InterfaceC2403j
        /* renamed from: b */
        public InterfaceC2403j mo12678b(int i2) {
            this.f8184h = i2;
            return this;
        }

        @Override // com.bytedance.sdk.component.p179d.InterfaceC2403j
        /* renamed from: a */
        public InterfaceC2403j mo12675a(EnumC2414u enumC2414u) {
            this.f8185i = enumC2414u;
            return this;
        }

        @Override // com.bytedance.sdk.component.p179d.InterfaceC2403j
        /* renamed from: a */
        public InterfaceC2403j mo12674a(InterfaceC2412s interfaceC2412s) {
            this.f8187k = interfaceC2412s;
            return this;
        }

        @Override // com.bytedance.sdk.component.p179d.InterfaceC2403j
        /* renamed from: a */
        public InterfaceC2403j mo12677a(boolean z) {
            this.f8189m = z;
            return this;
        }

        @Override // com.bytedance.sdk.component.p179d.InterfaceC2403j
        /* renamed from: b */
        public InterfaceC2403j mo12679b(String str) {
            this.f8190n = str;
            return this;
        }

        @Override // com.bytedance.sdk.component.p179d.InterfaceC2403j
        /* renamed from: a */
        public InterfaceC2402i mo12669a(InterfaceC2408o interfaceC2408o, EnumC2413t enumC2413t) {
            this.f8186j = enumC2413t;
            return mo12668a(interfaceC2408o);
        }

        @Override // com.bytedance.sdk.component.p179d.InterfaceC2403j
        /* renamed from: a */
        public InterfaceC2402i mo12668a(InterfaceC2408o interfaceC2408o) {
            this.f8177a = interfaceC2408o;
            return new C2375c(this).m12610w();
        }

        @Override // com.bytedance.sdk.component.p179d.InterfaceC2403j
        /* renamed from: a */
        public InterfaceC2402i mo12667a(ImageView imageView) {
            this.f8178b = imageView;
            return new C2375c(this).m12610w();
        }

        @Override // com.bytedance.sdk.component.p179d.InterfaceC2403j
        /* renamed from: a */
        public InterfaceC2403j mo12673a(InterfaceC2401h interfaceC2401h) {
            this.f8193q = interfaceC2401h;
            return this;
        }

        @Override // com.bytedance.sdk.component.p179d.InterfaceC2403j
        /* renamed from: c */
        public InterfaceC2403j mo12680c(int i2) {
            this.f8194r = i2;
            return this;
        }

        @Override // com.bytedance.sdk.component.p179d.InterfaceC2403j
        /* renamed from: d */
        public InterfaceC2403j mo12682d(int i2) {
            this.f8195s = i2;
            return this;
        }
    }

    /* compiled from: ImageRequest.java */
    /* renamed from: com.bytedance.sdk.component.d.c.c$a */
    private class a implements InterfaceC2408o {

        /* renamed from: b */
        private InterfaceC2408o f8167b;

        public a(InterfaceC2408o interfaceC2408o) {
            this.f8167b = interfaceC2408o;
        }

        @Override // com.bytedance.sdk.component.p179d.InterfaceC2408o
        /* renamed from: a */
        public void mo12076a(final InterfaceC2404k interfaceC2404k) {
            final ImageView imageView = (ImageView) C2375c.this.f8150l.get();
            if (imageView != null && C2375c.this.f8149k != EnumC2414u.RAW && m12643a(imageView) && (interfaceC2404k.mo12690b() instanceof Bitmap)) {
                final Bitmap bitmap = (Bitmap) interfaceC2404k.mo12690b();
                C2375c.this.f8157s.post(new Runnable() { // from class: com.bytedance.sdk.component.d.c.c.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        imageView.setImageBitmap(bitmap);
                    }
                });
            }
            try {
                if (C2375c.this.f8148j != null && (interfaceC2404k.mo12690b() instanceof Bitmap)) {
                    InterfaceC2401h interfaceC2401h = C2375c.this.f8148j;
                    Bitmap bitmap2 = (Bitmap) interfaceC2404k.mo12690b();
                    Bitmap bitmap3 = bitmap2;
                    Bitmap mo12077a = interfaceC2401h.mo12077a(bitmap2);
                    if (mo12077a != null) {
                        interfaceC2404k.mo12689a(mo12077a);
                    }
                }
            } catch (Throwable unused) {
            }
            if (C2375c.this.f8155q == EnumC2413t.MAIN) {
                C2375c.this.f8157s.postAtFrontOfQueue(new Runnable() { // from class: com.bytedance.sdk.component.d.c.c.a.2
                    @Override // java.lang.Runnable
                    public void run() {
                        if (a.this.f8167b != null) {
                            a.this.f8167b.mo12076a(interfaceC2404k);
                        }
                    }
                });
                return;
            }
            InterfaceC2408o interfaceC2408o = this.f8167b;
            if (interfaceC2408o != null) {
                interfaceC2408o.mo12076a(interfaceC2404k);
            }
        }

        /* renamed from: a */
        private boolean m12643a(ImageView imageView) {
            Object tag;
            return (imageView == null || (tag = imageView.getTag(1094453505)) == null || !tag.equals(C2375c.this.f8141c)) ? false : true;
        }

        @Override // com.bytedance.sdk.component.p179d.InterfaceC2408o
        /* renamed from: a */
        public void mo12075a(final int i2, final String str, final Throwable th) {
            if (C2375c.this.f8155q == EnumC2413t.MAIN) {
                C2375c.this.f8157s.post(new Runnable() { // from class: com.bytedance.sdk.component.d.c.c.a.3
                    @Override // java.lang.Runnable
                    public void run() {
                        if (a.this.f8167b != null) {
                            a.this.f8167b.mo12075a(i2, str, th);
                        }
                    }
                });
                return;
            }
            InterfaceC2408o interfaceC2408o = this.f8167b;
            if (interfaceC2408o != null) {
                interfaceC2408o.mo12075a(i2, str, th);
            }
        }
    }
}
