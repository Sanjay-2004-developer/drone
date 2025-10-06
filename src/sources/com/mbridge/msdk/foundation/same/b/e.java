package com.mbridge.msdk.foundation.same.b;

import android.util.Log;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.ad;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: MBridgeDirManager.java */
/* loaded from: classes3.dex */
public final class e {

    /* renamed from: c, reason: collision with root package name */
    private static e f13678c;

    /* renamed from: a, reason: collision with root package name */
    private b f13679a;

    /* renamed from: b, reason: collision with root package name */
    private ArrayList<a> f13680b = new ArrayList<>();

    private e(b bVar) {
        this.f13679a = bVar;
    }

    public static synchronized void a(b bVar) {
        synchronized (e.class) {
            if (f13678c == null) {
                f13678c = new e(bVar);
            }
        }
    }

    public static synchronized e a() {
        e eVar;
        synchronized (e.class) {
            if (f13678c == null && com.mbridge.msdk.foundation.controller.b.d().g() != null) {
                ad.a(com.mbridge.msdk.foundation.controller.b.d().g());
            }
            if (f13678c == null) {
                Log.e("MBridgeDirManager", "mDirectoryManager == null");
            }
            eVar = f13678c;
        }
        return eVar;
    }

    public static File a(c cVar) {
        try {
            if (a() == null || a().f13680b == null || a().f13680b.size() <= 0) {
                return null;
            }
            Iterator<a> it = a().f13680b.iterator();
            while (it.hasNext()) {
                a next = it.next();
                if (next.f13681a.equals(cVar)) {
                    return next.f13682b;
                }
            }
            return null;
        } catch (Throwable th) {
            aa.b("MBridgeDirManager", th.getMessage(), th);
            return null;
        }
    }

    public static String b(c cVar) {
        File a2 = a(cVar);
        if (a2 != null) {
            return a2.getAbsolutePath();
        }
        return null;
    }

    public final boolean b() {
        return a(this.f13679a.a());
    }

    private boolean a(com.mbridge.msdk.foundation.same.b.a aVar) {
        String str;
        com.mbridge.msdk.foundation.same.b.a c2 = aVar.c();
        if (c2 == null) {
            str = aVar.b();
        } else {
            File a2 = a(c2.a());
            if (a2 == null) {
                return false;
            }
            str = a2.getAbsolutePath() + File.separator + aVar.b();
        }
        File file = new File(str);
        if (!(!file.exists() ? file.mkdirs() : true)) {
            return false;
        }
        this.f13680b.add(new a(aVar.a(), file));
        List<com.mbridge.msdk.foundation.same.b.a> d2 = aVar.d();
        if (d2 != null) {
            Iterator<com.mbridge.msdk.foundation.same.b.a> it = d2.iterator();
            while (it.hasNext()) {
                if (!a(it.next())) {
                    return false;
                }
            }
        }
        return true;
    }

    /* compiled from: MBridgeDirManager.java */
    private static final class a {

        /* renamed from: a, reason: collision with root package name */
        public c f13681a;

        /* renamed from: b, reason: collision with root package name */
        public File f13682b;

        public a(c cVar, File file) {
            this.f13681a = cVar;
            this.f13682b = file;
        }
    }
}
