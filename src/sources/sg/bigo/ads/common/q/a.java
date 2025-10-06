package sg.bigo.ads.common.q;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileReader;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f18705a = false;

    /* renamed from: b, reason: collision with root package name */
    private static boolean f18706b = false;

    /* renamed from: c, reason: collision with root package name */
    private static int f18707c = 1;

    /* renamed from: d, reason: collision with root package name */
    private static long f18708d;

    /* renamed from: sg.bigo.ads.common.q.a$a, reason: collision with other inner class name */
    final class C0352a implements FileFilter {
        C0352a() {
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

    public static int a() {
        if (f18705a) {
            return f18707c;
        }
        int a2 = sg.bigo.ads.common.o.a.a();
        f18707c = a2;
        if (a2 != 0) {
            f18705a = true;
            return a2;
        }
        try {
            f18707c = new File("/sys/devices/system/cpu/").listFiles(new C0352a()).length;
        } catch (Throwable unused) {
        }
        if (f18707c <= 1) {
            f18707c = Runtime.getRuntime().availableProcessors();
        }
        f18705a = true;
        sg.bigo.ads.common.o.a.a(f18707c);
        return f18707c;
    }

    public static long b() {
        if (f18706b) {
            long j2 = f18708d;
            if (j2 != 0) {
                return j2;
            }
        }
        long b2 = sg.bigo.ads.common.o.a.b();
        f18708d = b2;
        if (b2 != 0) {
            f18706b = true;
            return b2;
        }
        int i2 = -1;
        int i3 = -1;
        for (int i4 = 0; i4 < a(); i4++) {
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
        f18706b = true;
        long j3 = i2 / 1000;
        f18708d = j3;
        sg.bigo.ads.common.o.a.a(j3);
        return f18708d;
    }
}
