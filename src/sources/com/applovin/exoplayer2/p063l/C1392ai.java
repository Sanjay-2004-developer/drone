package com.applovin.exoplayer2.p063l;

import android.app.UiModeManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.Display;
import android.view.WindowManager;
import com.applovin.exoplayer2.C1468v;
import com.applovin.exoplayer2.common.base.Ascii;
import com.applovin.exoplayer2.common.base.Charsets;
import com.applovin.exoplayer2.p062k.InterfaceC1364i;
import com.facebook.ads.AdError;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p382ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Collections;
import java.util.Formatter;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.regex.Pattern;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.signature.SignatureVisitor;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.applovin.exoplayer2.l.ai */
/* loaded from: classes.dex */
public final class C1392ai {
    public static final int acV;
    public static final String acW;
    public static final String acX;
    public static final String acY;
    public static final String acZ;
    public static final byte[] ada;
    private static final Pattern adb;
    private static final Pattern adc;
    private static final Pattern ade;
    private static final Pattern adf;
    private static HashMap<String, String> adg;
    private static final String[] adh;
    private static final String[] adi;
    private static final int[] adj;
    private static final int[] adk;

    /* renamed from: B */
    public static int m5842B(long j2, long j3) {
        if (j2 < j3) {
            return -1;
        }
        return j2 == j3 ? 0 : 1;
    }

    /* renamed from: R */
    public static <T> T m5848R(T t) {
        return t;
    }

    /* renamed from: c */
    public static long m5895c(long j2, long j3, long j4) {
        long j5 = j2 + j3;
        return ((j2 ^ j5) & (j3 ^ j5)) < 0 ? j4 : j5;
    }

    /* renamed from: d */
    public static long m5897d(long j2, long j3, long j4) {
        long j5 = j2 - j3;
        return ((j2 ^ j5) & (j3 ^ j2)) < 0 ? j4 : j5;
    }

    /* renamed from: fG */
    public static boolean m5901fG(int i2) {
        return i2 == 10 || i2 == 13;
    }

    /* renamed from: fH */
    public static long m5902fH(int i2) {
        return i2 & 4294967295L;
    }

    /* renamed from: fI */
    public static int m5903fI(int i2) {
        if (i2 == 8) {
            return 3;
        }
        if (i2 == 16) {
            return 2;
        }
        if (i2 != 24) {
            return i2 != 32 ? 0 : 805306368;
        }
        return 536870912;
    }

    /* renamed from: fJ */
    public static boolean m5904fJ(int i2) {
        return i2 == 3 || i2 == 2 || i2 == 268435456 || i2 == 536870912 || i2 == 805306368 || i2 == 4;
    }

    /* renamed from: fK */
    public static boolean m5905fK(int i2) {
        return i2 == 536870912 || i2 == 805306368 || i2 == 4;
    }

    /* renamed from: fM */
    public static int m5907fM(int i2) {
        if (i2 == 13) {
            return 1;
        }
        switch (i2) {
            case 2:
                return 0;
            case 3:
                return 8;
            case 4:
                return 4;
            case 5:
            case 7:
            case 8:
            case 9:
            case 10:
                return 5;
            case 6:
                return 2;
            default:
                return 3;
        }
    }

    /* renamed from: g */
    public static long m5908g(long j2) {
        return (j2 == C7963C.TIME_UNSET || j2 == Long.MIN_VALUE) ? j2 : j2 * 1000;
    }

    /* renamed from: g */
    public static <T> T[] m5909g(T[] tArr) {
        return tArr;
    }

    /* renamed from: r */
    public static int m5925r(int i2) {
        if (i2 == 2 || i2 == 4) {
            return 6005;
        }
        if (i2 == 10) {
            return 6004;
        }
        if (i2 == 7) {
            return 6005;
        }
        if (i2 == 8) {
            return AdError.AD_ASSETS_UNSUPPORTED_TYPE_ERROR_CODE;
        }
        switch (i2) {
            case 15:
                return AdError.AD_ASSETS_UNSUPPORTED_TYPE_ERROR_CODE;
            case 16:
            case 18:
                return 6005;
            case 17:
            case 19:
            case 20:
            case 21:
            case 22:
                return 6004;
            default:
                switch (i2) {
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                        return AdError.ICONVIEW_MISSING_ERROR_CODE;
                    default:
                        return 6006;
                }
        }
    }

