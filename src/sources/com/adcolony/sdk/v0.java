package com.adcolony.sdk;

import android.content.Context;
import android.os.StatFs;
import com.adcolony.sdk.e0;
import java.io.File;

/* loaded from: classes.dex */
class v0 {

    /* renamed from: a, reason: collision with root package name */
    private String f707a;

    /* renamed from: b, reason: collision with root package name */
    private String f708b;

    /* renamed from: c, reason: collision with root package name */
    private String f709c;

    /* renamed from: d, reason: collision with root package name */
    private String f710d;

    /* renamed from: e, reason: collision with root package name */
    private File f711e;

    /* renamed from: f, reason: collision with root package name */
    private File f712f;

    /* renamed from: g, reason: collision with root package name */
    private File f713g;

    v0() {
    }

    private long b(StatFs statFs) {
        return statFs.getAvailableBlocksLong();
    }

    private long c(StatFs statFs) {
        return d(statFs);
    }

    private long d(StatFs statFs) {
        return statFs.getBlockSizeLong();
    }

    double a(String str) {
        try {
            StatFs statFs = new StatFs(str);
            return a(statFs) * c(statFs);
        } catch (RuntimeException unused) {
            return 0.0d;
        }
    }

    boolean e() {
        k b2 = a.b();
        this.f707a = f() + "/adc3/";
        this.f708b = this.f707a + "media/";
        File file = new File(this.f708b);
        this.f711e = file;
        if (!file.isDirectory()) {
            this.f711e.delete();
            this.f711e.mkdirs();
        }
        if (!this.f711e.isDirectory()) {
            b2.b(true);
            return false;
        }
        if (a(this.f708b) < 2.097152E7d) {
            new e0.a().a("Not enough memory available at media path, disabling AdColony.").a(e0.f363f);
            b2.b(true);
            return false;
        }
        this.f709c = f() + "/adc3/data/";
        File file2 = new File(this.f709c);
        this.f712f = file2;
        if (!file2.isDirectory()) {
            this.f712f.delete();
        }
        this.f712f.mkdirs();
        this.f710d = this.f707a + "tmp/";
        File file3 = new File(this.f710d);
        this.f713g = file3;
        if (!file3.isDirectory()) {
            this.f713g.delete();
            this.f713g.mkdirs();
        }
        return true;
    }

    String f() {
        Context a2 = a.a();
        return a2 == null ? "" : a2.getFilesDir().getAbsolutePath();
    }

    f1 g() {
        if (!new File(a() + "AppVersion").exists()) {
            return c0.b();
        }
        return c0.c(a() + "AppVersion");
    }

    boolean h() {
        File file = this.f711e;
        if (file == null || this.f712f == null || this.f713g == null) {
            return false;
        }
        if (!file.isDirectory()) {
            this.f711e.delete();
        }
        if (!this.f712f.isDirectory()) {
            this.f712f.delete();
        }
        if (!this.f713g.isDirectory()) {
            this.f713g.delete();
        }
        this.f711e.mkdirs();
        this.f712f.mkdirs();
        this.f713g.mkdirs();
        return true;
    }

    String b() {
        return this.f709c;
    }

    String c() {
        return this.f708b;
    }

    String d() {
        return this.f710d;
    }

    private long a(StatFs statFs) {
        return b(statFs);
    }

    void a(f1 f1Var) {
        c0.j(f1Var, a() + "AppVersion");
    }

    String a() {
        return this.f707a;
    }
}
