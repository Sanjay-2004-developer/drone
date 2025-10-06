package com.bytedance.sdk.component.b.a;

import android.os.Bundle;
import androidx.work.WorkRequest;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* compiled from: OkHttpClient.java */
/* loaded from: classes2.dex */
public abstract class k implements Cloneable {

    /* renamed from: a, reason: collision with root package name */
    public List<h> f3344a;

    /* renamed from: b, reason: collision with root package name */
    public long f3345b;

    /* renamed from: c, reason: collision with root package name */
    public TimeUnit f3346c;

    /* renamed from: d, reason: collision with root package name */
    public long f3347d;

    /* renamed from: e, reason: collision with root package name */
    public TimeUnit f3348e;

    /* renamed from: f, reason: collision with root package name */
    public long f3349f;

    /* renamed from: g, reason: collision with root package name */
    public TimeUnit f3350g;

    public abstract b a(m mVar);

    public abstract d a();

    public k(a aVar) {
        this.f3345b = aVar.f3352b;
        this.f3347d = aVar.f3354d;
        this.f3349f = aVar.f3356f;
        this.f3344a = aVar.f3351a;
        this.f3346c = aVar.f3353c;
        this.f3348e = aVar.f3355e;
        this.f3350g = aVar.f3357g;
        this.f3344a = aVar.f3351a;
    }

    /* compiled from: OkHttpClient.java */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final List<h> f3351a;

        /* renamed from: b, reason: collision with root package name */
        public long f3352b;

        /* renamed from: c, reason: collision with root package name */
        public TimeUnit f3353c;

        /* renamed from: d, reason: collision with root package name */
        public long f3354d;

        /* renamed from: e, reason: collision with root package name */
        public TimeUnit f3355e;

        /* renamed from: f, reason: collision with root package name */
        public long f3356f;

        /* renamed from: g, reason: collision with root package name */
        public TimeUnit f3357g;

        public a a(Bundle bundle) {
            return this;
        }

        public a a(Set<String> set) {
            return this;
        }

        public a() {
            this.f3351a = new ArrayList();
            this.f3352b = WorkRequest.MIN_BACKOFF_MILLIS;
            this.f3353c = TimeUnit.MILLISECONDS;
            this.f3354d = WorkRequest.MIN_BACKOFF_MILLIS;
            this.f3355e = TimeUnit.MILLISECONDS;
            this.f3356f = WorkRequest.MIN_BACKOFF_MILLIS;
            this.f3357g = TimeUnit.MILLISECONDS;
        }

        public a(String str) {
            this.f3351a = new ArrayList();
            this.f3352b = WorkRequest.MIN_BACKOFF_MILLIS;
            this.f3353c = TimeUnit.MILLISECONDS;
            this.f3354d = WorkRequest.MIN_BACKOFF_MILLIS;
            this.f3355e = TimeUnit.MILLISECONDS;
            this.f3356f = WorkRequest.MIN_BACKOFF_MILLIS;
            this.f3357g = TimeUnit.MILLISECONDS;
        }

        public a(k kVar) {
            this.f3351a = new ArrayList();
            this.f3352b = WorkRequest.MIN_BACKOFF_MILLIS;
            this.f3353c = TimeUnit.MILLISECONDS;
            this.f3354d = WorkRequest.MIN_BACKOFF_MILLIS;
            this.f3355e = TimeUnit.MILLISECONDS;
            this.f3356f = WorkRequest.MIN_BACKOFF_MILLIS;
            this.f3357g = TimeUnit.MILLISECONDS;
            this.f3352b = kVar.f3345b;
            this.f3353c = kVar.f3346c;
            this.f3354d = kVar.f3347d;
            this.f3355e = kVar.f3348e;
            this.f3356f = kVar.f3349f;
            this.f3357g = kVar.f3350g;
        }

        public a a(long j2, TimeUnit timeUnit) {
            this.f3352b = j2;
            this.f3353c = timeUnit;
            return this;
        }

        public a b(long j2, TimeUnit timeUnit) {
            this.f3354d = j2;
            this.f3355e = timeUnit;
            return this;
        }

        public a c(long j2, TimeUnit timeUnit) {
            this.f3356f = j2;
            this.f3357g = timeUnit;
            return this;
        }

        public a a(h hVar) {
            this.f3351a.add(hVar);
            return this;
        }

        public k a() {
            return com.bytedance.sdk.component.b.a.a.a.a(this);
        }
    }

    public a b() {
        return new a(this);
    }
}
