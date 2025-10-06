package com.apm.insight.runtime;

import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import com.apm.insight.C0761c;
import com.apm.insight.C0790i;
import com.apm.insight.p020l.C0812a;
import com.apm.insight.p020l.C0820i;
import com.apm.insight.p020l.C0826o;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONArray;

/* renamed from: com.apm.insight.runtime.r */
/* loaded from: classes.dex */
public class C0874r {

    /* renamed from: a */
    private static File f1505a;

    /* renamed from: com.apm.insight.runtime.r$a */
    public static class a {

        /* renamed from: a */
        public String f1506a;

        /* renamed from: b */
        public String f1507b;

        /* renamed from: c */
        public long f1508c;

        a(String str) {
            String[] split = str.split("\\s+");
            if (split.length != 3) {
                C0761c.m1259a().m1267a("NPTH_CATCH", new RuntimeException("err ProcessTrack line:" + str));
                return;
            }
            this.f1506a = split[0];
            this.f1507b = split[1];
            try {
                this.f1508c = Long.parseLong(split[2]);
            } catch (Throwable th) {
                C0761c.m1259a().m1267a("NPTH_CATCH", new RuntimeException("err ProcessTrack line:" + str, th));
            }
        }
    }

    /* renamed from: a */
    private static File m2152a() {
        if (f1505a == null) {
            String m1632c = C0812a.m1632c(C0790i.m1486g());
            if (m1632c == null) {
                return null;
            }
            long currentTimeMillis = System.currentTimeMillis();
            f1505a = new File(C0826o.m1762j(C0790i.m1486g()), "apminsight/ProcessTrack/" + ((currentTimeMillis - (currentTimeMillis % 86400000)) / 86400000) + '/' + m1632c.replace(AbstractJsonLexerKt.COLON, '_') + ".txt");
        }
        return f1505a;
    }

    /* renamed from: a */
    public static File m2153a(long j2) {
        return new File(C0826o.m1762j(C0790i.m1486g()), "apminsight/ProcessTrack/" + ((j2 - (j2 % 86400000)) / 86400000));
    }

    /* renamed from: a */
    public static HashMap<String, a> m2154a(long j2, String str) {
        File file = new File(C0826o.m1762j(C0790i.m1486g()), "apminsight/ProcessTrack/" + ((j2 - (j2 % 86400000)) / 86400000));
        String[] list = file.list();
        HashMap<String, a> hashMap = new HashMap<>();
        if (list != null) {
            for (String str2 : list) {
                File file2 = new File(file, str2);
                long length = file2.length();
                try {
                    JSONArray m1670a = C0820i.m1670a(file2, length > PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED ? length - PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED : 0L);
                    int length2 = m1670a.length() - 1;
                    while (true) {
                        if (length2 >= 0) {
                            String optString = m1670a.optString(length2);
                            if (!TextUtils.isEmpty(optString) && optString.startsWith(str)) {
                                hashMap.put(str2.replace('_', AbstractJsonLexerKt.COLON).replace(".txt", ""), new a(optString));
                                break;
                            }
                            length2--;
                        }
                    }
                } catch (IOException unused) {
                }
            }
        }
        return hashMap;
    }

    /* renamed from: a */
    public static void m2155a(String str, String str2) {
        try {
            File m2152a = m2152a();
            if (m2152a != null) {
                C0820i.m1672a(m2152a, str + ' ' + str2 + ' ' + System.currentTimeMillis() + '\n', true);
            }
        } catch (Throwable unused) {
        }
    }
}
