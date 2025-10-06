package com.apm.insight.nativecrash;

import android.text.TextUtils;
import com.apm.insight.l.i;
import com.apm.insight.l.k;
import com.apm.insight.l.o;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;

/* loaded from: classes.dex */
public class d {

    public static class a extends c {
        a(File file) {
            super(file);
            this.f1218b = "Total FD Count:";
            this.f1219c = ":";
            this.f1220d = -2;
        }
    }

    public static class b extends c {
        b(File file) {
            super(file);
            this.f1218b = "VmSize:";
            this.f1219c = "\\s+";
            this.f1220d = -1;
        }
    }

    public static class c {

        /* renamed from: a, reason: collision with root package name */
        protected File f1217a;

        /* renamed from: b, reason: collision with root package name */
        protected String f1218b;

        /* renamed from: c, reason: collision with root package name */
        protected String f1219c;

        /* renamed from: d, reason: collision with root package name */
        protected int f1220d;

        public c(File file) {
            this.f1217a = file;
        }

        public int a() {
            Throwable th;
            int i2;
            if (!this.f1217a.exists() || !this.f1217a.isFile()) {
                return -1;
            }
            BufferedReader bufferedReader = null;
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new FileReader(this.f1217a));
                int i3 = -1;
                do {
                    try {
                        String readLine = bufferedReader2.readLine();
                        if (readLine == null) {
                            break;
                        }
                        i3 = a(readLine);
                    } catch (Throwable th2) {
                        th = th2;
                        i2 = i3;
                        bufferedReader = bufferedReader2;
                        try {
                            com.apm.insight.c.a().a("NPTH_CATCH", th);
                            return i2;
                        } finally {
                            if (bufferedReader != null) {
                                k.a(bufferedReader);
                            }
                        }
                    }
                } while (i3 == -1);
                k.a(bufferedReader2);
                return i3;
            } catch (Throwable th3) {
                th = th3;
                i2 = -1;
            }
        }

        public int a(String str) {
            int i2 = this.f1220d;
            if (!str.startsWith(this.f1218b)) {
                return i2;
            }
            try {
                i2 = Integer.parseInt(str.split(this.f1219c)[1].trim());
            } catch (NumberFormatException e2) {
                com.apm.insight.c.a().a("NPTH_CATCH", e2);
            }
            if (i2 < 0) {
                return -2;
            }
            return i2;
        }
    }

    /* renamed from: com.apm.insight.nativecrash.d$d, reason: collision with other inner class name */
    public static class C0016d extends c {
        C0016d(File file) {
            super(file);
        }

        public HashMap<String, List<String>> b() {
            JSONArray b2;
            HashMap<String, List<String>> hashMap = new HashMap<>();
            try {
                b2 = i.b(this.f1217a.getAbsolutePath());
            } catch (IOException unused) {
            } catch (Throwable th) {
                com.apm.insight.c.a().a("NPTH_CATCH", th);
            }
            if (b2 == null) {
                return hashMap;
            }
            for (int i2 = 0; i2 < b2.length(); i2++) {
                String optString = b2.optString(i2);
                if (!TextUtils.isEmpty(optString) && optString.startsWith("[tid:0") && optString.endsWith("sigstack:0x0]")) {
                    int indexOf = optString.indexOf("[routine:0x");
                    int i3 = indexOf + 11;
                    String substring = indexOf > 0 ? optString.substring(i3, optString.indexOf(93, i3)) : "unknown addr";
                    List<String> list = hashMap.get(substring);
                    if (list == null) {
                        list = new ArrayList<>();
                        hashMap.put(substring, list);
                    }
                    list.add(optString);
                }
            }
            return hashMap;
        }
    }

    public static class e extends c {
        e(File file) {
            super(file);
        }

        public JSONArray a(HashMap<String, List<String>> hashMap) {
            JSONArray b2;
            int indexOf;
            List<String> list;
            JSONArray jSONArray = new JSONArray();
            if (hashMap.isEmpty()) {
                return jSONArray;
            }
            try {
                b2 = i.b(this.f1217a.getAbsolutePath());
            } catch (IOException unused) {
            } catch (Throwable th) {
                com.apm.insight.c.a().a("NPTH_CATCH", th);
            }
            if (b2 == null) {
                return jSONArray;
            }
            for (int i2 = 0; i2 < b2.length(); i2++) {
                String optString = b2.optString(i2);
                if (!TextUtils.isEmpty(optString) && (indexOf = optString.indexOf(":")) > 2) {
                    String substring = optString.substring(2, indexOf);
                    if (hashMap.containsKey(substring) && (list = hashMap.get(substring)) != null) {
                        Iterator<String> it = list.iterator();
                        while (it.hasNext()) {
                            jSONArray.put(it.next() + " " + optString);
                        }
                        hashMap.remove(substring);
                    }
                }
            }
            Iterator<List<String>> it2 = hashMap.values().iterator();
            while (it2.hasNext()) {
                Iterator<String> it3 = it2.next().iterator();
                while (it3.hasNext()) {
                    jSONArray.put(it3.next() + "  0x000000:unknown");
                }
            }
            return jSONArray;
        }
    }

    public static class f extends c {
        f(File file) {
            super(file);
            this.f1218b = "Total Threads Count:";
            this.f1219c = ":";
            this.f1220d = -2;
        }
    }

    public static int a(String str) {
        return new a(o.b(str)).a();
    }

    public static JSONArray a(File file, File file2) {
        return new e(file2).a(new C0016d(file).b());
    }

    public static int b(String str) {
        return new f(o.c(str)).a();
    }

    public static int c(String str) {
        return new b(o.d(str)).a();
    }
}
