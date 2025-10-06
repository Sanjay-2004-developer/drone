package com.mbridge.msdk.foundation.same.net.e;

import com.mbridge.msdk.foundation.same.net.k;
import com.mbridge.msdk.foundation.same.net.l;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedList;

/* compiled from: FileDownloader.java */
/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private k f13829a;

    /* renamed from: b, reason: collision with root package name */
    private int f13830b;

    /* renamed from: c, reason: collision with root package name */
    private LinkedList<a> f13831c = new LinkedList<>();

    public b(k kVar, int i2) {
        this.f13829a = kVar;
        this.f13830b = i2;
    }

    public final a a(File file, String str, com.mbridge.msdk.foundation.same.net.e<Void> eVar) {
        a aVar = new a(file, str, eVar);
        synchronized (this) {
            this.f13831c.add(aVar);
        }
        a();
        return aVar;
    }

    private void a() {
        synchronized (this) {
            Iterator<a> it = this.f13831c.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                if (it.next().a()) {
                    i2++;
                }
            }
            if (i2 >= this.f13830b) {
                return;
            }
            Iterator<a> it2 = this.f13831c.iterator();
            while (it2.hasNext()) {
                if (a.a(it2.next()) && (i2 = i2 + 1) == this.f13830b) {
                    return;
                }
            }
        }
    }

    /* compiled from: FileDownloader.java */
    public class a {

        /* renamed from: b, reason: collision with root package name */
        private String f13833b;

        /* renamed from: c, reason: collision with root package name */
        private File f13834c;

        /* renamed from: d, reason: collision with root package name */
        private com.mbridge.msdk.foundation.same.net.e<Void> f13835d;

        /* renamed from: e, reason: collision with root package name */
        private com.mbridge.msdk.foundation.same.net.e.a f13836e;

        /* renamed from: f, reason: collision with root package name */
        private int f13837f;

        private a(File file, String str, com.mbridge.msdk.foundation.same.net.e<Void> eVar) {
            this.f13834c = file;
            this.f13835d = eVar;
            this.f13833b = str;
        }

        public final boolean a() {
            return this.f13837f == 1;
        }

        static /* synthetic */ boolean a(a aVar) {
            if (aVar.f13837f != 0) {
                return false;
            }
            b bVar = b.this;
            com.mbridge.msdk.foundation.same.net.e.a aVar2 = new com.mbridge.msdk.foundation.same.net.e.a(aVar.f13834c, aVar.f13833b);
            aVar.f13836e = aVar2;
            aVar2.a(new com.mbridge.msdk.foundation.same.net.f<Void>() { // from class: com.mbridge.msdk.foundation.same.net.e.b.a.1

                /* renamed from: a, reason: collision with root package name */
                boolean f13838a;

                @Override // com.mbridge.msdk.foundation.same.net.f, com.mbridge.msdk.foundation.same.net.e
                public final void onPreExecute() {
                    a.this.f13835d.onPreExecute();
                }

                @Override // com.mbridge.msdk.foundation.same.net.f, com.mbridge.msdk.foundation.same.net.e
                public final void onFinish() {
                    if (this.f13838a) {
                        return;
                    }
                    a.this.f13837f = 3;
                    a.this.f13835d.onFinish();
                    b.a(b.this, a.this);
                }

                @Override // com.mbridge.msdk.foundation.same.net.f, com.mbridge.msdk.foundation.same.net.e
                public final void onSuccess(l lVar) {
                    if (this.f13838a) {
                        return;
                    }
                    a.this.f13835d.onSuccess(lVar);
                }

                @Override // com.mbridge.msdk.foundation.same.net.f, com.mbridge.msdk.foundation.same.net.e
                public final void onError(com.mbridge.msdk.foundation.same.net.b.a aVar3) {
                    if (this.f13838a) {
                        return;
                    }
                    a.this.f13835d.onError(aVar3);
                }

                @Override // com.mbridge.msdk.foundation.same.net.f, com.mbridge.msdk.foundation.same.net.e
                public final void onCancel() {
                    a.this.f13835d.onCancel();
                    this.f13838a = true;
                }

                @Override // com.mbridge.msdk.foundation.same.net.f, com.mbridge.msdk.foundation.same.net.e
                public final void onProgressChange(long j2, long j3) {
                    a.this.f13835d.onProgressChange(j2, j3);
                }
            });
            aVar.f13837f = 1;
            b.this.f13829a.a(aVar.f13836e);
            return true;
        }
    }

    static /* synthetic */ void a(b bVar, a aVar) {
        synchronized (bVar) {
            bVar.f13831c.remove(aVar);
        }
        bVar.a();
    }
}
