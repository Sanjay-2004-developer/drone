package sg.bigo.ads.common.c.b;

import android.database.Cursor;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;

/* loaded from: classes4.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public long f18382a;

    /* renamed from: b, reason: collision with root package name */
    public String f18383b;

    /* renamed from: c, reason: collision with root package name */
    public String f18384c;

    /* renamed from: d, reason: collision with root package name */
    public long f18385d;

    /* renamed from: e, reason: collision with root package name */
    public String f18386e;

    /* renamed from: f, reason: collision with root package name */
    public long f18387f;

    /* renamed from: g, reason: collision with root package name */
    public long f18388g;

    public b(Cursor cursor) {
        this.f18382a = -1L;
        this.f18382a = cursor.getLong(cursor.getColumnIndex("_id"));
        this.f18383b = cursor.getString(cursor.getColumnIndex("event_id"));
        this.f18384c = cursor.getString(cursor.getColumnIndex("event_info"));
        this.f18385d = cursor.getLong(cursor.getColumnIndex("expired_ts"));
        this.f18386e = cursor.getString(cursor.getColumnIndex(ApsMetricsDataMap.APSMETRICS_FIELD_EXTRAATTRS));
        this.f18387f = cursor.getLong(cursor.getColumnIndex("ctime"));
        this.f18388g = cursor.getLong(cursor.getColumnIndex("mtime"));
    }

    public b(String str, String str2, long j2) {
        this.f18382a = -1L;
        long currentTimeMillis = System.currentTimeMillis();
        this.f18383b = str;
        this.f18384c = str2;
        this.f18385d = j2;
        this.f18386e = "";
        this.f18387f = currentTimeMillis;
        this.f18388g = currentTimeMillis;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (obj.getClass() != b.class) {
            return false;
        }
        long j2 = this.f18382a;
        return j2 >= 0 && j2 == ((b) obj).f18382a;
    }

    public String toString() {
        return "mId = " + this.f18382a + ",mEventId = " + this.f18383b + ",mExpiredTs = " + this.f18385d + ",eventInfo = " + this.f18384c;
    }
}
