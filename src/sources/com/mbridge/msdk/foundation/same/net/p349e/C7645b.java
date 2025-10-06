package com.mbridge.msdk.foundation.same.net.p349e;

import com.mbridge.msdk.foundation.same.net.C7650f;
import com.mbridge.msdk.foundation.same.net.C7668k;
import com.mbridge.msdk.foundation.same.net.C7669l;
import com.mbridge.msdk.foundation.same.net.InterfaceC7643e;
import com.mbridge.msdk.foundation.same.net.p346b.C7637a;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedList;

/* compiled from: FileDownloader.java */
/* renamed from: com.mbridge.msdk.foundation.same.net.e.b */
/* loaded from: classes3.dex */
public final class C7645b {

    /* renamed from: a */
    private C7668k f20692a;

    /* renamed from: b */
    private int f20693b;

    /* renamed from: c */
    private LinkedList<a> f20694c = new LinkedList<>();

    public C7645b(C7668k c7668k, int i2) {
        this.f20692a = c7668k;
        this.f20693b = i2;
    }

    /* renamed from: a */
    public final a m25803a(File file, String str, InterfaceC7643e<Void> interfaceC7643e) {
        a aVar = new a(file, str, interfaceC7643e);
        synchronized (this) {
            this.f20694c.add(aVar);
        }
        m25801a();
        return aVar;
    }

    /* renamed from: a */
    private void m25801a() {
        synchronized (this) {
            Iterator<a> it = this.f20694c.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                if (it.next().m25807a()) {
                    i2++;
                }
            }
            if (i2 >= this.f20693b) {
                return;
            }
            Iterator<a> it2 = this.f20694c.iterator();
            while (it2.hasNext()) {
                if (a.m25805a(it2.next()) && (i2 = i2 + 1) == this.f20693b) {
                    return;
                }
            }
        }
    }

    /* compiled from: FileDownloader.java */
    /* renamed from: com.mbridge.msdk.foundation.same.net.e.b$a */
    public class a {

        /* renamed from: b */
        private String f20696b;

        /* renamed from: c */
        private File f20697c;

        /* renamed from: d */
        private InterfaceC7643e<Void> f20698d;

        /* renamed from: e */
        private C7644a f20699e;

        /* renamed from: f */
        private int f20700f;

        private a(File file, String str, InterfaceC7643e<Void> interfaceC7643e) {
            this.f20697c = file;
            this.f20698d = interfaceC7643e;
            this.f20696b = str;
        }

        /* renamed from: a */
        public final boolean m25807a() {
            return this.f20700f == 1;
        }

        /* renamed from: a */
        static /* synthetic */ boolean m25805a(a aVar) {
            if (aVar.f20700f != 0) {
                return false;
            }
            C7645b c7645b = C7645b.this;
            C7644a c7644a = new C7644a(aVar.f20697c, aVar.f20696b);
            aVar.f20699e = c7644a;
            c7644a.m25866a(new C7650f<Void>() { // from class: com.mbridge.msdk.foundation.same.net.e.b.a.1

                /* renamed from: a */
                boolean f20701a;

                @Override // com.mbridge.msdk.foundation.same.net.C7650f, com.mbridge.msdk.foundation.same.net.InterfaceC7643e
                public final void onPreExecute() {
                    a.this.f20698d.onPreExecute();
                }

                @Override // com.mbridge.msdk.foundation.same.net.C7650f, com.mbridge.msdk.foundation.same.net.InterfaceC7643e
                public final void onFinish() {
                    if (this.f20701a) {
                        return;
                    }
                    a.this.f20700f = 3;
                    a.this.f20698d.onFinish();
                    C7645b.m25802a(C7645b.this, a.this);
                }

                @Override // com.mbridge.msdk.foundation.same.net.C7650f, com.mbridge.msdk.foundation.same.net.InterfaceC7643e
                public final void onSuccess(C7669l c7669l) {
                    if (this.f20701a) {
                        return;
                    }
                    a.this.f20698d.onSuccess(c7669l);
                }

                @Override // com.mbridge.msdk.foundation.same.net.C7650f, com.mbridge.msdk.foundation.same.net.InterfaceC7643e
                public final void onError(C7637a c7637a) {
                    if (this.f20701a) {
                        return;
                    }
                    a.this.f20698d.onError(c7637a);
                }

                @Override // com.mbridge.msdk.foundation.same.net.C7650f, com.mbridge.msdk.foundation.same.net.InterfaceC7643e
                public final void onCancel() {
                    a.this.f20698d.onCancel();
                    this.f20701a = true;
                }

                @Override // com.mbridge.msdk.foundation.same.net.C7650f, com.mbridge.msdk.foundation.same.net.InterfaceC7643e
                public final void onProgressChange(long j2, long j3) {
                    a.this.f20698d.onProgressChange(j2, j3);
                }
            });
            aVar.f20700f = 1;
            C7645b.this.f20692a.m25890a(aVar.f20699e);
            return true;
        }
    }

    /* renamed from: a */
    static /* synthetic */ void m25802a(C7645b c7645b, a aVar) {
        synchronized (c7645b) {
            c7645b.f20694c.remove(aVar);
        }
        c7645b.m25801a();
    }
}
