package sg.bigo.ads.core.mraid;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.widget.Toast;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.p471l.C9092c;
import sg.bigo.ads.common.p471l.C9100g;
import sg.bigo.ads.common.p471l.p472a.RunnableC9086e;
import sg.bigo.ads.common.p471l.p473b.C9088a;
import sg.bigo.ads.common.p471l.p473b.C9091d;
import sg.bigo.ads.common.p471l.p474c.C9093a;
import sg.bigo.ads.common.utils.C9123h;
import sg.bigo.ads.common.utils.C9131p;

/* renamed from: sg.bigo.ads.core.mraid.h */
/* loaded from: classes4.dex */
public final class C9320h {

    /* renamed from: a */
    private static final String[] f27727a = {"yyyy-MM-dd'T'HH:mm:ssZZZZZ", "yyyy-MM-dd'T'HH:mmZZZZZ"};

    /* renamed from: b */
    private static Set<String> f27728b = new HashSet();

    /* renamed from: sg.bigo.ads.core.mraid.h$a */
    static class a extends AsyncTask<String, Void, Boolean> {

        /* renamed from: a */
        private final Context f27738a;

        /* renamed from: b */
        private final InterfaceC9491a f27739b;

        /* renamed from: sg.bigo.ads.core.mraid.h$a$a, reason: collision with other inner class name */
        interface InterfaceC9491a {
            /* renamed from: a */
            void mo31492a();

            /* renamed from: b */
            void mo31493b();
        }

