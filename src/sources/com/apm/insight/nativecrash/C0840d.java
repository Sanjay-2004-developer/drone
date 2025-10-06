package com.apm.insight.nativecrash;

import android.text.TextUtils;
import com.apm.insight.C0761c;
import com.apm.insight.p020l.C0820i;
import com.apm.insight.p020l.C0822k;
import com.apm.insight.p020l.C0826o;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;

/* renamed from: com.apm.insight.nativecrash.d */
/* loaded from: classes.dex */
public class C0840d {

    /* renamed from: com.apm.insight.nativecrash.d$a */
    public static class a extends c {
        a(File file) {
            super(file);
            this.f1381b = "Total FD Count:";
            this.f1382c = ":";
            this.f1383d = -2;
        }
    }

    /* renamed from: com.apm.insight.nativecrash.d$b */
    public static class b extends c {
        b(File file) {
            super(file);
            this.f1381b = "VmSize:";
            this.f1382c = "\\s+";
            this.f1383d = -1;
        }
    }

    /* renamed from: com.apm.insight.nativecrash.d$c */
    public static class c {

        /* renamed from: a */
        protected File f1380a;

        /* renamed from: b */
        protected String f1381b;

        /* renamed from: c */
        protected String f1382c;

        /* renamed from: d */
        protected int f1383d;

        public c(File file) {
            this.f1380a = file;
        }

        /* renamed from: a */
        public int m1922a() {
            Throwable th;
            int i2;
            if (!this.f1380a.exists() || !this.f1380a.isFile()) {
                return -1;
            }
            BufferedReader bufferedReader = null;
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new FileReader(this.f1380a));
                int i3 = -1;
                do {
                    try {
                        String readLine = bufferedReader2.readLine();
                        if (readLine == null) {
                            break;
                        }
                        i3 = m1923a(readLine);
                    } catch (Throwable th2) {
                        th = th2;
                        i2 = i3;
                        bufferedReader = bufferedReader2;
                        try {
                            C0761c.m1259a().m1267a("NPTH_CATCH", th);
                            return i2;
                        } finally {
                            if (bufferedReader != null) {
                                C0822k.m1698a(bufferedReader);
                            }
                        }
                    }
                } while (i3 == -1);
                C0822k.m1698a(bufferedReader2);
                return i3;
            } catch (Throwable th3) {
                th = th3;
                i2 = -1;
            }
        }

        /* renamed from: a */
        public int m1923a(String str) {
            int i2 = this.f1383d;
            if (!str.startsWith(this.f1381b)) {
                return i2;
            }
            try {
                i2 = Integer.parseInt(str.split(this.f1382c)[1].trim());
            } catch (NumberFormatException e2) {
                C0761c.m1259a().m1267a("NPTH_CATCH", e2);
            }
            if (i2 < 0) {
                return -2;
            }
            return i2;
        }
    }

    /* renamed from: com.apm.insight.nativecrash.d$d */
    public static class d extends c {
        d(File file) {
            super(file);
        }

        /* renamed from: b */
        public HashMap<String, List<String>> m1924b() {
            JSONArray m1683b;
            HashMap<String, List<String>> hashMap = new HashMap<>();
            try {
                m1683b = C0820i.m1683b(this.f1380a.getAbsolutePath());
            } catch (IOException unused) {
            } catch (Throwable th) {
                C0761c.m1259a().m1267a("NPTH_CATCH", th);
            }
            if (m1683b == null) {
                return hashMap;
            }
            for (int i2 = 0; i2 < m1683b.length(); i2++) {
                String optString = m1683b.optString(i2);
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

    /* renamed from: com.apm.insight.nativecrash.d$e */
    public static class e extends c {
        e(File file) {
            super(file);
        }

        /* renamed from: a */
        public JSONArray m1925a(HashMap<String, List<String>> hashMap) {
            JSONArray m1683b;
            int indexOf;
            List<String> list;
            JSONArray jSONArray = new JSONArray();
            if (hashMap.isEmpty()) {
                return jSONArray;
            }
            try {
                m1683b = C0820i.m1683b(this.f1380a.getAbsolutePath());
            } catch (IOException unused) {
            } catch (Throwable th) {
                C0761c.m1259a().m1267a("NPTH_CATCH", th);
            }
            if (m1683b == null) {
                return jSONArray;
            }
            for (int i2 = 0; i2 < m1683b.length(); i2++) {
                String optString = m1683b.optString(i2);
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

    /* renamed from: com.apm.insight.nativecrash.d$f */
    public static class f extends c {
        f(File file) {
            super(file);
            this.f1381b = "Total Threads Count:";
            this.f1382c = ":";
            this.f1383d = -2;
        }
    }

    /* renamed from: a */
    public static int m1918a(String str) {
        return new a(C0826o.m1739b(str)).m1922a();
    }

    /* renamed from: a */
    public static JSONArray m1919a(File file, File file2) {
        return new e(file2).m1925a(new d(file).m1924b());
    }

    /* renamed from: b */
    public static int m1920b(String str) {
        return new f(C0826o.m1743c(str)).m1922a();
    }

    /* renamed from: c */
    public static int m1921c(String str) {
        return new b(C0826o.m1747d(str)).m1922a();
    }
}
