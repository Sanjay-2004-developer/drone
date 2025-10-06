package com.bytedance.sdk.component.p179d.p182c;

import android.content.Context;
import com.bytedance.sdk.component.p179d.InterfaceC2353b;
import com.bytedance.sdk.component.p179d.InterfaceC2359c;
import com.bytedance.sdk.component.p179d.InterfaceC2384d;
import com.bytedance.sdk.component.p179d.InterfaceC2405l;
import com.bytedance.sdk.component.p179d.InterfaceC2406m;
import com.bytedance.sdk.component.p179d.InterfaceC2409p;
import com.bytedance.sdk.component.p179d.InterfaceC2410q;
import com.bytedance.sdk.component.p179d.InterfaceC2411r;
import java.util.concurrent.ExecutorService;

/* compiled from: LoadConfig.java */
/* renamed from: com.bytedance.sdk.component.d.c.e */
/* loaded from: classes2.dex */
public class C2380e implements InterfaceC2406m {

    /* renamed from: a */
    private InterfaceC2405l f8211a;

    /* renamed from: b */
    private ExecutorService f8212b;

    /* renamed from: c */
    private InterfaceC2384d f8213c;

    /* renamed from: d */
    private InterfaceC2410q f8214d;

    /* renamed from: e */
    private InterfaceC2411r f8215e;

    /* renamed from: f */
    private InterfaceC2359c f8216f;

    /* renamed from: g */
    private InterfaceC2409p f8217g;

    /* renamed from: h */
    private InterfaceC2353b f8218h;

    private C2380e(a aVar) {
        this.f8211a = aVar.f8219a;
        this.f8212b = aVar.f8220b;
        this.f8213c = aVar.f8221c;
        this.f8214d = aVar.f8222d;
        this.f8215e = aVar.f8223e;
        this.f8216f = aVar.f8224f;
        this.f8218h = aVar.f8226h;
        this.f8217g = aVar.f8225g;
    }

    @Override // com.bytedance.sdk.component.p179d.InterfaceC2406m
    /* renamed from: a */
    public InterfaceC2405l mo12696a() {
        return this.f8211a;
    }

    @Override // com.bytedance.sdk.component.p179d.InterfaceC2406m
    /* renamed from: b */
    public ExecutorService mo12697b() {
        return this.f8212b;
    }

    @Override // com.bytedance.sdk.component.p179d.InterfaceC2406m
    /* renamed from: c */
    public InterfaceC2384d mo12698c() {
        return this.f8213c;
    }

    @Override // com.bytedance.sdk.component.p179d.InterfaceC2406m
    /* renamed from: d */
    public InterfaceC2410q mo12699d() {
        return this.f8214d;
    }

    @Override // com.bytedance.sdk.component.p179d.InterfaceC2406m
    /* renamed from: e */
    public InterfaceC2411r mo12700e() {
        return this.f8215e;
    }

    @Override // com.bytedance.sdk.component.p179d.InterfaceC2406m
    /* renamed from: f */
    public InterfaceC2359c mo12701f() {
        return this.f8216f;
    }

    @Override // com.bytedance.sdk.component.p179d.InterfaceC2406m
    /* renamed from: g */
    public InterfaceC2409p mo12702g() {
        return this.f8217g;
    }

    @Override // com.bytedance.sdk.component.p179d.InterfaceC2406m
    /* renamed from: h */
    public InterfaceC2353b mo12703h() {
        return this.f8218h;
    }

    /* renamed from: a */
    public static C2380e m12695a(Context context) {
        return new a().m12715a();
    }

    /* compiled from: LoadConfig.java */
    /* renamed from: com.bytedance.sdk.component.d.c.e$a */
    public static class a {

        /* renamed from: a */
        private InterfaceC2405l f8219a;

        /* renamed from: b */
        private ExecutorService f8220b;

        /* renamed from: c */
        private InterfaceC2384d f8221c;

        /* renamed from: d */
        private InterfaceC2410q f8222d;

        /* renamed from: e */
        private InterfaceC2411r f8223e;

        /* renamed from: f */
        private InterfaceC2359c f8224f;

        /* renamed from: g */
        private InterfaceC2409p f8225g;

        /* renamed from: h */
        private InterfaceC2353b f8226h;

        /* renamed from: a */
        public a m12712a(InterfaceC2353b interfaceC2353b) {
            this.f8226h = interfaceC2353b;
            return this;
        }

        /* renamed from: a */
        public a m12714a(ExecutorService executorService) {
            this.f8220b = executorService;
            return this;
        }

        /* renamed from: a */
        public a m12713a(InterfaceC2384d interfaceC2384d) {
            this.f8221c = interfaceC2384d;
            return this;
        }

        /* renamed from: a */
        public C2380e m12715a() {
            return new C2380e(this);
        }
    }
}
