package com.mbridge.msdk.foundation.same.net;

import android.os.Handler;
import com.mbridge.msdk.foundation.same.net.p346b.C7637a;
import com.mbridge.msdk.foundation.tools.C7712aa;
import java.util.concurrent.Executor;

/* compiled from: ExecutorDelivery.java */
/* renamed from: com.mbridge.msdk.foundation.same.net.d */
/* loaded from: classes3.dex */
public class C7640d implements InterfaceC7638c {

    /* renamed from: a */
    private final String f20665a = "d";

    /* renamed from: b */
    private final Executor f20666b;

    public C7640d(final Handler handler) {
        this.f20666b = new Executor() { // from class: com.mbridge.msdk.foundation.same.net.d.1
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                handler.post(runnable);
            }
        };
    }

    @Override // com.mbridge.msdk.foundation.same.net.InterfaceC7638c
    /* renamed from: a */
    public final void mo25789a(AbstractC7667j<?> abstractC7667j, C7669l<?> c7669l) {
        C7712aa.m26195b(this.f20665a, "postResponse response=" + c7669l.f20825a);
        Executor executor = this.f20666b;
        if (executor != null) {
            executor.execute(new a(abstractC7667j, c7669l));
        }
    }

    @Override // com.mbridge.msdk.foundation.same.net.InterfaceC7638c
    /* renamed from: a */
    public final void mo25788a(AbstractC7667j<?> abstractC7667j, C7637a c7637a) {
        C7712aa.m26195b(this.f20665a, "postError error=" + c7637a.f20662a);
        if (this.f20666b != null) {
            this.f20666b.execute(new a(abstractC7667j, C7669l.m25892a(c7637a)));
        }
    }

    @Override // com.mbridge.msdk.foundation.same.net.InterfaceC7638c
    /* renamed from: a */
    public final void mo25786a(final AbstractC7667j<?> abstractC7667j) {
        C7712aa.m26195b(this.f20665a, "postFinish request=" + abstractC7667j.m25870b());
        Executor executor = this.f20666b;
        if (executor != null) {
            executor.execute(new Runnable() { // from class: com.mbridge.msdk.foundation.same.net.d.2
                @Override // java.lang.Runnable
                public final void run() {
                    abstractC7667j.m25884q();
                }
            });
        }
    }

    @Override // com.mbridge.msdk.foundation.same.net.InterfaceC7638c
    /* renamed from: b */
    public final void mo25790b(final AbstractC7667j<?> abstractC7667j) {
        C7712aa.m26195b(this.f20665a, "postCancel request=" + abstractC7667j.m25870b());
        Executor executor = this.f20666b;
        if (executor != null) {
            executor.execute(new Runnable() { // from class: com.mbridge.msdk.foundation.same.net.d.3
                @Override // java.lang.Runnable
                public final void run() {
                    abstractC7667j.m25882o();
                }
            });
        }
    }

    @Override // com.mbridge.msdk.foundation.same.net.InterfaceC7638c
    /* renamed from: c */
    public final void mo25791c(final AbstractC7667j<?> abstractC7667j) {
        C7712aa.m26195b(this.f20665a, "postPreExecute request=" + abstractC7667j.m25870b());
        Executor executor = this.f20666b;
        if (executor != null) {
            executor.execute(new Runnable() { // from class: com.mbridge.msdk.foundation.same.net.d.4
                @Override // java.lang.Runnable
                public final void run() {
                    abstractC7667j.m25883p();
                }
            });
        }
    }

    @Override // com.mbridge.msdk.foundation.same.net.InterfaceC7638c
    /* renamed from: d */
    public final void mo25792d(final AbstractC7667j<?> abstractC7667j) {
        C7712aa.m26195b(this.f20665a, "postNetworking request=" + abstractC7667j.m25870b());
        Executor executor = this.f20666b;
        if (executor != null) {
            executor.execute(new Runnable() { // from class: com.mbridge.msdk.foundation.same.net.d.5
                @Override // java.lang.Runnable
                public final void run() {
                    abstractC7667j.m25886s();
                }
            });
        }
    }

    @Override // com.mbridge.msdk.foundation.same.net.InterfaceC7638c
    /* renamed from: e */
    public final void mo25793e(final AbstractC7667j<?> abstractC7667j) {
        C7712aa.m26195b(this.f20665a, "postRetry request=" + abstractC7667j.m25870b());
        Executor executor = this.f20666b;
        if (executor != null) {
            executor.execute(new Runnable() { // from class: com.mbridge.msdk.foundation.same.net.d.6
                @Override // java.lang.Runnable
                public final void run() {
                    abstractC7667j.m25885r();
                }
            });
        }
    }

    @Override // com.mbridge.msdk.foundation.same.net.InterfaceC7638c
    /* renamed from: a */
    public final void mo25787a(final AbstractC7667j<?> abstractC7667j, final long j2, final long j3) {
        C7712aa.m26195b(this.f20665a, "postDownloadProgress downloadedSize=" + j3 + "/ fileSize=" + j2);
        Executor executor = this.f20666b;
        if (executor != null) {
            executor.execute(new Runnable() { // from class: com.mbridge.msdk.foundation.same.net.d.7
                @Override // java.lang.Runnable
                public final void run() {
                    abstractC7667j.m25864a(j2, j3);
                }
            });
        }
    }

    /* compiled from: ExecutorDelivery.java */
    /* renamed from: com.mbridge.msdk.foundation.same.net.d$a */
    private class a implements Runnable {

        /* renamed from: b */
        private final AbstractC7667j f20685b;

        /* renamed from: c */
        private final C7669l f20686c;

        public a(AbstractC7667j abstractC7667j, C7669l c7669l) {
            this.f20685b = abstractC7667j;
            this.f20686c = c7669l;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.f20685b.m25873d()) {
                this.f20685b.m25868a("canceled-at-delivery");
                this.f20685b.m25882o();
                return;
            }
            if (this.f20686c.f20826b == null) {
                this.f20685b.m25867a(this.f20686c);
            } else {
                this.f20685b.m25865a(this.f20686c.f20826b);
            }
            this.f20685b.m25868a("done");
            this.f20685b.m25884q();
        }
    }
}
