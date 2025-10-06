package com.bytedance.sdk.component.adexpress.p160a.p162b;

import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.p160a.p163c.C2145a;
import com.bytedance.sdk.component.utils.C2521e;
import com.bytedance.sdk.component.utils.C2528l;
import com.cooingdv.rcufo.tools.IConstants;
import com.ironsource.sdk.constants.C7199b;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Iterator;
import org.json.JSONObject;

/* compiled from: Version.java */
/* renamed from: com.bytedance.sdk.component.adexpress.a.b.f */
/* loaded from: classes2.dex */
public class C2144f {

    /* renamed from: a */
    private static C2145a f6946a;

    /* renamed from: a */
    public static void m11293a() {
        FileInputStream fileInputStream = null;
        try {
            File file = new File(C2141c.m11260f(), "temp_pkg_info.json");
            Long valueOf = Long.valueOf(file.length());
            if (valueOf.longValue() > 0 && file.exists() && file.isFile()) {
                byte[] bArr = new byte[valueOf.intValue()];
                FileInputStream fileInputStream2 = new FileInputStream(file);
                try {
                    fileInputStream2.read(bArr);
                    C2145a m11299a = C2145a.m11299a(new JSONObject(new String(bArr, C7199b.f17716L)));
                    if (m11299a != null) {
                        f6946a = m11299a;
                        C2528l.m13477b(IConstants.VERSION, "old version read success: " + f6946a.m11305b());
                    }
                    fileInputStream = fileInputStream2;
                } catch (Throwable th) {
                    th = th;
                    fileInputStream = fileInputStream2;
                    try {
                        C2528l.m13483c(IConstants.VERSION, "version init error", th);
                        if (fileInputStream == null) {
                            return;
                        }
                        fileInputStream.close();
                    } catch (Throwable th2) {
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (IOException unused) {
                            }
                        }
                        throw th2;
                    }
                }
            } else {
                C2528l.m13477b(IConstants.VERSION, "version pkg json file does not exist");
            }
            if (fileInputStream == null) {
                return;
            }
        } catch (Throwable th3) {
            th = th3;
        }
        try {
            fileInputStream.close();
        } catch (IOException unused2) {
        }
    }

    /* renamed from: b */
    public static synchronized C2145a m11295b() {
        C2145a c2145a;
        synchronized (C2144f.class) {
            c2145a = f6946a;
        }
        return c2145a;
    }

    /* renamed from: a */
    public static synchronized void m11294a(C2145a c2145a) {
        synchronized (C2144f.class) {
            if (c2145a != null) {
                if (c2145a.m11311f()) {
                    f6946a = c2145a;
                }
            }
        }
    }

    /* renamed from: c */
    public static void m11297c() {
        C2145a c2145a = f6946a;
        if (c2145a == null) {
            C2528l.m13477b(IConstants.VERSION, "version save error1");
            return;
        }
        String m11312g = c2145a.m11312g();
        if (TextUtils.isEmpty(m11312g)) {
            C2528l.m13477b(IConstants.VERSION, "version save error2");
            return;
        }
        File file = new File(C2141c.m11260f(), "temp_pkg_info.json");
        File file2 = new File(file + ".tmp");
        if (file2.exists()) {
            file2.delete();
        }
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file2);
                try {
                    fileOutputStream2.write(m11312g.getBytes(C7199b.f17716L));
                    if (file.exists()) {
                        file.delete();
                    }
                    file2.renameTo(file);
                    fileOutputStream2.close();
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    try {
                        C2528l.m13483c(IConstants.VERSION, "version save error3", th);
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                    } catch (Throwable th2) {
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException unused) {
                            }
                        }
                        throw th2;
                    }
                }
            } catch (IOException unused2) {
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: a */
    public static C2145a.a m11292a(String str) {
        if (!TextUtils.isEmpty(str) && m11295b() != null && m11295b().m11310e() != null && m11295b().m11311f()) {
            for (C2145a.a aVar : m11295b().m11310e()) {
                if (aVar.m11313a() != null && aVar.m11313a().equals(str)) {
                    return aVar;
                }
            }
        }
        return null;
    }

    /* renamed from: b */
    public static boolean m11296b(String str) {
        if (m11295b() != null && !TextUtils.isEmpty(m11295b().m11305b())) {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            String m11305b = m11295b().m11305b();
            String[] split = str.split("\\.");
            String[] split2 = m11305b.split("\\.");
            int min = Math.min(split.length, split2.length);
            for (int i2 = 0; i2 < min; i2++) {
                int length = split[i2].length() - split2[i2].length();
                if (length != 0) {
                    return length > 0;
                }
                int compareTo = split[i2].compareTo(split2[i2]);
                if (compareTo > 0) {
                    return true;
                }
                if (compareTo < 0) {
                    return false;
                }
                if (i2 == min - 1) {
                    return split.length > split2.length;
                }
            }
            return false;
        }
        return true;
    }

    /* renamed from: d */
    public static void m11298d() {
        C2145a m11295b = m11295b();
        if (m11295b == null) {
            return;
        }
        File m11260f = C2141c.m11260f();
        try {
            new File(m11260f, "temp_pkg_info.json").delete();
        } catch (Throwable unused) {
        }
        if (m11295b.m11310e() != null) {
            Iterator<C2145a.a> it = m11295b.m11310e().iterator();
            while (it.hasNext()) {
                try {
                    new File(m11260f, C2521e.m13443a(it.next().m11313a())).delete();
                } catch (Throwable unused2) {
                }
            }
        }
        f6946a = null;
    }
}