        public a(Context context, InterfaceC9491a interfaceC9491a) {
            this.f27738a = context.getApplicationContext();
            this.f27739b = interfaceC9491a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @Override // android.os.AsyncTask
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean doInBackground(String[] strArr) {
            FileOutputStream fileOutputStream;
            FileOutputStream fileOutputStream2;
            Throwable th;
            Boolean bool;
            C9092c<C9093a> m30589a;
            InputStream inputStream;
            if (strArr != null && strArr.length != 0) {
                byte b2 = 0;
                if (strArr[0] != null) {
                    File m30778d = C9131p.m30778d();
                    m30778d.mkdirs();
                    String str = strArr[0];
                    BufferedInputStream bufferedInputStream = null;
                    try {
                        C9088a c9088a = new C9088a(new C9091d(str));
                        c9088a.f26403g = RunnableC9086e.m30558a();
                        m30589a = C9100g.m30589a(c9088a);
                    } catch (Exception unused) {
                        fileOutputStream2 = null;
                    } catch (Throwable th2) {
                        th = th2;
                        fileOutputStream = null;
                    }
                    if (m30589a.f26408a != null && (inputStream = m30589a.f26408a.f26411b) != null) {
                        BufferedInputStream bufferedInputStream2 = new BufferedInputStream(inputStream);
                        try {
                            File file = new File(m30778d, m31495a(str, m30589a.f26408a.f26412c));
                            fileOutputStream2 = new FileOutputStream(file);
                            try {
                                m31497a(bufferedInputStream2, fileOutputStream2);
                                b bVar = new b(file.toString(), b2);
                                MediaScannerConnection mediaScannerConnection = new MediaScannerConnection(this.f27738a, bVar);
                                bVar.f27742c = mediaScannerConnection;
                                mediaScannerConnection.connect();
                                bool = Boolean.TRUE;
                                m31496a(bufferedInputStream2);
                            } catch (Exception unused2) {
                                bufferedInputStream = bufferedInputStream2;
                                try {
                                    bool = Boolean.FALSE;
                                    m31496a(bufferedInputStream);
                                    m31496a(fileOutputStream2);
                                    return bool;
                                } catch (Throwable th3) {
                                    th = th3;
                                    Throwable th4 = th;
                                    fileOutputStream = fileOutputStream2;
                                    th = th4;
                                    m31496a(bufferedInputStream);
                                    m31496a(fileOutputStream);
                                    throw th;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                bufferedInputStream = bufferedInputStream2;
                                Throwable th42 = th;
                                fileOutputStream = fileOutputStream2;
                                th = th42;
                                m31496a(bufferedInputStream);
                                m31496a(fileOutputStream);
                                throw th;
                            }
                        } catch (Exception unused3) {
                            fileOutputStream2 = null;
                        } catch (Throwable th6) {
                            th = th6;
                            fileOutputStream = null;
                            bufferedInputStream = bufferedInputStream2;
                            m31496a(bufferedInputStream);
                            m31496a(fileOutputStream);
                            throw th;
                        }
                        m31496a(fileOutputStream2);
                        return bool;
                    }
                    Boolean bool2 = Boolean.FALSE;
                    m31496a((Closeable) null);
                    m31496a((Closeable) null);
                    return bool2;
                }
            }
            return Boolean.FALSE;
        }

        /* renamed from: a */
        private static String m31495a(String str, C9123h<List<String>> c9123h) {
            if (c9123h == null) {
                return null;
            }
            String name = new File(String.valueOf(str.hashCode())).getName();
            List<String> m30742a = c9123h.m30742a("content-type");
            if (m30742a == null || m30742a.isEmpty()) {
                return name;
            }
            if (m30742a.get(0) == null) {
                return name;
            }
            for (String str2 : m30742a.get(0).split(";")) {
                if (str2.contains("image/")) {
                    String str3 = "." + str2.split("/")[1];
                    if (name.endsWith(str3)) {
                        return name;
                    }
                    return name + str3;
                }
            }
            return name;
        }

        /* renamed from: a */
        private static void m31496a(Closeable closeable) {
            if (closeable == null) {
                return;
            }
            try {
                closeable.close();
            } catch (Exception unused) {
                C9080a.m30532a(0, "MraidBridge", "Unable to close stream. Ignoring.");
            }
        }

        /* renamed from: a */
        private static void m31497a(InputStream inputStream, OutputStream outputStream) {
            byte[] bArr = new byte[16384];
            while (true) {
                int read = inputStream.read(bArr);
                if (read == -1) {
                    return;
                } else {
                    outputStream.write(bArr, 0, read);
                }
            }
        }

        @Override // android.os.AsyncTask
        protected final /* synthetic */ void onPostExecute(Boolean bool) {
            Boolean bool2 = bool;
            if (bool2 == null || !bool2.booleanValue()) {
                this.f27739b.mo31493b();
            } else {
                this.f27739b.mo31492a();
            }
        }
    }

    /* renamed from: sg.bigo.ads.core.mraid.h$b */
    static class b implements MediaScannerConnection.MediaScannerConnectionClient {

        /* renamed from: a */
        private final String f27740a;

        /* renamed from: b */
        private final String f27741b;

        /* renamed from: c */
        private MediaScannerConnection f27742c;

        private b(String str) {
            this.f27740a = str;
            this.f27741b = null;
        }

        /* synthetic */ b(String str, byte b2) {
            this(str);
        }

        @Override // android.media.MediaScannerConnection.MediaScannerConnectionClient
        public final void onMediaScannerConnected() {
            MediaScannerConnection mediaScannerConnection = this.f27742c;
            if (mediaScannerConnection != null) {
                mediaScannerConnection.scanFile(this.f27740a, this.f27741b);
            }
        }

        @Override // android.media.MediaScannerConnection.OnScanCompletedListener
        public final void onScanCompleted(String str, Uri uri) {
            MediaScannerConnection mediaScannerConnection = this.f27742c;
            if (mediaScannerConnection != null) {
                mediaScannerConnection.disconnect();
            }
        }
    }

    /* renamed from: sg.bigo.ads.core.mraid.h$c */
    interface c {
        /* renamed from: a */
        void mo31420a(C9316d c9316d);
    }

    /* renamed from: a */
    private static Date m31479a(String str) {
        Date date = null;
        for (String str2 : f27727a) {
            try {
                date = new SimpleDateFormat(str2, Locale.US).parse(str);
            } catch (ParseException unused) {
            }
            if (date != null) {
                break;
            }
        }
        return date;
    }

    /* renamed from: a */
    static void m31480a(Context context, Map<String, String> map) {
        String str;
        if (!m31490d(context)) {
            C9080a.m30532a(0, "MraidBridge", "unsupported action createCalendarEvent for devices pre-ICS");
            throw new C9316d("Action is unsupported on this device (need Android version Ice Cream Sandwich or above)");
        }
        try {
            HashMap hashMap = new HashMap();
            if (!map.containsKey("description") || !map.containsKey("start")) {
                throw new IllegalArgumentException("Missing start and description fields");
            }
            hashMap.put("title", map.get("description"));
            if (!map.containsKey("start") || map.get("start") == null) {
                throw new IllegalArgumentException("Invalid calendar event: start is null.");
            }
            Date m31479a = m31479a(map.get("start"));
            if (m31479a == null) {
                throw new IllegalArgumentException("Invalid calendar event: start time is malformed. Date format expecting (yyyy-MM-DDTHH:MM:SS-xx:xx) or (yyyy-MM-DDTHH:MM-xx:xx) i.e. 2013-08-14T09:00:01-08:00");
            }
            hashMap.put("beginTime", Long.valueOf(m31479a.getTime()));
            if (map.containsKey(TtmlNode.END) && map.get(TtmlNode.END) != null) {
                Date m31479a2 = m31479a(map.get(TtmlNode.END));
                if (m31479a2 == null) {
                    throw new IllegalArgumentException("Invalid calendar event: end time is malformed. Date format expecting (yyyy-MM-DDTHH:MM:SS-xx:xx) or (yyyy-MM-DDTHH:MM-xx:xx) i.e. 2013-08-14T09:00:01-08:00");
                }
                hashMap.put("endTime", Long.valueOf(m31479a2.getTime()));
            }
            if (map.containsKey("location")) {
                hashMap.put("eventLocation", map.get("location"));
            }
            if (map.containsKey("summary")) {
                hashMap.put("description", map.get("summary"));
            }
            if (map.containsKey("transparency")) {
                hashMap.put("availability", Integer.valueOf(map.get("transparency").equals(C7198a.h.f17577T) ? 1 : 0));
            }
            StringBuilder sb = new StringBuilder();
            if (map.containsKey("frequency")) {
                String str2 = map.get("frequency");
                int parseInt = map.containsKey("interval") ? Integer.parseInt(map.get("interval")) : -1;
                if ("daily".equals(str2)) {
                    sb.append("FREQ=DAILY;");
                    if (parseInt != -1) {
                        str = "INTERVAL=" + parseInt + ";";
                        sb.append(str);
                    }
                } else if ("weekly".equals(str2)) {
                    sb.append("FREQ=WEEKLY;");
                    if (parseInt != -1) {
                        sb.append("INTERVAL=" + parseInt + ";");
                    }
                    if (map.containsKey("daysInWeek")) {
                        String m31486b = m31486b(map.get("daysInWeek"));
                        if (m31486b == null) {
                            throw new IllegalArgumentException("invalid ");
                        }
                        str = "BYDAY=" + m31486b + ";";
                        sb.append(str);
                    }
                } else {
                    if (!"monthly".equals(str2)) {
                        throw new IllegalArgumentException("frequency is only supported for daily, weekly, and monthly.");
                    }
                    sb.append("FREQ=MONTHLY;");
                    if (parseInt != -1) {
                        sb.append("INTERVAL=" + parseInt + ";");
                    }
                    if (map.containsKey("daysInMonth")) {
                        String m31488c = m31488c(map.get("daysInMonth"));
                        if (m31488c == null) {
                            throw new IllegalArgumentException();
                        }
                        str = "BYMONTHDAY=" + m31488c + ";";
                        sb.append(str);
                    }
                }
            }
            hashMap.put("rrule", sb.toString());
            Intent type = new Intent("android.intent.action.INSERT").setType("vnd.android.cursor.item/event");
            for (String str3 : hashMap.keySet()) {
                Object obj = hashMap.get(str3);
                if (obj instanceof Long) {
                    type.putExtra(str3, ((Long) obj).longValue());
                } else if (obj instanceof Integer) {
                    type.putExtra(str3, ((Integer) obj).intValue());
                } else {
                    type.putExtra(str3, (String) obj);
                }
            }
            type.setFlags(268435456);
            context.startActivity(type);
        } catch (ActivityNotFoundException unused) {
            C9080a.m30532a(0, "MraidBridge", "no calendar app installed");
            throw new C9316d("Action is unsupported on this device - no calendar app installed");
        } catch (IllegalArgumentException e2) {
            C9080a.m30532a(0, "MraidBridge", "create calendar: invalid parameters " + e2.getMessage());
            throw new C9316d(e2);
        } catch (Exception e3) {
            C9080a.m30532a(0, "MraidBridge", "could not create calendar event");
            throw new C9316d(e3);
        }
    }

    /* renamed from: a */
    private static <P> void m31481a(final AsyncTask<P, ?, ?> asyncTask, final P... pArr) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            asyncTask.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, pArr);
        } else {
            C9080a.m30531a(0, 3, "MraidBridge", "Posting AsyncTask to main thread for execution.");
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: sg.bigo.ads.core.mraid.h.2
                @Override // java.lang.Runnable
                public final void run() {
                    asyncTask.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, pArr);
                }
            });
        }
    }

    /* renamed from: a */
    static boolean m31482a(Activity activity) {
        return (activity.getWindow() == null || (activity.getWindow().getAttributes().flags & 16777216) == 0) ? false : true;
    }

    /* renamed from: a */
    static boolean m31483a(Context context) {
        Intent intent = new Intent("android.intent.action.DIAL");
        intent.setData(Uri.parse("tel:"));
        return m31484a(context, intent);
    }

    /* renamed from: a */
    private static boolean m31484a(Context context, Intent intent) {
        return !context.getPackageManager().queryIntentActivities(intent, 0).isEmpty();
    }

    /* renamed from: a */
    private static boolean m31485a(Context context, String str) {
        return context.checkPermission(str, Process.myPid(), Process.myUid()) == 0;
    }

    /* renamed from: b */
    private static String m31486b(String str) {
        String str2;
        StringBuilder sb = new StringBuilder();
        boolean[] zArr = new boolean[7];
        String[] split = str.split(",");
        for (String str3 : split) {
            int parseInt = Integer.parseInt(str3);
            if (parseInt == 7) {
                parseInt = 0;
            }
            if (!zArr[parseInt]) {
                StringBuilder sb2 = new StringBuilder();
                switch (parseInt) {
                    case 0:
                        str2 = "SU";
                        break;
                    case 1:
                        str2 = "MO";
                        break;
                    case 2:
                        str2 = "TU";
                        break;
                    case 3:
                        str2 = "WE";
                        break;
                    case 4:
                        str2 = "TH";
                        break;
                    case 5:
                        str2 = "FR";
                        break;
                    case 6:
                        str2 = "SA";
                        break;
                    default:
                        throw new IllegalArgumentException("invalid day of week ".concat(String.valueOf(parseInt)));
                }
                sb2.append(str2);
                sb2.append(",");
                sb.append(sb2.toString());
                zArr[parseInt] = true;
            }
        }
        if (split.length == 0) {
            throw new IllegalArgumentException("must have at least 1 day of the week if specifying repeating weekly");
        }
        sb.deleteCharAt(sb.length() - 1);
        return sb.toString();
    }

    /* renamed from: b */
    static boolean m31487b(Context context) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse("sms:"));
        return m31484a(context, intent);
    }

    /* renamed from: c */
    private static String m31488c(String str) {
        StringBuilder sb = new StringBuilder();
        boolean[] zArr = new boolean[63];
        String[] split = str.split(",");
        for (String str2 : split) {
            int parseInt = Integer.parseInt(str2);
            int i2 = parseInt + 31;
            if (!zArr[i2]) {
                StringBuilder sb2 = new StringBuilder();
                if (parseInt == 0 || parseInt < -31 || parseInt > 31) {
                    throw new IllegalArgumentException("invalid day of month ".concat(String.valueOf(parseInt)));
                }
                sb2.append(String.valueOf(parseInt));
                sb2.append(",");
                sb.append(sb2.toString());
                zArr[i2] = true;
            }
        }
        if (split.length == 0) {
            throw new IllegalArgumentException("must have at least 1 day of the month if specifying repeating weekly");
        }
        sb.deleteCharAt(sb.length() - 1);
        return sb.toString();
    }

    /* renamed from: c */
    public static boolean m31489c(Context context) {
        return "mounted".equals(Environment.getExternalStorageState()) && m31485a(context, "android.permission.WRITE_EXTERNAL_STORAGE");
    }

    /* renamed from: d */
    static boolean m31490d(Context context) {
        return m31484a(context, new Intent("android.intent.action.INSERT").setType("vnd.android.cursor.item/event"));
    }

    /* renamed from: a */
    final void m31491a(final Context context, String str, final c cVar) {
        if (f27728b.contains(str)) {
            C9080a.m30531a(0, 3, "MraidBridge", "Image downloading task has been created");
        } else {
            f27728b.add(str);
            m31481a(new a(context, new a.InterfaceC9491a() { // from class: sg.bigo.ads.core.mraid.h.1
                @Override // sg.bigo.ads.core.mraid.C9320h.a.InterfaceC9491a
                /* renamed from: a */
                public final void mo31492a() {
                    C9080a.m30531a(0, 3, "MraidBridge", "Image successfully saved.");
                }

                @Override // sg.bigo.ads.core.mraid.C9320h.a.InterfaceC9491a
                /* renamed from: b */
                public final void mo31493b() {
                    Toast.makeText(context, "Image failed to download.", 0).show();
                    C9080a.m30532a(0, "MraidBridge", "Error downloading and saving image file.");
                    cVar.mo31420a(new C9316d("Error downloading and saving image file."));
                }
            }), str);
        }
    }
}
