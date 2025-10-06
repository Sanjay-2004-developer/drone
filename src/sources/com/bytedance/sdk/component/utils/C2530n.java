package com.bytedance.sdk.component.utils;

import android.content.Context;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: MimeDetector.java */
/* renamed from: com.bytedance.sdk.component.utils.n */
/* loaded from: classes2.dex */
public class C2530n {

    /* renamed from: c */
    private static volatile C2530n f8721c;

    /* renamed from: a */
    private Map<String, String> f8722a;

    /* renamed from: b */
    private volatile boolean f8723b = false;

    /* renamed from: d */
    private Context f8724d;

    /* renamed from: a */
    public static String m13495a(Context context, String str) {
        if (str != null) {
            try {
                if (str.startsWith("http") && str.contains("?")) {
                    str = str.split("\\?")[0];
                    if (str.endsWith("/")) {
                        str = str.substring(0, str.length() - 1);
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return m13494a(context).m13504a(str);
    }

    /* renamed from: a */
    static C2530n m13494a(Context context) {
        if (f8721c == null) {
            synchronized (C2530n.class) {
                if (f8721c == null) {
                    f8721c = new C2530n(context);
                }
            }
        }
        return f8721c;
    }

    private C2530n(Context context) {
        if (context != null && this.f8724d == null) {
            this.f8724d = context.getApplicationContext();
            m13496a();
        }
        this.f8724d = context;
    }

    /* renamed from: a */
    public final String m13504a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String m13501d = m13501d(str);
        if (TextUtils.isEmpty(m13501d)) {
            return null;
        }
        return m13499b(m13501d);
    }

    /* renamed from: b */
    private static String m13499b(String str) {
        String substring;
        int indexOf = str.indexOf(47);
        int indexOf2 = str.indexOf(59);
        if (indexOf < 0) {
            return null;
        }
        String lowerCase = str.substring(0, indexOf).trim().toLowerCase(Locale.ENGLISH);
        if (!m13500c(lowerCase)) {
            return null;
        }
        int i2 = indexOf + 1;
        if (indexOf2 < 0) {
            substring = str.substring(i2);
        } else {
            substring = str.substring(i2, indexOf2);
        }
        String lowerCase2 = substring.trim().toLowerCase(Locale.ENGLISH);
        if (!m13500c(lowerCase2)) {
            return null;
        }
        StringBuilder sb = new StringBuilder(lowerCase.length() + lowerCase2.length() + 1);
        sb.append(lowerCase);
        sb.append('/');
        sb.append(lowerCase2);
        return sb.toString();
    }

    /* renamed from: a */
    private static boolean m13498a(char c2) {
        return c2 > ' ' && c2 < 127 && "()<>@,;:/[]?=\\\"".indexOf(c2) < 0;
    }

    /* renamed from: c */
    private static boolean m13500c(String str) {
        int length = str.length();
        if (length == 0) {
            return false;
        }
        for (int i2 = 0; i2 < length; i2++) {
            if (!m13498a(str.charAt(i2))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: d */
    private String m13501d(String str) {
        String str2;
        String m13502e = m13502e(str);
        if (m13502e.isEmpty()) {
            return null;
        }
        m13496a();
        Map<String, String> map = this.f8722a;
        if (map == null || map.isEmpty()) {
            return null;
        }
        do {
            str2 = this.f8722a.get(m13502e);
            if (str2 == null) {
                m13502e = m13502e(m13502e);
            }
            if (str2 != null) {
                break;
            }
        } while (!m13502e.isEmpty());
        return str2;
    }

    /* renamed from: e */
    private static String m13502e(String str) {
        int indexOf;
        return (str == null || str.isEmpty() || (indexOf = str.indexOf(46)) < 0 || indexOf >= str.length() + (-1)) ? "" : str.substring(indexOf + 1);
    }

    /* renamed from: a */
    private void m13496a() {
        if (this.f8724d == null || this.f8723b) {
            return;
        }
        synchronized (this) {
            if (!this.f8723b) {
                List list = (List) AccessController.doPrivileged(new PrivilegedAction<List<String>>() { // from class: com.bytedance.sdk.component.utils.n.1
                    @Override // java.security.PrivilegedAction
                    /* renamed from: a, reason: merged with bridge method [inline-methods] */
                    public List<String> run() {
                        BufferedReader bufferedReader;
                        InputStream inputStream = null;
                        try {
                            ArrayList arrayList = new ArrayList();
                            InputStream open = C2530n.this.f8724d.getAssets().open("tt_mime_type.pro");
                            try {
                                bufferedReader = new BufferedReader(new InputStreamReader(open));
                                while (true) {
                                    try {
                                        String readLine = bufferedReader.readLine();
                                        if (readLine == null) {
                                            break;
                                        }
                                        if (!TextUtils.isEmpty(readLine)) {
                                            arrayList.add(readLine);
                                        }
                                    } catch (Throwable unused) {
                                        inputStream = open;
                                        try {
                                            List<String> emptyList = Collections.emptyList();
                                            if (inputStream != null) {
                                                try {
                                                    inputStream.close();
                                                } catch (Throwable unused2) {
                                                }
                                            }
                                            if (bufferedReader != null) {
                                                try {
                                                    bufferedReader.close();
                                                } catch (Throwable unused3) {
                                                }
                                            }
                                            return emptyList;
                                        } finally {
                                        }
                                    }
                                }
                                if (open != null) {
                                    try {
                                        open.close();
                                    } catch (Throwable unused4) {
                                    }
                                }
                                try {
                                    bufferedReader.close();
                                } catch (Throwable unused5) {
                                }
                                return arrayList;
                            } catch (Throwable unused6) {
                                bufferedReader = null;
                            }
                        } catch (Throwable unused7) {
                            bufferedReader = null;
                        }
                    }
                });
                this.f8722a = new HashMap(list.size());
                String str = "";
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    String str2 = str + ((String) it.next());
                    if (str2.endsWith("\\")) {
                        str = str2.substring(0, str2.length() - 1);
                    } else {
                        m13503f(str2);
                        str = "";
                    }
                }
                if (!str.isEmpty()) {
                    m13503f(str);
                }
                this.f8723b = true;
            }
        }
    }

    /* renamed from: f */
    private void m13503f(String str) {
        String trim = str.trim();
        if (trim.isEmpty()) {
            return;
        }
        if (trim.charAt(0) == '#') {
            return;
        }
        String replaceAll = trim.replaceAll("\\s*#.*", "");
        if (replaceAll.indexOf(61) > 0) {
            Matcher matcher = Pattern.compile("\\btype=(\"\\p{Graph}+?/\\p{Graph}+?\"|\\p{Graph}+/\\p{Graph}+\\b)").matcher(replaceAll);
            if (matcher.find()) {
                String substring = matcher.group().substring(5);
                if (substring.charAt(0) == '\"') {
                    substring = substring.substring(1, substring.length() - 1);
                }
                Matcher matcher2 = Pattern.compile("\\bexts=(\"[\\p{Graph}|\\p{Blank}]+?\"|\\p{Graph}+\\b)").matcher(replaceAll);
                if (matcher2.find()) {
                    String substring2 = matcher2.group().substring(5);
                    if (substring2.charAt(0) == '\"') {
                        substring2 = substring2.substring(1, substring2.length() - 1);
                    }
                    for (String str2 : substring2.split("[\\p{Blank}|\\p{Punct}]+")) {
                        m13497a(str2, substring);
                    }
                    return;
                }
                return;
            }
            return;
        }
        String[] split = replaceAll.split("\\s+");
        for (int i2 = 1; i2 < split.length; i2++) {
            m13497a(split[i2], split[0]);
        }
    }

    /* renamed from: a */
    private void m13497a(String str, String str2) {
        if (str == null || str.isEmpty() || str2 == null || str2.isEmpty() || this.f8722a.containsKey(str)) {
            return;
        }
        this.f8722a.put(str, str2);
    }
}
