package sg.bigo.ads.common.p457c.p459b;

import android.database.Cursor;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;

/* renamed from: sg.bigo.ads.common.c.b.a */
/* loaded from: classes4.dex */
public class C9032a {

    /* renamed from: a */
    public long f26147a;

    /* renamed from: b */
    public String f26148b;

    /* renamed from: c */
    public String f26149c;

    /* renamed from: d */
    public int f26150d;

    /* renamed from: e */
    public String f26151e;

    /* renamed from: f */
    public long f26152f;

    /* renamed from: g */
    public long f26153g;

    public C9032a(Cursor cursor) {
        this.f26147a = -1L;
        this.f26147a = cursor.getLong(cursor.getColumnIndex("_id"));
        this.f26148b = cursor.getString(cursor.getColumnIndex("event_action"));
        this.f26149c = cursor.getString(cursor.getColumnIndex("event_info"));
        this.f26150d = cursor.getInt(cursor.getColumnIndex("states"));
        this.f26151e = cursor.getString(cursor.getColumnIndex(ApsMetricsDataMap.APSMETRICS_FIELD_EXTRAATTRS));
        this.f26152f = cursor.getLong(cursor.getColumnIndex("ctime"));
        this.f26153g = cursor.getLong(cursor.getColumnIndex("mtime"));
    }

    public C9032a(String str, String str2) {
        this.f26147a = -1L;
        long currentTimeMillis = System.currentTimeMillis();
        this.f26148b = str;
        this.f26149c = str2;
        this.f26150d = 0;
        this.f26151e = "";
        this.f26152f = currentTimeMillis;
        this.f26153g = currentTimeMillis;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (obj.getClass() != C9032a.class) {
            return false;
        }
        long j2 = this.f26147a;
        return j2 >= 0 && j2 == ((C9032a) obj).f26147a;
    }

    public String toString() {
        return "mId = " + this.f26147a + ",eventInfo=" + this.f26149c;
    }
}
