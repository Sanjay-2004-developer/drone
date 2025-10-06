package com.mbridge.msdk.foundation.tools;

import android.content.Context;
import android.os.Environment;
import android.os.StatFs;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.same.p340b.C7613d;
import com.mbridge.msdk.foundation.same.p340b.C7614e;
import java.io.File;
import java.util.UUID;

/* compiled from: SameSDCardTool.java */
/* renamed from: com.mbridge.msdk.foundation.tools.ad */
/* loaded from: classes3.dex */
public final class C7715ad {

    /* renamed from: a */
    static boolean f21081a = false;

    /* renamed from: b */
    static String f21082b = "";

    /* renamed from: c */
    public static char[] f21083c = {'P', 'a', 'c', 'k', 'a', 'g', 'e', 'M', 'a', 'n', 'a', 'g', 'e', 'r'};

    /* renamed from: d */
    private static boolean f21084d = false;

    /* renamed from: e */
    private static int f21085e = -1;

    /* renamed from: f */
    private static int f21086f = -1;

    /* renamed from: g */
    private static int f21087g = -1;

    /* renamed from: h */
    private static int f21088h = -1;

    /* renamed from: a */
    public static void m26219a(Context context) {
        if (f21084d) {
            return;
        }
        try {
            try {
                f21082b = context.getFilesDir().getAbsolutePath() + File.separator;
                f21081a = false;
                m26221b(context);
            } catch (Exception unused) {
                f21082b = context.getFilesDir().getAbsolutePath() + File.separator;
                m26221b(context);
            }
        } catch (Exception unused2) {
        }
        f21084d = true;
    }

    /* renamed from: b */
    private static void m26221b(Context context) {
        C7614e.m25685a(new C7613d(m26222c(context)));
        C7614e.m25683a().m25688b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0066, code lost:
    
        if ((m26224d() > com.cooingdv.rcufo.tools.IConstants.DEFAULT_VIDEO_SIZE) == false) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String m26222c(android.content.Context r7) {
        /*
            r0 = 0
            java.io.File r1 = r7.getExternalFilesDir(r0)     // Catch: java.lang.Throwable -> Lc
            if (r1 == 0) goto L14
            java.io.File r1 = m26218a(r1)     // Catch: java.lang.Throwable -> Lc
            goto L15
        Lc:
            r1 = move-exception
            java.lang.String r2 = "common-exception"
            java.lang.String r3 = "hasSDCard is failed"
            com.mbridge.msdk.foundation.tools.C7712aa.m26196b(r2, r3, r1)
        L14:
            r1 = r0
        L15:
            boolean r2 = com.mbridge.msdk.foundation.tools.C7715ad.f21081a
            if (r2 == 0) goto L69
            if (r1 != 0) goto L58
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.io.File r2 = android.os.Environment.getExternalStorageDirectory()
            java.lang.String r2 = r2.getPath()
            r1.append(r2)
            java.lang.String r2 = java.io.File.separator
            r1.append(r2)
            java.lang.String r2 = "Android"
            r1.append(r2)
            java.lang.String r2 = java.io.File.separator
            r1.append(r2)
            java.lang.String r2 = "data"
            r1.append(r2)
            java.lang.String r2 = java.io.File.separator
            r1.append(r2)
            java.lang.String r2 = r7.getPackageName()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.io.File r2 = new java.io.File
            r2.<init>(r1)
            java.io.File r1 = m26218a(r2)
        L58:
            long r2 = m26224d()
            r4 = 31457280(0x1e00000, double:1.55419614E-316)
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 <= 0) goto L65
            r2 = 1
            goto L66
        L65:
            r2 = 0
        L66:
            if (r2 != 0) goto L69
            goto L6a
        L69:
            r0 = r1
        L6a:
            if (r0 == 0) goto L72
            boolean r1 = r0.exists()
            if (r1 != 0) goto L7a
        L72:
            java.io.File r7 = r7.getFilesDir()
            java.io.File r0 = r7.getAbsoluteFile()
        L7a:
            java.lang.String r7 = r0.getAbsolutePath()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.tools.C7715ad.m26222c(android.content.Context):java.lang.String");
    }

    /* renamed from: a */
    private static File m26218a(File file) {
        File file2 = new File(file, UUID.randomUUID() + "");
        if (file2.exists()) {
            file2.delete();
        }
        if (!file2.mkdirs()) {
            return null;
        }
        file2.delete();
        return file.getAbsoluteFile();
    }

    /* renamed from: c */
    private static boolean m26223c() {
        try {
            return "mounted".equals(Environment.getExternalStorageState());
        } catch (Exception unused) {
            C7712aa.m26198d("", "hasSDCard is failed");
            return false;
        }
    }

    /* renamed from: a */
    public static int m26217a() {
        try {
            Context m25238g = C7535b.m25216d().m25238g();
            long longValue = ((Long) C7720ai.m26316b(m25238g, "freeExternalSize", 0L)).longValue();
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - longValue > 1800000 || f21086f == -1) {
                f21086f = Long.valueOf((m26224d() / 1000) / 1000).intValue();
                C7720ai.m26315a(m25238g, "freeExternalSize", Long.valueOf(currentTimeMillis));
            }
        } catch (Throwable th) {
            C7712aa.m26196b("SameSDCardTool", th.getMessage(), th);
        }
        return f21086f;
    }

    /* renamed from: d */
    private static long m26224d() {
        if (m26223c()) {
            try {
                StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
                return statFs.getAvailableBlocks() * statFs.getBlockSize();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return 0L;
    }

    /* renamed from: b */
    public static int m26220b() {
        if (f21085e == -1) {
            try {
                f21085e = new Long((m26225e() / 1000) / 1000).intValue();
            } catch (Throwable th) {
                C7712aa.m26196b("SameSDCardTool", th.getMessage(), th);
            }
        }
        return f21085e;
    }

    /* renamed from: e */
    private static long m26225e() {
        if (m26223c()) {
            try {
                StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
                return statFs.getBlockCount() * statFs.getBlockSize();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return 0L;
    }
}
