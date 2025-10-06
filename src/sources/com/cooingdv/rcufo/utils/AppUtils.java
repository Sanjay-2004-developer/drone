package com.cooingdv.rcufo.utils;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.LocaleList;
import android.os.ParcelFileDescriptor;
import android.os.StatFs;
import android.provider.MediaStore;
import android.provider.Settings;
import android.text.TextUtils;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Window;
import android.view.WindowManager;
import com.cooingdv.rcufo.base.MainApplication;
import com.cooingdv.rcufo.beans.FileInfo;
import com.cooingdv.rcufo.tools.IConstants;
import com.cooingdv.rcufo.tools.PreferencesHelper;
import com.cooingdv.rcufo.tools.TimeFormater;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import dalvik.system.DexFile;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

/* loaded from: classes2.dex */
public class AppUtils implements IConstants {
    private static final String TAG = "AppUtils";

    public static int dip2px(Context context, float f2) {
        return (int) ((f2 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static int getScreenWidth(Context context) {
        return ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getWidth();
    }

    public static String getAppStoragePath(MainApplication mainApplication, String str, boolean z) {
        if (mainApplication == null) {
            Dbug.m18532e(TAG, "getAppStoragePath: application is null!");
            return null;
        }
        if (z) {
            return splicingFilePath(mainApplication.getAppName(), mainApplication.getDeviceUUID(), str, "RearView");
        }
        return splicingFilePath(mainApplication.getAppName(), mainApplication.getDeviceUUID(), str, null);
    }

    public static String splicingFilePath(String str, String str2, String str3, String str4) {
        String str5;
        if (!TextUtils.isEmpty(str)) {
            if (Build.VERSION.SDK_INT >= 29 && !Environment.isExternalStorageLegacy()) {
                str5 = ROOT_PATH2;
            } else {
                str5 = ROOT_PATH;
            }
            if (str.contains(File.separator)) {
                for (String str6 : str.split(File.separator)) {
                    if (!TextUtils.isEmpty(str6)) {
                        str5 = str5 + File.separator + str6;
                        File file = new File(str5);
                        if (!file.exists() && file.mkdir()) {
                            Dbug.m18535w(TAG, "create root dir success! path : " + str5);
                        }
                    }
                }
            } else {
                str5 = str5 + File.separator + str;
                File file2 = new File(str5);
                if (!file2.exists() && file2.mkdir()) {
                    Dbug.m18535w(TAG, "create root dir success! path : " + str5);
                }
            }
            if (TextUtils.isEmpty(str2)) {
                return str5;
            }
            String str7 = str5 + File.separator + str2;
            File file3 = new File(str7);
            if (!file3.exists() && file3.mkdir()) {
                Dbug.m18535w(TAG, "create one dir success!");
            }
            if (TextUtils.isEmpty(str3)) {
                return str7;
            }
            String str8 = str7 + File.separator + str3;
            File file4 = new File(str8);
            if (!file4.exists() && file4.mkdir()) {
                Dbug.m18535w(TAG, "create two dir success!");
            }
            if (TextUtils.isEmpty(str4)) {
                return str8;
            }
            String str9 = str8 + File.separator + str4;
            File file5 = new File(str9);
            if (!file5.exists() && file5.mkdir()) {
                Dbug.m18535w(TAG, "create three sub dir success!");
            }
            return str9;
        }
        if (Build.VERSION.SDK_INT >= 29 && !Environment.isExternalStorageLegacy()) {
            return ROOT_PATH2;
        }
        return ROOT_PATH;
    }

    public static void deleteFile(File file) {
        if (file == null || !file.exists()) {
            return;
        }
        if (file.isFile()) {
            if (file.delete()) {
                System.out.printf("delete file success!", new Object[0]);
                return;
            }
            return;
        }
        if (file.isDirectory()) {
            File[] listFiles = file.listFiles();
            if (listFiles == null || listFiles.length == 0) {
                if (file.delete()) {
                    System.out.printf("delete empty file success!", new Object[0]);
                    return;
                }
                return;
            }
            for (File file2 : listFiles) {
                deleteFile(file2);
            }
            if (file.delete()) {
                System.out.printf("delete empty file success!", new Object[0]);
            }
        }
    }

    public static int judgeFileType(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        if (str.endsWith(".png") || str.endsWith(".PNG") || str.endsWith(".JPEG") || str.endsWith(".jpeg") || str.endsWith(".jpg") || str.endsWith(".JPG")) {
            return 1;
        }
        return (str.endsWith(".mov") || str.endsWith(".MOV") || str.endsWith(".mp4") || str.endsWith(".MP4") || str.endsWith(".avi") || str.endsWith(".AVI")) ? 2 : 0;
    }

    private static String[] sort(String[] strArr) {
        if (strArr == null || strArr.length == 0) {
            return strArr;
        }
        int length = strArr.length;
        double[] dArr = new double[length];
        for (int i2 = 0; i2 < length; i2++) {
            try {
                dArr[i2] = Double.valueOf(strArr[i2]).doubleValue();
            } catch (NumberFormatException e2) {
                e2.printStackTrace();
            }
        }
        return sort(dArr);
    }

    private static String[] sort(double[] dArr) {
        if (dArr == null || dArr.length == 0) {
            return null;
        }
        for (int i2 = 0; i2 < dArr.length; i2++) {
            int i3 = 0;
            while (i3 < (dArr.length - i2) - 1) {
                double d2 = dArr[i3];
                int i4 = i3 + 1;
                double d3 = dArr[i4];
                if (d2 < d3) {
                    dArr[i3] = d3;
                    dArr[i4] = d2;
                }
                i3 = i4;
            }
        }
        int length = dArr.length;
        String[] strArr = new String[length];
        for (int i5 = 0; i5 < length; i5++) {
            strArr[i5] = String.valueOf(dArr[i5]);
        }
        return strArr;
    }

    private static String[] parseDeviceVersionInfo(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.contains(C7198a.i.f17667d)) {
            str = str.replace(C7198a.i.f17667d, "");
        }
        if (str.contains(C7198a.i.f17669e)) {
            str = str.replace(C7198a.i.f17669e, "");
        }
        if (str.contains("\"")) {
            str = str.replace("\"", "");
        }
        return str.contains(",") ? str.split(",") : new String[]{str};
    }

    public static String getFromRaw(Context context, int i2) {
        if (context == null) {
            return "";
        }
        InputStream inputStream = null;
        try {
            try {
                inputStream = context.getResources().openRawResource(i2);
                byte[] bArr = new byte[inputStream.available()];
                inputStream.read(bArr);
                return new String(bArr, "GBK");
            } catch (Exception e2) {
                e2.printStackTrace();
                if (inputStream == null) {
                    return "";
                }
                try {
                    inputStream.close();
                    return "";
                } catch (IOException e3) {
                    e3.printStackTrace();
                    return "";
                }
            }
        } finally {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e4) {
                    e4.printStackTrace();
                }
            }
        }
    }

