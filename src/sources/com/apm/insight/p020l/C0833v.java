package com.apm.insight.p020l;

import android.text.TextUtils;
import com.apm.insight.nativecrash.NativeImpl;
import com.apm.insight.p020l.C0816e;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.apm.insight.l.v */
/* loaded from: classes.dex */
public final class C0833v {

    /* renamed from: a */
    private static final StackTraceElement f1353a = new StackTraceElement("", "", "", 0);

    /* renamed from: com.apm.insight.l.v$a */
    public static class a {

        /* renamed from: a */
        public int f1354a;

        /* renamed from: b */
        public int f1355b;

        public a(int i2, int i3) {
            this.f1354a = i2;
            this.f1355b = i3;
        }

        /* renamed from: a */
        public JSONObject m1828a() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("start", this.f1354a);
                jSONObject.put(TtmlNode.END, this.f1355b);
            } catch (Throwable unused) {
            }
            return jSONObject;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0064  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String m1804a(java.lang.String r8) {
        /*
            boolean r0 = android.text.TextUtils.isEmpty(r8)
            r1 = 0
            if (r0 == 0) goto L8
            return r1
        L8:
            java.io.File r0 = new java.io.File
            r0.<init>(r8)
            boolean r8 = r0.exists()
            if (r8 != 0) goto L14
            return r1
        L14:
            java.util.LinkedList r8 = new java.util.LinkedList
            r8.<init>()
            java.util.LinkedList r2 = new java.util.LinkedList
            r2.<init>()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r4 = 10
            r5 = 0
            java.io.BufferedReader r6 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L5b
            java.io.FileReader r7 = new java.io.FileReader     // Catch: java.lang.Throwable -> L5b
            r7.<init>(r0)     // Catch: java.lang.Throwable -> L5b
            r6.<init>(r7)     // Catch: java.lang.Throwable -> L5b
            r0 = 0
        L31:
            java.lang.String r1 = r6.readLine()     // Catch: java.lang.Throwable -> L5a
            if (r1 == 0) goto L56
            r7 = 256(0x100, float:3.59E-43)
            if (r0 > r7) goto L45
            r8.add(r1)     // Catch: java.lang.Throwable -> L5a
            r3.append(r1)     // Catch: java.lang.Throwable -> L5a
            r3.append(r4)     // Catch: java.lang.Throwable -> L5a
            goto L53
        L45:
            r2.add(r1)     // Catch: java.lang.Throwable -> L5a
            int r1 = r2.size()     // Catch: java.lang.Throwable -> L5a
            if (r1 <= r7) goto L53
            r2.poll()     // Catch: java.lang.Throwable -> L5a
            int r5 = r5 + 1
        L53:
            int r0 = r0 + 1
            goto L31
        L56:
            com.apm.insight.p020l.C0822k.m1698a(r6)
            goto L5e
        L5a:
            r1 = r6
        L5b:
            com.apm.insight.p020l.C0822k.m1698a(r1)
        L5e:
            boolean r8 = r2.isEmpty()
            if (r8 != 0) goto L8a
            if (r5 == 0) goto L73
            java.lang.String r8 = "\t... skip "
            r3.append(r8)
            r3.append(r5)
            java.lang.String r8 = " lines\n"
            r3.append(r8)
        L73:
            java.util.Iterator r8 = r2.iterator()
        L77:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L8a
            java.lang.Object r0 = r8.next()
            java.lang.String r0 = (java.lang.String) r0
            r3.append(r0)
            r3.append(r4)
            goto L77
        L8a:
            java.lang.String r8 = r3.toString()
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.p020l.C0833v.m1804a(java.lang.String):java.lang.String");
    }

    /* JADX WARN: Unreachable blocks removed: 3, instructions: 3 */
    /* renamed from: a */
    public static String m1805a(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        try {
            m1816a(th, printWriter);
            String stringWriter2 = stringWriter.toString();
            printWriter.close();
            return stringWriter2;
        } catch (Throwable unused) {
            printWriter.close();
            return "";
        }
    }

    /* renamed from: a */
    public static String m1806a(Throwable th, Thread thread, PrintStream printStream, C0816e.a aVar) {
        MessageDigest messageDigest;
        try {
            messageDigest = MessageDigest.getInstance(SameMD5.TAG);
        } catch (Throwable unused) {
            messageDigest = null;
        }
        C0816e c0816e = new C0816e(printStream, messageDigest, aVar);
        try {
            m1816a(th, c0816e);
        } catch (Throwable unused2) {
        }
        c0816e.close();
        if (messageDigest != null) {
            return m1807a(messageDigest.digest());
        }
        return null;
    }

    /* renamed from: a */
    private static String m1807a(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return "";
        }
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
        char[] cArr2 = new char[bArr.length * 2];
        int i2 = 0;
        for (byte b2 : bArr) {
            int i3 = i2 + 1;
            cArr2[i2] = cArr[(b2 >>> 4) & 15];
            i2 = i3 + 1;
            cArr2[i3] = cArr[b2 & 15];
        }
        return new String(cArr2);
    }

