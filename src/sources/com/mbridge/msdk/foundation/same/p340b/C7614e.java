package com.mbridge.msdk.foundation.same.p340b;

import android.util.Log;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7715ad;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: MBridgeDirManager.java */
/* renamed from: com.mbridge.msdk.foundation.same.b.e */
/* loaded from: classes3.dex */
public final class C7614e {

    /* renamed from: c */
    private static C7614e f20541c;

    /* renamed from: a */
    private AbstractC7611b f20542a;

    /* renamed from: b */
    private ArrayList<a> f20543b = new ArrayList<>();

    private C7614e(AbstractC7611b abstractC7611b) {
        this.f20542a = abstractC7611b;
    }

    /* renamed from: a */
    public static synchronized void m25685a(AbstractC7611b abstractC7611b) {
        synchronized (C7614e.class) {
            if (f20541c == null) {
                f20541c = new C7614e(abstractC7611b);
            }
        }
    }

    /* renamed from: a */
    public static synchronized C7614e m25683a() {
        C7614e c7614e;
        synchronized (C7614e.class) {
            if (f20541c == null && C7535b.m25216d().m25238g() != null) {
                C7715ad.m26219a(C7535b.m25216d().m25238g());
            }
            if (f20541c == null) {
                Log.e("MBridgeDirManager", "mDirectoryManager == null");
            }
            c7614e = f20541c;
        }
        return c7614e;
    }

    /* renamed from: a */
    public static File m25684a(EnumC7612c enumC7612c) {
        try {
            if (m25683a() == null || m25683a().f20543b == null || m25683a().f20543b.size() <= 0) {
                return null;
            }
            Iterator<a> it = m25683a().f20543b.iterator();
            while (it.hasNext()) {
                a next = it.next();
                if (next.f20544a.equals(enumC7612c)) {
                    return next.f20545b;
                }
            }
            return null;
        } catch (Throwable th) {
            C7712aa.m26196b("MBridgeDirManager", th.getMessage(), th);
            return null;
        }
    }

    /* renamed from: b */
    public static String m25687b(EnumC7612c enumC7612c) {
        File m25684a = m25684a(enumC7612c);
        if (m25684a != null) {
            return m25684a.getAbsolutePath();
        }
        return null;
    }

    /* renamed from: b */
    public final boolean m25688b() {
        return m25686a(this.f20542a.m25680a());
    }

    /* renamed from: a */
    private boolean m25686a(C7610a c7610a) {
        String str;
        C7610a m25678c = c7610a.m25678c();
        if (m25678c == null) {
            str = c7610a.m25677b();
        } else {
            File m25684a = m25684a(m25678c.m25672a());
            if (m25684a == null) {
                return false;
            }
            str = m25684a.getAbsolutePath() + File.separator + c7610a.m25677b();
        }
        File file = new File(str);
        if (!(!file.exists() ? file.mkdirs() : true)) {
            return false;
        }
        this.f20543b.add(new a(c7610a.m25672a(), file));
        List<C7610a> m25679d = c7610a.m25679d();
        if (m25679d != null) {
            Iterator<C7610a> it = m25679d.iterator();
            while (it.hasNext()) {
                if (!m25686a(it.next())) {
                    return false;
                }
            }
        }
        return true;
    }

    /* compiled from: MBridgeDirManager.java */
    /* renamed from: com.mbridge.msdk.foundation.same.b.e$a */
    private static final class a {

        /* renamed from: a */
        public EnumC7612c f20544a;

        /* renamed from: b */
        public File f20545b;

        public a(EnumC7612c enumC7612c, File file) {
            this.f20544a = enumC7612c;
            this.f20545b = file;
        }
    }
}
