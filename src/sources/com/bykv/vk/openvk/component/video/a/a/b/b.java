package com.bykv.vk.openvk.component.video.a.a.b;

import android.content.Context;
import com.bykv.vk.openvk.component.video.api.e.a;
import com.bytedance.sdk.component.b.a.k;
import com.bytedance.sdk.component.b.a.m;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* compiled from: ReallyVideoPreload.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private Context f1404a;

    /* renamed from: b, reason: collision with root package name */
    private com.bykv.vk.openvk.component.video.api.c.c f1405b;

    /* renamed from: d, reason: collision with root package name */
    private File f1407d;

    /* renamed from: e, reason: collision with root package name */
    private File f1408e;

    /* renamed from: c, reason: collision with root package name */
    private volatile boolean f1406c = false;

    /* renamed from: f, reason: collision with root package name */
    private final List<a.InterfaceC0099a> f1409f = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    private volatile boolean f1410g = false;

    public b(Context context, com.bykv.vk.openvk.component.video.api.c.c cVar) {
        this.f1407d = null;
        this.f1408e = null;
        this.f1404a = context;
        this.f1405b = cVar;
        this.f1407d = com.bykv.vk.openvk.component.video.a.e.b.b(cVar.b(), cVar.n());
        this.f1408e = com.bykv.vk.openvk.component.video.a.e.b.c(cVar.b(), cVar.n());
    }

    public void a(a.InterfaceC0099a interfaceC0099a) {
        if (this.f1410g) {
            synchronized (a.InterfaceC0099a.class) {
                this.f1409f.add(interfaceC0099a);
            }
            return;
        }
        this.f1409f.add(interfaceC0099a);
        if (b()) {
            com.bykv.vk.openvk.component.video.api.f.c.b("VideoPreload", "Cache file is exist");
            this.f1405b.g(1);
            a(this.f1405b, 200);
            c.a(this.f1405b);
            return;
        }
        this.f1410g = true;
        this.f1405b.g(0);
        c();
    }

    private boolean b() {
        if (this.f1408e.exists()) {
            return true;
        }
        if (this.f1405b.j()) {
            return false;
        }
        if (this.f1407d.length() >= this.f1405b.c()) {
            return true;
        }
        return this.f1405b.a() > 0 && this.f1407d.length() >= ((long) this.f1405b.a());
    }

    private void c() {
        k.a aVar;
        if (com.bykv.vk.openvk.component.video.api.c.d() != null) {
            aVar = com.bykv.vk.openvk.component.video.api.c.d().b();
        } else {
            aVar = new k.a("v_preload");
        }
        aVar.a(this.f1405b.p(), TimeUnit.MILLISECONDS).b(this.f1405b.q(), TimeUnit.MILLISECONDS).c(this.f1405b.r(), TimeUnit.MILLISECONDS);
        k a2 = aVar.a();
        m.a aVar2 = new m.a();
        final long length = this.f1407d.length();
        int c2 = this.f1405b.c();
        boolean j2 = this.f1405b.j();
        int a3 = this.f1405b.a();
        if (a3 > 0) {
            if (a3 >= this.f1405b.i()) {
                j2 = true;
            } else {
                c2 = a3;
            }
        }
        if (j2) {
            aVar2.a("RANGE", "bytes=" + length + "-").a(this.f1405b.m()).a().b();
        } else {
            aVar2.a("RANGE", "bytes=" + length + "-" + c2).a(this.f1405b.m()).a().b();
        }
        a2.a(aVar2.b()).a(new com.bytedance.sdk.component.b.a.c() { // from class: com.bykv.vk.openvk.component.video.a.a.b.b.1
            @Override // com.bytedance.sdk.component.b.a.c
            public void a(com.bytedance.sdk.component.b.a.b bVar, IOException iOException) {
                b bVar2 = b.this;
                bVar2.a(bVar2.f1405b, IronSourceError.ERROR_BN_LOAD_AFTER_LONG_INITIATION, iOException.getMessage());
                c.a(b.this.f1405b);
            }

            /* JADX WARN: Code restructure failed: missing block: B:73:0x0116, code lost:
            
                r0 = r23.f1412b;
                r0.b(r0.f1405b, r25.c());
             */
            /* JADX WARN: Code restructure failed: missing block: B:74:0x0123, code lost:
            
                r23.f1412b.a(r6);
                r23.f1412b.a(r5);
                r23.f1412b.a(r15);
                r23.f1412b.a(r25);
                r0 = new java.lang.Object[r10];
                r0[0] = "Pre finally ";
                r0[1] = r23.f1412b.f1405b.m();
                r0[2] = " Preload size=";
                r0[3] = java.lang.Integer.valueOf(r23.f1412b.f1405b.c());
                com.bykv.vk.openvk.component.video.api.f.c.b(r11, r0);
             */
            /* JADX WARN: Code restructure failed: missing block: B:79:0x019c, code lost:
            
                r22 = r11;
             */
            /* JADX WARN: Code restructure failed: missing block: B:80:0x01a8, code lost:
            
                if (r23.f1412b.f1405b.j() == false) goto L54;
             */
            /* JADX WARN: Code restructure failed: missing block: B:82:0x01b6, code lost:
            
                if (r18 != r23.f1412b.f1407d.length()) goto L54;
             */
            /* JADX WARN: Code restructure failed: missing block: B:83:0x01b8, code lost:
            
                r23.f1412b.e();
             */
            /* JADX WARN: Code restructure failed: missing block: B:84:0x01bd, code lost:
            
                r0 = r23.f1412b;
                r0.a(r0.f1405b, r25.c());
             */
            /* JADX WARN: Code restructure failed: missing block: B:85:0x01ca, code lost:
            
                r14 = r6;
             */
            /* JADX WARN: Removed duplicated region for block: B:22:0x0262 A[Catch: all -> 0x02ac, TryCatch #7 {all -> 0x02ac, blocks: (B:20:0x0252, B:22:0x0262, B:23:0x0266), top: B:19:0x0252 }] */
            /* JADX WARN: Removed duplicated region for block: B:64:0x017d A[Catch: all -> 0x01cc, TryCatch #8 {all -> 0x01cc, blocks: (B:57:0x0169, B:59:0x016f, B:64:0x017d, B:79:0x019c, B:81:0x01aa, B:83:0x01b8, B:84:0x01bd), top: B:56:0x0169 }] */
            /* JADX WARN: Removed duplicated region for block: B:67:0x0195 A[SYNTHETIC] */
            @Override // com.bytedance.sdk.component.b.a.c
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void a(com.bytedance.sdk.component.b.a.b r24, com.bytedance.sdk.component.b.a.o r25) throws java.io.IOException {
                /*
                    Method dump skipped, instructions count: 756
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bykv.vk.openvk.component.video.a.a.b.b.AnonymousClass1.a(com.bytedance.sdk.component.b.a.b, com.bytedance.sdk.component.b.a.o):void");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception unused) {
            }
        }
    }

    public com.bykv.vk.openvk.component.video.api.c.c a() {
        return this.f1405b;
    }

    public void a(boolean z) {
        this.f1406c = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.bykv.vk.openvk.component.video.api.c.c cVar, int i2) {
        synchronized (a.InterfaceC0099a.class) {
            for (a.InterfaceC0099a interfaceC0099a : this.f1409f) {
                if (interfaceC0099a != null) {
                    interfaceC0099a.a(cVar, i2);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.bykv.vk.openvk.component.video.api.c.c cVar, int i2, String str) {
        synchronized (a.InterfaceC0099a.class) {
            for (a.InterfaceC0099a interfaceC0099a : this.f1409f) {
                if (interfaceC0099a != null) {
                    interfaceC0099a.a(cVar, i2, str);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(com.bykv.vk.openvk.component.video.api.c.c cVar, int i2) {
        synchronized (a.InterfaceC0099a.class) {
            for (a.InterfaceC0099a interfaceC0099a : this.f1409f) {
                if (interfaceC0099a != null) {
                    interfaceC0099a.b(cVar, i2);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        try {
            this.f1408e.delete();
            this.f1407d.delete();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        try {
            if (this.f1407d.renameTo(this.f1408e)) {
                return;
            }
            throw new IOException("Error renaming file " + this.f1407d + " to " + this.f1408e + " for completion!");
        } finally {
        }
    }
}
