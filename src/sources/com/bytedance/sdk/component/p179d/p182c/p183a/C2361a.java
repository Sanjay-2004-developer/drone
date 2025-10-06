package com.bytedance.sdk.component.p179d.p182c.p183a;

import android.content.Context;
import android.os.Environment;
import android.os.StatFs;
import com.bytedance.sdk.component.p179d.InterfaceC2353b;
import com.cooingdv.rcufo.tools.IConstants;
import java.io.File;

/* compiled from: CacheConfig.java */
/* renamed from: com.bytedance.sdk.component.d.c.a.a */
/* loaded from: classes2.dex */
public class C2361a implements InterfaceC2353b, Cloneable {

    /* renamed from: f */
    private static volatile InterfaceC2353b f8053f;

    /* renamed from: a */
    private long f8054a;

    /* renamed from: b */
    private int f8055b;

    /* renamed from: c */
    private boolean f8056c;

    /* renamed from: d */
    private boolean f8057d;

    /* renamed from: e */
    private File f8058e;

    @Override // com.bytedance.sdk.component.p179d.InterfaceC2353b
    /* renamed from: f */
    public boolean mo12494f() {
        return true;
    }

    public C2361a(int i2, long j2, File file) {
        this(i2, j2, i2 != 0, j2 != 0, file);
    }

    public C2361a(int i2, long j2, boolean z, boolean z2, File file) {
        this.f8054a = j2;
        this.f8055b = i2;
        this.f8056c = z;
        this.f8057d = z2;
        this.f8058e = file;
    }

    @Override // com.bytedance.sdk.component.p179d.InterfaceC2353b
    /* renamed from: a */
    public long mo12489a() {
        return this.f8054a;
    }

    @Override // com.bytedance.sdk.component.p179d.InterfaceC2353b
    /* renamed from: b */
    public int mo12490b() {
        return this.f8055b;
    }

    @Override // com.bytedance.sdk.component.p179d.InterfaceC2353b
    /* renamed from: c */
    public boolean mo12491c() {
        return this.f8056c;
    }

    @Override // com.bytedance.sdk.component.p179d.InterfaceC2353b
    /* renamed from: d */
    public boolean mo12492d() {
        return this.f8057d;
    }

    @Override // com.bytedance.sdk.component.p179d.InterfaceC2353b
    /* renamed from: e */
    public File mo12493e() {
        return this.f8058e;
    }

    /* renamed from: a */
    public static void m12516a(Context context, InterfaceC2353b interfaceC2353b) {
        if (interfaceC2353b != null) {
            f8053f = interfaceC2353b;
        } else {
            f8053f = m12515a(new File(context.getCacheDir(), IConstants.IMAGE));
        }
    }

    /* renamed from: a */
    public static InterfaceC2353b m12515a(File file) {
        int min;
        long min2;
        file.mkdirs();
        if (f8053f == null) {
            min = Math.min(Long.valueOf(Runtime.getRuntime().maxMemory()).intValue() / 16, 31457280);
            min2 = Math.min(m12518h() / 16, 41943040L);
        } else {
            min = Math.min(f8053f.mo12490b() / 2, 31457280);
            min2 = Math.min(f8053f.mo12489a() / 2, 41943040L);
        }
        return new C2361a(Math.max(min, 26214400), Math.max(min2, 20971520L), file);
    }

    /* renamed from: g */
    public static InterfaceC2353b m12517g() {
        return f8053f;
    }

    /* renamed from: h */
    private static long m12518h() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return statFs.getAvailableBlocks() * statFs.getBlockSize();
    }
}