    /* renamed from: a */
    public static String m1808a(StackTraceElement[] stackTraceElementArr) {
        StringBuilder sb = new StringBuilder();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            m1809a(stackTraceElement, sb);
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static StringBuilder m1809a(StackTraceElement stackTraceElement, StringBuilder sb) {
        String className = stackTraceElement.getClassName();
        sb.append("  at ");
        sb.append(className);
        sb.append(".");
        sb.append(stackTraceElement.getMethodName());
        sb.append("(");
        sb.append(stackTraceElement.getFileName());
        sb.append(":");
        sb.append(stackTraceElement.getLineNumber());
        sb.append(")\n");
        return sb;
    }

    /* renamed from: a */
    public static JSONArray m1810a(StackTraceElement[] stackTraceElementArr, String[] strArr) {
        a aVar = new a(-1, -1);
        JSONArray jSONArray = new JSONArray();
        for (int i2 = 0; i2 < stackTraceElementArr.length; i2++) {
            if (aVar.f1354a == -1) {
                if (m1820a(stackTraceElementArr[i2].getClassName(), strArr)) {
                    aVar.f1354a = i2;
                    aVar.f1355b = i2;
                }
            } else if (!m1820a(stackTraceElementArr[i2].getClassName(), strArr)) {
                aVar.f1355b = i2;
                jSONArray.put(aVar.m1828a());
                aVar = new a(-1, -1);
            }
        }
        if (aVar.f1354a != -1) {
            aVar.f1355b = stackTraceElementArr.length;
            jSONArray.put(aVar.m1828a());
        }
        return jSONArray;
    }

    /* renamed from: a */
    public static JSONArray m1811a(String[] strArr, String[] strArr2) {
        a aVar = new a(-1, -1);
        JSONArray jSONArray = new JSONArray();
        for (int i2 = 0; i2 < strArr.length; i2++) {
            if (aVar.f1354a == -1) {
                if (m1820a(strArr[i2], strArr2)) {
                    aVar.f1354a = i2;
                    aVar.f1355b = i2;
                }
            } else if (!m1820a(strArr[i2], strArr2)) {
                aVar.f1355b = i2;
                jSONArray.put(aVar.m1828a());
                aVar = new a(-1, -1);
            }
        }
        if (aVar.f1354a != -1) {
            aVar.f1355b = strArr.length;
            jSONArray.put(aVar.m1828a());
        }
        return jSONArray;
    }

    /* renamed from: a */
    private static void m1812a(StackTraceElement stackTraceElement, int i2) {
        String str;
        String valueOf;
        try {
            m1813a("\tat ", i2);
            m1813a(stackTraceElement.getClassName(), i2);
            m1813a(".", i2);
            m1813a(stackTraceElement.getMethodName(), i2);
            if (!stackTraceElement.isNativeMethod()) {
                if (stackTraceElement.getFileName() != null) {
                    if (stackTraceElement.getLineNumber() >= 0) {
                        m1813a("(", i2);
                        m1813a(stackTraceElement.getFileName(), i2);
                        m1813a(":", i2);
                        valueOf = String.valueOf(stackTraceElement.getLineNumber());
                    } else {
                        m1813a("(", i2);
                        valueOf = stackTraceElement.getFileName();
                    }
                } else if (stackTraceElement.getLineNumber() >= 0) {
                    m1813a("(Unknown Source:", i2);
                    valueOf = String.valueOf(stackTraceElement.getLineNumber());
                } else {
                    str = "(Unknown Source)";
                }
                m1813a(valueOf, i2);
                m1813a(")", i2);
                m1813a("\n", i2);
            }
            str = "(Native Method)";
            m1813a(str, i2);
            m1813a("\n", i2);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    private static void m1813a(String str, int i2) {
        NativeImpl.m1842a(i2, str);
    }

    /* renamed from: a */
    public static void m1814a(Throwable th, int i2) {
        try {
            m1824c(th, i2);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    private static void m1815a(Throwable th, int i2, String str, String str2) {
        StackTraceElement[] stackTrace = th.getStackTrace();
        try {
            NativeImpl.m1842a(i2, str2);
            NativeImpl.m1842a(i2, str);
        } catch (Throwable unused) {
        }
        m1822b(th, i2);
        for (StackTraceElement stackTraceElement : stackTrace) {
            m1812a(stackTraceElement, i2);
        }
        for (Throwable th2 : th.getSuppressed()) {
            m1815a(th2, i2, "Suppressed: ", str2 + "\t");
        }
        Throwable cause = th.getCause();
        if (cause != null) {
            m1815a(cause, i2, "Caused by: ", str2);
        }
    }

    /* renamed from: a */
    private static void m1816a(Throwable th, PrintWriter printWriter) {
        if (th == null || printWriter == null) {
            return;
        }
        Set newSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
        newSetFromMap.add(th);
        printWriter.println(th);
        StackTraceElement[] stackTrace = th.getStackTrace();
        boolean z = stackTrace.length > 384;
        int length = stackTrace.length;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 >= length) {
                break;
            }
            StackTraceElement stackTraceElement = stackTrace[i2];
            if (z && i3 > 256) {
                StringBuilder sb = new StringBuilder("\t... skip ");
                sb.append((stackTrace.length - i3) - 128);
                sb.append(" lines");
                printWriter.println(sb.toString());
                break;
            }
            printWriter.println("\tat " + stackTraceElement);
            i3++;
            i2++;
        }
        if (z) {
            for (int length2 = stackTrace.length - 128; length2 < stackTrace.length; length2++) {
                printWriter.println("\tat " + stackTrace[length2]);
            }
        }
        for (Throwable th2 : th.getSuppressed()) {
            m1817a(th2, printWriter, stackTrace, "Suppressed: ", "\t", (Set<Throwable>) newSetFromMap, 128);
        }
        Throwable cause = th.getCause();
        if (cause != null) {
            m1817a(cause, printWriter, stackTrace, "Caused by: ", "", (Set<Throwable>) newSetFromMap, 128);
        }
    }

    /* renamed from: a */
    private static void m1817a(Throwable th, PrintWriter printWriter, StackTraceElement[] stackTraceElementArr, String str, String str2, Set<Throwable> set, int i2) {
        if (set.contains(th)) {
            printWriter.println("\t[CIRCULAR REFERENCE:" + th + C7198a.i.f17669e);
            return;
        }
        set.add(th);
        StackTraceElement[] stackTrace = th.getStackTrace();
        boolean z = stackTrace.length > i2;
        printWriter.println(str2 + str + th);
        int length = stackTrace.length;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            if (i3 >= length) {
                break;
            }
            StackTraceElement stackTraceElement = stackTrace[i3];
            if (z && i4 > i2) {
                printWriter.println("\t... skip " + ((stackTrace.length - i4) - (i2 / 2)) + " lines");
                break;
            }
            printWriter.println("\tat " + stackTraceElement);
            i4++;
            i3++;
        }
        if (z) {
            for (int length2 = stackTrace.length - (i2 / 2); length2 < stackTrace.length; length2++) {
                printWriter.println("\tat " + stackTrace[length2]);
            }
        }
        for (Throwable th2 : th.getSuppressed()) {
            int i5 = i2 / 2;
            m1817a(th2, printWriter, stackTrace, "Suppressed: ", str2 + "\t", set, i5 > 10 ? i5 : 10);
        }
        Throwable cause = th.getCause();
        if (cause != null) {
            int i6 = i2 / 2;
            m1817a(cause, printWriter, stackTrace, "Caused by: ", str2, set, i6 > 10 ? i6 : 10);
        }
    }

    /* renamed from: a */
    private static void m1818a(Throwable th, List<StackTraceElement> list) {
        if (th == null || list == null) {
            return;
        }
        Set newSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
        newSetFromMap.add(th);
        list.add(f1353a);
        StackTraceElement[] stackTrace = th.getStackTrace();
        boolean z = stackTrace.length > 384;
        int length = stackTrace.length;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 >= length) {
                break;
            }
            StackTraceElement stackTraceElement = stackTrace[i2];
            if (z && i3 > 256) {
                list.add(f1353a);
                break;
            } else {
                list.add(stackTraceElement);
                i3++;
                i2++;
            }
        }
        if (z) {
            for (int length2 = stackTrace.length - 128; length2 < stackTrace.length; length2++) {
                list.add(stackTrace[length2]);
            }
        }
        for (Throwable th2 : th.getSuppressed()) {
            m1819a(th2, list, stackTrace, "Suppressed: ", "\t", (Set<Throwable>) newSetFromMap, 128);
        }
        Throwable cause = th.getCause();
        if (cause != null) {
            m1819a(cause, list, stackTrace, "Caused by: ", "", (Set<Throwable>) newSetFromMap, 128);
        }
    }

