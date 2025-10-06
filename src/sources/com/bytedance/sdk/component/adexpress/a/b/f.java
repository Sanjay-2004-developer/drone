package com.bytedance.sdk.component.adexpress.a.b;

import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.a.c.a;
import com.bytedance.sdk.component.utils.l;
import com.cooingdv.rcufo.tools.IConstants;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Iterator;
import org.json.JSONObject;

/* compiled from: Version.java */
/* loaded from: classes2.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    private static com.bytedance.sdk.component.adexpress.a.c.a f2412a;

    public static void a() {
        FileInputStream fileInputStream = null;
        try {
            File file = new File(c.f(), "temp_pkg_info.json");
            Long valueOf = Long.valueOf(file.length());
            if (valueOf.longValue() > 0 && file.exists() && file.isFile()) {
                byte[] bArr = new byte[valueOf.intValue()];
                FileInputStream fileInputStream2 = new FileInputStream(file);
                try {
                    fileInputStream2.read(bArr);
                    com.bytedance.sdk.component.adexpress.a.c.a a2 = com.bytedance.sdk.component.adexpress.a.c.a.a(new JSONObject(new String(bArr, com.ironsource.sdk.constants.b.L)));
                    if (a2 != null) {
                        f2412a = a2;
                        l.b(IConstants.VERSION, "old version read success: " + f2412a.b());
                    }
                    fileInputStream = fileInputStream2;
                } catch (Throwable th) {
                    th = th;
                    fileInputStream = fileInputStream2;
                    try {
                        l.c(IConstants.VERSION, "version init error", th);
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
                l.b(IConstants.VERSION, "version pkg json file does not exist");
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

    public static synchronized com.bytedance.sdk.component.adexpress.a.c.a b() {
        com.bytedance.sdk.component.adexpress.a.c.a aVar;
        synchronized (f.class) {
            aVar = f2412a;
        }
        return aVar;
    }

    public static synchronized void a(com.bytedance.sdk.component.adexpress.a.c.a aVar) {
        synchronized (f.class) {
            if (aVar != null) {
                if (aVar.f()) {
                    f2412a = aVar;
                }
            }
        }
    }

    public static void c() {
        com.bytedance.sdk.component.adexpress.a.c.a aVar = f2412a;
        if (aVar == null) {
            l.b(IConstants.VERSION, "version save error1");
            return;
        }
        String g2 = aVar.g();
        if (TextUtils.isEmpty(g2)) {
            l.b(IConstants.VERSION, "version save error2");
            return;
        }
        File file = new File(c.f(), "temp_pkg_info.json");
        File file2 = new File(file + ".tmp");
        if (file2.exists()) {
            file2.delete();
        }
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file2);
                try {
                    fileOutputStream2.write(g2.getBytes(com.ironsource.sdk.constants.b.L));
                    if (file.exists()) {
                        file.delete();
                    }
                    file2.renameTo(file);
                    fileOutputStream2.close();
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    try {
                        l.c(IConstants.VERSION, "version save error3", th);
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

    public static a.C0107a a(String str) {
        if (!TextUtils.isEmpty(str) && b() != null && b().e() != null && b().f()) {
            for (a.C0107a c0107a : b().e()) {
                if (c0107a.a() != null && c0107a.a().equals(str)) {
                    return c0107a;
                }
            }
        }
        return null;
    }

    public static boolean b(String str) {
        if (b() != null && !TextUtils.isEmpty(b().b())) {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            String b2 = b().b();
            String[] split = str.split("\\.");
            String[] split2 = b2.split("\\.");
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

    public static void d() {
        com.bytedance.sdk.component.adexpress.a.c.a b2 = b();
        if (b2 == null) {
            return;
        }
        File f2 = c.f();
        try {
            new File(f2, "temp_pkg_info.json").delete();
        } catch (Throwable unused) {
        }
        if (b2.e() != null) {
            Iterator<a.C0107a> it = b2.e().iterator();
            while (it.hasNext()) {
                try {
                    new File(f2, com.bytedance.sdk.component.utils.e.a(it.next().a())).delete();
                } catch (Throwable unused2) {
                }
            }
        }
        f2412a = null;
    }
}