    static {
        int i2 = Build.VERSION.SDK_INT;
        acV = i2;
        String str = Build.DEVICE;
        acW = str;
        String str2 = Build.MANUFACTURER;
        acX = str2;
        String str3 = Build.MODEL;
        acY = str3;
        acZ = str + ", " + str3 + ", " + str2 + ", " + i2;
        ada = new byte[0];
        adb = Pattern.compile("(\\d\\d\\d\\d)\\-(\\d\\d)\\-(\\d\\d)[Tt](\\d\\d):(\\d\\d):(\\d\\d)([\\.,](\\d+))?([Zz]|((\\+|\\-)(\\d?\\d):?(\\d\\d)))?");
        adc = Pattern.compile("^(-)?P(([0-9]*)Y)?(([0-9]*)M)?(([0-9]*)D)?(T(([0-9]*)H)?(([0-9]*)M)?(([0-9.]*)S)?)?$");
        ade = Pattern.compile("%([A-Fa-f0-9]{2})");
        adf = Pattern.compile(".*\\.isml?(?:/(manifest(.*))?)?");
        adh = new String[]{"alb", "sq", "arm", "hy", "baq", "eu", "bur", "my", "tib", "bo", "chi", "zh", "cze", "cs", "dut", "nl", "ger", DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR, "gre", "el", "fre", "fr", "geo", "ka", "ice", "is", "mac", "mk", "mao", "mi", "may", "ms", "per", "fa", "rum", "ro", "scc", "hbs-srp", "slo", "sk", "wel", "cy", "id", "ms-ind", "iw", "he", "heb", "he", "ji", "yi", "in", "ms-ind", "ind", "ms-ind", "nb", "no-nob", "nob", "no-nob", "nn", "no-nno", "nno", "no-nno", "tw", "ak-twi", "twi", "ak-twi", "bs", "hbs-bos", "bos", "hbs-bos", "hr", "hbs-hrv", "hrv", "hbs-hrv", "sr", "hbs-srp", "srp", "hbs-srp", "cmn", "zh-cmn", "hak", "zh-hak", "nan", "zh-nan", "hsn", "zh-hsn"};
        adi = new String[]{"i-lux", "lb", "i-hak", "zh-hak", "i-navajo", "nv", "no-bok", "no-nob", "no-nyn", "no-nno", "zh-guoyu", "zh-cmn", "zh-hakka", "zh-hak", "zh-min-nan", "zh-nan", "zh-xiang", "zh-hsn"};
        adj = new int[]{0, 79764919, 159529838, 222504665, 319059676, 398814059, 445009330, 507990021, 638119352, 583659535, 797628118, 726387553, 890018660, 835552979, 1015980042, 944750013, 1276238704, 1221641927, 1167319070, 1095957929, 1595256236, 1540665371, 1452775106, 1381403509, 1780037320, 1859660671, 1671105958, 1733955601, 2031960084, 2111593891, 1889500026, 1952343757, -1742489888, -1662866601, -1851683442, -1788833735, -1960329156, -1880695413, -2103051438, -2040207643, -1104454824, -1159051537, -1213636554, -1284997759, -1389417084, -1444007885, -1532160278, -1603531939, -734892656, -789352409, -575645954, -646886583, -952755380, -1007220997, -827056094, -898286187, -231047128, -151282273, -71779514, -8804623, -515967244, -436212925, -390279782, -327299027, 881225847, 809987520, 1023691545, 969234094, 662832811, 591600412, 771767749, 717299826, 311336399, 374308984, 453813921, 533576470, 25881363, 88864420, 134795389, 214552010, 2023205639, 2086057648, 1897238633, 1976864222, 1804852699, 1867694188, 1645340341, 1724971778, 1587496639, 1516133128, 1461550545, 1406951526, 1302016099, 1230646740, 1142491917, 1087903418, -1398421865, -1469785312, -1524105735, -1578704818, -1079922613, -1151291908, -1239184603, -1293773166, -1968362705, -1905510760, -2094067647, -2014441994, -1716953613, -1654112188, -1876203875, -1796572374, -525066777, -462094256, -382327159, -302564546, -206542021, -143559028, -97365931, -17609246, -960696225, -1031934488, -817968335, -872425850, -709327229, -780559564, -600130067, -654598054, 1762451694, 1842216281, 1619975040, 1682949687, 2047383090, 2127137669, 1938468188, 2001449195, 1325665622, 1271206113, 1183200824, 1111960463, 1543535498, 1489069629, 1434599652, 1363369299, 622672798, 568075817, 748617968, 677256519, 907627842, 853037301, 1067152940, 995781531, 51762726, 131386257, 177728840, 240578815, 269590778, 349224269, 429104020, 491947555, -248556018, -168932423, -122852000, -60002089, -500490030, -420856475, -341238852, -278395381, -685261898, -739858943, -559578920, -630940305, -1004286614, -1058877219, -845023740, -916395085, -1119974018, -1174433591, -1262701040, -1333941337, -1371866206, -1426332139, -1481064244, -1552294533, -1690935098, -1611170447, -1833673816, -1770699233, -2009983462, -1930228819, -2119160460, -2056179517, 1569362073, 1498123566, 1409854455, 1355396672, 1317987909, 1246755826, 1192025387, 1137557660, 2072149281, 2135122070, 1912620623, 1992383480, 1753615357, 1816598090, 1627664531, 1707420964, 295390185, 358241886, 404320391, 483945776, 43990325, 106832002, 186451547, 266083308, 932423249, 861060070, 1041341759, 986742920, 613929101, 542559546, 756411363, 701822548, -978770311, -1050133554, -869589737, -924188512, -693284699, -764654318, -550540341, -605129092, -475935807, -413084042, -366743377, -287118056, -257573603, -194731862, -114850189, -35218492, -1984365303, -1921392450, -2143631769, -2063868976, -1698919467, -1635936670, -1824608069, -1744851700, -1347415887, -1418654458, -1506661409, -1561119128, -1129027987, -1200260134, -1254728445, -1309196108};
        adk = new int[]{0, 7, 14, 9, 28, 27, 18, 21, 56, 63, 54, 49, 36, 35, 42, 45, 112, 119, 126, 121, 108, 107, 98, 101, 72, 79, 70, 65, 84, 83, 90, 93, 224, 231, 238, 233, 252, 251, 242, 245, 216, 223, 214, 209, 196, Opcodes.MONITOREXIT, 202, 205, 144, Opcodes.DCMPL, 158, 153, 140, Opcodes.F2I, 130, 133, Opcodes.JSR, Opcodes.DRETURN, Opcodes.IF_ACMPNE, Opcodes.IF_ICMPLT, Opcodes.GETFIELD, Opcodes.PUTSTATIC, Opcodes.INVOKEDYNAMIC, 189, Opcodes.IFNONNULL, 192, 201, 206, 219, 220, 213, 210, 255, 248, 241, 246, 227, 228, 237, 234, Opcodes.INVOKESPECIAL, Opcodes.ARETURN, Opcodes.INVOKEINTERFACE, Opcodes.ARRAYLENGTH, Opcodes.LOOKUPSWITCH, Opcodes.IRETURN, Opcodes.IF_ACMPEQ, Opcodes.IF_ICMPGE, Opcodes.D2L, 136, 129, 134, Opcodes.I2S, Opcodes.LCMP, 157, 154, 39, 32, 41, 46, 59, 60, 53, 50, 31, 24, 17, 22, 3, 4, 13, 10, 87, 80, 89, 94, 75, 76, 69, 66, 111, 104, 97, 102, 115, 116, 125, 122, 137, Opcodes.D2I, 135, 128, Opcodes.FCMPL, Opcodes.I2C, 155, 156, Opcodes.RETURN, Opcodes.INVOKEVIRTUAL, Opcodes.ATHROW, Opcodes.INVOKESTATIC, Opcodes.LRETURN, Opcodes.TABLESWITCH, Opcodes.IF_ICMPGT, Opcodes.IF_ICMPLE, 249, 254, 247, PsExtractor.VIDEO_STREAM_MASK, 229, 226, 235, 236, Opcodes.INSTANCEOF, Opcodes.IFNULL, 207, 200, 221, 218, 211, 212, 105, 110, 103, 96, 117, 114, 123, 124, 81, 86, 95, 88, 77, 74, 67, 68, 25, 30, 23, 16, 5, 2, 11, 12, 33, 38, 47, 40, 61, 58, 51, 52, 78, 73, 64, 71, 82, 85, 92, 91, 118, 113, 120, 127, 106, 109, 100, 99, 62, 57, 48, 55, 34, 37, 44, 43, 6, 1, 8, 15, 26, 29, 20, 19, Opcodes.FRETURN, Opcodes.RET, Opcodes.IF_ICMPNE, Opcodes.GOTO, Opcodes.GETSTATIC, Opcodes.PUTFIELD, Opcodes.NEWARRAY, Opcodes.NEW, 150, Opcodes.I2B, Opcodes.DCMPG, Opcodes.IF_ICMPEQ, 138, Opcodes.F2D, 132, 131, 222, 217, 208, 215, Opcodes.MONITORENTER, Opcodes.MULTIANEWARRAY, 204, 203, 230, 225, 232, 239, 250, 253, IjkMediaMeta.FF_PROFILE_H264_HIGH_444_PREDICTIVE, 243};
    }

