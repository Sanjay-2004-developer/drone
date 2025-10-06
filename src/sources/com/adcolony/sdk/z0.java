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
import com.adcolony.sdk.e0;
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

/* loaded from: classes.dex */
class z0 {

    /* renamed from: a, reason: collision with root package name */
    private static ExecutorService f795a = h();

    /* renamed from: b, reason: collision with root package name */
    static Handler f796b;

    class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f797a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f798b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f799c;

        a(Context context, String str, int i2) {
            this.f797a = context;
            this.f798b = str;
            this.f799c = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Toast.makeText(this.f797a, this.f798b, this.f799c).show();
        }
    }

    interface b extends Runnable {
        boolean a();
    }

    static boolean a(ExecutorService executorService, Runnable runnable) {
        try {
            executorService.execute(runnable);
            return true;
        } catch (RejectedExecutionException unused) {
            return false;
        }
    }

    static String b(Context context, String str) {
        return b(c(context), str);
    }

    static SharedPreferences c(Context context) {
        try {
            Class.forName("androidx.preference.PreferenceManager");
            return PreferenceManager.getDefaultSharedPreferences(context);
        } catch (ClassNotFoundException unused) {
            return context.getSharedPreferences(context.getPackageName() + "_preferences", 0);
        }
    }

    @Deprecated
    static int d() {
        Context a2 = com.adcolony.sdk.a.a();
        if (a2 == null) {
            return 0;
        }
        try {
            return a2.getPackageManager().getPackageInfo(a2.getPackageName(), 0).versionCode;
        } catch (Exception unused) {
            new e0.a().a("Failed to retrieve package info.").a(e0.f366i);
            return 0;
        }
    }

    private static Handler e() {
        Looper mainLooper = Looper.getMainLooper();
        if (mainLooper == null) {
            return null;
        }
        if (f796b == null) {
            f796b = new Handler(mainLooper);
        }
        return f796b;
    }

    static int f(String str) {
        try {
            return (int) Long.parseLong(str, 16);
        } catch (NumberFormatException unused) {
            new e0.a().a("Unable to parse '").a(str).a("' as a color.").a(e0.f364g);
            return ViewCompat.MEASURED_STATE_MASK;
        }
    }

    static boolean g() {
        Context a2 = com.adcolony.sdk.a.a();
        return a2 != null && Build.VERSION.SDK_INT >= 24 && (a2 instanceof Activity) && ((Activity) a2).isInMultiWindowMode();
    }

    static ExecutorService h() {
        return new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue());
    }

    static class c {

        /* renamed from: a, reason: collision with root package name */
        private long f800a;

        /* renamed from: b, reason: collision with root package name */
        private long f801b = System.currentTimeMillis();

        c(long j2) {
            a(j2);
        }

        void a(long j2) {
            this.f800a = j2;
            this.f801b = System.currentTimeMillis() + this.f800a;
        }

        long b() {
            return this.f800a;
        }

        long c() {
            return this.f801b - this.f800a;
        }

        long d() {
            long currentTimeMillis = this.f801b - System.currentTimeMillis();
            if (currentTimeMillis <= 0) {
                return 0L;
            }
            return currentTimeMillis;
        }

        public String toString() {
            return String.valueOf(d() / 1000.0d);
        }

        boolean a() {
            return d() == 0;
        }
    }

    static boolean a(Runnable runnable) {
        return a(f795a, runnable);
    }

    static String b(SharedPreferences sharedPreferences, String str) {
        try {
            return sharedPreferences.getString(str, null);
        } catch (ClassCastException unused) {
            new e0.a().a("Key " + str + " in SharedPreferences ").a("does not have a String value.").a(e0.f364g);
            return null;
        }
    }

    static int a(Context context, String str) {
        return a(c(context), str);
    }

    static int a(SharedPreferences sharedPreferences, String str) {
        try {
            return sharedPreferences.getInt(str, -1);
        } catch (ClassCastException unused) {
            new e0.a().a("Key " + str + " in SharedPreferences ").a("does not have an int value.").a(e0.f364g);
            return -1;
        }
    }

    static Date g(String str) {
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

    static f1 c(f1 f1Var) {
        f1Var.a(new String[]{"ads_to_restore"});
        return f1Var;
    }

    static int f(Context context) {
        int identifier;
        if (context != null && (identifier = context.getResources().getIdentifier("status_bar_height", "dimen", DtbConstants.NATIVE_OS_NAME)) > 0) {
            return context.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    static f1 b(f1 f1Var) {
        f1Var.r("launch_metadata");
        return f1Var;
    }

    static boolean e(String str) {
        if (str != null && str.length() <= 128) {
            return true;
        }
        new e0.a().a("String must be non-null and the max length is 128 characters.").a(e0.f363f);
        return false;
    }

    static String b() {
        Application application;
        Context a2 = com.adcolony.sdk.a.a();
        if (a2 == null) {
            return "";
        }
        if (a2 instanceof Application) {
            application = (Application) a2;
        } else {
            application = ((Activity) a2).getApplication();
        }
        PackageManager packageManager = application.getPackageManager();
        try {
            return packageManager.getApplicationLabel(packageManager.getApplicationInfo(a2.getPackageName(), 0)).toString();
        } catch (Exception unused) {
            new e0.a().a("Failed to retrieve application label.").a(e0.f366i);
            return "";
        }
    }

    static boolean c(String str) {
        Application application;
        Context a2 = com.adcolony.sdk.a.a();
        if (a2 == null) {
            return false;
        }
        try {
            if (a2 instanceof Application) {
                application = (Application) a2;
            } else {
                application = ((Activity) a2).getApplication();
            }
            application.getPackageManager().getApplicationInfo(str, 0);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    static f1 a(f1 f1Var) {
        f1Var.a(new String[]{"data_path", "media_path", "temp_storage_path", "device_api", "display_dpi", "mac_address", "memory_class", "memory_used_mb", "model", "arch", "timezone_ietf", "timezone_gmt_m", "timezone_dst_m", "density", "dark_mode", "launch_metadata"});
        return f1Var;
    }

    static String d(Context context) {
        try {
            return context.getPackageName();
        } catch (Exception unused) {
            return "unknown";
        }
    }

    static String f() {
        Context a2 = com.adcolony.sdk.a.a();
        return ((a2 instanceof Activity) && a2.getResources().getConfiguration().orientation == 1) ? "portrait" : "landscape";
    }

    static int d(String str) {
        str.hashCode();
        if (str.equals("portrait")) {
            return 0;
        }
        return !str.equals("landscape") ? -1 : 1;
    }

    static e1 e(Context context) {
        e1 a2 = c0.a();
        if (context != null) {
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 4096);
                if (packageInfo.requestedPermissions != null) {
                    a2 = c0.a();
                    int i2 = 0;
                    while (true) {
                        String[] strArr = packageInfo.requestedPermissions;
                        if (i2 >= strArr.length) {
                            break;
                        }
                        a2.b(strArr[i2]);
                        i2++;
                    }
                }
            } catch (Exception unused) {
            }
        }
        return a2;
    }

    static String c() {
        Context a2 = com.adcolony.sdk.a.a();
        if (a2 == null) {
            return "1.0";
        }
        try {
            return a2.getPackageManager().getPackageInfo(a2.getPackageName(), 0).versionName;
        } catch (Exception unused) {
            new e0.a().a("Failed to retrieve package info.").a(e0.f366i);
            return "1.0";
        }
    }

    static int a(String str) {
        CRC32 crc32 = new CRC32();
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            crc32.update(str.charAt(i2));
        }
        return (int) crc32.getValue();
    }

    static boolean c(Runnable runnable) {
        Handler e2;
        if (runnable == null || (e2 = e()) == null) {
            return false;
        }
        e2.removeCallbacks(runnable);
        return true;
    }

    static String b(String str) {
        try {
            return d1.a(str);
        } catch (Exception unused) {
            return null;
        }
    }

    static boolean b(Runnable runnable) {
        Handler e2;
        if (runnable == null || (e2 = e()) == null) {
            return false;
        }
        if (e2.getLooper() == Looper.myLooper()) {
            runnable.run();
            return true;
        }
        return e2.post(runnable);
    }

    static String a() {
        return UUID.randomUUID().toString();
    }

    static e1 a(int i2) {
        e1 a2 = c0.a();
        for (int i3 = 0; i3 < i2; i3++) {
            c0.a(a2, a());
        }
        return a2;
    }

    static boolean a(Runnable runnable, long j2) {
        if (runnable == null) {
            return false;
        }
        if (j2 <= 0) {
            return b(runnable);
        }
        Handler e2 = e();
        if (e2 != null) {
            return e2.postDelayed(runnable, j2);
        }
        return false;
    }

    static boolean b(AudioManager audioManager) {
        if (audioManager == null) {
            new e0.a().a("isAudioEnabled() called with a null AudioManager").a(e0.f366i);
            return false;
        }
        try {
            return audioManager.getStreamVolume(3) > 0;
        } catch (Exception e2) {
            new e0.a().a("Exception occurred when accessing AudioManager.getStreamVolume: ").a(e2.toString()).a(e0.f366i);
            return false;
        }
    }

    static boolean a(b bVar) {
        Handler e2;
        if (bVar == null || (e2 = e()) == null) {
            return false;
        }
        e2.removeCallbacks(bVar);
        if (bVar.a()) {
            return true;
        }
        if (e2.getLooper() == Looper.myLooper()) {
            bVar.run();
            return true;
        }
        e2.post(bVar);
        return true;
    }

    static double a(AudioManager audioManager) {
        if (audioManager == null) {
            new e0.a().a("getAudioVolume() called with a null AudioManager").a(e0.f366i);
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
            new e0.a().a("Exception occurred when accessing AudioManager: ").a(e2.toString()).a(e0.f366i);
            return 0.0d;
        }
    }

    static int b(Context context) {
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

    static String b(e1 e1Var) throws JSONException {
        String str = "";
        for (int i2 = 0; i2 < e1Var.b(); i2++) {
            if (i2 > 0) {
                str = str + ",";
            }
            str = str + e1Var.b(i2);
        }
        return str;
    }

    static int b(v0 v0Var) {
        boolean z = false;
        try {
            Context a2 = com.adcolony.sdk.a.a();
            if (a2 == null) {
                return 0;
            }
            int i2 = (int) (a2.getPackageManager().getPackageInfo(a2.getPackageName(), 0).lastUpdateTime / 1000);
            f1 g2 = v0Var.g();
            int i3 = 1;
            if (!g2.a("last_update")) {
                z = true;
                i3 = 2;
            } else if (c0.d(g2, "last_update") != i2) {
                z = true;
            } else {
                i3 = 0;
            }
            if (z) {
                try {
                    c0.b(g2, "last_update", i2);
                    v0Var.a(g2);
                } catch (Exception unused) {
                    return i3;
                }
            }
            return i3;
        } catch (Exception unused2) {
            return 0;
        }
    }

    static AudioManager a(Context context) {
        if (context == null) {
            new e0.a().a("getAudioManager called with a null Context").a(e0.f366i);
            return null;
        }
        return (AudioManager) context.getSystemService("audio");
    }

    static boolean a(String str, File file) {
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
                            new e0.a().a("Exception on closing MD5 input stream").a(e0.f366i);
                        }
                    }
                }
                return str.equals(String.format("%40s", new BigInteger(1, messageDigest.digest()).toString(16)).replace(' ', '0'));
            } catch (FileNotFoundException unused2) {
                new e0.a().a("Exception while getting FileInputStream").a(e0.f366i);
                return false;
            }
        } catch (NoSuchAlgorithmException unused3) {
            new e0.a().a("Exception while getting Digest").a(e0.f366i);
            return false;
        }
    }

    static int b(View view) {
        if (view == null) {
            return 0;
        }
        view.getLocationOnScreen(new int[]{0, 0});
        return (int) (r0[1] / com.adcolony.sdk.a.b().n().s());
    }

    private static void b(Vibrator vibrator, long j2) {
        if (Build.VERSION.SDK_INT >= 26) {
            a(vibrator, j2);
        } else {
            vibrator.vibrate(j2);
        }
    }

    static String a(e1 e1Var) throws JSONException {
        String str = "";
        for (int i2 = 0; i2 < e1Var.b(); i2++) {
            if (i2 > 0) {
                str = str + ",";
            }
            switch (e1Var.b(i2)) {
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

    static boolean a(Intent intent, boolean z) {
        try {
            Context a2 = com.adcolony.sdk.a.a();
            if (a2 == null) {
                return false;
            }
            if (!(a2 instanceof Activity)) {
                intent.addFlags(268435456);
            }
            AdColonyInterstitial j2 = com.adcolony.sdk.a.b().j();
            if (j2 != null && j2.i()) {
                j2.e().f();
            }
            if (z) {
                a2.startActivity(Intent.createChooser(intent, "Handle this via..."));
                return true;
            }
            a2.startActivity(intent);
            return true;
        } catch (Exception e2) {
            new e0.a().a(e2.toString()).a(e0.f364g);
            return false;
        }
    }

    static boolean a(Intent intent) {
        return a(intent, false);
    }

    static boolean a(String str, int i2) {
        Context a2 = com.adcolony.sdk.a.a();
        if (a2 == null) {
            return false;
        }
        b(new a(a2, str, i2));
        return true;
    }

    static String a(v0 v0Var) {
        f1 g2 = v0Var.g();
        String h2 = c0.h(g2, "adc_alt_id");
        if (!h2.isEmpty()) {
            return h2;
        }
        String a2 = a();
        c0.a(g2, "adc_alt_id", a2);
        v0Var.a(g2);
        return a2;
    }

    static int a(View view) {
        if (view == null) {
            return 0;
        }
        view.getLocationOnScreen(new int[]{0, 0});
        return (int) (r1[0] / com.adcolony.sdk.a.b().n().s());
    }

    static boolean a(Context context, long j2) {
        try {
            Vibrator vibrator = (Vibrator) context.getSystemService("vibrator");
            if (vibrator == null || !vibrator.hasVibrator()) {
                return false;
            }
            b(vibrator, j2);
            return true;
        } catch (Exception unused) {
            new e0.a().a("Vibrate command failed.").a(e0.f363f);
            return false;
        }
    }

    private static void a(Vibrator vibrator, long j2) {
        vibrator.vibrate(VibrationEffect.createOneShot(j2, -1));
    }
}
