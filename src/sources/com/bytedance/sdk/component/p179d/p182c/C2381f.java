package com.bytedance.sdk.component.p179d.p182c;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.ImageView;
import com.bytedance.sdk.component.p179d.InterfaceC2353b;
import com.bytedance.sdk.component.p179d.InterfaceC2359c;
import com.bytedance.sdk.component.p179d.InterfaceC2384d;
import com.bytedance.sdk.component.p179d.InterfaceC2405l;
import com.bytedance.sdk.component.p179d.InterfaceC2406m;
import com.bytedance.sdk.component.p179d.InterfaceC2409p;
import com.bytedance.sdk.component.p179d.InterfaceC2410q;
import com.bytedance.sdk.component.p179d.InterfaceC2411r;
import com.bytedance.sdk.component.p179d.p180a.C2351b;
import com.bytedance.sdk.component.p179d.p180a.C2352c;
import com.bytedance.sdk.component.p179d.p181b.C2355b;
import com.bytedance.sdk.component.p179d.p182c.p183a.C2361a;
import com.bytedance.sdk.component.p179d.p182c.p183a.p184a.C2363b;
import com.bytedance.sdk.component.p179d.p182c.p183a.p185b.C2367a;
import com.bytedance.sdk.component.p179d.p182c.p183a.p185b.C2371e;
import com.bytedance.sdk.component.p179d.p182c.p186b.C2374a;
import java.io.File;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;

/* compiled from: LoadFactory.java */
/* renamed from: com.bytedance.sdk.component.d.c.f */
/* loaded from: classes2.dex */
public class C2381f {

    /* renamed from: b */
    private final InterfaceC2406m f8228b;

    /* renamed from: f */
    private InterfaceC2384d f8232f;

    /* renamed from: g */
    private InterfaceC2405l f8233g;

    /* renamed from: h */
    private ExecutorService f8234h;

    /* renamed from: i */
    private InterfaceC2409p f8235i;

    /* renamed from: a */
    private Map<String, List<C2375c>> f8227a = new ConcurrentHashMap();

    /* renamed from: c */
    private Map<String, InterfaceC2410q> f8229c = new HashMap();

    /* renamed from: d */
    private Map<String, InterfaceC2411r> f8230d = new HashMap();

    /* renamed from: e */
    private Map<String, InterfaceC2359c> f8231e = new HashMap();

    public C2381f(Context context, InterfaceC2406m interfaceC2406m) {
        this.f8228b = (InterfaceC2406m) C2383h.m12737a(interfaceC2406m);
        C2361a.m12516a(context, interfaceC2406m.mo12703h());
    }

    /* renamed from: a */
    public Collection<InterfaceC2410q> m12726a() {
        return this.f8229c.values();
    }

    /* renamed from: b */
    public Collection<InterfaceC2411r> m12728b() {
        return this.f8230d.values();
    }

    /* renamed from: c */
    public Collection<InterfaceC2359c> m12730c() {
        return this.f8231e.values();
    }

    /* renamed from: a */
    public InterfaceC2410q m12725a(InterfaceC2353b interfaceC2353b) {
        if (interfaceC2353b == null) {
            interfaceC2353b = C2361a.m12517g();
        }
        String file = interfaceC2353b.mo12493e().toString();
        InterfaceC2410q interfaceC2410q = this.f8229c.get(file);
        if (interfaceC2410q != null) {
            return interfaceC2410q;
        }
        InterfaceC2410q m12716d = m12716d(interfaceC2353b);
        this.f8229c.put(file, m12716d);
        return m12716d;
    }

    /* renamed from: d */
    private InterfaceC2410q m12716d(InterfaceC2353b interfaceC2353b) {
        InterfaceC2410q mo12699d = this.f8228b.mo12699d();
        if (mo12699d != null) {
            return C2367a.m12576a(mo12699d);
        }
        return C2367a.m12575a(interfaceC2353b.mo12490b());
    }

