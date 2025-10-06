package com.mbridge.msdk.foundation.tools;

import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.controller.C7536c;
import com.mbridge.msdk.foundation.same.p340b.C7614e;
import com.mbridge.msdk.foundation.same.p340b.EnumC7612c;
import com.mbridge.msdk.foundation.same.p341c.C7621f;
import com.mbridge.msdk.foundation.same.p344f.C7630b;
import com.mbridge.msdk.p312c.C7353e;
import com.mbridge.msdk.p312c.C7354f;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: SameFileTool.java */
/* renamed from: com.mbridge.msdk.foundation.tools.y */
/* loaded from: classes3.dex */
public final class C7750y extends C7733h {
    /* renamed from: c */
    private static long m26486c(File file) throws Exception {
        long j2 = 0;
        FileInputStream fileInputStream = null;
        try {
            try {
                try {
                    if (file.exists()) {
                        FileInputStream fileInputStream2 = new FileInputStream(file);
                        try {
                            j2 = fileInputStream2.available();
                            fileInputStream = fileInputStream2;
                        } catch (Exception e2) {
                            e = e2;
                            fileInputStream = fileInputStream2;
                            e.printStackTrace();
                            if (fileInputStream != null) {
                                fileInputStream.close();
                            }
                            return j2;
                        } catch (Throwable th) {
                            th = th;
                            fileInputStream = fileInputStream2;
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (Exception e3) {
                                    e3.printStackTrace();
                                }
                            }
                            throw th;
                        }
                    } else {
                        file.createNewFile();
                        C7712aa.m26198d("获取文件大小", "文件不存在!");
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception e4) {
                e = e4;
            }
            if (fileInputStream != null) {
                fileInputStream.close();
            }
        } catch (Exception e5) {
            e5.printStackTrace();
        }
        return j2;
    }

    /* renamed from: d */
    private static long m26488d(File file) throws Exception {
        long m26486c;
        File[] listFiles = file.listFiles();
        long j2 = 0;
        if (listFiles != null) {
            for (int i2 = 0; i2 < listFiles.length; i2++) {
                if (listFiles[i2].isDirectory()) {
                    m26486c = m26488d(listFiles[i2]);
                } else {
                    m26486c = m26486c(listFiles[i2]);
                }
                j2 += m26486c;
            }
        }
        return j2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0041, code lost:
    
        if (r1 == null) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0050 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String m26475a(java.io.File r4) {
        /*
            r0 = 0
            if (r4 != 0) goto L4
            return r0
        L4:
            java.io.BufferedReader r1 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L39 java.io.IOException -> L3b
            java.io.FileReader r2 = new java.io.FileReader     // Catch: java.lang.Throwable -> L39 java.io.IOException -> L3b
            r2.<init>(r4)     // Catch: java.lang.Throwable -> L39 java.io.IOException -> L3b
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L39 java.io.IOException -> L3b
            java.lang.StringBuffer r4 = new java.lang.StringBuffer     // Catch: java.io.IOException -> L36 java.lang.Throwable -> L4c
            r4.<init>()     // Catch: java.io.IOException -> L36 java.lang.Throwable -> L4c
        L13:
            java.lang.String r2 = r1.readLine()     // Catch: java.io.IOException -> L34 java.lang.Throwable -> L4c
            if (r2 == 0) goto L2e
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.io.IOException -> L34 java.lang.Throwable -> L4c
            r3.<init>()     // Catch: java.io.IOException -> L34 java.lang.Throwable -> L4c
            r3.append(r2)     // Catch: java.io.IOException -> L34 java.lang.Throwable -> L4c
            java.lang.String r2 = "\n"
            r3.append(r2)     // Catch: java.io.IOException -> L34 java.lang.Throwable -> L4c
            java.lang.String r2 = r3.toString()     // Catch: java.io.IOException -> L34 java.lang.Throwable -> L4c
            r4.append(r2)     // Catch: java.io.IOException -> L34 java.lang.Throwable -> L4c
            goto L13
        L2e:
            r1.close()     // Catch: java.io.IOException -> L32
            goto L44
        L32:
            goto L44
        L34:
            r2 = move-exception
            goto L3e
        L36:
            r2 = move-exception
            r4 = r0
            goto L3e
        L39:
            r4 = move-exception
            goto L4e
        L3b:
            r2 = move-exception
            r4 = r0
            r1 = r4
        L3e:
            r2.printStackTrace()     // Catch: java.lang.Throwable -> L4c
            if (r1 == 0) goto L44
            goto L2e
        L44:
            if (r4 == 0) goto L4b
            java.lang.String r4 = r4.toString()
            return r4
        L4b:
            return r0
        L4c:
            r4 = move-exception
            r0 = r1
        L4e:
            if (r0 == 0) goto L53
            r0.close()     // Catch: java.io.IOException -> L53
        L53:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.tools.C7750y.m26475a(java.io.File):java.lang.String");
    }

    /* renamed from: a */
    public static boolean m26480a(String str) {
        if (C7621f.m25734a(str)) {
            return false;
        }
        File file = new File(str);
        return file.exists() && file.isFile();
    }

    /* renamed from: b */
    public static File[] m26485b(String str) {
        try {
            File file = new File(str);
            if (file.exists()) {
                return file.listFiles();
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static void m26477a() {
        new Thread(new Runnable() { // from class: com.mbridge.msdk.foundation.tools.y.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    if (C7535b.m25216d().m25238g() != null) {
                        String m25687b = C7614e.m25687b(EnumC7612c.MBRIDGE_VC);
                        try {
                            File file = new File(m25687b);
                            if (file.exists() && file.isDirectory()) {
                                for (File file2 : C7750y.m26485b(m25687b)) {
                                    if (file2.exists() && file2.isFile()) {
                                        file2.delete();
                                    }
                                }
                            }
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                    }
                } catch (Exception e3) {
                    if (MBridgeConstans.DEBUG) {
                        e3.printStackTrace();
                    }
                }
            }
        }).start();
    }

    /* renamed from: c */
    public static void m26487c(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            C7353e m24393b = C7354f.m24384a().m24393b(C7535b.m25216d().m25239h());
            if (m24393b == null) {
                m24393b = C7354f.m24384a().m24392b();
            }
            long currentTimeMillis = System.currentTimeMillis() - (m24393b.m24258R() * 1000);
            File file = new File(str);
            if (file.exists() && file.isDirectory()) {
                long currentTimeMillis2 = System.currentTimeMillis();
                File[] listFiles = file.listFiles();
                if (listFiles != null) {
                    for (File file2 : listFiles) {
                        if (file2.lastModified() + currentTimeMillis < currentTimeMillis2) {
                            m26482b(file2);
                            try {
                                File file3 = new File(str + ".zip");
                                if (file3.exists() && file3.isFile()) {
                                    m26482b(file3);
                                }
                            } catch (Exception unused) {
                            }
                        }
                    }
                }
            }
        } catch (Exception unused2) {
        }
    }

    /* renamed from: b */
    public static void m26484b() {
        Runnable runnable = new Runnable() { // from class: com.mbridge.msdk.foundation.tools.y.2
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    C7353e m24393b = C7354f.m24384a().m24393b(C7535b.m25216d().m25239h());
                    if (m24393b == null) {
                        m24393b = C7354f.m24384a().m24392b();
                    }
                    C7750y.m26479a(C7614e.m25687b(EnumC7612c.MBRIDGE_RES_MANAGER_DIR), m24393b.m24320d());
                    C7750y.m26478a(System.currentTimeMillis() - (m24393b.m24258R() * 1000));
                } catch (Exception e2) {
                    if (MBridgeConstans.DEBUG) {
                        e2.printStackTrace();
                    }
                }
            }
        };
        C7536c.m25244a();
        C7630b.m25751a().execute(runnable);
    }

    /* renamed from: b */
    public static String m26482b(File file) {
        try {
            if (file.isFile()) {
                file.delete();
                return "";
            }
            if (!file.isDirectory()) {
                return "";
            }
            File[] listFiles = file.listFiles();
            if (listFiles != null && listFiles.length != 0) {
                for (File file2 : listFiles) {
                    m26482b(file2);
                }
                file.delete();
                return "";
            }
            file.delete();
            return "";
        } catch (Exception e2) {
            return e2.getMessage();
        }
    }

    /* renamed from: e */
    private static ArrayList<File> m26490e(File file) {
        ArrayList<File> arrayList = new ArrayList<>();
        for (File file2 : file.listFiles(new FileFilter() { // from class: com.mbridge.msdk.foundation.tools.y.3
            @Override // java.io.FileFilter
            public final boolean accept(File file3) {
                return !file3.isHidden() || file3.isDirectory();
            }
        })) {
            if (!file2.isDirectory()) {
                arrayList.add(file2);
            } else {
                arrayList.addAll(m26490e(file2));
            }
        }
        return arrayList;
    }

    /* renamed from: e */
    private static void m26491e(String str) {
        try {
            ArrayList<File> m26490e = m26490e(new File(str));
            Collections.sort(m26490e, new Comparator<File>() { // from class: com.mbridge.msdk.foundation.tools.y.4
                @Override // java.util.Comparator
                public final boolean equals(Object obj) {
                    return true;
                }

                @Override // java.util.Comparator
                public final /* synthetic */ int compare(File file, File file2) {
                    long lastModified = file.lastModified() - file2.lastModified();
                    if (lastModified > 0) {
                        return 1;
                    }
                    return lastModified == 0 ? 0 : -1;
                }
            });
            int size = (m26490e.size() - 1) / 2;
            for (int i2 = 0; i2 < size; i2++) {
                File file = m26490e.get(i2);
                if (file.exists() && file.isFile()) {
                    file.delete();
                }
            }
        } catch (Exception unused) {
            C7712aa.m26198d("SameFileTool", "del memory failed");
        }
    }

    /* renamed from: a */
    public static void m26478a(long j2) {
        try {
            Iterator<File> it = m26490e(new File(C7614e.m25687b(EnumC7612c.MBRIDGE_RES_MANAGER_DIR))).iterator();
            while (it.hasNext()) {
                File next = it.next();
                if (next.lastModified() < j2 && next.exists() && next.isFile()) {
                    next.delete();
                }
            }
        } catch (Throwable th) {
            C7712aa.m26196b("SameFileTool", th.getMessage(), th);
        }
    }

    /* renamed from: a */
    public static boolean m26481a(byte[] bArr, File file) {
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                if (file.getParentFile() != null && !file.exists()) {
                    file.getParentFile().mkdirs();
                }
                fileOutputStream = new FileOutputStream(file);
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            fileOutputStream.write(bArr);
            try {
                fileOutputStream.close();
                return true;
            } catch (IOException e3) {
                e3.printStackTrace();
                return true;
            }
        } catch (Exception e4) {
            e = e4;
            fileOutputStream2 = fileOutputStream;
            e.printStackTrace();
            if (fileOutputStream2 == null) {
                return false;
            }
            try {
                fileOutputStream2.close();
                return false;
            } catch (IOException e5) {
                e5.printStackTrace();
                return false;
            }
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException e6) {
                    e6.printStackTrace();
                }
            }
            throw th;
        }
    }

    /* renamed from: d */
    public static String m26489d(String str) {
        return !TextUtils.isEmpty(str) ? SameMD5.getMD5(C7723al.m26321b(str.trim())) : "";
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x00ef, code lost:
    
        r10.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x00f3, code lost:
    
        r10 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x00f4, code lost:
    
        r10.printStackTrace();
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0119, code lost:
    
        r3.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x011c, code lost:
    
        if (r10 == null) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x011e, code lost:
    
        r10.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x0122, code lost:
    
        r10 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x0123, code lost:
    
        r10.printStackTrace();
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x00ed, code lost:
    
        if (r10 == null) goto L74;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String m26476a(java.lang.String r10, java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 369
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.tools.C7750y.m26476a(java.lang.String, java.lang.String):java.lang.String");
    }

    /* renamed from: b */
    public static List<String> m26483b(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        try {
        } catch (Exception e2) {
            C7712aa.m26198d("SameFileTool", e2.getMessage());
        }
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            File file = new File(str + File.separator + "template_config.json");
            if (file.isFile() && file.exists()) {
                String m26475a = m26475a(file);
                if (TextUtils.isEmpty(m26475a)) {
                    return arrayList;
                }
                try {
                    JSONArray jSONArray = new JSONArray(m26475a);
                    for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                        JSONObject jSONObject = jSONArray.getJSONObject(i2);
                        if (jSONObject != null && str2.equals(jSONObject.optString("xml_type"))) {
                            arrayList.add(str + File.separator + jSONObject.optString("name"));
                            if (jSONObject.has("ext_template")) {
                                jSONObject.put("folder_dir", str);
                                arrayList.add(jSONObject.toString());
                            }
                        }
                    }
                    return arrayList;
                } catch (JSONException e3) {
                    C7712aa.m26198d("SameFileTool", e3.getMessage());
                    return arrayList;
                }
            }
            arrayList.add(str);
        }
        return arrayList;
    }

    /* renamed from: a */
    static /* synthetic */ void m26479a(String str, int i2) {
        try {
            if (m26488d(new File(str)) > i2 * 1048576) {
                m26491e(str);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        } catch (Throwable unused) {
            C7712aa.m26198d("SameFileTool", "clean memory failed");
        }
    }
}
