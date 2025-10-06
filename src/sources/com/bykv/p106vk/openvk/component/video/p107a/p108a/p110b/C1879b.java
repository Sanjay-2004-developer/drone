package com.bykv.p106vk.openvk.component.video.p107a.p108a.p110b;

import android.content.Context;
import com.bykv.p106vk.openvk.component.video.api.C1924c;
import com.bykv.p106vk.openvk.component.video.api.p123c.C1927c;
import com.bykv.p106vk.openvk.component.video.api.p125e.InterfaceC1931a;
import com.bykv.p106vk.openvk.component.video.api.p126f.C1935c;
import com.bykv.p106vk.openvk.component.video.p107a.p120e.C1918b;
import com.bytedance.sdk.component.p173b.p174a.AbstractC2340k;
import com.bytedance.sdk.component.p173b.p174a.AbstractC2342m;
import com.bytedance.sdk.component.p173b.p174a.InterfaceC2322b;
import com.bytedance.sdk.component.p173b.p174a.InterfaceC2332c;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* compiled from: ReallyVideoPreload.java */
/* renamed from: com.bykv.vk.openvk.component.video.a.a.b.b */
/* loaded from: classes.dex */
public class C1879b {

    /* renamed from: a */
    private Context f5847a;

    /* renamed from: b */
    private C1927c f5848b;

    /* renamed from: d */
    private File f5850d;

    /* renamed from: e */
    private File f5851e;

    /* renamed from: c */
    private volatile boolean f5849c = false;

    /* renamed from: f */
    private final List<InterfaceC1931a.a> f5852f = new ArrayList();

    /* renamed from: g */
    private volatile boolean f5853g = false;

    public C1879b(Context context, C1927c c1927c) {
        this.f5850d = null;
        this.f5851e = null;
        this.f5847a = context;
        this.f5848b = c1927c;
        this.f5850d = C1918b.m10504b(c1927c.m10584b(), c1927c.m10606n());
        this.f5851e = C1918b.m10505c(c1927c.m10584b(), c1927c.m10606n());
    }

    /* renamed from: a */
    public void m10167a(InterfaceC1931a.a aVar) {
        if (this.f5853g) {
            synchronized (InterfaceC1931a.a.class) {
                this.f5852f.add(aVar);
            }
            return;
        }
        this.f5852f.add(aVar);
        if (m10159b()) {
            C1935c.m10695b("VideoPreload", "Cache file is exist");
            this.f5848b.m10599g(1);
            m10153a(this.f5848b, 200);
            C1880c.m10170a(this.f5848b);
            return;
        }
        this.f5853g = true;
        this.f5848b.m10599g(0);
        m10160c();
    }

    /* renamed from: b */
    private boolean m10159b() {
        if (this.f5851e.exists()) {
            return true;
        }
        if (this.f5848b.m10602j()) {
            return false;
        }
        if (this.f5850d.length() >= this.f5848b.m10587c()) {
            return true;
        }
        return this.f5848b.m10578a() > 0 && this.f5850d.length() >= ((long) this.f5848b.m10578a());
    }

