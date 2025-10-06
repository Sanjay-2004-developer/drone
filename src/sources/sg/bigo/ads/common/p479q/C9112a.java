package sg.bigo.ads.common.p479q;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileReader;
import sg.bigo.ads.common.p477o.C9108a;

/* renamed from: sg.bigo.ads.common.q.a */
/* loaded from: classes4.dex */
public final class C9112a {

    /* renamed from: a */
    private static boolean f26477a = false;

    /* renamed from: b */
    private static boolean f26478b = false;

    /* renamed from: c */
    private static int f26479c = 1;

    /* renamed from: d */
    private static long f26480d;

    /* renamed from: sg.bigo.ads.common.q.a$a */
    final class a implements FileFilter {
        a() {
        }

        @Override // java.io.FileFilter
        public final boolean accept(File file) {
            String name = file.getName();
            if (!name.startsWith("cpu")) {
                return false;
            }
            for (int i2 = 3; i2 < name.length(); i2++) {
                if (!Character.isDigit(name.charAt(i2))) {
                    return false;
                }
            }
            return true;
        }
    }

    /* renamed from: a */
    public static int m30667a() {
        if (f26477a) {
            return f26479c;
        }
        int m30620a = C9108a.m30620a();
        f26479c = m30620a;
        if (m30620a != 0) {
            f26477a = true;
            return m30620a;
        }
        try {
            f26479c = new File("/sys/devices/system/cpu/").listFiles(new a()).length;
        } catch (Throwable unused) {
        }
        if (f26479c <= 1) {
            f26479c = Runtime.getRuntime().availableProcessors();
        }
        f26477a = true;
        C9108a.m30621a(f26479c);
        return f26479c;
    }

    /* renamed from: b */
    public static long m30668b() {
        if (f26478b) {
            long j2 = f26480d;
            if (j2 != 0) {
                return j2;
            }
        }
        long m30626b = C9108a.m30626b();
        f26480d = m30626b;
        if (m30626b != 0) {
            f26478b = true;
            return m30626b;
        }
        int i2 = -1;
        int i3 = -1;
        for (int i4 = 0; i4 < m30667a(); i4++) {
            try {
                File file = new File("/sys/devices/system/cpu/cpu" + i4 + "/cpufreq/cpuinfo_max_freq");
                if (file.exists() && file.canRead()) {
                    byte[] bArr = new byte[128];
                    FileInputStream fileInputStream = new FileInputStream(file);
                    try {
                        fileInputStream.read(bArr);
                        int i5 = 0;
                        while (Character.isDigit(bArr[i5]) && i5 < 128) {
                            i5++;
                        }
                        Integer valueOf = Integer.valueOf(Integer.parseInt(new String(bArr, 0, i5)));
                        if (valueOf.intValue() > i3) {
                            i3 = valueOf.intValue();
                        }
                    } catch (NumberFormatException unused) {
                    } catch (Throwable th) {
                        fileInputStream.close();
                        throw th;
                    }
                    fileInputStream.close();
                }
            } catch (Exception unused2) {
            }
        }
        if (i3 == -1) {
            FileReader fileReader = new FileReader("/proc/cpuinfo");
            BufferedReader bufferedReader = new BufferedReader(fileReader);
            while (true) {
                try {
                    String readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        break;
                    }
                    String[] split = readLine.split(":", 2);
                    if ("cpu MHz".equals(split[0].replaceAll("[\\t\\n\\r]", ""))) {
                        int parseDouble = (split[1].contains(".") ? (int) Double.parseDouble(split[1]) : Integer.parseInt(split[1])) * 1000;
                        if (parseDouble > i3) {
                            i3 = parseDouble;
                        }
                    }
                } catch (Exception unused3) {
                } catch (Throwable th2) {
                    fileReader.close();
                    bufferedReader.close();
                    throw th2;
                }
            }
            fileReader.close();
            bufferedReader.close();
        }
        i2 = i3;
        f26478b = true;
        long j3 = i2 / 1000;
        f26480d = j3;
        C9108a.m30622a(j3);
        return f26480d;
    }
}