    /* renamed from: a */
    private static void m1819a(Throwable th, List<StackTraceElement> list, StackTraceElement[] stackTraceElementArr, String str, String str2, Set<Throwable> set, int i2) {
        if (set.contains(th)) {
            list.add(f1353a);
            return;
        }
        set.add(th);
        StackTraceElement[] stackTrace = th.getStackTrace();
        boolean z = stackTrace.length > i2;
        list.add(f1353a);
        int length = stackTrace.length;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            if (i3 >= length) {
                break;
            }
            StackTraceElement stackTraceElement = stackTrace[i3];
            if (z && i4 > i2) {
                list.add(f1353a);
                break;
            } else {
                list.add(stackTraceElement);
                i4++;
                i3++;
            }
        }
        if (z) {
            for (int length2 = stackTrace.length - (i2 / 2); length2 < stackTrace.length; length2++) {
                list.add(stackTrace[length2]);
            }
        }
        for (Throwable th2 : th.getSuppressed()) {
            int i5 = i2 / 2;
            m1819a(th2, list, stackTrace, "Suppressed: ", str2 + "\t", set, i5 > 10 ? i5 : 10);
        }
        Throwable cause = th.getCause();
        if (cause != null) {
            int i6 = i2 / 2;
            m1819a(cause, list, stackTrace, "Caused by: ", str2, set, i6 > 10 ? i6 : 10);
        }
    }

    /* renamed from: a */
    public static boolean m1820a(String str, String[] strArr) {
        if (strArr != null && !TextUtils.isEmpty(str)) {
            for (String str2 : strArr) {
                if (str.contains(str2)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00d5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0029 A[SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.json.JSONObject m1821b(java.lang.String r16) {
        /*
            r0 = r16
            java.lang.String r1 = ")"
            java.lang.String r2 = "("
            r3 = 0
            java.util.Map r4 = java.lang.Thread.getAllStackTraces()     // Catch: java.lang.Throwable -> Le0
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch: java.lang.Throwable -> Le0
            r5.<init>()     // Catch: java.lang.Throwable -> Le0
            if (r4 != 0) goto L13
            return r3
        L13:
            java.lang.String r6 = "thread_all_count"
            int r7 = r4.size()     // Catch: java.lang.Throwable -> Le0
            r5.put(r6, r7)     // Catch: java.lang.Throwable -> Le0
            org.json.JSONArray r6 = new org.json.JSONArray     // Catch: java.lang.Throwable -> Le0
            r6.<init>()     // Catch: java.lang.Throwable -> Le0
            java.util.Set r4 = r4.entrySet()     // Catch: java.lang.Throwable -> Le0
            java.util.Iterator r4 = r4.iterator()     // Catch: java.lang.Throwable -> Le0
        L29:
            boolean r7 = r4.hasNext()     // Catch: java.lang.Throwable -> Le0
            if (r7 == 0) goto Lda
            java.lang.Object r7 = r4.next()     // Catch: java.lang.Throwable -> Le0
            java.util.Map$Entry r7 = (java.util.Map.Entry) r7     // Catch: java.lang.Throwable -> Le0
            org.json.JSONObject r8 = new org.json.JSONObject     // Catch: java.lang.Throwable -> Le0
            r8.<init>()     // Catch: java.lang.Throwable -> Le0
            java.lang.Object r9 = r7.getKey()     // Catch: java.lang.Throwable -> Le0
            java.lang.Thread r9 = (java.lang.Thread) r9     // Catch: java.lang.Throwable -> Le0
            java.lang.String r10 = r9.getName()     // Catch: java.lang.Throwable -> Le0
            boolean r11 = m1825c(r10)     // Catch: java.lang.Throwable -> Le0
            if (r11 != 0) goto L29
            if (r0 == 0) goto L5f
            boolean r11 = r0.equals(r10)     // Catch: java.lang.Throwable -> Le0
            if (r11 != 0) goto L29
            boolean r11 = r10.startsWith(r0)     // Catch: java.lang.Throwable -> Le0
            if (r11 != 0) goto L29
            boolean r10 = r10.endsWith(r0)     // Catch: java.lang.Throwable -> Le0
            if (r10 == 0) goto L5f
            goto L29
        L5f:
            java.lang.String r10 = "thread_name"
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Le0
            r11.<init>()     // Catch: java.lang.Throwable -> Le0
            java.lang.String r12 = r9.getName()     // Catch: java.lang.Throwable -> Le0
            r11.append(r12)     // Catch: java.lang.Throwable -> Le0
            r11.append(r2)     // Catch: java.lang.Throwable -> Le0
            long r12 = r9.getId()     // Catch: java.lang.Throwable -> Le0
            r11.append(r12)     // Catch: java.lang.Throwable -> Le0
            r11.append(r1)     // Catch: java.lang.Throwable -> Le0
            java.lang.String r9 = r11.toString()     // Catch: java.lang.Throwable -> Le0
            r8.put(r10, r9)     // Catch: java.lang.Throwable -> Le0
            java.lang.Object r7 = r7.getValue()     // Catch: java.lang.Throwable -> Le0
            java.lang.StackTraceElement[] r7 = (java.lang.StackTraceElement[]) r7     // Catch: java.lang.Throwable -> Le0
            if (r7 == 0) goto Ld2
            org.json.JSONArray r10 = new org.json.JSONArray     // Catch: java.lang.Throwable -> Le0
            r10.<init>()     // Catch: java.lang.Throwable -> Le0
            int r11 = r7.length     // Catch: java.lang.Throwable -> Le0
            r12 = 0
            r13 = 0
        L91:
            if (r13 >= r11) goto Lc4
            r14 = r7[r13]     // Catch: java.lang.Throwable -> Le0
            java.lang.String r15 = r14.getClassName()     // Catch: java.lang.Throwable -> Le0
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Le0
            r9.<init>()     // Catch: java.lang.Throwable -> Le0
            r9.append(r15)     // Catch: java.lang.Throwable -> Le0
            java.lang.String r15 = "."
            r9.append(r15)     // Catch: java.lang.Throwable -> Le0
            java.lang.String r15 = r14.getMethodName()     // Catch: java.lang.Throwable -> Le0
            r9.append(r15)     // Catch: java.lang.Throwable -> Le0
            r9.append(r2)     // Catch: java.lang.Throwable -> Le0
            int r14 = r14.getLineNumber()     // Catch: java.lang.Throwable -> Le0
            r9.append(r14)     // Catch: java.lang.Throwable -> Le0
            r9.append(r1)     // Catch: java.lang.Throwable -> Le0
            java.lang.String r9 = r9.toString()     // Catch: java.lang.Throwable -> Le0
            r10.put(r9)     // Catch: java.lang.Throwable -> Le0
            int r13 = r13 + 1
            goto L91
        Lc4:
            java.lang.String r7 = "thread_stack"
            r8.put(r7, r10)     // Catch: java.lang.Throwable -> Le0
            int r7 = r10.length()     // Catch: java.lang.Throwable -> Le0
            if (r7 <= 0) goto Ld0
            goto Ld2
        Ld0:
            r9 = 0
            goto Ld3
        Ld2:
            r9 = 1
        Ld3:
            if (r9 == 0) goto L29
            r6.put(r8)     // Catch: java.lang.Throwable -> Le0
            goto L29
        Lda:
            java.lang.String r0 = "thread_stacks"
            r5.put(r0, r6)     // Catch: java.lang.Throwable -> Le0
            return r5
        Le0:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.p020l.C0833v.m1821b(java.lang.String):org.json.JSONObject");
    }

    /* renamed from: b */
    private static void m1822b(Throwable th, int i2) {
        th.getClass().getName();
        String localizedMessage = th.getLocalizedMessage();
        try {
            m1813a(th.getClass().getName(), i2);
            if (localizedMessage != null) {
                m1813a(": ", i2);
                m1813a(localizedMessage, i2);
            }
            m1813a("\n", i2);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    public static StackTraceElement[] m1823b(Throwable th) {
        ArrayList arrayList = new ArrayList();
        try {
            m1818a(th, arrayList);
        } catch (Throwable unused) {
        }
        return (StackTraceElement[]) arrayList.toArray(new StackTraceElement[arrayList.size()]);
    }

    /* renamed from: c */
    private static void m1824c(Throwable th, int i2) {
        if (th == null || i2 <= 0) {
            return;
        }
        m1822b(th, i2);
        for (StackTraceElement stackTraceElement : th.getStackTrace()) {
            m1812a(stackTraceElement, i2);
        }
        for (Throwable th2 : th.getSuppressed()) {
            m1815a(th2, i2, "Suppressed: ", "\t");
        }
        Throwable cause = th.getCause();
        if (cause != null) {
            m1815a(cause, i2, "Caused by: ", "");
        }
    }

    /* renamed from: c */
    private static boolean m1825c(String str) {
        Set<String> m1696a = C0821j.m1696a();
        if (m1696a.contains(str)) {
            return true;
        }
        for (String str2 : m1696a) {
            if (!TextUtils.isEmpty(str) && str.startsWith(str2)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: c */
    public static boolean m1826c(Throwable th) {
        if (th == null) {
            return false;
        }
        int i2 = 0;
        while (th != null) {
            try {
                if (th instanceof OutOfMemoryError) {
                    return true;
                }
                if (i2 > 20) {
                    return false;
                }
                i2++;
                th = th.getCause();
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    /* renamed from: d */
    public static boolean m1827d(Throwable th) {
        if (th == null) {
            return false;
        }
        int i2 = 0;
        while (th != null) {
            try {
                if ((th instanceof OutOfMemoryError) && (th.getMessage().contains("allocate") || th.getMessage().contains("thrown"))) {
                    return true;
                }
                if (i2 > 20) {
                    return false;
                }
                i2++;
                th = th.getCause();
            } catch (Throwable unused) {
                return true;
            }
        }
        return false;
    }
}