    public static List<FileInfo> getAllLocalFile(String str, String str2, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            File file = new File(str);
            if (file.exists() && file.isDirectory()) {
                for (File file2 : file.listFiles()) {
                    if (file2.isDirectory()) {
                        for (File file3 : file2.listFiles()) {
                            if (file3.getName().equals(str2)) {
                                arrayList.addAll(getLocalFileInfo(file3.getPath(), z));
                            }
                        }
                    } else {
                        FileInfo fileInfo = new FileInfo();
                        if (z) {
                            fileInfo.setFilename(getFileName(file2.getName()));
                            fileInfo.setDirectory(false);
                            fileInfo.setSize(file2.length());
                            fileInfo.setCreateDate(getFileCreateTime(file2.getName()));
                            fileInfo.setPath(file2.getAbsolutePath());
                            fileInfo.setFileType(IConstants.BROWSE_LOCAL_MODE);
                        } else {
                            String formatedDateTime = TimeFormater.getFormatedDateTime(TimeFormater.yyyyMMddHHmmss, file2.lastModified());
                            if (formatedDateTime == null) {
                                formatedDateTime = "2015-08-07 15:34:26";
                            }
                            fileInfo.setFilename(file2.getName());
                            fileInfo.setDirectory(file2.isDirectory());
                            fileInfo.setSize(file2.length());
                            fileInfo.setCreateDate(formatedDateTime);
                            fileInfo.setPath(file2.getAbsolutePath());
                            fileInfo.setFileType(IConstants.BROWSE_RECORD_MODE);
                        }
                        arrayList.add(fileInfo);
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        Collections.sort(arrayList, new Comparator<FileInfo>() { // from class: com.cooingdv.rcufo.utils.AppUtils.1
            @Override // java.util.Comparator
            public int compare(FileInfo fileInfo2, FileInfo fileInfo3) {
                return fileInfo3.getFilename().compareTo(fileInfo2.getFilename());
            }
        });
        return arrayList;
    }

    public static List<FileInfo> getLocalFileInfo(String str, boolean z) {
        File file;
        ArrayList arrayList = new ArrayList();
        if (str != null && !str.isEmpty()) {
            try {
                File file2 = new File(str);
                if (file2.exists() && file2.isDirectory()) {
                    File[] listFiles = file2.listFiles();
                    HashMap hashMap = new HashMap();
                    ArrayList arrayList2 = new ArrayList();
                    if (listFiles != null && listFiles.length > 0) {
                        for (File file3 : listFiles) {
                            if (file3.isFile()) {
                                if (z) {
                                    String name = file3.getName();
                                    if (!TextUtils.isEmpty(name)) {
                                        arrayList2.add(name);
                                        hashMap.put(name, file3);
                                    }
                                } else {
                                    String str2 = file3.lastModified() + "";
                                    arrayList2.add(str2);
                                    hashMap.put(str2, file3);
                                }
                            }
                        }
                        for (String str3 : descSort((String[]) arrayList2.toArray(new String[arrayList2.size()]))) {
                            if (!TextUtils.isEmpty(str3) && (file = (File) hashMap.get(str3)) != null) {
                                FileInfo fileInfo = new FileInfo();
                                if (z) {
                                    if (file.isFile() && str3.equals(file.getName())) {
                                        fileInfo.setFilename(getFileName(file.getName()));
                                        fileInfo.setDirectory(false);
                                        fileInfo.setSize(file.length());
                                        fileInfo.setCreateDate(getFileCreateTime(file.getName()));
                                        fileInfo.setPath(file.getAbsolutePath());
                                        fileInfo.setFileType(IConstants.BROWSE_LOCAL_MODE);
                                    }
                                } else if (file.isFile()) {
                                    if (str3.equals(file.lastModified() + "")) {
                                        String formatedDateTime = TimeFormater.getFormatedDateTime(TimeFormater.yyyyMMddHHmmss, file.lastModified());
                                        if (formatedDateTime == null) {
                                            formatedDateTime = "2015-08-07 15:34:26";
                                        }
                                        fileInfo.setFilename(file.getName());
                                        fileInfo.setDirectory(false);
                                        fileInfo.setSize(file.length());
                                        fileInfo.setCreateDate(formatedDateTime);
                                        fileInfo.setPath(file.getAbsolutePath());
                                        fileInfo.setFileType(IConstants.BROWSE_RECORD_MODE);
                                    }
                                }
                                arrayList.add(fileInfo);
                            }
                        }
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return arrayList;
    }

    private static String[] descSort(String[] strArr) {
        if (strArr != null && strArr.length != 0) {
            for (int i2 = 0; i2 < strArr.length; i2++) {
                int i3 = 0;
                while (i3 < (strArr.length - i2) - 1) {
                    int i4 = i3 + 1;
                    if (strArr[i3].compareTo(strArr[i4]) < 0) {
                        String str = strArr[i3];
                        strArr[i3] = strArr[i4];
                        strArr[i4] = str;
                    }
                    i3 = i4;
                }
            }
        }
        return strArr;
    }

    public static void descSort(List<String> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        Collections.sort(list, new Comparator<String>() { // from class: com.cooingdv.rcufo.utils.AppUtils.2
            @Override // java.util.Comparator
            public int compare(String str, String str2) {
                if (str.compareTo(str2) > 0) {
                    return -1;
                }
                return str.compareTo(str2) < 0 ? 1 : 0;
            }
        });
    }

    private static String getFileName(String str) {
        if (!TextUtils.isEmpty(str)) {
            String substring = str.contains(".") ? str.substring(str.indexOf(".")) : "";
            String str2 = str.contains("_") ? str.split("_")[0] : null;
            if (!TextUtils.isEmpty(str2)) {
                return str2 + substring;
            }
        }
        return null;
    }

    private static String getFileCreateTime(String str) {
        if (TextUtils.isEmpty(str) || !str.contains("_")) {
            return null;
        }
        String[] split = str.split("_");
        if (split[1].length() < 14) {
            return null;
        }
        String str2 = split[1];
        return str2.substring(0, 4) + "-" + str2.substring(4, 6) + "-" + str2.substring(6, 8) + " " + str2.substring(8, 10) + ":" + str2.substring(10, 12) + ":" + str2.substring(12, 14);
    }

    /* JADX WARN: Code restructure failed: missing block: B:162:0x0436, code lost:
    
        r6 = r25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x024b, code lost:
    
        r3 = (int) r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x024c, code lost:
    
        r2 = new byte[r3];
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x0257, code lost:
    
        if ((r8 + 4) > 307200) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x0259, code lost:
    
        java.lang.System.arraycopy(r10, r1 + 4, r2, 0, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x025f, code lost:
    
        r1 = r39.getFilename();
     */
    /* JADX WARN: Code restructure failed: missing block: B:215:0x0267, code lost:
    
        if (android.text.TextUtils.isEmpty(r1) != false) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x026d, code lost:
    
        if (r1.contains(".") == false) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x026f, code lost:
    
        r1 = r1.substring(0, r1.lastIndexOf("."));
     */
    /* JADX WARN: Code restructure failed: missing block: B:219:0x027b, code lost:
    
        r1 = r1 + "_" + r6 + ".jpg";
     */
    /* JADX WARN: Code restructure failed: missing block: B:220:0x0290, code lost:
    
        r9 = r40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:222:0x0296, code lost:
    
        if (r9.contains("/") == false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x0298, code lost:
    
        r14 = r9.substring(0, r9.lastIndexOf("/"));
     */
    /* JADX WARN: Code restructure failed: missing block: B:224:0x02a4, code lost:
    
        r2 = com.cooingdv.rcufo.tools.BufChangeHex.byte2File(r2, r14, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x02a8, code lost:
    
        if (r2 != false) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x02ac, code lost:
    
        com.cooingdv.rcufo.utils.Dbug.m18531d(com.cooingdv.rcufo.utils.AppUtils.TAG, "save image failed!");
        r3 = new java.io.File(r14 + "/" + r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:229:0x02ca, code lost:
    
        if (r3.exists() == false) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:231:0x02d0, code lost:
    
        if (r3.isFile() == false) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x02d6, code lost:
    
        if (r3.delete() == false) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:234:0x02d8, code lost:
    
        com.cooingdv.rcufo.utils.Dbug.m18535w(com.cooingdv.rcufo.utils.AppUtils.TAG, "delete file ok");
     */
    /* JADX WARN: Code restructure failed: missing block: B:236:0x02dc, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:237:0x02dd, code lost:
    
        r6 = r2;
        r1 = "delete local file!";
     */
    /* JADX WARN: Code restructure failed: missing block: B:238:0x02e2, code lost:
    
        r6 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:239:0x02a2, code lost:
    
        r14 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:241:0x0279, code lost:
    
        r1 = r17;
     */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0500: RETURN (r6 I:boolean) A[SYNTHETIC], block:B:288:? */
    /* JADX WARN: Removed duplicated region for block: B:33:0x04ae A[Catch: IOException -> 0x045c, TRY_ENTER, TryCatch #26 {IOException -> 0x045c, blocks: (B:33:0x04ae, B:35:0x04b3, B:36:0x04b6, B:38:0x04c1, B:40:0x04c7, B:42:0x04cd, B:163:0x0438, B:165:0x0449, B:167:0x044f, B:169:0x0455), top: B:8:0x0039 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x04b3 A[Catch: IOException -> 0x045c, TryCatch #26 {IOException -> 0x045c, blocks: (B:33:0x04ae, B:35:0x04b3, B:36:0x04b6, B:38:0x04c1, B:40:0x04c7, B:42:0x04cd, B:163:0x0438, B:165:0x0449, B:167:0x044f, B:169:0x0455), top: B:8:0x0039 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x04c1 A[Catch: IOException -> 0x045c, TryCatch #26 {IOException -> 0x045c, blocks: (B:33:0x04ae, B:35:0x04b3, B:36:0x04b6, B:38:0x04c1, B:40:0x04c7, B:42:0x04cd, B:163:0x0438, B:165:0x0449, B:167:0x044f, B:169:0x0455), top: B:8:0x0039 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x04dd A[Catch: IOException -> 0x04d9, TryCatch #15 {IOException -> 0x04d9, blocks: (B:71:0x04d5, B:53:0x04dd, B:54:0x04e0, B:56:0x04eb, B:58:0x04f1, B:60:0x04f7), top: B:70:0x04d5 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x04eb A[Catch: IOException -> 0x04d9, TryCatch #15 {IOException -> 0x04d9, blocks: (B:71:0x04d5, B:53:0x04dd, B:54:0x04e0, B:56:0x04eb, B:58:0x04f1, B:60:0x04f7), top: B:70:0x04d5 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x04d5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean getRecordVideoThumb(com.cooingdv.rcufo.beans.FileInfo r39, java.lang.String r40) {
        /*
            Method dump skipped, instructions count: 1288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cooingdv.rcufo.utils.AppUtils.getRecordVideoThumb(com.cooingdv.rcufo.beans.FileInfo, java.lang.String):boolean");
    }

    public static Locale getLanguage(int i2) {
        switch (i2) {
            case 0:
                return Locale.SIMPLIFIED_CHINESE;
            case 1:
                return Locale.US;
            case 2:
                return Locale.FRENCH;
            case 3:
                return Locale.GERMAN;
            case 4:
                return Locale.JAPAN;
            case 5:
                return new Locale("es", "");
            case 6:
                return new Locale("pt", "");
            case 7:
                return Locale.ITALIAN;
            default:
                Dbug.m18532e(TAG, "Unknown language flag" + i2);
                return null;
        }
    }

    public static void setLanguage(Context context, Locale locale) {
        Resources resources = context.getApplicationContext().getResources();
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        Configuration configuration = resources.getConfiguration();
        if (locale != null) {
            configuration.setLocale(locale);
            if (Build.VERSION.SDK_INT >= 24) {
                configuration.setLocales(new LocaleList(locale));
                context.createConfigurationContext(configuration);
            } else {
                Locale.setDefault(locale);
                resources.updateConfiguration(configuration, displayMetrics);
            }
        }
    }

    public static Context attachBaseContext(Context context) {
        return Build.VERSION.SDK_INT >= 24 ? updateResources(context) : context;
    }

    private static Context updateResources(Context context) {
        Resources resources = context.getResources();
        Locale language = getLanguage(PreferencesHelper.getSharedPreferences(context.getApplicationContext()).getInt(IConstants.KEY_LANGUAGE_FLAG, LocalUtil.getLocaleLanguage(context)));
        Configuration configuration = resources.getConfiguration();
        configuration.setLocale(language);
        configuration.setLocales(new LocaleList(language));
        return context.createConfigurationContext(configuration);
    }

    public static Bitmap reverseBitmap(Bitmap bitmap, int i2) {
        Matrix matrix;
        if (bitmap == null) {
            return null;
        }
        Canvas canvas = new Canvas();
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        canvas.setBitmap(createBitmap);
        if (i2 == 0) {
            matrix = new Matrix();
            matrix.postScale(1.0f, -1.0f);
            matrix.postTranslate(0.0f, bitmap.getHeight());
        } else if (i2 != 1) {
            matrix = null;
        } else {
            matrix = new Matrix();
            matrix.postScale(-1.0f, 1.0f);
            matrix.postTranslate(bitmap.getWidth(), 0.0f);
        }
        if (matrix == null) {
            return bitmap;
        }
        canvas.drawBitmap(bitmap, matrix, null);
        return createBitmap;
    }

    public static Bitmap rotateBitmap(int i2, Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        Matrix matrix = new Matrix();
        matrix.postRotate(i2);
        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        if (createBitmap != bitmap && !bitmap.isRecycled()) {
            bitmap.recycle();
        }
        return createBitmap;
    }

    public static int getScreenBrightness(Activity activity) {
        if (activity != null) {
            return Settings.System.getInt(activity.getContentResolver(), "screen_brightness", 125);
        }
        return 125;
    }

    public static void setBrightness(Activity activity, int i2) {
        Window window;
        WindowManager.LayoutParams attributes;
        if (activity == null || (window = activity.getWindow()) == null || (attributes = window.getAttributes()) == null) {
            return;
        }
        attributes.screenBrightness = i2 / 255.0f;
        window.setAttributes(attributes);
        Settings.System.putInt(activity.getContentResolver(), "screen_brightness", i2);
    }

    public static int getScreenHeight(Context context) {
        return ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getHeight();
    }

    public static String getSDTotalSize(Context context) {
        StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
        return Formatter.formatFileSize(context, statFs.getBlockSize() * statFs.getBlockCount());
    }

    public static String getSDAvailableSize(Context context) {
        StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
        return Formatter.formatFileSize(context, statFs.getBlockSize() * statFs.getAvailableBlocks());
    }

    public static List<String> getClassName(String str, Context context) {
        ArrayList arrayList = new ArrayList();
        try {
            Enumeration<String> entries = new DexFile(context.getPackageCodePath()).entries();
            while (entries.hasMoreElements()) {
                String nextElement = entries.nextElement();
                if (nextElement.contains(str)) {
                    arrayList.add(nextElement);
                }
            }
        } catch (IOException e2) {
            e2.printStackTrace();
        }
        return arrayList;
    }

    public static boolean isNumeric(String str) {
        return Pattern.compile("[0-9]*").matcher(str).matches();
    }

    public static boolean isNotSupport4K() {
        String str = Build.MODEL;
        if (str == null || str.length() <= 0) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        Dbug.m18533i("MODEL", "phone_type: " + lowerCase);
        return lowerCase.contains("vivo") && lowerCase.contains("y75");
    }

    public static void mediaScanImage(Context context, File file) {
        try {
            Log.v("mediaScanImage", "file was scanned successfully: " + saveBitmap(context, BitmapFactory.decodeFile(file.getAbsolutePath()), Bitmap.CompressFormat.JPEG, "image/jpeg", file.getName()));
        } catch (Exception e2) {
            e2.printStackTrace();
            Log.w("mediaScanImage", "file was scanned failed");
        }
    }

    public static void mediaScanVideo(Context context, File file) {
        try {
            Log.v("mediaScanVideo", "file was scanned successfully: " + saveVideo(context, file.getAbsolutePath(), MimeTypes.VIDEO_MP4, file.getName()));
        } catch (Exception e2) {
            e2.printStackTrace();
            Log.w("mediaScanVideo", "file was scanned failed");
        }
    }

    public static Uri saveBitmap(Context context, Bitmap bitmap, Bitmap.CompressFormat compressFormat, String str, String str2) throws IOException {
        Uri uri;
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", str2);
        contentValues.put("mime_type", str);
        if (Build.VERSION.SDK_INT >= 29) {
            contentValues.put("relative_path", Environment.DIRECTORY_PICTURES);
        } else {
            contentValues.put("_data", Environment.getExternalStorageDirectory().getPath() + File.separator + Environment.DIRECTORY_PICTURES + File.separator + str2);
        }
        ContentResolver contentResolver = context.getContentResolver();
        try {
            uri = contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
            try {
                if (uri == null) {
                    throw new IOException("Failed to create new MediaStore record.");
                }
                OutputStream openOutputStream = contentResolver.openOutputStream(uri);
                try {
                    if (openOutputStream == null) {
                        throw new IOException("Failed to open output stream.");
                    }
                    if (!bitmap.compress(compressFormat, 100, openOutputStream)) {
                        throw new IOException("Failed to save bitmap.");
                    }
                    if (openOutputStream != null) {
                        openOutputStream.close();
                    }
                    return uri;
                } finally {
                }
            } catch (IOException e2) {
                e = e2;
                if (uri != null) {
                    contentResolver.delete(uri, null, null);
                }
                throw e;
            }
        } catch (IOException e3) {
            e = e3;
            uri = null;
        }
    }

    public static Uri saveVideo(Context context, String str, String str2, String str3) throws IOException {
        Uri insert;
        ContentResolver contentResolver = context.getContentResolver();
        ContentValues contentValues = new ContentValues();
        contentValues.put("title", str3);
        contentValues.put("_display_name", str3);
        contentValues.put("mime_type", str2);
        contentValues.put("date_added", Long.valueOf(System.currentTimeMillis() / 1000));
        if (Build.VERSION.SDK_INT >= 29) {
            contentValues.put("relative_path", Environment.DIRECTORY_MOVIES);
            insert = contentResolver.insert(MediaStore.Video.Media.getContentUri("external_primary"), contentValues);
        } else {
            contentValues.put("_data", context.getExternalMediaDirs()[0] + File.separator + str3);
            insert = contentResolver.insert(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, contentValues);
        }
        if (Build.VERSION.SDK_INT >= 29) {
            contentValues.put("datetaken", Long.valueOf(System.currentTimeMillis()));
            contentValues.put("is_pending", (Integer) 1);
        }
        try {
            ParcelFileDescriptor openFileDescriptor = contentResolver.openFileDescriptor(insert, "w");
            FileOutputStream fileOutputStream = new FileOutputStream(openFileDescriptor.getFileDescriptor());
            FileInputStream fileInputStream = new FileInputStream(new File(str));
            byte[] bArr = new byte[8192];
            while (true) {
                int read = fileInputStream.read(bArr);
                if (read <= 0) {
                    break;
                }
                fileOutputStream.write(bArr, 0, read);
            }
            fileOutputStream.close();
            fileInputStream.close();
            openFileDescriptor.close();
            if (Build.VERSION.SDK_INT >= 29) {
                contentValues.clear();
                contentValues.put("is_pending", (Integer) 0);
                contentResolver.update(insert, contentValues, null, null);
            }
            return insert;
        } catch (IOException e2) {
            if (insert != null) {
                contentResolver.delete(insert, null, null);
            }
            throw e2;
        }
    }

    public static String getVideoDirPath(Context context) {
        String videoPath = getVideoPath(context);
        if (videoPath == null) {
            return null;
        }
        File file = new File(videoPath);
        if (file.exists() || file.mkdirs()) {
            return file.getAbsolutePath();
        }
        return null;
    }

    public static String getPhotoDirPath(Context context) {
        String photoPath = getPhotoPath(context);
        if (photoPath == null) {
            return null;
        }
        File file = new File(photoPath);
        if (file.exists() || file.mkdirs()) {
            return file.getAbsolutePath();
        }
        return null;
    }

    public static String getPhotoPath(Context context) {
        return context.getExternalFilesDir(Environment.DIRECTORY_PICTURES).getAbsolutePath();
    }

    public static String getVideoPath(Context context) {
        return context.getExternalFilesDir(Environment.DIRECTORY_MOVIES).getAbsolutePath();
    }

    public static String getDocumentsPath(Context context) {
        return context.getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS).getAbsolutePath();
    }

    public static String getThumbPath(Context context) {
        return context.getExternalFilesDir(IConstants.THUMB).getAbsolutePath();
    }

    public static String getPhotoFileName() {
        return "JPG_" + TimeFormater.formatYMD_HMS(System.currentTimeMillis()) + ".jpg";
    }

    public static String getVideoFileName() {
        return "/REC_" + (System.currentTimeMillis() / 1000) + "_0";
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0085 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean isSoftEncode(int r5) {
        /*
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 27
            r2 = 0
            if (r0 >= r1) goto L8
            return r2
        L8:
            java.lang.String r0 = android.os.Build.MANUFACTURER
            if (r0 == 0) goto L96
            int r1 = r0.length()
            if (r1 <= 0) goto L96
            java.lang.String r0 = r0.toLowerCase()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "phone_type: "
            r1.<init>(r3)
            r1.append(r0)
            java.lang.String r1 = r1.toString()
            java.lang.String r3 = "manufacturer"
            com.cooingdv.rcufo.utils.Dbug.m18533i(r3, r1)
            r0.hashCode()
            int r1 = r0.hashCode()
            r3 = 1
            r4 = -1
            switch(r1) {
                case -1206476313: goto L6d;
                case 3418016: goto L62;
                case 3620012: goto L57;
                case 99462250: goto L4c;
                case 850103275: goto L41;
                case 1864941562: goto L36;
                default: goto L35;
            }
        L35:
            goto L77
        L36:
            java.lang.String r1 = "samsung"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L3f
            goto L77
        L3f:
            r4 = 5
            goto L77
        L41:
            java.lang.String r1 = "hi nova"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L4a
            goto L77
        L4a:
            r4 = 4
            goto L77
        L4c:
            java.lang.String r1 = "honor"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L55
            goto L77
        L55:
            r4 = 3
            goto L77
        L57:
            java.lang.String r1 = "vivo"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L60
            goto L77
        L60:
            r4 = 2
            goto L77
        L62:
            java.lang.String r1 = "oppo"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L6b
            goto L77
        L6b:
            r4 = 1
            goto L77
        L6d:
            java.lang.String r1 = "huawei"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L76
            goto L77
        L76:
            r4 = 0
        L77:
            switch(r4) {
                case 0: goto L91;
                case 1: goto L86;
                case 2: goto L85;
                case 3: goto L91;
                case 4: goto L7b;
                case 5: goto L91;
                default: goto L7a;
            }
        L7a:
            goto L96
        L7b:
            java.lang.String r5 = android.os.Build.MODEL
            java.lang.String r0 = "FIO-BD00"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L96
        L85:
            return r3
        L86:
            java.lang.String r5 = android.os.Build.MODEL
            java.lang.String r0 = "PFUM10"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L96
            return r3
        L91:
            r0 = 2048(0x800, float:2.87E-42)
            if (r5 != r0) goto L96
            return r3
        L96:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cooingdv.rcufo.utils.AppUtils.isSoftEncode(int):boolean");
    }
}