    /* renamed from: c */
    private void m10160c() {
        AbstractC2340k.a aVar;
        if (C1924c.m10530d() != null) {
            aVar = C1924c.m10530d().m12432b();
        } else {
            aVar = new AbstractC2340k.a("v_preload");
        }
        aVar.m12433a(this.f5848b.m10608p(), TimeUnit.MILLISECONDS).m12438b(this.f5848b.m10609q(), TimeUnit.MILLISECONDS).m12439c(this.f5848b.m10610r(), TimeUnit.MILLISECONDS);
        AbstractC2340k m12437a = aVar.m12437a();
        AbstractC2342m.a aVar2 = new AbstractC2342m.a();
        final long length = this.f5850d.length();
        int m10587c = this.f5848b.m10587c();
        boolean m10602j = this.f5848b.m10602j();
        int m10578a = this.f5848b.m10578a();
        if (m10578a > 0) {
            if (m10578a >= this.f5848b.m10601i()) {
                m10602j = true;
            } else {
                m10587c = m10578a;
            }
        }
        if (m10602j) {
            aVar2.m12455a("RANGE", "bytes=" + length + "-").m12454a(this.f5848b.m10605m()).m12449a().m12457b();
        } else {
            aVar2.m12455a("RANGE", "bytes=" + length + "-" + m10587c).m12454a(this.f5848b.m10605m()).m12449a().m12457b();
        }
        m12437a.mo12316a(aVar2.m12457b()).mo12311a(new InterfaceC2332c() { // from class: com.bykv.vk.openvk.component.video.a.a.b.b.1
            @Override // com.bytedance.sdk.component.p173b.p174a.InterfaceC2332c
            /* renamed from: a */
            public void mo10147a(InterfaceC2322b interfaceC2322b, IOException iOException) {
                C1879b c1879b = C1879b.this;
                c1879b.m10154a(c1879b.f5848b, IronSourceError.ERROR_BN_LOAD_AFTER_LONG_INITIATION, iOException.getMessage());
                C1880c.m10170a(C1879b.this.f5848b);
            }

            /* JADX WARN: Code restructure failed: missing block: B:73:0x0116, code lost:
            
                r0 = r23.f5855b;
                r0.m10158b(r0.f5848b, r25.mo12327c());
             */
            /* JADX WARN: Code restructure failed: missing block: B:74:0x0123, code lost:
            
                r23.f5855b.m10155a(r6);
                r23.f5855b.m10155a(r5);
                r23.f5855b.m10155a(r15);
                r23.f5855b.m10155a(r25);
                r0 = new java.lang.Object[r10];
                r0[0] = "Pre finally ";
                r0[1] = r23.f5855b.f5848b.m10605m();
                r0[2] = " Preload size=";
                r0[3] = java.lang.Integer.valueOf(r23.f5855b.f5848b.m10587c());
                com.bykv.p106vk.openvk.component.video.api.p126f.C1935c.m10697b(r11, r0);
             */
            /* JADX WARN: Code restructure failed: missing block: B:79:0x019c, code lost:
            
                r22 = r11;
             */
            /* JADX WARN: Code restructure failed: missing block: B:80:0x01a8, code lost:
            
                if (r23.f5855b.f5848b.m10602j() == false) goto L54;
             */
            /* JADX WARN: Code restructure failed: missing block: B:82:0x01b6, code lost:
            
                if (r18 != r23.f5855b.f5850d.length()) goto L54;
             */
            /* JADX WARN: Code restructure failed: missing block: B:83:0x01b8, code lost:
            
                r23.f5855b.m10164e();
             */
            /* JADX WARN: Code restructure failed: missing block: B:84:0x01bd, code lost:
            
                r0 = r23.f5855b;
                r0.m10153a(r0.f5848b, r25.mo12327c());
             */
            /* JADX WARN: Code restructure failed: missing block: B:85:0x01ca, code lost:
            
                r14 = r6;
             */
            /* JADX WARN: Removed duplicated region for block: B:22:0x0262 A[Catch: all -> 0x02ac, TryCatch #7 {all -> 0x02ac, blocks: (B:20:0x0252, B:22:0x0262, B:23:0x0266), top: B:19:0x0252 }] */
            /* JADX WARN: Removed duplicated region for block: B:64:0x017d A[Catch: all -> 0x01cc, TryCatch #8 {all -> 0x01cc, blocks: (B:57:0x0169, B:59:0x016f, B:64:0x017d, B:79:0x019c, B:81:0x01aa, B:83:0x01b8, B:84:0x01bd), top: B:56:0x0169 }] */
            /* JADX WARN: Removed duplicated region for block: B:67:0x0195 A[SYNTHETIC] */
            @Override // com.bytedance.sdk.component.p173b.p174a.InterfaceC2332c
            /* renamed from: a */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void mo10146a(com.bytedance.sdk.component.p173b.p174a.InterfaceC2322b r24, com.bytedance.sdk.component.p173b.p174a.AbstractC2344o r25) throws java.io.IOException {
                /*
                    Method dump skipped, instructions count: 756
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bykv.p106vk.openvk.component.video.p107a.p108a.p110b.C1879b.AnonymousClass1.mo10146a(com.bytedance.sdk.component.b.a.b, com.bytedance.sdk.component.b.a.o):void");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m10155a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a */
    public C1927c m10166a() {
        return this.f5848b;
    }

    /* renamed from: a */
    public void m10168a(boolean z) {
        this.f5849c = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m10153a(C1927c c1927c, int i2) {
        synchronized (InterfaceC1931a.a.class) {
            for (InterfaceC1931a.a aVar : this.f5852f) {
                if (aVar != null) {
                    aVar.mo10679a(c1927c, i2);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m10154a(C1927c c1927c, int i2, String str) {
        synchronized (InterfaceC1931a.a.class) {
            for (InterfaceC1931a.a aVar : this.f5852f) {
                if (aVar != null) {
                    aVar.mo10680a(c1927c, i2, str);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m10158b(C1927c c1927c, int i2) {
        synchronized (InterfaceC1931a.a.class) {
            for (InterfaceC1931a.a aVar : this.f5852f) {
                if (aVar != null) {
                    aVar.mo10681b(c1927c, i2);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m10162d() {
        try {
            this.f5851e.delete();
            this.f5850d.delete();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m10164e() {
        try {
            if (this.f5850d.renameTo(this.f5851e)) {
                return;
            }
            throw new IOException("Error renaming file " + this.f5850d + " to " + this.f5851e + " for completion!");
        } finally {
        }
    }
}
