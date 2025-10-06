package com.adcolony.sdk;

import android.content.Context;
import android.os.StatFs;
import com.adcolony.sdk.C0666e0;
import java.io.File;

/* renamed from: com.adcolony.sdk.v0 */
/* loaded from: classes.dex */
class C0703v0 {

    /* renamed from: a */
    private String f850a;

    /* renamed from: b */
    private String f851b;

    /* renamed from: c */
    private String f852c;

    /* renamed from: d */
    private String f853d;

    /* renamed from: e */
    private File f854e;

    /* renamed from: f */
    private File f855f;

    /* renamed from: g */
    private File f856g;

    C0703v0() {
    }

    /* renamed from: b */
    private long m952b(StatFs statFs) {
        return statFs.getAvailableBlocksLong();
    }

    /* renamed from: c */
    private long m953c(StatFs statFs) {
        return m954d(statFs);
    }

    /* renamed from: d */
    private long m954d(StatFs statFs) {
        return statFs.getBlockSizeLong();
    }

    /* renamed from: a */
    double m955a(String str) {
        try {
            StatFs statFs = new StatFs(str);
            return m951a(statFs) * m953c(statFs);
        } catch (RuntimeException unused) {
            return 0.0d;
        }
    }

    /* renamed from: e */
    boolean m961e() {
        C0680k m159b = C0653a.m159b();
        this.f850a = m962f() + "/adc3/";
        this.f851b = this.f850a + "media/";
        File file = new File(this.f851b);
        this.f854e = file;
        if (!file.isDirectory()) {
            this.f854e.delete();
            this.f854e.mkdirs();
        }
        if (!this.f854e.isDirectory()) {
            m159b.m646b(true);
            return false;
        }
        if (m955a(this.f851b) < 2.097152E7d) {
            new C0666e0.a().m427a("Not enough memory available at media path, disabling AdColony.").m428a(C0666e0.f461f);
            m159b.m646b(true);
            return false;
        }
        this.f852c = m962f() + "/adc3/data/";
        File file2 = new File(this.f852c);
        this.f855f = file2;
        if (!file2.isDirectory()) {
            this.f855f.delete();
        }
        this.f855f.mkdirs();
        this.f853d = this.f850a + "tmp/";
        File file3 = new File(this.f853d);
        this.f856g = file3;
        if (!file3.isDirectory()) {
            this.f856g.delete();
            this.f856g.mkdirs();
        }
        return true;
    }

    /* renamed from: f */
    String m962f() {
        Context m152a = C0653a.m152a();
        return m152a == null ? "" : m152a.getFilesDir().getAbsolutePath();
    }

    /* renamed from: g */
    C0670f1 m963g() {
        if (!new File(m956a() + "AppVersion").exists()) {
            return C0660c0.m323b();
        }
        return C0660c0.m332c(m956a() + "AppVersion");
    }

    /* renamed from: h */
    boolean m964h() {
        File file = this.f854e;
        if (file == null || this.f855f == null || this.f856g == null) {
            return false;
        }
        if (!file.isDirectory()) {
            this.f854e.delete();
        }
        if (!this.f855f.isDirectory()) {
            this.f855f.delete();
        }
        if (!this.f856g.isDirectory()) {
            this.f856g.delete();
        }
        this.f854e.mkdirs();
        this.f855f.mkdirs();
        this.f856g.mkdirs();
        return true;
    }

    /* renamed from: b */
    String m958b() {
        return this.f852c;
    }

    /* renamed from: c */
    String m959c() {
        return this.f851b;
    }

    /* renamed from: d */
    String m960d() {
        return this.f853d;
    }

    /* renamed from: a */
    private long m951a(StatFs statFs) {
        return m952b(statFs);
    }

    /* renamed from: a */
    void m957a(C0670f1 c0670f1) {
        C0660c0.m339j(c0670f1, m956a() + "AppVersion");
    }

    /* renamed from: a */
    String m956a() {
        return this.f850a;
    }
}
