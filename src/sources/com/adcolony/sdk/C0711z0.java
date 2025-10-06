package com.adcolony.sdk;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.view.View;
import android.widget.Toast;
import androidx.core.view.ViewCompat;
import androidx.preference.PreferenceManager;
import com.adcolony.sdk.C0666e0;
import com.amazon.device.ads.DtbConstants;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.zip.CRC32;
import org.json.JSONException;

/* renamed from: com.adcolony.sdk.z0 */
/* loaded from: classes.dex */
class C0711z0 {

    /* renamed from: a */
    private static ExecutorService f938a = m1088h();

    /* renamed from: b */
    static Handler f939b;

    /* renamed from: com.adcolony.sdk.z0$a */
    class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Context f940a;

        /* renamed from: b */
        final /* synthetic */ String f941b;

        /* renamed from: c */
        final /* synthetic */ int f942c;

        a(Context context, String str, int i2) {
            this.f940a = context;
            this.f941b = str;
            this.f942c = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Toast.makeText(this.f940a, this.f941b, this.f942c).show();
        }
    }

    /* renamed from: com.adcolony.sdk.z0$b */
    interface b extends Runnable {
        /* renamed from: a */
        boolean mo70a();
    }

    /* renamed from: a */
    static boolean m1059a(ExecutorService executorService, Runnable runnable) {
        try {
            executorService.execute(runnable);
            return true;
        } catch (RejectedExecutionException unused) {
            return false;
        }
    }

    /* renamed from: b */
    static String m1065b(Context context, String str) {
        return m1066b(m1072c(context), str);
    }

    /* renamed from: c */
    static SharedPreferences m1072c(Context context) {
        try {
            Class.forName("androidx.preference.PreferenceManager");
            return PreferenceManager.getDefaultSharedPreferences(context);
        } catch (ClassNotFoundException unused) {
            return context.getSharedPreferences(context.getPackageName() + "_preferences", 0);
        }
    }

    @Deprecated
    /* renamed from: d */
    static int m1077d() {
        Context m152a = C0653a.m152a();
        if (m152a == null) {
            return 0;
        }
        try {
            return m152a.getPackageManager().getPackageInfo(m152a.getPackageName(), 0).versionCode;
        } catch (Exception unused) {
            new C0666e0.a().m427a("Failed to retrieve package info.").m428a(C0666e0.f464i);
            return 0;
        }
    }

    /* renamed from: e */
    private static Handler m1080e() {
        Looper mainLooper = Looper.getMainLooper();
        if (mainLooper == null) {
            return null;
        }
        if (f939b == null) {
            f939b = new Handler(mainLooper);
        }
        return f939b;
    }

    /* renamed from: f */
    static int m1084f(String str) {
        try {
            return (int) Long.parseLong(str, 16);
        } catch (NumberFormatException unused) {
            new C0666e0.a().m427a("Unable to parse '").m427a(str).m427a("' as a color.").m428a(C0666e0.f462g);
            return ViewCompat.MEASURED_STATE_MASK;
        }
    }

    /* renamed from: g */
    static boolean m1087g() {
        Context m152a = C0653a.m152a();
        return m152a != null && Build.VERSION.SDK_INT >= 24 && (m152a instanceof Activity) && ((Activity) m152a).isInMultiWindowMode();
    }

    /* renamed from: h */
    static ExecutorService m1088h() {
        return new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue());
    }

    /* renamed from: com.adcolony.sdk.z0$c */
    static class c {

        /* renamed from: a */
        private long f943a;

        /* renamed from: b */
        private long f944b = System.currentTimeMillis();

        c(long j2) {
            m1089a(j2);
        }

        /* renamed from: a */
        void m1089a(long j2) {
            this.f943a = j2;
            this.f944b = System.currentTimeMillis() + this.f943a;
        }

        /* renamed from: b */
        long m1091b() {
            return this.f943a;
        }

        /* renamed from: c */
        long m1092c() {
            return this.f944b - this.f943a;
        }

        /* renamed from: d */
        long m1093d() {
            long currentTimeMillis = this.f944b - System.currentTimeMillis();
            if (currentTimeMillis <= 0) {
                return 0L;
            }
            return currentTimeMillis;
        }

        public String toString() {
            return String.valueOf(m1093d() / 1000.0d);
        }

        /* renamed from: a */
        boolean m1090a() {
            return m1093d() == 0;
        }
    }

    /* renamed from: a */
    static boolean m1055a(Runnable runnable) {
        return m1059a(f938a, runnable);
    }

    /* renamed from: b */
    static String m1066b(SharedPreferences sharedPreferences, String str) {
        try {
            return sharedPreferences.getString(str, null);
        } catch (ClassCastException unused) {
            new C0666e0.a().m427a("Key " + str + " in SharedPreferences ").m427a("does not have a String value.").m428a(C0666e0.f462g);
            return null;
        }
    }

    /* renamed from: a */
    static int m1040a(Context context, String str) {
        return m1041a(m1072c(context), str);
    }

    /* renamed from: a */
    static int m1041a(SharedPreferences sharedPreferences, String str) {
        try {
            return sharedPreferences.getInt(str, -1);
        } catch (ClassCastException unused) {
            new C0666e0.a().m427a("Key " + str + " in SharedPreferences ").m427a("does not have an int value.").m428a(C0666e0.f462g);
            return -1;
        }
    }

    /* renamed from: g */
    static Date m1086g(String str) {
        Locale locale = Locale.US;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mmZ", locale);
        try {
            try {
                try {
                    return simpleDateFormat.parse(str);
                } catch (Exception unused) {
                    return new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", locale).parse(str);
                }
            } catch (Exception unused2) {
                return null;
            }
        } catch (Exception unused3) {
            return new SimpleDateFormat("yyyy-MM-dd", locale).parse(str);
        }
    }

    /* renamed from: c */
    static C0670f1 m1073c(C0670f1 c0670f1) {
        c0670f1.m467a(new String[]{"ads_to_restore"});
        return c0670f1;
    }

    /* renamed from: f */
    static int m1083f(Context context) {
        int identifier;
        if (context != null && (identifier = context.getResources().getIdentifier("status_bar_height", "dimen", DtbConstants.NATIVE_OS_NAME)) > 0) {
            return context.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    /* renamed from: b */
    static C0670f1 m1063b(C0670f1 c0670f1) {
        c0670f1.m495r("launch_metadata");
        return c0670f1;
    }

    /* renamed from: e */
    static boolean m1082e(String str) {
        if (str != null && str.length() <= 128) {
            return true;
        }
        new C0666e0.a().m427a("String must be non-null and the max length is 128 characters.").m428a(C0666e0.f461f);
        return false;
    }

    /* renamed from: b */
    static String m1064b() {
        Application application;
        Context m152a = C0653a.m152a();
        if (m152a == null) {
            return "";
        }
        if (m152a instanceof Application) {
            application = (Application) m152a;
        } else {
            application = ((Activity) m152a).getApplication();
        }
        PackageManager packageManager = application.getPackageManager();
        try {
            return packageManager.getApplicationLabel(packageManager.getApplicationInfo(m152a.getPackageName(), 0)).toString();
        } catch (Exception unused) {
            new C0666e0.a().m427a("Failed to retrieve application label.").m428a(C0666e0.f464i);
            return "";
        }
    }

    /* renamed from: c */
    static boolean m1076c(String str) {
        Application application;
        Context m152a = C0653a.m152a();
        if (m152a == null) {
            return false;
        }
        try {
            if (m152a instanceof Application) {
                application = (Application) m152a;
            } else {
                application = ((Activity) m152a).getApplication();
            }
            application.getPackageManager().getApplicationInfo(str, 0);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: a */
    static C0670f1 m1046a(C0670f1 c0670f1) {
        c0670f1.m467a(new String[]{"data_path", "media_path", "temp_storage_path", "device_api", "display_dpi", "mac_address", "memory_class", "memory_used_mb", "model", "arch", "timezone_ietf", "timezone_gmt_m", "timezone_dst_m", "density", "dark_mode", "launch_metadata"});
        return c0670f1;
    }

    /* renamed from: d */
    static String m1079d(Context context) {
        try {
            return context.getPackageName();
        } catch (Exception unused) {
            return "unknown";
        }
    }

    /* renamed from: f */
    static String m1085f() {
        Context m152a = C0653a.m152a();
        return ((m152a instanceof Activity) && m152a.getResources().getConfiguration().orientation == 1) ? "portrait" : "landscape";
    }

    /* renamed from: d */
    static int m1078d(String str) {
        str.hashCode();
        if (str.equals("portrait")) {
            return 0;
        }
        return !str.equals("landscape") ? -1 : 1;
    }

    /* renamed from: e */
    static C0667e1 m1081e(Context context) {
        C0667e1 m309a = C0660c0.m309a();
        if (context != null) {
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 4096);
                if (packageInfo.requestedPermissions != null) {
                    m309a = C0660c0.m309a();
                    int i2 = 0;
                    while (true) {
                        String[] strArr = packageInfo.requestedPermissions;
                        if (i2 >= strArr.length) {
                            break;
                        }
                        m309a.m435b(strArr[i2]);
                        i2++;
                    }
                }
            } catch (Exception unused) {
            }
        }
        return m309a;
    }

    /* renamed from: c */
    static String m1074c() {
        Context m152a = C0653a.m152a();
        if (m152a == null) {
            return "1.0";
        }
        try {
            return m152a.getPackageManager().getPackageInfo(m152a.getPackageName(), 0).versionName;
        } catch (Exception unused) {
            new C0666e0.a().m427a("Failed to retrieve package info.").m428a(C0666e0.f464i);
            return "1.0";
        }
    }

    /* renamed from: a */
    static int m1043a(String str) {
        CRC32 crc32 = new CRC32();
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            crc32.update(str.charAt(i2));
        }
        return (int) crc32.getValue();
    }

    /* renamed from: c */
    static boolean m1075c(Runnable runnable) {
        Handler m1080e;
        if (runnable == null || (m1080e = m1080e()) == null) {
            return false;
        }
        m1080e.removeCallbacks(runnable);
        return true;
    }

    /* renamed from: b */
    static String m1068b(String str) {
        try {
            return C0664d1.m418a(str);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: b */
    static boolean m1071b(Runnable runnable) {
        Handler m1080e;
        if (runnable == null || (m1080e = m1080e()) == null) {
            return false;
        }
        if (m1080e.getLooper() == Looper.myLooper()) {
            runnable.run();
            return true;
        }
        return m1080e.post(runnable);
    }

    /* renamed from: a */
    static String m1047a() {
        return UUID.randomUUID().toString();
    }

    /* renamed from: a */
    static C0667e1 m1045a(int i2) {
        C0667e1 m309a = C0660c0.m309a();
        for (int i3 = 0; i3 < i2; i3++) {
            C0660c0.m316a(m309a, m1047a());
        }
        return m309a;
    }

    /* renamed from: a */
    static boolean m1056a(Runnable runnable, long j2) {
        if (runnable == null) {
            return false;
        }
        if (j2 <= 0) {
            return m1071b(runnable);
        }
        Handler m1080e = m1080e();
        if (m1080e != null) {
            return m1080e.postDelayed(runnable, j2);
        }
        return false;
    }

    /* renamed from: b */
    static boolean m1070b(AudioManager audioManager) {
        if (audioManager == null) {
            new C0666e0.a().m427a("isAudioEnabled() called with a null AudioManager").m428a(C0666e0.f464i);
            return false;
        }
        try {
            return audioManager.getStreamVolume(3) > 0;
        } catch (Exception e2) {
            new C0666e0.a().m427a("Exception occurred when accessing AudioManager.getStreamVolume: ").m427a(e2.toString()).m428a(C0666e0.f464i);
            return false;
        }
    }

    /* renamed from: a */
    static boolean m1054a(b bVar) {
        Handler m1080e;
        if (bVar == null || (m1080e = m1080e()) == null) {
            return false;
        }
        m1080e.removeCallbacks(bVar);
        if (bVar.mo70a()) {
            return true;
        }
        if (m1080e.getLooper() == Looper.myLooper()) {
            bVar.run();
            return true;
        }
        m1080e.post(bVar);
        return true;
    }

    /* renamed from: a */
    static double m1039a(AudioManager audioManager) {
        if (audioManager == null) {
            new C0666e0.a().m427a("getAudioVolume() called with a null AudioManager").m428a(C0666e0.f464i);
            return 0.0d;
        }
        try {
            double streamVolume = audioManager.getStreamVolume(3);
            double streamMaxVolume = audioManager.getStreamMaxVolume(3);
            if (streamMaxVolume == 0.0d) {
                return 0.0d;
            }
            return streamVolume / streamMaxVolume;
        } catch (Exception e2) {
            new C0666e0.a().m427a("Exception occurred when accessing AudioManager: ").m427a(e2.toString()).m428a(C0666e0.f464i);
            return 0.0d;
        }
    }

    /* renamed from: b */
    static int m1060b(Context context) {
        int identifier;
        if (context == null) {
            return 0;
        }
        if (context.getResources().getConfiguration().orientation == 1) {
            identifier = context.getResources().getIdentifier("navigation_bar_height", "dimen", DtbConstants.NATIVE_OS_NAME);
        } else {
            identifier = context.getResources().getIdentifier("navigation_bar_height_landscape", "dimen", DtbConstants.NATIVE_OS_NAME);
        }
        if (identifier > 0) {
            return context.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    /* renamed from: b */
    static String m1067b(C0667e1 c0667e1) throws JSONException {
        String str = "";
        for (int i2 = 0; i2 < c0667e1.m433b(); i2++) {
            if (i2 > 0) {
                str = str + ",";
            }
            str = str + c0667e1.m434b(i2);
        }
        return str;
    }

    /* renamed from: b */
    static int m1062b(C0703v0 c0703v0) {
        boolean z = false;
        try {
            Context m152a = C0653a.m152a();
            if (m152a == null) {
                return 0;
            }
            int i2 = (int) (m152a.getPackageManager().getPackageInfo(m152a.getPackageName(), 0).lastUpdateTime / 1000);
            C0670f1 m963g = c0703v0.m963g();
            int i3 = 1;
            if (!m963g.m468a("last_update")) {
                z = true;
                i3 = 2;
            } else if (C0660c0.m333d(m963g, "last_update") != i2) {
                z = true;
            } else {
                i3 = 0;
            }
            if (z) {
                try {
                    C0660c0.m327b(m963g, "last_update", i2);
                    c0703v0.m957a(m963g);
                } catch (Exception unused) {
                    return i3;
                }
            }
            return i3;
        } catch (Exception unused2) {
            return 0;
        }
    }

    /* renamed from: a */
    static AudioManager m1044a(Context context) {
        if (context == null) {
            new C0666e0.a().m427a("getAudioManager called with a null Context").m428a(C0666e0.f464i);
            return null;
        }
        return (AudioManager) context.getSystemService("audio");
    }

    /* renamed from: a */
    static boolean m1058a(String str, File file) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA1");
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                byte[] bArr = new byte[8192];
                while (true) {
                    try {
                        try {
                            int read = fileInputStream.read(bArr);
                            if (read <= 0) {
                                break;
                            }
                            messageDigest.update(bArr, 0, read);
                        } catch (IOException e2) {
                            throw new RuntimeException("Unable to process file for MD5", e2);
                        }
                    } finally {
                        try {
                            fileInputStream.close();
                        } catch (IOException unused) {
                            new C0666e0.a().m427a("Exception on closing MD5 input stream").m428a(C0666e0.f464i);
                        }
                    }
                }
                return str.equals(String.format("%40s", new BigInteger(1, messageDigest.digest()).toString(16)).replace(' ', '0'));
            } catch (FileNotFoundException unused2) {
                new C0666e0.a().m427a("Exception while getting FileInputStream").m428a(C0666e0.f464i);
                return false;
            }
        } catch (NoSuchAlgorithmException unused3) {
            new C0666e0.a().m427a("Exception while getting Digest").m428a(C0666e0.f464i);
            return false;
        }
    }

    /* renamed from: b */
    static int m1061b(View view) {
        if (view == null) {
            return 0;
        }
        view.getLocationOnScreen(new int[]{0, 0});
        return (int) (r0[1] / C0653a.m159b().m663n().m846s());
    }

    /* renamed from: b */
    private static void m1069b(Vibrator vibrator, long j2) {
        if (Build.VERSION.SDK_INT >= 26) {
            m1050a(vibrator, j2);
        } else {
            vibrator.vibrate(j2);
        }
    }

    /* renamed from: a */
    static String m1048a(C0667e1 c0667e1) throws JSONException {
        String str = "";
        for (int i2 = 0; i2 < c0667e1.m433b(); i2++) {
            if (i2 > 0) {
                str = str + ",";
            }
            switch (c0667e1.m434b(i2)) {
                case 1:
                    str = str + "MO";
                    break;
                case 2:
                    str = str + "TU";
                    break;
                case 3:
                    str = str + "WE";
                    break;
                case 4:
                    str = str + "TH";
                    break;
                case 5:
                    str = str + "FR";
                    break;
                case 6:
                    str = str + "SA";
                    break;
                case 7:
                    str = str + "SU";
                    break;
            }
        }
        return str;
    }

    /* renamed from: a */
    static boolean m1053a(Intent intent, boolean z) {
        try {
            Context m152a = C0653a.m152a();
            if (m152a == null) {
                return false;
            }
            if (!(m152a instanceof Activity)) {
                intent.addFlags(268435456);
            }
            AdColonyInterstitial m659j = C0653a.m159b().m659j();
            if (m659j != null && m659j.m128i()) {
                m659j.m123e().m795f();
            }
            if (z) {
                m152a.startActivity(Intent.createChooser(intent, "Handle this via..."));
                return true;
            }
            m152a.startActivity(intent);
            return true;
        } catch (Exception e2) {
            new C0666e0.a().m427a(e2.toString()).m428a(C0666e0.f462g);
            return false;
        }
    }

    /* renamed from: a */
    static boolean m1052a(Intent intent) {
        return m1053a(intent, false);
    }

    /* renamed from: a */
    static boolean m1057a(String str, int i2) {
        Context m152a = C0653a.m152a();
        if (m152a == null) {
            return false;
        }
        m1071b(new a(m152a, str, i2));
        return true;
    }

    /* renamed from: a */
    static String m1049a(C0703v0 c0703v0) {
        C0670f1 m963g = c0703v0.m963g();
        String m337h = C0660c0.m337h(m963g, "adc_alt_id");
        if (!m337h.isEmpty()) {
            return m337h;
        }
        String m1047a = m1047a();
        C0660c0.m320a(m963g, "adc_alt_id", m1047a);
        c0703v0.m957a(m963g);
        return m1047a;
    }

    /* renamed from: a */
    static int m1042a(View view) {
        if (view == null) {
            return 0;
        }
        view.getLocationOnScreen(new int[]{0, 0});
        return (int) (r1[0] / C0653a.m159b().m663n().m846s());
    }

    /* renamed from: a */
    static boolean m1051a(Context context, long j2) {
        try {
            Vibrator vibrator = (Vibrator) context.getSystemService("vibrator");
            if (vibrator == null || !vibrator.hasVibrator()) {
                return false;
            }
            m1069b(vibrator, j2);
            return true;
        } catch (Exception unused) {
            new C0666e0.a().m427a("Vibrate command failed.").m428a(C0666e0.f461f);
            return false;
        }
    }

    /* renamed from: a */
    private static void m1050a(Vibrator vibrator, long j2) {
        vibrator.vibrate(VibrationEffect.createOneShot(j2, -1));
    }
}
