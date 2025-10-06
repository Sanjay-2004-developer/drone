package com.apm.insight.runtime;

import android.text.TextUtils;
import com.apm.insight.C0761c;
import com.apm.insight.C0790i;
import com.apm.insight.p020l.C0817f;
import com.apm.insight.p020l.C0822k;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import org.json.JSONArray;

/* renamed from: com.apm.insight.runtime.k */
/* loaded from: classes.dex */
public class C0867k {

    /* renamed from: a */
    private static InterfaceC0866j f1477a;

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x004b: MOVE (r1 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:31:0x004b */
    /* renamed from: a */
    public static JSONArray m2077a(String str) {
        Closeable closeable;
        BufferedReader bufferedReader;
        Closeable closeable2 = null;
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            try {
                JSONArray jSONArray = new JSONArray();
                bufferedReader = new BufferedReader(new FileReader(str));
                try {
                    File file = new File(str);
                    if (file.length() > 512000) {
                        bufferedReader.skip(file.length() - 512000);
                    }
                    while (true) {
                        String readLine = bufferedReader.readLine();
                        if (readLine == null) {
                            C0822k.m1698a(bufferedReader);
                            return jSONArray;
                        }
                        jSONArray.put(readLine);
                    }
                } catch (IOException e2) {
                    e = e2;
                    e.printStackTrace();
                    C0822k.m1698a(bufferedReader);
                    return null;
                }
            } catch (IOException e3) {
                e = e3;
                bufferedReader = null;
            } catch (Throwable th) {
                th = th;
                C0822k.m1698a(closeable2);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            closeable2 = closeable;
        }
    }

    /* renamed from: a */
    public static void m2078a(InterfaceC0866j interfaceC0866j) {
        f1477a = interfaceC0866j;
    }

    /* renamed from: b */
    public static JSONArray m2079b(String str) {
        if (f1477a != null && C0790i.m1485f().equals(str)) {
            try {
                return m2077a(f1477a.m2076a());
            } catch (Throwable th) {
                C0761c.m1259a().m1267a("NPTH_CATCH", th);
            }
        }
        try {
            return m2077a(C0817f.m1654a(str, C0790i.m1488i().getLogcatDumpCount(), C0790i.m1488i().getLogcatLevel()).getAbsolutePath());
        } catch (Throwable th2) {
            C0761c.m1259a().m1267a("NPTH_CATCH", th2);
            return null;
        }
    }
}
