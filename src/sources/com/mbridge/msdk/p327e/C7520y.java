package com.mbridge.msdk.p327e;

import android.content.Context;
import android.database.Cursor;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.Log;
import androidx.work.PeriodicWorkRequest;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Utils.java */
/* renamed from: com.mbridge.msdk.e.y */
/* loaded from: classes3.dex */
final class C7520y {
    /* renamed from: a */
    public static long m25046a(int i2, long j2, long j3) {
        if (i2 <= 0 || j2 == 0 || i2 <= 10) {
            return j3;
        }
        if (i2 <= 20) {
            return ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS;
        }
        if (i2 <= 30) {
            return 120000L;
        }
        if (i2 <= 40) {
            return 180000L;
        }
        if (i2 <= 50) {
            return 240000L;
        }
        return PeriodicWorkRequest.MIN_PERIODIC_FLEX_MILLIS;
    }

    /* renamed from: a */
    static boolean m25049a(Object obj) {
        return obj == null;
    }

    /* renamed from: b */
    static boolean m25052b(Object obj) {
        return obj != null;
    }

    /* renamed from: a */
    static boolean m25050a(List<?> list) {
        return list == null || list.size() == 0;
    }

    /* renamed from: b */
    static boolean m25053b(List<C7504i> list) {
        if (m25050a((List<?>) list)) {
            return false;
        }
        for (C7504i c7504i : list) {
            if (!m25049a(c7504i)) {
                C7500e m24940c = c7504i.m24940c();
                if (!m25049a(m24940c) && m24940c.m24916c() == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    static void m25047a(Cursor cursor) {
        boolean z = false;
        try {
            if (m25052b((Object) cursor)) {
                if (!cursor.isClosed()) {
                    z = true;
                }
            }
        } catch (Exception unused) {
        }
        if (z) {
            try {
                cursor.close();
            } catch (Exception unused2) {
            }
        }
    }

    /* renamed from: b */
    static List<C7504i> m25051b(Cursor cursor) {
        int i2;
        int i3;
        ArrayList arrayList = new ArrayList();
        try {
            int columnIndex = cursor.getColumnIndex("name");
            int columnIndex2 = cursor.getColumnIndex("type");
            int columnIndex3 = cursor.getColumnIndex("time_stamp");
            int columnIndex4 = cursor.getColumnIndex("properties");
            int columnIndex5 = cursor.getColumnIndex("priority");
            int columnIndex6 = cursor.getColumnIndex("uuid");
            int columnIndex7 = cursor.getColumnIndex(IronSourceConstants.EVENTS_DURATION);
            int columnIndex8 = cursor.getColumnIndex("state");
            int columnIndex9 = cursor.getColumnIndex("report_count");
            int columnIndex10 = cursor.getColumnIndex("ignore_max_timeout");
            int columnIndex11 = cursor.getColumnIndex("ignore_max_retry_times");
            int columnIndex12 = cursor.getColumnIndex("invalid_time");
            while (cursor.moveToNext()) {
                try {
                    C7500e c7500e = new C7500e(cursor.getString(columnIndex));
                    c7500e.m24907a(cursor.getInt(columnIndex2));
                    i2 = columnIndex;
                    i3 = columnIndex2;
                    try {
                        c7500e.m24908a(cursor.getLong(columnIndex3));
                        c7500e.m24911a(new JSONObject(cursor.getString(columnIndex4)));
                        c7500e.m24914b(cursor.getInt(columnIndex5));
                        c7500e.m24910a(cursor.getString(columnIndex6));
                        c7500e.m24915b(cursor.getLong(columnIndex7));
                        C7504i c7504i = new C7504i(c7500e);
                        c7504i.m24937b(cursor.getInt(columnIndex8));
                        c7504i.m24933a(cursor.getInt(columnIndex9));
                        boolean z = true;
                        c7504i.m24935a(cursor.getInt(columnIndex10) == 0);
                        if (cursor.getInt(columnIndex11) != 0) {
                            z = false;
                        }
                        c7504i.m24938b(z);
                        c7504i.m24934a(cursor.getLong(columnIndex12));
                        arrayList.add(c7504i);
                    } catch (JSONException e2) {
                        e = e2;
                        if (C7462a.f19844a) {
                            Log.e("TrackManager", "create: ", e);
                        }
                        columnIndex = i2;
                        columnIndex2 = i3;
                    }
                } catch (JSONException e3) {
                    e = e3;
                    i2 = columnIndex;
                    i3 = columnIndex2;
                }
                columnIndex = i2;
                columnIndex2 = i3;
            }
        } catch (Exception unused) {
        }
        return arrayList;
    }

    /* renamed from: a */
    public static boolean m25048a(Context context) {
        ConnectivityManager connectivityManager;
        if (context == null) {
            return true;
        }
        NetworkInfo networkInfo = null;
        try {
            connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        } catch (Exception e2) {
            Log.d("TrackManager", e2.getLocalizedMessage());
            connectivityManager = null;
        }
        if (connectivityManager == null) {
            return true;
        }
        try {
            networkInfo = connectivityManager.getActiveNetworkInfo();
        } catch (Exception e3) {
            Log.d("TrackManager", e3.getLocalizedMessage());
        }
        return networkInfo != null && networkInfo.isConnected();
    }
}
