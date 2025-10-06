package sg.bigo.ads.common.c.b;

import android.database.Cursor;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;

/* loaded from: classes4.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public long f18375a;

    /* renamed from: b, reason: collision with root package name */
    public String f18376b;

    /* renamed from: c, reason: collision with root package name */
    public String f18377c;

    /* renamed from: d, reason: collision with root package name */
    public int f18378d;

    /* renamed from: e, reason: collision with root package name */
    public String f18379e;

    /* renamed from: f, reason: collision with root package name */
    public long f18380f;

    /* renamed from: g, reason: collision with root package name */
    public long f18381g;

    public a(Cursor cursor) {
        this.f18375a = -1L;
        this.f18375a = cursor.getLong(cursor.getColumnIndex("_id"));
        this.f18376b = cursor.getString(cursor.getColumnIndex("event_action"));
        this.f18377c = cursor.getString(cursor.getColumnIndex("event_info"));
        this.f18378d = cursor.getInt(cursor.getColumnIndex("states"));
        this.f18379e = cursor.getString(cursor.getColumnIndex(ApsMetricsDataMap.APSMETRICS_FIELD_EXTRAATTRS));
        this.f18380f = cursor.getLong(cursor.getColumnIndex("ctime"));
        this.f18381g = cursor.getLong(cursor.getColumnIndex("mtime"));
    }

    public a(String str, String str2) {
        this.f18375a = -1L;
        long currentTimeMillis = System.currentTimeMillis();
        this.f18376b = str;
        this.f18377c = str2;
        this.f18378d = 0;
        this.f18379e = "";
        this.f18380f = currentTimeMillis;
        this.f18381g = currentTimeMillis;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (obj.getClass() != a.class) {
            return false;
        }
        long j2 = this.f18375a;
        return j2 >= 0 && j2 == ((a) obj).f18375a;
    }

    public String toString() {
        return "mId = " + this.f18375a + ",eventInfo=" + this.f18377c;
    }
}