    /* renamed from: b */
    public InterfaceC2411r m12727b(InterfaceC2353b interfaceC2353b) {
        if (interfaceC2353b == null) {
            interfaceC2353b = C2361a.m12517g();
        }
        String file = interfaceC2353b.mo12493e().toString();
        InterfaceC2411r interfaceC2411r = this.f8230d.get(file);
        if (interfaceC2411r != null) {
            return interfaceC2411r;
        }
        InterfaceC2411r m12717e = m12717e(interfaceC2353b);
        this.f8230d.put(file, m12717e);
        return m12717e;
    }

    /* renamed from: e */
    private InterfaceC2411r m12717e(InterfaceC2353b interfaceC2353b) {
        InterfaceC2411r mo12700e = this.f8228b.mo12700e();
        return mo12700e != null ? mo12700e : C2371e.m12581a(interfaceC2353b.mo12490b());
    }

    /* renamed from: c */
    public InterfaceC2359c m12729c(InterfaceC2353b interfaceC2353b) {
        if (interfaceC2353b == null) {
            interfaceC2353b = C2361a.m12517g();
        }
        String file = interfaceC2353b.mo12493e().toString();
        InterfaceC2359c interfaceC2359c = this.f8231e.get(file);
        if (interfaceC2359c != null) {
            return interfaceC2359c;
        }
        InterfaceC2359c m12718f = m12718f(interfaceC2353b);
        this.f8231e.put(file, m12718f);
        return m12718f;
    }

    /* renamed from: a */
    public InterfaceC2359c m12724a(String str) {
        return m12729c(C2361a.m12515a(new File(str)));
    }

    /* renamed from: f */
    private InterfaceC2359c m12718f(InterfaceC2353b interfaceC2353b) {
        InterfaceC2359c mo12701f = this.f8228b.mo12701f();
        return mo12701f != null ? mo12701f : new C2363b(interfaceC2353b.mo12493e(), interfaceC2353b.mo12489a(), m12733f());
    }

    /* renamed from: d */
    public InterfaceC2384d m12731d() {
        if (this.f8232f == null) {
            this.f8232f = m12719i();
        }
        return this.f8232f;
    }

    /* renamed from: i */
    private InterfaceC2384d m12719i() {
        InterfaceC2384d mo12698c = this.f8228b.mo12698c();
        return mo12698c == null ? C2355b.m12498a() : mo12698c;
    }

    /* renamed from: e */
    public InterfaceC2405l m12732e() {
        if (this.f8233g == null) {
            this.f8233g = m12720j();
        }
        return this.f8233g;
    }

    /* renamed from: j */
    private InterfaceC2405l m12720j() {
        InterfaceC2405l mo12696a = this.f8228b.mo12696a();
        return mo12696a != null ? mo12696a : C2351b.m12484a();
    }

    /* renamed from: f */
    public ExecutorService m12733f() {
        if (this.f8234h == null) {
            this.f8234h = m12721k();
        }
        return this.f8234h;
    }

    /* renamed from: k */
    private ExecutorService m12721k() {
        ExecutorService mo12697b = this.f8228b.mo12697b();
        return mo12697b != null ? mo12697b : C2352c.m12488a();
    }

    /* renamed from: g */
    public Map<String, List<C2375c>> m12734g() {
        return this.f8227a;
    }

    /* renamed from: a */
    public C2374a m12723a(C2375c c2375c) {
        ImageView.ScaleType mo12621d = c2375c.mo12621d();
        if (mo12621d == null) {
            mo12621d = C2374a.f8125a;
        }
        ImageView.ScaleType scaleType = mo12621d;
        Bitmap.Config m12628k = c2375c.m12628k();
        if (m12628k == null) {
            m12628k = C2374a.f8126b;
        }
        return new C2374a(c2375c.mo12618b(), c2375c.mo12620c(), scaleType, m12628k, c2375c.m12624g(), c2375c.m12625h());
    }

    /* renamed from: h */
    public InterfaceC2409p m12735h() {
        if (this.f8235i == null) {
            this.f8235i = m12722l();
        }
        return this.f8235i;
    }

    /* renamed from: l */
    private InterfaceC2409p m12722l() {
        InterfaceC2409p mo12702g = this.f8228b.mo12702g();
        return mo12702g == null ? new C2382g() : mo12702g;
    }
}
