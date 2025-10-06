package com.bytedance.sdk.component.d.c;

import android.content.Context;
import com.bytedance.sdk.component.d.l;
import com.bytedance.sdk.component.d.m;
import com.bytedance.sdk.component.d.p;
import com.bytedance.sdk.component.d.q;
import com.bytedance.sdk.component.d.r;
import java.util.concurrent.ExecutorService;

/* compiled from: LoadConfig.java */
/* loaded from: classes2.dex */
public class e implements m {

    /* renamed from: a, reason: collision with root package name */
    private l f3555a;

    /* renamed from: b, reason: collision with root package name */
    private ExecutorService f3556b;

    /* renamed from: c, reason: collision with root package name */
    private com.bytedance.sdk.component.d.d f3557c;

    /* renamed from: d, reason: collision with root package name */
    private q f3558d;

    /* renamed from: e, reason: collision with root package name */
    private r f3559e;

    /* renamed from: f, reason: collision with root package name */
    private com.bytedance.sdk.component.d.c f3560f;

    /* renamed from: g, reason: collision with root package name */
    private p f3561g;

    /* renamed from: h, reason: collision with root package name */
    private com.bytedance.sdk.component.d.b f3562h;

    private e(a aVar) {
        this.f3555a = aVar.f3563a;
        this.f3556b = aVar.f3564b;
        this.f3557c = aVar.f3565c;
        this.f3558d = aVar.f3566d;
        this.f3559e = aVar.f3567e;
        this.f3560f = aVar.f3568f;
        this.f3562h = aVar.f3570h;
        this.f3561g = aVar.f3569g;
    }

    @Override // com.bytedance.sdk.component.d.m
    public l a() {
        return this.f3555a;
    }

    @Override // com.bytedance.sdk.component.d.m
    public ExecutorService b() {
        return this.f3556b;
    }

    @Override // com.bytedance.sdk.component.d.m
    public com.bytedance.sdk.component.d.d c() {
        return this.f3557c;
    }

    @Override // com.bytedance.sdk.component.d.m
    public q d() {
        return this.f3558d;
    }

    @Override // com.bytedance.sdk.component.d.m
    public r e() {
        return this.f3559e;
    }

    @Override // com.bytedance.sdk.component.d.m
    public com.bytedance.sdk.component.d.c f() {
        return this.f3560f;
    }

    @Override // com.bytedance.sdk.component.d.m
    public p g() {
        return this.f3561g;
    }

    @Override // com.bytedance.sdk.component.d.m
    public com.bytedance.sdk.component.d.b h() {
        return this.f3562h;
    }

    public static e a(Context context) {
        return new a().a();
    }

    /* compiled from: LoadConfig.java */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private l f3563a;

        /* renamed from: b, reason: collision with root package name */
        private ExecutorService f3564b;

        /* renamed from: c, reason: collision with root package name */
        private com.bytedance.sdk.component.d.d f3565c;

        /* renamed from: d, reason: collision with root package name */
        private q f3566d;

        /* renamed from: e, reason: collision with root package name */
        private r f3567e;

        /* renamed from: f, reason: collision with root package name */
        private com.bytedance.sdk.component.d.c f3568f;

        /* renamed from: g, reason: collision with root package name */
        private p f3569g;

        /* renamed from: h, reason: collision with root package name */
        private com.bytedance.sdk.component.d.b f3570h;

        public a a(com.bytedance.sdk.component.d.b bVar) {
            this.f3570h = bVar;
            return this;
        }

        public a a(ExecutorService executorService) {
            this.f3564b = executorService;
            return this;
        }

        public a a(com.bytedance.sdk.component.d.d dVar) {
            this.f3565c = dVar;
            return this;
        }

        public e a() {
            return new e(this);
        }
    }
}
