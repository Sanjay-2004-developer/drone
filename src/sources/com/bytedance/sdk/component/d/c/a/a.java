package com.bytedance.sdk.component.d.c.a;

import android.content.Context;
import android.os.Environment;
import android.os.StatFs;
import com.cooingdv.rcufo.tools.IConstants;
import java.io.File;

/* compiled from: CacheConfig.java */
/* loaded from: classes2.dex */
public class a implements com.bytedance.sdk.component.d.b, Cloneable {

    /* renamed from: f, reason: collision with root package name */
    private static volatile com.bytedance.sdk.component.d.b f3411f;

    /* renamed from: a, reason: collision with root package name */
    private long f3412a;

    /* renamed from: b, reason: collision with root package name */
    private int f3413b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f3414c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f3415d;

    /* renamed from: e, reason: collision with root package name */
    private File f3416e;

    @Override // com.bytedance.sdk.component.d.b
    public boolean f() {
        return true;
    }

    public a(int i2, long j2, File file) {
        this(i2, j2, i2 != 0, j2 != 0, file);
    }

    public a(int i2, long j2, boolean z, boolean z2, File file) {
        this.f3412a = j2;
        this.f3413b = i2;
        this.f3414c = z;
        this.f3415d = z2;
        this.f3416e = file;
    }

    @Override // com.bytedance.sdk.component.d.b
    public long a() {
        return this.f3412a;
    }

    @Override // com.bytedance.sdk.component.d.b
    public int b() {
        return this.f3413b;
    }

    @Override // com.bytedance.sdk.component.d.b
    public boolean c() {
        return this.f3414c;
    }

    @Override // com.bytedance.sdk.component.d.b
    public boolean d() {
        return this.f3415d;
    }

    @Override // com.bytedance.sdk.component.d.b
    public File e() {
        return this.f3416e;
    }

    public static void a(Context context, com.bytedance.sdk.component.d.b bVar) {
        if (bVar != null) {
            f3411f = bVar;
        } else {
            f3411f = a(new File(context.getCacheDir(), IConstants.IMAGE));
        }
    }

    public static com.bytedance.sdk.component.d.b a(File file) {
        int min;
        long min2;
        file.mkdirs();
        if (f3411f == null) {
            min = Math.min(Long.valueOf(Runtime.getRuntime().maxMemory()).intValue() / 16, 31457280);
            min2 = Math.min(h() / 16, 41943040L);
        } else {
            min = Math.min(f3411f.b() / 2, 31457280);
            min2 = Math.min(f3411f.a() / 2, 41943040L);
        }
        return new a(Math.max(min, 26214400), Math.max(min2, 20971520L), file);
    }

    public static com.bytedance.sdk.component.d.b g() {
        return f3411f;
    }

    private static long h() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return statFs.getAvailableBlocks() * statFs.getBlockSize();
    }
}
