package com.apm.insight.p020l;

import android.text.TextUtils;
import androidx.room.FtsOptions;
import com.apm.insight.C0761c;
import com.apm.insight.C0790i;
import com.apm.insight.CrashType;
import com.apm.insight.entity.C0772a;
import com.apm.insight.entity.C0776e;
import com.apm.insight.entity.Header;
import com.apm.insight.nativecrash.NativeImpl;
import com.apm.insight.p015g.C0784d;
import com.apm.insight.p019k.C0803e;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.apm.insight.l.i */
/* loaded from: classes.dex */
public class C0820i {
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0022, code lost:
    
        if (r18 != false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:3:0x0118, code lost:
    
        if (r18 != false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x011b, code lost:
    
        r3 = "InvalidStack.NoStackAvailable: Catch a crash not OOM without stack.\n";
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x011c, code lost:
    
        r0 = null;
        r5 = null;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.apm.insight.entity.C0772a m1663a(java.io.File r17, boolean r18) {
        /*
            Method dump skipped, instructions count: 311
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.p020l.C0820i.m1663a(java.io.File, boolean):com.apm.insight.entity.a");
    }

    /* renamed from: a */
    public static C0776e m1664a(File file, CrashType crashType) {
        C0772a m1690d = m1690d(file);
        String name = file.getName();
        String substring = name.substring(name.lastIndexOf(95) + 1);
        JSONObject optJSONObject = m1690d.m1343h().optJSONObject("header");
        if (optJSONObject.optString("unique_key", null) == null) {
            try {
                optJSONObject.put("unique_key", "android_" + C0790i.m1479c().m2185a() + "_" + substring + "_" + CrashType.LAUNCH);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        C0776e c0776e = new C0776e();
        c0776e.m1366a(crashType == CrashType.LAUNCH ? C0803e.m1582e() : C0803e.m1578c());
        c0776e.m1368a(m1690d.m1343h());
        c0776e.m1369a(C0803e.m1567a());
        return c0776e;
    }

    /* renamed from: a */
    public static String m1665a(File file, String str) {
        return m1666a(file, str, -1L);
    }

    /* renamed from: a */
    public static String m1666a(File file, String str, long j2) {
        StringBuilder sb = new StringBuilder();
        BufferedReader bufferedReader = null;
        try {
            BufferedReader bufferedReader2 = new BufferedReader(new FileReader(file));
            if (j2 > 0) {
                try {
                    bufferedReader2.skip(j2);
                    bufferedReader2.readLine();
                } catch (Throwable th) {
                    th = th;
                    bufferedReader = bufferedReader2;
                    C0822k.m1698a(bufferedReader);
                    throw th;
                }
            }
            while (true) {
                String readLine = bufferedReader2.readLine();
                if (readLine == null) {
                    C0822k.m1698a(bufferedReader2);
                    return sb.toString();
                }
                if (sb.length() != 0 && str != null) {
                    sb.append(str);
                }
                sb.append(readLine);
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* renamed from: a */
    public static String m1667a(File file, String str, String str2, JSONObject jSONObject, String str3, boolean z) {
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(file, str);
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("url", str2);
            jSONObject2.put("body", jSONObject);
            if (str3 == null) {
                str3 = "";
            }
            jSONObject2.put("dump_file", str3);
            jSONObject2.put("encrypt", z);
            m1675a(file2, jSONObject2, false);
        } catch (IOException e2) {
            e2.printStackTrace();
        } catch (JSONException e3) {
            e3.printStackTrace();
        }
        return file2.getAbsolutePath();
    }

    /* renamed from: a */
    public static String m1668a(File file, String str, String str2, JSONObject jSONObject, boolean z) {
        return m1667a(file, str, str2, jSONObject, null, z);
    }

    /* renamed from: a */
    public static String m1669a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return m1665a(new File(str), str2);
    }

    /* renamed from: a */
    public static JSONArray m1670a(File file, long j2) {
        JSONArray jSONArray = new JSONArray();
        BufferedReader bufferedReader = null;
        try {
            BufferedReader bufferedReader2 = new BufferedReader(new FileReader(file));
            if (j2 > 0) {
                try {
                    bufferedReader2.skip(j2);
                    bufferedReader2.readLine();
                } catch (Throwable th) {
                    th = th;
                    bufferedReader = bufferedReader2;
                    C0822k.m1698a(bufferedReader);
                    throw th;
                }
            }
            while (true) {
                String readLine = bufferedReader2.readLine();
                if (readLine == null) {
                    C0822k.m1698a(bufferedReader2);
                    return jSONArray;
                }
                jSONArray.put(readLine);
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* renamed from: a */
    public static void m1671a(File file, File file2) {
        FileOutputStream fileOutputStream;
        if (file == null || file2 == null) {
            return;
        }
        FileInputStream fileInputStream = null;
        try {
            file2.getParentFile().mkdirs();
            FileInputStream fileInputStream2 = new FileInputStream(file);
            try {
                fileOutputStream = new FileOutputStream(file2);
                try {
                    byte[] bArr = new byte[8192];
                    while (true) {
                        int read = fileInputStream2.read(bArr);
                        if (read <= 0) {
                            break;
                        } else {
                            fileOutputStream.write(bArr, 0, read);
                        }
                    }
                    C0822k.m1698a(fileInputStream2);
                } catch (Exception e2) {
                    e = e2;
                    fileInputStream = fileInputStream2;
                    try {
                        e.printStackTrace();
                        C0822k.m1698a(fileInputStream);
                        C0822k.m1698a(fileOutputStream);
                    } catch (Throwable th) {
                        th = th;
                        C0822k.m1698a(fileInputStream);
                        C0822k.m1698a(fileOutputStream);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream = fileInputStream2;
                    C0822k.m1698a(fileInputStream);
                    C0822k.m1698a(fileOutputStream);
                    throw th;
                }
            } catch (Exception e3) {
                e = e3;
                fileOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = null;
            }
        } catch (Exception e4) {
            e = e4;
            fileOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
        }
        C0822k.m1698a(fileOutputStream);
    }

    /* renamed from: a */
    public static void m1672a(File file, String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        file.getParentFile().mkdirs();
        FileOutputStream fileOutputStream = null;
        try {
            FileOutputStream fileOutputStream2 = new FileOutputStream(file, z);
            try {
                fileOutputStream2.write(str.getBytes());
                fileOutputStream2.flush();
                C0822k.m1698a(fileOutputStream2);
            } catch (Throwable th) {
                th = th;
                fileOutputStream = fileOutputStream2;
                C0822k.m1698a(fileOutputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* renamed from: a */
    public static void m1673a(File file, Map<String, String> map) {
        Properties properties;
        FileOutputStream fileOutputStream;
        if (map == null || map.isEmpty()) {
            return;
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                properties = new Properties();
                fileOutputStream = new FileOutputStream(file);
            } catch (IOException e2) {
                e = e2;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                properties.setProperty(entry.getKey(), entry.getValue());
            }
            properties.store(fileOutputStream, "no");
            C0822k.m1698a(fileOutputStream);
        } catch (IOException e3) {
            e = e3;
            fileOutputStream2 = fileOutputStream;
            C0828q.m1779b((Throwable) e);
            C0822k.m1698a(fileOutputStream2);
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            C0822k.m1698a(fileOutputStream2);
            throw th;
        }
    }

    /* renamed from: a */
    public static void m1674a(File file, JSONArray jSONArray, boolean z) {
        if (jSONArray == null) {
            return;
        }
        file.getParentFile().mkdirs();
        BufferedWriter bufferedWriter = null;
        try {
            BufferedWriter bufferedWriter2 = new BufferedWriter(new FileWriter(file));
            try {
                C0824m.m1714a(jSONArray, bufferedWriter2);
                C0822k.m1698a(bufferedWriter2);
            } catch (Throwable unused) {
                bufferedWriter = bufferedWriter2;
                C0822k.m1698a(bufferedWriter);
            }
        } catch (Throwable unused2) {
        }
    }

    /* renamed from: a */
    public static void m1675a(File file, JSONObject jSONObject, boolean z) {
        if (jSONObject == null) {
            return;
        }
        file.getParentFile().mkdirs();
        BufferedWriter bufferedWriter = null;
        try {
            BufferedWriter bufferedWriter2 = new BufferedWriter(new FileWriter(file));
            try {
                C0824m.m1716a(jSONObject, bufferedWriter2);
                C0822k.m1698a(bufferedWriter2);
            } catch (Throwable unused) {
                bufferedWriter = bufferedWriter2;
                C0822k.m1698a(bufferedWriter);
            }
        } catch (Throwable unused2) {
        }
    }

    /* renamed from: a */
    public static void m1676a(OutputStream outputStream, File... fileArr) {
        ZipOutputStream zipOutputStream = null;
        try {
            ZipOutputStream zipOutputStream2 = new ZipOutputStream(outputStream);
            try {
                zipOutputStream2.putNextEntry(new ZipEntry("/"));
                for (File file : fileArr) {
                    m1678a(zipOutputStream2, file);
                }
                C0822k.m1698a(zipOutputStream2);
            } catch (Throwable th) {
                th = th;
                zipOutputStream = zipOutputStream2;
                C0822k.m1698a(zipOutputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* renamed from: a */
    private static void m1677a(String str, File file) {
        ZipOutputStream zipOutputStream = null;
        try {
            new File(str).getParentFile().mkdirs();
            ZipOutputStream zipOutputStream2 = new ZipOutputStream(new FileOutputStream(str));
            try {
                m1679a(zipOutputStream2, file, "");
                C0822k.m1698a(zipOutputStream2);
            } catch (Throwable th) {
                th = th;
                zipOutputStream = zipOutputStream2;
                C0822k.m1698a(zipOutputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* renamed from: a */
    private static void m1678a(ZipOutputStream zipOutputStream, File file) {
        if (file == null || !file.exists()) {
            return;
        }
        File[] listFiles = file.isDirectory() ? file.listFiles() : new File[]{file};
        if (listFiles == null) {
            return;
        }
        for (File file2 : listFiles) {
            m1679a(zipOutputStream, file2, file2.getName());
        }
    }

    /* renamed from: a */
    private static void m1679a(ZipOutputStream zipOutputStream, File file, String str) {
        if (file == null || !file.exists()) {
            return;
        }
        if (file.isDirectory()) {
            File[] listFiles = file.listFiles();
            if (listFiles == null) {
                return;
            }
            zipOutputStream.putNextEntry(new ZipEntry(str + "/"));
            String str2 = str.length() == 0 ? "" : str + "/";
            for (int i2 = 0; i2 < listFiles.length; i2++) {
                m1679a(zipOutputStream, listFiles[i2], str2 + listFiles[i2].getName());
            }
            return;
        }
        zipOutputStream.putNextEntry(new ZipEntry(str));
        FileInputStream fileInputStream = null;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(file);
            try {
                byte[] bArr = new byte[4096];
                while (true) {
                    int read = fileInputStream2.read(bArr);
                    if (-1 == read) {
                        C0822k.m1698a(fileInputStream2);
                        return;
                    }
                    zipOutputStream.write(bArr, 0, read);
                }
            } catch (Throwable th) {
                th = th;
                fileInputStream = fileInputStream2;
                C0822k.m1698a(fileInputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* renamed from: a */
    public static boolean m1680a(File file) {
        boolean m1680a;
        boolean z = true;
        if (!file.exists()) {
            return true;
        }
        if (!file.canWrite()) {
            return false;
        }
        if (file.isFile()) {
            return file.delete();
        }
        if (!file.isDirectory()) {
            return true;
        }
        File[] listFiles = file.listFiles();
        for (int i2 = 0; listFiles != null && i2 < listFiles.length; i2++) {
            if (!listFiles[i2].isFile()) {
                m1680a = m1680a(listFiles[i2]);
            } else if (listFiles[i2].canWrite()) {
                m1680a = listFiles[i2].delete();
            } else {
                z = false;
            }
            z &= m1680a;
        }
        return z & file.delete();
    }

    /* renamed from: a */
    public static boolean m1681a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return m1680a(new File(str));
    }

    /* renamed from: a */
    public static boolean m1682a(JSONArray jSONArray) {
        return jSONArray == null || jSONArray.length() == 0;
    }

    /* renamed from: b */
    public static JSONArray m1683b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return m1670a(new File(str), -1L);
    }

    /* renamed from: b */
    public static JSONArray m1684b(String str, String str2) {
        JSONArray jSONArray = new JSONArray();
        if (str != null && str2 != null) {
            for (String str3 : str.split(str2)) {
                jSONArray.put(str3);
            }
        }
        return jSONArray;
    }

    /* renamed from: b */
    public static void m1685b(File file, JSONObject jSONObject, boolean z) {
        BufferedWriter bufferedWriter;
        if (jSONObject == null) {
            return;
        }
        file.getParentFile().mkdirs();
        BufferedWriter bufferedWriter2 = null;
        try {
            bufferedWriter = new BufferedWriter(new FileWriter(file));
        } catch (Throwable th) {
            th = th;
        }
        try {
            C0824m.m1716a(jSONObject, bufferedWriter);
            C0822k.m1698a(bufferedWriter);
        } catch (Throwable th2) {
            th = th2;
            bufferedWriter2 = bufferedWriter;
            try {
                try {
                    jSONObject.put("err_write", th.toString());
                    C0772a.m1311a(jSONObject, "filters", "err_write", th.getLocalizedMessage());
                } finally {
                    C0822k.m1698a(bufferedWriter2);
                }
            } catch (JSONException unused) {
            }
            C0761c.m1259a().m1267a("NPTH_CATCH", th);
        }
    }

    /* renamed from: b */
    public static boolean m1686b(File file) {
        String[] list = file.list();
        return list == null || list.length == 0;
    }

    /* renamed from: c */
    public static String m1687c(File file) {
        return m1665a(file, "\n");
    }

    /* renamed from: c */
    public static String m1688c(String str) {
        return m1669a(str, "\n");
    }

    /* renamed from: c */
    public static void m1689c(String str, String str2) {
        m1677a(str2, new File(str));
    }

    /* renamed from: d */
    public static C0772a m1690d(File file) {
        C0772a m1663a = m1663a(new File(file, "logEventStack"), file.getName().contains("oom"));
        boolean z = false;
        for (int i2 = 0; i2 < C0784d.m1423a(); i2++) {
            File m1735a = C0826o.m1735a(file, "." + i2);
            if (m1735a.exists()) {
                try {
                    m1663a.m1337c(new JSONObject(m1688c(m1735a.getAbsolutePath())));
                    z = true;
                } catch (Throwable unused) {
                }
            }
        }
        m1663a.m1324a("crash_type", z ? "step" : FtsOptions.TOKENIZER_SIMPLE);
        JSONObject optJSONObject = m1663a.m1343h().optJSONObject("header");
        JSONObject m1308f = Header.m1286a(C0790i.m1486g(), m1663a.m1343h().optLong("crash_time", 0L)).m1308f();
        if (optJSONObject == null) {
            m1663a.m1328a(m1308f);
        } else {
            C0823l.m1705a(optJSONObject, m1308f);
        }
        return m1663a;
    }

    /* renamed from: d */
    public static C0776e m1691d(String str) {
        try {
            String m1688c = m1688c(str);
            if (m1688c == null) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(m1688c);
            C0776e c0776e = new C0776e();
            c0776e.m1366a(jSONObject.optString("url"));
            c0776e.m1368a(jSONObject.optJSONObject("body"));
            c0776e.m1371b(jSONObject.optString("dump_file"));
            c0776e.m1369a(jSONObject.optBoolean("encrypt", false));
            return c0776e;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: e */
    public static C0776e m1692e(String str) {
        try {
            JSONObject jSONObject = new JSONObject(m1688c(str));
            C0776e c0776e = new C0776e();
            c0776e.m1375d(jSONObject.optString("aid"));
            c0776e.m1373c(jSONObject.optString("did"));
            c0776e.m1377e(jSONObject.optString("processName"));
            ArrayList arrayList = new ArrayList();
            JSONArray optJSONArray = jSONObject.optJSONArray("alogFiles");
            if (optJSONArray != null) {
                for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                    arrayList.add(optJSONArray.getString(i2));
                }
                c0776e.m1367a(arrayList);
            }
            return c0776e;
        } catch (IOException e2) {
            e2.printStackTrace();
            return null;
        } catch (JSONException e3) {
            e3.printStackTrace();
            return null;
        }
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0041: MOVE (r0 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:20:0x0041 */
    /* renamed from: e */
    public static Map<String, String> m1693e(File file) {
        FileInputStream fileInputStream;
        Closeable closeable;
        Closeable closeable2 = null;
        try {
            try {
                Properties properties = new Properties();
                fileInputStream = new FileInputStream(file);
                try {
                    properties.load(fileInputStream);
                    Set<String> stringPropertyNames = properties.stringPropertyNames();
                    HashMap hashMap = new HashMap();
                    for (String str : stringPropertyNames) {
                        hashMap.put(str, properties.getProperty(str));
                    }
                    C0822k.m1698a(fileInputStream);
                    return hashMap;
                } catch (IOException e2) {
                    e = e2;
                    C0828q.m1779b((Throwable) e);
                    C0822k.m1698a(fileInputStream);
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                closeable2 = closeable;
                C0822k.m1698a(closeable2);
                throw th;
            }
        } catch (IOException e3) {
            e = e3;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            C0822k.m1698a(closeable2);
            throw th;
        }
    }

    /* renamed from: f */
    public static void m1694f(File file) {
        File file2 = new File(file, "lock");
        try {
            file2.createNewFile();
            NativeImpl.m1853c(file2.getAbsolutePath());
        } catch (Throwable th) {
            C0761c.m1259a().m1267a("NPTH_CATCH", th);
        }
    }

    /* renamed from: g */
    public static boolean m1695g(File file) {
        int m1853c;
        if (!file.isFile()) {
            file = new File(file, "lock");
        }
        if (!file.exists()) {
            return false;
        }
        try {
            m1853c = NativeImpl.m1853c(file.getAbsolutePath());
        } catch (Throwable th) {
            C0761c.m1259a().m1267a("NPTH_CATCH", th);
        }
        if (m1853c <= 0) {
            return m1853c < 0;
        }
        NativeImpl.m1840a(m1853c);
        return false;
    }
}
