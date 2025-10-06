package com.ironsource.sdk.utils;

import android.content.Context;
import android.os.Build;
import com.ironsource.sdk.constants.C7198a;
import com.ironsource.sdk.fileSystem.C7255d;
import com.ironsource.sdk.fileSystem.C7258g;
import com.ironsource.services.C7300a;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class IronSourceStorageUtils {

    /* renamed from: a */
    private static final String f18566a = "supersonicads";

    /* renamed from: b */
    private static C7258g f18567b = null;

    /* renamed from: c */
    private static boolean f18568c = false;

    /* renamed from: a */
    private static void m23797a(Context context) {
        C7258g c7258g = f18567b;
        if (c7258g != null && c7258g.m23573b()) {
            deleteCacheDirectories(context);
        }
        C7258g c7258g2 = f18567b;
        if (c7258g2 == null || !c7258g2.m23574c()) {
            return;
        }
        deleteFilesDirectories(context);
    }

    /* renamed from: a */
    private static void m23798a(File file) {
        if (file != null) {
            deleteFolder(m23801b(file).getPath());
        }
    }

    /* renamed from: a */
    private static boolean m23799a() {
        C7258g c7258g = f18567b;
        return (c7258g != null && c7258g.m23572a()) || Build.VERSION.SDK_INT > 28;
    }

    /* renamed from: b */
    private static File m23800b(Context context) {
        C7258g c7258g = f18567b;
        return (c7258g == null || !c7258g.m23575d()) ? C7300a.m23933p(context) : C7300a.m23931o(context);
    }

    /* renamed from: b */
    private static File m23801b(File file) {
        StringBuilder sb = new StringBuilder();
        sb.append(file.getAbsolutePath());
        String str = File.separator;
        sb.append(str);
        sb.append(f18566a);
        sb.append(str);
        return new File(sb.toString());
    }

    public static String buildAbsolutePathToDirInCache(String str, String str2) {
        if (str2 == null) {
            return str;
        }
        return str + File.separator + str2;
    }

    public static JSONObject buildFilesMap(String str, String str2) {
        Object m23803c;
        String name;
        File file = new File(str, str2);
        JSONObject jSONObject = new JSONObject();
        File[] listFiles = file.listFiles();
        if (listFiles != null) {
            for (File file2 : listFiles) {
                try {
                    m23803c = m23803c(file2);
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
                if (m23803c instanceof JSONArray) {
                    name = "files";
                } else if (m23803c instanceof JSONObject) {
                    name = file2.getName();
                }
                jSONObject.put(name, m23803c(file2));
            }
        }
        return jSONObject;
    }

    public static JSONObject buildFilesMapOfDirectory(C7255d c7255d, JSONObject jSONObject) throws Exception {
        String name;
        JSONObject buildFilesMapOfDirectory;
        if (c7255d == null || !c7255d.isDirectory()) {
            return new JSONObject();
        }
        File[] listFiles = c7255d.listFiles();
        if (listFiles == null) {
            return new JSONObject();
        }
        JSONObject jSONObject2 = new JSONObject();
        for (File file : listFiles) {
            C7255d c7255d2 = new C7255d(file.getPath());
            if (c7255d2.isFile()) {
                name = c7255d2.getName();
                buildFilesMapOfDirectory = c7255d2.m23563a();
                if (jSONObject.has(name)) {
                    buildFilesMapOfDirectory = SDKUtils.mergeJSONObjects(buildFilesMapOfDirectory, jSONObject.getJSONObject(name));
                }
            } else if (c7255d2.isDirectory()) {
                name = c7255d2.getName();
                buildFilesMapOfDirectory = buildFilesMapOfDirectory(c7255d2, jSONObject);
            }
            jSONObject2.put(name, buildFilesMapOfDirectory);
        }
        return jSONObject2;
    }

    /* renamed from: c */
    private static File m23802c(Context context) {
        C7258g c7258g = f18567b;
        return (c7258g == null || !c7258g.m23575d()) ? C7300a.m23941u(context) : C7300a.m23940t(context);
    }

    /* renamed from: c */
    private static Object m23803c(File file) {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        try {
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        if (file.isFile()) {
            jSONArray.put(file.getName());
            return jSONArray;
        }
        for (File file2 : file.listFiles()) {
            if (file2.isDirectory()) {
                jSONObject.put(file2.getName(), m23803c(file2));
            } else {
                jSONArray.put(file2.getName());
                jSONObject.put("files", jSONArray);
            }
        }
        return jSONObject;
    }

    public static void deleteCacheDirectories(Context context) {
        m23798a(C7300a.m23931o(context));
        m23798a(C7300a.m23940t(context));
    }

    public static synchronized boolean deleteFile(C7255d c7255d) {
        synchronized (IronSourceStorageUtils.class) {
            if (!c7255d.exists()) {
                return false;
            }
            return c7255d.delete();
        }
    }

    public static void deleteFilesDirectories(Context context) {
        m23798a(C7300a.m23933p(context));
        m23798a(C7300a.m23941u(context));
    }

    public static synchronized boolean deleteFolder(String str) {
        boolean z;
        synchronized (IronSourceStorageUtils.class) {
            File file = new File(str);
            if (deleteFolderContentRecursive(file)) {
                z = file.delete();
            }
        }
        return z;
    }

    public static boolean deleteFolderContentRecursive(File file) {
        File[] listFiles = file.listFiles();
        boolean z = true;
        if (listFiles != null) {
            for (File file2 : listFiles) {
                if (file2.isDirectory()) {
                    z &= deleteFolderContentRecursive(file2);
                }
                if (!file2.delete()) {
                    z = false;
                }
            }
        }
        return z;
    }

    public static void ensurePathSafety(File file, String str) throws Exception {
        C7258g c7258g = f18567b;
        if (c7258g == null || !c7258g.m23576e()) {
            String canonicalPath = new File(str).getCanonicalPath();
            String canonicalPath2 = file.getCanonicalPath();
            if (canonicalPath2.startsWith(canonicalPath)) {
                return;
            }
            throw new Exception(C7198a.c.f17455w + canonicalPath2);
        }
    }

    public static String getCachedFilesMap(String str, String str2) {
        JSONObject buildFilesMap = buildFilesMap(str, str2);
        try {
            buildFilesMap.put("path", str2);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return buildFilesMap.toString();
    }

    public static String getDiskCacheDirPath(Context context) {
        File m23800b;
        if (!m23799a() || !SDKUtils.isExternalStorageAvailable() || (m23800b = m23800b(context)) == null || !m23800b.canWrite()) {
            return m23802c(context).getPath();
        }
        f18568c = true;
        return m23800b.getPath();
    }

    public static ArrayList<C7255d> getFilesInFolderRecursive(C7255d c7255d) {
        if (c7255d == null || !c7255d.isDirectory()) {
            return new ArrayList<>();
        }
        ArrayList<C7255d> arrayList = new ArrayList<>();
        File[] listFiles = c7255d.listFiles();
        if (listFiles != null) {
            for (File file : listFiles) {
                C7255d c7255d2 = new C7255d(file.getPath());
                if (c7255d2.isDirectory()) {
                    arrayList.addAll(getFilesInFolderRecursive(c7255d2));
                }
                if (c7255d2.isFile()) {
                    arrayList.add(c7255d2);
                }
            }
        }
        return arrayList;
    }

    public static String getNetworkStorageDir(Context context) {
        File m23801b = m23801b(new File(getDiskCacheDirPath(context)));
        if (!m23801b.exists()) {
            m23801b.mkdir();
        }
        return m23801b.getPath();
    }

    public static long getTotalSizeOfDir(C7255d c7255d) {
        long totalSizeOfDir;
        long j2 = 0;
        if (c7255d != null && c7255d.isDirectory()) {
            File[] listFiles = c7255d.listFiles();
            if (listFiles == null) {
                return 0L;
            }
            for (File file : listFiles) {
                C7255d c7255d2 = new C7255d(file.getPath());
                if (c7255d2.isFile()) {
                    totalSizeOfDir = c7255d2.length();
                } else if (c7255d2.isDirectory()) {
                    totalSizeOfDir = getTotalSizeOfDir(c7255d2);
                }
                j2 += totalSizeOfDir;
            }
        }
        return j2;
    }

    public static void initializeCacheDirectory(Context context, C7258g c7258g) {
        f18567b = c7258g;
        m23797a(context);
    }

    public static boolean isPathExist(String str, String str2) {
        return new File(str, str2).exists();
    }

    public static boolean isUxt() {
        return f18568c;
    }

    public static String makeDir(String str) {
        File file = new File(str);
        if (file.exists() || file.mkdirs()) {
            return file.getPath();
        }
        return null;
    }

    public static String readFile(C7255d c7255d) throws Exception {
        StringBuilder sb = new StringBuilder();
        BufferedReader bufferedReader = new BufferedReader(new FileReader(c7255d));
        while (true) {
            String readLine = bufferedReader.readLine();
            if (readLine == null) {
                bufferedReader.close();
                return sb.toString();
            }
            sb.append(readLine);
            sb.append('\n');
        }
    }

    public static boolean renameFile(String str, String str2) throws Exception {
        return new File(str).renameTo(new File(str2));
    }

    public static int saveFile(byte[] bArr, String str) throws Exception {
        FileOutputStream fileOutputStream = new FileOutputStream(new File(str));
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            byte[] bArr2 = new byte[102400];
            int i2 = 0;
            while (true) {
                int read = byteArrayInputStream.read(bArr2);
                if (read == -1) {
                    return i2;
                }
                fileOutputStream.write(bArr2, 0, read);
                i2 += read;
            }
        } finally {
            fileOutputStream.close();
            byteArrayInputStream.close();
        }
    }
}
