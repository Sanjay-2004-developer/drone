package com.bytedance.sdk.component.p173b.p174a;

import android.os.Bundle;
import androidx.work.WorkRequest;
import com.bytedance.sdk.component.p173b.p174a.p175a.C2314a;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* compiled from: OkHttpClient.java */
/* renamed from: com.bytedance.sdk.component.b.a.k */
/* loaded from: classes2.dex */
public abstract class AbstractC2340k implements Cloneable {

    /* renamed from: a */
    public List<InterfaceC2337h> f7986a;

    /* renamed from: b */
    public long f7987b;

    /* renamed from: c */
    public TimeUnit f7988c;

    /* renamed from: d */
    public long f7989d;

    /* renamed from: e */
    public TimeUnit f7990e;

    /* renamed from: f */
    public long f7991f;

    /* renamed from: g */
    public TimeUnit f7992g;

    /* renamed from: a */
    public abstract InterfaceC2322b mo12316a(AbstractC2342m abstractC2342m);

    /* renamed from: a */
    public abstract AbstractC2333d mo12317a();

    public AbstractC2340k(a aVar) {
        this.f7987b = aVar.f7994b;
        this.f7989d = aVar.f7996d;
        this.f7991f = aVar.f7998f;
        this.f7986a = aVar.f7993a;
        this.f7988c = aVar.f7995c;
        this.f7990e = aVar.f7997e;
        this.f7992g = aVar.f7999g;
        this.f7986a = aVar.f7993a;
    }

    /* compiled from: OkHttpClient.java */
    /* renamed from: com.bytedance.sdk.component.b.a.k$a */
    public static final class a {

        /* renamed from: a */
        public final List<InterfaceC2337h> f7993a;

        /* renamed from: b */
        public long f7994b;

        /* renamed from: c */
        public TimeUnit f7995c;

        /* renamed from: d */
        public long f7996d;

        /* renamed from: e */
        public TimeUnit f7997e;

        /* renamed from: f */
        public long f7998f;

        /* renamed from: g */
        public TimeUnit f7999g;

        /* renamed from: a */
        public a m12434a(Bundle bundle) {
            return this;
        }

        /* renamed from: a */
        public a m12436a(Set<String> set) {
            return this;
        }

        public a() {
            this.f7993a = new ArrayList();
            this.f7994b = WorkRequest.MIN_BACKOFF_MILLIS;
            this.f7995c = TimeUnit.MILLISECONDS;
            this.f7996d = WorkRequest.MIN_BACKOFF_MILLIS;
            this.f7997e = TimeUnit.MILLISECONDS;
            this.f7998f = WorkRequest.MIN_BACKOFF_MILLIS;
            this.f7999g = TimeUnit.MILLISECONDS;
        }

        public a(String str) {
            this.f7993a = new ArrayList();
            this.f7994b = WorkRequest.MIN_BACKOFF_MILLIS;
            this.f7995c = TimeUnit.MILLISECONDS;
            this.f7996d = WorkRequest.MIN_BACKOFF_MILLIS;
            this.f7997e = TimeUnit.MILLISECONDS;
            this.f7998f = WorkRequest.MIN_BACKOFF_MILLIS;
            this.f7999g = TimeUnit.MILLISECONDS;
        }

        public a(AbstractC2340k abstractC2340k) {
            this.f7993a = new ArrayList();
            this.f7994b = WorkRequest.MIN_BACKOFF_MILLIS;
            this.f7995c = TimeUnit.MILLISECONDS;
            this.f7996d = WorkRequest.MIN_BACKOFF_MILLIS;
            this.f7997e = TimeUnit.MILLISECONDS;
            this.f7998f = WorkRequest.MIN_BACKOFF_MILLIS;
            this.f7999g = TimeUnit.MILLISECONDS;
            this.f7994b = abstractC2340k.f7987b;
            this.f7995c = abstractC2340k.f7988c;
            this.f7996d = abstractC2340k.f7989d;
            this.f7997e = abstractC2340k.f7990e;
            this.f7998f = abstractC2340k.f7991f;
            this.f7999g = abstractC2340k.f7992g;
        }

        /* renamed from: a */
        public a m12433a(long j2, TimeUnit timeUnit) {
            this.f7994b = j2;
            this.f7995c = timeUnit;
            return this;
        }

        /* renamed from: b */
        public a m12438b(long j2, TimeUnit timeUnit) {
            this.f7996d = j2;
            this.f7997e = timeUnit;
            return this;
        }

        /* renamed from: c */
        public a m12439c(long j2, TimeUnit timeUnit) {
            this.f7998f = j2;
            this.f7999g = timeUnit;
            return this;
        }

        /* renamed from: a */
        public a m12435a(InterfaceC2337h interfaceC2337h) {
            this.f7993a.add(interfaceC2337h);
            return this;
        }

        /* renamed from: a */
        public AbstractC2340k m12437a() {
            return C2314a.m12303a(this);
        }
    }

    /* renamed from: b */
    public a m12432b() {
        return new a(this);
    }
}