    /* renamed from: a */
    public static byte[] m5870a(InputStream inputStream) throws IOException {
        byte[] bArr = new byte[4096];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            int read = inputStream.read(bArr);
            if (read != -1) {
                byteArrayOutputStream.write(bArr, 0, read);
            } else {
                return byteArrayOutputStream.toByteArray();
            }
        }
    }

    /* renamed from: h */
    public static boolean m5911h(Uri uri) {
        String scheme = uri.getScheme();
        return TextUtils.isEmpty(scheme) || C7198a.h.f17585b.equals(scheme);
    }

    /* renamed from: r */
    public static boolean m5926r(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    /* renamed from: e */
    public static <T> T[] m5899e(T[] tArr, int i2) {
        C1383a.checkArgument(i2 <= tArr.length);
        return (T[]) Arrays.copyOf(tArr, i2);
    }

    /* renamed from: a */
    public static <T> T[] m5871a(T[] tArr, int i2, int i3) {
        C1383a.checkArgument(i2 >= 0);
        C1383a.checkArgument(i3 <= tArr.length);
        return (T[]) Arrays.copyOfRange(tArr, i2, i3);
    }

    /* renamed from: a */
    public static <T> T[] m5872a(T[] tArr, T[] tArr2) {
        T[] tArr3 = (T[]) Arrays.copyOf(tArr, tArr.length + tArr2.length);
        System.arraycopy(tArr2, 0, tArr3, tArr.length, tArr2.length);
        return tArr3;
    }

    /* renamed from: pX */
    public static Handler m5918pX() {
        return m5856a((Handler.Callback) null);
    }

    /* renamed from: a */
    public static Handler m5856a(Handler.Callback callback) {
        return m5881b((Looper) C1383a.m5792N(Looper.myLooper()), callback);
    }

    /* renamed from: pY */
    public static Handler m5919pY() {
        return m5880b((Handler.Callback) null);
    }

    /* renamed from: b */
    public static Handler m5880b(Handler.Callback callback) {
        return m5881b(m5920pZ(), callback);
    }

    /* renamed from: b */
    public static Handler m5881b(Looper looper, Handler.Callback callback) {
        return new Handler(looper, callback);
    }

    /* renamed from: a */
    public static boolean m5868a(Handler handler, Runnable runnable) {
        if (!handler.getLooper().getThread().isAlive()) {
            return false;
        }
        if (handler.getLooper() == Looper.myLooper()) {
            runnable.run();
            return true;
        }
        return handler.post(runnable);
    }

    /* renamed from: pZ */
    public static Looper m5920pZ() {
        Looper myLooper = Looper.myLooper();
        return myLooper != null ? myLooper : Looper.getMainLooper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ Thread m5862a(String str, Runnable runnable) {
        return new Thread(runnable, str);
    }

    /* renamed from: bi */
    public static ExecutorService m5885bi(final String str) {
        return Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.applovin.exoplayer2.l.ai$$ExternalSyntheticLambda0
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                Thread m5862a;
                m5862a = C1392ai.m5862a(str, runnable);
                return m5862a;
            }
        });
    }

    /* renamed from: b */
    public static void m5884b(InterfaceC1364i interfaceC1364i) {
        if (interfaceC1364i != null) {
            try {
                interfaceC1364i.close();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: a */
    public static void m5865a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: K */
    public static boolean m5844K(Parcel parcel) {
        return parcel.readInt() != 0;
    }

    /* renamed from: a */
    public static void m5863a(Parcel parcel, boolean z) {
        parcel.writeInt(z ? 1 : 0);
    }

    /* renamed from: a */
    public static String m5861a(Locale locale) {
        return acV >= 21 ? m5882b(locale) : locale.toString();
    }

    /* renamed from: bj */
    public static String m5886bj(String str) {
        if (str == null) {
            return null;
        }
        String replace = str.replace('_', SignatureVisitor.SUPER);
        if (!replace.isEmpty() && !replace.equals(C7963C.LANGUAGE_UNDETERMINED)) {
            str = replace;
        }
        String lowerCase = Ascii.toLowerCase(str);
        String str2 = m5915m(lowerCase, "-")[0];
        if (adg == null) {
            adg = m5924qc();
        }
        String str3 = adg.get(str2);
        if (str3 != null) {
            lowerCase = str3 + lowerCase.substring(str2.length());
            str2 = str3;
        }
        return ("no".equals(str2) || "i".equals(str2) || "zh".equals(str2)) ? m5890bn(lowerCase) : lowerCase;
    }

    /* renamed from: J */
    public static String m5843J(byte[] bArr) {
        return new String(bArr, Charsets.UTF_8);
    }

    /* renamed from: t */
    public static String m5927t(byte[] bArr, int i2, int i3) {
        return new String(bArr, i2, i3, Charsets.UTF_8);
    }

    /* renamed from: bk */
    public static byte[] m5887bk(String str) {
        return str.getBytes(Charsets.UTF_8);
    }

    /* renamed from: l */
    public static String[] m5914l(String str, String str2) {
        return str.split(str2, -1);
    }

    /* renamed from: m */
    public static String[] m5915m(String str, String str2) {
        return str.split(str2, 2);
    }

    /* renamed from: a */
    public static String m5859a(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    /* renamed from: N */
    public static int m5845N(int i2, int i3) {
        return ((i2 + i3) - 1) / i3;
    }

    /* renamed from: k */
    public static int m5912k(int i2, int i3, int i4) {
        return Math.max(i3, Math.min(i2, i4));
    }

    /* renamed from: b */
    public static long m5879b(long j2, long j3, long j4) {
        return Math.max(j3, Math.min(j2, j4));
    }

    /* renamed from: a */
    public static float m5849a(float f2, float f3, float f4) {
        return Math.max(f3, Math.min(f2, f4));
    }

    /* renamed from: c */
    public static int m5894c(int[] iArr, int i2) {
        for (int i3 = 0; i3 < iArr.length; i3++) {
            if (iArr[i3] == i2) {
                return i3;
            }
        }
        return -1;
    }

    /* renamed from: a */
    public static int m5852a(int[] iArr, int i2, boolean z, boolean z2) {
        int i3;
        int binarySearch = Arrays.binarySearch(iArr, i2);
        if (binarySearch < 0) {
            i3 = -(binarySearch + 2);
        } else {
            do {
                binarySearch--;
                if (binarySearch < 0) {
                    break;
                }
            } while (iArr[binarySearch] == i2);
            i3 = z ? binarySearch + 1 : binarySearch;
        }
        return z2 ? Math.max(0, i3) : i3;
    }

    /* renamed from: a */
    public static int m5853a(long[] jArr, long j2, boolean z, boolean z2) {
        int i2;
        int binarySearch = Arrays.binarySearch(jArr, j2);
        if (binarySearch < 0) {
            i2 = -(binarySearch + 2);
        } else {
            do {
                binarySearch--;
                if (binarySearch < 0) {
                    break;
                }
            } while (jArr[binarySearch] == j2);
            i2 = z ? binarySearch + 1 : binarySearch;
        }
        return z2 ? Math.max(0, i2) : i2;
    }

    /* renamed from: a */
    public static <T extends Comparable<? super T>> int m5851a(List<? extends Comparable<? super T>> list, T t, boolean z, boolean z2) {
        int i2;
        int binarySearch = Collections.binarySearch(list, t);
        if (binarySearch < 0) {
            i2 = -(binarySearch + 2);
        } else {
            do {
                binarySearch--;
                if (binarySearch < 0) {
                    break;
                }
            } while (list.get(binarySearch).compareTo(t) == 0);
            i2 = z ? binarySearch + 1 : binarySearch;
        }
        return z2 ? Math.max(0, i2) : i2;
    }

    /* renamed from: a */
    public static int m5850a(C1410r c1410r, long j2, boolean z, boolean z2) {
        int i2;
        int size = c1410r.size() - 1;
        int i3 = 0;
        while (i3 <= size) {
            int i4 = (i3 + size) >>> 1;
            if (c1410r.m6006fu(i4) < j2) {
                i3 = i4 + 1;
            } else {
                size = i4 - 1;
            }
        }
        if (z && (i2 = size + 1) < c1410r.size() && c1410r.m6006fu(i2) == j2) {
            return i2;
        }
        if (z2 && size == -1) {
            return 0;
        }
        return size;
    }

    /* renamed from: b */
    public static int m5877b(long[] jArr, long j2, boolean z, boolean z2) {
        int i2;
        int binarySearch = Arrays.binarySearch(jArr, j2);
        if (binarySearch < 0) {
            i2 = ~binarySearch;
        } else {
            do {
                binarySearch++;
                if (binarySearch >= jArr.length) {
                    break;
                }
            } while (jArr[binarySearch] == j2);
            i2 = z ? binarySearch - 1 : binarySearch;
        }
        return z2 ? Math.min(jArr.length - 1, i2) : i2;
    }

    /* renamed from: b */
    public static <T extends Comparable<? super T>> int m5875b(List<? extends Comparable<? super T>> list, T t, boolean z, boolean z2) {
        int i2;
        int binarySearch = Collections.binarySearch(list, t);
        if (binarySearch < 0) {
            i2 = ~binarySearch;
        } else {
            int size = list.size();
            do {
                binarySearch++;
                if (binarySearch >= size) {
                    break;
                }
            } while (list.get(binarySearch).compareTo(t) == 0);
            i2 = z ? binarySearch - 1 : binarySearch;
        }
        return z2 ? Math.min(list.size() - 1, i2) : i2;
    }

    /* renamed from: f */
    public static long m5900f(long j2) {
        return (j2 == C7963C.TIME_UNSET || j2 == Long.MIN_VALUE) ? j2 : j2 / 1000;
    }

    /* renamed from: e */
    public static long m5898e(long j2, long j3, long j4) {
        if (j4 >= j3 && j4 % j3 == 0) {
            return j2 / (j4 / j3);
        }
        if (j4 < j3 && j3 % j4 == 0) {
            return j2 * (j3 / j4);
        }
        return (long) (j2 * (j3 / j4));
    }

    /* renamed from: a */
    public static void m5867a(long[] jArr, long j2, long j3) {
        int i2 = 0;
        if (j3 >= j2 && j3 % j2 == 0) {
            long j4 = j3 / j2;
            while (i2 < jArr.length) {
                jArr[i2] = jArr[i2] / j4;
                i2++;
            }
            return;
        }
        if (j3 < j2 && j2 % j3 == 0) {
            long j5 = j2 / j3;
            while (i2 < jArr.length) {
                jArr[i2] = jArr[i2] * j5;
                i2++;
            }
            return;
        }
        double d2 = j2 / j3;
        while (i2 < jArr.length) {
            jArr[i2] = (long) (jArr[i2] * d2);
            i2++;
        }
    }

    /* renamed from: a */
    public static long m5854a(long j2, float f2) {
        return f2 == 1.0f ? j2 : Math.round(j2 * f2);
    }

    /* renamed from: b */
    public static long m5878b(long j2, float f2) {
        return f2 == 1.0f ? j2 : Math.round(j2 / f2);
    }

    /* renamed from: O */
    public static long m5846O(int i2, int i3) {
        return m5902fH(i3) | (m5902fH(i2) << 32);
    }

    /* renamed from: a */
    public static CharSequence m5857a(CharSequence charSequence, int i2) {
        return charSequence.length() <= i2 ? charSequence : charSequence.subSequence(0, i2);
    }

    /* renamed from: h */
    public static String m5910h(Object[] objArr) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < objArr.length; i2++) {
            sb.append(objArr[i2].getClass().getSimpleName());
            if (i2 < objArr.length - 1) {
                sb.append(", ");
            }
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static String m5858a(Context context, String str) {
        String str2;
        try {
            str2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            str2 = "?";
        }
        return str + "/" + str2 + " (Linux;Android " + Build.VERSION.RELEASE + ") ExoPlayerLib/2.15.1";
    }

    /* renamed from: l */
    public static C1468v m5913l(int i2, int i3, int i4) {
        return new C1468v.a().m6711m(MimeTypes.AUDIO_RAW).m6691N(i3).m6692O(i4).m6693P(i2).m6702bT();
    }

    /* renamed from: fL */
    public static int m5906fL(int i2) {
        switch (i2) {
            case 1:
                return 4;
            case 2:
                return 12;
            case 3:
                return 28;
            case 4:
                return 204;
            case 5:
                return 220;
            case 6:
                return 252;
            case 7:
                return 1276;
            case 8:
                int i3 = acV;
                return (i3 < 23 && i3 < 21) ? 0 : 6396;
            default:
                return 0;
        }
    }

    /* renamed from: P */
    public static int m5847P(int i2, int i3) {
        if (i2 != 2) {
            if (i2 == 3) {
                return i3;
            }
            if (i2 != 4) {
                if (i2 != 268435456) {
                    if (i2 == 536870912) {
                        return i3 * 3;
                    }
                    if (i2 != 805306368) {
                        throw new IllegalArgumentException();
                    }
                }
            }
            return i3 * 4;
        }
        return i3 * 2;
    }

    /* renamed from: c */
    public static int m5892c(Context context) {
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        if (audioManager == null) {
            return -1;
        }
        return audioManager.generateAudioSessionId();
    }

    /* renamed from: a */
    public static String m5860a(StringBuilder sb, Formatter formatter, long j2) {
        if (j2 == C7963C.TIME_UNSET) {
            j2 = 0;
        }
        String str = j2 < 0 ? "-" : "";
        long abs = (Math.abs(j2) + 500) / 1000;
        long j3 = abs % 60;
        long j4 = (abs / 60) % 60;
        long j5 = abs / 3600;
        sb.setLength(0);
        return j5 > 0 ? formatter.format("%s%d:%02d:%02d", str, Long.valueOf(j5), Long.valueOf(j4), Long.valueOf(j3)).toString() : formatter.format("%s%02d:%02d", str, Long.valueOf(j4), Long.valueOf(j3)).toString();
    }

    /* renamed from: b */
    public static int m5876b(byte[] bArr, int i2, int i3, int i4) {
        while (i2 < i3) {
            i4 = adj[((i4 >>> 24) ^ (bArr[i2] & 255)) & 255] ^ (i4 << 8);
            i2++;
        }
        return i4;
    }

    /* renamed from: c */
    public static int m5893c(byte[] bArr, int i2, int i3, int i4) {
        while (i2 < i3) {
            i4 = adk[i4 ^ (bArr[i2] & 255)];
            i2++;
        }
        return i4;
    }

    /* renamed from: b */
    public static int m5874b(ByteBuffer byteBuffer, int i2) {
        int i3 = byteBuffer.getInt(i2);
        return byteBuffer.order() == ByteOrder.BIG_ENDIAN ? i3 : Integer.reverseBytes(i3);
    }

    /* renamed from: n */
    public static String m5916n(Context context) {
        TelephonyManager telephonyManager;
        if (context != null && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null) {
            String networkCountryIso = telephonyManager.getNetworkCountryIso();
            if (!TextUtils.isEmpty(networkCountryIso)) {
                return Ascii.toUpperCase(networkCountryIso);
            }
        }
        return Ascii.toUpperCase(Locale.getDefault().getCountry());
    }

    /* renamed from: qa */
    public static String[] m5922qa() {
        String[] m5923qb = m5923qb();
        for (int i2 = 0; i2 < m5923qb.length; i2++) {
            m5923qb[i2] = m5886bj(m5923qb[i2]);
        }
        return m5923qb;
    }

    /* renamed from: a */
    public static boolean m5869a(C1417y c1417y, C1417y c1417y2, Inflater inflater) {
        if (c1417y.m6093pj() <= 0) {
            return false;
        }
        if (c1417y2.m6095pl() < c1417y.m6093pj()) {
            c1417y2.m6072bj(c1417y.m6093pj() * 2);
        }
        if (inflater == null) {
            inflater = new Inflater();
        }
        inflater.setInput(c1417y.m6079hO(), c1417y.m6080il(), c1417y.m6093pj());
        int i2 = 0;
        while (true) {
            try {
                i2 += inflater.inflate(c1417y2.m6079hO(), i2, c1417y2.m6095pl() - i2);
                if (inflater.finished()) {
                    c1417y2.m6074fA(i2);
                    inflater.reset();
                    return true;
                }
                if (inflater.needsDictionary() || inflater.needsInput()) {
                    break;
                }
                if (i2 == c1417y2.m6095pl()) {
                    c1417y2.m6072bj(c1417y2.m6095pl() * 2);
                }
            } catch (DataFormatException unused) {
                return false;
            } finally {
                inflater.reset();
            }
        }
        return false;
    }

    public static boolean isTv(Context context) {
        UiModeManager uiModeManager = (UiModeManager) context.getApplicationContext().getSystemService("uimode");
        return uiModeManager != null && uiModeManager.getCurrentModeType() == 4;
    }

    /* renamed from: o */
    public static Point m5917o(Context context) {
        DisplayManager displayManager;
        Display display = (acV < 17 || (displayManager = (DisplayManager) context.getSystemService(C7198a.h.f17589d)) == null) ? null : displayManager.getDisplay(0);
        if (display == null) {
            display = ((WindowManager) C1383a.checkNotNull((WindowManager) context.getSystemService("window"))).getDefaultDisplay();
        }
        return m5855a(context, display);
    }

    /* renamed from: a */
    public static Point m5855a(Context context, Display display) {
        String m5889bm;
        if (display.getDisplayId() == 0 && isTv(context)) {
            if (acV < 28) {
                m5889bm = m5889bm("sys.display-size");
            } else {
                m5889bm = m5889bm("vendor.display-size");
            }
            if (!TextUtils.isEmpty(m5889bm)) {
                try {
                    String[] m5914l = m5914l(m5889bm.trim(), "x");
                    if (m5914l.length == 2) {
                        int parseInt = Integer.parseInt(m5914l[0]);
                        int parseInt2 = Integer.parseInt(m5914l[1]);
                        if (parseInt > 0 && parseInt2 > 0) {
                            return new Point(parseInt, parseInt2);
                        }
                    }
                } catch (NumberFormatException unused) {
                }
                C1409q.m6002i("Util", "Invalid display size: " + m5889bm);
            }
            if ("Sony".equals(acX) && acY.startsWith("BRAVIA") && context.getPackageManager().hasSystemFeature("com.sony.dtv.hardware.panel.qfhd")) {
                return new Point(3840, 2160);
            }
        }
        Point point = new Point();
        int i2 = acV;
        if (i2 >= 23) {
            m5864a(display, point);
        } else if (i2 >= 17) {
            m5883b(display, point);
        } else {
            m5896c(display, point);
        }
        return point;
    }

    /* renamed from: bv */
    public static long m5891bv(long j2) {
        if (j2 == C7963C.TIME_UNSET) {
            return System.currentTimeMillis();
        }
        return j2 + SystemClock.elapsedRealtime();
    }

    /* renamed from: a */
    public static <T> void m5866a(List<T> list, int i2, int i3, int i4) {
        ArrayDeque arrayDeque = new ArrayDeque();
        for (int i5 = (i3 - i2) - 1; i5 >= 0; i5--) {
            arrayDeque.addFirst(list.remove(i2 + i5));
        }
        list.addAll(Math.min(i4, list.size()), arrayDeque);
    }

    /* renamed from: bl */
    public static int m5888bl(String str) {
        String[] m5914l;
        int length;
        if (str == null || (length = (m5914l = m5914l(str, "_")).length) < 2) {
            return 0;
        }
        String str2 = m5914l[length - 1];
        boolean z = length >= 3 && "neg".equals(m5914l[length - 2]);
        try {
            int parseInt = Integer.parseInt((String) C1383a.checkNotNull(str2));
            return z ? -parseInt : parseInt;
        } catch (NumberFormatException unused) {
            return 0;
        }
    }

    /* renamed from: q */
    public static String m5921q(int i2) {
        if (i2 == 0) {
            return "NO";
        }
        if (i2 == 1) {
            return "NO_UNSUPPORTED_TYPE";
        }
        if (i2 == 2) {
            return "NO_UNSUPPORTED_DRM";
        }
        if (i2 == 3) {
            return "NO_EXCEEDS_CAPABILITIES";
        }
        if (i2 == 4) {
            return "YES";
        }
        throw new IllegalStateException();
    }

    /* renamed from: bm */
    private static String m5889bm(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class).invoke(cls, str);
        } catch (Exception e2) {
            C1409q.m5997c("Util", "Failed to read system property " + str, e2);
            return null;
        }
    }

    /* renamed from: a */
    private static void m5864a(Display display, Point point) {
        Display.Mode mode = display.getMode();
        point.x = mode.getPhysicalWidth();
        point.y = mode.getPhysicalHeight();
    }

    /* renamed from: b */
    private static void m5883b(Display display, Point point) {
        display.getRealSize(point);
    }

    /* renamed from: c */
    private static void m5896c(Display display, Point point) {
        display.getSize(point);
    }

    /* renamed from: qb */
    private static String[] m5923qb() {
        Configuration configuration = Resources.getSystem().getConfiguration();
        return acV >= 24 ? m5873a(configuration) : new String[]{m5861a(configuration.locale)};
    }

    /* renamed from: a */
    private static String[] m5873a(Configuration configuration) {
        return m5914l(configuration.getLocales().toLanguageTags(), ",");
    }

    /* renamed from: b */
    private static String m5882b(Locale locale) {
        return locale.toLanguageTag();
    }

    /* renamed from: qc */
    private static HashMap<String, String> m5924qc() {
        String[] iSOLanguages = Locale.getISOLanguages();
        HashMap<String, String> hashMap = new HashMap<>(iSOLanguages.length + adh.length);
        int i2 = 0;
        for (String str : iSOLanguages) {
            try {
                String iSO3Language = new Locale(str).getISO3Language();
                if (!TextUtils.isEmpty(iSO3Language)) {
                    hashMap.put(iSO3Language, str);
                }
            } catch (MissingResourceException unused) {
            }
        }
        while (true) {
            String[] strArr = adh;
            if (i2 >= strArr.length) {
                return hashMap;
            }
            hashMap.put(strArr[i2], strArr[i2 + 1]);
            i2 += 2;
        }
    }

    /* renamed from: bn */
    private static String m5890bn(String str) {
        int i2 = 0;
        while (true) {
            String[] strArr = adi;
            if (i2 >= strArr.length) {
                return str;
            }
            if (str.startsWith(strArr[i2])) {
                return strArr[i2 + 1] + str.substring(strArr[i2].length());
            }
            i2 += 2;
        }
    }
}
